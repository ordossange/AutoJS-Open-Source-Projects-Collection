import type { NodeProfile } from './node';

export interface WSMessage {
    type: string;
    id?: string;
    data?: any;
}

export interface WSLoginMessage extends WSMessage {
    type: 'login';
    data: NodeProfile;
}

export interface WSLoginResponse extends WSMessage {
    type: 'login';
    data: {
        success: boolean;
        node_id?: string;
        error?: string;
        message?: string;
    };
}

export interface WSHeartbeatMessage extends WSMessage {
    type: 'heartbeat';
    data: { timestamp: number };
}

export interface WSHeartbeatResponse extends WSMessage {
    type: 'heartbeat';
    data: { success: boolean };
}

export interface WSErrorMessage extends WSMessage {
    type: 'error';
    data: { error?: string; message?: string };
}

export interface WSLogMessage extends WSMessage {
    type: 'log' | 'logger';
    data: {
        message?: string;
        level?: string;
        timestamp?: number;
        source?: string;
        enable?: boolean;
    };
}

export interface WSLogEntry {
    direction: 'sent' | 'received';
    timestamp: number;
    raw: string;
}
