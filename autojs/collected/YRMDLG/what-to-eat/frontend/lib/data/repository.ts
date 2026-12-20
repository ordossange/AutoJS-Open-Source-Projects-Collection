import type { ZodType } from 'zod';

import { database, type WhatToEatDatabase } from '@/lib/data/db';
import {
  areaSchema,
  backupBundleV1Schema,
  dishSchema,
  ratingSchema,
  recommendationEventSchema,
  reviewCaptureSchema,
  settingSchema,
  shopSchema,
} from '@/lib/domain/schemas';
import {
  type Area,
  type BackupBundleV1,
  type BackupSnapshotV1,
  type Dish,
  type DishSource,
  type Rating,
  type RecommendationEvent,
  type ReviewCapture,
  type Setting,
  type Shop,
} from '@/lib/domain/types';

export class RepositoryError extends Error {
  constructor(message: string) {
    super(message);
    this.name = 'RepositoryError';
  }
}

export interface CaptureWriteBatch {
  capture: ReviewCapture;
  shop?: Shop;
  dishes?: Dish[];
}

export interface CaptureWriteResult {
  status: 'inserted' | 'duplicate';
  duplicateBy: 'captureId' | 'contentFingerprint' | null;
}

type IdFactory = () => string;

function parseEntity<T>(schema: ZodType<T>, value: unknown, label: string): T {
  const result = schema.safeParse(value);
  if (result.success) return result.data;

  const details = result.error.issues
    .map((issue) => `${issue.path.join('.') || '根对象'}：${issue.message}`)
    .join('；');
  throw new RepositoryError(`${label}数据无效：${details}`);
}

function normalizeEntityName(name: string): string {
  return name.normalize('NFKC').trim().replace(/\s+/g, ' ').toLocaleLowerCase('zh-CN');
}

export class WhatToEatRepository {
  constructor(
    private readonly db: WhatToEatDatabase,
    private readonly createId: IdFactory = () => crypto.randomUUID(),
  ) {}

  async getSetting(): Promise<Setting> {
    const current = await this.db.settings.get('app');
    if (current) return current;

    const setting = this.db.createDefaultSetting();
    await this.db.settings.add(setting);
    return setting;
  }

  async setActiveArea(activeAreaId: string | null): Promise<Setting> {
    return this.db.transaction('rw', [this.db.areas, this.db.settings], async () => {
      if (activeAreaId !== null && !(await this.db.areas.get(activeAreaId))) {
        throw new RepositoryError('无法设置活动区域：区域不存在');
      }

      const current = (await this.db.settings.get('app')) ?? this.db.createDefaultSetting();
      const setting = parseEntity(
        settingSchema,
        { ...current, activeAreaId, updatedAt: this.db.now() },
        '设置',
      );
      await this.db.settings.put(setting);
      return setting;
    });
  }

  async setLastSeenAppVersion(lastSeenAppVersion: string | null): Promise<Setting> {
    return this.db.transaction('rw', this.db.settings, async () => {
      const current = (await this.db.settings.get('app')) ?? this.db.createDefaultSetting();
      const setting = parseEntity(
        settingSchema,
        { ...current, lastSeenAppVersion, updatedAt: this.db.now() },
        '设置',
      );
      await this.db.settings.put(setting);
      return setting;
    });
  }

  listAreas(): Promise<Area[]> {
    return this.db.areas.orderBy('name').toArray();
  }

  getArea(id: string): Promise<Area | undefined> {
    return this.db.areas.get(id);
  }

  async saveArea(value: Area): Promise<Area> {
    const area = parseEntity(areaSchema, value, '区域');
    await this.db.transaction('rw', this.db.areas, async () => {
      const duplicate = await this.db.areas.where('name').equalsIgnoreCase(area.name).first();
      if (duplicate && duplicate.id !== area.id) {
        throw new RepositoryError('区域名称已存在');
      }
      await this.db.areas.put(area);
    });
    return area;
  }

  async deleteArea(id: string): Promise<void> {
    await this.db.transaction('rw', this.db.tables, async () => {
      const shopIds = (await this.db.shops.where('areaId').equals(id).primaryKeys()) as string[];

      if (shopIds.length > 0) {
        await this.db.dishes.where('shopId').anyOf(shopIds).delete();
        await this.db.ratings.where('shopId').anyOf(shopIds).delete();
        await this.db.recommendationEvents.where('shopId').anyOf(shopIds).delete();
        await this.db.shops.bulkDelete(shopIds);
      }

      await this.db.reviewCaptures.where('areaId').equals(id).modify({
        areaId: null,
        shopId: null,
        linkStatus: 'inbox',
      });
      await this.db.recommendationEvents.where('areaId').equals(id).delete();
      await this.db.areas.delete(id);

      const setting = await this.db.settings.get('app');
      if (setting?.activeAreaId === id) {
        await this.db.settings.put({
          ...setting,
          activeAreaId: null,
          updatedAt: this.db.now(),
        });
      }
    });
  }

