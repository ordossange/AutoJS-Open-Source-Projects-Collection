// @vitest-environment node

import { IDBFactory, IDBKeyRange } from 'fake-indexeddb';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';

import { WhatToEatDatabase } from '@/lib/data/db';
import { WhatToEatRepository } from '@/lib/data/repository';
import type {
  Area,
  Dish,
  Rating,
  RecommendationEvent,
  ReviewCapture,
  Shop,
} from '@/lib/domain/types';
import {
  BACKUP_MIME_TYPE,
  MAX_BACKUP_FILE_BYTES,
  createBackupArtifact,
  createBackupBundle,
  parseBackupText,
  readBackupSource,
  restoreBackup,
} from '@/lib/import/backup';

const NOW = '2026-07-16T05:35:00.000Z';
const AREA_ID = '40000000-0000-4000-8000-000000000001';
const SHOP_ID = '40000000-0000-4000-8000-000000000002';
const DISH_ID = '40000000-0000-4000-8000-000000000003';

let db: WhatToEatDatabase;
let repository: WhatToEatRepository;

const area: Area = {
  id: AREA_ID,
  name: '家',
  address: '测试地址',
  createdAt: NOW,
  updatedAt: NOW,
};

const shop: Shop = {
  id: SHOP_ID,
  areaId: AREA_ID,
  name: '测试小馆',
  normalizedName: '测试小馆',
  category: '正餐',
  address: null,
  platform: 'taobao-flash',
  platformShopId: 'tb-backup',
  enabled: true,
  createdAt: NOW,
  updatedAt: NOW,
};

const dish: Dish = {
  id: DISH_ID,
  shopId: SHOP_ID,
  name: '招牌炒饭',
  normalizedName: '招牌炒饭',
  sources: ['recommended', 'review'],
  mentionCount: 3,
  createdAt: NOW,
  updatedAt: NOW,
};

const rating: Rating = {
  id: '40000000-0000-4000-8000-000000000004',
  shopId: SHOP_ID,
  value: 'liked',
  note: '会再吃',
  createdAt: NOW,
};

const event: RecommendationEvent = {
  id: '40000000-0000-4000-8000-000000000005',
  areaId: AREA_ID,
  shopId: SHOP_ID,
  dishId: DISH_ID,
  action: 'accepted',
  categoryFilter: null,
  createdAt: NOW,
};

const capture: ReviewCapture = {
  schemaVersion: 1,
  captureId: '40000000-0000-4000-8000-000000000006',
  contentFingerprint: 'e'.repeat(64),
  installationId: '40000000-0000-4000-8000-000000000007',
  platform: 'taobao-flash',
  capturedAt: NOW,
  shopCandidates: [{ name: shop.name, platformShopId: shop.platformShopId, ocrConfidence: 0.95 }],
  screenCount: 2,
  reviewCount: 3,
  risk: {
    score: 35,
    level: 'medium',
    signals: [
      { code: 'template_phrase', label: '重复模板表达', severity: 'medium', matchedReviewCount: 1 },
    ],
  },
  samples: [{ text: '味道不错', score: 24, signalCodes: ['template_phrase'] }],
  dishMentions: [{ name: dish.name, mentionCount: 3, sources: ['recommended', 'review'] }],
  areaId: AREA_ID,
  shopId: SHOP_ID,
  linkStatus: 'linked',
  importedAt: NOW,
};

async function seedAllTables() {
  await repository.saveArea(area);
  await repository.saveShop(shop);
  await repository.saveDish(dish);
  await repository.saveRating(rating);
  await repository.saveRecommendationEvent(event);
  await repository.saveReviewCapture(capture);
  await repository.setActiveArea(AREA_ID);
}

beforeEach(async () => {
  db = new WhatToEatDatabase(`BackupTest-${crypto.randomUUID()}`, {
    indexedDB: new IDBFactory(),
    IDBKeyRange,
    clock: () => new Date(NOW),
  });
  repository = new WhatToEatRepository(db);
  await db.open();
});

afterEach(async () => {
  await db.delete();
});

