export function Mark({ className = "w-9 h-9" }) {
  return (
    <svg viewBox="0 0 40 40" fill="none" className={className} aria-hidden="true">
      <path d="M20 2 L34 10 L34 26 L20 34 L6 26 L6 10 Z" stroke="#F5B342" strokeWidth="1.6" />
      <path d="M20 9 L28 14 L28 23 L20 28 L12 23 L12 14 Z" stroke="#8FA3B3" strokeWidth="1.2" />
      <circle cx="20" cy="18.5" r="3.2" fill="#F5B342" />
      <path d="M20 18.5 L20 28 M20 18.5 L12 23 M20 18.5 L28 23" stroke="#E8EDEF" strokeWidth="1.4" strokeLinecap="round" />
    </svg>
  );
}