  async listShops(areaId?: string): Promise<Shop[]> {
    const shops = areaId
      ? await this.db.shops.where('areaId').equals(areaId).toArray()
      : await this.db.shops.toArray();

    return shops.sort(
      (left, right) =>
        left.name.localeCompare(right.name, 'zh-CN') || left.id.localeCompare(right.id),
    );
  }

  getShop(id: string): Promise<Shop | undefined> {
    return this.db.shops.get(id);
  }

  findShopByPlatformId(platformShopId: string): Promise<Shop | undefined> {
    return this.db.shops.where('platformShopId').equals(platformShopId).first();
  }

  findShopByNormalizedName(areaId: string, normalizedName: string): Promise<Shop | undefined> {
    return this.db.shops.where('[areaId+normalizedName]').equals([areaId, normalizedName]).first();
  }

  async saveShop(value: Shop): Promise<Shop> {
    const shop = parseEntity(shopSchema, value, '店铺');
    await this.db.transaction('rw', [this.db.areas, this.db.shops], async () => {
      await this.assertAreaExists(shop.areaId);
      await this.assertShopUnique(shop);
      await this.db.shops.put(shop);
    });
    return shop;
  }

  async deleteShop(id: string): Promise<void> {
    await this.db.transaction(
      'rw',
      [
        this.db.shops,
        this.db.dishes,
        this.db.ratings,
        this.db.recommendationEvents,
        this.db.reviewCaptures,
      ],
      async () => {
        await this.db.dishes.where('shopId').equals(id).delete();
        await this.db.ratings.where('shopId').equals(id).delete();
        await this.db.recommendationEvents.where('shopId').equals(id).delete();
        await this.db.reviewCaptures.where('shopId').equals(id).modify({
          shopId: null,
          linkStatus: 'inbox',
        });
        await this.db.shops.delete(id);
      },
    );
  }

  listDishes(shopId: string): Promise<Dish[]> {
    return this.db.dishes.where('shopId').equals(shopId).sortBy('name');
  }

  async saveDish(value: Dish): Promise<Dish> {
    const dish = parseEntity(dishSchema, value, '菜品');
    await this.db.transaction('rw', [this.db.shops, this.db.dishes], async () => {
      await this.assertShopExists(dish.shopId);
      const duplicate = await this.db.dishes
        .where('[shopId+normalizedName]')
        .equals([dish.shopId, dish.normalizedName])
        .first();
      if (duplicate && duplicate.id !== dish.id) {
        throw new RepositoryError('该店铺已存在同名菜品');
      }
      await this.db.dishes.put(dish);
    });
    return dish;
  }

  async deleteDish(id: string): Promise<void> {
    await this.db.transaction('rw', [this.db.dishes, this.db.recommendationEvents], async () => {
      await this.db.recommendationEvents.where('dishId').equals(id).modify({ dishId: null });
      await this.db.dishes.delete(id);
    });
  }

  listRatings(shopId: string): Promise<Rating[]> {
    return this.db.ratings.where('[shopId+createdAt]').between([shopId, ''], [shopId, '\uffff']).toArray();
  }

  async saveRating(value: Rating): Promise<Rating> {
    const rating = parseEntity(ratingSchema, value, '评分');
    await this.db.transaction('rw', [this.db.shops, this.db.ratings], async () => {
      await this.assertShopExists(rating.shopId);
      await this.db.ratings.put(rating);
    });
    return rating;
  }

  async saveRecommendationEvent(value: RecommendationEvent): Promise<RecommendationEvent> {
    const event = parseEntity(recommendationEventSchema, value, '推荐行为');
    await this.db.transaction(
      'rw',
      [this.db.areas, this.db.shops, this.db.dishes, this.db.recommendationEvents],
      async () => {
        await this.assertRecommendationReferences(event);
        await this.db.recommendationEvents.put(event);
      },
    );
    return event;
  }

  listRecommendationEvents(limit?: number): Promise<RecommendationEvent[]> {
    const collection = this.db.recommendationEvents.orderBy('createdAt').reverse();
    return limit === undefined ? collection.toArray() : collection.limit(limit).toArray();
  }

  getReviewCapture(captureId: string): Promise<ReviewCapture | undefined> {
    return this.db.reviewCaptures.get(captureId);
  }

