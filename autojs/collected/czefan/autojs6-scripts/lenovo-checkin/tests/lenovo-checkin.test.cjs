const test = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");

const script = fs.readFileSync(path.join(__dirname, "../lenovo-checkin.js"), "utf8");
const definitions = script.replace(/\nrunLenovoSign\(\);\s*$/, "\n");
assert.notEqual(definitions, script, "测试必须去掉脚本自动启动入口");
const template = fs.readFileSync(path.join(__dirname, "../.env.example"), "utf8");
const APP = "com.lenovo.club.app";

function harness(options = {}) {
    const actions = [], logs = [], workers = [];
    let clock = 0, envReads = 0, foreground = APP, scene = options.scene || "home";
    let locked = !!options.locked, screenOn = options.screenOn !== false;
    let a11y = options.a11y !== false, ad = !!options.ad;
    let presses = 0, pinCommands = 0, fileReleased = false;
    const env = options.env === undefined ? "" : options.env;

    function node(data = {}) {
        return {
            packageName: () => data.package || APP,
            visibleToUser: () => data.visible !== false,
            enabled: () => data.enabled !== false,
            clickable: () => data.clickable !== false,
            bounds: () => data.bounds || { left: 500, top: 900, right: 700, bottom: 1000 },
            parent: () => data.parent || null,
            text: () => data.text || "",
            desc: () => data.desc || "",
            click() {
                actions.push(["nodeClick", data.name || data.text || data.id]);
                if (data.stale) throw new Error("stale node");
                if (data.onClick) data.onClick();
                return data.clickResult !== false;
            }
        };
    }

    function nodes() {
        if (options.nodes) return options.nodes();
        const list = [];
        if (ad) list.push({ id: APP + ":id/iv_advertise_cancel", name: "ad", onClick: () => { ad = false; } });
        if (scene === "home") list.push({ text: "我的", onClick: () => { scene = "mine"; } });
        if (scene === "mine") list.push({ id: APP + ":id/img_sign", onClick: () => { scene = "ready"; } });
        if (scene === "ready") list.push({
            id: APP + ":id/img_do_sign",
            clickResult: !options.clickFails,
            onClick: () => { if (!options.clickFails) scene = options.popupOnly ? "popup" : "signed"; }
        });
        if (scene === "signed") list.push({ id: APP + ":id/tv_signed_open", text: "展开详情" });
        if (scene === "popup") list.push({ text: "已连续签到 3 天" });
        return list;
    }

    function selector(kind, value) {
        let requiredPackage = null, visible = null;
        return {
            packageName(pkg) { requiredPackage = pkg; return this; },
            visibleToUser(flag) { visible = flag; return this; },
            findOnce() {
                const found = nodes().find(data => {
                    if (requiredPackage && (data.package || APP) !== requiredPackage) return false;
                    if (visible === true && data.visible === false) return false;
                    const candidate = data[kind.replace("Matches", "")] || "";
                    return kind.endsWith("Matches") ? value.test(candidate) : candidate === value;
                });
                return found ? node(found) : null;
            }
        };
    }

    const sandbox = {
        console: Object.fromEntries(["log", "warn", "error", "info"].map(key => [key, (...args) => logs.push(args.join(" "))])),
        process: { env: options.processEnv || {} },
        files: {
            cwd: () => "/wrong-directory",
            join: (...parts) => parts.join("/"),
            exists: file => file === "/scripts/.env" && options.env !== undefined,
            read: () => { envReads++; return env; }
        },
        engines: { myEngine: () => ({
            getSourceDirectory: () => "/scripts",
            forceStop: () => { actions.push(["forceStop"]); }
        }) },
        events: { on: (name, handler) => { sandbox.exitHandler = handler; } },
        java: {
            lang: { System: { getenv: () => null } },
            io: { RandomAccessFile: function () {
                actions.push(["lockFileOpen"]);
                this.getChannel = () => ({
                    tryLock() {
                        if (options.duplicate) return null;
                        return { release() { fileReleased = true; } };
                    },
                    close() {}
                });
                this.close = () => {};
            } }
        },
        android: {
            os: { SystemClock: { elapsedRealtime: () => clock } },
            content: { Context: { KEYGUARD_SERVICE: "keyguard" } }
        },
        context: {
            getPackageName: () => "org.autojs.autojs6",
            getSystemService: () => ({
                isKeyguardLocked: () => locked,
                isKeyguardSecure: () => options.secure !== false
            })
        },
        auto: { isRunning: () => a11y, service: null },
        automator: { lockScreen() {
            actions.push(["lockScreen"]);
            if (!options.lockFails) screenOn = false;
            return true;
        } },
        threads: {
            atomic(initial) {
                let value = initial;
                return { get: () => new Number(value), set: next => { value = Number(next); } };
            },
            start(fn) {
                const worker = { fn, alive: true, isAlive() { return this.alive; }, interrupt() { this.alive = false; } };
                workers.push(worker);
                return worker;
            }
        },
        device: {
            width: options.width || 1200, height: options.height || 2000,
            isScreenPortrait: () => options.portrait !== false,
            isScreenOn: () => screenOn,
            wakeUpIfNeeded() { actions.push(["wake"]); screenOn = true; },
            keepScreenOn() { actions.push(["keepAwake"]); },
            cancelKeepingAwake() { actions.push(["releaseAwake"]); }
        },
        sleep(ms) { clock += ms; if (options.onSleep) options.onSleep(clock); },
        currentPackage: () => foreground,
        swipe() { actions.push(["swipe"]); if (options.secure === false) locked = false; return true; },
        press(x, y) {
            actions.push(["press", x, y]);
            presses++;
            if (presses === 6 && !options.wrongPin) locked = false;
            return true;
        },
        click(x, y) { actions.push(["coordinateClick", x, y]); return !options.clickFails; },
        home() { actions.push(["home"]); foreground = "com.android.launcher"; return true; },
        keyCode(code) { actions.push(["keyCode", code]); if (!options.lockFails) screenOn = false; },
        app: {
            launchPackage() { actions.push(["launch"]); foreground = APP; return true; },
            launchApp() { return true; },
            openAppSetting() { actions.push(["settings"]); if (options.closeThrows) throw new Error("settings unavailable"); foreground = "com.android.settings"; }
        },
        http: { postJson(url, body, requestOptions) {
            actions.push(["push", url, body, requestOptions]);
            if (options.pushThrows) throw new Error("network error");
            return {
                statusCode: options.httpCode || 200,
                body: { json: () => ({ code: options.pushCode || 200 }), close() { actions.push(["bodyClose"]); } }
            };
        } },
        shell: () => ({ code: 1 }),
        id: value => selector("id", value),
        text: value => selector("text", value),
        textMatches: value => selector("textMatches", value),
        descMatches: value => selector("descMatches", value)
    };
    if (options.shizuku) {
        sandbox.shizuku = command => {
            actions.push(["shizuku", command]);
            if (command === "id") return { code: 0 };
            if (command.startsWith("settings get")) return options.settingsReadFails
                ? { code: 1 } : { code: 0, result: "other.app/.Reader:org.autojs.autojs6/.Old\n" };
            if (command === "settings put secure accessibility_enabled 1") a11y = true;
            if (command.startsWith("input text")) {
                pinCommands++;
                if (!options.wrongPin) locked = false;
                if (options.inputFails) return { code: 1 };
            }
            if (command === "input keyevent 223" && !options.lockFails) screenOn = false;
            return { code: 0, result: "" };
        };
        if (!options.legacyShizuku) sandbox.shizuku.state = { isOperational: true };
    }
    vm.createContext(sandbox);
    vm.runInContext(definitions + "\nglobalThis.settings = { CONFIG, ENV, STATE };", sandbox);
    return {
        sandbox, actions, logs, workers, node, settings: sandbox.settings,
        get clock() { return clock; }, get envReads() { return envReads; },
        get pinCommands() { return pinCommands; }, get presses() { return presses; },
        get fileReleased() { return fileReleased; }, get screenOn() { return screenOn; }
    };
}

