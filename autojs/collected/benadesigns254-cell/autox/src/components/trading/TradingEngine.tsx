import { useState, useEffect, useCallback, useMemo } from 'react';
import { useDerivConnection, useMarketAnalysis } from '@/hooks/useDeriv';
import { MARKETS, STRATEGIES } from '@/lib/derivTypes';
import type { MarketSymbol, StrategyType, TradeRecord } from '@/lib/derivTypes';
import { DigitDistribution, LastDigitsCards, LastDigitLineGraph } from './AnalyticsCharts';
import { OverUnderPanel } from './OverUnderPanel';
import { EvenOddPanel, RiseFallPanel, DiffersPanel, MatchesPanel, HighLowPanel } from './StrategyPanels';
import { TradingConsole } from './TradingConsole';
import { HourlyEngine } from './HourlyEngine';
import { MarketDrawer } from './MarketDrawer';
import {
  Activity, ArrowUpDown, Divide, Diff, Target, TrendingUp, ChevronsUpDown,
  Wifi, WifiOff, Shield, AlertCircle, Layers, Clock, BarChart2, Home, Plus, Bookmark, User,
  Sun, Moon, Radio,
} from 'lucide-react';

const STRATEGY_ICONS: Record<string, any> = {
  ArrowUpDown, Divide, Diff, Target, TrendingUp, ChevronsUpDown,
};

interface Props {
  authToken: string | null;
  theme: 'light' | 'dark';
  onToggleTheme: () => void;
}

