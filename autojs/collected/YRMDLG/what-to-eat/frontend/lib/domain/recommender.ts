import type {
  Dish,
  Rating,
  RecommendationEvent,
  ReviewCapture,
  Shop,
} from './types';

export const RECOMMENDATION_WEIGHTS = {
  personalRating: 40,
  behaviorHistory: 25,
  dishEvidence: 15,
  recentRotation: 12,
  reviewRisk: 5,
  random: 3,
} as const;

export interface RecommendationCandidate {
  shop: Shop;
  dishes: readonly Dish[];
  ratings: readonly Rating[];
  events: readonly RecommendationEvent[];
  captures: readonly ReviewCapture[];
}

export interface RecommendationOptions {
  areaId: string;
  categoryFilter?: string | null;
  excludedShopIds?: ReadonlySet<string>;
  now: Date;
  rng: () => number;
}

export interface RecommendationBreakdown {
  personalRating: number;
  behaviorHistory: number;
  dishEvidence: number;
  recentRotation: number;
  reviewRisk: number;
  random: number;
}

export interface RankedRecommendation {
  shop: Shop;
  recommendedDish: Dish | null;
  score: number;
  breakdown: RecommendationBreakdown;
  reasons: string[];
}

const DAY_IN_MS = 24 * 60 * 60 * 1_000;

function clampUnit(value: number): number {
  if (!Number.isFinite(value)) return 0.5;
  return Math.min(1, Math.max(0, value));
}

function roundScore(value: number): number {
  return Math.round(value * 100) / 100;
}

function getPersonalRatingScore(ratings: readonly Rating[], shopId: string): number {
  const latest = ratings
    .filter((rating) => rating.shopId === shopId)
    .sort(
      (left, right) =>
        Date.parse(right.createdAt) - Date.parse(left.createdAt) || left.id.localeCompare(right.id),
    )[0];
  if (!latest) return 0.5;
  if (latest.value === 'liked') return 1;
  if (latest.value === 'avoid') return 0;
  return 0.5;
}

function getBehaviorHistoryScore(events: readonly RecommendationEvent[], shopId: string): number {
  const relevant = events.filter((event) => event.shopId === shopId);
  const accepted = relevant.filter((event) => event.action === 'accepted').length;
  return (accepted + 1) / (relevant.length + 2);
}

function getDishEvidenceScore(dishes: readonly Dish[], shopId: string): number {
  const relevant = dishes.filter((dish) => dish.shopId === shopId);
  if (relevant.length === 0) return 0.5;

  const strongestMention = Math.max(...relevant.map((dish) => dish.mentionCount));
  const mentionEvidence = Math.min(1, strongestMention / 10);
  const recommendedEvidence = relevant.some((dish) => dish.sources.includes('recommended')) ? 1 : 0;
  return Math.min(1, 0.5 + mentionEvidence * 0.35 + recommendedEvidence * 0.15);
}

function getRecentRotationScore(
  events: readonly RecommendationEvent[],
  shopId: string,
  now: Date,
): number {
  const latestTimestamp = events
    .filter((event) => event.shopId === shopId)
    .map((event) => Date.parse(event.createdAt))
    .sort((left, right) => right - left)[0];
  if (latestTimestamp === undefined) return 1;

  const daysSince = Math.max(0, (now.getTime() - latestTimestamp) / DAY_IN_MS);
  if (daysSince < 1) return 0;
  if (daysSince < 3) return 0.35;
  if (daysSince < 7) return 0.65;
  return 1;
}

function getReviewRiskScore(captures: readonly ReviewCapture[], shopId: string): number {
  const scoredCaptures = captures.filter(
    (capture) => capture.shopId === shopId && capture.risk.level !== 'insufficient',
  );
  if (scoredCaptures.length === 0) return 0.5;

  const averageRisk =
    scoredCaptures.reduce((total, capture) => total + capture.risk.score, 0) /
    scoredCaptures.length;
  return 1 - averageRisk / 100;
}

