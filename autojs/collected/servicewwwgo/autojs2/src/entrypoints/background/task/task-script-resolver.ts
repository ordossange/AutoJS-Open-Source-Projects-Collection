import type { TaskPayload } from '../../../types';
import type { TaskScriptRegistry } from './script-registry';

function hasInlineTaskScript(payload: TaskPayload): boolean {
    const s = payload.taskScript;
    return s != null && String(s).length > 0;
}

/**
 * 解析本次执行使用的任务脚本文本：内联 taskScript 优先，否则从注册表按 taskType 查找。
 */
export function resolveTaskScript(
    payload: TaskPayload,
    registry: TaskScriptRegistry,
): { ok: true; script: string } | { ok: false; error: string } {
    if (hasInlineTaskScript(payload)) {
        return { ok: true, script: String(payload.taskScript) };
    }

    const taskType = String(payload.taskType ?? '').trim();
    if (!taskType) {
        return {
            ok: false,
            error: 'Either non-empty taskScript or taskType (with registered script) is required',
        };
    }

    const entry = registry.get(taskType);
    if (!entry) {
        return { ok: false, error: `Unknown taskType: ${taskType}` };
    }

    const expected = payload.expectedContentHash;
    if (expected != null && String(expected).length > 0) {
        if (String(expected).toLowerCase() !== entry.contentHash.toLowerCase()) {
            return {
                ok: false,
                error: `expectedContentHash mismatch for taskType ${taskType}`,
            };
        }
    }

    return { ok: true, script: entry.source };
}