export function TradingEngine({ authToken, theme, onToggleTheme }: Props) {
  const { status, balance, currency } = useDerivConnection();
  const [drawerOpen, setDrawerOpen] = useState(false);
  const [autoSwitch, setAutoSwitch] = useState(true);
  const [selectedMarket, setSelectedMarket] = useState<MarketSymbol>('R_100');
  const [strategy, setStrategy] = useState<StrategyType>('OVER_UNDER');
  const [mainTab, setMainTab] = useState<'main' | 'hourly'>('main');
  const [bottomTab, setBottomTab] = useState<'home' | 'analysis' | 'trade' | 'signals' | 'account'>('home');
  const [trades, setTrades] = useState<TradeRecord[]>([]);
  const [recoveryEnabled, setRecoveryEnabled] = useState(false);
  const [recoveryLosses, setRecoveryLosses] = useState(3);
  const [recoveryMarket, setRecoveryMarket] = useState<MarketSymbol>('R_100');

  const allSymbols = useMemo(() => MARKETS.map((m) => m.symbol), []);
  const { analyses, activeSymbol, setActiveSymbol, getBestMarket } = useMarketAnalysis(
    autoSwitch ? null : selectedMarket, autoSwitch, allSymbols
  );

  useEffect(() => {
    if (autoSwitch) {
      const best = getBestMarket();
      if (best) setActiveSymbol(best.symbol);
    }
  }, [autoSwitch, getBestMarket, setActiveSymbol]);

  const onTradeComplete = useCallback((record: TradeRecord) => {
    setTrades((prev) => [...prev, record]);
  }, []);

  const displaySymbol = activeSymbol || selectedMarket;
  const analysis = analyses.get(displaySymbol);
  const isAuthorized = status === 'authorized';
  const consecutiveLosses = trades.filter((t) => t.result === 'LOSS').length;
  const totalProfit = trades.reduce((s, t) => s + t.profit, 0);
  const winRate = trades.length ? Math.round((trades.filter((t) => t.result === 'WIN').length / trades.length) * 100) : 0;

  const marketName = MARKETS.find((m) => m.symbol === displaySymbol)?.display_name ?? displaySymbol;

  const showAnalytics = bottomTab === 'home' || bottomTab === 'analysis';
  const showAnalysisOnly = bottomTab === 'analysis';
  const showTrade = bottomTab === 'trade';
  const showSignals = bottomTab === 'signals';
  const showAccount = bottomTab === 'account';

  return (
    <div className="min-h-screen pb-28 relative">
      {/* Header */}
      <header className="sticky top-0 z-30 backdrop-blur-2xl border-b"
        style={{ background: 'var(--header-bg)', borderColor: 'var(--header-border)', boxShadow: 'var(--header-shadow)' }}>
        <div className="max-w-6xl mx-auto px-4 py-3 flex items-center justify-between gap-3">
          <div className="flex items-center gap-3">
            <div className="w-10 h-10 rounded-2xl btn-gradient flex items-center justify-center">
              <Activity className="w-5 h-5 text-white" />
            </div>
            <div>
              <p className="text-[10px] font-semibold uppercase tracking-widest" style={{ color: 'var(--text-muted)' }}>Dashboard</p>
              <h1 className="text-base font-extrabold leading-none" style={{ color: 'var(--text-primary)' }}>Trading Engine</h1>
            </div>
          </div>
          <div className="flex items-center gap-2">
            <button
              onClick={() => setDrawerOpen(true)}
              className="w-9 h-9 rounded-2xl flex items-center justify-center transition-all hover:scale-105"
              style={{ background: 'var(--pill-bg)', border: '1px solid var(--pill-border)' }}
              title="Market Signals Drawer"
            >
              <Radio className="w-4 h-4" style={{ color: 'var(--accent)' }} />
            </button>
            <button
              onClick={onToggleTheme}
              className="w-9 h-9 rounded-2xl flex items-center justify-center transition-all hover:scale-105"
              style={{ background: 'var(--pill-bg)', border: '1px solid var(--pill-border)' }}
              title="Toggle dark / light mode"
            >
              {theme === 'dark'
                ? <Sun className="w-4 h-4" style={{ color: '#f59e0b' }} />
                : <Moon className="w-4 h-4" style={{ color: '#4f7cff' }} />
              }
            </button>
            <span className={`glass-pill flex items-center gap-1.5 ${isAuthorized ? 'text-green-600' : ''}`} style={!isAuthorized ? { color: 'var(--text-muted)' } : {}}>
              {isAuthorized
                ? <><Wifi className="w-3 h-3" /> Connected</>
                : <><WifiOff className="w-3 h-3" /> {status}</>
              }
            </span>
            {isAuthorized && (
              <span className="glass-pill" style={{ color: 'var(--text-secondary)' }}>
                <span style={{ color: 'var(--text-muted)' }}>Bal: </span>
                <span className="font-bold" style={{ color: 'var(--text-primary)' }}>{balance.toFixed(2)}</span>
                <span className="ml-1" style={{ color: 'var(--text-muted)' }}>{currency}</span>
              </span>
            )}
          </div>
        </div>

        {/* Main tabs */}
        <div className="max-w-6xl mx-auto px-4 pb-3 flex items-center gap-2">
          <TabPill active={mainTab === 'main'} onClick={() => setMainTab('main')}>
            <Layers className="w-3.5 h-3.5" /> Main Engine
          </TabPill>
          <TabPill active={mainTab === 'hourly'} onClick={() => setMainTab('hourly')}>
            <Clock className="w-3.5 h-3.5" /> Hourly Engine
          </TabPill>
        </div>
      </header>

      {/* Auth notice */}
      {!authToken && (
        <div className="max-w-6xl mx-auto px-4 mt-5">
          <div className="glass-card p-4 flex items-start gap-3" style={{ borderColor: 'rgba(245,158,11,0.3)', background: 'rgba(245,158,11,0.08)' }}>
            <div className="w-9 h-9 rounded-2xl flex items-center justify-center shrink-0" style={{ background: 'rgba(245,158,11,0.15)' }}>
              <AlertCircle className="w-5 h-5" style={{ color: '#f59e0b' }} />
            </div>
            <p className="text-sm" style={{ color: '#f59e0b' }}>
              No login token detected — read-only mode. To trade, pass <strong>?token=YOUR_TOKEN</strong> in the URL.
            </p>
          </div>
        </div>
      )}

      <main className="max-w-6xl mx-auto px-4 py-5">
        {mainTab === 'hourly' ? (
          <HourlyEngine balance={balance} authToken={authToken} onTradeComplete={onTradeComplete} trades={trades} />
        ) : (
          <>
            {/* Stats bar */}
            <div className="grid grid-cols-2 sm:grid-cols-4 gap-4 mb-5">
              <StatCard label="Total Trades" value={trades.length} color="blue" />
              <StatCard label="Win Rate" value={`${winRate}%`} color="cyan" />
              <StatCard label="Profit / Loss" value={`$${totalProfit.toFixed(2)}`} color={totalProfit >= 0 ? 'green' : 'red'} />
              <StatCard label="Active Market" value={marketName} color="purple" />
            </div>

            {/* Market + strategy selector */}
            {(showAnalytics || showSignals) && (
              <div className="space-y-4 mb-5">
                <div className="glass-card p-5">
                  <div className="flex items-center justify-between flex-wrap gap-3">
                    <div className="flex items-center gap-4 flex-wrap">
                      <label className="text-xs font-semibold block" style={{ color: 'var(--text-secondary)' }}>
                        <span className="mb-1 block">Market</span>
                        <select
                          value={selectedMarket}
                          onChange={(e) => { setSelectedMarket(e.target.value as MarketSymbol); setActiveSymbol(e.target.value as MarketSymbol); }}
                          disabled={autoSwitch}
                          className="glass-input disabled:opacity-40 pr-8"
                          style={{ backgroundImage: `url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath d='M1 1l5 5 5-5' stroke='%235a6080' stroke-width='1.5' fill='none' stroke-linecap='round'/%3E%3C/svg%3E")`, backgroundRepeat: 'no-repeat', backgroundPosition: 'right 10px center' }}
                        >
                          {MARKETS.map((m) => <option key={m.symbol} value={m.symbol}>{m.display_name}</option>)}
                        </select>
                      </label>
                      <label className="flex items-center gap-2 text-xs font-semibold cursor-pointer mt-5" style={{ color: 'var(--text-secondary)' }}>
                        <Toggle checked={autoSwitch} onChange={setAutoSwitch} />
                        Auto-switch best market
                      </label>
                    </div>
                    {autoSwitch && analysis && (
                      <span className="glass-pill gradient-text font-bold">
                        Best: {marketName}
                      </span>
                    )}
                  </div>
                </div>

                {/* Strategy pills */}
                <div className="glass-card p-5">
                  <p className="section-label mb-3">Select Strategy</p>
                  <div className="flex flex-wrap gap-2">
                    {STRATEGIES.map((s) => {
                      const Icon = STRATEGY_ICONS[s.icon] || Activity;
                      const active = strategy === s.id;
                      return (
                        <button
                          key={s.id}
                          onClick={() => setStrategy(s.id)}
                          className={`flex items-center gap-2 px-4 py-2.5 text-xs font-semibold transition-all duration-250 ${active ? 'tab-active' : 'btn-ghost'}`}
                          style={active ? {} : { borderRadius: '999px' }}
                        >
                          <Icon className="w-3.5 h-3.5" />
                          {s.label}
                        </button>
                      );
                    })}
                  </div>
                </div>
              </div>
            )}

            {/* Analysis tab — focused analysis tools */}
            {showAnalysisOnly && (
              <div className="space-y-5">
                {!analysis ? (
                  <LoadingPlaceholder />
                ) : (
                  <>
                    {/* Full-width Digit Distribution */}
                    <DigitDistribution distribution={analysis.digitDistribution} />
                    {/* Side-by-side: Line Chart + Last N Digits */}
                    <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
                      <LastDigitLineGraph digits={analysis.lastDigits} />
                      <LastDigitsCards digits={analysis.lastDigits} />
                    </div>
                    {strategy === 'OVER_UNDER' && <OverUnderPanel analysis={analysis} />}
                    {strategy === 'EVEN_ODD' && <EvenOddPanel analysis={analysis} />}
                    {strategy === 'RISE_FALL' && <RiseFallPanel analysis={analysis} />}
                    {strategy === 'DIFFERS' && <DiffersPanel analysis={analysis} />}
                    {strategy === 'MATCHES' && <MatchesPanel analysis={analysis} />}
                    {strategy === 'HIGH_LOW' && <HighLowPanel analysis={analysis} />}
                  </>
                )}
              </div>
            )}

            {/* Home tab — overview with stats + strategy panels */}
            {showAnalytics && !showAnalysisOnly && (
              <div className="space-y-5">
                {!analysis ? (
                  <LoadingPlaceholder />
                ) : (
                  <>
                    {/* Full-width Digit Distribution */}
                    <DigitDistribution distribution={analysis.digitDistribution} />
                    {/* Side-by-side: Line Chart + Last N Digits */}
                    <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
                      <LastDigitLineGraph digits={analysis.lastDigits} />
                      <LastDigitsCards digits={analysis.lastDigits} />
                    </div>
                    {strategy === 'OVER_UNDER' && <OverUnderPanel analysis={analysis} />}
                    {strategy === 'EVEN_ODD' && <EvenOddPanel analysis={analysis} />}
                    {strategy === 'RISE_FALL' && <RiseFallPanel analysis={analysis} />}
                    {strategy === 'DIFFERS' && <DiffersPanel analysis={analysis} />}
                    {strategy === 'MATCHES' && <MatchesPanel analysis={analysis} />}
                    {strategy === 'HIGH_LOW' && <HighLowPanel analysis={analysis} />}
                  </>
                )}
              </div>
            )}

            {showTrade && (
              <div className="space-y-4">
                <RecoveryPanel
                  enabled={recoveryEnabled} setEnabled={setRecoveryEnabled}
                  losses={recoveryLosses} setLosses={setRecoveryLosses}
                  market={recoveryMarket} setMarket={setRecoveryMarket}
                  consecutiveLosses={consecutiveLosses}
                />
                <TradingConsole
                  defaultMarket={displaySymbol} balance={balance}
                  onTradeComplete={onTradeComplete} trades={trades} authToken={authToken}
                />
              </div>
            )}

            {showSignals && analysis && (
              <SignalsOverview analysis={analysis} strategy={strategy} />
            )}

            {showAccount && (
              <AccountPanel balance={balance} currency={currency} isAuthorized={isAuthorized} trades={trades} />
            )}
          </>
        )}
      </main>

      <MarketDrawer open={drawerOpen} onClose={() => setDrawerOpen(false)} />

      {/* Bottom Nav bar */}
      <nav className="fixed bottom-0 left-0 right-0 z-30 px-4 pb-safe">
        <div className="max-w-md mx-auto mb-4">
          <div className="glass-card px-3 py-3 flex items-center justify-around"
            style={{ background: 'var(--card-bg)', backdropFilter: 'blur(24px)' }}>
            <NavItem icon={Home} label="Home" active={bottomTab === 'home'} onClick={() => setBottomTab('home')} />
            <NavItem icon={BarChart2} label="Analysis" active={bottomTab === 'analysis'} onClick={() => setBottomTab('analysis')} />
            <NavItemCenter onClick={() => setBottomTab('trade')} active={bottomTab === 'trade'} />
            <NavItem icon={Bookmark} label="Signals" active={bottomTab === 'signals'} onClick={() => setBottomTab('signals')} />
            <NavItem icon={User} label="Account" active={bottomTab === 'account'} onClick={() => setBottomTab('account')} />
          </div>
        </div>
      </nav>
    </div>
  );
}

