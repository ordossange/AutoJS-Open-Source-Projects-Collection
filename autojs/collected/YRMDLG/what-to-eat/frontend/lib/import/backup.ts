import type { WhatToEatRepository } from '@/lib/data/repository';
import { backupBundleV1Schema } from '@/lib/domain/schemas';
import {
  BACKUP_VERSION,
  CAPTURE_PROTOCOL_VERSION,
  DATABASE_VERSION,
  type BackupBundleV1,
  type BackupSnapshotV1,
} from '@/lib/domain/types';

export const MAX_BACKUP_FILE_BYTES = 5 * 1024 * 1024;
export const BACKUP_MIME_TYPE = 'application/json;charset=utf-8';

export class BackupError extends Error {
  constructor(message: string) {
    super(message);
    this.name = 'BackupError';
  }
}

export interface BackupArtifact {
  bundle: BackupBundleV1;
  text: string;
  blob: Blob;
  fileName: string;
}

function assertBackupSize(byteLength: number): void {
  if (byteLength > MAX_BACKUP_FILE_BYTES) {
    throw new BackupError('备份文件不能超过 5 MB');
  }
}

function assertUniqueValues(
  values: Array<string | null>,
  label: string,
  normalize: (value: string) => string = (value) => value,
): void {
  const seen = new Set<string>();

  for (const value of values) {
    if (value === null) continue;
    const key = normalize(value);
    if (seen.has(key)) {
      throw new BackupError(`备份数据无效：${label}存在重复记录`);
    }
    seen.add(key);
  }
}

function assertSnapshotUniqueConstraints(snapshot: BackupSnapshotV1): void {
  assertUniqueValues(
    snapshot.areas.map((area) => area.name),
    '区域名称',
    (name) => name.toLocaleLowerCase('zh-CN'),
  );
  assertUniqueValues(
    snapshot.shops.map((shop) => `${shop.areaId}\u0000${shop.normalizedName}`),
    '区域内店铺名称',
  );
  assertUniqueValues(
    snapshot.shops.map((shop) => shop.platformShopId),
    '淘宝闪购店铺 ID',
  );
  assertUniqueValues(
    snapshot.dishes.map((dish) => `${dish.shopId}\u0000${dish.normalizedName}`),
    '店铺内菜品名称',
  );
}

function parseBundle(value: unknown): BackupBundleV1 {
  const result = backupBundleV1Schema.safeParse(value);
  if (result.success) {
    assertSnapshotUniqueConstraints(result.data.data);
    return result.data;
  }

  const detail = result.error.issues[0]?.message ?? '字段不符合备份协议';
  throw new BackupError(`备份数据无效：${detail}`);
}

export async function createBackupBundle(
  repository: WhatToEatRepository,
  now: () => Date = () => new Date(),
): Promise<BackupBundleV1> {
  return parseBundle({
    backupVersion: BACKUP_VERSION,
    databaseVersion: DATABASE_VERSION,
    captureProtocolVersion: CAPTURE_PROTOCOL_VERSION,
    exportedAt: now().toISOString(),
    data: await repository.createSnapshot(),
  });
}

export function serializeBackupBundle(value: BackupBundleV1): string {
  const bundle = parseBundle(value);
  const text = JSON.stringify(bundle, null, 2);
  assertBackupSize(new TextEncoder().encode(text).byteLength);
  return text;
}

export function parseBackupText(text: string): BackupBundleV1 {
  assertBackupSize(new TextEncoder().encode(text).byteLength);

  let value: unknown;
  try {
    value = JSON.parse(text);
  } catch {
    throw new BackupError('备份文件不是有效的 JSON');
  }
  return parseBundle(value);
}

export async function readBackupSource(source: string | Blob): Promise<BackupBundleV1> {
  if (typeof source === 'string') return parseBackupText(source);

  assertBackupSize(source.size);
  let text: string;
  try {
    const bytes = await source.arrayBuffer();
    text = new TextDecoder('utf-8', { fatal: true }).decode(bytes);
  } catch {
    throw new BackupError('备份文件不是有效的 UTF-8 文本');
  }
  return parseBackupText(text);
}

export async function createBackupArtifact(
  repository: WhatToEatRepository,
  now: () => Date = () => new Date(),
): Promise<BackupArtifact> {
  const bundle = await createBackupBundle(repository, now);
  const text = serializeBackupBundle(bundle);
  const safeTimestamp = bundle.exportedAt.replace(/[:.]/g, '-');

  return {
    bundle,
    text,
    blob: new Blob([text], { type: BACKUP_MIME_TYPE }),
    fileName: `what-to-eat-backup-${safeTimestamp}.json`,
  };
}

export async function restoreBackup(
  repository: WhatToEatRepository,
  source: string | Blob,
): Promise<BackupBundleV1> {
  const bundle = await readBackupSource(source);
  try {
    await repository.replaceSnapshot(bundle);
  } catch {
    throw new BackupError('备份恢复失败，原有数据已保留');
  }
  return bundle;
}