describe('版本化备份', () => {
  it('导出后清库再恢复得到完全一致的本地快照', async () => {
    await seedAllTables();
    const before = await repository.createSnapshot();
    const artifact = await createBackupArtifact(repository, () => new Date(NOW));

    expect(artifact.bundle).toMatchObject({
      backupVersion: 1,
      databaseVersion: 3,
      captureProtocolVersion: 1,
      exportedAt: NOW,
    });
    expect(artifact.blob.type).toBe(BACKUP_MIME_TYPE);
    expect(artifact.fileName).toBe('what-to-eat-backup-2026-07-16T05-35-00-000Z.json');

    await repository.clearAll();
    await restoreBackup(repository, artifact.blob);
    expect(await repository.createSnapshot()).toEqual(before);
  });

  it('三个独立版本和悬空引用在写数据库前被拒绝', async () => {
    await seedAllTables();
    const before = await repository.createSnapshot();
    const bundle = await createBackupBundle(repository, () => new Date(NOW));
    const replaceSnapshot = vi.spyOn(repository, 'replaceSnapshot');
    const invalidBackupVersion = JSON.stringify({ ...bundle, backupVersion: 2 });
    const invalidDatabaseVersion = JSON.stringify({ ...bundle, databaseVersion: 4 });
    const invalidCaptureVersion = JSON.stringify({ ...bundle, captureProtocolVersion: 2 });
    const invalidReference = JSON.stringify({
      ...bundle,
      data: { ...bundle.data, shops: [{ ...shop, areaId: '40000000-0000-4000-8000-999999999999' }] },
    });

    await expect(restoreBackup(repository, invalidBackupVersion)).rejects.toThrow('备份格式版本');
    await expect(restoreBackup(repository, invalidDatabaseVersion)).rejects.toThrow('数据库版本');
    await expect(restoreBackup(repository, invalidCaptureVersion)).rejects.toThrow('采集协议版本');
    await expect(restoreBackup(repository, invalidReference)).rejects.toThrow('店铺引用的区域不存在');
    expect(replaceSnapshot).not.toHaveBeenCalled();
    expect(await repository.createSnapshot()).toEqual(before);
  });

  it('恢复前拒绝违反业务唯一约束的备份', async () => {
    await seedAllTables();
    const bundle = await createBackupBundle(repository, () => new Date(NOW));
    const replaceSnapshot = vi.spyOn(repository, 'replaceSnapshot');
    const duplicateShop = {
      ...shop,
      id: '40000000-0000-4000-8000-000000000098',
      platformShopId: 'tb-backup-other',
    };
    const source = JSON.stringify({
      ...bundle,
      data: { ...bundle.data, shops: [...bundle.data.shops, duplicateShop] },
    });

    await expect(restoreBackup(repository, source)).rejects.toThrow('区域内店铺名称存在重复记录');
    expect(replaceSnapshot).not.toHaveBeenCalled();
  });

  it('数据库写入失败时全量替换事务回滚', async () => {
    await seedAllTables();
    const before = await repository.createSnapshot();
    const bundle = await createBackupBundle(repository, () => new Date(NOW));
    vi.spyOn(db.shops, 'bulkAdd').mockRejectedValueOnce(new Error('模拟写入失败'));

    await expect(restoreBackup(repository, JSON.stringify(bundle))).rejects.toThrow('原有数据已保留');
    expect(await repository.createSnapshot()).toEqual(before);
  });

  it('在 JSON 解析前拒绝超过 5 MB 的原始输入', () => {
    const oversized = ' '.repeat(MAX_BACKUP_FILE_BYTES + 1);
    const unicodeOversized = '中'.repeat(Math.ceil((MAX_BACKUP_FILE_BYTES + 1) / 3));
    const exactLimit = `${' '.repeat(MAX_BACKUP_FILE_BYTES - 4)}null`;

    expect(() => parseBackupText(oversized)).toThrow('5 MB');
    expect(unicodeOversized.length).toBeLessThan(MAX_BACKUP_FILE_BYTES);
    expect(() => parseBackupText(unicodeOversized)).toThrow('5 MB');
    expect(new TextEncoder().encode(exactLimit)).toHaveLength(MAX_BACKUP_FILE_BYTES);
    expect(() => parseBackupText(exactLimit)).toThrow('备份数据无效');
    expect(() => parseBackupText(exactLimit)).not.toThrow('5 MB');
  });

  it('允许恢复空业务数据并自动建立唯一默认设置', async () => {
    await seedAllTables();
    const bundle = await createBackupBundle(repository, () => new Date(NOW));
    const source = JSON.stringify({
      ...bundle,
      data: {
        areas: [],
        shops: [],
        dishes: [],
        ratings: [],
        recommendationEvents: [],
        reviewCaptures: [],
        settings: [],
      },
    });

    await restoreBackup(repository, source);
    const snapshot = await repository.createSnapshot();
    expect(snapshot).toMatchObject({
      areas: [],
      shops: [],
      dishes: [],
      ratings: [],
      recommendationEvents: [],
      reviewCaptures: [],
    });
    expect(snapshot.settings).toHaveLength(1);
    expect(snapshot.settings[0]).toMatchObject({ id: 'app', activeAreaId: null });
  });

  it('拒绝无效 JSON 和无时区 ISO 时间', async () => {
    expect(() => parseBackupText('{bad json')).toThrow('有效的 JSON');
    await expect(
      readBackupSource(new Blob([new Uint8Array([0xc3, 0x28])])),
    ).rejects.toThrow('UTF-8');

    const arrayBuffer = vi.fn();
    const oversizedBlob = { size: MAX_BACKUP_FILE_BYTES + 1, arrayBuffer } as unknown as Blob;
    await expect(readBackupSource(oversizedBlob)).rejects.toThrow('5 MB');
    expect(arrayBuffer).not.toHaveBeenCalled();

    const bundle = await createBackupBundle(repository, () => new Date(NOW));
    expect(() =>
      parseBackupText(JSON.stringify({ ...bundle, exportedAt: '2026-07-16 05:35:00' })),
    ).toThrow('ISO 8601');
  });
});
