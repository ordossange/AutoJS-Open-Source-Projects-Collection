'use client';

import { Plus, Store } from 'lucide-react';
import Link from 'next/link';
import { useMemo, useState } from 'react';

import AreaSwitcher from '@/components/area/AreaSwitcher';
import ShopCard from '@/components/shop/ShopCard';
import { useAppData, useShops } from '@/hooks/useAppData';

const addLinkClass =
  'inline-flex min-h-11 shrink-0 items-center justify-center gap-2 rounded-control bg-action px-3 text-sm font-semibold text-on-action hover:bg-action-hover focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus focus-visible:ring-offset-2';

export default function ShopsPage() {
  const { areas, activeArea } = useAppData();
  const [showAll, setShowAll] = useState(false);
  const [category, setCategory] = useState('');
  const { shops, loading } = useShops(showAll ? undefined : (activeArea?.id ?? null));

  const categories = useMemo(
    () => Array.from(new Set(shops.map((shop) => shop.category).filter((value): value is string => value !== null))).sort(),
    [shops],
  );
  const filteredShops = category ? shops.filter((shop) => shop.category === category) : shops;

  return (
    <div className="px-4 py-5 sm:px-6">
      <header className="flex items-center justify-between gap-4 border-b border-border pb-4">
        <div>
          <h1 className="text-xl font-bold">店铺</h1>
          <p className="mt-1 text-sm text-muted">{filteredShops.length} 家</p>
        </div>
        <Link href="/shops/add" className={addLinkClass}>
          <Plus aria-hidden="true" className="h-4 w-4" />
          添加店铺
        </Link>
      </header>

      <div className="space-y-4 py-4">
        <div className="grid grid-cols-2 rounded-control border border-border-control bg-surface p-1" role="group" aria-label="店铺区域范围">
          <button
            type="button"
            aria-pressed={!showAll}
            onClick={() => setShowAll(false)}
            className={`min-h-11 rounded-control px-3 text-sm font-semibold ${!showAll ? 'bg-action text-on-action' : 'text-muted hover:bg-surface-hover hover:text-foreground'}`}
          >
            当前区域
          </button>
          <button
            type="button"
            aria-pressed={showAll}
            onClick={() => setShowAll(true)}
            className={`min-h-11 rounded-control px-3 text-sm font-semibold ${showAll ? 'bg-action text-on-action' : 'text-muted hover:bg-surface-hover hover:text-foreground'}`}
          >
            全部区域
          </button>
        </div>

        {!showAll && <AreaSwitcher />}

        <label className="block text-sm font-semibold">
          分类
          <select
            value={category}
            onChange={(event) => setCategory(event.target.value)}
            className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
          >
            <option value="">全部分类</option>
            {categories.map((item) => (
              <option key={item} value={item}>{item}</option>
            ))}
          </select>
        </label>
      </div>

      <div aria-busy={loading}>
        {loading ? (
          <p className="py-12 text-center text-sm text-muted">正在读取店铺...</p>
        ) : areas.length === 0 ? (
          <div className="border-y border-border py-12 text-center">
            <Store aria-hidden="true" className="mx-auto h-7 w-7 text-muted" />
            <p className="mt-3 text-sm text-muted">请先添加配送区域</p>
            <Link href="/settings" className="mt-3 inline-block font-semibold text-action underline-offset-4 hover:underline">
              前往设置
            </Link>
          </div>
        ) : filteredShops.length === 0 ? (
          <div className="border-y border-border py-12 text-center">
            <Store aria-hidden="true" className="mx-auto h-7 w-7 text-muted" />
            <p className="mt-3 text-sm text-muted">当前范围没有店铺</p>
          </div>
        ) : (
          <div className="grid grid-cols-1 gap-3 md:grid-cols-2">
            {filteredShops.map((shop) => (
              <ShopCard key={shop.id} shop={shop} />
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
