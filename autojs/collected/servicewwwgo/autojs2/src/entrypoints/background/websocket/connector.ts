import {
    HEARTBEAT_INTERVAL,
    RECONNECT_INTERVAL,
    MAX_MESSAGE_SIZE,
    MAX_WS_LOG_ENTRIES,
} from '../../../consts';
import { nodeManager } from '../../../managers/NodeManager';
import type {
    WSMessage,
    WSLoginMessage,
    WSLoginResponse,
    WSHeartbeatMessage,
    WSHeartbeatResponse,
    WSErrorMessage,
    WSLogMessage,
    WSLogEntry,
} from '../../../types';
import { log } from '../../../utils';

export class WebSocketConnector {
    private ws: WebSocket | null = null;
    private readonly url: string;
    private reconnectTimer: ReturnType<typeof setTimeout> | null = null;
    private heartbeatTimer: ReturnType<typeof setInterval> | null = null;
    private connected = false;
    private isLoggedIn = false;
    private isDisconnecting = false;
    private enableLogger = false;

    private readonly handlers: Record<string, (msg: WSMessage) => Promise<void>> = {};
    private readonly wsLogs: WSLogEntry[] = [];

    constructor(url: string) {
        this.url = url;
    }

    // ─── 日志 ────────────────────────────────────────────────────────────

    private pushLog(direction: 'sent' | 'received', raw: string): void {
        this.wsLogs.push({ direction, timestamp: Date.now(), raw });
        if (this.wsLogs.length > MAX_WS_LOG_ENTRIES) this.wsLogs.shift();
    }

    public getWsLogs(): WSLogEntry[] { return [...this.wsLogs]; }
    public clearWsLogs(): void { this.wsLogs.length = 0; }

    // ─── 消息处理器注册 ──────────────────────────────────────────────────

    public registerHandler(type: string, fn: (msg: WSMessage) => Promise<void>): void {
        this.handlers[type] = fn;
    }

    // ─── 连接管理 ────────────────────────────────────────────────────────

    public async connect(): Promise<void> {
        if (this.ws && this.ws.readyState !== WebSocket.OPEN) {
            this.clearReconnectTimer();
            this.stopHeartbeat();
            this.cleanupWs();
            this.connected = false;
            this.isLoggedIn = false;
        }

        if (this.isConnected()) return;
        if (this.isDisconnecting) return;
        if (this.ws && this.ws.readyState === WebSocket.CONNECTING) return;

        this.clearReconnectTimer();
        this.stopHeartbeat();
        this.cleanupWs();
        this.connected = false;
        this.isLoggedIn = false;

        try {
            this.ws = new WebSocket(this.url);

            this.ws.onopen = () => {
                log('info', '[WS] Connected');
                this.connected = true;
                this.isDisconnecting = false;
                this.sendLoginMessage().catch(() => {
                    log('error', '[WS] Login send failed');
                    this.cleanupWs();
                });
                this.startHeartbeat();
                this.clearReconnectTimer();
            };

            this.ws.onmessage = (event) => {
                const raw = typeof event.data === 'string' ? event.data : String(event.data);
                try {
                    const parsed = JSON.parse(raw);
                    if (parsed?.type !== 'heartbeat') this.pushLog('received', raw);
                } catch {
                    this.pushLog('received', raw);
                }
                this.handleMessage(event);
            };

            this.ws.onerror = (err) => {
                log('error', '[WS] Error:', err);
            };

            this.ws.onclose = (event) => {
                log('info', `[WS] Closed, code=${event.code}`);
                if (event.target === this.ws) {
                    this.connected = false;
                    this.isLoggedIn = false;
                    this.stopHeartbeat();
                    if (!this.isDisconnecting) this.scheduleReconnect();
                }
            };
        } catch (err) {
            log('error', '[WS] Failed to create connection:', err);
            this.connected = false;
            this.isLoggedIn = false;
            this.isDisconnecting = false;
            this.scheduleReconnect();
        }
    }

    public disconnect(): void {
        this.isDisconnecting = true;
        this.clearReconnectTimer();
        this.stopHeartbeat();
        this.cleanupWs();
        this.connected = false;
        this.isLoggedIn = false;
    }

    private cleanupWs(): void {
        try {
            if (this.ws) {
                if (
                    this.ws.readyState !== WebSocket.CLOSED &&
                    this.ws.readyState !== WebSocket.CLOSING
                ) {
                    this.ws.close();
                }
                this.ws.onopen = null;
                this.ws.onmessage = null;
                this.ws.onerror = null;
                this.ws.onclose = null;
                this.ws = null;
            }
        } catch { /* ignore */ }
    }

