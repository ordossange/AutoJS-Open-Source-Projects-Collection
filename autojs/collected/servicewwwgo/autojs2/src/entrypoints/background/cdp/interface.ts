import type { CdpInterfaceRequest, CdpInterfaceResponse, CookieToSet } from '../../../types';
import { injectCookies, log } from '../../../utils';
import type { TaskRegistry } from '../task/registry';
import type { CdpExecutor } from './executor';

/**
 * CDP 接口路由层
 *
 * 负责将来自任务脚本（经 Content Script 中继）的接口请求，
 * 路由到 CdpExecutor 的具体 CDP 命令，并返回标准化响应。
 *
 * 所有公开的接口名称与 WIKI 第 8 节消息路由表完全对应。
 */
export class CdpInterface {
    private readonly cdp: CdpExecutor;
    private taskRegistry: TaskRegistry | null = null;

    /** per-tab 最后一次已知鼠标位置，用于贝塞尔轨迹起点计算 */
    private readonly mousePos = new Map<number, { x: number; y: number }>();

    constructor(cdpExecutor: CdpExecutor) {
        this.cdp = cdpExecutor;
    }

    setTaskRegistry(registry: TaskRegistry): void {
        this.taskRegistry = registry;
    }

    /** 统一入口：根据 request.type 路由到对应处理方法 */
    async handle(
        request: CdpInterfaceRequest,
        senderTabId: number
    ): Promise<CdpInterfaceResponse> {
        const tabId = request.tabId ?? senderTabId;

        try {
            switch (request.type) {
                // ── 鼠标 ──────────────────────────────────────────────────
                case 'cdp_mouse_click':
                    return await this.mouseClick(tabId, request);
                case 'cdp_mouse_dblclick':
                    return await this.mouseDblClick(tabId, request);
                case 'cdp_mouse_move':
                    return await this.mouseMove(tabId, request);
                case 'cdp_mouse_wheel_sequence':
                    return await this.mouseWheelSequence(tabId, request);

                // ── 键盘 ──────────────────────────────────────────────────
                case 'cdp_keyboard_type':
                    return await this.keyboardType(tabId, request);
                case 'cdp_keyboard_press':
                    return await this.keyboardPress(tabId, request);
                case 'cdp_keyboard_down':
                    return await this.keyboardDown(tabId, request);
                case 'cdp_keyboard_up':
                    return await this.keyboardUp(tabId, request);

                // ── 截图 ──────────────────────────────────────────────────
                case 'cdp_screenshot':
                    return await this.screenshot(tabId, request);
                case 'cdp_screenshot_rect':
                    return await this.screenshotRect(tabId, request);

                // ── Viewport 控制 ─────────────────────────────────────────
                case 'cdp_set_viewport':
                    return await this.setViewport(tabId, request);
                case 'cdp_clear_viewport':
                    return await this.clearViewport(tabId);

                // ── HTTP ──────────────────────────────────────────────────
                case 'http_fetch':
                    return await this.httpFetch(request);

                // ── 标签页管理 ────────────────────────────────────────────
                case 'tab_create':
                    return await this.tabCreate(request);
                case 'tab_close':
                    return await this.tabClose(request, senderTabId);
                case 'tab_list':
                    return await this.tabList();
                case 'tab_activate':
                    return await this.tabActivate(request);

                // ── Cookie 管理 ───────────────────────────────────────────
                case 'cookies_get':
                    return await this.cookiesGet(request);

                // ── 网络日志 ──────────────────────────────────────────────
                case 'cdp_network_logs_init':
                    return await this.networkLogsInit(tabId);
                case 'cdp_network_logs_get':
                    return this.networkLogsGet(tabId, request);
                case 'cdp_network_logs_close':
                    return await this.networkLogsClose(tabId, request);

                // ── 控制台日志 ────────────────────────────────────────────
                case 'cdp_console_logs_init':
                    return await this.consoleLogsInit(tabId);
                case 'cdp_console_logs_get':
                    return this.consoleLogsGet(tabId, request);
                case 'cdp_console_logs_close':
                    return this.consoleLogsClose(tabId);

                // ── 源码搜索 ──────────────────────────────────────────────
                case 'cdp_grep_source':
                    return await this.grepSource(tabId, request);

                // ── 持久化任务：检查点保存 ────────────────────────────
                case 'task_save_checkpoint':
                    return this.saveCheckpoint(tabId, request);

                default:
                    return { success: false, error: `Unknown CDP interface type: ${request.type}` };
            }
        } catch (err) {
            const msg = err instanceof Error ? err.message : String(err);
            log('error', `[CdpInterface] Error handling ${request.type}:`, msg);
            return { success: false, error: msg };
        }
    }

