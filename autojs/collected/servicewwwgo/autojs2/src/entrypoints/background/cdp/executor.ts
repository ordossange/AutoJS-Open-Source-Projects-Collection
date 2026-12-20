import { MAX_LOG_ENTRIES } from '../../../consts';
import { ExecuteCDPCommand, EnsureCDPAttached, log } from '../../../utils';

/** 单条网络日志条目 */
export interface NetworkLogEntry {
    event: string;
    requestId?: string;
    [key: string]: any;
}

/** 单条控制台日志条目 */
export interface ConsoleLogEntry {
    type: string;
    args: any[];
    timestamp: number;
    [key: string]: any;
}

/**
 * CDP 底层执行器
 * 负责：
 *   1. 附加/分离 debugger
 *   2. 发送任意 CDP 命令
 *   3. 收集网络日志、控制台日志（供 interface.ts 查询）
 *   4. 处理标签页关闭时的弹窗自动 accept
 */
export class CdpExecutor {
    private readonly networkLogs = new Map<number, NetworkLogEntry[]>();
    private readonly consoleLogs = new Map<number, ConsoleLogEntry[]>();
    private readonly pendingCloseTabIds = new Set<number>();

    // ─── debugger 附加 ───────────────────────────────────────────────────

    async ensureAttached(tabId: number): Promise<void> {
        await EnsureCDPAttached(tabId);
    }

    async detach(tabId: number): Promise<void> {
        try {
            await browser.debugger.detach({ tabId });
        } catch { /* 已分离，忽略 */ }
    }

    // ─── CDP 命令执行 ────────────────────────────────────────────────────

    async sendCommand(tabId: number, method: string, params?: object): Promise<any> {
        return ExecuteCDPCommand(tabId, method, params);
    }

    // ─── 网络日志 ────────────────────────────────────────────────────────

    addNetworkLog(tabId: number, entry: NetworkLogEntry): void {
        if (!this.networkLogs.has(tabId)) this.networkLogs.set(tabId, []);
        const list = this.networkLogs.get(tabId)!;
        list.push(entry);
        if (list.length > MAX_LOG_ENTRIES) list.shift();
    }

    getNetworkLogs(
        tabId: number,
        opts: { filter?: string; limit?: number; offset?: number; groupByRequest?: boolean } = {}
    ): NetworkLogEntry[] | Record<string, NetworkLogEntry[]> {
        const all = this.networkLogs.get(tabId) ?? [];
        let result = opts.filter
            ? all.filter((e) => JSON.stringify(e).includes(opts.filter!))
            : [...all];

        const offset = opts.offset ?? 0;
        const limit = opts.limit ?? result.length;
        result = result.slice(offset, offset + limit);

        if (opts.groupByRequest) {
            const grouped: Record<string, NetworkLogEntry[]> = {};
            for (const e of result) {
                const id = e.requestId ?? 'unknown';
                if (!grouped[id]) grouped[id] = [];
                grouped[id].push(e);
            }
            return grouped;
        }
        return result;
    }

    clearNetworkLogs(tabId: number): void {
        this.networkLogs.delete(tabId);
    }

    pruneStaleNetworkLogs(liveTabIds: Set<number>): void {
        for (const id of this.networkLogs.keys()) {
            if (!liveTabIds.has(id)) this.networkLogs.delete(id);
        }
    }

    // ─── 控制台日志 ──────────────────────────────────────────────────────

    addConsoleLog(tabId: number, entry: ConsoleLogEntry): void {
        if (!this.consoleLogs.has(tabId)) this.consoleLogs.set(tabId, []);
        const list = this.consoleLogs.get(tabId)!;
        list.push(entry);
        if (list.length > MAX_LOG_ENTRIES) list.shift();
    }

    getConsoleLogs(
        tabId: number,
        opts: { filter?: string; limit?: number; offset?: number } = {}
    ): ConsoleLogEntry[] {
        const all = this.consoleLogs.get(tabId) ?? [];
        let result = opts.filter
            ? all.filter((e) => JSON.stringify(e).includes(opts.filter!))
            : [...all];

        const offset = opts.offset ?? 0;
        const limit = opts.limit ?? result.length;
        return result.slice(offset, offset + limit);
    }

