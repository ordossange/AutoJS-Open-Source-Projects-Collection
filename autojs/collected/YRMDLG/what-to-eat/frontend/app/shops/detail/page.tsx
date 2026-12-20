'use client';

import {
  ArrowLeft,
  Check,
  Minus,
  Pencil,
  Plus,
  ThumbsDown,
  ThumbsUp,
  Trash2,
} from 'lucide-react';
import Link from 'next/link';
import { useRouter, useSearchParams } from 'next/navigation';
import { FormEvent, Suspense, useMemo, useState } from 'react';

import ShopForm from '@/components/shop/ShopForm';
import Button from '@/components/ui/Button';
import Modal from '@/components/ui/Modal';
import {
  useDishes,
  useRatings,
  useReviewCaptures,
  useShop,
} from '@/hooks/useAppData';
import { repository } from '@/lib/data/repository';
import type { Dish, RatingValue, RiskLevel } from '@/lib/domain/types';
import { normalizeShopName } from '@/lib/import/capture-import';

const dateFormatter = new Intl.DateTimeFormat('zh-CN', {
  year: 'numeric',
  month: '2-digit',
  day: '2-digit',
});

const ratingOptions: Array<{
  value: RatingValue;
  label: string;
  icon: typeof ThumbsUp;
}> = [
  { value: 'liked', label: '喜欢', icon: ThumbsUp },
  { value: 'neutral', label: '一般', icon: Minus },
  { value: 'avoid', label: '避开', icon: ThumbsDown },
];

const ratingLabels: Record<RatingValue, string> = {
  liked: '喜欢',
  neutral: '一般',
  avoid: '避开',
};

const riskLabels: Record<RiskLevel, string> = {
  insufficient: '证据不足',
  low: '低',
  medium: '中',
  high: '高',
};

function RatingSection({ shopId }: { shopId: string }) {
  const { ratings, loading } = useRatings(shopId);
  const [value, setValue] = useState<RatingValue>('liked');
  const [note, setNote] = useState('');
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const saveRating = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    setSaving(true);
    setError(null);
    try {
      await repository.saveRating({
        id: crypto.randomUUID(),
        shopId,
        value,
        note: note.trim() || null,
        createdAt: new Date().toISOString(),
      });
      setNote('');
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '评分保存失败');
    } finally {
      setSaving(false);
    }
  };

  return (
    <section aria-labelledby="rating-title" className="border-t border-border py-5">
      <h2 id="rating-title" className="text-base font-bold">个人评分</h2>
      <form className="mt-4 space-y-3" onSubmit={(event) => void saveRating(event)}>
        <div className="grid grid-cols-3 gap-2" role="group" aria-label="评分">
          {ratingOptions.map((option) => {
            const Icon = option.icon;
            const selected = value === option.value;
            return (
              <button
                key={option.value}
                type="button"
                aria-pressed={selected}
                onClick={() => setValue(option.value)}
                className={`flex min-h-11 items-center justify-center gap-2 rounded-control border px-2 text-sm font-semibold focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus
                  ${selected ? 'border-action bg-action text-on-action' : 'border-border-control bg-surface text-foreground hover:bg-surface-hover'}`}
              >
                <Icon aria-hidden="true" className="h-4 w-4" />
                {option.label}
              </button>
            );
          })}
        </div>
        <label className="block text-sm font-semibold">
          备注
          <textarea
            value={note}
            maxLength={300}
            rows={2}
            onChange={(event) => setNote(event.target.value)}
            className="mt-2 w-full resize-y rounded-control border border-border-control bg-surface px-3 py-2 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
          />
        </label>
        {error && <p role="alert" className="text-sm text-danger">{error}</p>}
        <Button type="submit" size="sm" disabled={saving}>
          <Check aria-hidden="true" className="h-4 w-4" />
          {saving ? '保存中...' : '保存评分'}
        </Button>
      </form>

      <div aria-busy={loading} className="mt-5">
        {loading ? (
          <p className="text-sm text-muted">正在读取评分...</p>
        ) : ratings.length === 0 ? (
          <p className="text-sm text-muted">暂无个人评分</p>
        ) : (
          <ul className="divide-y divide-border border-y border-border">
            {ratings.map((rating) => (
              <li key={rating.id} className="flex items-start justify-between gap-4 py-3 text-sm">
                <div className="min-w-0">
                  <span className="font-semibold">{ratingLabels[rating.value]}</span>
                  {rating.note && <p className="mt-1 break-words text-muted">{rating.note}</p>}
                </div>
                <time className="shrink-0 text-xs text-muted" dateTime={rating.createdAt}>
                  {dateFormatter.format(new Date(rating.createdAt))}
                </time>
              </li>
            ))}
          </ul>
        )}
      </div>
    </section>
  );
}

