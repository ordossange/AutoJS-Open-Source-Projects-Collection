import { describe, expect, it } from 'vitest';

import { assessReviewBatch, assessSingleReview } from '@/lib/domain/review-risk';
import {
  RECOMMENDATION_WEIGHTS,
  createSeededRandom,
  rankRecommendations,
  type RecommendationCandidate,
} from '@/lib/domain/recommender';
import type { RecommendationEvent, ReviewCapture, Shop } from '@/lib/domain/types';

const NOW = new Date('2026-07-16T05:00:00.000Z');
const AREA_ID = '20000000-0000-4000-8000-000000000001';

function createShop(index: number): Shop {
  const suffix = index.toString().padStart(12, '0');
  return {
    id: `20000000-0000-4000-8000-${suffix}`,
    areaId: AREA_ID,
    name: `测试店铺 ${index}`,
    normalizedName: `测试店铺${index}`,
    category: '正餐',
    address: null,
    platform: 'taobao-flash',
    platformShopId: `tb-${index}`,
    enabled: true,
    createdAt: NOW.toISOString(),
    updatedAt: NOW.toISOString(),
  };
}

function createCandidate(index: number): RecommendationCandidate {
  return { shop: createShop(index), dishes: [], ratings: [], events: [], captures: [] };
}

function createEvent(
  shop: Shop,
  action: RecommendationEvent['action'],
  index: number,
): RecommendationEvent {
  return {
    id: `21000000-0000-4000-8000-${index.toString().padStart(12, '0')}`,
    areaId: AREA_ID,
    shopId: shop.id,
    dishId: null,
    action,
    categoryFilter: null,
    createdAt: '2026-07-01T05:00:00.000Z',
  };
}

function createCapture(shop: Shop, score: number, index: number): ReviewCapture {
  const level = score < 30 ? 'low' : score < 60 ? 'medium' : 'high';
  return {
    schemaVersion: 1,
    captureId: `22000000-0000-4000-8000-${index.toString().padStart(12, '0')}`,
    contentFingerprint: index.toString(16).padStart(64, '0'),
    installationId: '22000000-0000-4000-8000-999999999999',
    platform: 'taobao-flash',
    capturedAt: NOW.toISOString(),
    shopCandidates: [],
    screenCount: 1,
    reviewCount: 1,
    risk: {
      score,
      level,
      signals: [
        { code: 'test_signal', label: '测试线索', severity: 'weak', matchedReviewCount: 1 },
      ],
    },
    samples: [],
    dishMentions: [],
    areaId: AREA_ID,
    shopId: shop.id,
    linkStatus: 'linked',
    importedAt: NOW.toISOString(),
  };
}

const options = {
  areaId: AREA_ID,
  now: NOW,
  rng: () => 0.5,
};

describe('评论可疑度', () => {
  it('无命中时显示证据不足', () => {
    expect(assessReviewBatch(['米饭温度合适，送达也及时'])).toMatchObject({
      score: 0,
      level: 'insufficient',
      signals: [],
    });
  });

  it('按高、中、弱线索权重计算单条分数', () => {
    expect(assessSingleReview('绝绝子').score).toBe(12);
    expect(assessSingleReview('味道不错').score).toBe(24);
    expect(assessSingleReview('这家是全网第一').score).toBe(30);
    expect(assessSingleReview('五星好评返现').score).toBe(55);
    expect(assessSingleReview('加微信，五星好评返现').score).toBe(100);
  });

  it('按 0.6 最高分加 0.4 平均分计算批次等级', () => {
    const result = assessReviewBatch(['加微信，五星好评返现', '米饭温度合适']);

    expect(result.score).toBe(80);
    expect(result.level).toBe('high');
    expect(result.samples).toHaveLength(1);
    expect(result.samples[0].text.length).toBeLessThanOrEqual(120);
  });

  it('严格使用 30 和 60 的等级边界', () => {
    expect(assessReviewBatch(['这家是全网第一']).level).toBe('medium');
    expect(assessReviewBatch(['闭眼入，这家是全网第一']).level).toBe('high');
  });
});

