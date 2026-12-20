// Decorative signal trace. Purely illustrative; it depicts no real data.
export function Trace({ className = "" }) {
  return (
    <svg viewBox="0 0 800 120" fill="none" className={className} aria-hidden="true" preserveAspectRatio="none">
      <line x1="0" y1="60" x2="800" y2="60" stroke="#25394A" strokeWidth="1" strokeDasharray="4 6" />
      <path className="trace" stroke="#F5B342" strokeWidth="2" strokeLinejoin="round"
        d="M0 60 L90 60 L110 60 L125 22 L140 98 L155 60 L260 60 C290 60 300 30 330 30 C360 30 370 90 400 90 C430 90 440 60 470 60 L560 60 L575 36 L590 84 L605 60 L800 60" />
    </svg>
  );
}
