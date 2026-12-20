'use client';

import { ChevronRight, Inbox, Link2, ScanText } from 'lucide-react';
import Link from 'next/link';
import { useMemo, useState } from 'react';

import Button from '@/components/ui/Button';
import Card from '@/components/ui/Card';
import {
  useAppData,
  useReviewCaptures,
  useShops,
} from '@/hooks/useAppData';
import { repository } from '@/lib/data/repository';
import type { Area, ReviewCapture, RiskLevel, Shop } from '@/lib/domain/types';

type CaptureFilter = 'all' | 'inbox' | 'linked';

const dateFormatter = new Intl.DateTimeFormat('zh-CN', {
  year: 'numeric',
  month: '2-digit',
  day: '2-digit',
  hour: '2-digit',
  minute: '2-digit',
});

const riskLabels: Record<RiskLevel, string> = {
  insufficient: '证据不足',
  low: '低',
  medium: '中',
  high: '高',
};

function CaptureAssociation({
  capture,
  areas,
  shops,
  activeAreaId,
}: {
  capture: ReviewCapture;
  areas: Area[];
  shops: Shop[];
  activeAreaId: string | null;
}) {
  const [areaId, setAreaId] = useState('');
  const [shopId, setShopId] = useState('');
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const resolvedAreaId = areaId || capture.areaId || activeAreaId || areas[0]?.id || '';
  const availableShops = shops.filter((shop) => shop.areaId === resolvedAreaId);

  const linkCapture = async () => {
    if (!resolvedAreaId || !shopId) {
      setError('请选择区域和店铺');
      return;
    }
    setSaving(true);
    setError(null);
    try {
      await repository.linkReviewCapture(capture.captureId, resolvedAreaId, shopId);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '采集关联失败');
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="mt-4 border-t border-border pt-4">
      <p className="text-sm font-semibold">关联到已有店铺</p>
      {areas.length === 0 ? (
        <Link href="/settings" className="mt-2 inline-block text-sm font-semibold text-action underline-offset-4 hover:underline">
          先添加配送区域
        </Link>
      ) : (
        <div className="mt-3 grid gap-2 sm:grid-cols-2">
          <label className="text-sm font-semibold">
            区域
            <select
              value={resolvedAreaId}
              onChange={(event) => {
                setAreaId(event.target.value);
                setShopId('');
              }}
              className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
            >
              {areas.map((area) => <option key={area.id} value={area.id}>{area.name}</option>)}
            </select>
          </label>
          <label className="text-sm font-semibold">
            店铺
            <select
              value={shopId}
              onChange={(event) => setShopId(event.target.value)}
              className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
            >
              <option value="">请选择</option>
              {availableShops.map((shop) => <option key={shop.id} value={shop.id}>{shop.name}</option>)}
            </select>
          </label>
        </div>
      )}
      {resolvedAreaId && availableShops.length === 0 && (
        <Link href="/shops/add" className="mt-3 inline-block text-sm font-semibold text-action underline-offset-4 hover:underline">
          当前区域还没有店铺
        </Link>
      )}
      {error && <p role="alert" className="mt-3 text-sm text-danger">{error}</p>}
      {areas.length > 0 && availableShops.length > 0 && (
        <Button className="mt-3" size="sm" disabled={saving || !shopId} onClick={() => void linkCapture()}>
          <Link2 aria-hidden="true" className="h-4 w-4" />
          {saving ? '关联中...' : '确认关联'}
        </Button>
      )}
    </div>
  );
}

