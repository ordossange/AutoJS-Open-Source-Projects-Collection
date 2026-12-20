import { useState } from 'react';
import { DIGIT_COLORS } from '@/lib/derivTypes';
import type { Digit, DigitStat } from '@/lib/derivTypes';

/* ── colour palette per digit (gradient pairs) ── */
const DIGIT_GRADIENTS: Record<Digit, [string, string]> = {
  0: ['#06b6d4', '#0ea5e9'],
  1: ['#ec4899', '#f43f5e'],
  2: ['#f97316', '#facc15'],
  3: ['#a855f7', '#8b5cf6'],
  4: ['#22c55e', '#10b981'],
  5: ['#06b6d4', '#38bdf8'],
  6: ['#f43f5e', '#ec4899'],
  7: ['#a78bfa', '#818cf8'],
  8: ['#f59e0b', '#fbbf24'],
  9: ['#e879f9', '#c084fc'],
};

/* ═══════════════════════════════════════════════
   DIGIT DISTRIBUTION  — ring dials (image top row)
═══════════════════════════════════════════════ */
export function DigitDistribution({ distribution }: { distribution: DigitStat[] }) {
  const latest = distribution[distribution.length - 1]?.digit as Digit | undefined;

  return (
    <div className="glass-card p-5">
      <p className="text-base font-extrabold mb-5" style={{ color: 'var(--text-primary)' }}>
        Digits Distribution
      </p>
      <div className="grid grid-cols-5 sm:grid-cols-10 gap-3">
        {distribution.map((d) => {
          const digit = d.digit as Digit;
          const [c1, c2] = DIGIT_GRADIENTS[digit];
          const isLatest = digit === latest;
          const pct = Math.min(d.percentage, 100);
          /* SVG ring params */
          const R = 22;
          const circ = 2 * Math.PI * R;
          const offset = circ - (pct / 100) * circ;

          return (
            <div key={digit} className="flex flex-col items-center gap-1.5">
              {/* "NOW" badge on last digit */}
              {isLatest ? (
                <span className="text-[8px] font-extrabold px-1.5 py-0.5 rounded-full"
                  style={{ background: '#f97316', color: '#fff' }}>NOW</span>
              ) : (
                <span className="text-[8px] invisible">NOW</span>
              )}

              {/* Ring */}
              <div className="relative flex items-center justify-center">
                <svg width="58" height="58" viewBox="0 0 58 58">
                  <defs>
                    <linearGradient id={`rg${digit}`} x1="0%" y1="0%" x2="100%" y2="100%">
                      <stop offset="0%" stopColor={c1} />
                      <stop offset="100%" stopColor={c2} />
                    </linearGradient>
                  </defs>
                  {/* track */}
                  <circle cx="29" cy="29" r={R} fill="none"
                    stroke="var(--ring-track)" strokeWidth="5" />
                  {/* fill */}
                  <circle cx="29" cy="29" r={R} fill="none"
                    stroke={`url(#rg${digit})`} strokeWidth="5"
                    strokeDasharray={circ} strokeDashoffset={offset}
                    strokeLinecap="round"
                    transform="rotate(-90 29 29)"
                    style={{ transition: 'stroke-dashoffset 0.8s ease' }}
                  />
                </svg>
                {/* centre label */}
                <div className="absolute inset-0 flex flex-col items-center justify-center">
                  <span className="text-base font-extrabold leading-none" style={{ color: isLatest ? c1 : 'var(--text-primary)' }}>{digit}</span>
                </div>
              </div>

              {/* percentage */}
              <span className="text-[10px] font-bold" style={{ color: isLatest ? c1 : 'var(--text-secondary)' }}>
                {d.percentage.toFixed(1)}%
              </span>

              {/* colour underline bar */}
              <div className="w-8 h-1 rounded-full" style={{ background: `linear-gradient(90deg, ${c1}, ${c2})`, opacity: 0.8 }} />

              {/* count */}
              <span className="text-[8px]" style={{ color: 'var(--text-muted)' }}>n={d.count}</span>
            </div>
          );
        })}
      </div>
    </div>
  );
}

