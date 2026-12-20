import { z } from 'zod';

import {
  BACKUP_VERSION,
  CAPTURE_PROTOCOL_VERSION,
  DATABASE_VERSION,
  type Area,
  type BackupBundleV1,
  type CaptureEnvelopeV1,
  type Dish,
  type DishMention,
  type Rating,
  type RecommendationEvent,
  type ReviewCapture,
  type RiskAssessment,
  type Setting,
  type Shop,
} from './types';

const entityIdSchema = z.uuid({ error: 'ID 必须是有效的 UUID' });
const isoDateTimeSchema = z.iso.datetime({
  offset: true,
  error: '时间必须是带时区的 ISO 8601 格式',
});
const shortTextSchema = z.string().trim().min(1, '内容不能为空');
const nullableText = (maxLength: number) =>
  z.string().trim().min(1, '内容不能为空').max(maxLength, `内容不能超过 ${maxLength} 个字符`).nullable();

export const areaSchema = z.strictObject({
  id: entityIdSchema,
  name: shortTextSchema.max(40, '区域名称不能超过 40 个字符'),
  address: nullableText(120),
  createdAt: isoDateTimeSchema,
  updatedAt: isoDateTimeSchema,
}) satisfies z.ZodType<Area>;

export const shopSchema = z.strictObject({
  id: entityIdSchema,
  areaId: entityIdSchema,
  name: shortTextSchema.max(80, '店铺名称不能超过 80 个字符'),
  normalizedName: shortTextSchema.max(80, '规范化店铺名称不能超过 80 个字符'),
  category: nullableText(40),
  address: nullableText(160),
  platform: z.literal('taobao-flash', { error: '当前仅支持淘宝闪购' }),
  platformShopId: nullableText(128),
  enabled: z.boolean(),
  createdAt: isoDateTimeSchema,
  updatedAt: isoDateTimeSchema,
}) satisfies z.ZodType<Shop>;

const dishSourceSchema = z.enum(['recommended', 'review', 'manual']);

export const dishSchema = z.strictObject({
  id: entityIdSchema,
  shopId: entityIdSchema,
  name: z.string().trim().min(2, '菜品名称至少 2 个字符').max(20, '菜品名称不能超过 20 个字符'),
  normalizedName: z.string().trim().min(2).max(20),
  sources: z
    .array(dishSourceSchema)
    .min(1, '菜品至少需要一个来源')
    .max(3)
    .refine((sources) => new Set(sources).size === sources.length, '菜品来源不能重复'),
  mentionCount: z.number().int().min(0).max(10_000),
  createdAt: isoDateTimeSchema,
  updatedAt: isoDateTimeSchema,
}) satisfies z.ZodType<Dish>;

export const ratingSchema = z.strictObject({
  id: entityIdSchema,
  shopId: entityIdSchema,
  value: z.enum(['liked', 'neutral', 'avoid'], { error: '评分必须是喜欢、一般或避开' }),
  note: nullableText(300),
  createdAt: isoDateTimeSchema,
}) satisfies z.ZodType<Rating>;

export const recommendationEventSchema = z.strictObject({
  id: entityIdSchema,
  areaId: entityIdSchema,
  shopId: entityIdSchema,
  dishId: entityIdSchema.nullable(),
  action: z.enum(['accepted', 'skipped'], { error: '推荐行为必须是采纳或跳过' }),
  categoryFilter: nullableText(40),
  createdAt: isoDateTimeSchema,
}) satisfies z.ZodType<RecommendationEvent>;

const riskSignalSchema = z.strictObject({
  code: z.string().trim().regex(/^[a-z][a-z0-9_]{1,47}$/, '风险线索代码格式无效'),
  label: shortTextSchema.max(40, '风险线索说明不能超过 40 个字符'),
  severity: z.enum(['high', 'medium', 'weak']),
  matchedReviewCount: z.number().int().min(1).max(500),
});

const reviewSampleSchema = z.strictObject({
  text: shortTextSchema.max(120, '评论样例不能超过 120 个字符'),
  score: z.number().min(0).max(100),
  signalCodes: z.array(z.string().trim().min(2).max(48)).max(8),
});

const shopCandidateSchema = z.strictObject({
  name: shortTextSchema.max(80, '店铺候选名称不能超过 80 个字符'),
  platformShopId: nullableText(128),
  ocrConfidence: z.number().min(0).max(1).nullable(),
});

const captureDishSourceSchema = z.enum(['recommended', 'review']);

