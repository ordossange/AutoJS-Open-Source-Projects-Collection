import { useState, useEffect, useRef, useCallback } from 'react';
import { derivAPI } from '@/lib/derivApi';
import { MARKETS } from '@/lib/derivTypes';
import type { MarketSymbol, TradeRecord } from '@/lib/derivTypes';
import { analyzeMarket } from '@/lib/analysis';
import { Clock, Shield, Activity, Zap, AlertTriangle, TrendingUp, TrendingDown, Target } from 'lucide-react';

interface Props {
  balance: number;
  authToken: string | null;
  onTradeComplete: (record: TradeRecord) => void;
  trades: TradeRecord[];
}

interface EngineState {
  market: MarketSymbol;
  side: 'OVER' | 'UNDER';
  barrier: number;
  martingale: number;
  power: number;
  safe: boolean;
}

const BARRIER_CONFIG = [
  { barrier: 3, martingale: 1.5, side: 'OVER' as const },
  { barrier: 2, martingale: 2.1, side: 'OVER' as const },
  { barrier: 1, martingale: 3.1, side: 'OVER' as const },
  { barrier: 6, martingale: 1.5, side: 'UNDER' as const },
  { barrier: 7, martingale: 2.1, side: 'UNDER' as const },
  { barrier: 8, martingale: 3.1, side: 'UNDER' as const },
];

