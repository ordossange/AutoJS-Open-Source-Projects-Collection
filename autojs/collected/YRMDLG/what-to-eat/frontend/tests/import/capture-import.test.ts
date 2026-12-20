// @vitest-environment node

import { IDBFactory, IDBKeyRange } from 'fake-indexeddb';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';

import { WhatToEatDatabase } from '@/lib/data/db';
import { WhatToEatRepository } from '@/lib/data/repository';
import {
  CAPTURE_IMPORT_URL,
  CaptureCodecError,
  buildCaptureImportUrl,
  consumeCaptureImportUrl,
  decodeCaptureCode,
  decodeCaptureImportUrl,
  encodeCaptureCode,
} from '@/lib/import/capture-codec';
import {
  importCaptureEnvelope,
  normalizeShopName,
} from '@/lib/import/capture-import';
import type { Area, CaptureEnvelopeV1, Shop } from '@/lib/domain/types';

const NOW = '2026-07-16T05:30:00.000Z';
const AREA_ID = '30000000-0000-4000-8000-000000000001';
const OTHER_AREA_ID = '30000000-0000-4000-8000-000000000002';
const CAPTURE_ID = '30000000-0000-4000-8000-000000000003';
const INSTALLATION_ID = '30000000-0000-4000-8000-000000000004';
const SHOP_ID = '30000000-0000-4000-8000-000000000005';
const OTHER_SHOP_ID = '30000000-0000-4000-8000-000000000006';

let db: WhatToEatDatabase;
let repository: WhatToEatRepository;

const area: Area = {
  id: AREA_ID,
  name: '家',
  address: null,
  createdAt: NOW,
  updatedAt: NOW,
};

function createEnvelope(overrides: Partial<CaptureEnvelopeV1> = {}): CaptureEnvelopeV1 {
  return {
    schemaVersion: 1,
    captureId: CAPTURE_ID,
    contentFingerprint: 'd'.repeat(64),
    installationId: INSTALLATION_ID,
    platform: 'taobao-flash',
    capturedAt: NOW,
    shopCandidates: [{ name: 'Ａ店　 招牌', platformShopId: 'tb-new', ocrConfidence: 0.96 }],
    screenCount: 2,
    reviewCount: 3,
    risk: { score: 0, level: 'insufficient', signals: [] },
    samples: [],
    dishMentions: [{ name: '招牌炒饭', mentionCount: 2, sources: ['review'] }],
    ...overrides,
  };
}

function createShop(overrides: Partial<Shop> = {}): Shop {
  return {
    id: SHOP_ID,
    areaId: AREA_ID,
    name: 'a店 招牌',
    normalizedName: normalizeShopName('a店 招牌'),
    category: null,
    address: null,
    platform: 'taobao-flash',
    platformShopId: 'tb-existing',
    enabled: true,
    createdAt: NOW,
    updatedAt: NOW,
    ...overrides,
  };
}

function createIdSequence(values: string[]): () => string {
  let index = 0;
  return () => values[index++] ?? crypto.randomUUID();
}