    clearConsoleLogs(tabId: number): void {
        this.consoleLogs.delete(tabId);
    }

    pruneStaleConsoleLogs(liveTabIds: Set<number>): void {
        for (const id of this.consoleLogs.keys()) {
            if (!liveTabIds.has(id)) this.consoleLogs.delete(id);
        }
    }

    // ─── 标签页关闭弹窗处理 ──────────────────────────────────────────────

    addPendingCloseTabId(tabId: number): void {
        this.pendingCloseTabIds.add(tabId);
    }

    removePendingCloseTabId(tabId: number): void {
        this.pendingCloseTabIds.delete(tabId);
    }

    hasPendingCloseTabId(tabId: number): boolean {
        return this.pendingCloseTabIds.has(tabId);
    }

    /**
     * 强制关闭标签页，自动处理 beforeunload 对话框。
     *
     * 策略（双重保障）：
     *   1. 主动中和 window.onbeforeunload 属性处理器
     *   2. 启用 Page 域 → 注册 pendingClose → tabs.remove
     *      若 addEventListener 注册的匿名处理器仍触发对话框，
     *      initEventListener 中的 Page.javascriptDialogOpening 监听器会自动 accept
     */
    async forceCloseTab(tabId: number): Promise<void> {
        await this.ensureAttached(tabId);

        try {
            await this.sendCommand(tabId, 'Runtime.evaluate', {
                expression: 'window.onbeforeunload=null',
                awaitPromise: false,
            });
        } catch { /* 上下文可能已销毁，忽略 */ }

        try {
            await this.sendCommand(tabId, 'Page.enable');
        } catch { /* 忽略 */ }

        this.addPendingCloseTabId(tabId);
        await browser.tabs.remove(tabId);
    }

    // ─── 初始化 CDP 事件监听（由 background 调用一次） ───────────────────

    initEventListener(): void {
        browser.debugger.onEvent.addListener((source, method, params) => {
            const tabId = source.tabId;
            if (tabId === undefined) return;

            if (method === 'Runtime.consoleAPICalled') {
                const p = params as any;
                this.addConsoleLog(tabId, {
                    type: p.type,
                    args: p.args,
                    timestamp: p.timestamp,
                    executionContextId: p.executionContextId,
                    stackTrace: p.stackTrace,
                });
            }

            if (method === 'Network.requestWillBeSent') {
                const p = params as any;
                this.addNetworkLog(tabId, {
                    event: 'requestWillBeSent',
                    requestId: p.requestId,
                    request: p.request,
                    timestamp: p.timestamp,
                    wallTime: p.wallTime,
                    initiator: p.initiator,
                    type: p.type,
                    frameId: p.frameId,
                });
            }

            if (method === 'Network.responseReceived') {
                const p = params as any;
                this.addNetworkLog(tabId, {
                    event: 'responseReceived',
                    requestId: p.requestId,
                    response: p.response,
                    timestamp: p.timestamp,
                    type: p.type,
                    frameId: p.frameId,
                });
            }

            if (method === 'Network.loadingFinished') {
                const p = params as any;
                this.addNetworkLog(tabId, {
                    event: 'loadingFinished',
                    requestId: p.requestId,
                    timestamp: p.timestamp,
                    encodedDataLength: p.encodedDataLength,
                });
            }

            if (method === 'Network.loadingFailed') {
                const p = params as any;
                this.addNetworkLog(tabId, {
                    event: 'loadingFailed',
                    requestId: p.requestId,
                    timestamp: p.timestamp,
                    errorText: p.errorText,
                    canceled: p.canceled,
                    type: p.type,
                });
            }

            if (method === 'Page.javascriptDialogOpening' && this.hasPendingCloseTabId(tabId)) {
                this.removePendingCloseTabId(tabId);
                ExecuteCDPCommand(tabId, 'Page.handleJavaScriptDialog', { accept: true }).catch(
                    () => { /* tab 已关闭，忽略 */ }
                );
            }
        });
    }
}