  findReviewCaptureByFingerprint(contentFingerprint: string): Promise<ReviewCapture | undefined> {
    return this.db.reviewCaptures.where('contentFingerprint').equals(contentFingerprint).first();
  }

  listReviewCaptures(linkStatus?: ReviewCapture['linkStatus']): Promise<ReviewCapture[]> {
    const collection = linkStatus
      ? this.db.reviewCaptures.where('linkStatus').equals(linkStatus)
      : this.db.reviewCaptures.toCollection();
    return collection.reverse().sortBy('importedAt');
  }

  async saveReviewCapture(value: ReviewCapture): Promise<ReviewCapture> {
    const capture = parseEntity(reviewCaptureSchema, value, '采集');
    await this.db.transaction(
      'rw',
      [this.db.areas, this.db.shops, this.db.reviewCaptures],
      async () => {
        await this.assertCaptureReferences(capture);
        await this.assertCaptureUnique(capture);
        await this.db.reviewCaptures.add(capture);
      },
    );
    return capture;
  }

  async saveCaptureBatch(value: CaptureWriteBatch): Promise<CaptureWriteResult> {
    const capture = parseEntity(reviewCaptureSchema, value.capture, '采集');
    const shop = value.shop ? parseEntity(shopSchema, value.shop, '店铺') : undefined;
    const dishes = (value.dishes ?? []).map((dish) => parseEntity(dishSchema, dish, '菜品'));

    return this.db.transaction(
      'rw',
      [this.db.areas, this.db.shops, this.db.dishes, this.db.reviewCaptures],
      async () => {
        const sameCaptureId = await this.db.reviewCaptures.get(capture.captureId);
        if (sameCaptureId) {
          if (sameCaptureId.contentFingerprint !== capture.contentFingerprint) {
            throw new RepositoryError('采集 ID 与内容指纹冲突');
          }
          return { status: 'duplicate', duplicateBy: 'captureId' };
        }
        if (
          await this.db.reviewCaptures.where('contentFingerprint').equals(capture.contentFingerprint).first()
        ) {
          return { status: 'duplicate', duplicateBy: 'contentFingerprint' };
        }

        if (shop) {
          await this.assertAreaExists(shop.areaId);
          await this.assertShopUnique(shop);
          await this.db.shops.put(shop);
        }

        await this.assertCaptureReferences(capture);
        for (const dish of dishes) {
          if (dish.shopId !== capture.shopId) {
            throw new RepositoryError('采集菜品不属于关联店铺');
          }
          await this.mergeDish(dish);
        }

        await this.db.reviewCaptures.add(capture);
        return { status: 'inserted', duplicateBy: null };
      },
    );
  }

  async linkReviewCapture(captureId: string, areaId: string, shopId: string): Promise<ReviewCapture> {
    return this.db.transaction(
      'rw',
      [this.db.areas, this.db.shops, this.db.dishes, this.db.reviewCaptures],
      async () => {
        const current = await this.db.reviewCaptures.get(captureId);
        if (!current) throw new RepositoryError('待关联采集不存在');
        if (
          current.linkStatus === 'linked' &&
          (current.areaId !== areaId || current.shopId !== shopId)
        ) {
          throw new RepositoryError('已关联采集不能改绑其他店铺');
        }

        const capture = parseEntity(
          reviewCaptureSchema,
          { ...current, areaId, shopId, linkStatus: 'linked' },
          '采集',
        );
        await this.assertCaptureReferences(capture);

        const timestamp = this.db.now();
        for (const mention of current.dishMentions) {
          const dish = parseEntity(
            dishSchema,
            {
              id: this.createId(),
              shopId,
              name: mention.name,
              normalizedName: normalizeEntityName(mention.name),
              sources: mention.sources,
              mentionCount: mention.mentionCount,
              createdAt: timestamp,
              updatedAt: timestamp,
            },
            '采集菜品',
          );
          await this.mergeDish(dish);
        }

        await this.db.reviewCaptures.put(capture);
        return capture;
      },
    );
  }

  async createSnapshot(): Promise<BackupSnapshotV1> {
    return this.db.transaction('r', this.db.tables, async () => ({
      areas: await this.db.areas.toArray(),
      shops: await this.db.shops.toArray(),
      dishes: await this.db.dishes.toArray(),
      ratings: await this.db.ratings.toArray(),
      recommendationEvents: await this.db.recommendationEvents.toArray(),
      reviewCaptures: await this.db.reviewCaptures.toArray(),
      settings: await this.db.settings.toArray(),
    }));
  }