/* ── Sub-components ── */

function TabPill({ active, onClick, children }: { active: boolean; onClick: () => void; children: React.ReactNode }) {
  return (
    <button
      onClick={onClick}
      className={`flex items-center gap-1.5 px-5 py-2 text-xs font-semibold transition-all duration-250 ${active ? 'tab-active' : 'tab-inactive'}`}
    >
      {children}
    </button>
  );
}

function StatCard({ label, value, color }: { label: string; value: string | number; color: 'blue' | 'cyan' | 'green' | 'red' | 'purple' }) {
  const gradients = {
    blue: 'linear-gradient(135deg, #4f7cff, #38cfff)',
    cyan: 'linear-gradient(135deg, #38cfff, #4f7cff)',
    green: 'linear-gradient(135deg, #22c55e, #4ade80)',
    red: 'linear-gradient(135deg, #ef4444, #f87171)',
    purple: 'linear-gradient(135deg, #a78bfa, #818cf8)',
  };
  const shadows = {
    blue: 'rgba(79,124,255,0.25)', cyan: 'rgba(56,207,255,0.25)',
    green: 'rgba(34,197,94,0.25)', red: 'rgba(239,68,68,0.25)', purple: 'rgba(167,139,250,0.25)',
  };
  return (
    <div className="glass-card p-4 animate-float-in">
      <p className="section-label mb-2">{label}</p>
      <p className="text-xl font-extrabold" style={{ background: gradients[color], WebkitBackgroundClip: 'text', WebkitTextFillColor: 'transparent', backgroundClip: 'text', filter: `drop-shadow(0 1px 4px ${shadows[color]})` }}>
        {value}
      </p>
    </div>
  );
}