function DishSection({ shopId }: { shopId: string }) {
  const { dishes, loading } = useDishes(shopId);
  const [name, setName] = useState('');
  const [editingId, setEditingId] = useState<string | null>(null);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const saveDish = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    const trimmedName = name.trim();
    if (trimmedName.length < 2 || trimmedName.length > 20) {
      setError('菜品名称需要 2–20 个字符');
      return;
    }

    setSaving(true);
    setError(null);
    try {
      const current = dishes.find((dish) => dish.id === editingId);
      const now = new Date().toISOString();
      await repository.saveDish({
        id: current?.id ?? crypto.randomUUID(),
        shopId,
        name: trimmedName,
        normalizedName: normalizeShopName(trimmedName),
        sources: current?.sources ?? ['manual'],
        mentionCount: current?.mentionCount ?? 0,
        createdAt: current?.createdAt ?? now,
        updatedAt: now,
      });
      setName('');
      setEditingId(null);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '菜品保存失败');
    } finally {
      setSaving(false);
    }
  };

  const editDish = (dish: Dish) => {
    setName(dish.name);
    setEditingId(dish.id);
    setError(null);
  };

  const deleteDish = async (dishId: string) => {
    setSaving(true);
    setError(null);
    try {
      await repository.deleteDish(dishId);
      if (editingId === dishId) {
        setEditingId(null);
        setName('');
      }
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '菜品删除失败');
    } finally {
      setSaving(false);
    }
  };

  return (
    <section aria-labelledby="dish-title" className="border-t border-border py-5">
      <div className="flex items-center justify-between gap-3">
        <h2 id="dish-title" className="text-base font-bold">菜品</h2>
        <span className="text-sm text-muted">{dishes.length} 道</span>
      </div>
      <form className="mt-4 grid grid-cols-[minmax(0,1fr)_auto] gap-2" onSubmit={(event) => void saveDish(event)}>
        <label className="sr-only" htmlFor="dish-name">菜品名称</label>
        <input
          id="dish-name"
          value={name}
          maxLength={20}
          onChange={(event) => setName(event.target.value)}
          className="min-h-11 min-w-0 rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
        />
        <Button type="submit" size="sm" disabled={saving}>
          {editingId ? <Check aria-hidden="true" className="h-4 w-4" /> : <Plus aria-hidden="true" className="h-4 w-4" />}
          {editingId ? '保存' : '添加'}
        </Button>
      </form>
      {editingId && (
        <button
          type="button"
          className="mt-2 min-h-11 text-sm font-semibold text-muted hover:text-foreground"
          onClick={() => {
            setEditingId(null);
            setName('');
          }}
        >
          取消编辑
        </button>
      )}
      {error && <p role="alert" className="mt-2 text-sm text-danger">{error}</p>}

      <div aria-busy={loading} className="mt-4">
        {loading ? (
          <p className="text-sm text-muted">正在读取菜品...</p>
        ) : dishes.length === 0 ? (
          <p className="text-sm text-muted">暂无菜品</p>
        ) : (
          <ul className="divide-y divide-border border-y border-border">
            {dishes.map((dish) => (
              <li key={dish.id} className="flex min-w-0 items-center gap-2 py-3">
                <div className="min-w-0 flex-1">
                  <p className="truncate text-sm font-semibold">{dish.name}</p>
                  <p className="mt-1 text-xs text-muted">评论提及 {dish.mentionCount} 次</p>
                </div>
                <Button
                  type="button"
                  variant="ghost"
                  size="icon"
                  title="编辑菜品"
                  aria-label={`编辑${dish.name}`}
                  disabled={saving}
                  onClick={() => editDish(dish)}
                >
                  <Pencil aria-hidden="true" className="h-4 w-4" />
                </Button>
                <Button
                  type="button"
                  variant="ghost"
                  size="icon"
                  title="删除菜品"
                  aria-label={`删除${dish.name}`}
                  disabled={saving}
                  className="text-danger"
                  onClick={() => void deleteDish(dish.id)}
                >
                  <Trash2 aria-hidden="true" className="h-4 w-4" />
                </Button>
              </li>
            ))}
          </ul>
        )}
      </div>
    </section>
  );
}

function RiskSection({ shopId }: { shopId: string }) {
  const { captures, loading } = useReviewCaptures();
  const shopCaptures = useMemo(
    () =>
      captures
        .filter((capture) => capture.shopId === shopId)
        .sort((left, right) => Date.parse(right.importedAt) - Date.parse(left.importedAt)),
    [captures, shopId],
  );
  const latest = shopCaptures[0];

  return (
    <section aria-labelledby="risk-title" className="border-t border-border py-5">
      <div className="flex items-center justify-between gap-3">
        <h2 id="risk-title" className="text-base font-bold">评论可疑度</h2>
        <span className="text-sm text-muted">{shopCaptures.length} 次采集</span>
      </div>
      {loading ? (
        <p aria-busy="true" className="mt-4 text-sm text-muted">正在读取采集...</p>
      ) : !latest ? (
        <p className="mt-4 text-sm text-muted">尚无关联采集，证据不足</p>
      ) : (
        <div className="mt-4">
          <div className="flex flex-wrap items-baseline gap-x-3 gap-y-1">
            <strong className="text-2xl">{Math.round(latest.risk.score)}</strong>
            <span className="text-sm font-semibold">{riskLabels[latest.risk.level]}</span>
            <span className="text-sm text-muted">识别 {latest.reviewCount} 条评论</span>
          </div>
          {latest.risk.signals.length === 0 ? (
            <p className="mt-3 text-sm text-muted">本次未命中可疑线索</p>
          ) : (
            <ul className="mt-3 divide-y divide-border border-y border-border">
              {latest.risk.signals.map((signal) => (
                <li key={signal.code} className="flex items-center justify-between gap-4 py-2 text-sm">
                  <span>{signal.label}</span>
                  <span className="shrink-0 text-muted">命中 {signal.matchedReviewCount} 条</span>
                </li>
              ))}
            </ul>
          )}
        </div>
      )}
    </section>
  );
}

