import type {
    TaskCancelPayload,
    TaskLogErrorPayload,
    TaskLogInfoPayload,
    TaskPayload,
    TaskReinjectNotifyPayload,
    TaskResultPayload,
    TaskScriptDeletePayload,
    TaskScriptListResultPayload,
    TaskScriptPutPayload,
    WSMessage,
} from '../../../types';
import { log } from '../../../utils';
import type { TaskInjector } from '../task/injector';
import type { NavigationMonitor } from '../task/navigation-monitor';
import type { TaskScriptRegistry } from '../task/script-registry';
import type { WebSocketConnector } from './connector';

/**
 * WebSocket 服务层
 *
 * 职责：
 *   1. 将 WebSocketConnector 与 TaskInjector 连接起来
 *   2. 注册 task / task_cancel / extension_reload 消息处理器
 *   3. 为 TaskInjector 设置结果回调（任务结果/错误日志 → 服务器）
 *   4. 为 NavigationMonitor 设置重注入通知回调
 *   5. 提供 checkAndConnect（定时任务调用）
 *   6. 维护 taskId → 请求顶层 id 的映射，确保所有回传消息携带原始请求 id
 *      （Center RoundTrip 按顶层 id 匹配请求与回包，不携带则超时）
 */
export class WebSocketService {
    private readonly connector: WebSocketConnector;
    private readonly injector: TaskInjector;
    private readonly scriptRegistry: TaskScriptRegistry;
    private navigationMonitor: NavigationMonitor | null = null;

    /** taskId → 来源 WebSocket 消息的顶层 id；回传结果时写入顶层 id 供 Center RoundTrip 匹配 */
    private readonly taskWsIdMap: Map<string, string> = new Map();

    constructor(connector: WebSocketConnector, injector: TaskInjector, scriptRegistry: TaskScriptRegistry) {
        this.connector = connector;
        this.injector = injector;
        this.scriptRegistry = scriptRegistry;
    }

    setNavigationMonitor(monitor: NavigationMonitor): void {
        this.navigationMonitor = monitor;
    }

    private replyTaskScriptOp(
        id: string | undefined,
        type: 'task_script_put' | 'task_script_delete',
        data: { success: boolean; error?: string },
    ): void {
        this.connector.sendMessage({ type, id, data } as WSMessage);
    }

    /** 注册所有消息处理器和结果回调，幂等（可多次调用） */
    async setup(): Promise<void> {
        // 服务器 → 客户端：下发自动化任务
        this.connector.registerHandler('task', async (msg: WSMessage) => {
            const payload = msg.data as TaskPayload;
            // 记录请求顶层 id，回传结果时原样带回（Center RoundTrip 必须）
            if (msg.id && payload.taskId) {
                this.taskWsIdMap.set(payload.taskId, msg.id);
            }
            await this.injector.handleTask(payload);
        });

        // 服务器 → 客户端：重新加载扩展
        this.connector.registerHandler('extension_reload', async (msg: WSMessage) => {
            log('info', '[WSService] Received extension_reload, reloading extension...');
            this.connector.sendMessage({
                type: 'extension_reload',
                id: msg.id,
                data: { status: 'reloading' },
            } as WSMessage);
            setTimeout(() => chrome.runtime.reload(), 200);
        });

        // 服务器 → 客户端：取消持久化任务
        this.connector.registerHandler('task_cancel', async (msg: WSMessage) => {
            const payload = msg.data as TaskCancelPayload;
            log('info', `[WSService] Received task_cancel for ${payload.taskId}`);
            const result = this.injector.cancelTask(payload.taskId, payload.tabId);
            this.connector.sendMessage({
                type: 'task_cancel',
                id: msg.id,
                data: { taskId: payload.taskId, ...result },
            } as WSMessage);
        });

        // 任务脚本注册表（需已登录）
        this.connector.registerHandler('task_script_put', async (msg: WSMessage) => {
            const data = msg.data as TaskScriptPutPayload;
            if (!this.connector.isConnected()) {
                this.replyTaskScriptOp(msg.id, 'task_script_put', { success: false, error: 'Not authenticated' });
                return;
            }
            const r = await this.scriptRegistry.put(data.taskType, data.taskScript, data.metadata);
            if (r.success) {
                this.replyTaskScriptOp(msg.id, 'task_script_put', { success: true });
            } else {
                this.replyTaskScriptOp(msg.id, 'task_script_put', { success: false, error: r.error });
            }
        });

        this.connector.registerHandler('task_script_delete', async (msg: WSMessage) => {
            const data = msg.data as TaskScriptDeletePayload;
            if (!this.connector.isConnected()) {
                this.replyTaskScriptOp(msg.id, 'task_script_delete', { success: false, error: 'Not authenticated' });
                return;
            }
            const r = await this.scriptRegistry.delete(data.taskType);
            if (r.success) {
                this.replyTaskScriptOp(msg.id, 'task_script_delete', { success: true });
            } else {
                this.replyTaskScriptOp(msg.id, 'task_script_delete', { success: false, error: r.error });
            }
        });

        this.connector.registerHandler('task_script_list', async (msg: WSMessage) => {
            if (!this.connector.isConnected()) {
                const data: TaskScriptListResultPayload = { success: false, error: 'Not authenticated' };
                this.connector.sendMessage({ type: 'task_script_list', id: msg.id, data } as WSMessage);
                return;
            }
            const entries = this.scriptRegistry.listSummaries();
            const data: TaskScriptListResultPayload = { success: true, entries };
            this.connector.sendMessage({ type: 'task_script_list', id: msg.id, data } as WSMessage);
        });

        // 任务执行结果 → 服务器（携带请求顶层 id，供 Center RoundTrip 匹配）
        this.injector.setSendResult((result: TaskResultPayload) => {
            const wsId = this.taskWsIdMap.get(result.taskId);
            if (wsId) this.taskWsIdMap.delete(result.taskId);
            this.connector.sendMessage({ type: 'task', id: wsId, data: result } as WSMessage);
        });

        // 任务实时 INFO 日志 → 服务器
        this.injector.setSendLogInfo((taskId: string, message: string) => {
            const payload: TaskLogInfoPayload = {
                taskId,
                level: 'info',
                message,
                time: Date.now(),
            };
            this.connector.sendMessage({ type: 'task_log', data: payload } as WSMessage);
        });

        // 任务实时错误日志 → 服务器
        this.injector.setSendLogError((taskId: string, message: string) => {
            const payload: TaskLogErrorPayload = {
                taskId,
                level: 'error',
                message,
                time: Date.now(),
            };
            this.connector.sendMessage({ type: 'task_log', data: payload } as WSMessage);
        });

        // 重注入通知 → 服务器
        if (this.navigationMonitor) {
            this.navigationMonitor.setSendReinjectNotify((payload: TaskReinjectNotifyPayload) => {
                this.connector.sendMessage({ type: 'task_reinject', data: payload } as WSMessage);
            });
        }
    }

    /** 检查 WebSocket 连接状态，未连接则重连（供定时任务调用） */
    async checkAndConnect(): Promise<void> {
        if (this.connector.isConnected()) {
            log('info', '[WSService] Already connected');
            return;
        }
        log('info', '[WSService] Not connected, connecting...');
        this.connector.connect().catch((err) =>
            log('error', '[WSService] Connect failed:', err)
        );
    }

    getConnector(): WebSocketConnector {
        return this.connector;
    }
}