    // ─── 鼠标实现 ────────────────────────────────────────────────────────

    private async mouseClick(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const button = req.button ?? 'left';
        const clickCount = req.clickCount ?? 1;
        const baseParams = { x: req.x, y: req.y, button, clickCount, modifiers: 0 };
        await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', { ...baseParams, type: 'mousePressed' });
        await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', { ...baseParams, type: 'mouseReleased' });
        this.mousePos.set(tabId, { x: req.x, y: req.y });
        return { success: true };
    }

    private async mouseDblClick(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        for (let i = 0; i < 2; i++) {
            await this.mouseClick(tabId, { ...req, clickCount: i + 1 });
        }
        // mousePos 已在 mouseClick 内部更新，此处无需重复
        return { success: true };
    }

    private async mouseMove(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const simulate = req.simulate ?? 'none';

        if (simulate === 'bezier') {
            await this.mouseMoveSimulated(tabId, req.x, req.y, req.stepDelayMs);
        } else {
            await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
                type: 'mouseMoved',
                x: req.x,
                y: req.y,
                button: 'none',
                modifiers: 0,
            });
        }
        this.mousePos.set(tabId, { x: req.x, y: req.y });
        return { success: true };
    }

    // ─── 鼠标轨迹模拟（贝塞尔曲线 + 随机抖动）────────────────────────────

    /** 获取 tab 上一次已知鼠标位置；首次访问时返回视口中心默认值 */
    private getMousePos(tabId: number): { x: number; y: number } {
        return this.mousePos.get(tabId) ?? { x: 760, y: 400 };
    }

    private sleepMs(ms: number): Promise<void> {
        return new Promise(resolve => setTimeout(resolve, ms));
    }

    private rand(min: number, max: number): number {
        return Math.random() * (max - min) + min;
    }

    /**
     * 贝塞尔模拟鼠标移动：
     *   从 per-tab 最后已知位置出发，沿三次贝塞尔曲线到达目标，
     *   每步叠加随机抖动（最后一步归零保证落点精准），
     *   通过 CDP Input.dispatchMouseEvent 逐帧发送 mouseMoved 事件。
     *
     * 算法参数（见 WIKI-MouseMove-Simulate-Design.md §7.3）：
     *   - 步数 = max(15, min(60, distance/8))
     *   - 控制点偏移 ±0.3×distance（沿法向量）
     *   - 步间抖动 ±1.5px，最后 20% 步骤线性收敛至 0
     *   - 步间延迟默认 8ms
     */
    private async mouseMoveSimulated(
        tabId: number,
        targetX: number,
        targetY: number,
        stepDelayMs = 8,
    ): Promise<void> {
        const { x: x0, y: y0 } = this.getMousePos(tabId);
        const x3 = targetX;
        const y3 = targetY;

        const dx = x3 - x0;
        const dy = y3 - y0;
        const dist = Math.sqrt(dx * dx + dy * dy);

        // 距离过小时直接跳跃，避免生成无意义曲线
        if (dist < 2) {
            await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
                type: 'mouseMoved', x: targetX, y: targetY, button: 'none', modifiers: 0,
            });
            return;
        }

        const steps = Math.max(15, Math.min(60, Math.round(dist / 8)));

        // 法向量（垂直于 P0→P3）
        const nx = -dy / dist;
        const ny = dx / dist;

        // 控制点偏移（与路径长度成比例）
        const deflect1 = this.rand(-dist * 0.3, dist * 0.3);
        const deflect2 = this.rand(-dist * 0.3, dist * 0.3);

        const x1 = x0 + dx / 3 + nx * deflect1;
        const y1 = y0 + dy / 3 + ny * deflect1;
        const x2 = x0 + dx * 2 / 3 + nx * deflect2;
        const y2 = y0 + dy * 2 / 3 + ny * deflect2;

        for (let i = 1; i <= steps; i++) {
            const t = i / steps;
            const mt = 1 - t;

            // 三次贝塞尔插值
            const bx = mt * mt * mt * x0 + 3 * mt * mt * t * x1 + 3 * mt * t * t * x2 + t * t * t * x3;
            const by = mt * mt * mt * y0 + 3 * mt * mt * t * y1 + 3 * mt * t * t * y2 + t * t * t * y3;

            // 抖动量：最后 20% 步骤线性收敛至 0，确保落点精准
            const jitterScale = t < 0.8 ? 1.0 : (1.0 - (t - 0.8) / 0.2);
            const jx = i < steps ? this.rand(-1.5, 1.5) * jitterScale : 0;
            const jy = i < steps ? this.rand(-1.5, 1.5) * jitterScale : 0;

            await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
                type: 'mouseMoved',
                x: Math.round(bx + jx),
                y: Math.round(by + jy),
                button: 'none',
                modifiers: 0,
            });

            if (i < steps) await this.sleepMs(stepDelayMs);
        }
    }

    // ─── 拟人滚轮（WIKI-HumanWheel-Design.md §4.2）────────────────────────

    /** 参考单格滚轮量级（CSS 像素）；与 |deltaY| 一起推导事件次数 N */
    private static readonly WHEEL_D_REF = 100;
    private static readonly WHEEL_N_MIN = 3;
    private static readonly WHEEL_N_MAX = 200;
    /** 每步滚轮前指针相对目标点的轻微抖动（CSS 像素），模拟持握微动 */
    private static readonly WHEEL_JITTER_X = 4;
    private static readonly WHEEL_JITTER_Y = 3;

    /**
     * 在视口 (x,y) 注入多段 wheel，总增量为 (deltaX, deltaY)；步数与每步增量带随机，末步收齐残差。
     */
    private async mouseWheelSequence(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await this.cdp.ensureAttached(tabId);

        const x = Math.round(req.x as number);
        const y = Math.round(req.y as number);
        const totalDeltaX = Number(req.deltaX ?? 0);
        const totalDeltaY = Number(req.deltaY ?? 0);

        if (!Number.isFinite(totalDeltaX) || !Number.isFinite(totalDeltaY)) {
            return { success: false, error: 'deltaX and deltaY must be finite numbers' };
        }
        if (totalDeltaX === 0 && totalDeltaY === 0) {
            return { success: false, error: 'deltaX and deltaY cannot both be zero' };
        }

        const absTotal = Math.hypot(totalDeltaX, totalDeltaY);
        let n = Math.round(absTotal / CdpInterface.WHEEL_D_REF);
        n = Math.max(CdpInterface.WHEEL_N_MIN, Math.min(CdpInterface.WHEEL_N_MAX, n));

        const weights: number[] = [];
        for (let i = 0; i < n; i++) {
            weights.push(this.rand(0.65, 1.35));
        }
        const sumW = weights.reduce((a, b) => a + b, 0);

        const deltasX: number[] = [];
        const deltasY: number[] = [];
        let accX = 0;
        let accY = 0;
        for (let i = 0; i < n - 1; i++) {
            const w = weights[i] / sumW;
            const stepX = totalDeltaX * w;
            const stepY = totalDeltaY * w;
            deltasX.push(stepX);
            deltasY.push(stepY);
            accX += stepX;
            accY += stepY;
        }
        deltasX.push(totalDeltaX - accX);
        deltasY.push(totalDeltaY - accY);

        for (let i = 0; i < n; i++) {
            const deltaX = Math.round(deltasX[i]);
            const deltaY = Math.round(deltasY[i]);
            await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
                type: 'mouseWheel',
                x,
                y,
                deltaX,
                deltaY,
                modifiers: 0,
                pointerType: 'mouse',
            });
            this.mousePos.set(tabId, { x, y });
            if (i < n - 1) {
                await this.sleepMs(this.rand(8, 24));
            }
        }

        return { success: true, data: { eventCount: n } };
    }

    // ─── 键盘实现 ────────────────────────────────────────────────────────

    private async keyboardType(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        for (const char of String(req.text)) {
            await this.cdp.sendCommand(tabId, 'Input.insertText', { text: char });
        }
        return { success: true };
    }

    private async keyboardPress(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const key = req.key as string;
        await this.cdp.sendCommand(tabId, 'Input.dispatchKeyEvent', { type: 'keyDown', key });
        await this.cdp.sendCommand(tabId, 'Input.dispatchKeyEvent', { type: 'keyUp', key });
        return { success: true };
    }

    private async keyboardDown(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await this.cdp.sendCommand(tabId, 'Input.dispatchKeyEvent', { type: 'keyDown', key: req.key });
        return { success: true };
    }

    private async keyboardUp(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await this.cdp.sendCommand(tabId, 'Input.dispatchKeyEvent', { type: 'keyUp', key: req.key });
        return { success: true };
    }

    // ─── 截图实现 ────────────────────────────────────────────────────────

    private async screenshot(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const params: Record<string, any> = {
            format: req.format ?? 'png',
            quality: req.quality,
        };
        // clip: { x, y, width, height, scale? } — 截取页面局部区域（提升速度、降低数据量）
        if (req.clip) {
            params.clip = { scale: 1, ...req.clip };
        }
        const result = await this.cdp.sendCommand(tabId, 'Page.captureScreenshot', params);
        return { success: true, data: result.data };
    }

    private async screenshotRect(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const result = await this.cdp.sendCommand(tabId, 'Page.captureScreenshot', {
            format: req.format ?? 'png',
            quality: req.quality,
            clip: { x: req.x, y: req.y, width: req.width, height: req.height, scale: 1 },
        });
        return { success: true, data: result.data };
    }

    // ─── Viewport 控制 ──────────────────────────────────────────────────

    /**
     * 设置视口尺寸，强制 Chrome 渲染完整页面（全页截图前调用）。
     * 对应 CDP: Emulation.setDeviceMetricsOverride
     */
    private async setViewport(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await this.cdp.sendCommand(tabId, 'Emulation.setDeviceMetricsOverride', {
            width: req.width as number,
            height: req.height as number,
            deviceScaleFactor: (req.deviceScaleFactor as number) ?? 1,
            mobile: (req.mobile as boolean) ?? false,
        });
        return { success: true };
    }

    /**
     * 恢复默认视口（截图完成后调用）。
     * 对应 CDP: Emulation.clearDeviceMetricsOverride
     */
    private async clearViewport(tabId: number): Promise<CdpInterfaceResponse> {
        await this.cdp.sendCommand(tabId, 'Emulation.clearDeviceMetricsOverride', {});
        return { success: true };
    }

    // ─── HTTP 实现 ───────────────────────────────────────────────────────

    private async httpFetch(req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const resp = await fetch(req.url, {
            method: req.method ?? 'GET',
            headers: req.headers,
            body: req.body,
        });
        const body = await resp.text();
        const headers: Record<string, string> = {};
        resp.headers.forEach((v, k) => { headers[k] = v; });
        return { success: true, data: { status: resp.status, headers, body } };
    }

    // ─── 标签页管理实现 ──────────────────────────────────────────────────

    private async tabCreate(req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const active = req.active ?? false;

        // 创建标签页前预注入 Cookie（议题一方案 A + 议题二方案 B：任务脚本 API 也支持）。
        // 严格模式：失败则抛出，由 handle() 统一捕获返回 { success: false, error }。
        if (Array.isArray(req.cookies) && req.cookies.length > 0 && req.url) {
            await injectCookies(req.url as string, req.cookies as CookieToSet[]);
        }

        if (req.newWindow) {
            const win = await browser.windows.create({
                url: req.url,
                type: 'normal',
                state: 'normal',
                focused: active,
            });
            const tabId = win?.tabs?.[0]?.id;
            if (!tabId) throw new Error('tabCreate: failed to create new window');
            // 新 Tab 无历史鼠标位置，清除旧状态（若有），getMousePos 将返回视口中心默认值
            this.mousePos.delete(tabId);
            return { success: true, data: { tabId, windowId: win.id } };
        }

        const tab = await browser.tabs.create({ url: req.url, active });
        const tabId = tab.id;
        if (tabId === undefined) throw new Error('tabCreate: failed to create new tab');
        this.mousePos.delete(tabId);
        return { success: true, data: { tabId } };
    }

    private async tabClose(req: CdpInterfaceRequest, senderTabId: number): Promise<CdpInterfaceResponse> {
        const targetId = req.tabId ?? senderTabId;
        const delayMs = typeof req.delayMs === 'number' ? req.delayMs : 0;
        console.log(`[tabClose] targetId=${targetId} delayMs=${delayMs} senderTabId=${senderTabId}`);
        if (delayMs > 0) {
            // 延迟模式：立即 ACK，后台异步延时关闭。
            // 这样即使关闭的是调用方自己（targetId === senderTabId），
            // 脚本也能先收到响应、tab 在 delayMs 后再销毁。
            console.log(`[tabClose] schedule close of ${targetId} in ${delayMs}ms (async, fire-and-forget)`);
            setTimeout(() => {
                console.log(`[tabClose] delayed forceCloseTab ${targetId}`);
                this.cdp.forceCloseTab(targetId)
                    .then(() => {
                        this.mousePos.delete(targetId);
                        console.log(`[tabClose] delayed closed ${targetId}`);
                    })
                    .catch((e) => {
                        console.error(`[tabClose] delayed close failed for ${targetId}:`, e);
                    });
            }, delayMs);
            return { success: true };
        }
        console.log(`[tabClose] forceCloseTab ${targetId}`);
        await this.cdp.forceCloseTab(targetId);
        this.mousePos.delete(targetId);
        console.log(`[tabClose] closed ${targetId}`);
        return { success: true };
    }

    private async tabList(): Promise<CdpInterfaceResponse> {
        const tabs = await browser.tabs.query({});
        const data = tabs.map((t) => ({ tabId: t.id, url: t.url ?? '', title: t.title ?? '' }));
        return { success: true, data };
    }

    private async tabActivate(req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await browser.tabs.update(req.tabId, { active: true });
        // 切换 Tab 后鼠标位置重置（新 Tab 上的历史位置不可信），由 getMousePos 返回默认值
        this.mousePos.delete(req.tabId ?? 0);
        return { success: true };
    }

    // ─── Cookie 管理实现 ─────────────────────────────────────────────────

    private async cookiesGet(req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        const url = req.url as string;
        const domain = req.domain as string | undefined;
        const names = req.names as string[] | undefined;

        // URL 精确查询
        let cookies = await chrome.cookies.getAll({ url });

        // Domain 补充查询 + 合并去重（name+domain+path 作为复合 key，url 查询优先）
        if (domain) {
            const domainCookies = await chrome.cookies.getAll({ domain });
            const urlKeys = new Set(cookies.map(c => `${c.name}|${c.domain}|${c.path}`));
            for (const c of domainCookies) {
                if (!urlKeys.has(`${c.name}|${c.domain}|${c.path}`)) {
                    cookies.push(c);
                }
            }
        }

        // names 白名单过滤
        if (names?.length) {
            cookies = cookies.filter(c => names.includes(c.name));
        }

        return { success: true, data: cookies };
    }

    // ─── 网络日志实现 ────────────────────────────────────────────────────

    private async networkLogsInit(tabId: number): Promise<CdpInterfaceResponse> {
        await this.cdp.ensureAttached(tabId);
        await this.cdp.sendCommand(tabId, 'Network.enable', {});
        return { success: true };
    }

    private networkLogsGet(tabId: number, req: CdpInterfaceRequest): CdpInterfaceResponse {
        const data = this.cdp.getNetworkLogs(tabId, {
            filter: req.filter,
            limit: req.limit,
            offset: req.offset,
            groupByRequest: req.groupByRequest,
        });
        return { success: true, data };
    }

    private async networkLogsClose(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await this.cdp.sendCommand(tabId, 'Network.disable', {});
        if (req.clear) this.cdp.clearNetworkLogs(tabId);
        return { success: true };
    }

    // ─── 控制台日志实现 ──────────────────────────────────────────────────

    private async consoleLogsInit(tabId: number): Promise<CdpInterfaceResponse> {
        await this.cdp.ensureAttached(tabId);
        await this.cdp.sendCommand(tabId, 'Runtime.enable', {});
        return { success: true };
    }

    private consoleLogsGet(tabId: number, req: CdpInterfaceRequest): CdpInterfaceResponse {
        const data = this.cdp.getConsoleLogs(tabId, {
            filter: req.filter,
            limit: req.limit,
            offset: req.offset,
        });
        return { success: true, data };
    }

    private consoleLogsClose(tabId: number): CdpInterfaceResponse {
        this.cdp.clearConsoleLogs(tabId);
        return { success: true };
    }

    // ─── 源码搜索实现 ────────────────────────────────────────────────────

    private async grepSource(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
        await this.cdp.ensureAttached(tabId);

        const query: string = req.query as string;
        const caseSensitive: boolean = (req.caseSensitive as boolean) ?? false;
        const isRegex: boolean = (req.isRegex as boolean) ?? false;

        // 在页面上下文中通过 fetch() 获取资源内容并搜索。
        // 不依赖 CDP Page 域（需要 Page.enable 在加载前启用），
        // 直接在页面 JS 上下文中运行，适用于所有已加载的同源资源。
        const opts = JSON.stringify({ query, caseSensitive, isRegex });
        const expression = [
            '(async () => {',
            '  const {query,caseSensitive,isRegex} = ' + opts + ';',
            '  const urls = [location.href, ...performance.getEntriesByType("resource").map(r => r.name)];',
            '  let re;',
            '  try {',
            '    re = isRegex',
            '      ? new RegExp(query, caseSensitive ? "g" : "gi")',
            '      : new RegExp(query.replace(/[.*+?^${}()|[\\]\\\\]/g, "\\\\$&"), caseSensitive ? "g" : "gi");',
            '  } catch(e) { return JSON.stringify({data:[]}); }',
            '  const results = [];',
            '  for (const url of urls) {',
            '    try {',
            '      const res = await fetch(url, {cache:"force-cache"});',
            '      if (!res.ok) continue;',
            '      const text = await res.text();',
            '      const lines = text.split("\\n");',
            '      const matches = [];',
            '      lines.forEach((line, idx) => { re.lastIndex=0; if(re.test(line)) matches.push({lineNumber:idx+1,lineContent:line.slice(0,200)}); });',
            '      if (matches.length > 0) results.push({url, matchCount:matches.length, matches});',
            '    } catch {}',
            '  }',
            '  return JSON.stringify({data:results});',
            '})()',
        ].join('\n');

        const evalRes = await this.cdp.sendCommand(tabId, 'Runtime.evaluate', {
            expression,
            returnByValue: true,
            awaitPromise: true,
        });

        try {
            const parsed = JSON.parse(evalRes?.result?.value ?? '{"data":[]}');
            return { success: true, data: parsed.data ?? [] };
        } catch {
            return { success: true, data: [] };
        }
    }

    // ─── 持久化任务：检查点保存 ──────────────────────────────────────────

    private saveCheckpoint(senderTabId: number, req: CdpInterfaceRequest): CdpInterfaceResponse {
        if (!this.taskRegistry) {
            return { success: false, error: 'TaskRegistry not available' };
        }
        const taskId = req.taskId as string;
        if (!taskId) {
            return { success: false, error: 'taskId is required' };
        }
        this.taskRegistry.updateCheckpoint(senderTabId, taskId, req.checkpoint);
        return { success: true };
    }
}

// ─── 辅助：手动文本搜索（grepSource 降级路径） ─────────────────────────────

interface GrepMatch {
    lineNumber: number;
    lineContent: string;
}

function grepText(text: string, query: string, caseSensitive: boolean, isRegex: boolean): GrepMatch[] {
    const lines = text.split('\n');
    const matches: GrepMatch[] = [];
    let re: RegExp;

    try {
        re = isRegex
            ? new RegExp(query, caseSensitive ? 'g' : 'gi')
            : new RegExp(query.replace(/[.*+?^${}()|[\]\\]/g, '\\$&'), caseSensitive ? 'g' : 'gi');
    } catch {
        return [];
    }

    lines.forEach((line, idx) => {
        re.lastIndex = 0;
        if (re.test(line)) {
            matches.push({ lineNumber: idx + 1, lineContent: line.slice(0, 200) });
        }
    });
    return matches;
}
