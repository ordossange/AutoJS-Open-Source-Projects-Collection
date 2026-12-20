/// <reference types="@serwist/next/typings" />

'use client';

import { useEffect, useRef, useState } from 'react';

import UpdatePrompt from '@/components/UpdatePrompt';

export default function SWRegister() {
  const [updateAvailable, setUpdateAvailable] = useState(false);
  const [updating, setUpdating] = useState(false);
  const reloadAfterControl = useRef(false);

  useEffect(() => {
    if (process.env.NODE_ENV !== 'production' || !('serviceWorker' in navigator)) return;

    const serwist = window.serwist;
    const handleWaiting = () => setUpdateAvailable(true);
    const handleControlling = () => {
      if (reloadAfterControl.current) window.location.reload();
    };

    serwist.addEventListener('waiting', handleWaiting);
    serwist.addEventListener('controlling', handleControlling);
    void serwist.register().catch((error: unknown) => {
      console.error('Service Worker 注册失败', error);
    });

    return () => {
      serwist.removeEventListener('waiting', handleWaiting);
      serwist.removeEventListener('controlling', handleControlling);
    };
  }, []);

  const applyUpdate = () => {
    reloadAfterControl.current = true;
    setUpdating(true);
    window.serwist.messageSkipWaiting();
  };

  if (!updateAvailable) return null;

  return (
    <UpdatePrompt
      updating={updating}
      onUpdate={applyUpdate}
      onDismiss={() => setUpdateAvailable(false)}
    />
  );
}
