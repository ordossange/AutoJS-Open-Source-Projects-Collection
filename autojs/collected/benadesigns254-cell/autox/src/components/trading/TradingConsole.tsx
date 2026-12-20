import { useState, useRef, useEffect, useCallback } from 'react';
import { derivAPI, type ContractSettlement } from '@/lib/derivApi';
import { MARKETS, STRATEGIES } from '@/lib/derivTypes';
import type { MarketSymbol, StrategyType, TradeRecord, TradingConfig } from '@/lib/derivTypes';
import { Play, Square, RefreshCw, TrendingUp, TrendingDown, DollarSign, Trophy, XCircle, RotateCcw } from 'lucide-react';

interface Props {
  defaultMarket: MarketSymbol;
  balance: number;
  onTradeComplete: (record: TradeRecord) => void;
  trades: TradeRecord[];
  authToken: string | null;
}

const CONTRACT_TYPES: Record<StrategyType, { value: string; label: string }[]> = {
  OVER_UNDER: [{ value: 'CALL', label: 'Over' }, { value: 'PUT', label: 'Under' }],
  EVEN_ODD: [{ value: 'CALL', label: 'Even' }, { value: 'PUT', label: 'Odd' }],
  RISE_FALL: [{ value: 'CALL', label: 'Rise' }, { value: 'PUT', label: 'Fall' }],
  DIFFERS: [{ value: 'DIGITDIFF', label: 'Digit Differs' }],
  MATCHES: [{ value: 'DIGITMATCH', label: 'Digit Matches' }],
  HIGH_LOW: [{ value: 'CALL', label: 'High' }, { value: 'PUT', label: 'Low' }],
};

