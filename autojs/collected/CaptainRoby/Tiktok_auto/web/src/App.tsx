import { useCallback, useEffect, useRef, useState } from "react";
import type { FormEvent, ReactNode } from "react";
import useSWR from "swr";
import axios from "axios";
import {
  Activity,
  Bot,
  CheckCircle2,
  Download,
  RefreshCw,
  ShieldCheck,
  Smartphone,
  Terminal,
  Users,
  UserCheck,
  UserX,
  Wifi,
  WifiOff,
} from "lucide-react";

function resolveApiBase(): string {
  const fromEnv = String(import.meta.env.VITE_API_BASE || "").trim();
  if (fromEnv) return fromEnv.replace(/\/$/, "");

  const baseUrl = String(import.meta.env.BASE_URL || "/");
  const normalizedBase = baseUrl.endsWith("/") ? baseUrl.slice(0, -1) : baseUrl;
  return `${normalizedBase || ""}/api`;
}

const API_BASE = resolveApiBase();
const TOKEN_STORAGE_KEY = "tiktok_dashboard_token";
const WS_FRAME_HEALTHY_WINDOW_MS = 15000;
const SIGNAL_FRESH_WINDOW_MS = 15000;
const WS_RETRY_BASE_MS = 1500;
const WS_RETRY_MAX_MS = 20000;
const WS_DISABLE_AFTER_FAILS = 3;
const WS_DISABLE_COOLDOWN_MS = 300000;

interface StatusData {
  agent_mode?: string;
  state: string;
  processed_count: number;
  queue_length: number;
  current_keyword: string;
  last_active: string;
  device_connected: boolean;
  last_device_seen?: string | null;
  ai_service?: AIServiceStatus;
  live_feed_ws_clients?: number;
  live_feed_last_frame_at_ms?: number;
  latest_agent_signal?: AgentSignal;
  run_enabled?: boolean;
  awaiting_start?: boolean;
  session_id?: string | null;
  session_started_at?: string | null;
}

interface AIServiceStatus {
  provider?: string;
  model?: string;
  ready: boolean;
  network_ok?: boolean;
  model_ok?: boolean;
  checked_at?: string | null;
  message?: string | null;
  last_error?: string | null;
}

interface AgentSignal {
  timestamp?: string | null;
  timestamp_ms?: number | null;
  package_name?: string | null;
  activity_name?: string | null;
  action?: string | null;
  details?: string | null;
  sleep_ms?: number | null;
}

interface LeadData {
  id?: string;
  timestamp: string;
  data: {
    screen_type?: string;
    nickname?: string | null;
    douyin_id?: string | null;
    bio?: string | null;
    contact_info?: string | null;
    reasoning?: string | null;
    is_target_customer?: boolean;
  };
}

interface AuthUser {
  id: string;
  username: string;
  display_name: string;
  role: "owner" | "admin" | "user";
  status: "pending" | "approved" | "rejected";
  created_at: string;
  approved_at?: string | null;
  approved_by?: string | null;
  last_login_at?: string | null;
}

interface LoginResponseData {
  access_token: string;
  token_type: string;
  user: AuthUser;
}

interface RegisterResponseData {
  message: string;
}

const STATE_LABELS: Record<string, string> = {
  BROWSING_LIST: "扫描用户列表",
  SCROLLING_NEXT: "翻页中",
  PROCESSING_QUEUE: "处理队列中",
  ANALYZING_PROFILE: "分析主页中",
  RETURNING_TO_LIST: "返回列表中",
  idle: "空闲",
};

const SCREEN_TYPE_LABELS: Record<string, string> = {
  android_home: "安卓桌面",
  douyin_video_feed: "抖音视频流",
  douyin_personal_homepage: "抖音个人主页",
  douyin_search_page: "抖音搜索页",
  other: "其他页面",
  error: "识别错误",
};

const AGENT_MODE_LABELS: Record<string, string> = {
  list_only: "用户列表模式",
};

function normalizeState(rawState?: string): string {
  return rawState || "";
}

function getStateLabel(rawState?: string): string {
  const normalized = normalizeState(rawState);
  return STATE_LABELS[normalized] || normalized || "连接中...";
}

function getAgentModeLabel(mode?: string): string {
  if (!mode) return "未知模式";
  return AGENT_MODE_LABELS[mode] || mode;
}

function getScreenTypeLabel(screenType?: string | null): string {
  if (!screenType) return "未知页面";
  return SCREEN_TYPE_LABELS[screenType] || screenType;
}

function getRoleLabel(role?: string): string {
  if (role === "owner") return "所有者";
  if (role === "admin") return "管理员";
  return "普通用户";
}

function getStatusLabel(status?: string): string {
  if (status === "approved") return "已通过";
  if (status === "pending") return "待审核";
  if (status === "rejected") return "已拒绝";
  return "未知";
}

function getErrorMessage(error: unknown, fallback: string): string {
  if (axios.isAxiosError(error)) {
    const detail = error.response?.data?.detail;
    if (typeof detail === "string" && detail.trim()) return detail;
    if (typeof error.message === "string" && error.message.trim()) return error.message;
  }
  return fallback;
}

function authHeaders(token: string): Record<string, string> {
  return { Authorization: `Bearer ${token}` };
}

async function authedGet<T>(url: string, token: string): Promise<T> {
  const response = await axios.get<T>(url, { headers: authHeaders(token) });
  return response.data;
}

async function authedPost<T = unknown>(url: string, token: string, body?: unknown): Promise<T> {
  const response = await axios.post<T>(url, body, { headers: authHeaders(token) });
  return response.data;
}

function isUnauthorized(error: unknown): boolean {
  return axios.isAxiosError(error) && error.response?.status === 401;
}