  async replaceSnapshot(bundleValue: BackupBundleV1): Promise<void> {
    const bundle = parseEntity(backupBundleV1Schema, bundleValue, '备份');
    await this.db.transaction('rw', this.db.tables, async () => {
      await this.clearTables();
      await this.db.areas.bulkAdd(bundle.data.areas);
      await this.db.shops.bulkAdd(bundle.data.shops);
      await this.db.dishes.bulkAdd(bundle.data.dishes);
      await this.db.ratings.bulkAdd(bundle.data.ratings);
      await this.db.recommendationEvents.bulkAdd(bundle.data.recommendationEvents);
      await this.db.reviewCaptures.bulkAdd(bundle.data.reviewCaptures);
      if (bundle.data.settings.length > 0) {
        await this.db.settings.bulkAdd(bundle.data.settings);
      } else {
        await this.db.settings.add(this.db.createDefaultSetting());
      }
    });
  }

  async clearAll(): Promise<void> {
    await this.db.transaction('rw', this.db.tables, async () => {
      await this.clearTables();
      await this.db.settings.add(this.db.createDefaultSetting());
    });
  }

  private async clearTables(): Promise<void> {
    await this.db.areas.clear();
    await this.db.shops.clear();
    await this.db.dishes.clear();
    await this.db.ratings.clear();
    await this.db.recommendationEvents.clear();
    await this.db.reviewCaptures.clear();
    await this.db.settings.clear();
  }

  private async assertAreaExists(areaId: string): Promise<void> {
    if (!(await this.db.areas.get(areaId))) {
      throw new RepositoryError('引用的区域不存在');
    }
  }

  private async assertShopExists(shopId: string): Promise<Shop> {
    const shop = await this.db.shops.get(shopId);
    if (!shop) throw new RepositoryError('引用的店铺不存在');
    return shop;
  }

  private async assertShopUnique(shop: Shop): Promise<void> {
    const sameName = await this.findShopByNormalizedName(shop.areaId, shop.normalizedName);
    if (sameName && sameName.id !== shop.id) {
      throw new RepositoryError('当前区域已存在同名店铺');
    }

    if (shop.platformShopId !== null) {
      const samePlatformId = await this.findShopByPlatformId(shop.platformShopId);
      if (samePlatformId && samePlatformId.id !== shop.id) {
        throw new RepositoryError('淘宝闪购店铺 ID 已关联其他店铺');
      }
    }
  }

  private async assertRecommendationReferences(event: RecommendationEvent): Promise<void> {
    const shop = await this.assertShopExists(event.shopId);
    if (shop.areaId !== event.areaId || !(await this.db.areas.get(event.areaId))) {
      throw new RepositoryError('推荐行为的区域与店铺不一致');
    }

    if (event.dishId !== null) {
      const dish = await this.db.dishes.get(event.dishId);
      if (!dish || dish.shopId !== event.shopId) {
        throw new RepositoryError('推荐菜品不属于对应店铺');
      }
    }
  }

  private async assertCaptureReferences(capture: ReviewCapture): Promise<void> {
    if (capture.areaId === null && capture.shopId !== null) {
      throw new RepositoryError('采集不能只关联店铺而不关联区域');
    }
    if (capture.areaId !== null) await this.assertAreaExists(capture.areaId);
    if (capture.shopId !== null) {
      const shop = await this.assertShopExists(capture.shopId);
      if (shop.areaId !== capture.areaId) {
        throw new RepositoryError('采集关联的区域与店铺不一致');
      }
    }
  }

  private async assertCaptureUnique(capture: ReviewCapture): Promise<void> {
    if (await this.db.reviewCaptures.get(capture.captureId)) {
      throw new RepositoryError('采集 ID 已存在');
    }
    if (
      await this.db.reviewCaptures.where('contentFingerprint').equals(capture.contentFingerprint).first()
    ) {
      throw new RepositoryError('相同内容的采集已存在');
    }
  }

  private async mergeDish(incoming: Dish): Promise<void> {
    await this.assertShopExists(incoming.shopId);
    const existing = await this.db.dishes
      .where('[shopId+normalizedName]')
      .equals([incoming.shopId, incoming.normalizedName])
      .first();

    if (!existing) {
      await this.db.dishes.add(incoming);
      return;
    }

    const sources = Array.from(new Set([...existing.sources, ...incoming.sources])) as DishSource[];
    const merged = parseEntity(
      dishSchema,
      {
        ...existing,
        name: incoming.name,
        sources,
        mentionCount: Math.max(existing.mentionCount, incoming.mentionCount),
        updatedAt: incoming.updatedAt,
      },
      '菜品',
    );
    await this.db.dishes.put(merged);
  }
}

export const repository = new WhatToEatRepository(database);
