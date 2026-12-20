import type { MarketAnalysis } from '@/lib/derivTypes';
import { Zap, TrendingUp, TrendingDown, Diff, Target, ChevronsUpDown } from 'lucide-react';

const muted = { color: 'var(--text-muted)' } as const;
const secondary = { color: 'var(--text-secondary)' } as const;
const primary = { color: 'var(--text-primary)' } as const;

export function EvenOddPanel({ analysis }: { analysis: MarketAnalysis }) {
  const eo = analysis.evenOdd;
  const evenActive = eo.dominantSide === 'EVEN';
  const oddActive = eo.dominantSide === 'ODD';
  return (
    <div className="glass-card p-5 space-y-4">
      <p className="section-label">Even / Odd Analysis</p>
      <div className="grid grid-cols-2 gap-3">
        <div className="rounded-2xl p-4 transition-all neu-inset" style={evenActive ? { background: 'linear-gradient(135deg, rgba(34,197,94,0.12), rgba(34,197,94,0.04))', boxShadow: '0 0 20px rgba(34,197,94,0.2)' } : {}}>
          <p className="text-xs mb-1 font-semibold" style={muted}>EVEN</p>
          <p className="text-2xl font-extrabold" style={{ color: evenActive ? '#22c55e' : 'var(--text-muted)' }}>{eo.evenPercent.toFixed(1)}%</p>
        </div>
        <div className="rounded-2xl p-4 transition-all neu-inset" style={oddActive ? { background: 'linear-gradient(135deg, rgba(249,115,22,0.12), rgba(249,115,22,0.04))', boxShadow: '0 0 20px rgba(249,115,22,0.2)' } : {}}>
          <p className="text-xs mb-1 font-semibold" style={muted}>ODD</p>
          <p className="text-2xl font-extrabold" style={{ color: oddActive ? '#f97316' : 'var(--text-muted)' }}>{eo.oddPercent.toFixed(1)}%</p>
        </div>
      </div>
      <div className="flex items-center gap-2 text-xs">
        <span style={muted}>Deviation:</span>
        <span className="glass-pill font-bold" style={primary}>{eo.deviation.toFixed(1)}%</span>
      </div>
      {eo.isSignal ? (
        <div className="flex items-center gap-2 rounded-2xl p-3" style={{ background: 'rgba(34,197,94,0.1)' }}>
          <Zap className="w-4 h-4 text-green-500" />
          <span className="text-sm text-green-600 font-bold">Signal: Buy {eo.dominantSide}</span>
        </div>
      ) : (
        <div className="text-xs rounded-2xl p-3 text-center neu-inset" style={muted}>No signal (deviation &lt; 7%)</div>
      )}
    </div>
  );
}

export function RiseFallPanel({ analysis }: { analysis: MarketAnalysis }) {
  const rf = analysis.riseFall;
  const riseActive = rf.dominantSide === 'RISE';
  const fallActive = rf.dominantSide === 'FALL';
  return (
    <div className="glass-card p-5 space-y-4">
      <p className="section-label">Rise / Fall Analysis</p>
      <div className="grid grid-cols-2 gap-3">
        <div className="rounded-2xl p-4 transition-all neu-inset" style={riseActive ? { background: 'linear-gradient(135deg, rgba(34,197,94,0.12), rgba(34,197,94,0.04))', boxShadow: '0 0 20px rgba(34,197,94,0.2)' } : {}}>
          <div className="flex items-center gap-1.5 text-xs mb-1 font-semibold" style={muted}><TrendingUp className="w-3.5 h-3.5" /> RISE</div>
          <p className="text-2xl font-extrabold" style={{ color: riseActive ? '#22c55e' : 'var(--text-muted)' }}>{rf.risePercent.toFixed(1)}%</p>
        </div>
        <div className="rounded-2xl p-4 transition-all neu-inset" style={fallActive ? { background: 'linear-gradient(135deg, rgba(239,68,68,0.12), rgba(239,68,68,0.04))', boxShadow: '0 0 20px rgba(239,68,68,0.2)' } : {}}>
          <div className="flex items-center gap-1.5 text-xs mb-1 font-semibold" style={muted}><TrendingDown className="w-3.5 h-3.5" /> FALL</div>
          <p className="text-2xl font-extrabold" style={{ color: fallActive ? '#ef4444' : 'var(--text-muted)' }}>{rf.fallPercent.toFixed(1)}%</p>
        </div>
      </div>
      <div className="flex items-center gap-2 text-xs">
        <span style={muted}>Deviation:</span>
        <span className="glass-pill font-bold" style={primary}>{rf.deviation.toFixed(1)}%</span>
      </div>
      {rf.isSignal ? (
        <div className="flex items-center gap-2 rounded-2xl p-3" style={{ background: 'rgba(34,197,94,0.1)' }}>
          <Zap className="w-4 h-4 text-green-500" />
          <span className="text-sm text-green-600 font-bold">Signal: Buy {rf.dominantSide}</span>
        </div>
      ) : (
        <div className="text-xs rounded-2xl p-3 text-center neu-inset" style={muted}>No signal (deviation &lt; 8%)</div>
      )}
    </div>
  );
}

