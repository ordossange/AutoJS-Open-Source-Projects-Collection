export interface LogEntry {
    level: 'info' | 'error';
    message: string;
    time: number;
}

/** 持久化任务配置 */
export interface PersistentOptions {
    reinjectOn: 'reload' | 'navigation' | 'all';
    maxReinjects: number;
    reinjectDelay: number;
    totalTimeout?: number;
    urlPattern?: string;
}

/**
 * 导航前预注入的单条 Cookie 描述。
 * 由 injectCookies() 转换为 chrome.cookies.set() 参数，url 从 TabCreateOptions.url 注入。
 */
export interface CookieToSet {
    /** Cookie 名称（必填） */
    name: string;
    /** Cookie 值（必填） */
    value: string;
    /** 作用域，缺省由 chrome.cookies.set 从 url 推断（顶级域） */
    domain?: string;
    /** 路径，缺省 "/" */
    path?: string;
    /** 是否仅 HTTPS 传输，缺省由 url 协议推断（https: → true） */
    secure?: boolean;
    /** 是否禁止 JS 读取，缺省 false */
    httpOnly?: boolean;
    /** SameSite 属性，缺省 chrome 默认（unspecified） */
    sameSite?: 'no_restriction' | 'lax' | 'strict' | 'unspecified';
    /** 过期时间（Unix 秒），缺省 Session Cookie（随浏览器关闭失效） */
    expirationDate?: number;
}

/** tabId=0 时新建标签页/窗口的选项（透传给 browser.tabs.create / browser.windows.create） */
export interface TabCreateOptions {
    url?: string;
    active?: boolean;
    newWindow?: boolean;
    windowId?: number;
    index?: number;
    pinned?: boolean;
    /**
     * @deprecated 由任务脚本侧 try/finally + tabClose(undefined, delayMs) 取代，本字段现为 no-op。
     * 保留仅为协议向后兼容（旧调用端仍可传入，扩展端忽略）。
     * 见 control2/WIKI-TabAutoClose-ScriptSide-Design.md。
     */
    autoClose?: boolean;
    /** 等待标签页加载完成的超时毫秒数（仅对非 about:blank URL 有效），默认 30000。*/
    loadTimeout?: number;
    /**
     * 导航前预注入的 Cookie 列表（tabId=0 时生效）。
     * Cookie 在首次 HTTP 请求前写入全局 Cookie Store，使页面直接以登录态加载。
     * 严格模式：任意 Cookie 注入失败即中止任务（不创建标签页）。
     */
    cookies?: CookieToSet[];
}

/**
 * 服务器下发的任务消息 data 字段。
 * `taskScript` 非空时优先使用（与注册表无关）；否则必须提供已注册的 `taskType`。
 */
export interface TaskPayload {
    taskId: string;
    tabId: number;
    tabOptions?: TabCreateOptions;
    /** 内联脚本；若存在且非空字符串，忽略 taskType */
    taskScript?: string;
    /** 注册表中的脚本类型（taskScript 缺省或为空时必填） */
    taskType?: string;
    /** 可选：与注册表 contentHash 不一致则拒绝执行 */
    expectedContentHash?: string;
    params: Record<string, any>;
    timeout?: number;
    persistent?: boolean;
    persistentOptions?: Partial<PersistentOptions>;
}

/** 注册表中的单条任务脚本（扩展内持久化） */
export interface TaskScriptEntry {
    taskType: string;
    source: string;
    contentHash: string;
    registeredAt: number;
    updatedAt: number;
    metadata?: Record<string, unknown>;
}

/** task_script_list 返回的摘要（不含完整 source） */
export interface TaskScriptEntrySummary {
    taskType: string;
    contentHash: string;
    registeredAt: number;
    updatedAt: number;
    metadata?: Record<string, unknown>;
}

/** 服务器 → 客户端：登记或覆盖脚本 */
export interface TaskScriptPutPayload {
    taskType: string;
    taskScript: string;
    metadata?: Record<string, unknown>;
}

/** 服务器 → 客户端：按类型删除 */
export interface TaskScriptDeletePayload {
    taskType: string;
}

/** task_script_* 操作统一回包 data */
export interface TaskScriptOpResultPayload {
    success: boolean;
    error?: string;
}

/** task_script_list 客户端 → 服务器 */
export interface TaskScriptListResultPayload extends TaskScriptOpResultPayload {
    entries?: TaskScriptEntrySummary[];
}

/** 客户端上报的任务结果 data 字段 */
export interface TaskResultPayload {
    taskId: string;
    success: boolean;
    result?: any;
    error?: string;
    timedOut?: boolean;
    logs?: LogEntry[];
    tabId?: number;
    windowId?: number;
    reinjectCount?: number;
    reinjectEvent?: string;
}

/** 客户端实时上报错误日志 */
export interface TaskLogErrorPayload {
    taskId: string;
    level: 'error';
    message: string;
    time: number;
}

/** 客户端实时上报 INFO 日志 */
export interface TaskLogInfoPayload {
    taskId: string;
    level: 'info';
    message: string;
    time: number;
}

/** 任务执行上下文（注入到任务脚本的 ctx 参数） */
export interface TaskContext {
    taskId: string;
    tabId: number;
    timeout: number | null;
    /** 是否为持久化任务；脚本可据此跳过 try/finally 自关 */
    persistent: boolean;
}

/** TaskRegistry 中保存的持久化任务记录 */
export interface RegisteredTask {
    taskId: string;
    taskScript: string;
    params: Record<string, any>;
    timeout: number | null;
    persistentOptions: PersistentOptions;
    reinjectCount: number;
    checkpoint: any | null;
    registeredAt: number;
    lastInjectedAt: number;
    lastTransitionType: string | null;
    status: 'running' | 'pending_reinject' | 'completed' | 'cancelled';
}

/** 服务器 → 客户端：取消持久化任务 */
export interface TaskCancelPayload {
    taskId: string;
    tabId?: number;
}

/** 客户端 → 服务器：重注入通知 */
export interface TaskReinjectNotifyPayload {
    taskId: string;
    tabId: number;
    reinjectCount: number;
    url: string;
    transitionType: string;
}
