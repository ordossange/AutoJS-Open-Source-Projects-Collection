import type { ButtonHTMLAttributes, ReactNode } from 'react';

interface ButtonProps extends ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: 'primary' | 'secondary' | 'ghost' | 'danger';
  size?: 'sm' | 'md' | 'lg' | 'icon';
  children: ReactNode;
}

const variants = {
  primary: 'bg-action text-on-action hover:bg-action-hover active:bg-action-active',
  secondary:
    'border border-border-control bg-surface text-foreground hover:bg-surface-hover active:bg-surface-active',
  ghost: 'bg-transparent text-foreground hover:bg-surface-hover active:bg-surface-active',
  danger: 'bg-danger text-on-danger hover:bg-danger-hover active:bg-danger-hover',
};

const sizes = {
  sm: 'min-h-11 px-3 text-sm',
  md: 'min-h-11 px-4 text-sm',
  lg: 'min-h-12 px-5 text-base',
  icon: 'h-11 w-11 p-0',
};

export default function Button({
  variant = 'primary',
  size = 'md',
  className = '',
  children,
  disabled,
  ...props
}: ButtonProps) {
  return (
    <button
      className={`inline-flex max-w-full shrink-0 items-center justify-center gap-2 rounded-control
        font-semibold transition-[background-color,border-color,color,transform] duration-150
        focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus
        focus-visible:ring-offset-2 focus-visible:ring-offset-background active:translate-y-px
        ${variants[variant]} ${sizes[size]}
        ${disabled ? 'cursor-not-allowed opacity-50' : 'cursor-pointer'}
        ${className}`}
      disabled={disabled}
      {...props}
    >
      {children}
    </button>
  );
}
