import { useState, useEffect, useRef, useCallback } from 'react';
import { derivAPI } from '@/lib/derivApi';
import { MARKETS, DIGIT_COLORS, STRATEGIES } from '@/lib/derivTypes';
import { analyzeMarket } from '@/lib/analysis';
import type { MarketSymbol, Tick, MarketAnalysis, Digit, DigitStat } from '@/lib/derivTypes';
import {
  X, Activity, BarChart3, Zap, TrendingUp, TrendingDown, Target,
  DollarSign, ArrowUpDown, Radio, ChevronRight,
} from 'lucide-react';

interface Props {
  open: boolean;
  onClose: () => void;
}

interface MarketSnapshot {
  symbol: MarketSymbol;
  name: string;
  price: number;
  lastDigit: Digit;
  ticks: Tick[];
  analysis: MarketAnalysis | null;
  loading: boolean;
}

export function MarketDrawer({ open, onClose }: Props) {
  const [snapshots, setSnapshots] = useState<Map<MarketSymbol, MarketSnapshot>>(new Map());
  const [selectedSymbol, setSelectedSymbol] = useState<MarketSymbol | null>(null);
  const ticksRef = useRef<Map<MarketSymbol, Tick[]>>(new Map());
  const unsubRef = useRef<(() => void)[]>([]);

  const updateSnapshot = useCallback((symbol: MarketSymbol) => {
    const ticks = ticksRef.current.get(symbol) || [];
    if (ticks.length < 10) return;
    const analysis = analyzeMarket(symbol, ticks);
    const lastTick = ticks[ticks.length - 1];
    setSnapshots((prev) => {
      const next = new Map(prev);
      const existing = next.get(symbol);
      next.set(symbol, {
        symbol,
        name: MARKETS.find((m) => m.symbol === symbol)?.display_name ?? symbol,
        price: lastTick.quote,
        lastDigit: lastTick.digit,
        ticks: ticks.slice(-50),
        analysis,
        loading: false,
      });
      return next;
    });
  }, []);

  useEffect(() => {
    if (!open) return;

    MARKETS.forEach(async (m) => {
      if (!ticksRef.current.has(m.symbol)) {
        ticksRef.current.set(m.symbol, []);
        setSnapshots((prev) => {
          const next = new Map(prev);
          next.set(m.symbol, {
            symbol: m.symbol, name: m.display_name, price: 0, lastDigit: 0,
            ticks: [], analysis: null, loading: true,
          });
          return next;
        });
        try {
          const history = await derivAPI.getTicksHistory(m.symbol, 500);
          ticksRef.current.set(m.symbol, history);
          updateSnapshot(m.symbol);
        } catch { /* ignore */ }
      } else {
        updateSnapshot(m.symbol);
      }
      derivAPI.subscribeTicks(m.symbol);
      const off = derivAPI.onTick(m.symbol, (_s, tick) => {
        const arr = ticksRef.current.get(m.symbol) || [];
        arr.push(tick);
        if (arr.length > 600) arr.shift();
        ticksRef.current.set(m.symbol, arr);
        updateSnapshot(m.symbol);
      });
      unsubRef.current.push(off);
    });

    return () => {
      unsubRef.current.forEach((off) => off());
      unsubRef.current = [];
      MARKETS.forEach((m) => derivAPI.unsubscribeTicks(m.symbol));
    };
  }, [open, updateSnapshot]);

  const sortedSnapshots = Array.from(snapshots.values()).sort((a, b) => {
    const aPower = a.analysis?.overUnder.dominantPercent ?? 0;
    const bPower = b.analysis?.overUnder.dominantPercent ?? 0;
    return bPower - aPower;
  });

  const selected = selectedSymbol ? snapshots.get(selectedSymbol) : null;

  if (!open) return null;

  return (
    <>
      {/* Backdrop */}
      <div
        className="fixed inset-0 z-40 transition-opacity"
        style={{ background: 'rgba(0,0,0,0.4)', backdropFilter: 'blur(4px)' }}
        onClick={onClose}
      />

      {/* Drawer */}
      <div
        className="fixed top-0 right-0 bottom-0 z-50 w-full max-w-md overflow-y-auto animate-slide-in-right"
        style={{
          background: 'var(--bg-surface)',
          backdropFilter: 'blur(24px)',
          borderLeft: '1px solid var(--card-border)',
          boxShadow: '-12px 0 40px rgba(0,0,0,0.2)',
        }}
      >
        {/* Header */}
        <div className="sticky top-0 z-10 px-5 py-4 flex items-center justify-between"
          style={{ background: 'var(--header-bg)', backdropFilter: 'blur(20px)', borderBottom: '1px solid var(--header-border)' }}>
          <div className="flex items-center gap-2">
            <div className="w-9 h-9 rounded-2xl btn-gradient flex items-center justify-center">
              <Radio className="w-4 h-4 text-white" />
            </div>
            <div>
              <p className="text-sm font-extrabold" style={{ color: 'var(--text-primary)' }}>Market Signals</p>
              <p className="text-[10px]" style={{ color: 'var(--text-muted)' }}>Live WebSocket data</p>
            </div>
          </div>
          <button onClick={onClose}
            className="w-9 h-9 rounded-2xl flex items-center justify-center transition-all"
            style={{ background: 'var(--pill-bg)', border: '1px solid var(--pill-border)' }}>
            <X className="w-4 h-4" style={{ color: 'var(--text-secondary)' }} />
          </button>
        </div>

        <div className="p-4 space-y-3">
          {sortedSnapshots.length === 0 && (
            <div className="glass-card p-8 text-center">
              <Activity className="w-8 h-8 mx-auto mb-3 animate-pulse" style={{ color: 'var(--accent)' }} />
              <p className="text-sm font-semibold" style={{ color: 'var(--text-secondary)' }}>Connecting to WebSocket…</p>
              <p className="text-xs mt-1" style={{ color: 'var(--text-muted)' }}>Fetching market data from Deriv</p>
            </div>
          )}

          {/* Market cards */}
          {sortedSnapshots.map((snap) => {
            const ou = snap.analysis?.overUnder;
            const isStrong = ou?.isStrongSignal;
            const isSelected = selectedSymbol === snap.symbol;
            return (
              <div key={snap.symbol}
                className="glass-card p-4 cursor-pointer transition-all hover:scale-[1.01]"
                style={isStrong ? { boxShadow: '0 0 20px rgba(79,124,255,0.2)' } : {}}
                onClick={() => setSelectedSymbol(isSelected ? null : snap.symbol)}>
                <div className="flex items-center justify-between mb-2">
                  <div className="flex items-center gap-2">
                    <span className="w-2 h-2 rounded-full animate-pulse-dot" style={{ background: 'var(--accent-2)' }} />
                    <span className="text-sm font-bold" style={{ color: 'var(--text-primary)' }}>{snap.name}</span>
                  </div>
                  {isStrong && (
                    <span className="glass-pill gradient-text font-bold flex items-center gap-1">
                      <Zap className="w-3 h-3" /> SIGNAL
                    </span>
                  )}
                </div>

                <div className="flex items-center justify-between">
                  <div>
                    <p className="text-[10px]" style={{ color: 'var(--text-muted)' }}>Price</p>
                    <p className="text-lg font-extrabold" style={{ color: 'var(--text-primary)' }}>
                      {snap.loading ? '—' : snap.price.toFixed(snap.analysis?.ticks[0]?.pip_size ?? 2)}
                    </p>
                  </div>
                  <div className="text-right">
                    <p className="text-[10px]" style={{ color: 'var(--text-muted)' }}>Last Digit</p>
                    <div className="w-10 h-10 rounded-xl flex items-center justify-center text-xl font-extrabold"
                      style={{ background: `${DIGIT_COLORS[snap.lastDigit]}20`, border: `1.5px solid ${DIGIT_COLORS[snap.lastDigit]}50`, color: DIGIT_COLORS[snap.lastDigit] }}>
                      {snap.loading ? '—' : snap.lastDigit}
                    </div>
                  </div>
                </div>

                {ou && (
                  <div className="mt-3 grid grid-cols-2 gap-2">
                    <div className="neu-inset rounded-xl p-2">
                      <p className="text-[9px] font-semibold" style={{ color: 'var(--text-muted)' }}>OVER (5-9)</p>
                      <p className="text-sm font-bold" style={{ color: 'var(--accent-2)' }}>{ou.overPercent.toFixed(1)}%</p>
                    </div>
                    <div className="neu-inset rounded-xl p-2">
                      <p className="text-[9px] font-semibold" style={{ color: 'var(--text-muted)' }}>UNDER (0-4)</p>
                      <p className="text-sm font-bold" style={{ color: 'var(--accent)' }}>{ou.underPercent.toFixed(1)}%</p>
                    </div>
                  </div>
                )}

                {/* Mini digit tick stream */}
                {snap.ticks.length > 0 && (
                  <div className="mt-3">
                    <p className="text-[9px] font-semibold mb-1.5" style={{ color: 'var(--text-muted)' }}>Last 10 Digits</p>
                    <div className="flex gap-1">
                      {snap.ticks.slice(-10).map((t, i) => (
                        <div key={i} className="w-6 h-6 rounded-lg flex items-center justify-center text-xs font-bold"
                          style={{
                            background: i === 9 ? `${DIGIT_COLORS[t.digit]}25` : `${DIGIT_COLORS[t.digit]}12`,
                            border: i === 9 ? `1px solid ${DIGIT_COLORS[t.digit]}50` : 'none',
                            color: DIGIT_COLORS[t.digit],
                          }}>
                          {t.digit}
                        </div>
                      ))}
                    </div>
                  </div>
                )}

                {/* Expanded detail */}
                {isSelected && snap.analysis && (
                  <div className="mt-4 pt-4 space-y-3" style={{ borderTop: '1px solid var(--pill-border)' }}>
                    {/* Digit distribution mini */}
                    <div>
                      <p className="text-[9px] font-semibold mb-2" style={{ color: 'var(--text-muted)' }}>DIGIT DISTRIBUTION</p>
                      <div className="grid grid-cols-10 gap-1">
                        {snap.analysis.digitDistribution.map((d) => {
                          const maxCount = Math.max(...snap.analysis!.digitDistribution.map((x) => x.count), 1);
                          const height = Math.max((d.count / maxCount) * 36, 3);
                          return (
                            <div key={d.digit} className="flex flex-col items-center">
                              <div className="w-full h-9 flex items-end rounded neu-inset p-0.5">
                                <div className="w-full rounded" style={{ height: `${height}px`, background: DIGIT_COLORS[d.digit], opacity: d.percentage > 12 ? 1 : 0.5 }} />
                              </div>
                              <span className="text-[8px] mt-0.5 font-bold" style={{ color: DIGIT_COLORS[d.digit] }}>{d.digit}</span>
                            </div>
                          );
                        })}
                      </div>
                    </div>

                    {/* Signal summary */}
                    <div className="grid grid-cols-2 gap-2">
                      <SignalMini icon={ArrowUpDown} label="O/U" side={snap.analysis.overUnder.dominantSide} signal={snap.analysis.overUnder.isStrongSignal} />
                      <SignalMini icon={TrendingUp} label="R/F" side={snap.analysis.riseFall.dominantSide} signal={snap.analysis.riseFall.isSignal} />
                      <SignalMini icon={Target} label="Match" side={`D${snap.analysis.matches.hottestDigit}`} signal={snap.analysis.matches.isSignal} />
                      <SignalMini icon={BarChart3} label="Diff" side={`D${snap.analysis.differs.coldestDigit}`} signal={snap.analysis.differs.isSignal} />
                    </div>

                    {/* Full tick stream */}
                    <div>
                      <p className="text-[9px] font-semibold mb-1.5" style={{ color: 'var(--text-muted)' }}>TICK STREAM (last 20)</p>
                      <div className="flex flex-wrap gap-1">
                        {snap.ticks.slice(-20).map((t, i) => (
                          <div key={i} className="px-1.5 py-0.5 rounded-md text-[10px] font-bold"
                            style={{ background: 'var(--row-bg)', color: DIGIT_COLORS[t.digit] }}>
                            {t.digit}
                          </div>
                        ))}
                      </div>
                    </div>
                  </div>
                )}

                <div className="flex items-center justify-center mt-2">
                  <ChevronRight className={`w-3.5 h-3.5 transition-transform ${isSelected ? 'rotate-90' : ''}`} style={{ color: 'var(--text-muted)' }} />
                </div>
              </div>
            );
          })}
        </div>
      </div>
    </>
  );
}

function SignalMini({ icon: Icon, label, side, signal }: { icon: any; label: string; side: string; signal: boolean }) {
  return (
    <div className="neu-inset rounded-xl p-2 flex items-center gap-2">
      <Icon className="w-3.5 h-3.5" style={{ color: signal ? 'var(--accent)' : 'var(--text-muted)' }} />
      <div>
        <p className="text-[9px] font-semibold" style={{ color: 'var(--text-muted)' }}>{label}</p>
        <p className="text-xs font-bold" style={{ color: signal ? 'var(--accent)' : 'var(--text-secondary)' }}>{side}</p>
      </div>
    </div>
  );
}
