import { useCallback, useEffect, useRef, useState } from 'react';
import { createSession, lockSession, unlockSession } from '@/services/api';

export type LockState = 'idle' | 'creating' | 'locking' | 'locked' | 'busy' | 'error';

interface DeviceLock {
  state: LockState;
  sessionId: string;
  busyInfo?: string;
  error?: string;
}

/**
 * useDeviceLock — 设备锁生命周期（ §锁设计）
 * - 选择设备 → 自动建 session + 自动获取锁
 * - 获取失败（device_busy, code=2001）→ busy 状态（拦截器已弹窗提示占用者）
 * - 手动释放 / 切换设备自动释放旧的 / 页面关闭自动释放
 */
export function useDeviceLock() {
  const [lock, setLock] = useState<DeviceLock>({ state: 'idle', sessionId: '' });
  const sessionRef = useRef('');
  const deviceRef = useRef('');

  const release = useCallback(async (sessionId?: string) => {
    const sid = sessionId || sessionRef.current;
    if (!sid) return;
    try {
      await unlockSession(sid, deviceRef.current);
    } catch (err) {
      console.warn('unlock fail', err);
    }
    if (!sessionId) {
      sessionRef.current = '';
      deviceRef.current = '';
      setLock({ state: 'idle', sessionId: '' });
    }
  }, []);

  const acquire = useCallback(
    async (deviceId: string) => {
      // 切换设备：释放旧 session 锁
      if (sessionRef.current) {
        await release();
      }
      if (!deviceId) return;
      deviceRef.current = deviceId;
      setLock({ state: 'creating', sessionId: '' });
      try {
        const s = await createSession(deviceId);
        sessionRef.current = s.session_id;
        deviceRef.current = deviceId;
        setLock({ state: 'locking', sessionId: s.session_id });
        const l = await lockSession(s.session_id, deviceId);
        setLock({ state: 'locked', sessionId: s.session_id });
      } catch (err: any) {
        // code=2001 device_busy（拦截器已弹窗）→ busy 状态；其他 → error
        if (err?.code === 2001) {
          setLock({
            state: 'busy',
            sessionId: sessionRef.current,
            busyInfo: String(err?.message || '设备被占用'),
          });
        } else {
          setLock({ state: 'error', sessionId: '', error: String(err?.message || err) });
        }
      }
    },
    [release],
  );

  /** busy 后重试：复用已建 session 重新 lock（不重建 session） */
  const retry = useCallback(async (deviceId: string) => {
    const sid = sessionRef.current;
    if (!sid) {
      await acquire(deviceId);
      return;
    }
    setLock({ state: 'locking', sessionId: sid });
    try {
      const l = await lockSession(sid, deviceId);
      setLock({ state: 'locked', sessionId: sid });
    } catch (err: any) {
      if (err?.code === 2001) {
        setLock({ state: 'busy', sessionId: sid, busyInfo: String(err?.message || '设备被占用') });
      } else {
        setLock({ state: 'error', sessionId: sid, error: String(err?.message || err) });
      }
    }
  }, [acquire]);

  // 页面关闭自动释放
  useEffect(() => {
    const handler = () => {
      if (sessionRef.current) {
        navigator.sendBeacon(
          `/api/sessions/${sessionRef.current}/unlock`,
          new Blob([JSON.stringify({ device_id: deviceRef.current })], { type: 'application/json' }),
        );
      }
    };
    window.addEventListener('beforeunload', handler);
    return () => {
      window.removeEventListener('beforeunload', handler);
      if (sessionRef.current) {
        unlockSession(sessionRef.current, deviceRef.current).catch(() => {});
      }
    };
  }, []);

  return { lock, acquire, release, retry, sessionId: sessionRef.current };
}