function ShopDetailContent() {
  const router = useRouter();
  const searchParams = useSearchParams();
  const shopId = searchParams.get('id');
  const { shop, loading } = useShop(shopId);
  const [editing, setEditing] = useState(false);
  const [confirmingDelete, setConfirmingDelete] = useState(false);
  const [deleting, setDeleting] = useState(false);
  const [deleteError, setDeleteError] = useState<string | null>(null);

  const deleteShop = async () => {
    if (!shop) return;
    setDeleting(true);
    setDeleteError(null);
    try {
      await repository.deleteShop(shop.id);
      router.replace('/shops');
    } catch (cause) {
      setDeleteError(cause instanceof Error ? cause.message : '店铺删除失败');
      setDeleting(false);
    }
  };

  if (!shopId) {
    return (
      <div className="px-4 py-12 text-center sm:px-6">
        <p className="text-sm text-muted">缺少店铺 ID</p>
        <Link href="/shops" className="mt-3 inline-block font-semibold text-action underline-offset-4 hover:underline">返回店铺</Link>
      </div>
    );
  }

  if (loading) {
    return <p aria-busy="true" className="px-4 py-12 text-center text-sm text-muted">正在读取店铺...</p>;
  }

  if (!shop) {
    return (
      <div className="px-4 py-12 text-center sm:px-6">
        <p className="text-sm text-muted">店铺不存在或已删除</p>
        <Link href="/shops" className="mt-3 inline-block font-semibold text-action underline-offset-4 hover:underline">返回店铺</Link>
      </div>
    );
  }

  return (
    <div className="px-4 py-5 sm:px-6">
      <Link
        href="/shops"
        className="inline-flex min-h-11 items-center gap-2 rounded-control text-sm font-semibold text-muted hover:text-foreground focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus"
      >
        <ArrowLeft aria-hidden="true" className="h-4 w-4" />
        返回店铺
      </Link>

      <header className="pb-5 pt-2">
        <div className="flex min-w-0 items-start justify-between gap-3">
          <div className="min-w-0">
            <div className="flex flex-wrap items-center gap-2">
              <h1 className="break-words text-xl font-bold">{shop.name}</h1>
              {!shop.enabled && (
                <span className="rounded-control border border-border-control px-2 py-0.5 text-xs font-semibold text-muted">已停用</span>
              )}
            </div>
            <p className="mt-2 text-sm text-muted">{shop.category ?? '未分类'} · {shop.address ?? '未填写地址'}</p>
          </div>
          <div className="flex shrink-0 gap-1">
            <Button variant="ghost" size="icon" title="编辑店铺" aria-label="编辑店铺" onClick={() => setEditing(true)}>
              <Pencil aria-hidden="true" className="h-4 w-4" />
            </Button>
            <Button
              variant="ghost"
              size="icon"
              title="删除店铺"
              aria-label="删除店铺"
              className="text-danger"
              onClick={() => {
                setDeleteError(null);
                setConfirmingDelete(true);
              }}
            >
              <Trash2 aria-hidden="true" className="h-4 w-4" />
            </Button>
          </div>
        </div>
      </header>

      <RatingSection shopId={shop.id} />
      <DishSection shopId={shop.id} />
      <RiskSection shopId={shop.id} />

      <Modal open={editing} onClose={() => setEditing(false)} title="编辑店铺">
        <ShopForm key={shop.id} shop={shop} onSaved={() => setEditing(false)} onCancel={() => setEditing(false)} />
      </Modal>

      <Modal
        open={confirmingDelete}
        onClose={() => !deleting && setConfirmingDelete(false)}
        title="删除店铺"
        description={`删除“${shop.name}”时，其菜品、评分和推荐记录也会删除；采集会回到待处理收件箱。`}
      >
        {deleteError && <p role="alert" className="mb-4 text-sm text-danger">{deleteError}</p>}
        <div className="flex justify-end gap-2">
          <Button variant="secondary" disabled={deleting} onClick={() => setConfirmingDelete(false)}>取消</Button>
          <Button variant="danger" disabled={deleting} onClick={() => void deleteShop()}>
            {deleting ? '删除中...' : '确认删除'}
          </Button>
        </div>
      </Modal>
    </div>
  );
}

export default function ShopDetailPage() {
  return (
    <Suspense fallback={<p aria-busy="true" className="px-4 py-12 text-center text-sm text-muted">正在打开店铺...</p>}>
      <ShopDetailContent />
    </Suspense>
  );
}
