import type { RegisteredTask, PersistentOptions, TaskPayload } from '../../../types';
import { DEFAULT_PERSISTENT_OPTIONS } from '../../../consts';
import { log } from '../../../utils';

/**
 * 持久化任务注册表（内存存储）
 *
 * 维护所有标记为 persistent 的任务，供 NavigationMonitor 在页面刷新/导航后
 * 查询并触发重注入。结构为 Map<tabId, Map<taskId, RegisteredTask>>。
 */
export class TaskRegistry {
    private registry: Map<number, Map<string, RegisteredTask>> = new Map();

    register(tabId: number, task: RegisteredTask): void {
        let tabTasks = this.registry.get(tabId);
        if (!tabTasks) {
            tabTasks = new Map();
            this.registry.set(tabId, tabTasks);
        }
        tabTasks.set(task.taskId, task);
        log('info', `[TaskRegistry] Registered persistent task ${task.taskId} on tab ${tabId}`);
    }

    unregister(tabId: number, taskId: string): void {
        const tabTasks = this.registry.get(tabId);
        if (!tabTasks) return;
        tabTasks.delete(taskId);
        if (tabTasks.size === 0) this.registry.delete(tabId);
        log('info', `[TaskRegistry] Unregistered task ${taskId} from tab ${tabId}`);
    }

    getByTabId(tabId: number): RegisteredTask[] {
        const tabTasks = this.registry.get(tabId);
        if (!tabTasks) return [];
        return Array.from(tabTasks.values());
    }

    getByTaskId(taskId: string): { tabId: number; task: RegisteredTask } | null {
        for (const [tabId, tabTasks] of this.registry) {
            const task = tabTasks.get(taskId);
            if (task) return { tabId, task };
        }
        return null;
    }

    has(tabId: number, taskId: string): boolean {
        return this.registry.get(tabId)?.has(taskId) ?? false;
    }

    updateCheckpoint(tabId: number, taskId: string, checkpoint: any): void {
        const task = this.registry.get(tabId)?.get(taskId);
        if (task) task.checkpoint = checkpoint;
    }

    updateStatus(tabId: number, taskId: string, status: RegisteredTask['status']): void {
        const task = this.registry.get(tabId)?.get(taskId);
        if (task) task.status = status;
    }

    setTransitionType(tabId: number, taskId: string, transitionType: string): void {
        const task = this.registry.get(tabId)?.get(taskId);
        if (task) task.lastTransitionType = transitionType;
    }

    incrementReinjectCount(tabId: number, taskId: string): void {
        const task = this.registry.get(tabId)?.get(taskId);
        if (task) {
            task.reinjectCount++;
            task.lastInjectedAt = Date.now();
        }
    }

    clearTab(tabId: number): void {
        if (this.registry.delete(tabId)) {
            log('info', `[TaskRegistry] Cleared all tasks for tab ${tabId}`);
        }
    }

    clear(): void {
        this.registry.clear();
        log('info', '[TaskRegistry] Cleared all tasks');
    }

    /**
     * 根据 TaskPayload 构造 RegisteredTask 并注册。
     * `resolvedTaskScript` 为解析后的脚本快照（内联或注册表展开），供重注入使用。
     */
    registerFromPayload(tabId: number, payload: TaskPayload, resolvedTaskScript: string): void {
        const opts: PersistentOptions = {
            ...DEFAULT_PERSISTENT_OPTIONS,
            ...(payload.persistentOptions ?? {}),
        };
        this.register(tabId, {
            taskId: payload.taskId,
            taskScript: resolvedTaskScript,
            params: payload.params,
            timeout: payload.timeout ?? null,
            persistentOptions: opts,
            reinjectCount: 0,
            checkpoint: null,
            registeredAt: Date.now(),
            lastInjectedAt: Date.now(),
            lastTransitionType: null,
            status: 'running',
        });
    }

    /** 检查总超时是否已过期 */
    isTotalTimeoutExpired(task: RegisteredTask): boolean {
        const totalTimeout = task.persistentOptions.totalTimeout;
        if (!totalTimeout || totalTimeout <= 0) return false;
        return Date.now() - task.registeredAt > totalTimeout;
    }
}