export function DiffersPanel({ analysis }: { analysis: MarketAnalysis }) {
  const df = analysis.differs;
  return (
    <div className="glass-card p-5 space-y-4">
      <p className="section-label">Differs Analysis</p>
      <div className="flex items-center gap-4">
        <div className="w-16 h-16 rounded-2xl flex items-center justify-center" style={{ background: 'linear-gradient(135deg, rgba(56,207,255,0.15), rgba(56,207,255,0.05))' }}>
          <Diff className="w-8 h-8" style={{ color: '#38cfff' }} />
        </div>
        <div>
          <p className="text-xs" style={muted}>Coldest Digit</p>
          <p className="text-3xl font-extrabold" style={{ color: '#38cfff' }}>{df.coldestDigit}</p>
          <p className="text-xs" style={muted}>{df.coldestPercent.toFixed(1)}% frequency</p>
        </div>
      </div>
      {df.isSignal ? (
        <div className="flex items-center gap-2 rounded-2xl p-3" style={{ background: 'rgba(34,197,94,0.1)' }}>
          <Zap className="w-4 h-4 text-green-500" />
          <span className="text-sm text-green-600 font-bold">Signal: Buy Digit Differs {df.coldestDigit}</span>
        </div>
      ) : (
        <div className="text-xs rounded-2xl p-3 text-center neu-inset" style={muted}>No signal (frequency &gt;= 8%)</div>
      )}
    </div>
  );
}

export function MatchesPanel({ analysis }: { analysis: MarketAnalysis }) {
  const mt = analysis.matches;
  return (
    <div className="glass-card p-5 space-y-4">
      <p className="section-label">Matches Analysis</p>
      <div className="flex items-center gap-4">
        <div className="w-16 h-16 rounded-2xl flex items-center justify-center" style={{ background: 'linear-gradient(135deg, rgba(249,115,22,0.15), rgba(249,115,22,0.05))' }}>
          <Target className="w-8 h-8 text-orange-500" />
        </div>
        <div>
          <p className="text-xs" style={muted}>Hottest Digit</p>
          <p className="text-3xl font-extrabold text-orange-500">{mt.hottestDigit}</p>
          <p className="text-xs" style={muted}>{mt.hottestPercent.toFixed(1)}% | Power: {mt.powerScore.toFixed(1)}</p>
        </div>
      </div>
      {mt.isSignal ? (
        <div className="flex items-center gap-2 rounded-2xl p-3" style={{ background: 'rgba(34,197,94,0.1)' }}>
          <Zap className="w-4 h-4 text-green-500" />
          <span className="text-sm text-green-600 font-bold">Signal: Buy Digit Matches {mt.hottestDigit}</span>
        </div>
      ) : (
        <div className="text-xs rounded-2xl p-3 text-center neu-inset" style={muted}>No signal (frequency &lt; 14%)</div>
      )}
    </div>
  );
}

export function HighLowPanel({ analysis }: { analysis: MarketAnalysis }) {
  const hl = analysis.highLow;
  return (
    <div className="glass-card p-5 space-y-4">
      <p className="section-label">High / Low Analysis</p>
      <div className="grid grid-cols-2 gap-3">
        <div className="rounded-2xl p-4 neu-inset" style={{ background: 'linear-gradient(145deg, rgba(34,197,94,0.1), rgba(34,197,94,0.03))' }}>
          <div className="flex items-center gap-1.5 text-xs mb-1 font-semibold" style={muted}><ChevronsUpDown className="w-3.5 h-3.5" /> Highest</div>
          <p className="text-xl font-extrabold text-green-500">{hl.highestTick}</p>
          <p className="text-xs mt-1" style={muted}>Digit: <span className="font-bold text-green-500">{hl.highestDigit}</span></p>
        </div>
        <div className="rounded-2xl p-4 neu-inset" style={{ background: 'linear-gradient(145deg, rgba(239,68,68,0.1), rgba(239,68,68,0.03))' }}>
          <div className="flex items-center gap-1.5 text-xs mb-1 font-semibold" style={muted}><ChevronsUpDown className="w-3.5 h-3.5" /> Lowest</div>
          <p className="text-xl font-extrabold text-red-500">{hl.lowestTick}</p>
          <p className="text-xs mt-1" style={muted}>Digit: <span className="font-bold text-red-500">{hl.lowestDigit}</span></p>
        </div>
      </div>
    </div>
  );
}