function NavItem({ icon: Icon, label, active, onClick }: { icon: any; label: string; active: boolean; onClick: () => void }) {
  return (
    <button onClick={onClick} className="flex flex-col items-center gap-1 px-3 py-1 transition-all">
      <Icon className={`w-5 h-5 transition-all ${active ? 'text-accent' : ''}`}
        style={active
          ? { filter: 'drop-shadow(0 2px 6px rgba(79,124,255,0.5))' }
          : { color: 'var(--text-muted)' }} />
      <span className={`text-[9px] font-semibold ${active ? 'gradient-text' : ''}`} style={!active ? { color: 'var(--text-muted)' } : {}}>{label}</span>
    </button>
  );
}

function NavItemCenter({ onClick, active }: { onClick: () => void; active: boolean }) {
  return (
    <button onClick={onClick} className="flex flex-col items-center gap-1 -mt-5">
      <span className={`w-13 h-13 rounded-full flex items-center justify-center btn-gradient transition-all ${active ? 'scale-110' : ''}`}
        style={{ width: 52, height: 52, boxShadow: '0 8px 24px rgba(79,124,255,0.4)' }}>
        <Plus className="w-6 h-6 text-white" />
      </span>
      <span className={`text-[9px] font-semibold mt-0.5 ${active ? 'gradient-text' : ''}`} style={!active ? { color: 'var(--text-muted)' } : {}}>Trade</span>
    </button>
  );
}

