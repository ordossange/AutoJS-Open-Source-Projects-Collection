export const WEBSOCKET_CONN_URL: string =
    import.meta.env.VITE_DEBUG_MODE === 'true'
        ? (import.meta.env.VITE_WEBSOCKET_CONN_URL || 'ws://localhost/client')
        : 'wss://browser.autowave.dev/client';

export const APP_VERSION: string = import.meta.env.VITE_APP_VERSION;

export const DEFAULT_NODE_TOKEN: string = import.meta.env.VITE_DEFAULT_NODE_TOKEN || '';

/** 反检测调试模式：true 时禁用混淆、保留原始命名和注释 */
export const IS_DEBUG_MODE: boolean = import.meta.env.VITE_DEBUG_MODE === 'true';

/** 心跳间隔（毫秒） */
export const HEARTBEAT_INTERVAL = 15_000;
/** 重连间隔（毫秒） */
export const RECONNECT_INTERVAL = 5_000;
/** 单条 WebSocket 消息最大字节数（10 MB） */
export const MAX_MESSAGE_SIZE = 10 * 1024 * 1024;
/** Popup 展示的 WS 收发日志最多条数 */
export const MAX_WS_LOG_ENTRIES = 200;
/** 每个 Tab 的 CDP 事件日志最大条数 */
export const MAX_LOG_ENTRIES = 10_000;

/** 单条注册任务脚本最大字节数（UTF-8，与设计规范 §5.3 一致） */
export const TASK_SCRIPT_MAX_BYTES = 2 * 1024 * 1024;
/** 注册表最大条目数（不含覆盖已有 taskType） */
export const TASK_SCRIPT_MAX_ENTRIES = 200;
/** chrome.storage.local 中任务脚本注册表键名 */
export const STORAGE_KEY_TASK_SCRIPT_REGISTRY = 'taskScriptRegistryV1';

/** 持久化任务默认配置 */
export const DEFAULT_PERSISTENT_OPTIONS = {
    reinjectOn: 'all' as const,
    maxReinjects: Infinity,
    reinjectDelay: 0,
};
