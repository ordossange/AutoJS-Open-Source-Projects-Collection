import { defineContentScript } from 'wxt/utils/define-content-script';
import { browser } from 'wxt/browser';

// @ts-ignore
export default defineContentScript({
    matches: ['<all_urls>'],
    runAt: 'document_start',

    main() {
        hideWebdriver();

        // 向 Background 请求会话级随机中继键，然后建立中继通道
        browser.runtime.sendMessage({ type: 'content_script_loaded' })
            .then((resp: any) => {
                if (resp?.relayKeys) {
                    setupRelay(resp.relayKeys.req, resp.relayKeys.resp);
                }
            })
            .catch(() => {});
    },
});

function hideWebdriver(): void {
    try {
        Object.defineProperty(navigator, 'webdriver', {
            get: () => undefined,
            configurable: true,
        });
    } catch { /* 已定义，忽略 */ }
}

/**
 * Content Script 中继层
 *
 * 任务脚本（Main World）无法直接调用 chrome.runtime.sendMessage，
 * 需通过 Content Script（Isolated World）中继到 Background。
 * 中继键名在每次扩展会话启动时随机生成，消除固定特征。
 */
function setupRelay(reqKey: string, respKey: string): void {
    window.addEventListener('message', async (event) => {
        if (event.source !== window) return;
        const data = event.data;
        if (!data || !(reqKey in data)) return;

        const reqId: string = data[reqKey];
        const { [reqKey]: _, ...message } = data;

        try {
            const result = await browser.runtime.sendMessage({
                type: 'relay_from_page',
                reqId,
                payload: message,
            });
            window.postMessage({ [respKey]: reqId, result }, '*');
        } catch (err) {
            window.postMessage({
                [respKey]: reqId,
                result: { success: false, error: String(err) },
            }, '*');
        }
    });
}
