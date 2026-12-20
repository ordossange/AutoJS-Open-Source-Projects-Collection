import { browser } from 'wxt/browser';
import { IS_DEBUG_MODE } from '../../../consts';
import type { LogEntry, RegisteredTask, TaskPayload, TaskResultPayload } from '../../../types';
import { EnsureCDPAttached, ExecuteCDPCommand, injectCookies, log } from '../../../utils';
import type { TaskRegistry } from './registry';
import { randomSourceURL, wrapTaskScript } from './runtime';
import type { TaskScriptRegistry } from './script-registry';
import { resolveTaskScript } from './task-script-resolver';


class TaskTimeoutError extends Error {
    readonly timedOut = true;
    constructor(msg: string) { super(msg); this.name = 'TaskTimeoutError'; }
}

class TaskAbortedForReinjectError extends Error {
    constructor(taskId: string) { super(`Task ${taskId} aborted for reinject`); this.name = 'TaskAbortedForReinjectError'; }
}

/** CDP 错误消息是否表示页面导航导致上下文销毁 */
function isNavigationError(msg: string): boolean {
    return /context.*(destroy|not found)|Cannot find context|target.*(closed|not found)|session.*not found|Inspected target navigated|evaluation was canceled/i.test(msg);
}

/**
 * 任务注入执行器
 *
 * 使用 CDP Runtime.evaluate + awaitPromise 直返模式：
 *   - 零 window 全局变量污染
 *   - 超时由注入脚本内部 Promise.race 控制
 *   - 导航中止通过 CDP 异常自动检测
 */
export class TaskInjector {
    private sendResult: ((result: TaskResultPayload) => void) | null = null;
    private sendLogError: ((taskId: string, message: string) => void) | null = null;
    private sendLogInfo: ((taskId: string, message: string) => void) | null = null;
    private registry: TaskRegistry | null = null;
    private scriptRegistry: TaskScriptRegistry | null = null;
    /** 会话级随机中继键（由 background.ts 在启动时设置） */
    private relayKeys: { req: string; resp: string } = { req: '', resp: '' };

    /** 正在执行中任务的 AbortController，NavigationMonitor 可触发中止 */
    private runningAborts: Map<string, AbortController> = new Map();

    /** autoClose 已弃用：每个 Background 生命周期内只 warn 一次，避免过渡期刷屏 */
    private autoCloseDeprecationWarned: boolean = false;

    setSendResult(fn: (result: TaskResultPayload) => void): void {
        this.sendResult = fn;
    }

    setSendLogError(fn: (taskId: string, message: string) => void): void {
        this.sendLogError = fn;
    }

    setSendLogInfo(fn: (taskId: string, message: string) => void): void {
        this.sendLogInfo = fn;
    }

    setRegistry(registry: TaskRegistry): void {
        this.registry = registry;
    }

    setScriptRegistry(registry: TaskScriptRegistry): void {
        this.scriptRegistry = registry;
    }

    setRelayKeys(req: string, resp: string): void {
        this.relayKeys = { req, resp };
    }

    abortRunningTask(taskId: string): void {
        const controller = this.runningAborts.get(taskId);
        if (controller) {
            controller.abort();
            this.runningAborts.delete(taskId);
            log('info', `[TaskInjector] Abort signal set for task ${taskId}`);
        }
    }

