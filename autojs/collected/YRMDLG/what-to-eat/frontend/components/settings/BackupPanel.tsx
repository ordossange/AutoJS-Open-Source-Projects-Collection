'use client';

import { DatabaseBackup, Download, Trash2, Upload } from 'lucide-react';
import { ChangeEvent, useRef, useState } from 'react';

import Button from '@/components/ui/Button';
import Modal from '@/components/ui/Modal';
import { repository } from '@/lib/data/repository';
import type { BackupBundleV1 } from '@/lib/domain/types';
import {
  createBackupArtifact,
  readBackupSource,
  restoreBackup,
} from '@/lib/import/backup';

interface PendingRestore {
  file: File;
  bundle: BackupBundleV1;
}

const dateFormatter = new Intl.DateTimeFormat('zh-CN', {
  year: 'numeric',
  month: '2-digit',
  day: '2-digit',
  hour: '2-digit',
  minute: '2-digit',
});

export default function BackupPanel() {
  const fileInputRef = useRef<HTMLInputElement>(null);
  const [pendingRestore, setPendingRestore] = useState<PendingRestore | null>(null);
  const [confirmingClear, setConfirmingClear] = useState(false);
  const [busy, setBusy] = useState(false);
  const [message, setMessage] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  const exportBackup = async () => {
    setBusy(true);
    setMessage(null);
    setError(null);
    try {
      const artifact = await createBackupArtifact(repository);
      const url = URL.createObjectURL(artifact.blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = artifact.fileName;
      document.body.append(link);
      link.click();
      link.remove();
      window.setTimeout(() => URL.revokeObjectURL(url), 0);
      setMessage('备份文件已生成');
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '备份导出失败');
    } finally {
      setBusy(false);
    }
  };

  const selectBackup = async (event: ChangeEvent<HTMLInputElement>) => {
    const file = event.target.files?.[0];
    event.target.value = '';
    if (!file) return;

    setBusy(true);
    setMessage(null);
    setError(null);
    try {
      const bundle = await readBackupSource(file);
      setPendingRestore({ file, bundle });
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '备份文件校验失败');
    } finally {
      setBusy(false);
    }
  };

  const confirmRestore = async () => {
    if (!pendingRestore) return;
    setBusy(true);
    setError(null);
    try {
      await restoreBackup(repository, pendingRestore.file);
      setPendingRestore(null);
      setMessage('备份恢复完成');
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '备份恢复失败');
    } finally {
      setBusy(false);
    }
  };

  const clearData = async () => {
    setBusy(true);
    setError(null);
    try {
      await repository.clearAll();
      setConfirmingClear(false);
      setMessage('本地业务数据已清空');
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '本地数据清理失败');
    } finally {
      setBusy(false);
    }
  };

  const bundle = pendingRestore?.bundle;
  const itemCount = bundle
    ? bundle.data.areas.length +
      bundle.data.shops.length +
      bundle.data.dishes.length +
      bundle.data.ratings.length +
      bundle.data.recommendationEvents.length +
      bundle.data.reviewCaptures.length
    : 0;

  return (
    <section aria-labelledby="backup-title" className="border-t border-border pt-5">
      <div className="flex items-center gap-3">
        <DatabaseBackup aria-hidden="true" className="h-5 w-5 text-muted" />
        <h2 id="backup-title" className="text-base font-bold">本地数据</h2>
      </div>

      <div className="mt-4 grid gap-2 sm:grid-cols-2">
        <Button variant="secondary" disabled={busy} onClick={() => void exportBackup()}>
          <Download aria-hidden="true" className="h-4 w-4" />
          导出备份
        </Button>
        <Button variant="secondary" disabled={busy} onClick={() => fileInputRef.current?.click()}>
          <Upload aria-hidden="true" className="h-4 w-4" />
          恢复备份
        </Button>
        <input
          ref={fileInputRef}
          type="file"
          aria-label="选择本地备份文件"
          accept="application/json,.json"
          className="sr-only"
          onChange={(event) => void selectBackup(event)}
        />
      </div>

      <div className="mt-5 border-t border-border pt-5">
        <Button variant="ghost" className="text-danger" disabled={busy} onClick={() => {
          setError(null);
          setMessage(null);
          setConfirmingClear(true);
        }}>
          <Trash2 aria-hidden="true" className="h-4 w-4" />
          清空本地数据
        </Button>
      </div>

      {message && <p role="status" className="mt-3 text-sm text-action">{message}</p>}
      {error && !pendingRestore && !confirmingClear && (
        <p role="alert" className="mt-3 text-sm text-danger">{error}</p>
      )}

      <Modal
        open={pendingRestore !== null}
        onClose={() => !busy && setPendingRestore(null)}
        title="恢复本地备份"
        description="恢复会用备份内容完整替换当前本地数据。"
      >
        {bundle && (
          <div className="space-y-2 text-sm">
            <p>导出时间：{dateFormatter.format(new Date(bundle.exportedAt))}</p>
            <p>业务记录：{itemCount} 条</p>
            <p>区域 {bundle.data.areas.length} 个 · 店铺 {bundle.data.shops.length} 家</p>
          </div>
        )}
        {error && <p role="alert" className="mt-3 text-sm text-danger">{error}</p>}
        <div className="mt-5 flex justify-end gap-2">
          <Button variant="secondary" disabled={busy} onClick={() => setPendingRestore(null)}>取消</Button>
          <Button disabled={busy} onClick={() => void confirmRestore()}>
            {busy ? '恢复中...' : '确认恢复'}
          </Button>
        </div>
      </Modal>

      <Modal
        open={confirmingClear}
        onClose={() => !busy && setConfirmingClear(false)}
        title="清空本地数据"
        description="区域、店铺、菜品、评分、推荐记录和采集都会被删除。此操作无法撤销。"
      >
        {error && <p role="alert" className="mb-4 text-sm text-danger">{error}</p>}
        <div className="flex justify-end gap-2">
          <Button variant="secondary" disabled={busy} onClick={() => setConfirmingClear(false)}>取消</Button>
          <Button variant="danger" disabled={busy} onClick={() => void clearData()}>
            {busy ? '清理中...' : '确认清空'}
          </Button>
        </div>
      </Modal>
    </section>
  );
}