export function TradingConsole({ defaultMarket, balance, onTradeComplete, trades, authToken }: Props) {
  const [config, setConfig] = useState<TradingConfig>({
    market: defaultMarket, strategy: 'OVER_UNDER', contractType: 'CALL',
    ticks: 1, entryPoint: null, stake: 1, martingale: false, martingaleMultiplier: 2.0,
    takeProfit: 10, stopLoss: 5, autoTrade: false,
  });
  const [isTrading, setIsTrading] = useState(false);
  const [consecutiveLosses, setConsecutiveLosses] = useState(0);
  const [totalProfit, setTotalProfit] = useState(0);
  const [statusMsg, setStatusMsg] = useState('Idle');
  const autoRef = useRef(false);
  const lossesRef = useRef(0);
  const profitRef = useRef(0);
  const stakeRef = useRef(config.stake);
  const pendingContracts = useRef<Map<number, { stake: number; market: MarketSymbol; strategy: StrategyType; contractType: string; entryDigit: number | null }>>(new Map());

  useEffect(() => { setConfig((c) => ({ ...c, market: defaultMarket })); }, [defaultMarket]);
  useEffect(() => { stakeRef.current = config.stake; }, [config.stake]);

  useEffect(() => {
    const off = derivAPI.onContractSettlement((s: ContractSettlement) => {
      const pending = pendingContracts.current.get(s.contractId);
      if (!pending) return;
      if (s.isSold) {
        const record: TradeRecord = {
          id: `${s.contractId}`,
          market: pending.market,
          strategy: pending.strategy,
          contractType: pending.contractType,
          entryDigit: pending.entryDigit,
          stake: pending.stake,
          payout: 0,
          result: s.status === 'won' ? 'WIN' : 'LOSS',
          profit: s.profit,
          timestamp: Date.now(),
          referenceId: s.contractId.toString(),
        };
        onTradeComplete(record);
        pendingContracts.current.delete(s.contractId);

        if (s.status === 'won') {
          lossesRef.current = 0;
          setConsecutiveLosses(0);
          profitRef.current += s.profit;
          setTotalProfit(profitRef.current);
          setStatusMsg(`WIN: +$${s.profit.toFixed(2)}`);
        } else {
          lossesRef.current += 1;
          setConsecutiveLosses(lossesRef.current);
          profitRef.current += s.profit;
          setTotalProfit(profitRef.current);
          setStatusMsg(`LOSS: $${s.profit.toFixed(2)}`);
        }
      }
    });
    return () => { off(); };
  }, [onTradeComplete]);

  const executeTrade = useCallback(async (stake: number): Promise<TradeRecord | null> => {
    const digit = config.entryPoint !== null ? (config.entryPoint as 0|1|2|3|4|5|6|7|8|9) : null;
    const result = await derivAPI.buyContract({
      contractType: config.contractType, symbol: config.market, stake, duration: config.ticks, digit,
    });
    if (result.success && result.contractId) {
      pendingContracts.current.set(result.contractId, {
        stake, market: config.market, strategy: config.strategy, contractType: config.contractType, entryDigit: digit,
      });
      setStatusMsg(`Trade placed. Contract: ${result.contractId}`);
      return null;
    }
    setStatusMsg(`Trade failed: ${result.error}`);
    const record: TradeRecord = {
      id: `${Date.now()}`, market: config.market, strategy: config.strategy,
      contractType: config.contractType, entryDigit: digit, stake, payout: 0,
      result: 'LOSS', profit: -stake, timestamp: Date.now(),
    };
    onTradeComplete(record);
    return record;
  }, [config, onTradeComplete]);

  const runAutoLoop = useCallback(async () => {
    if (!autoRef.current) return;
    if (profitRef.current >= config.takeProfit) {
      setStatusMsg('Take profit reached. Stopping.');
      autoRef.current = false; setIsTrading(false); return;
    }
    if (lossesRef.current >= config.stopLoss) {
      setStatusMsg('Stop loss reached. Stopping.');
      autoRef.current = false; setIsTrading(false); return;
    }
    const currentStake = config.martingale && lossesRef.current > 0
      ? stakeRef.current * Math.pow(config.martingaleMultiplier, lossesRef.current)
      : stakeRef.current;
    setStatusMsg(`Placing trade... Stake: ${currentStake.toFixed(2)}`);
    await executeTrade(currentStake);
    setTimeout(() => runAutoLoop(), 3000);
  }, [config, executeTrade]);

  const handleStart = useCallback(() => {
    if (!authToken) { setStatusMsg('Login required to trade'); return; }
    autoRef.current = config.autoTrade;
    lossesRef.current = 0; profitRef.current = 0;
    setConsecutiveLosses(0); setTotalProfit(0);
    setIsTrading(true); setStatusMsg('Trading started');
    if (config.autoTrade) { runAutoLoop(); }
    else { executeTrade(stakeRef.current).then(() => setIsTrading(false)); }
  }, [authToken, config.autoTrade, runAutoLoop, executeTrade]);

  const handleStop = useCallback(() => {
    autoRef.current = false; setIsTrading(false); setStatusMsg('Trading stopped');
  }, []);

  const contractTypes = CONTRACT_TYPES[config.strategy] || [];

  return (
    <div className="glass-card p-5 space-y-5">
      <p className="section-label">Trading Console</p>

      {/* Config grid */}
      <div className="grid grid-cols-2 md:grid-cols-4 gap-3">
        <Field label="Market">
          <select value={config.market} onChange={(e) => setConfig({ ...config, market: e.target.value as MarketSymbol })} className="glass-input w-full pr-8"
            style={{ backgroundImage: `url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath d='M1 1l5 5 5-5' stroke='%235a6080' stroke-width='1.5' fill='none' stroke-linecap='round'/%3E%3C/svg%3E")`, backgroundRepeat: 'no-repeat', backgroundPosition: 'right 10px center' }}>
            {MARKETS.map((m) => <option key={m.symbol} value={m.symbol}>{m.display_name}</option>)}
          </select>
        </Field>
        <Field label="Strategy">
          <select value={config.strategy} onChange={(e) => { const s = e.target.value as StrategyType; setConfig({ ...config, strategy: s, contractType: CONTRACT_TYPES[s][0].value }); }} className="glass-input w-full pr-8"
            style={{ backgroundImage: `url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath d='M1 1l5 5 5-5' stroke='%235a6080' stroke-width='1.5' fill='none' stroke-linecap='round'/%3E%3C/svg%3E")`, backgroundRepeat: 'no-repeat', backgroundPosition: 'right 10px center' }}>
            {STRATEGIES.map((s) => <option key={s.id} value={s.id}>{s.label}</option>)}
          </select>
        </Field>
        <Field label="Contract Type">
          <select value={config.contractType} onChange={(e) => setConfig({ ...config, contractType: e.target.value })} className="glass-input w-full pr-8"
            style={{ backgroundImage: `url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath d='M1 1l5 5 5-5' stroke='%235a6080' stroke-width='1.5' fill='none' stroke-linecap='round'/%3E%3C/svg%3E")`, backgroundRepeat: 'no-repeat', backgroundPosition: 'right 10px center' }}>
            {contractTypes.map((c) => <option key={c.value} value={c.value}>{c.label}</option>)}
          </select>
        </Field>
        <Field label="Ticks">
          <input type="number" min={1} max={10} value={config.ticks} onChange={(e) => setConfig({ ...config, ticks: parseInt(e.target.value) || 1 })} className="glass-input w-full" />
        </Field>
        <Field label="Entry Point (digit)">
          <input type="number" min={0} max={9} placeholder="auto" value={config.entryPoint ?? ''} onChange={(e) => setConfig({ ...config, entryPoint: e.target.value === '' ? null : parseInt(e.target.value) })} className="glass-input w-full" />
        </Field>
        <Field label="Stake ($)">
          <input type="number" min={0.35} step={0.5} value={config.stake} onChange={(e) => setConfig({ ...config, stake: parseFloat(e.target.value) || 1 })} className="glass-input w-full" />
        </Field>
        <Field label="Take Profit ($)">
          <input type="number" value={config.takeProfit} onChange={(e) => setConfig({ ...config, takeProfit: parseFloat(e.target.value) || 0 })} className="glass-input w-full" />
        </Field>
        <Field label="Stop Loss (count)">
          <input type="number" value={config.stopLoss} onChange={(e) => setConfig({ ...config, stopLoss: parseInt(e.target.value) || 0 })} className="glass-input w-full" />
        </Field>
      </div>

      {/* Toggles */}
      <div className="flex items-center gap-4 flex-wrap">
        <Toggle checked={config.martingale} onChange={(v) => setConfig({ ...config, martingale: v })} label="Martingale" />
        {config.martingale && (
          <Field label="Multiplier" inline>
            <input type="number" step={0.1} value={config.martingaleMultiplier} onChange={(e) => setConfig({ ...config, martingaleMultiplier: parseFloat(e.target.value) || 2 })} className="glass-input w-20" />
          </Field>
        )}
        <div className="ml-auto">
          <Toggle checked={config.autoTrade} onChange={(v) => setConfig({ ...config, autoTrade: v })} label="Auto Trade" accent="green" />
        </div>
      </div>

      {/* Buttons */}
      <div className="flex gap-3">
        <button onClick={handleStart} disabled={isTrading} className="btn-gradient flex-1 py-3 rounded-2xl flex items-center justify-center gap-2">
          <Play className="w-4 h-4" /> {config.autoTrade ? 'Start Auto' : 'Run Trade'}
        </button>
        <button onClick={handleStop} disabled={!isTrading} className="btn-ghost py-3 px-5 rounded-2xl flex items-center justify-center gap-2 disabled:opacity-40"
          style={{ color: '#ef4444', borderColor: 'rgba(239,68,68,0.3)' }}>
          <Square className="w-4 h-4" /> Stop
        </button>
      </div>

      {/* Status */}
      <div className="text-xs flex items-center gap-2 rounded-2xl px-3 py-2 neu-inset" style={{ color: 'var(--text-secondary)' }}>
        <RefreshCw className={`w-3 h-3 ${isTrading ? 'animate-spin-slow' : ''}`} style={{ color: '#4f7cff' }} />
        {statusMsg}
      </div>

      <TransactionHistory trades={trades} totalProfit={totalProfit} />
    </div>
  );
}