    async handleTask(payload: TaskPayload): Promise<void> {
        const { taskId, tabId: rawTabId, tabOptions, params, timeout, persistent } = payload;

        const sr = this.scriptRegistry;
        if (!sr) {
            this.sendResult?.({ taskId, success: false, error: 'TaskScriptRegistry not initialized' });
            return;
        }
        const resolved = resolveTaskScript(payload, sr);
        if (!resolved.ok) {
            this.sendResult?.({ taskId, success: false, error: resolved.error });
            return;
        }
        const taskScript = resolved.script;

        let tabId = rawTabId;
        let createdTabId: number | undefined;
        let createdWindowId: number | undefined;

        if (tabId === 0) {
            try {
                const created = await this.createNewTab(tabOptions);
                tabId = created.tabId;
                createdTabId = tabId;
                createdWindowId = created.windowId;
                log('info', `[TaskInjector] Created new tab ${tabId} for task ${taskId}${tabOptions?.url ? ' url=' + tabOptions.url : ''}${createdWindowId ? ' windowId=' + createdWindowId : ''}`);
            } catch (err) {
                const message = err instanceof Error ? err.message : String(err);
                this.sendResult?.({ taskId, success: false, error: `Failed to create tab: ${message}` });
                return;
            }
        } else if (tabId === -1) {
            const [activeTab] = await browser.tabs.query({ active: true, currentWindow: true });
            tabId = activeTab?.id ?? -1;
        }

        if (tabId === -1 || tabId === undefined) {
            this.sendResult?.({ taskId, success: false, error: 'No active tab found' });
            return;
        }

        if (persistent && this.registry) {
            this.registry.registerFromPayload(tabId, payload, taskScript);
        }

        const ctx = { taskId, tabId, timeout: timeout ?? null, persistent: persistent === true };
        const wrappedScript = wrapTaskScript(taskScript, ctx, this.relayKeys);

        const abortController = new AbortController();
        this.runningAborts.set(taskId, abortController);

        if (tabOptions?.autoClose && !this.autoCloseDeprecationWarned) {
            this.autoCloseDeprecationWarned = true;
            log('warn', `[TaskInjector] tabOptions.autoClose is deprecated and ignored; tab close is managed by the task script (see control2/WIKI-TabAutoClose-ScriptSide-Design.md). First seen at taskId=${taskId}`);
        }

        try {
            const outcome = await this.executeInTab(tabId, wrappedScript, params, taskId, timeout, abortController.signal);
            this.runningAborts.delete(taskId);

            if (persistent && this.registry && outcome.result?.__checkpoint__ !== undefined) {
                this.registry.updateCheckpoint(tabId, taskId, outcome.result.__checkpoint__);
                return;
            }

            this.sendResult?.({
                taskId, success: true, result: outcome.result, logs: outcome.logs,
                ...(createdTabId !== undefined ? { tabId: createdTabId } : {}),
                ...(createdWindowId !== undefined ? { windowId: createdWindowId } : {}),
            });

            if (persistent && this.registry) {
                this.registry.unregister(tabId, taskId);
            }

            // 标签页关闭已下沉到任务脚本侧（try/finally + tabClose(undefined, delayMs)）
        } catch (err) {
            this.runningAborts.delete(taskId);

            if (err instanceof TaskAbortedForReinjectError) {
                log('info', `[TaskInjector] Task ${taskId} aborted, awaiting reinject`);
                return;
            }

            const isTimeout = err instanceof TaskTimeoutError;
            const message = err instanceof Error ? err.message : String(err);
            log('error', `[TaskInjector] Task ${taskId} failed:`, message);

            this.sendResult?.({
                taskId, success: false, error: message, timedOut: isTimeout,
                ...(createdTabId !== undefined ? { tabId: createdTabId } : {}),
                ...(createdWindowId !== undefined ? { windowId: createdWindowId } : {}),
            });

            if (persistent && this.registry) {
                this.registry.unregister(tabId, taskId);
            }

            // 标签页关闭已下沉到任务脚本侧（try/finally + tabClose(undefined, delayMs)）
        }
    }

    handleLogError(taskId: string, message: string): void {
        this.sendLogError?.(taskId, message);
    }

    handleLogInfo(taskId: string, message: string): void {
        this.sendLogInfo?.(taskId, message);
    }