const dishMentionSchema = z.strictObject({
  name: z.string().trim().min(2, '菜品名称至少 2 个字符').max(20, '菜品名称不能超过 20 个字符'),
  mentionCount: z.number().int().min(1).max(500),
  sources: z
    .array(captureDishSourceSchema)
    .min(1)
    .max(2)
    .refine((sources) => new Set(sources).size === sources.length, '菜品来源不能重复'),
}) satisfies z.ZodType<DishMention>;

const riskAssessmentSchema = z
  .strictObject({
    score: z.number().min(0).max(100),
    level: z.enum(['insufficient', 'low', 'medium', 'high']),
    signals: z.array(riskSignalSchema).max(8, '风险线索最多保留 8 条'),
  })
  .superRefine((risk, context) => {
    const expectedLevel =
      risk.signals.length === 0
        ? 'insufficient'
        : risk.score < 30
          ? 'low'
          : risk.score < 60
            ? 'medium'
            : 'high';

    if (risk.level !== expectedLevel) {
      context.addIssue({
        code: 'custom',
        path: ['level'],
        message: '可疑度等级与分数或线索不一致',
      });
    }

    if (risk.signals.length === 0 && risk.score !== 0) {
      context.addIssue({
        code: 'custom',
        path: ['score'],
        message: '没有命中线索时可疑度分数必须为 0',
      });
    }
  }) satisfies z.ZodType<RiskAssessment>;

const captureEnvelopeV1BaseSchema = z.strictObject({
  schemaVersion: z.literal(CAPTURE_PROTOCOL_VERSION, { error: '采集协议版本不受支持' }),
  captureId: entityIdSchema,
  contentFingerprint: z.string().regex(/^[a-f0-9]{64}$/, '内容指纹必须是小写 SHA-256'),
  installationId: entityIdSchema,
  platform: z.literal('taobao-flash', { error: '当前仅支持淘宝闪购' }),
  capturedAt: isoDateTimeSchema,
  shopCandidates: z.array(shopCandidateSchema).max(3, '店铺候选最多保留 3 个'),
  screenCount: z.number().int().min(1).max(6, '最多只能采集 6 屏'),
  reviewCount: z.number().int().min(1).max(500),
  risk: riskAssessmentSchema,
  samples: z.array(reviewSampleSchema).max(4, '评论样例最多保留 4 条'),
  dishMentions: z.array(dishMentionSchema).max(20, '菜品提及最多保留 20 条'),
});

function validateCaptureCounts(
  capture: Pick<CaptureEnvelopeV1, 'reviewCount' | 'risk'>,
  context: z.RefinementCtx,
) {
  capture.risk.signals.forEach((signal, index) => {
    if (signal.matchedReviewCount > capture.reviewCount) {
      context.addIssue({
        code: 'custom',
        path: ['risk', 'signals', index, 'matchedReviewCount'],
        message: '线索命中评论数不能超过识别评论总数',
      });
    }
  });
}

export const captureEnvelopeV1Schema = captureEnvelopeV1BaseSchema.superRefine(
  validateCaptureCounts,
) satisfies z.ZodType<CaptureEnvelopeV1>;

export const reviewCaptureSchema = captureEnvelopeV1BaseSchema
  .extend({
    areaId: entityIdSchema.nullable(),
    shopId: entityIdSchema.nullable(),
    linkStatus: z.enum(['inbox', 'linked']),
    importedAt: isoDateTimeSchema,
  })
  .superRefine((capture, context) => {
    validateCaptureCounts(capture, context);
    const fullyLinked = capture.areaId !== null && capture.shopId !== null;

    if ((capture.linkStatus === 'linked') !== fullyLinked) {
      context.addIssue({
        code: 'custom',
        path: ['linkStatus'],
        message: '采集关联状态与区域、店铺关联不一致',
      });
    }
  }) satisfies z.ZodType<ReviewCapture>;

export const settingSchema = z.strictObject({
  id: z.literal('app'),
  activeAreaId: entityIdSchema.nullable(),
  lastSeenAppVersion: nullableText(40),
  createdAt: isoDateTimeSchema,
  updatedAt: isoDateTimeSchema,
}) satisfies z.ZodType<Setting>;

