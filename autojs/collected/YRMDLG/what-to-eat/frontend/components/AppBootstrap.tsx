'use client';

import { useEffect, useState, type ReactNode } from 'react';

import FragmentImporter from '@/components/capture/FragmentImporter';
import { database } from '@/lib/data/db';
import { repository } from '@/lib/data/repository';
import { useAppStore } from '@/lib/store';

interface AppBootstrapProps {
  children: ReactNode;
}

async function initializeLocalApp(): Promise<void> {
  await database.open();

  const [setting, areas] = await Promise.all([
    repository.getSetting(),
    repository.listAreas(),
  ]);
  const activeAreaExists =
    setting.activeAreaId !== null && areas.some((area) => area.id === setting.activeAreaId);

  if (!activeAreaExists) {
    await repository.setActiveArea(areas[0]?.id ?? null);
  }
}

export default function AppBootstrap({ children }: AppBootstrapProps) {
  const bootstrapStatus = useAppStore((state) => state.bootstrapStatus);
  const bootstrapError = useAppStore((state) => state.bootstrapError);
  const setBootstrapState = useAppStore((state) => state.setBootstrapState);
  const [attempt, setAttempt] = useState(0);

  useEffect(() => {
    let active = true;
    setBootstrapState('loading');

    void initializeLocalApp()
      .then(() => {
        if (active) setBootstrapState('ready');
      })
      .catch((error: unknown) => {
        if (!active) return;
        const detail = error instanceof Error ? error.message : '未知错误';
        setBootstrapState('error', `无法读取本地数据：${detail}`);
      });

    return () => {
      active = false;
    };
  }, [attempt, setBootstrapState]);

  if (bootstrapStatus === 'error') {
    return (
      <main role="alert" className="mx-auto flex min-h-screen max-w-lg flex-col justify-center p-6">
        <h1 className="text-lg font-bold">本地数据打开失败</h1>
        <p className="mt-2 text-sm">{bootstrapError}</p>
        <button className="mt-4 min-h-11 border px-4 py-2" onClick={() => setAttempt((value) => value + 1)}>
          重新加载
        </button>
      </main>
    );
  }

  if (bootstrapStatus !== 'ready') {
    return (
      <main aria-busy="true" aria-live="polite" className="flex min-h-screen items-center justify-center p-6">
        <p>正在读取本地数据...</p>
      </main>
    );
  }

  return (
    <>
      <FragmentImporter />
      {children}
    </>
  );
}