function pickRecommendedDish(dishes: readonly Dish[], shopId: string): Dish | null {
  return (
    dishes
      .filter((dish) => dish.shopId === shopId)
      .sort(
        (left, right) =>
          Number(right.sources.includes('recommended')) -
            Number(left.sources.includes('recommended')) ||
          right.mentionCount - left.mentionCount ||
          left.id.localeCompare(right.id),
      )[0] ?? null
  );
}

function buildReasons(
  personalRating: number,
  history: number,
  dish: Dish | null,
  dishEvidence: number,
  rotation: number,
): string[] {
  const reasons: string[] = [];
  if (personalRating === 1) reasons.push('你曾标记为喜欢');
  if (history > 0.5) reasons.push('过去更常采纳这家店');
  if (dish && dishEvidence > 0.5) reasons.push(`菜品线索较明确：${dish.name}`);
  if (rotation === 1) reasons.push('近期没有选择过');
  return reasons.slice(0, 3);
}

export function rankRecommendations(
  candidates: readonly RecommendationCandidate[],
  options: RecommendationOptions,
): RankedRecommendation[] {
  const filtered = candidates
    .filter(({ shop }) => shop.enabled && shop.areaId === options.areaId)
    .filter(
      ({ shop }) => !options.categoryFilter || shop.category === options.categoryFilter,
    )
    .filter(({ shop }) => !options.excludedShopIds?.has(shop.id))
    .sort((left, right) => left.shop.id.localeCompare(right.shop.id));

  const ranked = filtered.map((candidate) => {
    const { shop } = candidate;
    const personalRating = getPersonalRatingScore(candidate.ratings, shop.id);
    const behaviorHistory = getBehaviorHistoryScore(candidate.events, shop.id);
    const dishEvidence = getDishEvidenceScore(candidate.dishes, shop.id);
    const recentRotation = getRecentRotationScore(candidate.events, shop.id, options.now);
    const reviewRisk = getReviewRiskScore(candidate.captures, shop.id);
    const random = clampUnit(options.rng());
    const recommendedDish = pickRecommendedDish(candidate.dishes, shop.id);
    const breakdown = {
      personalRating: personalRating * RECOMMENDATION_WEIGHTS.personalRating,
      behaviorHistory: behaviorHistory * RECOMMENDATION_WEIGHTS.behaviorHistory,
      dishEvidence: dishEvidence * RECOMMENDATION_WEIGHTS.dishEvidence,
      recentRotation: recentRotation * RECOMMENDATION_WEIGHTS.recentRotation,
      reviewRisk: reviewRisk * RECOMMENDATION_WEIGHTS.reviewRisk,
      random: random * RECOMMENDATION_WEIGHTS.random,
    };
    const score = roundScore(Object.values(breakdown).reduce((total, value) => total + value, 0));

    return {
      shop,
      recommendedDish,
      score,
      breakdown,
      reasons: buildReasons(
        personalRating,
        behaviorHistory,
        recommendedDish,
        dishEvidence,
        recentRotation,
      ),
    };
  });

  return ranked.sort(
    (left, right) => right.score - left.score || left.shop.id.localeCompare(right.shop.id),
  );
}

export function createSeededRandom(seed: string | number): () => number {
  let state = typeof seed === 'number' ? seed >>> 0 : 2_166_136_261;
  if (typeof seed === 'string') {
    for (let index = 0; index < seed.length; index += 1) {
      state ^= seed.charCodeAt(index);
      state = Math.imul(state, 16_777_619) >>> 0;
    }
  }
  if (state === 0) state = 0x6d2b79f5;

  return () => {
    state = (state + 0x6d2b79f5) >>> 0;
    let value = state;
    value = Math.imul(value ^ (value >>> 15), value | 1);
    value ^= value + Math.imul(value ^ (value >>> 7), value | 61);
    return ((value ^ (value >>> 14)) >>> 0) / 4_294_967_296;
  };
}
