import React, { useCallback, useEffect, useRef, useState } from 'react';
import TopStatusBar from '@/components/TopStatusBar';
import ChatPanel, { ChatMessage } from '@/components/ChatPanel';
import DeviceView from '@/components/DeviceView';
import type { TaskCardData } from '@/components/TaskCard';
import { useHeaderActions } from '@/layouts';
import { useDeviceLock } from '@/hooks/useDeviceLock';
import { chatStream, getApps, getDevices, getTask } from '@/services/api';
import type { API } from '@/services/types';

/** 前端日志埋点（[explore] 前缀，便于与服务日志对齐排查） */
const log = (tag: string, ...args: any[]) => {
  console.log(`%c[explore] ${tag}`, 'color:#722ed1', ...args);
};
const logWarn = (tag: string, ...args: any[]) => {
  console.warn(`[explore] ${tag}`, ...args);
};

/** 后端里程碑 status → 卡片行 status（契约 §五；superseded 按 wait 淡化） */
function msStatus(s: string): 'done' | 'running' | 'wait' | 'failed' {
  switch (s) {
    case 'completed':
      return 'done';
    case 'running':
      return 'running';
    case 'failed':
      return 'failed';
    default:
      return 'wait'; // planned / superseded
  }
}

/** 从任务快照组装卡片数据（行键 id + superseded 标记） */
function snapshotToCard(task: API.TaskState): TaskCardData {
  const st = (task.status as TaskCardData['status']) || 'running';
  const milestones = (task.milestones || []).map((m) => ({
    id: m.id,
    index: m.step_index,
    name: m.description || `步骤 ${m.step_index}`,
    status: msStatus(m.status),
    superseded: m.status === 'superseded',
    result: m.result,
    reason: m.reason,
  }));
  return {
    goal: task.params?.goal || '',
    status: st,
    milestones,
    finalPage: task.report?.final_page,
    summary: task.report?.summary,
    duration: task.report?.duration,
    report: task.report || {},
    error: task.error,
  };
}

