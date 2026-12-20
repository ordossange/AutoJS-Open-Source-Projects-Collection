'use client';

import Link from 'next/link';
import { FormEvent, useState } from 'react';

import Button from '@/components/ui/Button';
import { useAppData } from '@/hooks/useAppData';
import { repository } from '@/lib/data/repository';
import type { Shop } from '@/lib/domain/types';
import { normalizeShopName } from '@/lib/import/capture-import';

const SHOP_CATEGORIES = ['饭', '面', '粉', '炸鸡', '奶茶', '麻辣烫', '烧烤', '饺子', '粥', '其他'];

interface ShopFormProps {
  /** @deprecated 旧添加页的过渡参数；区域数据由 useAppData 订阅。 */
  areas?: unknown[];
  shop?: Shop;
  onSaved: (shop: Shop) => void;
  onCancel?: () => void;
}

export default function ShopForm({ shop, onSaved, onCancel }: ShopFormProps) {
  const { areas, setting, loading } = useAppData();
  const [name, setName] = useState(shop?.name ?? '');
  const [category, setCategory] = useState(shop?.category ?? '');
  const [areaId, setAreaId] = useState(shop?.areaId ?? '');
  const [address, setAddress] = useState(shop?.address ?? '');
  const [enabled, setEnabled] = useState(shop?.enabled ?? true);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const resolvedAreaId = areaId || setting?.activeAreaId || areas[0]?.id || '';

  const handleSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    const trimmedName = name.trim();
    if (!trimmedName) {
      setError('请输入店铺名称');
      return;
    }
    if (!resolvedAreaId) {
      setError('请选择配送区域');
      return;
    }

    setSaving(true);
    setError(null);
    try {
      const now = new Date().toISOString();
      const saved = await repository.saveShop({
        id: shop?.id ?? crypto.randomUUID(),
        areaId: resolvedAreaId,
        name: trimmedName,
        normalizedName: normalizeShopName(trimmedName),
        category: category || null,
        address: address.trim() || null,
        platform: 'taobao-flash',
        platformShopId: shop?.platformShopId ?? null,
        enabled,
        createdAt: shop?.createdAt ?? now,
        updatedAt: now,
      });
      onSaved(saved);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '店铺保存失败');
    } finally {
      setSaving(false);
    }
  };

  if (loading) {
    return <p aria-busy="true" className="py-8 text-center text-sm text-muted">正在读取区域...</p>;
  }

  if (areas.length === 0) {
    return (
      <div className="border-y border-border py-8 text-center">
        <p className="text-sm text-muted">还没有可用的配送区域</p>
        <Link className="mt-3 inline-block font-semibold text-action underline-offset-4 hover:underline" href="/settings">
          添加区域
        </Link>
      </div>
    );
  }

  return (
    <form className="space-y-4" onSubmit={(event) => void handleSubmit(event)}>
      <label className="block text-sm font-semibold">
        店铺名称
        <input
          name="name"
          value={name}
          maxLength={80}
          required
          autoFocus
          onChange={(event) => setName(event.target.value)}
          className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
        />
      </label>

      <label className="block text-sm font-semibold">
        分类
        <select
          name="category"
          value={category}
          onChange={(event) => setCategory(event.target.value)}
          className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
        >
          <option value="">未分类</option>
          {SHOP_CATEGORIES.map((item) => (
            <option key={item} value={item}>{item}</option>
          ))}
        </select>
      </label>

      <label className="block text-sm font-semibold">
        配送区域
        <select
          name="areaId"
          value={resolvedAreaId}
          required
          onChange={(event) => setAreaId(event.target.value)}
          className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
        >
          {areas.map((area) => (
            <option key={area.id} value={area.id}>
              {area.name}{area.address ? ` - ${area.address}` : ''}
            </option>
          ))}
        </select>
      </label>

      <label className="block text-sm font-semibold">
        店铺地址
        <input
          name="address"
          value={address}
          maxLength={160}
          onChange={(event) => setAddress(event.target.value)}
          className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
        />
      </label>

      <label className="flex min-h-11 cursor-pointer items-center gap-3 border-y border-border py-2 text-sm font-semibold">
        <input
          type="checkbox"
          checked={enabled}
          onChange={(event) => setEnabled(event.target.checked)}
          className="h-5 w-5 accent-[var(--semantic-action)]"
        />
        在推荐中启用
      </label>

      {error && (
        <p role="alert" className="text-sm text-danger">{error}</p>
      )}

      <div className="flex justify-end gap-2 pt-2">
        {onCancel && (
          <Button type="button" variant="secondary" disabled={saving} onClick={onCancel}>
            取消
          </Button>
        )}
        <Button type="submit" disabled={saving}>
          {saving ? '保存中...' : shop ? '保存修改' : '添加店铺'}
        </Button>
      </div>
    </form>
  );
}
