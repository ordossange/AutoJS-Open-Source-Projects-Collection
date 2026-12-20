/** 任务脚本通过 Content Script 中继发往 Background 的 CDP 接口请求格式 */
export interface CdpInterfaceRequest {
    type: string;
    tabId?: number;
    [key: string]: any;
}

/** Background 返回给任务脚本的 CDP 接口响应格式 */
export interface CdpInterfaceResponse {
    success: boolean;
    data?: any;
    error?: string;
}

// ──────────────────────────────────────────────
// 鼠标接口类型
// ──────────────────────────────────────────────

export interface MouseClickRequest extends CdpInterfaceRequest {
    type: 'cdp_mouse_click';
    x: number;
    y: number;
    button?: 'left' | 'right' | 'middle';
    clickCount?: number;
}

export interface MouseMoveRequest extends CdpInterfaceRequest {
    type: 'cdp_mouse_move';
    x: number;
    y: number;
    /**
     * 轨迹模拟模式：
     *   'none'   — 不模拟，直接移动到目标（单条 CDP 命令）
     *   'bezier' — 三次贝塞尔曲线 + 随机抖动，模拟真实人类鼠标轨迹
     * 接口层默认 'none'；任务脚本 hover() 默认覆盖为 'bezier'。
     */
    simulate?: 'none' | 'bezier';
    /**
     * bezier 模式：每个插值步骤之间的延迟毫秒数（默认 8ms）。
     * 建议范围 6–12ms（约 80–160fps，贴近人类鼠标事件频率）。
     */
    stepDelayMs?: number;
}

export interface MouseDblClickRequest extends CdpInterfaceRequest {
    type: 'cdp_mouse_dblclick';
    x: number;
    y: number;
}

/**
 * 拟人滚轮序列：Background 内多次 Input.dispatchMouseEvent（type: mouseWheel），步数由合成增量推导，用户不可指定 steps。
 * deltaX / deltaY 至少其一非 0；可组合表示斜向滚轮。详见 WIKI-HumanWheel-Design.md。
 */
export interface MouseWheelSequenceRequest extends CdpInterfaceRequest {
    type: 'cdp_mouse_wheel_sequence';
    x: number;
    y: number;
    /** 总横向滚动增量（与 WheelEvent：正值通常表示向右滚动） */
    deltaX?: number;
    /** 总竖向滚动增量（正值通常表示向下滚动） */
    deltaY?: number;
}

// ──────────────────────────────────────────────
// 键盘接口类型
// ──────────────────────────────────────────────

export interface KeyboardTypeRequest extends CdpInterfaceRequest {
    type: 'cdp_keyboard_type';
    text: string;
}

export interface KeyboardPressRequest extends CdpInterfaceRequest {
    type: 'cdp_keyboard_press' | 'cdp_keyboard_down' | 'cdp_keyboard_up';
    key: string;
}

// ──────────────────────────────────────────────
// 截图接口类型
// ──────────────────────────────────────────────

export interface ScreenshotRequest extends CdpInterfaceRequest {
    type: 'cdp_screenshot';
    format?: 'png' | 'jpeg';
    quality?: number;
    /** 截取超出视口的内容（需配合 clip 指定完整页面尺寸）。
     *  注意：视口外内容必须已被 Chrome 渲染，否则仍为灰色背景。
     *  推荐先用 setViewport 扩大视口再截图。 */
    captureBeyondViewport?: boolean;
    clip?: { x: number; y: number; width: number; height: number; scale?: number };
}

export interface ScreenshotRectRequest extends CdpInterfaceRequest {
    type: 'cdp_screenshot_rect';
    x: number;
    y: number;
    width: number;
    height: number;
    format?: 'png' | 'jpeg';
    quality?: number;
}

// ──────────────────────────────────────────────
// 标签页管理接口类型
// ──────────────────────────────────────────────

export interface TabCreateRequest extends CdpInterfaceRequest {
    type: 'tab_create';
    url: string;
    /** 是否在新窗口中打开，默认 false */
    newWindow?: boolean;
    /** 新标签页/窗口是否激活（前台显示），默认 false */
    active?: boolean;
}

export interface TabCloseRequest extends CdpInterfaceRequest {
    type: 'tab_close';
    tabId?: number;
}

export interface TabListRequest extends CdpInterfaceRequest {
    type: 'tab_list';
}

export interface TabActivateRequest extends CdpInterfaceRequest {
    type: 'tab_activate';
    tabId: number;
}

// ──────────────────────────────────────────────
// Viewport 控制接口类型
// ──────────────────────────────────────────────

export interface SetViewportRequest extends CdpInterfaceRequest {
    type: 'cdp_set_viewport';
    width: number;
    height: number;
    deviceScaleFactor?: number;  // 默认 1
    mobile?: boolean;            // 默认 false
}

export interface ClearViewportRequest extends CdpInterfaceRequest {
    type: 'cdp_clear_viewport';
}

// ──────────────────────────────────────────────
// Cookie 管理接口类型
// ──────────────────────────────────────────────

export interface CookiesGetRequest extends CdpInterfaceRequest {
    type: 'cookies_get';
    /** 精确 URL 查询（必填，按 domain/path/secure 过滤，与 HTTP 请求行为一致） */
    url: string;
    /** 可选 Domain 补充查询（如 ".onestream.live"），结果与 url 查询合并去重 */
    domain?: string;
    /** 可选名称白名单，只返回名称在列表中的 Cookie；不传则返回全部匹配项 */
    names?: string[];
}

// ──────────────────────────────────────────────
// HTTP 接口类型
// ──────────────────────────────────────────────

export interface HttpFetchRequest extends CdpInterfaceRequest {
    type: 'http_fetch';
    url: string;
    method?: string;
    headers?: Record<string, string>;
    body?: string;
}