    // ─── 消息路由 ────────────────────────────────────────────────────────

    private handleMessage(event: MessageEvent): void {
        try {
            if (!event.data || typeof event.data !== 'string') return;
            const msg: WSMessage = JSON.parse(event.data);

            if (msg.type === 'login') { this.onLogin(msg as WSLoginResponse); return; }
            if (msg.type === 'heartbeat') { this.onHeartbeat(msg as WSHeartbeatResponse); return; }
            if (msg.type === 'error') { this.onError(msg as WSErrorMessage); return; }
            if (msg.type === 'logger') { this.onLogger(msg as WSLogMessage); return; }

            const handler = this.handlers[msg.type];
            if (!handler) {
                log('warn', `[WS] Unknown message type: ${msg.type}`);
                return;
            }

            queueMicrotask(() => {
                handler(msg).catch((err) =>
                    log('error', `[WS] Handler error for type "${msg.type}":`, err)
                );
            });
        } catch (err) {
            log('error', '[WS] handleMessage error:', err);
        }
    }

    private onLogin(msg: WSLoginResponse): void {
        if (msg.data?.success) {
            this.isLoggedIn = true;
            log('info', `[WS] Logged in, node_id=${msg.data.node_id}`);
        } else {
            this.isLoggedIn = false;
            this.disconnect();
            log('error', `[WS] Login failed: ${msg.data?.error ?? 'unknown'}`);
        }
    }

    private onHeartbeat(msg: WSHeartbeatResponse): void {
        log('info', `[WS] Heartbeat ok=${msg.data?.success}`);
    }

    private onError(msg: WSErrorMessage): void {
        log('error', `[WS] Server error: ${msg.data?.error ?? msg.data?.message ?? 'unknown'}`);
    }

    private onLogger(msg: WSLogMessage): void {
        this.enableLogger = msg.data?.enable ?? false;
    }

    // ─── 发送 ────────────────────────────────────────────────────────────

    public sendMessage(msg: WSMessage): boolean {
        try {
            if (!this.isWebSocketOpen()) return false;
            if (!this.isConnected()) return false;

            const json = JSON.stringify(msg);
            const size = new Blob([json]).size;
            if (size > MAX_MESSAGE_SIZE) {
                log('error', `[WS] Message too large (${size} bytes), type=${msg.type}`);
                return false;
            }

            if (msg.type !== 'heartbeat') this.pushLog('sent', json);
            this.ws?.send(json);
            return true;
        } catch (err) {
            log('error', '[WS] sendMessage error:', err);
            this.cleanupWs();
            return false;
        }
    }

    private async sendLoginMessage(): Promise<void> {
        const profile = await nodeManager.GetNodeProfile();
        const msg: WSLoginMessage = { type: 'login', data: profile };
        const json = JSON.stringify(msg);
        this.pushLog('sent', json);
        this.ws?.send(json);
    }

    private sendHeartbeat(): void {
        const msg: WSHeartbeatMessage = { type: 'heartbeat', data: { timestamp: Date.now() } };
        this.sendMessage(msg);
    }

    // ─── 状态查询 ────────────────────────────────────────────────────────

    public isWebSocketOpen(): boolean {
        return this.ws !== null && this.ws.readyState === WebSocket.OPEN;
    }

    public isConnected(): boolean {
        const open = this.isWebSocketOpen();
        const state = this.connected && this.isLoggedIn;
        if (state && !open) {
            this.connected = false;
            this.isLoggedIn = false;
            this.stopHeartbeat();
            return false;
        }
        return open && state;
    }

    // ─── 心跳 & 重连 ─────────────────────────────────────────────────────

    private startHeartbeat(): void {
        this.stopHeartbeat();
        this.heartbeatTimer = setInterval(() => this.sendHeartbeat(), HEARTBEAT_INTERVAL);
    }

    private stopHeartbeat(): void {
        if (this.heartbeatTimer !== null) {
            clearInterval(this.heartbeatTimer);
            this.heartbeatTimer = null;
        }
    }

    private scheduleReconnect(): void {
        if (this.isDisconnecting) return;
        this.clearReconnectTimer();
        this.reconnectTimer = setTimeout(() => {
            if (!this.isDisconnecting) {
                log('info', '[WS] Reconnecting...');
                this.connect().catch((err) => log('error', '[WS] Reconnect failed:', err));
            }
        }, RECONNECT_INTERVAL);
    }

    private clearReconnectTimer(): void {
        if (this.reconnectTimer !== null) {
            clearTimeout(this.reconnectTimer);
            this.reconnectTimer = null;
        }
    }
}