/* ═══════════════════════════════════════════════
   LAST DIGITS LINE CHART  (image bottom-left)
═══════════════════════════════════════════════ */
export function LastDigitLineGraph({ digits }: { digits: Digit[] }) {
  const pts = digits.slice(-20);
  const W = 320;
  const H = 140;
  const padX = 18;
  const padY = 18;

  const coords = pts.map((d, i) => ({
    x: padX + (i / Math.max(pts.length - 1, 1)) * (W - padX * 2),
    y: padY + ((9 - d) / 9) * (H - padY * 2),
    d,
  }));

  const curvePath = coords.length > 1
    ? coords.map((p, i) => {
        if (i === 0) return `M ${p.x} ${p.y}`;
        const prev = coords[i - 1];
        const mx = (prev.x + p.x) / 2;
        return `C ${mx} ${prev.y} ${mx} ${p.y} ${p.x} ${p.y}`;
      }).join(' ')
    : '';

  const areaPath = curvePath
    ? `${curvePath} L ${coords[coords.length - 1].x} ${H - padY} L ${coords[0].x} ${H - padY} Z`
    : '';

  return (
    <div className="glass-card p-5">
      <p className="text-base font-extrabold mb-4" style={{ color: 'var(--text-primary)' }}>
        Last Digits Line Chart
      </p>
      <div className="rounded-2xl overflow-hidden" style={{ background: 'var(--inset-bg)', border: '1px solid var(--inset-border)' }}>
        <svg width="100%" viewBox={`0 0 ${W} ${H}`} className="block" style={{ minHeight: 120 }}>
          <defs>
            <linearGradient id="lgLine" x1="0" y1="0" x2="1" y2="0">
              <stop offset="0%" stopColor="#818cf8" />
              <stop offset="100%" stopColor="#a78bfa" />
            </linearGradient>
            <linearGradient id="lgArea" x1="0" y1="0" x2="0" y2="1">
              <stop offset="0%" stopColor="#818cf8" stopOpacity="0.18" />
              <stop offset="100%" stopColor="#818cf8" stopOpacity="0.01" />
            </linearGradient>
          </defs>

          {/* grid lines */}
          {[0, 3, 6, 9].map((g) => {
            const gy = padY + ((9 - g) / 9) * (H - padY * 2);
            return (
              <line key={g} x1={padX} y1={gy} x2={W - padX} y2={gy}
                stroke="var(--grid-line)" strokeWidth="0.8" strokeDasharray="3 3" />
            );
          })}

          {/* area fill */}
          {areaPath && <path d={areaPath} fill="url(#lgArea)" />}

          {/* line */}
          {curvePath && (
            <path d={curvePath} fill="none" stroke="url(#lgLine)" strokeWidth="2.2" strokeLinecap="round" />
          )}

          {/* dots + labels */}
          {coords.map((p, i) => {
            const [c1] = DIGIT_GRADIENTS[p.d];
            const isLast = i === coords.length - 1;
            return (
              <g key={i}>
                {/* digit label above/below point */}
                <text
                  x={p.x}
                  y={p.y > H / 2 ? p.y - 9 : p.y + 16}
                  textAnchor="middle"
                  fontSize="10"
                  fontWeight="700"
                  fill={c1}
                >
                  {p.d}
                </text>
                <circle cx={p.x} cy={p.y} r={isLast ? 5 : 3.5}
                  fill={c1}
                  stroke="var(--bg-surface)" strokeWidth="1.5"
                  style={{ filter: isLast ? `drop-shadow(0 0 5px ${c1})` : 'none' }}
                />
              </g>
            );
          })}
        </svg>
      </div>
    </div>
  );
}

/* ═══════════════════════════════════════════════
   LAST 50 DIGITS CHART  (image bottom-right)
═══════════════════════════════════════════════ */
const TICK_OPTIONS = [10, 20, 50] as const;
type TickCount = typeof TICK_OPTIONS[number];

export function LastDigitsCards({ digits }: { digits: Digit[] }) {
  const [tickCount, setTickCount] = useState<TickCount>(50);
  const shown = digits.slice(-tickCount);

  return (
    <div className="glass-card p-5">
      {/* header row */}
      <div className="flex items-center justify-between mb-4">
        <p className="text-base font-extrabold" style={{ color: 'var(--text-primary)' }}>
          Last {tickCount} Digits Chart
        </p>
        <div className="flex items-center gap-1 p-0.5 rounded-xl" style={{ background: 'var(--pill-bg)', border: '1px solid var(--pill-border)' }}>
          {TICK_OPTIONS.map((n) => (
            <button
              key={n}
              onClick={() => setTickCount(n)}
              className="px-3 py-1.5 rounded-lg text-[10px] font-bold transition-all"
              style={tickCount === n
                ? { background: 'linear-gradient(135deg, #4f7cff, #38cfff)', color: '#fff' }
                : { color: 'var(--text-muted)' }}
            >
              {n} TICKS
            </button>
          ))}
        </div>
      </div>

      {/* label */}
      <p className="section-label mb-3">RECENT DIGIT SEQUENCE</p>

      {/* grid */}
      <div className="flex flex-wrap gap-1.5">
        {shown.map((d, i) => {
          const [c1, c2] = DIGIT_GRADIENTS[d];
          const isNewest = i === shown.length - 1;
          return (
            <div
              key={i}
              className="w-10 h-10 rounded-xl flex items-center justify-center text-sm font-extrabold transition-all duration-200 hover:scale-110 cursor-default"
              style={{
                background: `linear-gradient(135deg, ${c1}, ${c2})`,
                color: '#fff',
                boxShadow: isNewest ? `0 0 12px ${c1}88` : `0 2px 6px ${c1}44`,
                border: isNewest ? `2px solid ${c1}` : 'none',
                transform: isNewest ? 'scale(1.12)' : undefined,
              }}
            >
              {d}
            </div>
          );
        })}
      </div>
    </div>
  );
}