const backupBundleV1BaseSchema = z.strictObject({
  backupVersion: z.literal(BACKUP_VERSION, { error: '备份格式版本不受支持' }),
  databaseVersion: z.literal(DATABASE_VERSION, { error: '数据库版本不受支持' }),
  captureProtocolVersion: z.literal(CAPTURE_PROTOCOL_VERSION, {
    error: '采集协议版本不受支持',
  }),
  exportedAt: isoDateTimeSchema,
  data: z.strictObject({
    areas: z.array(areaSchema).max(1_000),
    shops: z.array(shopSchema).max(10_000),
    dishes: z.array(dishSchema).max(50_000),
    ratings: z.array(ratingSchema).max(50_000),
    recommendationEvents: z.array(recommendationEventSchema).max(100_000),
    reviewCaptures: z.array(reviewCaptureSchema).max(20_000),
    settings: z.array(settingSchema).max(1),
  }),
});

function addDuplicateIssues<T>(
  items: T[],
  getKey: (item: T) => string,
  path: (string | number)[],
  context: z.RefinementCtx,
) {
  const seen = new Set<string>();

  items.forEach((item, index) => {
    const key = getKey(item);
    if (seen.has(key)) {
      context.addIssue({
        code: 'custom',
        path: [...path, index],
        message: '备份中存在重复记录',
      });
    }
    seen.add(key);
  });
}

export const backupBundleV1Schema = backupBundleV1BaseSchema.superRefine((bundle, context) => {
  const { areas, shops, dishes, ratings, recommendationEvents, reviewCaptures, settings } = bundle.data;

  addDuplicateIssues(areas, (item) => item.id, ['data', 'areas'], context);
  addDuplicateIssues(shops, (item) => item.id, ['data', 'shops'], context);
  addDuplicateIssues(dishes, (item) => item.id, ['data', 'dishes'], context);
  addDuplicateIssues(ratings, (item) => item.id, ['data', 'ratings'], context);
  addDuplicateIssues(recommendationEvents, (item) => item.id, ['data', 'recommendationEvents'], context);
  addDuplicateIssues(reviewCaptures, (item) => item.captureId, ['data', 'reviewCaptures'], context);
  addDuplicateIssues(reviewCaptures, (item) => item.contentFingerprint, ['data', 'reviewCaptures'], context);
  addDuplicateIssues(settings, (item) => item.id, ['data', 'settings'], context);

  const areaIds = new Set(areas.map((area) => area.id));
  const shopById = new Map(shops.map((shop) => [shop.id, shop]));
  const dishById = new Map(dishes.map((dish) => [dish.id, dish]));

  shops.forEach((shop, index) => {
    if (!areaIds.has(shop.areaId)) {
      context.addIssue({ code: 'custom', path: ['data', 'shops', index, 'areaId'], message: '店铺引用的区域不存在' });
    }
  });

  dishes.forEach((dish, index) => {
    if (!shopById.has(dish.shopId)) {
      context.addIssue({ code: 'custom', path: ['data', 'dishes', index, 'shopId'], message: '菜品引用的店铺不存在' });
    }
  });

  ratings.forEach((rating, index) => {
    if (!shopById.has(rating.shopId)) {
      context.addIssue({ code: 'custom', path: ['data', 'ratings', index, 'shopId'], message: '评分引用的店铺不存在' });
    }
  });

  recommendationEvents.forEach((event, index) => {
    const shop = shopById.get(event.shopId);
    if (!areaIds.has(event.areaId) || !shop || shop.areaId !== event.areaId) {
      context.addIssue({ code: 'custom', path: ['data', 'recommendationEvents', index], message: '推荐行为的区域或店铺引用无效' });
    }
    if (event.dishId !== null && dishById.get(event.dishId)?.shopId !== event.shopId) {
      context.addIssue({ code: 'custom', path: ['data', 'recommendationEvents', index, 'dishId'], message: '推荐菜品不属于对应店铺' });
    }
  });

  reviewCaptures.forEach((capture, index) => {
    const shop = capture.shopId === null ? undefined : shopById.get(capture.shopId);
    if (capture.areaId !== null && !areaIds.has(capture.areaId)) {
      context.addIssue({ code: 'custom', path: ['data', 'reviewCaptures', index, 'areaId'], message: '采集引用的区域不存在' });
    }
    if (capture.shopId !== null && (!shop || shop.areaId !== capture.areaId)) {
      context.addIssue({ code: 'custom', path: ['data', 'reviewCaptures', index, 'shopId'], message: '采集引用的店铺不存在或区域不一致' });
    }
  });

  settings.forEach((setting, index) => {
    if (setting.activeAreaId !== null && !areaIds.has(setting.activeAreaId)) {
      context.addIssue({ code: 'custom', path: ['data', 'settings', index, 'activeAreaId'], message: '活动区域不存在' });
    }
  });
}) satisfies z.ZodType<BackupBundleV1>;