    async reinjectTask(tabId: number, registeredTask: RegisteredTask): Promise<void> {
        const { taskId, taskScript, params, timeout, checkpoint, reinjectCount } = registeredTask;

        const reinjectParams = {
            ...params,
            __checkpoint__: checkpoint,
            __reinjectCount__: reinjectCount,
            __isReinject__: true,
        };

        const ctx = { taskId, tabId, timeout, persistent: true };
        const wrappedScript = wrapTaskScript(taskScript, ctx, this.relayKeys);

        const abortController = new AbortController();
        this.runningAborts.set(taskId, abortController);

        try {
            const outcome = await this.executeInTab(tabId, wrappedScript, reinjectParams, taskId, timeout ?? undefined, abortController.signal);
            this.runningAborts.delete(taskId);

            if (this.registry && outcome.result?.__checkpoint__ !== undefined) {
                this.registry.updateCheckpoint(tabId, taskId, outcome.result.__checkpoint__);
                return;
            }

            this.sendResult?.({
                taskId, success: true, result: outcome.result, logs: outcome.logs,
                reinjectCount, reinjectEvent: registeredTask.lastTransitionType ?? undefined,
            });
            this.registry?.unregister(tabId, taskId);
        } catch (err) {
            this.runningAborts.delete(taskId);

            if (err instanceof TaskAbortedForReinjectError) {
                log('info', `[TaskInjector] Reinject task ${taskId} aborted, awaiting next reinject`);
                return;
            }

            const isTimeout = err instanceof TaskTimeoutError;
            const message = err instanceof Error ? err.message : String(err);
            log('error', `[TaskInjector] Reinject task ${taskId} failed:`, message);

            this.sendResult?.({ taskId, success: false, error: message, timedOut: isTimeout, reinjectCount });
            this.registry?.unregister(tabId, taskId);
        }
    }

    cancelTask(taskId: string, tabId?: number): { success: boolean; error?: string } {
        this.abortRunningTask(taskId);

        if (tabId !== undefined) {
            if (this.registry?.has(tabId, taskId)) {
                this.registry.updateStatus(tabId, taskId, 'cancelled');
                this.registry.unregister(tabId, taskId);
                return { success: true };
            }
        }

        const found = this.registry?.getByTaskId(taskId);
        if (found) {
            this.registry!.updateStatus(found.tabId, taskId, 'cancelled');
            this.registry!.unregister(found.tabId, taskId);
            return { success: true };
        }

        return { success: false, error: `Task ${taskId} not found in registry` };
    }

    // ─── 新建标签页 ───────────────────────────────────────────────────────

    /**
     * 创建新标签页或新窗口。
     * - newWindow=true：使用 browser.windows.create，active 映射到 focused
     * - 否则：使用 browser.tabs.create，默认 active=false（后台）
     * 指定非 about:blank URL 时等待页面加载完成，确保 Content Script 中继就绪。
     */
    private async createNewTab(options?: import('../../../types').TabCreateOptions): Promise<{ tabId: number; windowId?: number }> {
        const { url, active = false, newWindow = false, windowId, index, pinned, loadTimeout, cookies } = options ?? {};
        const targetUrl = url || 'about:blank';

        // 创建标签页前预注入 Cookie（议题一方案 A）：
        // 先写全局 Cookie Store，再创建标签页，首次 HTTP 请求即携带 Cookie，页面直接以登录态加载。
        // 严格模式（议题三方案 A）：失败则向上抛出，由 handleTask 包装为 sendResult 错误，不创建标签页。
        if (cookies?.length && targetUrl !== 'about:blank') {
            await injectCookies(targetUrl, cookies);
        }

        let tabId: number;
        let resultWindowId: number | undefined;

        if (newWindow) {
            const win = await browser.windows.create({ url: targetUrl, focused: active });
            if (!win) throw new Error('Failed to create new window');
            const tab = win.tabs?.[0];
            tabId = tab?.id ?? 0;
            resultWindowId = win.id ?? undefined;
        } else {
            const tab = await browser.tabs.create({
                url: targetUrl,
                active,
                ...(windowId !== undefined ? { windowId } : {}),
                ...(index !== undefined ? { index } : {}),
                ...(pinned !== undefined ? { pinned } : {}),
            });
            tabId = tab.id ?? 0;
        }

        if (!tabId) throw new Error('Failed to create new tab');

        if (targetUrl !== 'about:blank') {
            await this.waitForTabComplete(tabId, loadTimeout);
        }

        return { tabId, windowId: resultWindowId };
    }

