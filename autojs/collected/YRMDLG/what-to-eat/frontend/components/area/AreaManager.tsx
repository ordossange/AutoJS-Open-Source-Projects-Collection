'use client';

import { CheckCircle2, MapPin, Pencil, Plus, Trash2 } from 'lucide-react';
import { FormEvent, useState } from 'react';

import Button from '@/components/ui/Button';
import Modal from '@/components/ui/Modal';
import { useAppData } from '@/hooks/useAppData';
import { repository } from '@/lib/data/repository';
import type { Area } from '@/lib/domain/types';

type ManagerDialog =
  | { type: 'create' }
  | { type: 'edit'; area: Area }
  | { type: 'delete'; area: Area };

export default function AreaManager() {
  const { areas, setting, loading } = useAppData();
  const [dialog, setDialog] = useState<ManagerDialog | null>(null);
  const [name, setName] = useState('');
  const [address, setAddress] = useState('');
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const openCreate = () => {
    setName('');
    setAddress('');
    setError(null);
    setDialog({ type: 'create' });
  };

  const openEdit = (area: Area) => {
    setName(area.name);
    setAddress(area.address ?? '');
    setError(null);
    setDialog({ type: 'edit', area });
  };

  const closeDialog = () => {
    if (!busy) setDialog(null);
  };

  const saveArea = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    const trimmedName = name.trim();
    if (!trimmedName) {
      setError('请输入区域名称');
      return;
    }

    setBusy(true);
    setError(null);
    try {
      const now = new Date().toISOString();
      const current = dialog?.type === 'edit' ? dialog.area : null;
      const saved = await repository.saveArea({
        id: current?.id ?? crypto.randomUUID(),
        name: trimmedName,
        address: address.trim() || null,
        createdAt: current?.createdAt ?? now,
        updatedAt: now,
      });
      const currentSetting = setting ?? (await repository.getSetting());
      if (currentSetting.activeAreaId === null) {
        await repository.setActiveArea(saved.id);
      }
      setDialog(null);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '区域保存失败');
    } finally {
      setBusy(false);
    }
  };

  const selectArea = async (areaId: string) => {
    setBusy(true);
    setError(null);
    try {
      await repository.setActiveArea(areaId);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '区域切换失败');
    } finally {
      setBusy(false);
    }
  };

  const deleteArea = async (area: Area) => {
    setBusy(true);
    setError(null);
    try {
      await repository.deleteArea(area.id);
      const [remaining, nextSetting] = await Promise.all([
        repository.listAreas(),
        repository.getSetting(),
      ]);
      if (nextSetting.activeAreaId === null && remaining.length > 0) {
        await repository.setActiveArea(remaining[0].id);
      }
      setDialog(null);
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : '区域删除失败');
    } finally {
      setBusy(false);
    }
  };

  const editing = dialog?.type === 'create' || dialog?.type === 'edit';
  const dialogTitle =
    dialog?.type === 'create'
      ? '添加区域'
      : dialog?.type === 'edit'
        ? '编辑区域'
        : '删除区域';

  return (
    <section aria-labelledby="area-manager-title">
      <div className="flex items-center justify-between gap-4">
        <div>
          <h2 id="area-manager-title" className="text-base font-bold">
            配送区域
          </h2>
          <p className="mt-1 text-sm text-muted">{areas.length} 个区域</p>
        </div>
        <Button size="sm" disabled={loading} onClick={openCreate}>
          <Plus aria-hidden="true" className="h-4 w-4" />
          添加区域
        </Button>
      </div>

      {error && !dialog && (
        <p role="alert" className="mt-3 text-sm text-danger">
          {error}
        </p>
      )}

      <div aria-busy={loading} className="mt-4 border-y border-border">
        {loading ? (
          <p className="py-6 text-center text-sm text-muted">正在读取区域...</p>
        ) : areas.length === 0 ? (
          <div className="flex min-h-32 flex-col items-center justify-center gap-2 py-6 text-center">
            <MapPin aria-hidden="true" className="h-6 w-6 text-muted" />
            <p className="text-sm text-muted">还没有配送区域</p>
          </div>
        ) : (
          <ul className="divide-y divide-border">
            {areas.map((area) => {
              const active = area.id === setting?.activeAreaId;
              return (
                <li key={area.id} className="flex min-w-0 items-center gap-3 py-3">
                  <div className="min-w-0 flex-1">
                    <div className="flex min-w-0 items-center gap-2">
                      <span className="truncate text-sm font-semibold">{area.name}</span>
                      {active && (
                        <span className="shrink-0 rounded-control border border-action px-2 py-0.5 text-xs font-semibold text-action">
                          当前
                        </span>
                      )}
                    </div>
                    <p className="mt-1 truncate text-sm text-muted">{area.address ?? '未填写地址'}</p>
                  </div>

                  {!active && (
                    <Button
                      variant="secondary"
                      size="sm"
                      disabled={busy}
                      onClick={() => void selectArea(area.id)}
                    >
                      <CheckCircle2 aria-hidden="true" className="h-4 w-4" />
                      设为当前
                    </Button>
                  )}
                  <Button
                    variant="ghost"
                    size="icon"
                    aria-label={`编辑${area.name}`}
                    title="编辑区域"
                    disabled={busy}
                    onClick={() => openEdit(area)}
                  >
                    <Pencil aria-hidden="true" className="h-4 w-4" />
                  </Button>
                  <Button
                    variant="ghost"
                    size="icon"
                    aria-label={`删除${area.name}`}
                    title="删除区域"
                    disabled={busy}
                    className="text-danger"
                    onClick={() => {
                      setError(null);
                      setDialog({ type: 'delete', area });
                    }}
                  >
                    <Trash2 aria-hidden="true" className="h-4 w-4" />
                  </Button>
                </li>
              );
            })}
          </ul>
        )}
      </div>

      <Modal
        open={dialog !== null}
        onClose={closeDialog}
        title={dialogTitle}
        description={
          dialog?.type === 'delete'
            ? `删除“${dialog.area.name}”时，其中的店铺、菜品、评分与推荐记录也会删除。`
            : undefined
        }
      >
        {editing ? (
          <form className="space-y-4" onSubmit={(event) => void saveArea(event)}>
            <label className="block text-sm font-semibold">
              区域名称
              <input
                name="name"
                value={name}
                maxLength={40}
                autoFocus
                required
                onChange={(event) => setName(event.target.value)}
                className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
              />
            </label>
            <label className="block text-sm font-semibold">
              地址
              <input
                name="address"
                value={address}
                maxLength={120}
                autoComplete="street-address"
                onChange={(event) => setAddress(event.target.value)}
                className="mt-2 min-h-11 w-full rounded-control border border-border-control bg-surface px-3 text-sm focus:border-focus focus:outline-none focus:ring-2 focus:ring-focus/20"
              />
            </label>
            {error && (
              <p role="alert" className="text-sm text-danger">
                {error}
              </p>
            )}
            <div className="flex justify-end gap-2 pt-2">
              <Button type="button" variant="secondary" disabled={busy} onClick={closeDialog}>
                取消
              </Button>
              <Button type="submit" disabled={busy}>
                {busy ? '保存中...' : '保存'}
              </Button>
            </div>
          </form>
        ) : dialog?.type === 'delete' ? (
          <div>
            {error && (
              <p role="alert" className="mb-4 text-sm text-danger">
                {error}
              </p>
            )}
            <div className="flex justify-end gap-2">
              <Button variant="secondary" disabled={busy} onClick={closeDialog}>
                取消
              </Button>
              <Button variant="danger" disabled={busy} onClick={() => void deleteArea(dialog.area)}>
                {busy ? '删除中...' : '确认删除'}
              </Button>
            </div>
          </div>
        ) : null}
      </Modal>
    </section>
  );
}
