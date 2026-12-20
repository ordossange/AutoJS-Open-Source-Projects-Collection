'use client';

import { MapPin } from 'lucide-react';
import Link from 'next/link';
import { useState } from 'react';

import { useAppData } from '@/hooks/useAppData';
import { repository } from '@/lib/data/repository';

export default function AreaSwitcher() {
  const { areas, activeArea, loading } = useAppData();
  const [savingId, setSavingId] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  const selectArea = async (areaId: string) => {
    if (areaId === activeArea?.id || savingId !== null) return;
    setSavingId(areaId);
    setError(null);
    try {
      await repository.setActiveArea(areaId);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '区域切换失败');
    } finally {
      setSavingId(null);
    }
  };

  if (loading) {
    return <div aria-busy="true" className="h-11 rounded-control bg-surface-hover" />;
  }

  if (areas.length === 0) {
    return (
      <div className="flex min-h-11 items-center justify-between gap-3 border-y border-border py-2 text-sm">
        <span className="text-muted">尚未设置配送区域</span>
        <Link className="font-semibold text-action underline-offset-4 hover:underline" href="/settings">
          添加区域
        </Link>
      </div>
    );
  }

  return (
    <div>
      <div
        role="group"
        aria-label="当前配送区域"
        className="flex gap-2 overflow-x-auto pb-1"
      >
        {areas.map((area) => {
          const active = area.id === activeArea?.id;
          return (
            <button
              key={area.id}
              type="button"
              aria-pressed={active}
              disabled={savingId !== null}
              onClick={() => void selectArea(area.id)}
              className={`flex min-h-11 shrink-0 items-center gap-2 rounded-control border px-3 text-sm font-semibold transition-colors focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus disabled:cursor-wait disabled:opacity-60
                ${active ? 'border-action bg-action text-on-action' : 'border-border-control bg-surface text-foreground hover:bg-surface-hover'}`}
            >
              <MapPin aria-hidden="true" className="h-4 w-4" />
              {area.name}
            </button>
          );
        })}
      </div>
      {error && (
        <p role="alert" className="mt-2 text-sm text-danger">
          {error}
        </p>
      )}
    </div>
  );
}
