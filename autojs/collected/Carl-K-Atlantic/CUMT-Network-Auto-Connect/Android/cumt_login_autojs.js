/**
 * ============================================================================
 *  中国矿业大学 CUMT_Stu 校园网 一键自动登录  (AutoJs6 纯 HTTP 版)
 *  无需浏览器、无需无障碍服务、无需 Root
 *  协议与电脑端 cumt_login.py 完全一致，已在真实网关闭环验证：
 *    1) 访问认证页，建立会话 Cookie（识别身份的关键），并尝试解析 IP(v4ip)/MAC(olmac)
 *    2) 带 Cookie 调用 eportal 登录接口(c=Portal&a=login)，提交 学号+运营商后缀 + 密码；
 *       MAC 非必须，页面没有就用 000000000000（浏览器自身的兜底逻辑）
 *    3) 用 generate_204 探测确认联网；成功/已在线时不震动、不回桌面，
 *       直接关闭控制台悬浮窗并退出 App；仅失败时才震动提示并弹出控制台
 * ============================================================================
 */

// ======================== 配置区（一般只改这里） ============================
var CONFIG = {
    userId:   "00000000",            // 纯学号（运营商后缀由下面 isp 追加）
    password: "000000",             // 融合门户密码
    isp:      "",                   // 移动=@cmcc 电信=@telecom 联通=@unicom 校园网=""
    portal:   "http://10.2.5.251", // 认证服务器
    checkUrls: [                    // 返回 204 即视为已联网
        "http://connect.rom.miui.com/generate_204",
        "http://204.ustclug.org/"
    ],
    retry: 3,                       // 登录失败后的重试次数
    mac: ""                         // 留空自动获取；若始终取不到可手动填 12 位 MAC（无冒号）
};
// ===========================================================================

// 本地存储（缓存 MAC，掉线瞬间页面可能缺 olmac 字段时兜底）
var storage = storages.create("cumt_login");

// Cookie 管理（确保门户页会话传递到登录接口）
var _cookies = {};


/* --------------------------------- 工具函数 -------------------------------- */

function log(msg) {
    console.log("[CUMT] " + msg);
    toast(msg);
}

function enc(s) {
    return java.net.URLEncoder.encode(String(s), "UTF-8");
}

// 兼容不同 AutoJs/Auto.js 版本：statusCode 有的版本是属性、有的是函数
function codeOf(r) {
    try {
        if (typeof r.statusCode === "function") return r.statusCode();
        return r.statusCode;
    } catch (e) {
        return 0;
    }
}

// 从 Set-Cookie 响应头提取键值
function parseSetCookie(sc) {
    if (!sc) return;
    var parts = String(sc).split(";");
    var nv = parts[0].trim();
    var eq = nv.indexOf("=");
    if (eq > 0) {
        _cookies[nv.substring(0, eq).trim()] = nv.substring(eq + 1).trim();
    }
}

// 拼接 Cookie 请求头
function cookieHeader() {
    var parts = [];
    for (var k in _cookies) { parts.push(k + "=" + _cookies[k]); }
    return parts.length ? parts.join("; ") : null;
}

// 统一 HTTP GET：自动带 Cookie + 提取响应 Set-Cookie
function httpGet(url, timeout, referer) {
    var headers = {
        "User-Agent": "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/126.0.0.0 Mobile Safari/537.36"
    };
    if (referer) headers["Referer"] = referer;
    var ck = cookieHeader();
    if (ck) headers["Cookie"] = ck;

    var r = http.get(url, { timeout: timeout || 8000, headers: headers });

    // 手动提取 Set-Cookie（兼容 AutoJs6 各版本：对象/Headers 类/直接取值）
    try {
        var h = r.headers;
        var raw = null;
        if (h) {
            // 普通对象形式：{ "set-cookie": "..." }
            if (h["set-cookie"] !== undefined) {
                raw = h["set-cookie"];
            } else if (h["Set-Cookie"] !== undefined) {
                raw = h["Set-Cookie"];
            } else if (typeof h.get === "function") {
                raw = h.get("Set-Cookie");   // okhttp Headers 形式
            } else {
                for (var key in h) {
                    if (key.toLowerCase() === "set-cookie") { raw = h[key]; break; }
                }
            }
        }
        if (raw) {
            var arr = Array.isArray(raw) ? raw : String(raw).split(/,(?=[^;]+=)/);
            for (var i = 0; i < arr.length; i++) { parseSetCookie(arr[i]); }
        }
    } catch (e) {}
    return r;
}

