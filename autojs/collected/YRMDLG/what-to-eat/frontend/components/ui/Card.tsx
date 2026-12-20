import type { HTMLAttributes, KeyboardEvent, ReactNode } from 'react';

interface CardProps extends Omit<HTMLAttributes<HTMLDivElement>, 'onClick'> {
  children: ReactNode;
  onClick?: () => void;
}

export default function Card({
  children,
  className = '',
  onClick,
  onKeyDown,
  role,
  tabIndex,
  ...props
}: CardProps) {
  const interactive = onClick !== undefined;

  const handleKeyDown = (event: KeyboardEvent<HTMLDivElement>) => {
    onKeyDown?.(event);
    if (event.defaultPrevented || !interactive) return;

    if (event.key === 'Enter' || event.key === ' ') {
      event.preventDefault();
      onClick();
    }
  };

  return (
    <div
      className={`rounded-card border border-border bg-surface p-4 text-foreground
        ${interactive ? 'cursor-pointer transition-colors hover:bg-surface-subtle active:bg-surface-hover' : ''}
        ${className}`}
      onClick={onClick}
      onKeyDown={handleKeyDown}
      role={interactive ? (role ?? 'button') : role}
      tabIndex={interactive ? (tabIndex ?? 0) : tabIndex}
      {...props}
    >
      {children}
    </div>
  );
}
