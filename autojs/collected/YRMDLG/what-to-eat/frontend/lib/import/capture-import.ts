import type {
  CaptureWriteResult,
  WhatToEatRepository,
} from '@/lib/data/repository';
import { captureEnvelopeV1Schema } from '@/lib/domain/schemas';
import type {
  CaptureEnvelopeV1,
  Dish,
  ReviewCapture,
  Shop,
  ShopCandidate,
} from '@/lib/domain/types';

export type CaptureInboxReason =
  | 'no-active-area'
  | 'shop-not-recognized'
  | 'ambiguous-shop'
  | 'platform-area-conflict';

export interface CaptureImportOptions {
  repository: WhatToEatRepository;
  activeAreaId: string | null;
  now?: () => Date;
  createId?: () => string;
}

export interface CaptureImportResult extends CaptureWriteResult {
  capture: ReviewCapture;
  shop: Shop | null;
  createdShop: boolean;
  inboxReason: CaptureInboxReason | null;
}

export class CaptureImportError extends Error {
  constructor(message: string) {
    super(message);
    this.name = 'CaptureImportError';
  }
}

interface ShopResolution {
  shop: Shop | null;
  shopToSave?: Shop;
  createdShop: boolean;
  inboxReason: CaptureInboxReason | null;
}

export function normalizeShopName(name: string): string {
  return name.normalize('NFKC').trim().replace(/\s+/g, ' ').toLocaleLowerCase('zh-CN');
}

function orderCandidates(candidates: readonly ShopCandidate[]): ShopCandidate[] {
  return [...candidates].sort(
    (left, right) =>
      (right.ocrConfidence ?? -1) - (left.ocrConfidence ?? -1) ||
      normalizeShopName(left.name).localeCompare(normalizeShopName(right.name)) ||
      (left.platformShopId ?? '').localeCompare(right.platformShopId ?? ''),
  );
}

async function resolveShop(
  envelope: CaptureEnvelopeV1,
  areaId: string,
  repository: WhatToEatRepository,
  createId: () => string,
  timestamp: string,
): Promise<ShopResolution> {
  const candidates = orderCandidates(envelope.shopCandidates);
  const platformMatches = new Map<string, Shop>();

  for (const candidate of candidates) {
    if (candidate.platformShopId === null) continue;
    const match = await repository.findShopByPlatformId(candidate.platformShopId);
    if (!match) continue;
    if (match.areaId !== areaId) {
      return { shop: null, createdShop: false, inboxReason: 'platform-area-conflict' };
    }
    platformMatches.set(match.id, match);
  }

  if (platformMatches.size > 1) {
    return { shop: null, createdShop: false, inboxReason: 'ambiguous-shop' };
  }
  if (platformMatches.size === 1) {
    return {
      shop: platformMatches.values().next().value ?? null,
      createdShop: false,
      inboxReason: null,
    };
  }

  const nameMatches = new Map<string, { shop: Shop; candidate: ShopCandidate }>();
  for (const candidate of candidates) {
    const normalizedName = normalizeShopName(candidate.name);
    const match = await repository.findShopByNormalizedName(areaId, normalizedName);
    if (match) nameMatches.set(match.id, { shop: match, candidate });
  }

  if (nameMatches.size > 1) {
    return { shop: null, createdShop: false, inboxReason: 'ambiguous-shop' };
  }
  if (nameMatches.size === 1) {
    const matched = nameMatches.values().next().value;
    if (!matched) return { shop: null, createdShop: false, inboxReason: 'ambiguous-shop' };

    const shouldAddPlatformId =
      matched.shop.platformShopId === null && matched.candidate.platformShopId !== null;
    const shop = shouldAddPlatformId
      ? { ...matched.shop, platformShopId: matched.candidate.platformShopId, updatedAt: timestamp }
      : matched.shop;
    return {
      shop,
      shopToSave: shouldAddPlatformId ? shop : undefined,
      createdShop: false,
      inboxReason: null,
    };
  }

  const candidatesByName = new Map<string, ShopCandidate>();
  candidates.forEach((candidate) => {
    const normalizedName = normalizeShopName(candidate.name);
    if (!candidatesByName.has(normalizedName)) candidatesByName.set(normalizedName, candidate);
  });
  if (candidatesByName.size === 0) {
    return { shop: null, createdShop: false, inboxReason: 'shop-not-recognized' };
  }
  if (candidatesByName.size > 1) {
    return { shop: null, createdShop: false, inboxReason: 'ambiguous-shop' };
  }

  const candidate = candidatesByName.values().next().value;
  if (!candidate) {
    return { shop: null, createdShop: false, inboxReason: 'shop-not-recognized' };
  }
  const shop: Shop = {
    id: createId(),
    areaId,
    name: candidate.name,
    normalizedName: normalizeShopName(candidate.name),
    category: null,
    address: null,
    platform: envelope.platform,
    platformShopId: candidate.platformShopId,
    enabled: true,
    createdAt: timestamp,
    updatedAt: timestamp,
  };
  return { shop, shopToSave: shop, createdShop: true, inboxReason: null };
}

