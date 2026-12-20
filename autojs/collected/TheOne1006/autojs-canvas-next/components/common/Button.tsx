'use client';

import { ButtonHTMLAttributes } from 'react';

interface ButtonProps extends ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: 'default' | 'danger' | 'success';
}

const variantClasses: Record<string, string> = {
  default: 'bg-slate-700 border-slate-500 text-slate-200 hover:bg-slate-600',
  danger: 'bg-red-900/50 border-red-700 text-red-300 hover:bg-red-900/70',
  success: 'bg-emerald-900/50 border-emerald-700 text-emerald-300 hover:bg-emerald-900/70',
};

export default function Button({ variant = 'default', className = '', children, ...props }: ButtonProps) {
  return (
    <button
      className={`px-4 py-2 border rounded-lg transition-colors disabled:opacity-50 disabled:cursor-not-allowed ${variantClasses[variant]} ${className}`}
      {...props}
    >
      {children}
    </button>
  );
}
