'use client';

import { AlertCircle, CheckCircle2, LoaderCircle } from 'lucide-react';
import { usePathname, useRouter } from 'next/navigation';
import { useEffect, useState } from 'react';

import type { CaptureImportResult } from '@/lib/import/capture-import';
import { importCaptureEnvelope } from '@/lib/import/capture-import';
import {
  decodeCaptureImportUrl,
  snapshotAndClearImportUrl,
} from '@/lib/import/capture-codec';
import { repository } from '@/lib/data/repository';

type ImportState =
  | { phase: 'idle' }
  | { phase: 'importing' }
  | { phase: 'success'; message: string }
  | { phase: 'error'; message: string };

type ImportNotice = Extract<ImportState, { phase: 'success' | 'error' }>;

declare global {
  interface Window {
    __WTE_CAPTURE_IMPORT_SNAPSHOT__?: string;
  }
}

const inboxReasonLabels: Record<NonNullable<CaptureImportResult['inboxReason']>, string> = {
  'no-active-area': '没有活动区域，已进入待处理收件箱',
  'shop-not-recognized': '未识别到店铺，已进入待处理收件箱',
  'ambiguous-shop': '店铺候选不明确，已进入待处理收件箱',
  'platform-area-conflict': '店铺属于其他区域，已进入待处理收件箱',
};
const IMPORT_NOTICE_KEY = 'wte:capture-import-notice:v1';

function getSuccessMessage(result: CaptureImportResult): string {
  if (result.status === 'duplicate') return '这次采集已导入过，本地记录没有增加';
  if (result.inboxReason) return inboxReasonLabels[result.inboxReason];
  if (result.createdShop && result.shop) return `已导入并创建店铺“${result.shop.name}”`;
  if (result.shop) return `已导入并关联“${result.shop.name}”`;
  return '采集已导入';
}

function takeCaptureImportSnapshot(): string | null {
  const bootstrapSnapshot = window.__WTE_CAPTURE_IMPORT_SNAPSHOT__;
  if (bootstrapSnapshot !== undefined) {
    delete window.__WTE_CAPTURE_IMPORT_SNAPSHOT__;
    return bootstrapSnapshot;
  }
  return snapshotAndClearImportUrl(window.location, window.history);
}

function storeImportNotice(notice: ImportNotice): void {
  try {
    window.sessionStorage.setItem(IMPORT_NOTICE_KEY, JSON.stringify(notice));
  } catch {
    // 当前页面仍会显示结果；存储不可用时只无法跨整页导航保留提示。
  }
}

function takeImportNotice(): ImportNotice | null {
  try {
    const serialized = window.sessionStorage.getItem(IMPORT_NOTICE_KEY);
    window.sessionStorage.removeItem(IMPORT_NOTICE_KEY);
    if (serialized === null) return null;

    const value: unknown = JSON.parse(serialized);
    if (
      typeof value === 'object' &&
      value !== null &&
      'phase' in value &&
      'message' in value &&
      (value.phase === 'success' || value.phase === 'error') &&
      typeof value.message === 'string'
    ) {
      return { phase: value.phase, message: value.message };
    }
  } catch {
    // 损坏或不可读的瞬时提示不应阻止应用启动。
  }
  return null;
}

export default function FragmentImporter() {
  const pathname = usePathname();
  const router = useRouter();
  const [state, setState] = useState<ImportState>({ phase: 'idle' });

  useEffect(() => {
    let active = true;

    const importSnapshot = async (snapshot: string) => {
      await Promise.resolve();
      if (!active) return;
      setState({ phase: 'importing' });
      try {
        const envelope = decodeCaptureImportUrl(snapshot);
        const setting = await repository.getSetting();
        const result = await importCaptureEnvelope(envelope, {
          repository,
          activeAreaId: setting.activeAreaId,
        });
        if (!active) return;
        const successState: ImportNotice = {
          phase: 'success',
          message: getSuccessMessage(result),
        };
        setState(successState);
        if (pathname !== '/captures') {
          storeImportNotice(successState);
          router.replace('/captures');
        }
      } catch (cause) {
        if (!active) return;
        const message = cause instanceof Error ? cause.message : '采集导入失败';
        const errorState: ImportNotice = { phase: 'error', message };
        setState(errorState);
        if (pathname !== '/captures') {
          storeImportNotice(errorState);
          router.replace('/captures');
        }
      }
    };

    const consumeCurrentFragment = () => {
      const snapshot = takeCaptureImportSnapshot();
      if (snapshot !== null) void importSnapshot(snapshot);
    };

    const storedNotice = takeImportNotice();
    if (storedNotice !== null) {
      void Promise.resolve().then(() => {
        if (active) setState(storedNotice);
      });
    }
    consumeCurrentFragment();
    window.addEventListener('hashchange', consumeCurrentFragment);
    return () => {
      active = false;
      window.removeEventListener('hashchange', consumeCurrentFragment);
    };
  }, [pathname, router]);

  if (state.phase === 'idle') return null;

  if (state.phase === 'importing') {
    return (
      <div role="status" className="mx-auto flex min-h-11 w-full max-w-3xl items-center gap-3 border-y border-border px-4 py-2 text-sm sm:px-6">
        <LoaderCircle aria-hidden="true" className="h-5 w-5 animate-spin motion-reduce:animate-none" />
        正在导入采集...
      </div>
    );
  }

  if (state.phase === 'error') {
    return (
      <div role="alert" className="mx-auto flex min-h-11 w-full max-w-3xl items-start gap-3 border-y border-danger px-4 py-3 text-sm text-danger sm:px-6">
        <AlertCircle aria-hidden="true" className="h-5 w-5 shrink-0" />
        <span className="break-words">{state.message}</span>
      </div>
    );
  }

  return (
    <div role="status" className="mx-auto flex min-h-11 w-full max-w-3xl items-start gap-3 border-y border-action px-4 py-3 text-sm text-action sm:px-6">
      <CheckCircle2 aria-hidden="true" className="h-5 w-5 shrink-0" />
      <span>{state.message}</span>
    </div>
  );
}
