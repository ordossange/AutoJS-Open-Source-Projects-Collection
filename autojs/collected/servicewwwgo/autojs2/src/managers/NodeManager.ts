import { browser } from 'wxt/browser';
import { DEFAULT_NODE_TOKEN } from '../consts';
import type { NodeProfile } from '../types';

const STORAGE_KEY = 'autojs2_node_profile';
/** 成功检测到比特浏览器序号后持久化，下次无 NodeProfile 时优先复用，避免再次轮询 30 秒 */
const STORAGE_KEY_BIT_BROWSER_SEQ = 'autojs2_bit_browser_seq';

function generateUUID(): string {
    return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, (c) => {
        const r = (Math.random() * 16) | 0;
        return (c === 'x' ? r : (r & 0x3) | 0x8).toString(16);
    });
}

/**
 * 轮询检测比特浏览器（BitBrowser）标签页序号，用于自动生成有意义的节点名称。
 *
 * 策略：每隔 POLL_INTERVAL_MS 查询一次所有标签页，筛选 URL 含 'console.bitbrowser.net'
 * 的标签页，从其标题中提取第一段连续数字作为序号。直到找到序号或超过 timeoutMs 为止。
 *
 * @param timeoutMs 总超时时间（毫秒），建议 30000
 * @returns 序号字符串（如 "3"），未检测到时返回 undefined
 */
async function detectBitBrowserSequence(timeoutMs: number): Promise<string | undefined> {
    const POLL_INTERVAL_MS = 1_000;
    const deadline = Date.now() + timeoutMs;

    while (Date.now() < deadline) {
        const tabs = await browser.tabs.query({});
        const bitTabs = tabs.filter((t) => t.url?.includes('console.bitbrowser.net'));

        if (bitTabs.length > 0) {
            const title = bitTabs[0].title ?? '';
            const seq = title.match(/\d+/)?.[0];
            if (seq) return seq;
            // 找到标签页但标题尚未加载（title 为空或无数字），继续等待
        }

        const remaining = deadline - Date.now();
        if (remaining <= 0) break;
        await new Promise<void>((r) => setTimeout(r, Math.min(POLL_INTERVAL_MS, remaining)));
    }

    return undefined;
}

class NodeManager {
    private profile: NodeProfile | null = null;

    async GetNodeProfile(): Promise<NodeProfile> {
        if (this.profile) return this.profile;

        const stored = await browser.storage.local.get(STORAGE_KEY);
        if (stored[STORAGE_KEY]) {
            this.profile = stored[STORAGE_KEY] as NodeProfile;
            return this.profile;
        }

        // node_name 生成优先级：
        //   1. 本地已保存的比特浏览器序号（上次检测成功写入）→ 直接复用
        //   2. 否则轮询 30 秒检测比特浏览器标签页 → "<seq>"，成功则写入本地
        //   3. 超时未检测到 → "node-<timestamp>"
        let bitSeq: string | undefined;
        const seqStored = await browser.storage.local.get(STORAGE_KEY_BIT_BROWSER_SEQ);
        const cachedSeq = seqStored[STORAGE_KEY_BIT_BROWSER_SEQ];
        if (typeof cachedSeq === 'string' && cachedSeq.length > 0) {
            bitSeq = cachedSeq;
        } else {
            bitSeq = await detectBitBrowserSequence(30000);
            if (!bitSeq) {
                bitSeq = await detectBitBrowserSequence(60000);
            }
            if (bitSeq) {
                await browser.storage.local.set({ [STORAGE_KEY_BIT_BROWSER_SEQ]: bitSeq });
            }
        }
        const nodeName = bitSeq ? `${bitSeq}` : `node-${Date.now()}`;

        const newProfile: NodeProfile = {
            node_type: 'crawler',
            node_id: generateUUID(),
            node_name: nodeName,
            node_token: DEFAULT_NODE_TOKEN,
        };

        await browser.storage.local.set({ [STORAGE_KEY]: newProfile });
        this.profile = newProfile;
        return newProfile;
    }

    async UpdateNodeProfile(updates: Partial<Pick<NodeProfile, 'node_name' | 'node_token'>>): Promise<NodeProfile> {
        const current = await this.GetNodeProfile();
        const updated: NodeProfile = { ...current, ...updates };
        await browser.storage.local.set({ [STORAGE_KEY]: updated });
        this.profile = updated;
        return updated;
    }
}

export const nodeManager = new NodeManager();
