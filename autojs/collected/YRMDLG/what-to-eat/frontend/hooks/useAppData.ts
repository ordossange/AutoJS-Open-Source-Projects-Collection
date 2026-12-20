'use client';

import { useLiveQuery } from 'dexie-react-hooks';

import { repository } from '@/lib/data/repository';
import type {
  Area,
  Dish,
  Rating,
  RecommendationEvent,
  ReviewCapture,
  Setting,
  Shop,
} from '@/lib/domain/types';

const EMPTY_AREAS: Area[] = [];
const EMPTY_SHOPS: Shop[] = [];
const EMPTY_DISHES: Dish[] = [];
const EMPTY_RATINGS: Rating[] = [];
const EMPTY_EVENTS: RecommendationEvent[] = [];
const EMPTY_CAPTURES: ReviewCapture[] = [];

export function useAppData() {
  const areas = useLiveQuery(() => repository.listAreas(), []);
  const setting = useLiveQuery(() => repository.getSetting(), []);
  const activeArea =
    setting?.activeAreaId === null
      ? null
      : (areas?.find((area) => area.id === setting?.activeAreaId) ?? null);

  return {
    areas: areas ?? EMPTY_AREAS,
    setting: setting ?? null,
    activeArea,
    loading: areas === undefined || setting === undefined,
  };
}

export function useAreas(): { areas: Area[]; loading: boolean } {
  const areas = useLiveQuery(() => repository.listAreas(), []);
  return { areas: areas ?? EMPTY_AREAS, loading: areas === undefined };
}

export function useSetting(): { setting: Setting | null; loading: boolean } {
  const setting = useLiveQuery(() => repository.getSetting(), []);
  return { setting: setting ?? null, loading: setting === undefined };
}

export function useShops(areaId?: string | null): { shops: Shop[]; loading: boolean } {
  const shops = useLiveQuery(
    () => (areaId === null ? [] : repository.listShops(areaId)),
    [areaId],
  );
  return { shops: shops ?? EMPTY_SHOPS, loading: shops === undefined };
}

export function useShop(shopId: string | null): { shop: Shop | null; loading: boolean } {
  const shop = useLiveQuery(
    async () => (shopId === null ? null : ((await repository.getShop(shopId)) ?? null)),
    [shopId],
  );
  return { shop: shop ?? null, loading: shop === undefined };
}

export function useDishes(shopId: string | null): { dishes: Dish[]; loading: boolean } {
  const dishes = useLiveQuery(
    () => (shopId === null ? [] : repository.listDishes(shopId)),
    [shopId],
  );
  return { dishes: dishes ?? EMPTY_DISHES, loading: dishes === undefined };
}

export function useRatings(shopId: string | null): { ratings: Rating[]; loading: boolean } {
  const ratings = useLiveQuery(
    () => (shopId === null ? [] : repository.listRatings(shopId)),
    [shopId],
  );
  return { ratings: ratings ?? EMPTY_RATINGS, loading: ratings === undefined };
}

export function useRecommendationEvents(limit?: number): {
  events: RecommendationEvent[];
  loading: boolean;
} {
  const events = useLiveQuery(() => repository.listRecommendationEvents(limit), [limit]);
  return { events: events ?? EMPTY_EVENTS, loading: events === undefined };
}

export function useReviewCaptures(linkStatus?: ReviewCapture['linkStatus']): {
  captures: ReviewCapture[];
  loading: boolean;
} {
  const captures = useLiveQuery(
    () => repository.listReviewCaptures(linkStatus),
    [linkStatus],
  );
  return { captures: captures ?? EMPTY_CAPTURES, loading: captures === undefined };
}
