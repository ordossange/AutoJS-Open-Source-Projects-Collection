'use client';

import Link from 'next/link';
import { usePathname } from 'next/navigation';
import {
  History,
  ScanText,
  Settings,
  Sparkles,
  Store,
  type LucideIcon,
} from 'lucide-react';

interface NavItem {
  label: string;
  href: string;
  icon: LucideIcon;
}

const navItems: NavItem[] = [
  { label: '推荐', href: '/', icon: Sparkles },
  { label: '店铺', href: '/shops', icon: Store },
  { label: '采集', href: '/captures', icon: ScanText },
  { label: '记录', href: '/history', icon: History },
  { label: '设置', href: '/settings', icon: Settings },
];

export default function BottomNav() {
  const pathname = usePathname();

  return (
    <nav
      aria-label="主要导航"
      className="fixed inset-x-0 bottom-0 z-40 border-t border-border bg-surface pb-[env(safe-area-inset-bottom)]"
    >
      <div className="mx-auto grid h-16 w-full max-w-3xl grid-cols-5 items-stretch px-1">
        {navItems.map((item) => {
          const isActive = item.href === '/' ? pathname === '/' : pathname.startsWith(item.href);
          const Icon = item.icon;

          return (
            <Link
              key={item.href}
              href={item.href}
              aria-current={isActive ? 'page' : undefined}
              className={`mx-0.5 my-1 flex min-h-14 min-w-0 flex-col items-center justify-center gap-1 rounded-control px-1 text-[11px] font-semibold leading-none transition-colors
                focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus
                ${isActive ? 'bg-surface-subtle text-action' : 'text-muted hover:bg-surface-hover hover:text-foreground'}`}
            >
              <Icon aria-hidden="true" className="h-5 w-5 shrink-0" strokeWidth={2.2} />
              <span className="max-w-full truncate">{item.label}</span>
            </Link>
          );
        })}
      </div>
    </nav>
  );
}