    private waitForTabComplete(tabId: number, timeoutMs: number | undefined = 30_000): Promise<void> {
        return new Promise<void>((resolve, reject) => {
            let settled = false;

            const finish = (err?: Error) => {
                if (settled) return;
                settled = true;
                clearTimeout(timer);
                browser.tabs.onUpdated.removeListener(listener);
                err ? reject(err) : resolve();
            };

            const timer = setTimeout(
                () => finish(new Error(`Tab ${tabId} load timeout after ${timeoutMs}ms`)),
                timeoutMs,
            );

            const listener = (id: number, info: Record<string, any>) => {
                if (id === tabId && info.status === 'complete') finish();
            };

            browser.tabs.onUpdated.addListener(listener);

            browser.tabs.get(tabId).then(t => {
                if (t.status === 'complete') finish();
            }).catch(() => { });
        });
    }

    // ─── 内部执行（awaitPromise 直返，零 window 污染）─────────────────────

    private async executeInTab(
        tabId: number,
        wrappedScript: string,
        params: Record<string, any>,
        taskId: string,
        timeout?: number | null,
        signal?: AbortSignal,
    ): Promise<{ result: any; logs: LogEntry[] }> {
        await EnsureCDPAttached(tabId);

        // 替换 params 占位符
        const paramsSerialized = JSON.stringify(params);
        const innerExpression = wrappedScript.replace('"__INJECT_PARAMS__"', paramsSerialized);

        const timeoutMs = (timeout && timeout > 0) ? timeout : 120_000;
        const taskIdSafe = taskId.replace(/[\\'"]/g, '');

        // 外层包装：try/catch + Promise.race 超时控制
        // 使用短变量名，不留特征
        const sourceURL = IS_DEBUG_MODE ? '' : randomSourceURL();
        const expression = `(async()=>{` +
            `const _p=(async()=>{try{const _v=await(${innerExpression});return{ok:1,d:_v}}` +
            `catch(e){return{ok:0,e:e instanceof Error?e.message+'\\n'+e.stack:String(e)}}})();` +
            `const _t=new Promise(r=>setTimeout(()=>r({ok:0,t:1,e:'Task ${taskIdSafe} timed out after ${timeoutMs}ms'}),${timeoutMs}));` +
            `return await Promise.race([_p,_t])` +
            `})()` + sourceURL;

        let cdpResult;
        try {
            cdpResult = await ExecuteCDPCommand(tabId, 'Runtime.evaluate', {
                expression,
                awaitPromise: true,
                returnByValue: true,
            });
        } catch (err) {
            if (signal?.aborted) throw new TaskAbortedForReinjectError(taskId);
            const msg = err instanceof Error ? err.message : String(err);
            if (isNavigationError(msg)) throw new TaskAbortedForReinjectError(taskId);
            throw err;
        }

        // NavigationMonitor 可能在 CDP 等待期间触发了 abort
        if (signal?.aborted) throw new TaskAbortedForReinjectError(taskId);

        // CDP 层异常（如语法错误）
        if (cdpResult?.exceptionDetails) {
            const desc = cdpResult.exceptionDetails?.exception?.description
                || cdpResult.exceptionDetails?.text
                || 'Script execution error';
            if (isNavigationError(desc)) throw new TaskAbortedForReinjectError(taskId);
            throw new Error(desc);
        }

        const val = cdpResult?.result?.value;
        if (!val) throw new Error('No result returned from script');

        // 超时（由注入脚本内部 Promise.race 触发）
        if (val.t) throw new TaskTimeoutError(val.e || `Task ${taskId} timed out`);

        // 脚本执行错误
        if (!val.ok) throw new Error(val.e ?? 'Script execution error');

        // 正常结果：_r=result, _l=logs（固定短属性名）
        const { _r: result, _l: logs = [] } = (val.d ?? {}) as any;
        return { result, logs };
    }
}
