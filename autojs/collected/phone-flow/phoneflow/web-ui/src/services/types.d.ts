/**
 * API 类型定义（27-接口规范方案）
 * 后端返回 envelope {code, message, data}；request 拦截器已解包 → 页面 request<T> 直接得 data。
 * 下列类型均表示「data」的结构（无 ok/error 包装）。
 */
export namespace API {
  export interface DeviceLock {
    locked: boolean;
    gate_id?: string;
    owner_id?: string;
    task_name?: string;
    expires_at?: string;
  }

  export interface Device {
    id: string;
    device_id: string;
    name: string;
    state: string;
    online: boolean;
    lock?: DeviceLock;
  }

  export type Devices = Device[];

  export interface App {
    app_id: string;
    l1_name: string;
    l2_package: string;
    explore_status: string;
  }

  export interface AppsData {
    apps: App[];
  }

  export interface Fun {
    fun_id: number | string;
    l1_name: string;
    fun_type: string;
    action: string;
    target_page: string;
    test_status: string;
  }

  export interface Page {
    page_id: string;
    l1_name: string;
    description: string;
    verified: string;
    funs: Fun[];
  }

  export interface Popup {
    popup_id: number;
    name: string;
    scope_type: string;
    trigger_fun_id: string;
    description: string;
  }

  export interface MetaTree {
    app: App;
    pages: Page[];
    popups: Popup[];
    app_funs: Fun[];
  }

  export interface SessionData {
    session_id: string;
  }

  export interface LockData {
    gate_id?: string;
  }

  export interface UnlockData {
    unlocked: boolean;
  }

  export interface SubmitTaskData {
    task_id: number;
    session_id: string;
  }

  export interface TaskEvent {
    event: string;
    ts: string;
    data: Record<string, any>;
  }

  export interface Milestone {
    id: number;
    mission_id: number;
    step_index: number;
    type: string;
    description: string;
    target_page: string;
    status: string;
    unit?: string;
    result?: string;
    reason?: string;
    needed_page?: string;
    deposit?: string;
  }

  export interface TaskState {
    task_id: number;
    session_id: string;
    params: { mode: string; device_id: string; app_id: string; goal: string };
    status: string;
    events: TaskEvent[];
    report: Record<string, any>;
    error: string;
    created_at: string;
    finished_at: string;
    milestones: Milestone[];
  }

  export interface TaskItem {
    task_id: number;
    session_id: string;
    mode: string;
    device_id: string;
    app_id: string;
    goal: string;
    status: string;
    report: Record<string, any>;
    error: string;
    created_at: string;
    updated_at: string;
  }

  export interface TaskListData {
    tasks: TaskItem[];
  }

  export interface ProfileData {
    profile: string;
  }

  export interface WsConfigData {
    url: string;
    token: string;
  }

  export interface ForceUnlockData {
    released?: number;
  }

  export interface WsEnvelope {
    type: string;
    task_id: number;
    event: string;
    ts: string;
    data: Record<string, any>;
  }

  /** 对话入口回复（意图路由分流） */
  export interface ChatReply {
    type: 'text' | 'task';
    content?: string;
    task_id?: number;
    goal?: string;
    session_id?: string;
  }

  /** 权限系统（2026-08-30）：登录 / 用户管理 */
  export interface AuthUser {
    user_id: number;
    username: string;
  }

  export interface UserItem {
    id: number;
    username: string;
    created_at: string;
    updated_at: string;
  }

  export interface UserListData {
    users: UserItem[];
  }
}