beforeEach(async () => {
  db = new WhatToEatDatabase(`CaptureImportTest-${crypto.randomUUID()}`, {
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

describe('采集协议编解码', () => {
  it('中文、emoji 和 ASCII 可无损 Base64URL round-trip', () => {
    const envelope = createEnvelope({
      shopCandidates: [{ name: '小灶台 🍚 No.1', platformShopId: null, ocrConfidence: 0.88 }],
    });
    const code = encodeCaptureCode(envelope);

    expect(code).toMatch(/^wte1\.[A-Za-z0-9_-]+$/);
    expect(decodeCaptureCode(code)).toEqual(envelope);
    expect(decodeCaptureImportUrl(buildCaptureImportUrl(envelope))).toEqual(envelope);
  });

  it('按最终完整 URL 执行 6000/6001 字符边界', () => {
    const envelope = createEnvelope();
    const codeLength = encodeCaptureCode(envelope).length;
    const origin = 'https://example.test/';
    const pathLength = 6_000 - origin.length - '#import='.length - codeLength;
    const exactBase = `${origin}${'a'.repeat(pathLength)}`;

    expect(buildCaptureImportUrl(envelope, exactBase)).toHaveLength(6_000);
    expect(() => buildCaptureImportUrl(envelope, `${exactBase}a`)).toThrow('采集数据过大');
  });

  it('生产入口拒绝协议上限内但编码后超过 6000 字符的数据', () => {
    const envelope = createEnvelope({
      reviewCount: 500,
      shopCandidates: Array.from({ length: 3 }, (_, index) => ({
        name: '店'.repeat(80),
        platformShopId: `${index}`.repeat(128),
        ocrConfidence: 0.9,
      })),
      risk: {
        score: 100,
        level: 'high',
        signals: Array.from({ length: 8 }, (_, index) => ({
          code: `signal_${index}`,
          label: '线'.repeat(40),
          severity: 'high' as const,
          matchedReviewCount: 500,
        })),
      },
      samples: Array.from({ length: 4 }, () => ({
        text: '评'.repeat(120),
        score: 100,
        signalCodes: ['signal_0'],
      })),
      dishMentions: Array.from({ length: 20 }, () => ({
        name: '菜'.repeat(20),
        mentionCount: 500,
        sources: ['recommended' as const, 'review' as const],
      })),
    });

    expect(() => buildCaptureImportUrl(envelope)).toThrow('采集数据过大');
  });

  it('拒绝畸形编码、坏 JSON 和未知协议版本', () => {
    expect(() => decodeCaptureCode('wte1.ab=c')).toThrow(CaptureCodecError);
    expect(() => decodeCaptureCode('wte1.bm90LWpzb24')).toThrow('JSON');
    expect(() => decodeCaptureCode('wte2.abc')).toThrow('协议版本');
  });

  it('即使 payload 损坏也先同步清除 Fragment 并保留 history state', () => {
    const href = `${CAPTURE_IMPORT_URL}settings?tab=data#import=wte1.invalid`;
    const state = { nextTree: '保留' };
    const replaceState = vi.fn();
    const history = { state, replaceState };

    expect(() =>
      consumeCaptureImportUrl({ href, hash: '#import=wte1.invalid' }, history),
    ).toThrow();
    expect(replaceState).toHaveBeenCalledWith(state, '', '/settings?tab=data');
  });

  it('普通锚点不清理也不解析', () => {
    const replaceState = vi.fn();
    const result = consumeCaptureImportUrl(
      { href: `${CAPTURE_IMPORT_URL}#settings`, hash: '#settings' },
      { state: null, replaceState },
    );

    expect(result).toBeNull();
    expect(replaceState).not.toHaveBeenCalled();
  });
});

describe('采集事务导入', () => {
  it('无活动区域时进入收件箱且不创建店铺或菜品', async () => {
    const result = await importCaptureEnvelope(createEnvelope(), {
      repository,
      activeAreaId: null,
      now: () => new Date(NOW),
    });

    expect(result).toMatchObject({
      status: 'inserted',
      inboxReason: 'no-active-area',
      capture: { areaId: null, shopId: null, linkStatus: 'inbox' },
    });
    expect(await db.shops.count()).toBe(0);
    expect(await db.dishes.count()).toBe(0);
  });

  it('唯一候选自动建店并以最大次数保存菜品', async () => {
    await repository.saveArea(area);
    const result = await importCaptureEnvelope(createEnvelope(), {
      repository,
      activeAreaId: AREA_ID,
      now: () => new Date(NOW),
      createId: createIdSequence([
        '31000000-0000-4000-8000-000000000001',
        '31000000-0000-4000-8000-000000000002',
      ]),
    });

    expect(result.createdShop).toBe(true);
    expect(result.shop).toMatchObject({
      areaId: AREA_ID,
      normalizedName: 'a店 招牌',
      category: null,
      address: null,
      enabled: true,
    });
    expect((await db.dishes.toArray())[0].mentionCount).toBe(2);
  });

  it('同一 payload 连续三次只写入一次', async () => {
    await repository.saveArea(area);
    const envelope = createEnvelope();
    const options = {
      repository,
      activeAreaId: AREA_ID,
      now: () => new Date(NOW),
      createId: createIdSequence([
        '31000000-0000-4000-8000-000000000010',
        '31000000-0000-4000-8000-000000000011',
      ]),
    };

    const results = [
      await importCaptureEnvelope(envelope, options),
      await importCaptureEnvelope(envelope, options),
      await importCaptureEnvelope(envelope, options),
    ];

    expect(results.map((result) => result.status)).toEqual(['inserted', 'duplicate', 'duplicate']);
    expect(results.slice(1).every((result) => result.duplicateBy === 'captureId')).toBe(true);
    expect(await db.reviewCaptures.count()).toBe(1);
    expect(await db.shops.count()).toBe(1);
    expect(await db.dishes.count()).toBe(1);
    expect((await db.dishes.toArray())[0].mentionCount).toBe(2);
  });

  it('相同内容指纹使用新采集 ID 时不增加记录', async () => {
    await repository.saveArea(area);
    const first = createEnvelope();
    await importCaptureEnvelope(first, {
      repository,
      activeAreaId: AREA_ID,
      now: () => new Date(NOW),
    });
    const result = await importCaptureEnvelope(
      { ...first, captureId: '31000000-0000-4000-8000-000000000020' },
      { repository, activeAreaId: AREA_ID, now: () => new Date(NOW) },
    );

    expect(result).toMatchObject({ status: 'duplicate', duplicateBy: 'contentFingerprint' });
    expect(await db.reviewCaptures.count()).toBe(1);
  });

  it('平台 ID 优先于名称匹配，跨区域冲突则进入收件箱', async () => {
    await repository.saveArea(area);
    await repository.saveArea({ ...area, id: OTHER_AREA_ID, name: '公司' });
    const nameMatch = createShop();
    const platformMatch = createShop({
      id: OTHER_SHOP_ID,
      areaId: OTHER_AREA_ID,
      name: '另一家店',
      normalizedName: normalizeShopName('另一家店'),
      platformShopId: 'tb-target',
    });
    await repository.saveShop(nameMatch);
    await repository.saveShop(platformMatch);

    const result = await importCaptureEnvelope(
      createEnvelope({
        shopCandidates: [
          { name: nameMatch.name, platformShopId: 'tb-target', ocrConfidence: 0.99 },
        ],
      }),
      { repository, activeAreaId: AREA_ID, now: () => new Date(NOW) },
    );

    expect(result).toMatchObject({
      inboxReason: 'platform-area-conflict',
      capture: { areaId: AREA_ID, shopId: null, linkStatus: 'inbox' },
    });
    expect(await db.shops.count()).toBe(2);
  });

  it('NFKC 与空白规范化后匹配当前区域店铺', async () => {
    await repository.saveArea(area);
    const existing = createShop({ platformShopId: null });
    await repository.saveShop(existing);

    const result = await importCaptureEnvelope(createEnvelope(), {
      repository,
      activeAreaId: AREA_ID,
      now: () => new Date(NOW),
    });

    expect(result.shop?.id).toBe(existing.id);
    expect(result.createdShop).toBe(false);
    expect((await repository.getShop(existing.id))?.platformShopId).toBe('tb-new');
  });

  it('自动建店后的菜品写入失败时整批回滚', async () => {
    await repository.saveArea(area);
    const duplicateDishId = '31000000-0000-4000-8000-000000000031';
    const envelope = createEnvelope({
      dishMentions: [
        { name: '招牌炒饭', mentionCount: 2, sources: ['review'] },
        { name: '番茄炒蛋', mentionCount: 1, sources: ['recommended'] },
      ],
    });

    await expect(
      importCaptureEnvelope(envelope, {
        repository,
        activeAreaId: AREA_ID,
        now: () => new Date(NOW),
        createId: createIdSequence([
          '31000000-0000-4000-8000-000000000030',
          duplicateDishId,
          duplicateDishId,
        ]),
      }),
    ).rejects.toThrow();

    expect(await db.shops.count()).toBe(0);
    expect(await db.dishes.count()).toBe(0);
    expect(await db.reviewCaptures.count()).toBe(0);
  });
});