function LoadingPlaceholder() {
  return (
    <div className="glass-card p-16 flex flex-col items-center justify-center">
      <div className="w-14 h-14 rounded-full btn-gradient flex items-center justify-center mb-4 animate-pulse">
        <Activity className="w-7 h-7 text-white" />
      </div>
      <p className="font-semibold" style={{ color: 'var(--text-secondary)' }}>Loading market data…</p>
      <p className="text-xs mt-1" style={{ color: 'var(--text-muted)' }}>Fetching live ticks from Deriv</p>
    </div>
  );
}

import type { MarketAnalysis } from '@/lib/derivTypes';

function SignalsOverview({ analysis, strategy }: { analysis: MarketAnalysis; strategy: StrategyType }) {
  const ou = analysis.overUnder;
  const eo = analysis.evenOdd;
  const rf = analysis.riseFall;
  const df = analysis.differs;
  const mt = analysis.matches;

  const signals = [
    { label: 'Over/Under', side: ou.dominantSide, signal: ou.isStrongSignal, confidence: ou.dominantPercent },
    { label: 'Even/Odd', side: eo.dominantSide, signal: eo.isSignal, confidence: eo.evenPercent > eo.oddPercent ? eo.evenPercent : eo.oddPercent },
    { label: 'Rise/Fall', side: rf.dominantSide, signal: rf.isSignal, confidence: rf.risePercent > rf.fallPercent ? rf.risePercent : rf.fallPercent },
    { label: 'Differs', side: `Digit ${df.coldestDigit}`, signal: df.isSignal, confidence: 100 - df.coldestPercent * 10 },
    { label: 'Matches', side: `Digit ${mt.hottestDigit}`, signal: mt.isSignal, confidence: mt.hottestPercent * 5 },
  ];

  return (
    <div className="space-y-3">
      <p className="section-label">All Strategy Signals</p>
      {signals.map((s) => (
        <div key={s.label} className={`glass-card p-4 flex items-center justify-between ${s.signal ? 'glow-blue' : ''}`}
          style={s.signal ? { background: 'rgba(79,124,255,0.06)' } : {}}>
          <div>
            <p className="text-xs font-bold" style={{ color: 'var(--text-primary)' }}>{s.label}</p>
            <p className="text-xs mt-0.5" style={{ color: 'var(--text-muted)' }}>{s.side}</p>
          </div>
          <div className="flex items-center gap-3">
            <CircleProgress value={Math.min(s.confidence, 100)} size={44} />
            {s.signal
              ? <span className="glass-pill gradient-text font-bold">SIGNAL</span>
              : <span className="glass-pill" style={{ color: 'var(--text-muted)' }}>Weak</span>
            }
          </div>
        </div>
      ))}
    </div>
  );
}