test("环境配置只读取脚本目录一次，保留前导零和显式空值", () => {
    const h = harness({ env: "\uFEFFexport UNLOCK_PASSWORD='001234'\r\nPUSH_TOKEN=\nUNLOCK_KEY_1=411, 1162 # calibrated\n",
        processEnv: { PUSH_TOKEN: "fallback" } });
    assert.equal(h.settings.ENV.unlockPassword, "001234");
    assert.equal(h.settings.ENV.pushToken, "");
    assert.equal(h.settings.ENV.keyboardCoords[1].x, 411);
    assert.equal(h.envReads, 1);
});

test("环境模板提供十键，源码没有隐式坐标；布尔值严格解析", () => {
    const h = harness({ env: template });
    assert.equal(Object.keys(h.settings.ENV.keyboardCoords).length, 10);
    assert.equal(h.settings.ENV.keyboardCoords[0].y, 1715);
    assert.equal(Object.keys(harness().settings.ENV.keyboardCoords).length, 0);
    assert.throws(() => harness({ env: "ENABLE_LOCK=maybe" }), /ENABLE_LOCK/);
    assert.throws(() => harness({ env: "UNLOCK_KEY_1=not-a-coordinate" }), /UNLOCK_KEY_1/);
});

test("空值后的行尾注释不当作凭据，引用的井号保持原样", () => {
    const h = harness({ env: 'PUSH_TOKEN= # intentionally empty\nUNLOCK_PASSWORD="001234" # PIN' });
    assert.equal(h.settings.ENV.pushToken, "");
    assert.equal(h.settings.ENV.unlockPassword, "001234");
    assert.equal(h.sandbox.parseEnv('VALUE="a#b"').VALUE, "a#b");
});

