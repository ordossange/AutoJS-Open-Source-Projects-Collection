'use client';

import { CheckCircle2, ChevronRight, History, RefreshCw } from 'lucide-react';
import { useLiveQuery } from 'dexie-react-hooks';
import Link from 'next/link';
import { useMemo, useState } from 'react';

import { repository } from '@/lib/data/repository';
import type { RecommendationAction } from '@/lib/domain/types';

type HistoryFilter = 'all' | RecommendationAction;

const dateFormatter = new Intl.DateTimeFormat('zh-CN', {
  year: 'numeric',
  month: '2-digit',
  day: '2-digit',
  hour: '2-digit',
  minute: '2-digit',
});

export default function HistoryPage() {
  const snapshot = useLiveQuery(() => repository.createSnapshot(), []);
  const [filter, setFilter] = useState<HistoryFilter>('all');
  const events = useMemo(
    () =>
      [...(snapshot?.recommendationEvents ?? [])]
        .filter((event) => filter === 'all' || event.action === filter)
        .sort(
          (left, right) =>
            Date.parse(right.createdAt) - Date.parse(left.createdAt) ||
            left.id.localeCompare(right.id),
        ),
    [filter, snapshot?.recommendationEvents],
  );
  const shopsById = useMemo(
    () => new Map(snapshot?.shops.map((shop) => [shop.id, shop]) ?? []),
    [snapshot?.shops],
  );
  const dishesById = useMemo(
    () => new Map(snapshot?.dishes.map((dish) => [dish.id, dish]) ?? []),
    [snapshot?.dishes],
  );
  const areasById = useMemo(
    () => new Map(snapshot?.areas.map((area) => [area.id, area]) ?? []),
    [snapshot?.areas],
  );

  return (
    <div className="px-4 py-5 sm:px-6">
      <header className="border-b border-border pb-4">
        <h1 className="text-xl font-bold">记录</h1>
        <p className="mt-1 text-sm text-muted">{events.length} 条行为记录</p>
      </header>

      <div className="py-4">
        <div className="grid grid-cols-3 rounded-control border border-border-control bg-surface p-1" role="group" aria-label="记录类型筛选">
          {([
            ['all', '全部'],
            ['accepted', '已采纳'],
            ['skipped', '已跳过'],
          ] as const).map(([value, label]) => (
            <button
              key={value}
              type="button"
              aria-pressed={filter === value}
              onClick={() => setFilter(value)}
              className={`min-h-11 rounded-control px-2 text-sm font-semibold ${filter === value ? 'bg-action text-on-action' : 'text-muted hover:bg-surface-hover hover:text-foreground'}`}
            >
              {label}
            </button>
          ))}
        </div>
      </div>

      {snapshot === undefined ? (
        <p aria-busy="true" className="py-12 text-center text-sm text-muted">正在读取记录...</p>
      ) : events.length === 0 ? (
        <div className="border-y border-border py-12 text-center">
          <History aria-hidden="true" className="mx-auto h-7 w-7 text-muted" />
          <p className="mt-3 text-sm text-muted">当前筛选没有行为记录</p>
        </div>
      ) : (
        <ul className="divide-y divide-border border-y border-border">
          {events.map((event) => {
            const shop = shopsById.get(event.shopId);
            const dish = event.dishId ? dishesById.get(event.dishId) : null;
            const area = areasById.get(event.areaId);
            const accepted = event.action === 'accepted';
            const Icon = accepted ? CheckCircle2 : RefreshCw;

            return (
              <li key={event.id} className="flex min-w-0 items-center gap-3 py-3">
                <div className={`flex h-10 w-10 shrink-0 items-center justify-center rounded-control ${accepted ? 'bg-surface-hover text-action' : 'bg-surface-subtle text-muted'}`}>
                  <Icon aria-hidden="true" className="h-5 w-5" />
                </div>
                <div className="min-w-0 flex-1">
                  <div className="flex flex-wrap items-center gap-2">
                    <span className="text-sm font-bold">{shop?.name ?? '已删除店铺'}</span>
                    <span className="text-xs font-semibold text-muted">{accepted ? '就吃这个' : '换一个'}</span>
                  </div>
                  <p className="mt-1 truncate text-xs text-muted">
                    {[area?.name, dish?.name, event.categoryFilter].filter(Boolean).join(' · ') || '全部分类'}
                  </p>
                  <time className="mt-1 block text-xs text-muted" dateTime={event.createdAt}>
                    {dateFormatter.format(new Date(event.createdAt))}
                  </time>
                </div>
                {shop && (
                  <Link
                    href={`/shops/detail?id=${encodeURIComponent(shop.id)}`}
                    aria-label={`查看${shop.name}`}
                    title="查看店铺"
                    className="flex h-11 w-11 shrink-0 items-center justify-center rounded-control text-muted hover:bg-surface-hover hover:text-foreground focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus"
                  >
                    <ChevronRight aria-hidden="true" className="h-5 w-5" />
                  </Link>
                )}
              </li>
            );
          })}
        </ul>
      )}
    </div>
  );
}
