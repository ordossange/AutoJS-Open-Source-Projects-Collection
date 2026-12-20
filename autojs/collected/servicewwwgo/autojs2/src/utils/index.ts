import { browser } from 'wxt/browser';
import type { CookieToSet } from '../types';

/** 执行 CDP 命令的工具函数 */
export async function ExecuteCDPCommand(
    tabId: number,
    method: string,
    params?: object
): Promise<any> {
    return browser.debugger.sendCommand({ tabId }, method, (params ?? {}) as { [key: string]: unknown });
}

/** 确保 CDP debugger 已附加到指定 Tab，并启用必要的 CDP 域 */
export async function EnsureCDPAttached(tabId: number): Promise<void> {
    try {
        await browser.debugger.attach({ tabId }, '1.3');
    } catch {
        // 已经附加，忽略
    }
}

/**
 * 在 url 对应的域下批量预注入 Cookie（创建标签页前调用）。
 *
 * 设计决策（见 WIKI-TabCreateWithCookies-Design.md §6 议题一方案 A / 议题三方案 A）：
 *   - 方案 A（预写）：先写全局 Cookie Store，再创建标签页，首次 HTTP 请求即携带 Cookie
 *   - 严格模式：任意 Cookie 注入失败立即抛出，调用方不再创建标签页
 *
 * @param url     目标 URL（Cookie 归属域由 chrome.cookies.set 从此推断，亦可由 cookie.domain 覆盖）
 * @param cookies 待注入 Cookie 列表
 */
export async function injectCookies(url: string, cookies: CookieToSet[]): Promise<void> {
    for (const cookie of cookies) {
        const details: chrome.cookies.SetDetails = {
            url,
            name:  cookie.name,
            value: cookie.value,
            ...(cookie.domain         !== undefined && { domain:         cookie.domain }),
            ...(cookie.path           !== undefined && { path:           cookie.path }),
            ...(cookie.secure         !== undefined && { secure:         cookie.secure }),
            ...(cookie.httpOnly       !== undefined && { httpOnly:       cookie.httpOnly }),
            ...(cookie.sameSite       !== undefined && { sameSite:       cookie.sameSite as chrome.cookies.SameSiteStatus }),
            ...(cookie.expirationDate !== undefined && { expirationDate: cookie.expirationDate }),
        };
        const result = await chrome.cookies.set(details);
        if (!result) {
            throw new Error(`Failed to set cookie "${cookie.name}" for ${url}`);
        }
    }
}

/** 简单日志（输出到 console，可扩展为远程日志） */
export function log(level: 'info' | 'warn' | 'error', ...args: any[]): void {
    const prefix = `[AutoJS2][${level.toUpperCase()}]`;
    if (level === 'error') console.error(prefix, ...args);
    else if (level === 'warn') console.warn(prefix, ...args);
    else console.log(prefix, ...args);
}