test("服务列表合并保留其他服务并清理 null、旧自身组件", () => {
    const h = harness();
    assert.equal(h.sandbox.mergedAccessibilityServices("null:a/.A:mine/.Old:b/.B", "mine", "mine/.New"),
        "a/.A:b/.B:mine/.New");
});

test("Shizuku 启动无障碍检查读取与写入结果，不额外授予投屏权限", () => {
    const h = harness({ a11y: false, shizuku: true });
    h.sandbox.prepareAccessibility();
    const commands = h.actions.filter(a => a[0] === "shizuku").map(a => a[1]);
    assert.ok(commands.some(c => c.includes("other.app/.Reader:org.autojs.autojs6/org.autojs.autojs.core.accessibility.AccessibilityServiceUsher")));
    assert.ok(!commands.some(c => /PROJECT_MEDIA|pm grant/.test(c)));
    const failed = harness({ a11y: false, shizuku: true, settingsReadFails: true });
    failed.sandbox.shizukuBootstrap();
    assert.ok(!failed.actions.some(a => a[0] === "shizuku" && a[1].startsWith("settings put")));
});

test("旧版 Shizuku 探测缓存，避免每条命令多执行 id", () => {
    const h = harness({ shizuku: true, legacyShizuku: true });
    h.sandbox.shizukuCommand("one");
    h.sandbox.shizukuCommand("two");
    assert.equal(h.actions.filter(a => a[1] === "id").length, 1);
});

test("已经解锁时跳过 PIN、滑动和坐标输入", () => {
    const h = harness({ env: "UNLOCK_PASSWORD=bad", shizuku: true });
    h.sandbox.unlockDevice();
    assert.equal(h.pinCommands, 0);
    assert.equal(h.presses, 0);
    assert.ok(!h.actions.some(a => a[0] === "swipe"));
});

test("安全锁屏下缺少合法 PIN 时不尝试输入", () => {
    for (const pin of ["", "xxx", "12a456", "12345"]) {
        const h = harness({ locked: true, env: "UNLOCK_PASSWORD=" + pin });
        assert.throws(() => h.sandbox.unlockDevice(), /6 位数字/);
        assert.equal(h.presses, 0);
        assert.ok(!h.actions.some(a => a[0] === "swipe"));
    }
});

test("无密码滑动锁不需要 PIN 或键盘坐标", () => {
    const h = harness({ locked: true, secure: false });
    h.sandbox.unlockDevice();
    assert.equal(h.presses, 0);
    assert.ok(h.actions.some(a => a[0] === "swipe"));
});

test("Shizuku 成功返回但未解锁时，不追加坐标或第二组 PIN", () => {
    const h = harness({ locked: true, wrongPin: true, shizuku: true, env: "UNLOCK_PASSWORD=001234" });
    assert.throws(() => h.sandbox.unlockDevice(), /仍处于锁屏/);
    assert.equal(h.pinCommands, 1);
    assert.equal(h.presses, 0);
    assert.equal(h.clock, 6200);
});