function CaptureCard({
  capture,
  areas,
  shops,
  activeAreaId,
}: {
  capture: ReviewCapture;
  areas: Area[];
  shops: Shop[];
  activeAreaId: string | null;
}) {
  const linkedShop = capture.shopId ? shops.find((shop) => shop.id === capture.shopId) : null;
  const candidateName = capture.shopCandidates[0]?.name ?? '未识别店铺';
  const displayName = linkedShop?.name ?? candidateName;
  const riskText =
    capture.risk.level === 'insufficient'
      ? riskLabels.insufficient
      : `${Math.round(capture.risk.score)} · ${riskLabels[capture.risk.level]}`;

  return (
    <Card>
      <div className="flex min-w-0 items-start gap-3">
        <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-control bg-surface-hover">
          <ScanText aria-hidden="true" className="h-5 w-5" />
        </div>
        <div className="min-w-0 flex-1">
          <div className="flex flex-wrap items-center gap-2">
            <h2 className="break-words text-sm font-bold">{displayName}</h2>
            <span className={`rounded-control border px-2 py-0.5 text-xs font-semibold ${capture.linkStatus === 'linked' ? 'border-action text-action' : 'border-border-control text-muted'}`}>
              {capture.linkStatus === 'linked' ? '已关联' : '待处理'}
            </span>
          </div>
          <time className="mt-1 block text-xs text-muted" dateTime={capture.capturedAt}>
            {dateFormatter.format(new Date(capture.capturedAt))}
          </time>
        </div>
        {linkedShop && (
          <Link
            href={`/shops/detail?id=${encodeURIComponent(linkedShop.id)}`}
            aria-label={`查看${linkedShop.name}`}
            title="查看店铺"
            className="flex h-11 w-11 shrink-0 items-center justify-center rounded-control text-muted hover:bg-surface-hover hover:text-foreground focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus"
          >
            <ChevronRight aria-hidden="true" className="h-5 w-5" />
          </Link>
        )}
      </div>

      <div className="mt-4 grid grid-cols-3 border-y border-border py-3 text-center">
        <div>
          <strong className="block text-base">{capture.screenCount}</strong>
          <span className="text-xs text-muted">屏</span>
        </div>
        <div className="border-x border-border">
          <strong className="block text-base">{capture.reviewCount}</strong>
          <span className="text-xs text-muted">评论</span>
        </div>
        <div>
          <strong className="block text-base">{riskText}</strong>
          <span className="text-xs text-muted">可疑度</span>
        </div>
      </div>

      <details className="mt-3">
        <summary className="flex min-h-11 cursor-pointer items-center text-sm font-semibold">
          线索与菜品
        </summary>
        <div className="space-y-4 pb-2 text-sm">
          <div>
            <h3 className="text-xs font-semibold text-muted">命中线索</h3>
            {capture.risk.signals.length === 0 ? (
              <p className="mt-1 text-muted">本次未命中可疑线索</p>
            ) : (
              <ul className="mt-1 divide-y divide-border border-y border-border">
                {capture.risk.signals.map((signal, index) => (
                  <li key={`${signal.code}-${index}`} className="flex justify-between gap-3 py-2">
                    <span>{signal.label}</span>
                    <span className="shrink-0 text-muted">{signal.matchedReviewCount} 条</span>
                  </li>
                ))}
              </ul>
            )}
          </div>

          <div>
            <h3 className="text-xs font-semibold text-muted">评论样例</h3>
            {capture.samples.length === 0 ? (
              <p className="mt-1 text-muted">无样例</p>
            ) : (
              <ul className="mt-1 space-y-2">
                {capture.samples.map((sample, index) => (
                  <li key={`${sample.text}-${index}`} className="break-words border-l-2 border-border pl-3 text-muted">
                    {sample.text}
                  </li>
                ))}
              </ul>
            )}
          </div>

          <div>
            <h3 className="text-xs font-semibold text-muted">菜品提及</h3>
            {capture.dishMentions.length === 0 ? (
              <p className="mt-1 text-muted">无菜品线索</p>
            ) : (
              <ul className="mt-1 flex flex-wrap gap-2">
                {capture.dishMentions.map((dish, index) => (
                  <li key={`${dish.name}-${index}`} className="rounded-control border border-border px-2 py-1">
                    {dish.name} · {dish.mentionCount}
                  </li>
                ))}
              </ul>
            )}
          </div>
        </div>
      </details>

      {capture.linkStatus === 'inbox' && (
        <CaptureAssociation
          capture={capture}
          areas={areas}
          shops={shops}
          activeAreaId={activeAreaId}
        />
      )}
    </Card>
  );
}

export default function CapturesPage() {
  const { areas, setting } = useAppData();
  const { shops } = useShops();
  const { captures, loading } = useReviewCaptures();
  const [filter, setFilter] = useState<CaptureFilter>('all');
  const filteredCaptures = useMemo(
    () => captures.filter((capture) => filter === 'all' || capture.linkStatus === filter),
    [captures, filter],
  );
  const inboxCount = captures.filter((capture) => capture.linkStatus === 'inbox').length;

  return (
    <div className="px-4 py-5 sm:px-6">
      <header className="border-b border-border pb-4">
        <h1 className="text-xl font-bold">采集</h1>
        <p className="mt-1 text-sm text-muted">{captures.length} 次采集 · {inboxCount} 条待处理</p>
      </header>

      <div className="py-4">
        <div className="grid grid-cols-3 rounded-control border border-border-control bg-surface p-1" role="group" aria-label="采集状态筛选">
          {([
            ['all', '全部'],
            ['inbox', '待处理'],
            ['linked', '已关联'],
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

      <div aria-busy={loading}>
        {loading ? (
          <p className="py-12 text-center text-sm text-muted">正在读取采集...</p>
        ) : filteredCaptures.length === 0 ? (
          <div className="border-y border-border py-12 text-center">
            <Inbox aria-hidden="true" className="mx-auto h-7 w-7 text-muted" />
            <p className="mt-3 text-sm text-muted">当前筛选没有采集记录</p>
          </div>
        ) : (
          <div className="grid grid-cols-1 gap-3 lg:grid-cols-2">
            {filteredCaptures.map((capture) => (
              <CaptureCard
                key={capture.captureId}
                capture={capture}
                areas={areas}
                shops={shops}
                activeAreaId={setting?.activeAreaId ?? null}
              />
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