export function CircleProgress({ value, size = 64 }: { value: number; size?: number }) {
  const r = (size - 8) / 2;
  const circ = 2 * Math.PI * r;
  const offset = circ * (1 - value / 100);
  return (
    <svg width={size} height={size} style={{ transform: 'rotate(-90deg)' }}>
      <defs>
        <linearGradient id="ringGrad" x1="0%" y1="0%" x2="100%" y2="0%">
          <stop offset="0%" stopColor="#4f7cff" />
          <stop offset="100%" stopColor="#38cfff" />
        </linearGradient>
      </defs>
      <circle cx={size / 2} cy={size / 2} r={r} fill="none" strokeWidth="5" className="ring-track" />
      <circle cx={size / 2} cy={size / 2} r={r} fill="none" strokeWidth="5" className="ring-fill"
        strokeDasharray={circ} strokeDashoffset={offset} />
      <text x={size / 2} y={size / 2} textAnchor="middle" dominantBaseline="middle"
        style={{ transform: 'rotate(90deg)', transformOrigin: `${size / 2}px ${size / 2}px`, fontSize: size > 50 ? 13 : 10, fontWeight: 700, fill: '#4f7cff' }}>
        {Math.round(value)}%
      </text>
    </svg>
  );
}

function Toggle({ checked, onChange }: { checked: boolean; onChange: (v: boolean) => void }) {
  return (
    <button type="button" onClick={() => onChange(!checked)}
      className="w-11 h-6 rounded-full relative transition-all duration-250"
      style={{ background: checked ? 'linear-gradient(135deg, #4f7cff, #38cfff)' : 'rgba(160,170,220,0.35)', boxShadow: checked ? '0 3px 12px rgba(79,124,255,0.35)' : 'none' }}>
      <span className={`absolute top-1 w-4 h-4 rounded-full transition-all duration-250 shadow-sm ${checked ? 'left-6' : 'left-1'}`} style={{ background: 'var(--card-border)' }} />
    </button>
  );
}