test("Shizuku 输入失败不盲目重试", () => {
    const h = harness({ locked: true, wrongPin: true, inputFails: true, shizuku: true, env: "UNLOCK_PASSWORD=001234" });
    assert.throws(() => h.sandbox.unlockDevice(), /本次停止/);
    assert.equal(h.pinCommands, 1);
    assert.equal(h.presses, 0);
});

test("无 Shizuku 时使用环境中的坐标，错误分辨率拒绝输入", () => {
    const env = template.replace("UNLOCK_PASSWORD=", "UNLOCK_PASSWORD=001234");
    const h = harness({ locked: true, env });
    h.sandbox.unlockDevice();
    assert.equal(h.presses, 6);
    assert.deepEqual(h.actions.find(a => a[0] === "press"), ["press", 600, 1715]);
    const other = harness({ locked: true, env, width: 1080, height: 1920 });
    assert.throws(() => other.sandbox.unlockDevice(), /坐标解锁需要/);
    assert.equal(other.presses, 0);
});

test("极小控件坐标兜底不会偏出控件，禁用或其他应用控件不点击", () => {
    const h = harness();
    const small = h.node({ clickable: false, bounds: { left: 10, top: 10, right: 11, bottom: 11 } });
    assert.equal(h.sandbox.safeClick(small, APP), true);
    assert.deepEqual(h.actions.pop(), ["coordinateClick", 10, 10]);
    assert.equal(h.sandbox.safeClick(h.node({ enabled: false }), APP), false);
    assert.equal(h.sandbox.safeClick(h.node({ package: "other.app" }), APP), false);
    assert.equal(h.actions.length, 0);
});

test("节点点击失效允许坐标兜底，父节点查找有层数上限", () => {
    const h = harness();
    assert.equal(h.sandbox.safeClick(h.node({ stale: true }), APP), true);
    const cyclic = h.node({ clickable: false });
    cyclic.parent = () => cyclic;
    assert.equal(h.sandbox.safeClick(cyclic, APP), true);
});

test("精确广告规则不会点击关闭通知或取消等普通按钮", () => {
    const h = harness({ nodes: () => [{ text: "关闭通知" }, { text: "取消" }] });
    assert.equal(h.sandbox.dismissAdOnce(), false);
    assert.equal(h.actions.length, 0);
});

test("完整签到关闭广告、提交一次、校验成功后释放亮屏并锁屏", () => {
    const h = harness({ ad: true });
    h.sandbox.runLenovoSign();
    assert.equal(h.actions.filter(a => a[0] === "nodeClick" && a[1] === APP + ":id/img_do_sign").length, 1);
    assert.ok(h.logs.some(line => line.includes("签到成功")));
    assert.ok(h.actions.findIndex(a => a[0] === "releaseAwake") < h.actions.findIndex(a => a[0] === "lockScreen"));
    assert.ok(!h.actions.some(a => a[0] === "push"));
    assert.equal(h.fileReleased, true);
    assert.equal(h.workers[0].alive, false);
});

test("恢复在已签到页面时不再次提交", () => {
    const h = harness({ scene: "signed" });
    h.sandbox.runLenovoSign();
    assert.ok(h.logs.some(line => line.includes("今日已签到")));
    assert.ok(!h.actions.some(a => a[0] === "nodeClick"));
});

test("只有成功弹窗没有展开详情时报告未确认，先锁屏后推送", () => {
    const h = harness({ scene: "ready", popupOnly: true, env: "PUSH_TOKEN=example-token" });
    h.sandbox.runLenovoSign();
    assert.ok(h.logs.some(line => line.includes("签到结果未确认")));
    assert.ok(!h.logs.some(line => line.includes("🎉 签到成功")));
    assert.equal(h.actions.filter(a => a[0] === "push").length, 1);
    assert.ok(h.actions.findIndex(a => a[0] === "lockScreen") < h.actions.findIndex(a => a[0] === "push"));
});

test("点击失败不会记录签到成功", () => {
    const h = harness({ scene: "ready", clickFails: true });
    h.sandbox.runLenovoSign();
    assert.ok(h.logs.some(line => line.includes("[立即签到] 点击失败")));
    assert.ok(!h.logs.some(line => line.includes("🎉 签到成功")));
});

