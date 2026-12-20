import { browser } from 'wxt/browser';
import type { TaskScriptEntry, TaskScriptEntrySummary } from '../../../types';
import {
    STORAGE_KEY_TASK_SCRIPT_REGISTRY,
    TASK_SCRIPT_MAX_BYTES,
    TASK_SCRIPT_MAX_ENTRIES,
} from '../../../consts';
import { log } from '../../../utils';

/** UTF-8 字节长度 */
function utf8ByteLength(s: string): number {
    return new TextEncoder().encode(s).length;
}

export async function computeScriptContentHash(source: string): Promise<string> {
    const enc = new TextEncoder().encode(source);
    const buf = await crypto.subtle.digest('SHA-256', enc);
    return [...new Uint8Array(buf)].map((b) => b.toString(16).padStart(2, '0')).join('');
}

/**
 * 命名任务脚本注册表：内存热路径 + chrome.storage.local 异步落盘。
 */
export class TaskScriptRegistry {
    private readonly entries = new Map<string, TaskScriptEntry>();

    /** Service Worker 启动时加载持久化数据 */
    async load(): Promise<void> {
        try {
            const data = await browser.storage.local.get(STORAGE_KEY_TASK_SCRIPT_REGISTRY);
            const raw = data[STORAGE_KEY_TASK_SCRIPT_REGISTRY] as Record<string, TaskScriptEntry> | undefined;
            this.entries.clear();
            if (raw && typeof raw === 'object') {
                for (const [k, v] of Object.entries(raw)) {
                    if (v && typeof v === 'object' && typeof v.source === 'string') {
                        this.entries.set(k, v as TaskScriptEntry);
                    }
                }
            }
            log('info', `[TaskScriptRegistry] Loaded ${this.entries.size} entries from storage`);
        } catch (err) {
            log('error', '[TaskScriptRegistry] load failed:', err);
        }
    }

    get(taskType: string): TaskScriptEntry | undefined {
        return this.entries.get(taskType);
    }

    listSummaries(): TaskScriptEntrySummary[] {
        const out: TaskScriptEntrySummary[] = [];
        for (const e of this.entries.values()) {
            out.push({
                taskType: e.taskType,
                contentHash: e.contentHash,
                registeredAt: e.registeredAt,
                updatedAt: e.updatedAt,
                metadata: e.metadata,
            });
        }
        return out.sort((a, b) => a.taskType.localeCompare(b.taskType));
    }

    /**
     * 登记或覆盖。新 taskType 且已达条目上限时拒绝。
     */
    async put(
        taskType: string,
        source: string,
        metadata?: Record<string, unknown>,
    ): Promise<{ success: true } | { success: false; error: string }> {
        const tt = String(taskType ?? '').trim();
        if (!tt) {
            return { success: false, error: 'taskType is required' };
        }
        const src = String(source ?? '');
        const bytes = utf8ByteLength(src);
        if (bytes === 0) {
            return { success: false, error: 'taskScript must be non-empty' };
        }
        if (bytes > TASK_SCRIPT_MAX_BYTES) {
            return {
                success: false,
                error: `taskScript exceeds max size (${TASK_SCRIPT_MAX_BYTES} bytes), got ${bytes}`,
            };
        }

        const isNew = !this.entries.has(tt);
        if (isNew && this.entries.size >= TASK_SCRIPT_MAX_ENTRIES) {
            return {
                success: false,
                error: `registry full (max ${TASK_SCRIPT_MAX_ENTRIES} entries)`,
            };
        }

        const now = Date.now();
        const contentHash = await computeScriptContentHash(src);
        const prev = this.entries.get(tt);
        const entry: TaskScriptEntry = {
            taskType: tt,
            source: src,
            contentHash,
            registeredAt: prev?.registeredAt ?? now,
            updatedAt: now,
        };
        if (metadata !== undefined) {
            entry.metadata = metadata;
        } else if (prev?.metadata !== undefined) {
            entry.metadata = prev.metadata;
        }

        this.entries.set(tt, entry);
        await this.persist();
        log('info', `[TaskScriptRegistry] put ${tt} (${bytes} bytes)`);
        return { success: true };
    }

    async delete(taskType: string): Promise<{ success: true } | { success: false; error: string }> {
        const tt = String(taskType ?? '').trim();
        if (!tt) {
            return { success: false, error: 'taskType is required' };
        }
        if (!this.entries.delete(tt)) {
            return { success: false, error: `unknown taskType: ${tt}` };
        }
        await this.persist();
        log('info', `[TaskScriptRegistry] delete ${tt}`);
        return { success: true };
    }

    private async persist(): Promise<void> {
        const obj: Record<string, TaskScriptEntry> = {};
        for (const [k, v] of this.entries) {
            obj[k] = v;
        }
        try {
            await browser.storage.local.set({ [STORAGE_KEY_TASK_SCRIPT_REGISTRY]: obj });
        } catch (err) {
            log('error', '[TaskScriptRegistry] persist failed:', err);
        }
    }
}