// 判断当前是否已联网（任一探测地址返回 204 即在线）
function isOnline() {
    for (var i = 0; i < CONFIG.checkUrls.length; i++) {
        try {
            var r = httpGet(CONFIG.checkUrls[i], 4000);
            if (r && codeOf(r) === 204) return true;
        } catch (e) {}
    }
    return false;
}

/**
 * 从认证页解析服务器视角的本机 IP 和真实 MAC。
 * 刚掉线/注销的瞬间页面可能短暂缺字段，因此重试多次；
 * 仍取不到则用上次缓存的 MAC；再不行把原始页面存盘供排查。
 */
function getPortalInfo() {
    var ip = null, mac = null;

    // 手动配置优先
    if (CONFIG.mac && /^[0-9a-fA-F]{12}$/.test(CONFIG.mac)) {
        mac = CONFIG.mac.toLowerCase();
        console.log("[CUMT] 使用手动配置 MAC：" + mac);
    }

    var lastHtml = "", lastStatus = 0, lastLen = 0;
    for (var attempt = 0; attempt < 5; attempt++) {
        try {
            // 加随机参数防止任何中间层/浏览器缓存旧页面
            var url = CONFIG.portal + "/?_=" + new Date().getTime();
            var r = httpGet(url, 8000);
            lastStatus = codeOf(r);
            lastHtml = r.body.string();
            lastLen = lastHtml.length;

            // IP：兼容多种页面变体的写法（单/双引号）
            var m = lastHtml.match(/v4ip\s*=\s*['"]([\d.]+)['"]/)
                 || lastHtml.match(/v46ip\s*=\s*['"]([\d.]+)['"]/)
                 || lastHtml.match(/wlanuserip=([\d.]+)/i)
                 || lastHtml.match(/ss5\s*=\s*['"]([\d.]+)['"]/);
            if (m && m[1].indexOf("10.") === 0) ip = m[1];

            // MAC：同样兼容多种写法；只在未手动配置时解析
            if (!mac) {
                m = lastHtml.match(/olmac6?\s*=\s*['"]([0-9A-Fa-f]{12})['"]/)
                 || lastHtml.match(/['"]mac['"]\s*:\s*['"]([0-9A-Fa-f]{12})['"]/)
                 || lastHtml.match(/[?&]mac=([0-9A-Fa-f]{12})/i)
                 || lastHtml.match(/user_?mac['"]?\s*[:=]\s*['"]([0-9A-Fa-f]{12})['"]/i);
                if (m) {
                    mac = m[1].toLowerCase();
                    storage.put("mac", mac);
                    break;
                }
            } else {
                break;   // 已有手动 MAC，只需确保拿到 IP
            }
        } catch (e) {
            console.log("[CUMT] 访问认证页失败(" + (attempt + 1) + ")：" + e);
        }
        if (attempt < 4) sleep(1000);
    }

    // 页面始终没给 MAC：优先用缓存的；再没有就用全零
    // （页面自带 a41.js 的兜底逻辑：ss4 → olmac → '000000000000'，
    //   实测：只要先访问门户页拿到会话 Cookie，全零 MAC 一样认证成功）
    if (!mac) {
        var cached = storage.get("mac");
        if (cached && /^[0-9a-f]{12}$/.test(cached)) {
            mac = cached;
            console.log("[CUMT] 使用缓存 MAC：" + mac);
        } else {
            mac = "000000000000";
            console.log("[CUMT] 页面未提供 MAC，按浏览器默认使用全零（靠会话Cookie识别）");
        }
    }

    // IP 兜底：读本机 WiFi IP
    if (!ip) {
        try {
            var wm = context.getSystemService(context.WIFI_SERVICE);
            var n = wm.getConnectionInfo().getIpAddress();
            if (n) {
                ip = (n & 0xff) + "." + ((n >> 8) & 0xff) + "." +
                     ((n >> 16) & 0xff) + "." + ((n >>> 24) & 0xff);
            }
        } catch (e) {}
    }

    return { ip: ip, mac: mac };
}

/**
 * 调用 eportal 登录接口。
 * 关键参数：c=Portal, a=login（缺失会被 302 跳转，认证不生效）
 *           wlan_user_mac 可为全零（页面自身兜底值），会话 Cookie 才是识别关键
 * 返回 { ok, msg }，但 ok 仅供参考，成败一律以随后的 204 探测为准。
 */
function doLogin(ip, mac) {
    var ts = new Date().getTime();
    var account = CONFIG.userId + CONFIG.isp;   // 例如 00000000@cmcc

    var url = CONFIG.portal + ":801/eportal/?c=Portal&a=login" +
        "&callback=dr" + ts +
        "&login_method=1" +
        "&wlan_user_ip=" + enc(ip) +
        "&wlan_user_ipv6=" +
        "&wlan_user_mac=" + enc(mac || "") +
        "&wlan_ac_ip=" +
        "&wlan_ac_name=" +
        "&portal_type=1" +
        "&jsVersion=3.0" +
        "&user_account=" + enc(account) +
        "&user_password=" + enc(CONFIG.password) +
        "&_=" + ts;

    try {
        var r = httpGet(url, 8000, CONFIG.portal + "/");
        var txt = r.body.string();
        console.log("[CUMT] 服务器返回：" + txt.substring(0, 150));

        // 正常返回 JSONP：dr...({"result":"1","msg":"认证成功"})
        try {
            var jsonStr = txt.substring(txt.indexOf("(") + 1, txt.lastIndexOf(")"));
            var data = JSON.parse(jsonStr);
            return { ok: String(data.result) === "1", msg: String(data.msg || "") };
        } catch (e) {}

        // 可能是 302 跳转的 HTML（认证仍可能在服务端生效，以 204 探测为准）
        if (/<!doctype|<html/i.test(txt.substring(0, 200))) {
            return { ok: false, msg: "服务器返回网页，以连通性为准" };
        }
        if (/"result"\s*:\s*"?1"?/.test(txt)) {
            return { ok: true, msg: "认证成功" };
        }
        return { ok: false, msg: txt.substring(0, 80) };
    } catch (e) {
        return { ok: false, msg: "请求失败：" + e };
    }
}


/* ---------------------------------- 主流程 --------------------------------- */

// 成功/已在线：静默关闭应用——关闭控制台悬浮窗，不震动、不回桌面，直接结束进程
function closeApp() {
    try { console.hide(); } catch (e) {}   // 关闭图中的“main”控制台悬浮窗
    sleep(300);
    try {
        java.lang.System.exit(0);          // 打包成 APK 时：结束 App 自身进程
    } catch (e) {}
    exit();                                 // 兜底：结束脚本
}

// 失败：Toast + 震动提示，并弹出控制台悬浮窗保留日志供排查
function failApp(msg) {
    log(msg);
    try { device.vibrate([0, 300, 150, 300]); } catch (e) {}
    try { console.show(); } catch (e) {}
    sleep(2000);
    exit();
}

function main() {
    // 注意：启动时不调用 console.show()，避免成功后留下悬浮窗；仅失败时才弹出

    console.log("[CUMT] 开始检测网络...");

    // 0) 已在线：静默关闭应用
    if (isOnline()) {
        console.log("[CUMT] 已联网，无需登录");
        closeApp();
    }

    // 1) 获取本机 IP 和真实 MAC
    var info = getPortalInfo();
    if (!info.ip) {
        failApp("获取IP失败：请确认已连接 CUMT_Stu");
    }
    // 统一去掉 MAC 里的冒号/横杠（与页面 a41.js 的 replace(/[\-:]/g,'') 一致）
    if (info.mac) info.mac = info.mac.replace(/[\-:]/g, "");
    console.log("[CUMT] IP=" + info.ip + "  MAC=" + info.mac +
                "  账号=" + CONFIG.userId + CONFIG.isp);

    // 2) 登录（带重试，成败以 204 探测为准）
    var success = false;
    for (var i = 1; i <= CONFIG.retry; i++) {
        log("第 " + i + " 次登录...");
        var res = doLogin(info.ip, info.mac);

        // 最多等 10 秒确认是否真正联网
        for (var w = 0; w < 10; w++) {
            if (isOnline()) { success = true; break; }
            sleep(1000);
        }
        if (success) break;

        console.log("[CUMT] 未成功：" + res.msg);
        sleep(2000);
    }

    // 3) 结果处理：成功静默关闭应用；失败才震动提示并保留控制台
    if (success) {
        console.log("[CUMT] 登录成功，已联网");
        closeApp();
    } else {
        failApp("登录失败：请核对密码/运营商或设备数");
    }
}

main();
