import { request } from '@umijs/max';

// ── 设备 ──
export async function getDevices() {
  return request<API.Devices>('/api/devices', { method: 'GET' });
}

export async function forceUnlockDevice(deviceId: string) {
  return request<API.ForceUnlockData>(`/api/devices/${encodeURIComponent(deviceId)}/unlock`, {
    method: 'POST',
  });
}

// ── App / 元信息 ──
export async function getApps() {
  return request<API.AppsData>('/api/apps', { method: 'GET' });
}

export async function getMetaTree(app: string) {
  return request<API.MetaTree>(`/api/meta-tree?app=${encodeURIComponent(app)}`, { method: 'GET' });
}

// ── Session 锁 ──
export async function createSession(deviceId: string) {
  return request<API.SessionData>('/api/sessions', {
    method: 'POST',
    data: { device_id: deviceId },
  });
}

export async function lockSession(sessionId: string, deviceId: string, goal?: string) {
  return request<API.LockData>(`/api/sessions/${sessionId}/lock`, {
    method: 'POST',
    data: { device_id: deviceId, goal: goal || '' },
  });
}

export async function unlockSession(sessionId: string, deviceId: string) {
  return request<API.UnlockData>(`/api/sessions/${sessionId}/unlock`, {
    method: 'POST',
    data: { device_id: deviceId },
  });
}

// ── 任务 ──
export async function submitTask(params: {
  mode: string;
  device_id: string;
  app_id: string;
  goal: string;
  session_id: string;
}) {
  return request<API.SubmitTaskData>('/api/tasks', {
    method: 'POST',
    data: params,
  });
}

export async function listTasks(params?: { mode?: string; status?: string }) {
  return request<API.TaskListData>(`/api/tasks`, { method: 'GET', params });
}

export async function getTask(taskId: number) {
  return request<API.TaskState>(`/api/tasks/${taskId}`, { method: 'GET' });
}

export async function abortTask(taskId: number) {
  return request<{ task_id: number }>(`/api/tasks/${taskId}/abort`, { method: 'POST' });
}

export async function retryTask(taskId: number) {
  return request<API.SubmitTaskData>(`/api/tasks/${taskId}/retry`, { method: 'POST' });
}

// ── profile 生成 ──
export async function generateProfile(app: string) {
  return request<API.ProfileData>('/api/profile/generate', {
    method: 'POST',
    data: { app },
  });
}

// ── 权限系统（2026-08-30）：登录 / 用户管理 ──
export async function login(username: string, password: string) {
  return request<API.AuthUser>('/api/auth/login', {
    method: 'POST',
    data: { username, password },
  });
}

export async function logout() {
  return request<{ logged_out: boolean }>('/api/auth/logout', { method: 'POST' });
}

export async function me() {
  return request<API.AuthUser>('/api/auth/me', { method: 'GET' });
}

export async function listUsers() {
  return request<API.UserListData>('/api/users', { method: 'GET' });
}

export async function createUser(username: string, password: string) {
  return request<{ user_id: number; username: string }>('/api/users', {
    method: 'POST',
    data: { username, password },
  });
}

export async function resetUserPassword(userId: number, password: string) {
  return request<{ updated: boolean }>(`/api/users/${userId}/password`, {
    method: 'PUT',
    data: { password },
  });
}

export async function deleteUser(userId: number) {
  return request<{ deleted: boolean }>(`/api/users/${userId}`, { method: 'DELETE' });
}

// ── 对话入口（chat 全量 SSE 化，请求即流）──
export async function chat(params: {
  message: string;
  mode: string;
  device_id: string;
  app_id: string;
  session_id?: string;
}) {
  return request<API.ChatReply>('/api/chat', {
    method: 'POST',
    data: params,
  });
}

/**
 * chatStream — SSE 对话/任务流。
 * 一次 POST /api/chat 请求的响应就是本次会话/任务的完整事件流：
 *   event: message   → 文字回复
 *   event: task      → {task_id, goal} 建卡片
 *   event: milestone.updated / page.updated / task.started / task.status / task.done / task.failed
 * 直到 task.done/failed/aborted 后服务端关流。
 */
export function chatStream(
  params: {
    message: string;
    mode: string;
    device_id: string;
    app_id: string;
    session_id?: string;
  },
  onEvent: (name: string, payload: any) => void,
): Promise<void> {
  // dev(:8000/:8001) 下直连后端 :5000，绕过 dev 代理对 SSE 的 gzip 压缩缓冲；生产同源为空
  const isDev = typeof window !== 'undefined' && (window.location.port === '8000' || window.location.port === '8001');
  const base = isDev ? 'http://localhost:5000' : '';
  return fetch(`${base}/api/chat`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', Accept: 'text/event-stream' },
    body: JSON.stringify(params),
    credentials: 'include', // 权限系统：SSE 请求携带登录 cookie（跨端口/同源均有效）
  }).then(async (resp) => {
    if (!resp.ok || !resp.body) {
      throw new Error(`chat SSE HTTP ${resp.status}`);
    }
    const reader = resp.body.getReader();
    const decoder = new TextDecoder();
    let buf = '';
    while (true) {
      const { done, value } = await reader.read();
      if (done) break;
      buf += decoder.decode(value, { stream: true });
      let idx: number;
      while ((idx = buf.indexOf('\n\n')) >= 0) {
        const block = buf.slice(0, idx);
        buf = buf.slice(idx + 2);
        let name = '';
        let data = '';
        for (const line of block.split('\n')) {
          if (line.startsWith('event:')) name = line.slice(6).trim();
          else if (line.startsWith('data:')) data = line.slice(5).trim();
        }
        if (name && data) {
          let payload: any = {};
          try {
            payload = JSON.parse(data);
          } catch (e) {
            /* 坏帧忽略 */
          }
          onEvent(name, payload);
        }
      }
    }
  });
}
