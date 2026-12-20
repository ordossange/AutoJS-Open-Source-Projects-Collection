// @vitest-environment node

import Dexie from 'dexie';
import { IDBFactory, IDBKeyRange } from 'fake-indexeddb';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';

import { WhatToEatDatabase } from '@/lib/data/db';
import { WhatToEatRepository } from '@/lib/data/repository';
import type {
  Area,
  BackupBundleV1,
  Dish,
  Rating,
  RecommendationEvent,
  ReviewCapture,
  Shop,
} from '@/lib/domain/types';

const NOW = '2026-07-16T05:00:00.000Z';
const FIXED_CLOCK = () => new Date(NOW);
const AREA_ID = '10000000-0000-4000-8000-000000000001';
const SHOP_ID = '10000000-0000-4000-8000-000000000002';
const DISH_ID = '10000000-0000-4000-8000-000000000003';
const RATING_ID = '10000000-0000-4000-8000-000000000004';
const EVENT_ID = '10000000-0000-4000-8000-000000000005';
const CAPTURE_ID = '10000000-0000-4000-8000-000000000006';
const INSTALLATION_ID = '10000000-0000-4000-8000-000000000007';
const SECOND_SHOP_ID = '10000000-0000-4000-8000-000000000008';

let db: WhatToEatDatabase;
let repository: WhatToEatRepository;
let indexedDB: IDBFactory;

const area: Area = {
  id: AREA_ID,
  name: '家',
  address: null,
  createdAt: NOW,
  updatedAt: NOW,
};

const shop: Shop = {
  id: SHOP_ID,
  areaId: AREA_ID,
  name: '测试小馆',
  normalizedName: '测试小馆',
  category: '炒饭',
  address: null,
  platform: 'taobao-flash',
  platformShopId: 'tb-shop-1',
  enabled: true,
  createdAt: NOW,
  updatedAt: NOW,
};

const dish: Dish = {
  id: DISH_ID,
  shopId: SHOP_ID,
  name: '招牌炒饭',
  normalizedName: '招牌炒饭',
  sources: ['review'],
  mentionCount: 2,
  createdAt: NOW,
  updatedAt: NOW,
};

const rating: Rating = {
  id: RATING_ID,
  shopId: SHOP_ID,
  value: 'liked',
  note: null,
  createdAt: NOW,
};

const recommendationEvent: RecommendationEvent = {
  id: EVENT_ID,
  areaId: AREA_ID,
  shopId: SHOP_ID,
  dishId: DISH_ID,
  action: 'accepted',
  categoryFilter: null,
  createdAt: NOW,
};

const reviewCapture: ReviewCapture = {
  schemaVersion: 1,
  captureId: CAPTURE_ID,
  contentFingerprint: 'b'.repeat(64),
  installationId: INSTALLATION_ID,
  platform: 'taobao-flash',
  capturedAt: NOW,
  shopCandidates: [{ name: shop.name, platformShopId: shop.platformShopId, ocrConfidence: 0.99 }],
  screenCount: 2,
  reviewCount: 3,
  risk: {
    score: 35,
    level: 'medium',
    signals: [
      { code: 'template_phrase', label: '重复模板表达', severity: 'medium', matchedReviewCount: 1 },
    ],
  },
  samples: [{ text: '味道不错，下次还来', score: 35, signalCodes: ['template_phrase'] }],
  dishMentions: [{ name: dish.name, mentionCount: 2, sources: ['review'] }],
  areaId: AREA_ID,
  shopId: SHOP_ID,
  linkStatus: 'linked',
  importedAt: NOW,
};

async function seedCompleteGraph() {
  await repository.saveArea(area);
  await repository.saveShop(shop);
  await repository.saveDish(dish);
  await repository.saveRating(rating);
  await repository.saveRecommendationEvent(recommendationEvent);
  await repository.saveReviewCapture(reviewCapture);
  await repository.setActiveArea(AREA_ID);
}

beforeEach(async () => {
  indexedDB = new IDBFactory();
  const name = `WhatToEatTest-${crypto.randomUUID()}`;
  db = new WhatToEatDatabase(name, { indexedDB, IDBKeyRange, clock: FIXED_CLOCK });
  repository = new WhatToEatRepository(db);
  await db.open();
});

afterEach(async () => {
  await db.delete();
});