export function HourlyEngine({ balance, authToken, onTradeComplete, trades }: Props) {
  const [hours, setHours] = useState(1);
  const [targetPerHour, setTargetPerHour] = useState(5);
  const [stakePercent, setStakePercent] = useState(1);
  const [useMartingale, setUseMartingale] = useState(true);
  const [stopLossCount, setStopLossCount] = useState(5);
  const [isRunning, setIsRunning] = useState(false);
  const [engines, setEngines] = useState<EngineState[]>([]);
  const [status, setStatus] = useState('Idle');
  const [consecutiveLosses, setConsecutiveLosses] = useState(0);
  const [hourlyProfit, setHourlyProfit] = useState(0);
  const [badZones, setBadZones] = useState<MarketSymbol[]>([]);
  const [safeZones, setSafeZones] = useState<MarketSymbol[]>([]);

  const runningRef = useRef(false);
  const computeStake = useCallback(() => Math.max(0.35, (balance * stakePercent) / 100), [balance, stakePercent]);

  const analyzeAllMarkets = useCallback(async () => {
    const results: { symbol: MarketSymbol; power: number; safe: boolean }[] = [];
    for (const m of MARKETS) {
      try {
        const history = await derivAPI.getTicksHistory(m.symbol, 500);
        if (history.length < 60) continue;
        const analysis = analyzeMarket(m.symbol, history);
        const ou = analysis.overUnder;
        const power = ou.dominantPercent + (ou.isStrongSignal ? 15 : 0);
        results.push({ symbol: m.symbol, power, safe: ou.isStrongSignal && ou.dominantPercent >= 60 });
      } catch { /* skip */ }
    }
    results.sort((a, b) => b.power - a.power);
    setSafeZones(results.filter((r) => r.safe).slice(0, 5).map((r) => r.symbol));
    setBadZones(results.filter((r) => r.power < 52).slice(0, 5).map((r) => r.symbol));
    const topEngines: EngineState[] = results.slice(0, 6).map((r, i) => {
      const cfg = BARRIER_CONFIG[i % BARRIER_CONFIG.length];
      return { market: r.symbol, side: cfg.side, barrier: cfg.barrier, martingale: cfg.martingale, power: r.power, safe: r.safe };
    });
    setEngines(topEngines);
  }, []);

  useEffect(() => {
    if (isRunning) {
      const interval = setInterval(() => analyzeAllMarkets(), 10000);
      return () => clearInterval(interval);
    }
  }, [isRunning, analyzeAllMarkets]);

  const handleStart = useCallback(async () => {
    if (!authToken) { setStatus('Login required'); return; }
    runningRef.current = true;
    setConsecutiveLosses(0); setHourlyProfit(0);
    setIsRunning(true); setStatus('Engine running...');
    await analyzeAllMarkets();
  }, [authToken, analyzeAllMarkets]);

  const handleStop = useCallback(() => {
    runningRef.current = false; setIsRunning(false); setStatus('Engine stopped');
  }, []);

  const hourlyTargetReached = hourlyProfit >= targetPerHour;

  return (
    <div className="space-y-4">
      <div className="glass-card p-5">
        <p className="section-label mb-5">High-Probability Hourly Engine</p>

        <div className="grid grid-cols-2 md:grid-cols-4 gap-3 mb-5">
          <Field label="Hours to trade">
            <input type="number" min={1} max={24} value={hours} onChange={(e) => setHours(parseInt(e.target.value) || 1)} className="glass-input w-full" />
          </Field>
          <Field label="Target / hour ($)">
            <input type="number" min={1} value={targetPerHour} onChange={(e) => setTargetPerHour(parseFloat(e.target.value) || 1)} className="glass-input w-full" />
          </Field>
          <Field label="Stake % of balance">
            <select value={stakePercent} onChange={(e) => setStakePercent(parseFloat(e.target.value))} className="glass-input w-full pr-8"
              style={{ backgroundImage: `url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath d='M1 1l5 5 5-5' stroke='%235a6080' stroke-width='1.5' fill='none' stroke-linecap='round'/%3E%3C/svg%3E")`, backgroundRepeat: 'no-repeat', backgroundPosition: 'right 10px center' }}>
              <option value={1}>1%</option><option value={2}>2%</option><option value={3}>3%</option><option value={4}>4%</option><option value={5}>5%</option>
            </select>
          </Field>
          <Field label="Stop loss (losses)">
            <input type="number" min={1} value={stopLossCount} onChange={(e) => setStopLossCount(parseInt(e.target.value) || 5)} className="glass-input w-full" />
          </Field>
        </div>

        <div className="flex items-center gap-4 mb-5 flex-wrap">
          <Toggle checked={useMartingale} onChange={setUseMartingale} label="Use Martingale" />
          <div className="text-xs rounded-xl px-3 py-1.5 neu-inset" style={{ color: 'var(--text-secondary)' }}>
            Calculated stake: <span className="font-bold gradient-text">${computeStake().toFixed(2)}</span>
          </div>
        </div>

        <div className="flex gap-3">
          <button onClick={handleStart} disabled={isRunning} className="btn-gradient flex-1 py-3 rounded-2xl flex items-center justify-center gap-2">
            <Zap className="w-4 h-4" /> Start Engine
          </button>
          <button onClick={handleStop} disabled={!isRunning} className="btn-ghost py-3 px-5 rounded-2xl flex items-center justify-center gap-2 disabled:opacity-40"
            style={{ color: '#ef4444', borderColor: 'rgba(239,68,68,0.3)' }}>
            <Clock className="w-4 h-4" /> Stop
          </button>
        </div>

        <div className="mt-3 text-xs flex items-center gap-2 rounded-2xl px-3 py-2 neu-inset" style={{ color: 'var(--text-secondary)' }}>
          <Activity className={`w-3 h-3 ${isRunning ? 'animate-pulse-dot' : ''}`} style={{ color: isRunning ? '#22c55e' : '#9aa0c0' }} />
          {status}
        </div>
      </div>

      {/* Safe / Bad zones */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        <div className="glass-card p-5">
          <h4 className="section-label mb-3 flex items-center gap-2" style={{ color: '#22c55e' }}>
            <Shield className="w-4 h-4" /> Safe Zones
          </h4>
          {safeZones.length === 0 ? (
            <p className="text-xs" style={{ color: 'var(--text-muted)' }}>Analyzing markets…</p>
          ) : (
            <div className="space-y-2">
              {safeZones.map((s) => {
                const m = MARKETS.find((x) => x.symbol === s);
                return (
                  <div key={s} className="flex items-center justify-between text-xs rounded-xl px-3 py-2"
                    style={{ background: 'linear-gradient(135deg, rgba(34,197,94,0.1), rgba(34,197,94,0.03))' }}>
                    <span className="font-medium" style={{ color: 'var(--text-primary)' }}>{m?.display_name}</span>
                    <span className="glass-pill font-bold" style={{ color: '#22c55e' }}>SAFE</span>
                  </div>
                );
              })}
            </div>
          )}
        </div>

        <div className="glass-card p-5">
          <h4 className="section-label mb-3 flex items-center gap-2" style={{ color: '#ef4444' }}>
            <AlertTriangle className="w-4 h-4" /> Bad Zones
          </h4>
          {badZones.length === 0 ? (
            <p className="text-xs" style={{ color: 'var(--text-muted)' }}>Analyzing markets…</p>
          ) : (
            <div className="space-y-2">
              {badZones.map((s) => {
                const m = MARKETS.find((x) => x.symbol === s);
                return (
                  <div key={s} className="flex items-center justify-between text-xs rounded-xl px-3 py-2"
                    style={{ background: 'linear-gradient(135deg, rgba(239,68,68,0.1), rgba(239,68,68,0.03))' }}>
                    <span className="font-medium" style={{ color: 'var(--text-primary)' }}>{m?.display_name}</span>
                    <span className="glass-pill font-bold" style={{ color: '#ef4444' }}>AVOID</span>
                  </div>
                );
              })}
            </div>
          )}
        </div>
      </div>

      {/* Active engines */}
      <div className="glass-card p-5">
        <h4 className="section-label mb-3">Active Engines (Auto-alternating best markets)</h4>
        {engines.length === 0 ? (
          <p className="text-xs" style={{ color: 'var(--text-muted)' }}>Start engine to detect best markets</p>
        ) : (
          <div className="grid grid-cols-2 md:grid-cols-3 gap-3">
            {engines.map((e, i) => {
              const m = MARKETS.find((x) => x.symbol === e.market);
              return (
                <div key={i} className={`rounded-2xl p-3 transition-all ${e.safe ? 'glow-green' : ''}`}
                  style={e.safe
                    ? { background: 'linear-gradient(135deg, rgba(34,197,94,0.1), rgba(34,197,94,0.03))' }
                    : { background: 'var(--row-bg)' }}>
                  <p className="text-sm font-bold" style={{ color: 'var(--text-primary)' }}>{m?.display_name}</p>
                  <p className="text-[10px] mt-1" style={{ color: 'var(--text-muted)' }}>{e.side} {e.barrier} | M: {e.martingale}x</p>
                  <p className="text-[10px] mt-1">
                    Power: <span className="font-bold" style={{ color: e.power >= 60 ? '#22c55e' : '#f59e0b' }}>{e.power.toFixed(1)}%</span>
                  </p>
                </div>
              );
            })}
          </div>
        )}
      </div>

      {/* Hourly progress */}
      <div className="glass-card p-5">
        <h4 className="section-label mb-3">Hourly Progress</h4>
        <div className="grid grid-cols-2 md:grid-cols-4 gap-3">
          <StatBox icon={AlertTriangle} label="Consecutive Losses" value={consecutiveLosses} color={consecutiveLosses >= stopLossCount ? '#ef4444' : '#5a6080'} />
          <StatBox icon={hourlyProfit >= 0 ? TrendingUp : TrendingDown} label="Hourly Profit" value={`$${hourlyProfit.toFixed(2)}`} color={hourlyProfit >= 0 ? '#22c55e' : '#ef4444'} />
          <StatBox icon={Target} label="Target" value={`$${targetPerHour}`} color={hourlyTargetReached ? '#22c55e' : '#5a6080'} />
          <StatBox icon={Clock} label="Hours" value={hours} color="#5a6080" />
        </div>
      </div>

      {/* Martingale rules */}
      <div className="glass-card p-5">
        <h4 className="section-label mb-3">Martingale Rules</h4>
        <div className="grid grid-cols-3 gap-3">
          {[
            { label: 'Over 3 / Under 6', mult: '1.5x' },
            { label: 'Over 2 / Under 7', mult: '2.1x' },
            { label: 'Over 1 / Under 8', mult: '3.1x' },
          ].map((r) => (
            <div key={r.label} className="rounded-xl p-3 text-center neu-inset">
              <p className="text-xs" style={{ color: 'var(--text-muted)' }}>{r.label}</p>
              <p className="gradient-text font-extrabold text-lg mt-1">{r.mult}</p>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}

function StatBox({ icon: Icon, label, value, color }: { icon: any; label: string; value: string | number; color: string }) {
  return (
    <div className="rounded-2xl p-3 text-center neu-inset">
      <Icon className="w-4 h-4 mx-auto mb-1" style={{ color }} />
      <p className="text-[10px]" style={{ color: 'var(--text-muted)' }}>{label}</p>
      <p className="text-base font-extrabold" style={{ color }}>{value}</p>
    </div>
  );
}

function Field({ label, children }: { label: string; children: React.ReactNode }) {
  return (
    <label className="text-xs font-semibold block" style={{ color: 'var(--text-secondary)' }}>
      <span className="mb-1.5 block">{label}</span>
      {children}
    </label>
  );
}

function Toggle({ checked, onChange, label }: { checked: boolean; onChange: (v: boolean) => void; label: string }) {
  return (
    <label className="flex items-center gap-2 text-xs font-semibold cursor-pointer" style={{ color: 'var(--text-secondary)' }}>
      <button type="button" onClick={() => onChange(!checked)}
        className="w-11 h-6 rounded-full relative transition-all duration-250"
        style={{
          background: checked ? 'linear-gradient(135deg, #4f7cff, #38cfff)' : 'rgba(160,170,220,0.35)',
          boxShadow: checked ? '0 3px 12px rgba(79,124,255,0.35)' : 'none',
        }}>
        <span className={`absolute top-1 w-4 h-4 rounded-full transition-all duration-250 shadow-sm ${checked ? 'left-6' : 'left-1'}`} style={{ background: 'var(--card-border)' }} />
      </button>
      {label}
    </label>
  );
}