function buildWsBaseFromApi(apiBase: string): string {
  const normalized = apiBase.replace(/\/$/, "");
  if (normalized.startsWith("http://")) return `ws://${normalized.slice("http://".length)}`;
  if (normalized.startsWith("https://")) return `wss://${normalized.slice("https://".length)}`;

  const protocol = window.location.protocol === "https:" ? "wss" : "ws";
  const pathPrefix = normalized.startsWith("/") ? normalized : `/${normalized}`;
  return `${protocol}://${window.location.host}${pathPrefix}`;
}

function buildLiveFeedWsUrl(token: string): string {
  return `${buildWsBaseFromApi(API_BASE)}/ws/live-feed?token=${encodeURIComponent(token)}`;
}

function TargetIcon({ size }: { size: number }) {
  return (
    <svg
      xmlns="http://www.w3.org/2000/svg"
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      <circle cx="12" cy="12" r="10" />
      <circle cx="12" cy="12" r="6" />
      <circle cx="12" cy="12" r="2" />
    </svg>
  );
}

function MetricCard({
  icon,
  title,
  value,
  accentClass,
}: {
  icon: ReactNode;
  title: string;
  value: string;
  accentClass: string;
}) {
  return (
    <div className="glass-card rounded-2xl p-5">
      <div className="flex items-center gap-2 text-sm text-slate-300">
        {icon}
        <span>{title}</span>
      </div>
      <div className={`glow-number mt-3 text-4xl ${accentClass}`}>{value}</div>
      <div className="mt-4 flex h-8 items-end gap-1 opacity-80">
        {[28, 40, 32, 56, 48, 68, 60, 72].map((h, idx) => (
          <div key={idx} className="w-1.5 rounded-sm bg-cyan-400/60" style={{ height: `${h}%` }} />
        ))}
      </div>
    </div>
  );
}