describe('纯推荐器', () => {
  it('六项权重之和固定为 100', () => {
    expect(Object.values(RECOMMENDATION_WEIGHTS).reduce((total, value) => total + value, 0)).toBe(
      100,
    );
  });

  it('保留零评论、零评分店铺并按中性值计分', () => {
    const candidates = [createCandidate(1), createCandidate(2)];
    const ranked = rankRecommendations(candidates, options);

    expect(ranked).toHaveLength(2);
    expect(ranked.every((item) => item.breakdown.personalRating === 20)).toBe(true);
    expect(ranked.every((item) => item.breakdown.reviewRisk === 2.5)).toBe(true);
  });

  it('个人评分能显著改变排序', () => {
    const liked = createCandidate(1);
    const avoided = createCandidate(2);
    liked.ratings = [
      {
        id: '23000000-0000-4000-8000-000000000001',
        shopId: liked.shop.id,
        value: 'liked',
        note: null,
        createdAt: NOW.toISOString(),
      },
    ];
    avoided.ratings = [
      {
        id: '23000000-0000-4000-8000-000000000002',
        shopId: avoided.shop.id,
        value: 'avoid',
        note: null,
        createdAt: NOW.toISOString(),
      },
    ];

    expect(rankRecommendations([avoided, liked], options)[0].shop.id).toBe(liked.shop.id);
  });

  it('按实际时刻而非 ISO 字符串选择最新评分', () => {
    const candidate = createCandidate(1);
    candidate.ratings = [
      {
        id: '23000000-0000-4000-8000-000000000010',
        shopId: candidate.shop.id,
        value: 'avoid',
        note: null,
        createdAt: '2026-07-16T00:30:00+08:00',
      },
      {
        id: '23000000-0000-4000-8000-000000000011',
        shopId: candidate.shop.id,
        value: 'liked',
        note: null,
        createdAt: '2026-07-15T20:00:00Z',
      },
    ];

    expect(rankRecommendations([candidate], options)[0].breakdown.personalRating).toBe(40);
  });

  it('采纳与跳过历史能改变排序', () => {
    const accepted = createCandidate(1);
    const skipped = createCandidate(2);
    accepted.events = [createEvent(accepted.shop, 'accepted', 1)];
    skipped.events = [createEvent(skipped.shop, 'skipped', 2)];

    const ranked = rankRecommendations([skipped, accepted], options);
    expect(ranked[0].shop.id).toBe(accepted.shop.id);
    expect(ranked[0].breakdown.behaviorHistory).toBeGreaterThan(
      ranked[1].breakdown.behaviorHistory,
    );
  });

  it('评论风险最多只造成 5 分的弱调整', () => {
    const lowerRisk = createCandidate(1);
    const higherRisk = createCandidate(2);
    lowerRisk.captures = [createCapture(lowerRisk.shop, 10, 1)];
    higherRisk.captures = [createCapture(higherRisk.shop, 100, 2)];

    const ranked = rankRecommendations([higherRisk, lowerRisk], options);
    const difference =
      ranked[0].breakdown.reviewRisk - ranked[1].breakdown.reviewRisk;
    expect(ranked[0].shop.id).toBe(lowerRisk.shop.id);
    expect(difference).toBeLessThanOrEqual(5);
  });

  it('评论风险不会盖过明确的个人偏好和采纳历史', () => {
    const preferred = createCandidate(1);
    const avoided = createCandidate(2);
    preferred.ratings = [
      {
        id: '23000000-0000-4000-8000-000000000003',
        shopId: preferred.shop.id,
        value: 'liked',
        note: null,
        createdAt: NOW.toISOString(),
      },
    ];
    avoided.ratings = [
      {
        id: '23000000-0000-4000-8000-000000000004',
        shopId: avoided.shop.id,
        value: 'avoid',
        note: null,
        createdAt: NOW.toISOString(),
      },
    ];
    preferred.events = [createEvent(preferred.shop, 'accepted', 3)];
    avoided.events = [createEvent(avoided.shop, 'skipped', 4)];
    preferred.captures = [createCapture(preferred.shop, 100, 3)];
    avoided.captures = [createCapture(avoided.shop, 10, 4)];

    expect(rankRecommendations([avoided, preferred], options)[0].shop.id).toBe(
      preferred.shop.id,
    );
  });

  it('菜品线索加分但无菜品店仍保留在候选中', () => {
    const withDish = createCandidate(1);
    const withoutDish = createCandidate(2);
    withDish.dishes = [
      {
        id: '24000000-0000-4000-8000-000000000001',
        shopId: withDish.shop.id,
        name: '招牌炒饭',
        normalizedName: '招牌炒饭',
        sources: ['recommended', 'review'],
        mentionCount: 10,
        createdAt: NOW.toISOString(),
        updatedAt: NOW.toISOString(),
      },
    ];

    const ranked = rankRecommendations([withoutDish, withDish], options);
    expect(ranked).toHaveLength(2);
    expect(ranked[0].shop.id).toBe(withDish.shop.id);
    expect(ranked[0].breakdown.dishEvidence).toBe(15);
  });

  it('固定时钟和随机种子产生稳定结果', () => {
    const candidates = [createCandidate(1), createCandidate(2), createCandidate(3)];
    const first = rankRecommendations(candidates, {
      ...options,
      rng: createSeededRandom('same-seed'),
    });
    const second = rankRecommendations([...candidates].reverse(), {
      ...options,
      rng: createSeededRandom('same-seed'),
    });

    expect(second).toEqual(first);
  });

  it('候选不少于五家时连续排除五次不重复', () => {
    const candidates = Array.from({ length: 5 }, (_, index) => createCandidate(index + 1));
    const excluded = new Set<string>();

    for (let index = 0; index < 5; index += 1) {
      const recommendation = rankRecommendations(candidates, {
        ...options,
        excludedShopIds: excluded,
        rng: createSeededRandom(index),
      })[0];
      expect(recommendation).toBeDefined();
      excluded.add(recommendation.shop.id);
    }

    expect(excluded.size).toBe(5);
  });
});
