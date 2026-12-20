import { browser } from 'wxt/browser';
import type { RegisteredTask, TaskReinjectNotifyPayload } from '../../../types';
import { log } from '../../../utils';
import type { TaskRegistry } from './registry';
import type { TaskInjector } from './injector';

/**
 * 导航监视器
 *
 * 职责：
 *   1. 通过 webNavigation.onCommitted 检测主帧导航并记录 transitionType
 *   2. 通过 webNavigation.onCompleted 在页面加载完毕后触发重注入
 *   3. 通过 Content Script content_script_loaded 确认中继通道就绪
 *   4. 两个条件（页面完成 + 中继就绪）同时满足后执行重注入
 *   5. 串行执行同一 tab 的多个重注入任务
 */
export class NavigationMonitor {
    private readonly registry: TaskRegistry;
    private readonly injector: TaskInjector;

    private contentScriptReady: Map<number, boolean> = new Map();
    private navigationCompleted: Map<number, boolean> = new Map();

    private sendReinjectNotify: ((payload: TaskReinjectNotifyPayload) => void) | null = null;

    constructor(registry: TaskRegistry, injector: TaskInjector) {
        this.registry = registry;
        this.injector = injector;
    }

    setSendReinjectNotify(fn: (payload: TaskReinjectNotifyPayload) => void): void {
        this.sendReinjectNotify = fn;
    }

    init(): void {
        browser.webNavigation.onCommitted.addListener((details) => {
            if (details.frameId !== 0) return;
            this.handleNavigationCommitted(details.tabId, details.url, (details as any).transitionType ?? 'unknown');
        });

        browser.webNavigation.onCompleted.addListener((details) => {
            if (details.frameId !== 0) return;
            this.handleNavigationCompleted(details.tabId, details.url);
        });
    }

    /** Content Script 就绪通知（由 background.ts 在收到 content_script_loaded 时调用） */
    notifyContentScriptReady(tabId: number): void {
        this.contentScriptReady.set(tabId, true);
        this.tryReinject(tabId);
    }

    /** 标签页关闭时清理 */
    handleTabRemoved(tabId: number): void {
        this.registry.clearTab(tabId);
        this.contentScriptReady.delete(tabId);
        this.navigationCompleted.delete(tabId);
    }

    // ─── 内部方法 ────────────────────────────────────────────────────────

    private handleNavigationCommitted(tabId: number, url: string, transitionType: string): void {
        const tasks = this.registry.getByTabId(tabId);
        if (tasks.length === 0) return;

        log('info', `[NavMonitor] onCommitted tab=${tabId} type=${transitionType} url=${url}`);

        for (const task of tasks) {
            if (task.status !== 'running') continue;

            if (!this.shouldReinject(task, transitionType, url)) {
                this.registry.updateStatus(tabId, task.taskId, 'cancelled');
                log('info', `[NavMonitor] Task ${task.taskId} cancelled (transitionType=${transitionType} not matching reinjectOn=${task.persistentOptions.reinjectOn})`);
                continue;
            }

            // 中止当前正在执行的轮询
            this.injector.abortRunningTask(task.taskId);

            this.registry.updateStatus(tabId, task.taskId, 'pending_reinject');
            this.registry.setTransitionType(tabId, task.taskId, transitionType);
        }

        // 新页面，重置就绪状态
        this.contentScriptReady.set(tabId, false);
        this.navigationCompleted.set(tabId, false);
    }

    private handleNavigationCompleted(tabId: number, _url: string): void {
        const tasks = this.registry.getByTabId(tabId);
        const hasPending = tasks.some(t => t.status === 'pending_reinject');
        if (!hasPending) return;

        this.navigationCompleted.set(tabId, true);
        this.tryReinject(tabId);
    }

    private tryReinject(tabId: number): void {
        if (!this.contentScriptReady.get(tabId)) return;
        if (!this.navigationCompleted.get(tabId)) return;

        const tasks = this.registry.getByTabId(tabId)
            .filter(t => t.status === 'pending_reinject');

        if (tasks.length === 0) return;

        // 串行执行
        this.executeReinjectQueue(tabId, tasks);
    }

    private async executeReinjectQueue(tabId: number, tasks: RegisteredTask[]): Promise<void> {
        for (const task of tasks) {
            if (task.reinjectCount >= task.persistentOptions.maxReinjects) {
                this.registry.updateStatus(tabId, task.taskId, 'cancelled');
                log('warn', `[NavMonitor] Task ${task.taskId} cancelled: reached maxReinjects=${task.persistentOptions.maxReinjects}`);
                continue;
            }

            if (this.registry.isTotalTimeoutExpired(task)) {
                this.registry.updateStatus(tabId, task.taskId, 'cancelled');
                log('warn', `[NavMonitor] Task ${task.taskId} cancelled: totalTimeout expired`);
                continue;
            }

            const delay = task.persistentOptions.reinjectDelay;
            if (delay > 0) {
                await new Promise<void>(r => setTimeout(r, delay));
            }

            await this.doReinject(tabId, task);
        }
    }

    private shouldReinject(task: RegisteredTask, transitionType: string, url: string): boolean {
        const { reinjectOn, urlPattern } = task.persistentOptions;

        // URL 过滤
        if (urlPattern) {
            if (!this.matchUrlPattern(url, urlPattern)) {
                return false;
            }
        }

        // 导航类型匹配
        if (reinjectOn === 'all') return true;
        if (reinjectOn === 'reload' && transitionType === 'reload') return true;
        if (reinjectOn === 'navigation' && transitionType !== 'reload') return true;
        return false;
    }

    private matchUrlPattern(url: string, pattern: string): boolean {
        // 将 glob 模式转换为正则：* → [^]*, ** → .* (简易实现)
        const escaped = pattern
            .replace(/[.+?^${}()|[\]\\]/g, '\\$&')
            .replace(/\*\*/g, '<<DOUBLESTAR>>')
            .replace(/\*/g, '[^/]*')
            .replace(/<<DOUBLESTAR>>/g, '.*');
        try {
            return new RegExp(`^${escaped}$`).test(url);
        } catch {
            return url.includes(pattern);
        }
    }

    private async doReinject(tabId: number, task: RegisteredTask): Promise<void> {
        this.registry.incrementReinjectCount(tabId, task.taskId);
        this.registry.updateStatus(tabId, task.taskId, 'running');

        const transitionType = task.lastTransitionType ?? 'unknown';
        log('info', `[NavMonitor] Reinjecting task ${task.taskId} on tab ${tabId} (count=${task.reinjectCount}, transition=${transitionType})`);

        // 通知服务器
        if (this.sendReinjectNotify) {
            try {
                const tabs = await browser.tabs.query({});
                const tabInfo = tabs.find(t => t.id === tabId);
                this.sendReinjectNotify({
                    taskId: task.taskId,
                    tabId,
                    reinjectCount: task.reinjectCount,
                    url: tabInfo?.url ?? '',
                    transitionType,
                });
            } catch { /* ignore */ }
        }

        await this.injector.reinjectTask(tabId, task);
    }
}