function TransactionHistory({ trades, totalProfit }: { trades: TradeRecord[]; totalProfit: number }) {
  const wins = trades.filter((t) => t.result === 'WIN').length;
  const losses = trades.filter((t) => t.result === 'LOSS').length;
  const totalStake = trades.reduce((s, t) => s + t.stake, 0);
  const isProfit = totalProfit >= 0;

  return (
    <div className="rounded-2xl p-4 neu-inset">
      <div className="grid grid-cols-5 gap-2 mb-4">
        <StatCard icon={RotateCcw} label="Runs" value={trades.length} color="#5a6080" />
        <StatCard icon={Trophy} label="Wins" value={wins} color="#22c55e" />
        <StatCard icon={XCircle} label="Loss" value={losses} color="#ef4444" />
        <StatCard icon={DollarSign} label="Stake" value={`$${totalStake.toFixed(2)}`} color="#5a6080" />
        <StatCard icon={isProfit ? TrendingUp : TrendingDown} label="Profit" value={`${isProfit ? '+' : '-'}$${Math.abs(totalProfit).toFixed(2)}`} color={isProfit ? '#22c55e' : '#ef4444'} bold />
      </div>
      <div className="max-h-48 overflow-y-auto space-y-1.5">
        {trades.length === 0 && <div className="text-xs text-center py-3" style={{ color: 'var(--text-muted)' }}>No transactions yet</div>}
        {trades.slice(-20).reverse().map((t) => (
          <div key={t.id} className="flex items-center justify-between text-xs rounded-xl px-3 py-2"
            style={{ background: 'var(--row-bg)' }}>
            <span style={{ color: 'var(--text-muted)' }}>{new Date(t.timestamp).toLocaleTimeString()}</span>
            <span className="font-medium" style={{ color: 'var(--text-primary)' }}>{t.market}</span>
            <span style={{ color: 'var(--text-muted)' }}>{t.contractType}</span>
            <span className="font-semibold" style={{ color: t.result === 'WIN' ? '#22c55e' : t.result === 'LOSS' ? '#ef4444' : '#f59e0b' }}>{t.result}</span>
            <span className="font-bold" style={{ color: t.profit >= 0 ? '#22c55e' : '#ef4444' }}>{t.profit >= 0 ? '+' : ''}{t.profit.toFixed(2)}</span>
          </div>
        ))}
      </div>
    </div>
  );
}