function AuthView({
  onLoggedIn,
}: {
  onLoggedIn: (payload: LoginResponseData) => void;
}) {
  const [tab, setTab] = useState<"login" | "register">("login");
  const [busy, setBusy] = useState(false);
  const [message, setMessage] = useState("");
  const [loginUsername, setLoginUsername] = useState("");
  const [loginPassword, setLoginPassword] = useState("");
  const [registerUsername, setRegisterUsername] = useState("");
  const [registerDisplayName, setRegisterDisplayName] = useState("");
  const [registerPassword, setRegisterPassword] = useState("");
  const [registerConfirmPassword, setRegisterConfirmPassword] = useState("");

  const submitLogin = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    setBusy(true);
    setMessage("");
    try {
      const response = await axios.post<LoginResponseData>(`${API_BASE}/auth/login`, {
        username: loginUsername,
        password: loginPassword,
      });
      onLoggedIn(response.data);
    } catch (error) {
      setMessage(getErrorMessage(error, "登录失败，请稍后重试。"));
    } finally {
      setBusy(false);
    }
  };

  const submitRegister = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    setBusy(true);
    setMessage("");

    if (registerPassword !== registerConfirmPassword) {
      setBusy(false);
      setMessage("两次输入的密码不一致。");
      return;
    }

    try {
      const response = await axios.post<RegisterResponseData>(`${API_BASE}/auth/register`, {
        username: registerUsername,
        password: registerPassword,
        display_name: registerDisplayName || undefined,
      });
      setMessage(response.data.message || "注册成功，等待管理员审核。");
      setTab("login");
      setRegisterPassword("");
      setRegisterConfirmPassword("");
    } catch (error) {
      setMessage(getErrorMessage(error, "注册失败，请稍后重试。"));
    } finally {
      setBusy(false);
    }
  };

  return (
    <div className="relative min-h-screen overflow-hidden px-5 py-6 text-slate-100 lg:px-10">
      <div className="app-bg" aria-hidden="true">
        <div className="app-grid-layer" />
        <div className="app-glow-layer" />
      </div>

      <div className="relative z-10 mx-auto mt-10 w-full max-w-lg">
        <div className="glass-card rounded-2xl p-6">
          <div className="mb-6 flex items-center gap-3">
            <div className="rounded-xl bg-cyan-500/20 p-2 text-cyan-300 ring-1 ring-cyan-400/30">
              <Smartphone size={24} />
            </div>
            <div>
              <h1 className="tech-title text-2xl font-bold">抖音智能拓客指挥中心</h1>
              <p className="text-sm text-slate-300/80">受控访问</p>
            </div>
          </div>

          <div className="mb-4 flex gap-2">
            <button
              type="button"
              className={`btn-tech ${tab === "login" ? "" : "opacity-60"}`}
              onClick={() => setTab("login")}
            >
              登录
            </button>
            <button
              type="button"
              className={`btn-tech ${tab === "register" ? "" : "opacity-60"}`}
              onClick={() => setTab("register")}
            >
              注册
            </button>
          </div>

          {tab === "login" ? (
            <form onSubmit={submitLogin} className="space-y-3">
              <input
                className="w-full rounded-lg border border-white/20 bg-slate-950/60 px-3 py-2 outline-none ring-cyan-400/30 focus:ring"
                placeholder="用户名"
                value={loginUsername}
                onChange={(event) => setLoginUsername(event.target.value)}
                required
              />
              <input
                className="w-full rounded-lg border border-white/20 bg-slate-950/60 px-3 py-2 outline-none ring-cyan-400/30 focus:ring"
                placeholder="密码"
                type="password"
                value={loginPassword}
                onChange={(event) => setLoginPassword(event.target.value)}
                required
              />
              <button type="submit" className="btn-tech w-full justify-center" disabled={busy}>
                {busy ? "登录中..." : "登录指挥中心"}
              </button>
            </form>
          ) : (
            <form onSubmit={submitRegister} className="space-y-3">
              <input
                className="w-full rounded-lg border border-white/20 bg-slate-950/60 px-3 py-2 outline-none ring-cyan-400/30 focus:ring"
                placeholder="用户名（字母数字 . _ -）"
                value={registerUsername}
                onChange={(event) => setRegisterUsername(event.target.value)}
                required
              />
              <input
                className="w-full rounded-lg border border-white/20 bg-slate-950/60 px-3 py-2 outline-none ring-cyan-400/30 focus:ring"
                placeholder="显示名称（可选）"
                value={registerDisplayName}
                onChange={(event) => setRegisterDisplayName(event.target.value)}
              />
              <input
                className="w-full rounded-lg border border-white/20 bg-slate-950/60 px-3 py-2 outline-none ring-cyan-400/30 focus:ring"
                placeholder="密码（至少8位）"
                type="password"
                value={registerPassword}
                onChange={(event) => setRegisterPassword(event.target.value)}
                required
              />
              <input
                className="w-full rounded-lg border border-white/20 bg-slate-950/60 px-3 py-2 outline-none ring-cyan-400/30 focus:ring"
                placeholder="确认密码"
                type="password"
                value={registerConfirmPassword}
                onChange={(event) => setRegisterConfirmPassword(event.target.value)}
                required
              />
              <button type="submit" className="btn-tech w-full justify-center" disabled={busy}>
                {busy ? "提交中..." : "提交注册申请"}
              </button>
            </form>
          )}

          {message && (
            <div className="mt-4 rounded-lg border border-cyan-400/30 bg-cyan-400/10 px-3 py-2 text-sm text-cyan-100">
              {message}
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

function PendingView({
  user,
  onLogout,
}: {
  user: AuthUser;
  onLogout: () => void;
}) {
  const rejected = user.status === "rejected";
  return (
    <div className="relative min-h-screen overflow-hidden px-5 py-6 text-slate-100 lg:px-10">
      <div className="app-bg" aria-hidden="true">
        <div className="app-grid-layer" />
        <div className="app-glow-layer" />
      </div>
      <div className="relative z-10 mx-auto mt-16 w-full max-w-xl">
        <div className="glass-card rounded-2xl p-6">
          <h2 className="tech-title mb-3 text-2xl font-bold">{rejected ? "账号审核未通过" : "账号等待审核"}</h2>
          <p className="mb-4 text-slate-300">
            当前用户：{user.display_name}（{user.username}） / {getRoleLabel(user.role)}
          </p>
          <div className="rounded-lg border border-white/15 bg-slate-900/60 p-4 text-sm text-slate-200">
            {rejected
              ? "管理员已拒绝当前账号访问。如需重新开通，请联系系统所有者。"
              : "你的注册申请已提交，待管理员审核通过后即可进入指挥中心。"}
          </div>
          <button type="button" className="btn-tech mt-5" onClick={onLogout}>
            退出登录
          </button>
        </div>
      </div>
    </div>
  );
}

function AdminUserPanel({
  token,
  isOwner,
  onAuthExpired,
}: {
  token: string;
  isOwner: boolean;
  onAuthExpired: () => void;
}) {
  const fetchUsers = useCallback(
    async (url: string) => {
      return authedGet<AuthUser[]>(url, token);
    },
    [token]
  );

  const {
    data: users,
    mutate,
    isLoading,
  } = useSWR<AuthUser[]>(`${API_BASE}/admin/users`, fetchUsers, {
    refreshInterval: 15000,
    revalidateOnFocus: false,
    onError: (error) => {
      if (isUnauthorized(error)) onAuthExpired();
    },
  });

  const [busyUserId, setBusyUserId] = useState<string | null>(null);
  const [message, setMessage] = useState("");

  const callAdminAction = async (url: string, body?: unknown) => {
    await axios.post(url, body, { headers: authHeaders(token) });
    await mutate();
  };

  const handleApprove = async (userId: string) => {
    setBusyUserId(userId);
    setMessage("");
    try {
      await callAdminAction(`${API_BASE}/admin/users/${encodeURIComponent(userId)}/approve`);
      setMessage("审核通过成功。");
    } catch (error) {
      if (isUnauthorized(error)) onAuthExpired();
      setMessage(getErrorMessage(error, "审核通过失败。"));
    } finally {
      setBusyUserId(null);
    }
  };

  const handleReject = async (userId: string) => {
    setBusyUserId(userId);
    setMessage("");
    try {
      await callAdminAction(`${API_BASE}/admin/users/${encodeURIComponent(userId)}/reject`);
      setMessage("拒绝操作成功。");
    } catch (error) {
      if (isUnauthorized(error)) onAuthExpired();
      setMessage(getErrorMessage(error, "拒绝操作失败。"));
    } finally {
      setBusyUserId(null);
    }
  };

  const handleRoleChange = async (userId: string, role: "admin" | "user") => {
    setBusyUserId(userId);
    setMessage("");
    try {
      await callAdminAction(`${API_BASE}/admin/users/${encodeURIComponent(userId)}/role`, { role });
      setMessage("角色更新成功。");
    } catch (error) {
      if (isUnauthorized(error)) onAuthExpired();
      setMessage(getErrorMessage(error, "角色更新失败。"));
    } finally {
      setBusyUserId(null);
    }
  };

  return (
    <div className="glass-card rounded-2xl p-4">
      <div className="mb-3 flex items-center justify-between">
        <h2 className="flex items-center gap-2 text-lg font-semibold">
          <Users size={18} className="text-cyan-300" />
          用户审核与权限管理
        </h2>
        <button type="button" className="btn-tech" onClick={() => void mutate()}>
          <RefreshCw size={15} />
          刷新用户
        </button>
      </div>

      {message && (
        <div className="mb-3 rounded-lg border border-cyan-300/30 bg-cyan-300/10 px-3 py-2 text-sm text-cyan-100">
          {message}
        </div>
      )}

      <div className="table-wrap">
        <table className="w-full text-left text-sm">
          <thead>
            <tr>
              <th>用户</th>
              <th>角色</th>
              <th>状态</th>
              <th>注册时间</th>
              <th>最后登录</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            {users?.map((user) => {
              const isBusy = busyUserId === user.id;
              const canEditRole = isOwner && user.role !== "owner";
              return (
                <tr key={user.id}>
                  <td>
                    <div className="font-medium text-slate-100">{user.display_name}</div>
                    <div className="text-xs text-slate-400">@{user.username}</div>
                  </td>
                  <td>
                    {canEditRole ? (
                      <select
                        className="rounded border border-white/20 bg-slate-900/70 px-2 py-1 text-xs"
                        value={user.role}
                        disabled={isBusy}
                        onChange={(event) =>
                          void handleRoleChange(user.id, event.target.value as "admin" | "user")
                        }
                      >
                        <option value="user">普通用户</option>
                        <option value="admin">管理员</option>
                      </select>
                    ) : (
                      <span className="text-slate-200">{getRoleLabel(user.role)}</span>
                    )}
                  </td>
                  <td>
                    <span
                      className={`rounded-full px-2 py-1 text-xs ${
                        user.status === "approved"
                          ? "bg-emerald-400/20 text-emerald-200"
                          : user.status === "pending"
                            ? "bg-amber-400/20 text-amber-200"
                            : "bg-rose-400/20 text-rose-200"
                      }`}
                    >
                      {getStatusLabel(user.status)}
                    </span>
                  </td>
                  <td className="text-slate-300">{user.created_at || "-"}</td>
                  <td className="text-slate-300">{user.last_login_at || "-"}</td>
                  <td>
                    <div className="flex flex-wrap gap-2">
                      <button
                        type="button"
                        className="btn-tech"
                        disabled={isBusy || user.role === "owner"}
                        onClick={() => void handleApprove(user.id)}
                      >
                        <UserCheck size={14} />
                        通过
                      </button>
                      <button
                        type="button"
                        className="btn-tech"
                        disabled={isBusy || user.role === "owner"}
                        onClick={() => void handleReject(user.id)}
                      >
                        <UserX size={14} />
                        拒绝
                      </button>
                    </div>
                  </td>
                </tr>
              );
            })}
            {!users?.length && !isLoading && (
              <tr>
                <td colSpan={6} className="py-12 text-center text-slate-400">
                  暂无用户数据。
                </td>
              </tr>
            )}
            {isLoading && (
              <tr>
                <td colSpan={6} className="py-12 text-center text-slate-400">
                  正在加载用户数据...
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function DashboardView({
  token,
  onAuthExpired,
}: {
  token: string;
  onAuthExpired: () => void;
}) {
  const fetchStatus = useCallback(
    async (url: string) => authedGet<StatusData>(url, token),
    [token]
  );
  const { data: status, mutate: mutateStatus } = useSWR<StatusData>(`${API_BASE}/status`, fetchStatus, {
    refreshInterval: (latest) => (latest?.device_connected ? 1000 : 5000),
    revalidateOnFocus: false,
    onError: (error) => {
      if (isUnauthorized(error)) onAuthExpired();
    },
  });

  const deviceConnected = Boolean(status?.device_connected);
  const normalizedState = normalizeState(status?.state);
  const aiService = status?.ai_service;
  const aiReady = Boolean(aiService?.ready);
  const latestSignal = status?.latest_agent_signal;
  const [wsImageDataUrl, setWsImageDataUrl] = useState<string | null>(null);
  const [wsConnected, setWsConnected] = useState(false);
  const [wsRetrySeed, setWsRetrySeed] = useState(0);
  const [wsMessage, setWsMessage] = useState("连接中...");
  const [wsLastFrameAtMs, setWsLastFrameAtMs] = useState<number>(0);
  const [wsAutoRetryPaused, setWsAutoRetryPaused] = useState(false);
  const [fallbackFrameSeen, setFallbackFrameSeen] = useState(false);
  const [controlBusy, setControlBusy] = useState(false);
  const [startMessage, setStartMessage] = useState("");
  const wsRef = useRef<WebSocket | null>(null);
  const wsFailureCountRef = useRef(0);
  const wsDisabledUntilRef = useRef(0);

  const fetchLeads = useCallback(
    async (url: string) => authedGet<LeadData[]>(url, token),
    [token]
  );
  const { data: leads, mutate: mutateLeads } = useSWR<LeadData[]>(`${API_BASE}/leads`, fetchLeads, {
    refreshInterval: 3000,
    revalidateOnFocus: false,
    onError: (error) => {
      if (isUnauthorized(error)) onAuthExpired();
    },
  });
  const lastProcessedCountRef = useRef<number>(-1);
  useEffect(() => {
    const processed = status?.processed_count;
    if (typeof processed !== "number") return;
    if (lastProcessedCountRef.current >= 0 && processed !== lastProcessedCountRef.current) {
      void mutateLeads();
    }
    lastProcessedCountRef.current = processed;
  }, [status?.processed_count, mutateLeads]);

  const [screenshotTimestamp, setScreenshotTimestamp] = useState(Date.now());
  const [feedError, setFeedError] = useState(false);

  useEffect(() => {
    const nowMs = Date.now();
    const serverLastFrameAt = status?.live_feed_last_frame_at_ms || 0;
    const effectiveLastFrameAt = Math.max(wsLastFrameAtMs, serverLastFrameAt);
    const wsFrameHealthyNow =
      Boolean(wsImageDataUrl) &&
      (wsConnected || (effectiveLastFrameAt > 0 && nowMs - effectiveLastFrameAt < WS_FRAME_HEALTHY_WINDOW_MS));

    if (wsFrameHealthyNow || !deviceConnected) return;
    const intervalMs = 2500;
    setScreenshotTimestamp(Date.now());
    const interval = setInterval(() => setScreenshotTimestamp(Date.now()), intervalMs);
    return () => clearInterval(interval);
  }, [deviceConnected, wsImageDataUrl, wsConnected, wsLastFrameAtMs, status?.live_feed_last_frame_at_ms]);

  useEffect(() => {
    if (!deviceConnected) setFeedError(false);
  }, [deviceConnected]);

  useEffect(() => {
    let reconnectTimer: ReturnType<typeof setTimeout> | null = null;
    let pingTimer: ReturnType<typeof setInterval> | null = null;
    let active = true;

    setWsConnected(false);
    setWsMessage("连接中...");

    const nowMs = Date.now();
    if (nowMs < wsDisabledUntilRef.current) {
      setWsAutoRetryPaused(true);
      const waitMs = wsDisabledUntilRef.current - nowMs;
      setWsMessage(`WS不可用，已切换截图模式（${Math.ceil(waitMs / 1000)}s后重试）`);
      reconnectTimer = setTimeout(() => setWsRetrySeed((v) => v + 1), waitMs);
      return () => {
        active = false;
        if (reconnectTimer) clearTimeout(reconnectTimer);
        if (pingTimer) clearInterval(pingTimer);
      };
    }

    const wsUrl = buildLiveFeedWsUrl(token);
    const ws = new WebSocket(wsUrl);
    wsRef.current = ws;

    ws.onopen = () => {
      if (!active) return;
      setWsConnected(true);
      setWsMessage("已连接");
      setWsAutoRetryPaused(false);
      wsFailureCountRef.current = 0;
      wsDisabledUntilRef.current = 0;
      pingTimer = setInterval(() => {
        try {
          if (ws.readyState === WebSocket.OPEN) ws.send("ping");
        } catch {
          // ignore keepalive send failure and wait for close event
        }
      }, 20000);
    };

    ws.onmessage = (event) => {
      if (!active) return;
      try {
        const payload = JSON.parse(String(event.data));
        if (payload?.type === "frame" && typeof payload?.image_base64 === "string") {
          setWsImageDataUrl(`data:image/jpeg;base64,${payload.image_base64}`);
          if (typeof payload?.ts === "number") setWsLastFrameAtMs(payload.ts);
          setFeedError(false);
        } else if (payload?.type === "meta") {
          setWsMessage("已连接");
          if (typeof payload?.last_frame_at_ms === "number") {
            setWsLastFrameAtMs(payload.last_frame_at_ms);
          }
        }
      } catch {
        // ignore non-JSON message
      }
    };

    ws.onerror = () => {
      if (!active) return;
      setWsMessage("连接异常");
    };

    ws.onclose = (event) => {
      if (!active) return;
      setWsConnected(false);

      if (event.code === 4401 || event.code === 4403) {
        onAuthExpired();
        return;
      }

      const nextFailures = wsFailureCountRef.current + 1;
      wsFailureCountRef.current = nextFailures;

      if (nextFailures >= WS_DISABLE_AFTER_FAILS) {
        wsDisabledUntilRef.current = Date.now() + WS_DISABLE_COOLDOWN_MS;
        setWsAutoRetryPaused(true);
        setWsMessage("WS通道异常，已切换截图模式");
        reconnectTimer = setTimeout(() => setWsRetrySeed((v) => v + 1), WS_DISABLE_COOLDOWN_MS);
        return;
      }

      const backoffMs = Math.min(WS_RETRY_BASE_MS * Math.pow(2, nextFailures - 1), WS_RETRY_MAX_MS);
      setWsMessage(event.reason ? `${event.reason}，${Math.ceil(backoffMs / 1000)}s后重连` : `连接中断，${Math.ceil(backoffMs / 1000)}s后重连`);
      reconnectTimer = setTimeout(() => setWsRetrySeed((v) => v + 1), backoffMs);
    };

    return () => {
      active = false;
      if (reconnectTimer) clearTimeout(reconnectTimer);
      if (pingTimer) clearInterval(pingTimer);
      try {
        ws.close();
      } catch {
        // ignore close failure
      }
      if (wsRef.current === ws) wsRef.current = null;
    };
  }, [token, onAuthExpired, wsRetrySeed]);
  const conversionRate = status?.processed_count
    ? ((leads?.length || 0) / status.processed_count) * 100
    : 0;
  const serverLastFrameAt = status?.live_feed_last_frame_at_ms || 0;
  const effectiveLastFrameAt = Math.max(wsLastFrameAtMs, serverLastFrameAt);
  const frameLagMs = effectiveLastFrameAt > 0 ? Date.now() - effectiveLastFrameAt : -1;
  const wsFrameHealthy = frameLagMs >= 0 && frameLagMs < WS_FRAME_HEALTHY_WINDOW_MS;
  const useWsFrame = Boolean(wsImageDataUrl) && (wsConnected || wsFrameHealthy);
  const liveFeedAvailable =
    Boolean(wsImageDataUrl) || fallbackFrameSeen || Boolean(status?.session_id) || deviceConnected || wsConnected || wsFrameHealthy;
  const latestSignalAtMs = latestSignal?.timestamp_ms || 0;
  const signalLagMs = latestSignalAtMs > 0 ? Date.now() - latestSignalAtMs : -1;
  const signalFresh = signalLagMs >= 0 && signalLagMs < SIGNAL_FRESH_WINDOW_MS;
  const runEnabled = Boolean(status?.run_enabled);
  const awaitingStart = Boolean(status?.awaiting_start);
  const mobileConnectionText = deviceConnected
    ? status?.session_id
      ? "移动端已连接并开始推图"
      : "移动端已连接，等待首帧"
    : "移动端未连接";
  const centerConnectionText = wsConnected || wsFrameHealthy
    ? "指挥中心实时通道已连接"
    : wsAutoRetryPaused
      ? "指挥中心已切换截图模式"
      : "指挥中心实时通道连接中";
  const liveFeedSrc = useWsFrame
    ? (wsImageDataUrl || undefined)
    : `${API_BASE}/screenshot?t=${screenshotTimestamp}&token=${encodeURIComponent(token)}`;

  const handleRetryWs = () => {
    wsFailureCountRef.current = 0;
    wsDisabledUntilRef.current = 0;
    setWsAutoRetryPaused(false);
    setWsMessage("连接中...");
    setWsRetrySeed((v) => v + 1);
  };

  const handleStartTask = async () => {
    setControlBusy(true);
    setStartMessage("");
    try {
      await authedPost(`${API_BASE}/control/start`, token);
      setStartMessage("任务已启动，开始扫描用户列表。");
      await mutateStatus();
    } catch (error) {
      if (isUnauthorized(error)) {
        onAuthExpired();
        return;
      }
      setStartMessage(getErrorMessage(error, "启动任务失败。"));
    } finally {
      setControlBusy(false);
    }
  };

  const handleStopTask = async () => {
    setControlBusy(true);
    setStartMessage("");
    try {
      await authedPost(`${API_BASE}/control/stop`, token);
      setStartMessage("任务已停止。");
      await mutateStatus();
    } catch (error) {
      if (isUnauthorized(error)) {
        onAuthExpired();
        return;
      }
      setStartMessage(getErrorMessage(error, "停止任务失败。"));
    } finally {
      setControlBusy(false);
    }
  };

  const downloadCSV = () => {
    if (!leads) return;
    const headers = ["用户名", "抖音号", "联系方式", "简介", "判定依据", "页面类型", "是否目标客户", "时间"];
    const rows = leads.map((lead) => {
      const d = lead.data || {};
      return [
        d.nickname || d.douyin_id || "未知",
        d.douyin_id || "未知",
        d.contact_info || "无",
        `"${(d.bio || "").replace(/"/g, "\"\"")}"`,
        `"${(d.reasoning || "").replace(/"/g, "\"\"")}"`,
        getScreenTypeLabel(d.screen_type),
        d.is_target_customer ? "是" : "否",
        lead.timestamp || "",
      ].join(",");
    });
    const csvContent = `data:text/csv;charset=utf-8,${headers.join(",")}\n${rows.join("\n")}`;
    const encodedUri = encodeURI(csvContent);
    const link = document.createElement("a");
    link.setAttribute("href", encodedUri);
    link.setAttribute("download", "线索导出.csv");
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  };

  return (
    <div className="grid grid-cols-1 gap-6 xl:grid-cols-3">
      <section className="xl:col-span-1">
        <div className="glass-card h-full rounded-2xl p-4">
          <div className="mb-3 flex items-center justify-between text-sm">
            <span className="inline-flex items-center gap-2 text-cyan-200">
              <span className="pulse-dot" />
              实时画面
            </span>
            <div className="flex items-center gap-2">
              <span className={`status-chip ${wsConnected && wsFrameHealthy ? "status-online" : "status-offline"}`}>
                {wsConnected && wsFrameHealthy ? <Wifi size={13} /> : <WifiOff size={13} />}
                {wsConnected && wsFrameHealthy ? "WS流正常" : "WS流不稳定"}
              </span>
              <span className="text-slate-300">
                {status?.last_device_seen ? `最后在线 ${status.last_device_seen}` : "等待连接"}
              </span>
            </div>
          </div>
          {startMessage && (
            <div className="mb-3 rounded-lg border border-cyan-300/30 bg-cyan-400/10 px-3 py-2 text-xs text-cyan-100">
              {startMessage}
            </div>
          )}
          <div
            className={`mb-3 rounded-lg border px-3 py-2 text-xs ${
              aiReady
                ? "border-emerald-300/40 bg-emerald-400/10 text-emerald-200"
                : "border-rose-300/40 bg-rose-400/10 text-rose-200"
            }`}
          >
            AI服务：{aiReady ? "可用" : "不可用"} | {aiService?.model ? `${aiService.model} | ` : ""}
            {aiService?.message || "暂无检测信息"}
          </div>
          <div className="mb-3 grid grid-cols-1 gap-2 text-xs md:grid-cols-2">
            <div
              className={`rounded-lg border px-3 py-2 ${
                deviceConnected ? "border-emerald-300/40 bg-emerald-400/10 text-emerald-200" : "border-rose-300/40 bg-rose-400/10 text-rose-200"
              }`}
            >
              {mobileConnectionText}
            </div>
            <div
              className={`rounded-lg border px-3 py-2 ${
                wsConnected || wsFrameHealthy
                  ? "border-emerald-300/40 bg-emerald-400/10 text-emerald-200"
                  : "border-amber-300/40 bg-amber-400/10 text-amber-200"
              }`}
            >
              {centerConnectionText}
            </div>
          </div>

          <div className="relative h-[520px] overflow-hidden rounded-xl border border-white/10 bg-black/55">
            {liveFeedAvailable ? (
              <>
                <img
                  src={liveFeedSrc}
                  alt="实时执行画面"
                  className="h-full w-full object-contain"
                  onError={() => {
                    setFeedError(true);
                    if (!useWsFrame) setFallbackFrameSeen(false);
                  }}
                  onLoad={() => {
                    setFeedError(false);
                    if (!useWsFrame) setFallbackFrameSeen(true);
                  }}
                />
                {feedError && (
                  <div className="absolute inset-0 flex items-center justify-center bg-black/60 text-sm text-slate-300">
                    {wsAutoRetryPaused ? "实时通道故障，截图模式运行中..." : "正在等待截图流..."}
                  </div>
                )}
              </>
            ) : (
              <div className="absolute inset-0 flex flex-col items-center justify-center gap-4 text-slate-300">
                <div className="radar-ring" />
                <p>未检测到真机连接，实时画面已暂停。</p>
              </div>
            )}

            <div className="absolute bottom-3 left-3 right-3 rounded-lg border border-cyan-300/20 bg-slate-950/70 p-3 text-xs backdrop-blur">
              <div className="mb-2 flex items-center gap-2 text-cyan-200">
                <Bot size={14} />
                AI 实时识别
              </div>
              {latestSignal?.action && signalFresh ? (
                <div className="space-y-1 text-slate-200/90">
                  <p>动作：{latestSignal.action}</p>
                  <p className="truncate">详情：{latestSignal.details || "-"}</p>
                  <p className="truncate">
                    页面：{latestSignal.package_name || "-"} / {latestSignal.activity_name || "-"}
                  </p>
                </div>
              ) : (
                <p className="text-slate-400">
                  {latestSignal?.action ? "动作状态已过期，等待新一帧..." : "等待实时动作..."}
                </p>
              )}
            </div>
          </div>

          <div className="mt-3 grid grid-cols-2 gap-2 text-xs text-slate-300">
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              关键词：{status?.current_keyword && status.current_keyword !== "None" ? status.current_keyword : "未设置"}
            </div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">队列长度：{status?.queue_length || 0}</div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">后端模式：{getAgentModeLabel(status?.agent_mode)}</div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">状态：{getStateLabel(normalizedState)}</div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              AI网络：{aiService?.network_ok ? "正常" : "异常"}
            </div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              AI检测：{aiService?.checked_at || "-"}
            </div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              任务状态：{runEnabled ? "运行中" : "等待开始"}
            </div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              会话ID：{status?.session_id || "-"}
            </div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              推流状态：{wsConnected ? "WebSocket" : "截图兜底"}（{wsMessage} / 延迟{frameLagMs >= 0 ? `${Math.round(frameLagMs / 100) / 10}s` : "-"}）
            </div>
            <div className="rounded-lg border border-white/10 bg-white/5 p-2">
              观看端：{status?.live_feed_ws_clients ?? 0}
            </div>
          </div>
        </div>
      </section>

      <section className="xl:col-span-2 flex flex-col gap-6">
        <div className="grid grid-cols-1 gap-4 md:grid-cols-3">
          <MetricCard
            icon={<Users size={18} className="text-cyan-300" />}
            title="累计扫描"
            value={String(status?.processed_count || 0)}
            accentClass="text-cyan-300"
          />
          <MetricCard
            icon={<TargetIcon size={18} />}
            title="命中线索"
            value={String(leads?.length || 0)}
            accentClass="text-emerald-300"
          />
          <MetricCard
            icon={<ShieldCheck size={18} className="text-sky-300" />}
            title="转化率"
            value={`${conversionRate.toFixed(1)}%`}
            accentClass="text-sky-300"
          />
        </div>

        <div className="glass-card flex-1 rounded-2xl p-4">
          <div className="mb-3 flex items-center justify-between">
            <h2 className="flex items-center gap-2 text-lg font-semibold">
              <Terminal size={18} className="text-cyan-300" />
              已采集线索
            </h2>
            <div className="flex gap-2">
              {wsAutoRetryPaused && (
                <button type="button" onClick={handleRetryWs} className="btn-tech">
                  <RefreshCw size={15} />
                  重试实时通道
                </button>
              )}
              <button
                type="button"
                onClick={() => void handleStopTask()}
                className="btn-tech"
                disabled={controlBusy || !runEnabled}
              >
                {controlBusy && runEnabled ? "停止中..." : "一键停止"}
              </button>
              <button
                type="button"
                onClick={() => void handleStartTask()}
                className="btn-tech"
                disabled={controlBusy || !deviceConnected || runEnabled}
              >
                {controlBusy && !runEnabled ? "启动中..." : runEnabled ? "任务运行中" : "一键开始"}
              </button>
              <button type="button" onClick={() => void mutateStatus()} className="btn-tech">
                <RefreshCw size={15} />
                刷新状态
              </button>
              <button type="button" onClick={downloadCSV} className="btn-tech">
                <Download size={15} />
                导出 CSV
              </button>
            </div>
          </div>
          {awaitingStart && deviceConnected && (
            <div className="mb-3 rounded-lg border border-amber-300/40 bg-amber-400/10 px-3 py-2 text-xs text-amber-200">
              真机已连接，等待你点击“一键开始”后才会执行用户列表自动化。
            </div>
          )}

          <div className="table-wrap">
            <table className="w-full text-left">
              <thead>
                <tr>
                  <th>用户</th>
                  <th>联系方式</th>
                  <th>简介摘要</th>
                  <th>时间</th>
                </tr>
              </thead>
              <tbody>
                {leads?.map((lead, idx) => {
                  const nickname = lead.data.nickname || lead.data.douyin_id || "未知用户";
                  const avatar = nickname.slice(0, 1).toUpperCase();
                  return (
                    <tr key={lead.id || `${lead.timestamp}-${idx}`}>
                      <td>
                        <div className="flex items-center gap-3">
                          <div className="avatar-chip">{avatar}</div>
                          <div>
                            <div className="font-medium text-slate-100">{nickname}</div>
                            <div className="text-xs text-slate-400">
                              {lead.data.douyin_id
                                ? `@${lead.data.douyin_id}`
                                : getScreenTypeLabel(lead.data.screen_type)}
                            </div>
                          </div>
                        </div>
                      </td>
                      <td>
                        {lead.data.contact_info ? (
                          <span className="contact-pill">{lead.data.contact_info}</span>
                        ) : (
                          <span className="text-slate-500">-</span>
                        )}
                      </td>
                      <td className="max-w-[280px] truncate text-slate-300" title={lead.data.bio || lead.data.reasoning || ""}>
                        {lead.data.bio || lead.data.reasoning || "-"}
                      </td>
                      <td className="text-xs text-slate-400">{lead.timestamp?.split(" ")[1] || "-"}</td>
                    </tr>
                  );
                })}
                {!leads?.length && (
                  <tr>
                    <td colSpan={4} className="py-16 text-center text-slate-400">
                      暂无线索数据，请先启动 Agent。
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
      </section>
    </div>
  );
}

function App() {
  const [token, setToken] = useState<string | null>(() => localStorage.getItem(TOKEN_STORAGE_KEY));
  const [user, setUser] = useState<AuthUser | null>(null);
  const [loadingUser, setLoadingUser] = useState<boolean>(Boolean(token));
  const [view, setView] = useState<"dashboard" | "admin">("dashboard");

  const clearSession = useCallback(() => {
    localStorage.removeItem(TOKEN_STORAGE_KEY);
    setToken(null);
    setUser(null);
    setView("dashboard");
  }, []);

  const onLoggedIn = useCallback((payload: LoginResponseData) => {
    localStorage.setItem(TOKEN_STORAGE_KEY, payload.access_token);
    setToken(payload.access_token);
    setUser(payload.user);
    setView("dashboard");
  }, []);

  const refreshMe = useCallback(async () => {
    if (!token) {
      setUser(null);
      setLoadingUser(false);
      return;
    }
    setLoadingUser(true);
    try {
      const me = await authedGet<AuthUser>(`${API_BASE}/auth/me`, token);
      setUser(me);
    } catch (error) {
      clearSession();
      console.error(error);
    } finally {
      setLoadingUser(false);
    }
  }, [token, clearSession]);

  useEffect(() => {
    void refreshMe();
  }, [refreshMe]);

  if (!token || !user) {
    return <AuthView onLoggedIn={onLoggedIn} />;
  }

  if (loadingUser) {
    return (
      <div className="relative min-h-screen overflow-hidden px-5 py-6 text-slate-100 lg:px-10">
        <div className="app-bg" aria-hidden="true">
          <div className="app-grid-layer" />
          <div className="app-glow-layer" />
        </div>
        <div className="relative z-10 mx-auto mt-20 w-full max-w-xl">
          <div className="glass-card rounded-2xl p-6 text-center text-slate-200">正在验证登录状态...</div>
        </div>
      </div>
    );
  }

  if (user.status !== "approved") {
    return <PendingView user={user} onLogout={clearSession} />;
  }

  const canManageUsers = user.role === "owner" || user.role === "admin";

  return (
    <div className="relative min-h-screen overflow-hidden px-5 py-6 text-slate-100 lg:px-10">
      <div className="app-bg" aria-hidden="true">
        <div className="app-grid-layer" />
        <div className="app-glow-layer" />
      </div>

      <div className="relative z-10">
        <header className="glass-card mb-6 rounded-2xl p-5">
          <div className="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
            <div className="flex items-center gap-3">
              <div className="rounded-xl bg-cyan-500/20 p-2 text-cyan-300 ring-1 ring-cyan-400/30">
                <Smartphone size={24} />
              </div>
              <div>
                <h1 className="tech-title text-2xl font-bold md:text-3xl">抖音智能拓客指挥中心</h1>
                <p className="text-sm text-slate-300/80">
                  当前用户：{user.display_name} / {getRoleLabel(user.role)}
                </p>
              </div>
            </div>

            <div className="flex flex-wrap items-center gap-2">
              <span className="status-chip status-online">
                <CheckCircle2 size={14} />
                已登录
              </span>
              <button
                type="button"
                className={`btn-tech ${view === "dashboard" ? "" : "opacity-70"}`}
                onClick={() => setView("dashboard")}
              >
                <Activity size={14} />
                指挥面板
              </button>
              {canManageUsers && (
                <button
                  type="button"
                  className={`btn-tech ${view === "admin" ? "" : "opacity-70"}`}
                  onClick={() => setView("admin")}
                >
                  <Users size={14} />
                  用户管理
                </button>
              )}
              <button type="button" className="btn-tech" onClick={clearSession}>
                退出登录
              </button>
            </div>
          </div>

          <div className="mt-3 flex flex-wrap items-center gap-2 text-sm">
            <span className="status-chip status-running">
              <Wifi size={14} />
              业务接口已受保护
            </span>
            <span className="status-chip status-idle">
              <WifiOff size={14} />
              未授权访问将被拦截
            </span>
          </div>
        </header>

        {view === "admin" && canManageUsers ? (
          <AdminUserPanel token={token} isOwner={user.role === "owner"} onAuthExpired={clearSession} />
        ) : (
          <DashboardView token={token} onAuthExpired={clearSession} />
        )}
      </div>
    </div>
  );
}

export default App;