describe('数据库 v3', () => {
  it('新数据库只有七张空表和默认设置', async () => {
    expect(db.tables.map((table) => table.name).sort()).toEqual([
      'areas',
      'dishes',
      'ratings',
      'recommendationEvents',
      'reviewCaptures',
      'settings',
      'shops',
    ]);
    expect((await repository.createSnapshot()).settings).toEqual([
      {
        id: 'app',
        activeAreaId: null,
        lastSeenAppVersion: null,
        createdAt: NOW,
        updatedAt: NOW,
      },
    ]);
  });

  it('从 v2 升级时清除测试数据并删除旧表', async () => {
    const name = db.name;
    await db.delete();

    const legacy = new Dexie(name, { indexedDB, IDBKeyRange });
    legacy.version(2).stores({
      areas: '++id, name',
      shops: '++id, areaId',
      ratings: '++id, shopId',
      orderHistory: '++id, shopId',
      recommendations: '++id, shopId',
      reviewAnalyses: '++id, shopId',
      rules: '++id, word',
      dishes: '++id, shopId',
    });
    await legacy.table('areas').add({ name: '旧测试区域' });
    await legacy.table('rules').add({ word: '旧规则' });
    legacy.close();

    db = new WhatToEatDatabase(name, { indexedDB, IDBKeyRange, clock: FIXED_CLOCK });
    repository = new WhatToEatRepository(db);
    await db.open();

    expect(await db.areas.count()).toBe(0);
    expect(db.tables.map((table) => table.name)).not.toContain('rules');
    expect((await repository.getSetting()).activeAreaId).toBeNull();
  });
});

describe('Repository 引用与事务', () => {
  it('完成合法 CRUD 并持久化活动区域', async () => {
    await seedCompleteGraph();

    expect(await repository.getArea(AREA_ID)).toEqual(area);
    expect(await repository.findShopByPlatformId('tb-shop-1')).toEqual(shop);
    expect(await repository.listDishes(SHOP_ID)).toEqual([dish]);
    expect(await repository.listRatings(SHOP_ID)).toEqual([rating]);
    expect(await repository.listRecommendationEvents()).toEqual([recommendationEvent]);
    expect(await repository.getReviewCapture(CAPTURE_ID)).toEqual(reviewCapture);

    db.close();
    db = new WhatToEatDatabase(db.name, { indexedDB, IDBKeyRange, clock: FIXED_CLOCK });
    repository = new WhatToEatRepository(db);
    await db.open();
    expect((await repository.getSetting()).activeAreaId).toBe(AREA_ID);
  });

  it('拒绝孤儿店铺且不产生部分写入', async () => {
    await expect(repository.saveShop(shop)).rejects.toThrow('引用的区域不存在');
    expect(await db.shops.count()).toBe(0);
  });

  it('无区域筛选时不依赖 name 索引并按店名返回全部店铺', async () => {
    await repository.saveArea(area);
    await repository.saveShop({
      ...shop,
      id: SECOND_SHOP_ID,
      name: 'B店',
      normalizedName: 'b店',
      platformShopId: null,
    });
    await repository.saveShop({ ...shop, name: 'A店', normalizedName: 'a店' });

    expect((await repository.listShops()).map((item) => item.name)).toEqual(['A店', 'B店']);
  });

  it('批量采集失败时整批回滚，并以最大提及次数合并菜品', async () => {
    await repository.saveArea(area);
    await repository.saveShop(shop);
    await repository.saveDish({ ...dish, mentionCount: 5 });

    await expect(
      repository.saveCaptureBatch({
        capture: reviewCapture,
        dishes: [
          { ...dish, mentionCount: 7 },
          { ...dish, name: '另一道菜', normalizedName: '另一道菜', mentionCount: 1 },
        ],
      }),
    ).rejects.toThrow();
    expect(await db.reviewCaptures.count()).toBe(0);
    expect((await repository.listDishes(SHOP_ID))[0].mentionCount).toBe(5);

    await repository.saveCaptureBatch({ capture: reviewCapture, dishes: [{ ...dish, mentionCount: 3 }] });
    expect((await repository.listDishes(SHOP_ID))[0].mentionCount).toBe(5);
  });

  it('拒绝相同采集 ID 对应不同内容指纹', async () => {
    await repository.saveArea(area);
    await repository.saveShop(shop);
    await repository.saveReviewCapture(reviewCapture);

    await expect(
      repository.saveCaptureBatch({
        capture: { ...reviewCapture, contentFingerprint: 'c'.repeat(64) },
      }),
    ).rejects.toThrow('采集 ID 与内容指纹冲突');
    expect(await db.reviewCaptures.count()).toBe(1);
  });

  it('关联收件箱采集时在同一事务内按最大次数合并菜品', async () => {
    const inboxCapture: ReviewCapture = {
      ...reviewCapture,
      areaId: null,
      shopId: null,
      linkStatus: 'inbox',
      dishMentions: [
        { name: dish.name, mentionCount: 2, sources: ['review'] },
        { name: '新品炒面', mentionCount: 4, sources: ['recommended'] },
      ],
    };
    await repository.saveArea(area);
    await repository.saveShop(shop);
    await repository.saveDish({ ...dish, sources: ['manual'], mentionCount: 5 });
    await repository.saveReviewCapture(inboxCapture);

    const linked = await repository.linkReviewCapture(CAPTURE_ID, AREA_ID, SHOP_ID);

    expect(linked).toMatchObject({ areaId: AREA_ID, shopId: SHOP_ID, linkStatus: 'linked' });
    expect(await repository.listDishes(SHOP_ID)).toEqual([
      expect.objectContaining({
        name: dish.name,
        sources: ['manual', 'review'],
        mentionCount: 5,
      }),
      expect.objectContaining({
        name: '新品炒面',
        sources: ['recommended'],
        mentionCount: 4,
      }),
    ]);
  });

  it('关联菜品写入失败时回滚采集状态和全部菜品', async () => {
    const inboxCapture: ReviewCapture = {
      ...reviewCapture,
      areaId: null,
      shopId: null,
      linkStatus: 'inbox',
      dishMentions: [
        { name: dish.name, mentionCount: 2, sources: ['review'] },
        { name: '新品炒面', mentionCount: 4, sources: ['recommended'] },
      ],
    };
    repository = new WhatToEatRepository(db, () => DISH_ID);
    await repository.saveArea(area);
    await repository.saveShop(shop);
    await repository.saveReviewCapture(inboxCapture);

    await expect(repository.linkReviewCapture(CAPTURE_ID, AREA_ID, SHOP_ID)).rejects.toThrow();

    expect(await repository.getReviewCapture(CAPTURE_ID)).toEqual(inboxCapture);
    expect(await repository.listDishes(SHOP_ID)).toEqual([]);
  });
});

