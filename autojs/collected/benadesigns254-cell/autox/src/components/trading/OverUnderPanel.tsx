import type { MarketAnalysis, OverUnderAnalysis } from '@/lib/derivTypes';
import { AlertTriangle, Zap, Target, ArrowRight } from 'lucide-react';
import { CircleProgress } from './TradingEngine';

const muted = { color: 'var(--text-muted)' } as const;
const secondary = { color: 'var(--text-secondary)' } as const;

export function OverUnderPanel({ analysis }: { analysis: MarketAnalysis }) {
  const ou: OverUnderAnalysis = analysis.overUnder;
  const overActive = ou.overPercent >= 55;
  const underActive = ou.underPercent >= 55;

  return (
    <div className="space-y-4">
      <div className="glass-card p-5">
        <div className="flex items-center justify-between mb-5">
          <p className="section-label">Over / Under Analysis</p>
          {ou.isStrongSignal && (
            <span className="glass-pill gradient-text font-bold flex items-center gap-1">
              <Zap className="w-3 h-3" /> STRONG
            </span>
          )}
        </div>

        {/* Under bar */}
        <div className="mb-5">
          <div className="flex justify-between items-center mb-2">
            <span className="text-sm font-bold flex items-center gap-2" style={{ color: underActive ? '#4f7cff' : 'var(--text-muted)' }}>
              <span className={`w-2 h-2 rounded-full ${underActive ? 'animate-pulse-dot' : ''}`} style={{ background: underActive ? '#4f7cff' : 'var(--text-muted)' }} />
              UNDER (0-4)
            </span>
            <div className="flex items-center gap-2">
              <span className="text-xs" style={muted}>{ou.underCount} ticks</span>
              <span className="text-sm font-extrabold" style={{ color: underActive ? '#4f7cff' : 'var(--text-secondary)' }}>{ou.underPercent.toFixed(1)}%</span>
            </div>
          </div>
          <div className="h-8 rounded-full overflow-hidden p-1 neu-inset">
            <div className="h-full rounded-full transition-all duration-700 flex items-center justify-end pr-3"
              style={{
                width: `${ou.underPercent}%`,
                background: underActive ? 'linear-gradient(90deg, #4f7cff, #38cfff)' : 'rgba(79,124,255,0.3)',
                boxShadow: underActive ? '0 0 12px rgba(79,124,255,0.4)' : 'none',
              }}>
              {underActive && <span className="text-[10px] text-white font-bold">{ou.underPercent.toFixed(0)}%</span>}
            </div>
          </div>
          <p className="text-xs mt-2" style={muted}>Highest under digit: <span className="font-bold text-base" style={{ color: '#4f7cff' }}>{ou.highestUnderDigit}</span></p>
        </div>

        {/* Over bar */}
        <div>
          <div className="flex justify-between items-center mb-2">
            <span className="text-sm font-bold flex items-center gap-2" style={{ color: overActive ? '#38cfff' : 'var(--text-muted)' }}>
              <span className={`w-2 h-2 rounded-full ${overActive ? 'animate-pulse-dot' : ''}`} style={{ background: overActive ? '#38cfff' : 'var(--text-muted)' }} />
              OVER (5-9)
            </span>
            <div className="flex items-center gap-2">
              <span className="text-xs" style={muted}>{ou.overCount} ticks</span>
              <span className="text-sm font-extrabold" style={{ color: overActive ? '#38cfff' : 'var(--text-secondary)' }}>{ou.overPercent.toFixed(1)}%</span>
            </div>
          </div>
          <div className="h-8 rounded-full overflow-hidden p-1 neu-inset">
            <div className="h-full rounded-full transition-all duration-700 flex items-center justify-end pr-3"
              style={{
                width: `${ou.overPercent}%`,
                background: overActive ? 'linear-gradient(90deg, #38cfff, #4f7cff)' : 'rgba(56,207,255,0.3)',
                boxShadow: overActive ? '0 0 12px rgba(56,207,255,0.4)' : 'none',
              }}>
              {overActive && <span className="text-[10px] text-white font-bold">{ou.overPercent.toFixed(0)}%</span>}
            </div>
          </div>
          <p className="text-xs mt-2" style={muted}>Highest over digit: <span className="font-bold text-base" style={{ color: '#38cfff' }}>{ou.highestOverDigit}</span></p>
        </div>
      </div>

      {/* Warning */}
      {ou.warningDigit !== null && (
        <div className="glass-card p-4 flex items-start gap-3" style={{ borderColor: 'rgba(239,68,68,0.3)', background: 'rgba(239,68,68,0.08)' }}>
          <div className="w-9 h-9 rounded-2xl flex items-center justify-center shrink-0" style={{ background: 'rgba(239,68,68,0.15)' }}>
            <AlertTriangle className="w-5 h-5 text-red-500" />
          </div>
          <div>
            <p className="text-sm font-bold text-red-500">Warning</p>
            <p className="text-xs text-red-400 mt-0.5">{ou.warningMessage}</p>
          </div>
        </div>
      )}

      {/* Signal + Entry */}
      <div className="grid grid-cols-2 gap-3">
        <div className={`glass-card p-4 ${ou.isStrongSignal ? 'glow-green' : ''}`}
          style={ou.isStrongSignal ? { background: 'rgba(34,197,94,0.08)' } : {}}>
          <div className="flex items-center gap-2 mb-2">
            <div className="w-8 h-8 rounded-xl flex items-center justify-center" style={{ background: ou.isStrongSignal ? 'rgba(34,197,94,0.15)' : 'var(--pill-bg)' }}>
              <Zap className="w-4 h-4" style={{ color: ou.isStrongSignal ? '#22c55e' : 'var(--text-muted)' }} />
            </div>
            <span className="section-label">Signal</span>
          </div>
          <p className="text-2xl font-extrabold" style={{ color: ou.isStrongSignal ? '#22c55e' : 'var(--text-muted)' }}>
            {ou.dominantSide}
          </p>
          <p className="text-xs mt-1" style={muted}>Dominance: {ou.dominantPercent.toFixed(1)}%</p>
        </div>

        <div className="glass-card p-4">
          <div className="flex items-center gap-2 mb-2">
            <div className="w-8 h-8 rounded-xl flex items-center justify-center" style={{ background: 'rgba(79,124,255,0.1)' }}>
              <Target className="w-4 h-4" style={{ color: '#4f7cff' }} />
            </div>
            <span className="section-label">Entry Point</span>
          </div>
          <p className="text-2xl font-extrabold gradient-text">
            {ou.entryDigit !== null ? `Digit ${ou.entryDigit}` : 'Waiting…'}
          </p>
          {ou.skipTicks > 0 && (
            <p className="text-xs text-amber-500 mt-1 flex items-center gap-1">
              <span className="w-1.5 h-1.5 rounded-full bg-amber-400 animate-pulse-dot" />
              Skip {ou.skipTicks} tick(s) first
            </p>
          )}
        </div>
      </div>

      {/* Suggestion */}
      <div className="glass-card p-4">
        <div className="flex items-center gap-2 mb-2">
          <div className="w-8 h-8 rounded-xl flex items-center justify-center" style={{ background: 'rgba(167,139,250,0.1)' }}>
            <ArrowRight className="w-4 h-4" style={{ color: '#a78bfa' }} />
          </div>
          <span className="section-label">Suggestion (500-60 window)</span>
        </div>
        <p className="text-xs leading-relaxed" style={secondary}>{ou.suggestion}</p>
        <div className="flex items-center gap-2 mt-3">
          <span className="text-xs" style={muted}>Last 15 ticks favor:</span>
          <span className="glass-pill font-bold" style={{ color: ou.last15PriceFavor === 'OVER' ? '#38cfff' : ou.last15PriceFavor === 'UNDER' ? '#4f7cff' : 'var(--text-muted)' }}>
            {ou.last15PriceFavor}
          </span>
        </div>
      </div>

      {/* Predictive grid */}
      <div className="glass-card p-4">
        <p className="section-label mb-3">Predictive Predictions</p>
        <div className="grid grid-cols-5 gap-2">
          {[
            { label: 'Over 0', d: 0 }, { label: 'Over 1', d: 1 }, { label: 'Over 2', d: 2 }, { label: 'Over 3', d: 3 }, { label: 'Over 4', d: 4 },
            { label: 'Under 5', d: 5 }, { label: 'Under 6', d: 6 }, { label: 'Under 7', d: 7 }, { label: 'Under 8', d: 8 }, { label: 'Under 9', d: 9 },
          ].map((p) => {
            const dist = analysis.digitDistribution.find((x) => x.digit === p.d);
            const isFavor = (p.d <= 4 && ou.dominantSide === 'UNDER') || (p.d >= 5 && ou.dominantSide === 'OVER');
            return (
              <div key={p.label} className={`rounded-xl p-2 text-center transition-all ${isFavor ? 'glow-blue' : ''}`}
                style={isFavor
                  ? { background: 'linear-gradient(135deg, rgba(79,124,255,0.12), rgba(56,207,255,0.06))', border: '1px solid rgba(79,124,255,0.25)' }
                  : { background: 'var(--row-bg)', border: '1px solid var(--pill-border)' }}>
                <p className="text-[10px] font-bold" style={secondary}>{p.label}</p>
                <p className="text-[10px] mt-0.5 font-semibold" style={isFavor ? { color: '#4f7cff' } : muted}>{dist?.percentage.toFixed(1)}%</p>
              </div>
            );
          })}
        </div>
      </div>
    </div>
  );
}
