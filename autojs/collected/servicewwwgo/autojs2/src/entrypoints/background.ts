/// <reference types="chrome" />
import { defineBackground } from 'wxt/utils/define-background';
import { WEBSOCKET_CONN_URL } from '../consts';
import { nodeManager } from '../managers/NodeManager';
import { log } from '../utils';
import { WebSocketConnector } from './background/websocket/connector';
import { WebSocketService } from './background/websocket/service';
import { CdpExecutor } from './background/cdp/executor';
import { CdpInterface } from './background/cdp/interface';
import { TaskInjector } from './background/task/injector';
import { TaskRegistry } from './background/task/registry';
import { TaskScriptRegistry } from './background/task/script-registry';
import { NavigationMonitor } from './background/task/navigation-monitor';
import type { CdpInterfaceRequest } from '../types';

// @ts-ignore
export default defineBackground(() => {
    // ── 会话级随机中继键（每次扩展启动生成，消除 postMessage 固定键名特征）
    const relayReqKey = '_' + Math.random().toString(36).slice(2, 14);
    const relayRespKey = '_' + Math.random().toString(36).slice(2, 14);

    // ── 实例化核心对象 ────────────────────────────────────────────────────
    const connector = new WebSocketConnector(WEBSOCKET_CONN_URL);
    const cdpExecutor = new CdpExecutor();
    const cdpInterface = new CdpInterface(cdpExecutor);
    const taskRegistry = new TaskRegistry();
    const scriptRegistry = new TaskScriptRegistry();
    const taskInjector = new TaskInjector();
    const navigationMonitor = new NavigationMonitor(taskRegistry, taskInjector);
    const wsService = new WebSocketService(connector, taskInjector, scriptRegistry);

    // ── 连接依赖 ─────────────────────────────────────────────────────────
    taskInjector.setRegistry(taskRegistry);
    taskInjector.setScriptRegistry(scriptRegistry);
    taskInjector.setRelayKeys(relayReqKey, relayRespKey);
    cdpInterface.setTaskRegistry(taskRegistry);
    wsService.setNavigationMonitor(navigationMonitor);

    // ── 初始化事件监听 ───────────────────────────────────────────────────
    cdpExecutor.initEventListener();
    navigationMonitor.init();

    // ── 消息路由：来自 Content Script 中继的任务脚本请求 ────────────────────
    browser.runtime.onMessage.addListener((message: any, sender, sendResponse) => {
        const type: string = message?.type;
        const senderTabId: number = sender.tab?.id ?? -1;

        if (type === 'relay_from_page') {
            const req: CdpInterfaceRequest = message.payload;

            if (req.type === 'task_log_info') {
                taskInjector.handleLogInfo(req.taskId, req.message);
                sendResponse({ success: true });
                return true;
            }

            if (req.type === 'task_log_error') {
                taskInjector.handleLogError(req.taskId, req.message);
                sendResponse({ success: true });
                return true;
            }

            if (req.type === 'task_result') {
                sendResponse({ success: true });
                return true;
            }

            cdpInterface.handle(req, senderTabId)
                .then((result) => sendResponse(result))
                .catch((err) => sendResponse({ success: false, error: String(err) }));
            return true;
        }

        if (type === 'get_node_profile') {
            nodeManager.GetNodeProfile()
                .then((profile) => sendResponse({ success: true, data: profile }))
                .catch((err) => sendResponse({ success: false, error: String(err) }));
            return true;
        }

        if (type === 'update_node_profile') {
            nodeManager.UpdateNodeProfile(message.data)
                .then((profile) => sendResponse({ success: true, data: profile }))
                .catch((err) => sendResponse({ success: false, error: String(err) }));
            return true;
        }

        if (type === 'get_ws_logs') {
            sendResponse({ success: true, data: connector.getWsLogs() });
            return true;
        }

        if (type === 'clear_ws_logs') {
            connector.clearWsLogs();
            sendResponse({ success: true });
            return true;
        }

        if (type === 'get_connection_status') {
            sendResponse({ success: true, data: { connected: connector.isConnected() } });
            return true;
        }

        // Content Script 通知页面加载 — 返回会话级随机中继键
        if (type === 'content_script_loaded') {
            if (senderTabId !== -1) {
                navigationMonitor.notifyContentScriptReady(senderTabId);
            }
            initialize().catch((err) => log('error', '[BG] Init error:', err));
            sendResponse({ success: true, relayKeys: { req: relayReqKey, resp: relayRespKey } });
            return true;
        }

        log('warn', `[BG] Unknown message type: ${type}`);
        sendResponse({ success: false, error: `Unknown message type: ${type}` });
        return true;
    });

    // ── 初始化：注册处理器 + 连接 WS ─────────────────────────────────────

    async function initialize(): Promise<void> {
        try {
            const existing = await browser.alarms.get('autojs2_ws_check');
            if (!existing) {
                browser.alarms.create('autojs2_ws_check', { periodInMinutes: 1, delayInMinutes: 0 });
            }
            await scriptRegistry.load();
            await wsService.setup();
            await wsService.checkAndConnect();
        } catch (err) {
            log('error', '[BG] Initialize error:', err);
        }
    }

    // ── 浏览器生命周期事件 ───────────────────────────────────────────────

    browser.runtime.onStartup.addListener(() => {
        initialize().catch((err) => log('error', '[BG] onStartup error:', err));
    });

    browser.runtime.onInstalled.addListener((details) => {
        log('info', `[BG] Installed/Updated, reason=${details.reason}`);
        initialize().catch((err) => log('error', '[BG] onInstalled error:', err));
    });

    browser.runtime.onSuspend.addListener(() => {
        log('warn', '[BG] Service Worker suspended, WS may disconnect');
    });

    browser.tabs.onRemoved.addListener((tabId) => {
        cdpExecutor.clearConsoleLogs(tabId);
        cdpExecutor.clearNetworkLogs(tabId);
        cdpExecutor.removePendingCloseTabId(tabId);
        navigationMonitor.handleTabRemoved(tabId);
    });

    browser.alarms.onAlarm.addListener(async (alarm) => {
        if (alarm.name === 'autojs2_ws_check') {
            await wsService.checkAndConnect();

            try {
                const tabs = await browser.tabs.query({});
                const liveIds = new Set(tabs.map((t) => t.id).filter((id): id is number => id !== undefined));
                cdpExecutor.pruneStaleConsoleLogs(liveIds);
                cdpExecutor.pruneStaleNetworkLogs(liveIds);
            } catch (err) {
                log('warn', '[BG] Prune stale tabs error:', err);
            }
        }
    });

    // ── 启动 ─────────────────────────────────────────────────────────────
    initialize().catch((err) => log('error', '[BG] Startup init error:', err));
});
