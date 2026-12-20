'use client';

import {
  Check,
  CheckCircle2,
  ChevronRight,
  RefreshCw,
  Utensils,
} from 'lucide-react';
import Link from 'next/link';

import Button from '@/components/ui/Button';
import Card from '@/components/ui/Card';
import type { RankedRecommendation } from '@/lib/domain/recommender';

interface RecommendCardProps {
  recommendation: RankedRecommendation;
  candidateCount: number;
  remainingCount: number;
  busy: boolean;
  accepted: boolean;
  error: string | null;
  onAccept: () => void;
  onSkip: () => void;
}

export default function RecommendCard({
  recommendation,
  candidateCount,
  remainingCount,
  busy,
  accepted,
  error,
  onAccept,
  onSkip,
}: RecommendCardProps) {
  const { shop, recommendedDish, reasons, score } = recommendation;
  const visibleReasons = reasons.length > 0 ? reasons : ['暂无个人记录，按中性条件参与推荐'];

  return (
    <Card className="overflow-hidden p-0">
      <div className="border-b border-border bg-surface-subtle px-4 py-3">
        <div className="flex items-center justify-between gap-3 text-sm">
          <span className="font-semibold text-muted">综合匹配</span>
          <strong className="text-lg text-foreground">{Math.round(score)}</strong>
        </div>
      </div>

      <div className="p-4 sm:p-5">
        <div className="flex min-w-0 items-start gap-3">
          <div className="flex h-11 w-11 shrink-0 items-center justify-center rounded-control bg-surface-hover">
            <Utensils aria-hidden="true" className="h-5 w-5" />
          </div>
          <div className="min-w-0 flex-1">
            <p className="text-sm font-semibold text-action">{shop.category ?? '未分类'}</p>
            <h2 className="mt-1 break-words text-lg font-bold">{shop.name}</h2>
            {shop.address && <p className="mt-1 truncate text-sm text-muted">{shop.address}</p>}
          </div>
          <Link
            href={`/shops/detail?id=${encodeURIComponent(shop.id)}`}
            aria-label={`查看${shop.name}`}
            title="查看店铺"
            className="flex h-11 w-11 shrink-0 items-center justify-center rounded-control text-muted hover:bg-surface-hover hover:text-foreground focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus"
          >
            <ChevronRight aria-hidden="true" className="h-5 w-5" />
          </Link>
        </div>

        <div className="mt-5 border-y border-border py-4">
          <p className="text-xs font-semibold text-muted">推荐菜</p>
          <p className="mt-1 text-base font-bold">{recommendedDish?.name ?? '暂无线索'}</p>
          {recommendedDish && (
            <p className="mt-1 text-xs text-muted">评论提及 {recommendedDish.mentionCount} 次</p>
          )}
        </div>

        <div className="py-4">
          <p className="text-xs font-semibold text-muted">推荐原因</p>
          <ul className="mt-2 space-y-2">
            {visibleReasons.map((reason) => (
              <li key={reason} className="flex items-start gap-2 text-sm">
                <Check aria-hidden="true" className="mt-0.5 h-4 w-4 shrink-0 text-action" />
                <span>{reason}</span>
              </li>
            ))}
          </ul>
        </div>

        <p className="border-t border-border pt-3 text-xs text-muted">
          当前筛选 {candidateCount} 家，尚有 {Math.max(0, remainingCount - 1)} 家未展示
        </p>

        {error && <p role="alert" className="mt-3 text-sm text-danger">{error}</p>}

        {accepted && (
          <div role="status" className="mt-4 flex min-h-11 items-center gap-2 border-y border-action py-2 text-sm font-semibold text-action">
            <CheckCircle2 aria-hidden="true" className="h-5 w-5" />
            已记入选择记录
          </div>
        )}

        <div className="mt-4 grid grid-cols-2 gap-2">
          <Button variant="secondary" disabled={busy || accepted || candidateCount <= 1} onClick={onSkip}>
            <RefreshCw aria-hidden="true" className="h-4 w-4" />
            换一个
          </Button>
          <Button disabled={busy || accepted} onClick={onAccept}>
            <CheckCircle2 aria-hidden="true" className="h-4 w-4" />
            就吃这个
          </Button>
        </div>
      </div>
    </Card>
  );
}