function StatCard({ icon: Icon, label, value, color, bold }: { icon: any; label: string; value: string | number; color: string; bold?: boolean }) {
  return (
    <div className="text-center rounded-xl py-2.5 px-1" style={{ background: 'var(--row-bg)' }}>
      <Icon className="w-3.5 h-3.5 mx-auto mb-1" style={{ color }} />
      <p className="text-[9px]" style={{ color: 'var(--text-muted)' }}>{label}</p>
      <p className={`font-bold ${bold ? 'text-lg' : 'text-sm'}`} style={{ color }}>{value}</p>
    </div>
  );
}

function Field({ label, children, inline }: { label: string; children: React.ReactNode; inline?: boolean }) {
  return (
    <label className={`text-xs font-semibold ${inline ? 'flex items-center gap-2' : 'block'}`} style={{ color: 'var(--text-secondary)' }}>
      {!inline && <span className="mb-1.5 block">{label}</span>}
      {inline && <span>{label}</span>}
      {children}
    </label>
  );
}

function Toggle({ checked, onChange, label, accent = 'blue' }: { checked: boolean; onChange: (v: boolean) => void; label: string; accent?: 'blue' | 'green' }) {
  return (
    <label className="flex items-center gap-2 text-xs font-semibold cursor-pointer" style={{ color: 'var(--text-secondary)' }}>
      <button type="button" onClick={() => onChange(!checked)}
        className="w-11 h-6 rounded-full relative transition-all duration-250"
        style={{
          background: checked
            ? (accent === 'green' ? 'linear-gradient(135deg, #22c55e, #4ade80)' : 'linear-gradient(135deg, #4f7cff, #38cfff)')
            : 'rgba(160,170,220,0.35)',
          boxShadow: checked ? `0 3px 12px ${accent === 'green' ? 'rgba(34,197,94,0.35)' : 'rgba(79,124,255,0.35)'}` : 'none',
        }}>
        <span className={`absolute top-1 w-4 h-4 rounded-full transition-all duration-250 shadow-sm ${checked ? 'left-6' : 'left-1'}`} style={{ background: 'var(--card-border)' }} />
      </button>
      {label}
    </label>
  );
}