function createDishes(
  envelope: CaptureEnvelopeV1,
  shopId: string,
  createId: () => string,
  timestamp: string,
): Dish[] {
  return envelope.dishMentions.map((mention) => ({
    id: createId(),
    shopId,
    name: mention.name,
    normalizedName: normalizeShopName(mention.name),
    sources: mention.sources,
    mentionCount: mention.mentionCount,
    createdAt: timestamp,
    updatedAt: timestamp,
  }));
}

function getInboxReason(capture: ReviewCapture): CaptureInboxReason | null {
  if (capture.linkStatus === 'linked') return null;
  if (capture.areaId === null) return 'no-active-area';
  return capture.shopCandidates.length === 0 ? 'shop-not-recognized' : 'ambiguous-shop';
}

async function duplicateResult(
  capture: ReviewCapture,
  duplicateBy: NonNullable<CaptureWriteResult['duplicateBy']>,
  repository: WhatToEatRepository,
): Promise<CaptureImportResult> {
  const shop = capture.shopId === null ? null : ((await repository.getShop(capture.shopId)) ?? null);
  return {
    status: 'duplicate',
    duplicateBy,
    capture,
    shop,
    createdShop: false,
    inboxReason: getInboxReason(capture),
  };
}

export async function importCaptureEnvelope(
  value: CaptureEnvelopeV1,
  options: CaptureImportOptions,
): Promise<CaptureImportResult> {
  const envelopeResult = captureEnvelopeV1Schema.safeParse(value);
  if (!envelopeResult.success) {
    throw new CaptureImportError(`采集数据无效：${envelopeResult.error.issues[0]?.message ?? '字段错误'}`);
  }
  const envelope = envelopeResult.data;
  const { repository } = options;
  const sameCaptureId = await repository.getReviewCapture(envelope.captureId);
  if (sameCaptureId) {
    if (sameCaptureId.contentFingerprint !== envelope.contentFingerprint) {
      throw new CaptureImportError('采集 ID 与内容指纹冲突');
    }
    return duplicateResult(sameCaptureId, 'captureId', repository);
  }
  const sameFingerprint = await repository.findReviewCaptureByFingerprint(
    envelope.contentFingerprint,
  );
  if (sameFingerprint) {
    return duplicateResult(sameFingerprint, 'contentFingerprint', repository);
  }

  const now = options.now ?? (() => new Date());
  const createId = options.createId ?? (() => crypto.randomUUID());
  const timestamp = now().toISOString();
  const activeArea =
    options.activeAreaId === null ? undefined : await repository.getArea(options.activeAreaId);
  const resolution = activeArea
    ? await resolveShop(envelope, activeArea.id, repository, createId, timestamp)
    : {
        shop: null,
        createdShop: false,
        inboxReason: 'no-active-area' as const,
      };
  const capture: ReviewCapture = {
    ...envelope,
    areaId: activeArea?.id ?? null,
    shopId: resolution.shop?.id ?? null,
    linkStatus: resolution.shop ? 'linked' : 'inbox',
    importedAt: timestamp,
  };
  const dishes = resolution.shop
    ? createDishes(envelope, resolution.shop.id, createId, timestamp)
    : [];
  const writeResult = await repository.saveCaptureBatch({
    capture,
    shop: resolution.shopToSave,
    dishes,
  });

  if (writeResult.status === 'duplicate') {
    const existing =
      writeResult.duplicateBy === 'captureId'
        ? await repository.getReviewCapture(envelope.captureId)
        : await repository.findReviewCaptureByFingerprint(envelope.contentFingerprint);
    if (!existing || writeResult.duplicateBy === null) {
      throw new CaptureImportError('重复采集记录无法读取');
    }
    return duplicateResult(existing, writeResult.duplicateBy, repository);
  }

  return {
    ...writeResult,
    capture,
    shop: resolution.shop,
    createdShop: resolution.createdShop,
    inboxReason: resolution.inboxReason,
  };
}