function RecoveryPanel({ enabled, setEnabled, losses, setLosses, market, setMarket, consecutiveLosses }: {
  enabled: boolean; setEnabled: (v: boolean) => void;
  losses: number; setLosses: (v: number) => void;
  market: MarketSymbol; setMarket: (v: MarketSymbol) => void;
  consecutiveLosses: number;
}) {
  const triggered = enabled && consecutiveLosses >= losses;
  return (
    <div className={`glass-card p-5 transition-all ${triggered ? 'glow-red' : ''}`}
      style={triggered ? { background: 'rgba(239,68,68,0.06)', borderColor: 'rgba(239,68,68,0.3)' } : {}}>
      <div className="flex items-center justify-between flex-wrap gap-3">
        <div className="flex items-center gap-3">
          <div className="w-9 h-9 rounded-2xl flex items-center justify-center"
            style={{ background: triggered ? 'rgba(239,68,68,0.15)' : 'rgba(79,124,255,0.1)' }}>
            <Shield className={`w-4 h-4 ${triggered ? 'text-red-500' : 'text-accent'}`} />
          </div>
          <div>
            <p className="text-sm font-bold" style={{ color: 'var(--text-primary)' }}>Recovery Mode</p>
            <p className="text-xs" style={{ color: 'var(--text-muted)' }}>Auto-switch market on consecutive losses</p>
          </div>
        </div>
        <Toggle checked={enabled} onChange={setEnabled} />
      </div>
      {enabled && (
        <div className="grid grid-cols-2 gap-3 mt-4">
          <label className="text-xs font-semibold block" style={{ color: 'var(--text-secondary)' }}>
            <span className="mb-1.5 block">Trigger after X losses</span>
            <input type="number" min={1} value={losses} onChange={(e) => setLosses(parseInt(e.target.value) || 1)} className="glass-input w-full" />
          </label>
          <label className="text-xs font-semibold block" style={{ color: 'var(--text-secondary)' }}>
            <span className="mb-1.5 block">Recovery market</span>
            <select value={market} onChange={(e) => setMarket(e.target.value as MarketSymbol)} className="glass-input w-full pr-8"
              style={{ backgroundImage: `url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath d='M1 1l5 5 5-5' stroke='%235a6080' stroke-width='1.5' fill='none' stroke-linecap='round'/%3E%3C/svg%3E")`, backgroundRepeat: 'no-repeat', backgroundPosition: 'right 10px center' }}>
              {MARKETS.map((m) => <option key={m.symbol} value={m.symbol}>{m.display_name}</option>)}
            </select>
          </label>
        </div>
      )}
      {triggered && (
        <div className="mt-4 text-sm font-semibold text-red-600 flex items-center gap-2 rounded-2xl p-3"
          style={{ background: 'rgba(239,68,68,0.1)' }}>
          <AlertCircle className="w-4 h-4 shrink-0" />
          Recovery triggered! Switch to {MARKETS.find((m) => m.symbol === market)?.display_name}.
        </div>
      )}
    </div>
  );
}

function AccountPanel({ balance, currency, isAuthorized, trades }: {
  balance: number; currency: string; isAuthorized: boolean; trades: TradeRecord[];
}) {
  const wins = trades.filter((t) => t.result === 'WIN').length;
  const losses = trades.filter((t) => t.result === 'LOSS').length;
  const profit = trades.reduce((s, t) => s + t.profit, 0);
  return (
    <div className="space-y-4">
      <div className="glass-card p-6 text-center" style={{ background: 'linear-gradient(135deg, rgba(79,124,255,0.10), rgba(56,207,255,0.06))' }}>
        <div className="w-16 h-16 rounded-full btn-gradient flex items-center justify-center mx-auto mb-3">
          <User className="w-8 h-8 text-white" />
        </div>
        <p className="text-xl font-extrabold" style={{ color: 'var(--text-primary)' }}>{isAuthorized ? 'Logged In' : 'Not Logged In'}</p>
        {isAuthorized && <p className="text-sm mt-1" style={{ color: 'var(--text-secondary)' }}>Balance: <span className="font-bold gradient-text">{balance.toFixed(2)} {currency}</span></p>}
      </div>
      <div className="grid grid-cols-3 gap-3">
        {[
          { label: 'Wins', value: wins, color: '#22c55e' },
          { label: 'Losses', value: losses, color: '#ef4444' },
          { label: 'P/L', value: `$${profit.toFixed(2)}`, color: profit >= 0 ? '#22c55e' : '#ef4444' },
        ].map((s) => (
          <div key={s.label} className="glass-card p-4 text-center">
            <p className="section-label mb-1">{s.label}</p>
            <p className="text-xl font-extrabold" style={{ color: s.color }}>{s.value}</p>
          </div>
        ))}
      </div>
    </div>
  );
}
