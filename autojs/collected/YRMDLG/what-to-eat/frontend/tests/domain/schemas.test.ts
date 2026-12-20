import { describe, expect, it } from 'vitest';

import {
  areaSchema,
  backupBundleV1Schema,
  captureEnvelopeV1Schema,
  dishSchema,
  ratingSchema,
  recommendationEventSchema,
  reviewCaptureSchema,
  settingSchema,
  shopSchema,
} from '@/lib/domain/schemas';
import type { BackupBundleV1, CaptureEnvelopeV1, ReviewCapture } from '@/lib/domain/types';

const NOW = '2026-07-16T04:50:00.000Z';
const AREA_ID = '00000000-0000-4000-8000-000000000001';
const SHOP_ID = '00000000-0000-4000-8000-000000000002';
const DISH_ID = '00000000-0000-4000-8000-000000000003';
const RATING_ID = '00000000-0000-4000-8000-000000000004';
const EVENT_ID = '00000000-0000-4000-8000-000000000005';
const CAPTURE_ID = '00000000-0000-4000-8000-000000000006';
const INSTALLATION_ID = '00000000-0000-4000-8000-000000000007';

function createEnvelope(overrides: Partial<CaptureEnvelopeV1> = {}): CaptureEnvelopeV1 {
  return {
    schemaVersion: 1,
    captureId: CAPTURE_ID,
    contentFingerprint: 'a'.repeat(64),
    installationId: INSTALLATION_ID,
    platform: 'taobao-flash',
    capturedAt: NOW,
    shopCandidates: [],
    screenCount: 1,
    reviewCount: 1,
    risk: { score: 0, level: 'insufficient', signals: [] },
    samples: [],
    dishMentions: [],
    ...overrides,
  };
}

function createBackup(): BackupBundleV1 {
  const envelope = createEnvelope({
    shopCandidates: [{ name: '测试小馆', platformShopId: 'tb-1', ocrConfidence: 0.98 }],
    risk: {
      score: 35,
      level: 'medium',
      signals: [
        { code: 'template_phrase', label: '重复模板表达', severity: 'medium', matchedReviewCount: 1 },
      ],
    },
    samples: [{ text: '味道不错，下次还会再来', score: 35, signalCodes: ['template_phrase'] }],
    dishMentions: [{ name: '招牌炒饭', mentionCount: 1, sources: ['review'] }],
  });
  const reviewCapture: ReviewCapture = {
    ...envelope,
    areaId: AREA_ID,
    shopId: SHOP_ID,
    linkStatus: 'linked',
    importedAt: NOW,
  };

  return {
    backupVersion: 1,
    databaseVersion: 3,
    captureProtocolVersion: 1,
    exportedAt: NOW,
    data: {
      areas: [{ id: AREA_ID, name: '家', address: null, createdAt: NOW, updatedAt: NOW }],
      shops: [
        {
          id: SHOP_ID,
          areaId: AREA_ID,
          name: '测试小馆',
          normalizedName: '测试小馆',
          category: '炒饭',
          address: null,
          platform: 'taobao-flash',
          platformShopId: 'tb-1',
          enabled: true,
          createdAt: NOW,
          updatedAt: NOW,
        },
      ],
      dishes: [
        {
          id: DISH_ID,
          shopId: SHOP_ID,
          name: '招牌炒饭',
          normalizedName: '招牌炒饭',
          sources: ['review'],
          mentionCount: 1,
          createdAt: NOW,
          updatedAt: NOW,
        },
      ],
      ratings: [{ id: RATING_ID, shopId: SHOP_ID, value: 'liked', note: null, createdAt: NOW }],
      recommendationEvents: [
        {
          id: EVENT_ID,
          areaId: AREA_ID,
          shopId: SHOP_ID,
          dishId: DISH_ID,
          action: 'accepted',
          categoryFilter: null,
          createdAt: NOW,
        },
      ],
      reviewCaptures: [reviewCapture],
      settings: [
        {
          id: 'app',
          activeAreaId: AREA_ID,
          lastSeenAppVersion: null,
          createdAt: NOW,
          updatedAt: NOW,
        },
      ],
    },
  };
}

describe('领域实体 Schema', () => {
  it('接受七类合法实体', () => {
    const backup = createBackup();

    expect(areaSchema.safeParse(backup.data.areas[0]).success).toBe(true);
    expect(shopSchema.safeParse(backup.data.shops[0]).success).toBe(true);
    expect(dishSchema.safeParse(backup.data.dishes[0]).success).toBe(true);
    expect(ratingSchema.safeParse(backup.data.ratings[0]).success).toBe(true);
    expect(recommendationEventSchema.safeParse(backup.data.recommendationEvents[0]).success).toBe(true);
    expect(reviewCaptureSchema.safeParse(backup.data.reviewCaptures[0]).success).toBe(true);
    expect(settingSchema.safeParse(backup.data.settings[0]).success).toBe(true);
  });

  it('拒绝旧真假评论字段和未知字段', () => {
    const legacyShop = { ...createBackup().data.shops[0], realReviewCount: 20 };
    const legacyCapture = { ...createEnvelope(), isFake: false, confidence: 0.92, source: 'cloud' };

    expect(shopSchema.safeParse(legacyShop).success).toBe(false);
    expect(captureEnvelopeV1Schema.safeParse(legacyCapture).success).toBe(false);
  });
});

describe('CaptureEnvelopeV1', () => {
  it('允许缺少店铺候选的本地收件箱采集', () => {
    expect(captureEnvelopeV1Schema.parse(createEnvelope()).shopCandidates).toEqual([]);
  });

  it('拒绝协议版本、隐私字段和完整评论批次', () => {
    const invalidEnvelope = {
      ...createEnvelope(),
      schemaVersion: 2,
      deviceSerial: '不得采集',
      reviews: ['不得保存完整评论'],
    };
    const result = captureEnvelopeV1Schema.safeParse(invalidEnvelope);

    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.some((issue) => issue.message.includes('采集协议版本'))).toBe(true);
    }
  });

  it('拒绝与分数不一致的等级和超过总评论数的命中数', () => {
    const result = captureEnvelopeV1Schema.safeParse(
      createEnvelope({
        reviewCount: 1,
        risk: {
          score: 65,
          level: 'low',
          signals: [
            { code: 'reward_incentive', label: '好评奖励诱导', severity: 'high', matchedReviewCount: 2 },
          ],
        },
      }),
    );

    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.map((issue) => issue.message)).toEqual(
        expect.arrayContaining(['可疑度等级与分数或线索不一致', '线索命中评论数不能超过识别评论总数']),
      );
    }
  });
});

describe('BackupBundleV1', () => {
  it('接受引用完整的完整本地快照', () => {
    expect(backupBundleV1Schema.safeParse(createBackup()).success).toBe(true);
  });

  it('拒绝不兼容的备份版本', () => {
    const backup = { ...createBackup(), backupVersion: 2 };
    const result = backupBundleV1Schema.safeParse(backup);

    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues[0]?.message).toContain('备份格式版本');
    }
  });

  it('拒绝重复记录和悬空引用', () => {
    const backup = createBackup();
    backup.data.areas.push({ ...backup.data.areas[0] });
    backup.data.dishes[0].shopId = '00000000-0000-4000-8000-000000000099';
    const result = backupBundleV1Schema.safeParse(backup);

    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.map((issue) => issue.message)).toEqual(
        expect.arrayContaining(['备份中存在重复记录', '菜品引用的店铺不存在']),
      );
    }
  });
});
