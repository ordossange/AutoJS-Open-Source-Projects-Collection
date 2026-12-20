import { ChevronRight, Store } from 'lucide-react';
import Link from 'next/link';

import Card from '@/components/ui/Card';
import type { Shop } from '@/lib/domain/types';

interface ShopCardProps {
  shop: Shop;
}

export default function ShopCard({ shop }: ShopCardProps) {
  return (
    <Link
      href={`/shops/detail?id=${encodeURIComponent(shop.id)}`}
      className="block rounded-card focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus"
    >
      <Card className="h-full transition-colors hover:bg-surface-subtle">
        <div className="flex min-w-0 items-start gap-3">
          <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-control bg-surface-hover text-foreground">
            <Store aria-hidden="true" className="h-5 w-5" />
          </div>
          <div className="min-w-0 flex-1">
            <div className="flex min-w-0 items-center gap-2">
              <h2 className="truncate text-sm font-bold">{shop.name}</h2>
              {!shop.enabled && (
                <span className="shrink-0 rounded-control border border-border-control px-2 py-0.5 text-xs font-semibold text-muted">
                  已停用
                </span>
              )}
            </div>
            <p className="mt-1 truncate text-sm text-muted">
              {shop.category ?? '未分类'} · {shop.address ?? '未填写地址'}
            </p>
            <p className="mt-2 text-xs text-muted">
              {shop.platformShopId ? '已关联淘宝闪购' : '手动店铺'}
            </p>
          </div>
          <ChevronRight aria-hidden="true" className="mt-2 h-5 w-5 shrink-0 text-muted" />
        </div>
      </Card>
    </Link>
  );
}