describe('级联清理', () => {
  it('删除菜品后保留行为记录并解除菜品引用', async () => {
    await seedCompleteGraph();
    await repository.deleteDish(DISH_ID);

    expect(await db.dishes.count()).toBe(0);
    expect((await repository.listRecommendationEvents())[0].dishId).toBeNull();
  });

  it('删除店铺后清理从属记录并把采集退回收件箱', async () => {
    await seedCompleteGraph();
    await repository.deleteShop(SHOP_ID);

    expect(await db.shops.count()).toBe(0);
    expect(await db.dishes.count()).toBe(0);
    expect(await db.ratings.count()).toBe(0);
    expect(await db.recommendationEvents.count()).toBe(0);
    expect(await repository.getReviewCapture(CAPTURE_ID)).toMatchObject({
      areaId: AREA_ID,
      shopId: null,
      linkStatus: 'inbox',
    });
  });

  it('删除区域后完整清理引用、采集关联和活动区域', async () => {
    await seedCompleteGraph();
    await repository.deleteArea(AREA_ID);

    expect(await db.areas.count()).toBe(0);
    expect(await db.shops.count()).toBe(0);
    expect(await db.dishes.count()).toBe(0);
    expect(await db.ratings.count()).toBe(0);
    expect(await db.recommendationEvents.count()).toBe(0);
    expect(await repository.getReviewCapture(CAPTURE_ID)).toMatchObject({
      areaId: null,
      shopId: null,
      linkStatus: 'inbox',
    });
    expect((await repository.getSetting()).activeAreaId).toBeNull();
  });

  it('清库后恢复唯一默认设置', async () => {
    await seedCompleteGraph();
    await repository.clearAll();
    const snapshot = await repository.createSnapshot();

    expect(snapshot.areas).toEqual([]);
    expect(snapshot.shops).toEqual([]);
    expect(snapshot.reviewCaptures).toEqual([]);
    expect(snapshot.settings).toHaveLength(1);
    expect(snapshot.settings[0].activeAreaId).toBeNull();
  });
});

describe('全量快照替换', () => {
  it('校验失败时保留原数据库不变', async () => {
    await seedCompleteGraph();
    const before = await repository.createSnapshot();
    const invalidBundle: BackupBundleV1 = {
      backupVersion: 1,
      databaseVersion: 3,
      captureProtocolVersion: 1,
      exportedAt: NOW,
      data: {
        ...before,
        shops: [{ ...shop, areaId: '10000000-0000-4000-8000-000000000099' }],
      },
    };

    await expect(repository.replaceSnapshot(invalidBundle)).rejects.toThrow('备份数据无效');
    expect(await repository.createSnapshot()).toEqual(before);
  });
});
