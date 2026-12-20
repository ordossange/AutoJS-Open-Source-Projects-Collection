'use client';

import { Store, Utensils } from 'lucide-react';
import { useLiveQuery } from 'dexie-react-hooks';
import Link from 'next/link';
import { useMemo, useState } from 'react';

import AreaSwitcher from '@/components/area/AreaSwitcher';
import CategoryChips from '@/components/recommend/CategoryChips';
import RecommendCard from '@/components/recommend/RecommendCard';
import { useAppData } from '@/hooks/useAppData';
import { repository } from '@/lib/data/repository';
import {
  createSeededRandom,
  rankRecommendations,
  type RecommendationCandidate,
} from '@/lib/domain/recommender';
import { useAppStore } from '@/lib/store';

interface PinnedRecommendation {
  contextKey: string;
  shopId: string;
}

export default function HomePage() {
  const { activeArea, loading: appDataLoading } = useAppData();
  const snapshot = useLiveQuery(() => repository.createSnapshot(), []);
  const selectedCategory = useAppStore((state) => state.selectedCategory);
  const setSelectedCategory = useAppStore((state) => state.setSelectedCategory);
  const excludedShopIds = useAppStore((state) => state.excludedShopIds);
  const excludeShop = useAppStore((state) => state.excludeShop);
  const clearExcludedShops = useAppStore((state) => state.clearExcludedShops);
  const [seed, setSeed] = useState(0);
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [acceptedKey, setAcceptedKey] = useState<string | null>(null);
  const [pinned, setPinned] = useState<PinnedRecommendation | null>(null);

  const contextKey = `${activeArea?.id ?? 'none'}:${selectedCategory}`;
  const activeShops = useMemo(
    () =>
      snapshot?.shops.filter(
        (shop) => shop.enabled && shop.areaId === activeArea?.id,
      ) ?? [],
    [activeArea?.id, snapshot?.shops],
  );
  const categories = useMemo(() => {
    const values = activeShops
      .map((shop) => shop.category)
      .filter((value): value is string => value !== null);
    if (selectedCategory) values.push(selectedCategory);
    return Array.from(new Set(values)).sort();
  }, [activeShops, selectedCategory]);
  const candidates = useMemo<RecommendationCandidate[]>(() => {
    if (!snapshot) return [];
    return activeShops.map((shop) => ({
      shop,
      dishes: snapshot.dishes.filter((dish) => dish.shopId === shop.id),
      ratings: snapshot.ratings.filter((rating) => rating.shopId === shop.id),
      events: snapshot.recommendationEvents.filter((event) => event.shopId === shop.id),
      captures: snapshot.reviewCaptures.filter((capture) => capture.shopId === shop.id),
    }));
  }, [activeShops, snapshot]);
  const candidateCount = useMemo(
    () =>
      activeShops.filter(
        (shop) => !selectedCategory || shop.category === selectedCategory,
      ).length,
    [activeShops, selectedCategory],
  );
  const ranked = useMemo(() => {
    if (!activeArea) return [];
    return rankRecommendations(candidates, {
      areaId: activeArea.id,
      categoryFilter: selectedCategory || null,
      excludedShopIds,
      now: new Date(),
      rng: createSeededRandom(`${contextKey}:${seed}`),
    });
  }, [activeArea, candidates, contextKey, excludedShopIds, seed, selectedCategory]);
  const pinnedRecommendation =
    pinned?.contextKey === contextKey
      ? ranked.find((item) => item.shop.id === pinned.shopId)
      : undefined;
  const recommendation = pinnedRecommendation ?? ranked[0] ?? null;
  const recommendationKey = recommendation ? `${contextKey}:${recommendation.shop.id}` : null;
  const accepted = recommendationKey !== null && acceptedKey === recommendationKey;

  const recordAction = async (action: 'accepted' | 'skipped') => {
    if (!activeArea || !recommendation) return;
    await repository.saveRecommendationEvent({
      id: crypto.randomUUID(),
      areaId: activeArea.id,
      shopId: recommendation.shop.id,
      dishId: recommendation.recommendedDish?.id ?? null,
      action,
      categoryFilter: selectedCategory || null,
      createdAt: new Date().toISOString(),
    });
  };

  const acceptRecommendation = async () => {
    if (!recommendation || !recommendationKey) return;
    setBusy(true);
    setError(null);
    setPinned({ contextKey, shopId: recommendation.shop.id });
    try {
      await recordAction('accepted');
      setAcceptedKey(recommendationKey);
    } catch (cause) {
      setPinned(null);
      setError(cause instanceof Error ? cause.message : '选择记录保存失败');
    } finally {
      setBusy(false);
    }
  };

  const skipRecommendation = async () => {
    if (!recommendation) return;
    setBusy(true);
    setError(null);
    try {
      await recordAction('skipped');
      const nextExcluded = new Set(excludedShopIds);
      nextExcluded.add(recommendation.shop.id);
      const eligibleIds = activeShops
        .filter((shop) => !selectedCategory || shop.category === selectedCategory)
        .map((shop) => shop.id);

      if (eligibleIds.every((shopId) => nextExcluded.has(shopId))) {
        clearExcludedShops();
        if (eligibleIds.length > 1) excludeShop(recommendation.shop.id);
      } else {
        excludeShop(recommendation.shop.id);
      }
      setPinned(null);
      setAcceptedKey(null);
      setSeed((value) => value + 1);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '跳过记录保存失败');
    } finally {
      setBusy(false);
    }
  };

  const changeCategory = (category: string) => {
    setPinned(null);
    setAcceptedKey(null);
    setError(null);
    setSelectedCategory(category);
    setSeed((value) => value + 1);
  };

  const loading = appDataLoading || snapshot === undefined;

  return (
    <div className="px-4 py-5 sm:px-6">
      <header className="border-b border-border pb-4">
        <h1 className="text-xl font-bold">今天吃什么</h1>
        <p className="mt-1 text-sm text-muted">{activeArea?.name ?? '尚未选择区域'}</p>
      </header>

      <div className="space-y-4 py-4">
        <AreaSwitcher />
        <CategoryChips categories={categories} selected={selectedCategory} onSelect={changeCategory} />
      </div>

      {loading ? (
        <div aria-busy="true" className="flex min-h-64 items-center justify-center border-y border-border">
          <p className="text-sm text-muted">正在计算推荐...</p>
        </div>
      ) : !activeArea ? (
        <div className="border-y border-border py-12 text-center">
          <Utensils aria-hidden="true" className="mx-auto h-7 w-7 text-muted" />
          <p className="mt-3 text-sm text-muted">还没有可用的配送区域</p>
          <Link href="/settings" className="mt-3 inline-block font-semibold text-action underline-offset-4 hover:underline">前往设置</Link>
        </div>
      ) : !recommendation ? (
        <div className="border-y border-border py-12 text-center">
          <Store aria-hidden="true" className="mx-auto h-7 w-7 text-muted" />
          <p className="mt-3 text-sm text-muted">当前筛选没有可推荐店铺</p>
          <Link href="/shops/add" className="mt-3 inline-block font-semibold text-action underline-offset-4 hover:underline">添加店铺</Link>
        </div>
      ) : (
        <RecommendCard
          recommendation={recommendation}
          candidateCount={candidateCount}
          remainingCount={ranked.length}
          busy={busy}
          accepted={accepted}
          error={error}
          onAccept={() => void acceptRecommendation()}
          onSkip={() => void skipRecommendation()}
        />
      )}
    </div>
  );
}
