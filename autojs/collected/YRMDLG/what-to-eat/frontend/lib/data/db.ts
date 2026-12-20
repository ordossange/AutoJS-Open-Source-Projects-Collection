import Dexie, { type DexieOptions, type Table } from 'dexie';

import {
  DATABASE_VERSION,
  type Area,
  type Dish,
  type Rating,
  type RecommendationEvent,
  type ReviewCapture,
  type Setting,
  type Shop,
} from '@/lib/domain/types';

export const DATABASE_NAME = 'WhatToEatDB';

type Clock = () => Date;

export interface WhatToEatDatabaseOptions extends DexieOptions {
  clock?: Clock;
}

export class WhatToEatDatabase extends Dexie {
  areas!: Table<Area, string>;
  shops!: Table<Shop, string>;
  dishes!: Table<Dish, string>;
  ratings!: Table<Rating, string>;
  recommendationEvents!: Table<RecommendationEvent, string>;
  reviewCaptures!: Table<ReviewCapture, string>;
  settings!: Table<Setting, string>;

  readonly #clock: Clock;

  constructor(name = DATABASE_NAME, options: WhatToEatDatabaseOptions = {}) {
    const { clock = () => new Date(), ...dexieOptions } = options;
    super(name, dexieOptions);
    this.#clock = clock;

    // IndexedDB 不能原地更换主键，先删除 v2 测试表，再以 v3 字符串主键重建。
    this.version(2.5).stores({
      areas: null,
      shops: null,
      dishes: null,
      ratings: null,
      orderHistory: null,
      recommendations: null,
      reviewAnalyses: null,
      rules: null,
    });

    this.version(DATABASE_VERSION)
      .stores({
        areas: 'id, &name, updatedAt',
        shops: 'id, areaId, &[areaId+normalizedName], &platformShopId, updatedAt',
        dishes: 'id, shopId, &[shopId+normalizedName], updatedAt',
        ratings: 'id, shopId, createdAt, [shopId+createdAt]',
        recommendationEvents:
          'id, areaId, shopId, dishId, action, createdAt, [areaId+createdAt], [shopId+createdAt]',
        reviewCaptures:
          'captureId, &contentFingerprint, areaId, shopId, linkStatus, capturedAt, importedAt',
        settings: 'id',
      })
      .upgrade(async (transaction) => {
        await transaction.table<Setting, string>('settings').add(this.createDefaultSetting());
      });

    this.on('populate', (transaction) =>
      transaction.table<Setting, string>('settings').add(this.createDefaultSetting()),
    );
  }

  now(): string {
    return this.#clock().toISOString();
  }

  createDefaultSetting(): Setting {
    const now = this.now();
    return {
      id: 'app',
      activeAreaId: null,
      lastSeenAppVersion: null,
      createdAt: now,
      updatedAt: now,
    };
  }

}

export const database = new WhatToEatDatabase();