test("无障碍初始化受全局业务预算约束，不无限等待或输入 PIN", () => {
    const h = harness({ a11y: false, locked: true });
    h.settings.CONFIG.globalTimeout = 1000;
    h.sandbox.runLenovoSign();
    assert.equal(h.clock, 1000);
    assert.ok(h.logs.some(line => line.includes("全局超时")));
    assert.equal(h.presses, 0);
    assert.ok(!h.actions.some(a => a[0] === "launch"));
});

test("原生查询在截止后才返回成功时仍判超时", () => {
    const h = harness();
    h.settings.CONFIG.globalTimeout = 1000;
    h.sandbox.startWatchdog();
    assert.throws(() => h.sandbox.waitUntil(() => {
        h.sandbox.sleep(1500);
        return true;
    }, 2000, false), /全局超时/);
});

test("重复任务不执行解锁、签到、推送或锁屏", () => {
    const h = harness({ duplicate: true });
    h.sandbox.runLenovoSign();
    assert.deepEqual(h.actions, [["lockFileOpen"]]);
    assert.equal(h.workers.length, 0);
});

test("关闭应用失败后继续回桌面、释放亮屏与锁屏", () => {
    const h = harness({ scene: "signed", closeThrows: true });
    h.settings.CONFIG.enableCloseApp = true;
    h.sandbox.runLenovoSign();
    assert.ok(h.logs.some(line => line.includes("关闭应用")));
    assert.ok(h.actions.some(a => a[0] === "home"));
    assert.ok(h.actions.some(a => a[0] === "releaseAwake"));
    assert.ok(h.actions.some(a => a[0] === "lockScreen"));
});

test("锁屏动作返回成功但屏幕仍亮时会尝试后备并明确失败", () => {
    const h = harness({ lockFails: true, shizuku: true });
    assert.throws(() => h.sandbox.doLockScreen(), /屏幕仍亮/);
    assert.ok(h.actions.some(a => a[1] === "input keyevent 223"));
    assert.ok(h.actions.some(a => a[0] === "keyCode" && a[1] === 223));
    assert.ok(!h.logs.some(line => line.includes("已确认屏幕熄灭")));
});

test("推送隐藏凭据、转义 HTML、禁用自动重试并关闭响应", () => {
    const h = harness({ env: "PUSH_TOKEN=secret-token\nUNLOCK_PASSWORD=001234" });
    h.settings.STATE.hardDeadline.set(10000);
    h.sandbox.sendWechatNotify("test", "<b>&\n001234 secret-token");
    const push = h.actions.find(a => a[0] === "push");
    assert.equal(push[2].content, "&lt;b&gt;&amp;<br/>[已隐藏] [已隐藏]");
    assert.equal(push[3].maxRetries, 0);
    assert.equal(push[3].timeout, 10000);
    assert.ok(h.actions.some(a => a[0] === "bodyClose"));
});

test("HTTP 异常不会阻止最终释放运行锁或重复发送", () => {
    const h = harness({ scene: "ready", popupOnly: true, pushThrows: true, env: "PUSH_TOKEN=example-token" });
    h.sandbox.runLenovoSign();
    assert.equal(h.fileReleased, true);
    assert.equal(h.workers[0].alive, false);
    assert.equal(h.actions.filter(a => a[0] === "push").length, 1);
    assert.equal(Number(h.settings.STATE.hardDeadline.get()), h.clock + h.settings.CONFIG.httpTimeout);
});

test("独立硬截止守护在预算耗尽后停止，不执行网络或 Shell", () => {
    const h = harness();
    h.settings.CONFIG.globalTimeout = 1000;
    h.settings.CONFIG.cleanupTimeout = 1000;
    h.settings.CONFIG.httpTimeout = 1000;
    h.sandbox.startWatchdog();
    h.workers[0].fn();
    assert.equal(h.clock, 3000);
    assert.deepEqual(h.actions, [["forceStop"]]);
});

test("启动随机延迟在亮屏前发生，业务计时在延迟结束后开始", () => {
    const h = harness({ scene: "signed", screenOn: false });
    h.settings.CONFIG.enableStartDelay = true;
    h.settings.CONFIG.maxStartDelay = 5000;
    h.sandbox.runLenovoSign();
    assert.ok(h.settings.STATE.businessDeadline >= h.settings.CONFIG.globalTimeout);
    assert.ok(h.actions.findIndex(a => a[0] === "wake") < h.actions.findIndex(a => a[0] === "launch"));
});