/** 探索App 页（对齐 执行模式：对话式 + 意图路由 + 异步任务卡片 + WS 事件契约） */
export default function ExplorePage() {
  const [messages, setMessages] = useState<ChatMessage[]>([]);
  const [thinking, setThinking] = useState(false);
  const [deviceId, setDeviceId] = useState('');
  const [appId, setAppId] = useState('');
  const [, setApps] = useState<API.App[]>([]);

  const { lock, acquire, release, retry } = useDeviceLock();
  const wsHandlerRef = useRef<(env: API.WsEnvelope) => void>();
  log('页面挂载');

  // 顶部状态栏（header 右侧，页面级注入）
  useHeaderActions(
    <TopStatusBar
      deviceId={deviceId}
      appId={appId}
      lockState={lock.state}
      onDeviceChange={acquire}
      onAppChange={setAppId}
      onRelease={release}
      onRetryLock={() => retry(deviceId)}
    />,
  );

  // 锁状态变化埋点
  useEffect(() => {
    log('锁状态', lock.state, lock.sessionId ? `sid=${lock.sessionId}` : '无session', lock.busyInfo || '');
  }, [lock.state, lock.sessionId, lock.busyInfo]);

  // 加载设备 + App
  useEffect(() => {
    getDevices()
      .then((d) => {
        log('设备加载', d.length ? d.map((x: API.Device) => x.device_id).join(',') : '空');
        if (d.length > 0) {
          setDeviceId(d[0].device_id);
          acquire(d[0].device_id);
        }
      })
      .catch((e) => logWarn('设备加载失败', e));
    getApps()
      .then((d) => {
        log('App加载', d.apps.length ? d.apps.map((a: API.App) => a.app_id).join(',') : '空');
        setApps(d.apps);
        if (d.apps.length > 0) setAppId(d.apps[0].app_id);
      })
      .catch((e) => logWarn('App加载失败', e));
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  // 初始欢迎语
  useEffect(() => {
    setMessages([
      {
        role: 'ai',
        type: 'text',
        content: '你好，我是 PhoneFlow 助手。\n告诉我你想探索哪个 App，例如：\n· 探索高德地图\n· 认识高德的搜索功能',
      },
    ]);
  }, []);

  /** 更新某 taskId 对应的卡片（按 taskId 匹配，React 队列化 setState 保证时序正确） */
  const updateCard = useCallback((taskId: number, updater: (c: TaskCardData) => TaskCardData) => {
    setMessages((prev) =>
      prev.map((m) =>
        m.role === 'ai' && m.type === 'task' && m.taskId === taskId
          ? { ...m, task: updater(m.task) }
          : m,
      ),
    );
  }, []);

  /** 探索完成 → 刷新 App 列表并自动选中新探索的 App */
  const refreshApps = useCallback((report?: Record<string, any>) => {
    getApps()
      .then((d) => {
        setApps(d.apps);
        const exploredApp = report?.app || '';
        if (exploredApp) {
          const found = d.apps.find((a: API.App) => a.l1_name === exploredApp || a.app_id === exploredApp);
          if (found) {
            setAppId(found.app_id);
            log('自动选中新探索App', found.app_id);
          }
        }
      })
      .catch(() => {});
  }, []);

  /** WS 事件 → 卡片增量更新（契约 §四） */
  const handleWsEvent = useCallback(
    (env: API.WsEnvelope) => {
      const taskId = env.task_id;
      log('SSE事件', `task=${taskId} event=${env.event}`, JSON.stringify(env.data || {}));
      if (env.event === 'milestone.updated') {
        const d = env.data as { id?: number; index: number; status: string; description?: string; reason?: string; result?: string };
        const keyId = d.id;
        const keyIdx = d.index;
        updateCard(taskId, (c) => {
          // upsert 里程碑行（优先按 id，缺 id 回退 index）
          let found = false;
          const milestones = c.milestones.map((ms) => {
            const match = keyId !== undefined ? ms.id === keyId : ms.index === keyIdx;
            if (match) {
              found = true;
              return { ...ms, status: msStatus(d.status), reason: d.reason || ms.reason, result: d.result || ms.result };
            }
            return ms;
          });
          if (!found) {
            milestones.push({
              id: keyId,
              index: d.index,
              name: d.description || `步骤 ${d.index}`,
              status: msStatus(d.status),
              reason: d.reason,
              result: d.result,
            });
          }
          milestones.sort((a, b) => a.index - b.index);
          return { ...c, status: 'running', milestones };
        });
      } else if (env.event === 'plan.ready') {
        // ：列表结构变化 → 全量整表替换（含 superseded 历史）
        const d = env.data as { round?: number; milestones?: Array<{ id: number; index: number; description?: string; status: string; result?: string; reason?: string }> };
        const milestones = (d.milestones || []).map((m) => ({
          id: m.id,
          index: m.index,
          name: m.description || `步骤 ${m.index}`,
          status: msStatus(m.status),
          superseded: m.status === 'superseded',
          result: m.result,
          reason: m.reason,
        }));
        updateCard(taskId, (c) => ({ ...c, status: c.status === 'pending' ? 'running' : c.status, milestones }));
      } else if (env.event === 'page.updated') {
        const d = env.data as { current_page?: string };
        if (d.current_page) {
          updateCard(taskId, (c) => ({ ...c, currentPage: d.current_page }));
        }
      } else if (env.event === 'task.done') {
        const d = env.data as { report?: Record<string, any> };
        updateCard(taskId, (c) => ({
          ...c,
          status: 'done',
          report: d.report || c.report,
          summary: d.report?.summary,
          duration: d.report?.duration,
        }));
        refreshApps(d.report);
      } else if (env.event === 'task.failed') {
        const d = env.data as { reason?: string; error?: string; report?: Record<string, any> };
        updateCard(taskId, (c) => ({
          ...c,
          status: 'failed',
          error: d.reason || d.error || c.error,
          summary: d.report?.summary || c.summary,
          duration: d.report?.duration,
        }));
      } else if (env.event === 'task.status') {
        const d = env.data as { status?: string };
        if (d.status === 'aborted') {
          updateCard(taskId, (c) => ({ ...c, status: 'aborted', error: c.error || '已中止' }));
        } else if (d.status === 'running') {
          updateCard(taskId, (c) => ({ ...c, status: 'running' }));
        }
      }
    },
    [updateCard, refreshApps],
  );
  wsHandlerRef.current = handleWsEvent;

  /** 任务提交后：建卡 + 拉快照 + 订阅 WS */
  const attachTask = useCallback(
    (taskId: number, goal: string) => {
      log('建卡', `task=${taskId} goal=${goal}`);
      // ① 立即建 pending 卡片
      setMessages((prev) => [
        ...prev,
        { role: 'ai', type: 'task', taskId, task: { goal, status: 'pending', milestones: [] } },
      ]);
      // ② 拉快照填里程碑（补已错过/初始批次）
      getTask(taskId)
        .then((t) => {
          log('快照', `task=${taskId} status=${t.status} ms=${(t.milestones || []).length}`);
          updateCard(taskId, () => snapshotToCard(t));
        })
        .catch((e) => logWarn('快照失败', taskId, e));
    },
    [updateCard],
  );

  const handleSend = useCallback(
    async (text: string) => {
      log('发送消息', text, `device=${deviceId} app=${appId} lock=${lock.sessionId || '无'}`);
      setMessages((prev) => [...prev, { role: 'user', content: text }]);
      // 锁未就绪：尝试获取（设备未锁时任务会无 session 执行）
      if (!lock.sessionId) {
        log('锁未就绪，尝试获取');
        try {
          await acquire(deviceId);
        } catch {
          logWarn('锁获取异常');
        }
      }
      setThinking(true);
      try {
        await chatStream(
          {
            message: text,
            mode: 'explore',
            device_id: deviceId,
            app_id: appId,
            session_id: lock.sessionId,
          },
          (name, payload) => {
            if (name === 'message') {
              setMessages((prev) => [
                ...prev,
                { role: 'ai', type: 'text', content: payload.content || '（无回复）' },
              ]);
            } else if (name === 'task') {
              attachTask(payload.task_id, payload.goal || text);
            } else {
              const env: API.WsEnvelope = {
                type: 'task_event',
                task_id: payload.task_id,
                event: name,
                ts: payload.ts || '',
                data: payload.data || {},
              };
              wsHandlerRef.current?.(env);
            }
          },
        );
        log('SSE 流结束');
      } catch (e: any) {
        logWarn('chat 请求失败', e?.message || e);
        setMessages((prev) => [
          ...prev,
          { role: 'ai', type: 'text', content: `请求失败: ${e?.message || e}` },
        ]);
      } finally {
        setThinking(false);
      }
    },
    [deviceId, appId, lock.sessionId, attachTask, acquire],
  );

  return (
    <div style={{ height: 'calc(100vh - 120px)', display: 'flex', flexDirection: 'column', gap: 12 }}>
      <div style={{ flex: 1, display: 'flex', gap: 12, minHeight: 0 }}>
        {/* 左侧对话区（占满剩余） */}
        <div style={{ flex: 1, minWidth: 0, background: '#fff', borderRadius: 8, border: '1px solid #e0e0e0', overflow: 'hidden' }}>
          <ChatPanel
            messages={messages}
            onSend={handleSend}
            thinking={thinking}
            placeholder="输入要探索的 App / 功能，如：探索高德地图"
          />
        </div>
        {/* 右侧手机画面（自适应窄宽） */}
        <div style={{ width: 320, flexShrink: 0, background: '#fff', borderRadius: 8, border: '1px solid #e0e0e0' }}>
          <DeviceView deviceId={deviceId} />
        </div>
      </div>
    </div>
  );
}
