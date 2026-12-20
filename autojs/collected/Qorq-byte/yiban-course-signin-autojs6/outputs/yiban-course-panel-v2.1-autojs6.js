/*
 * 易广金课程签到面板 2.1.0 · Android / AutoJs6 6.7.0
 * 修复：名称查找失败不再视为未安装；支持绑定当前打开的易班。
 * 读取已登录易班内当前可见网页，显示真实识别到的课程；点击面板按钮操作原网页。
 * 不需要填写课程名；不读取隐藏课程、不直接调用学校接口。
 * 未在用户手机实测。PAGE_SUCCESS 是页面反馈，不是独立数据库校验。
 */
(function () {
    "use strict";
    var ACTIONS = ["立即签到", "确认签到", "提交签到", "签到"];
    var LABEL = /^(?:课程名称|课程名|课程)\s*[:：]?\s*$/;
    var INLINE = /^(?:课程名称|课程名|课程)\s*[:：]\s*([^\r\n]{2,80})$/;
    var SUCCESS = /^(?:签到成功|您已签到成功|您已成功签到|已成功签到|已签到|本次已签到|您已签到)[!！。.]?$/;
    var FAILURE = /(?:签到失败|签到未成功|未签到成功|签到不成功|未能签到|签到异常|签到已结束|签到已经结束|已结束|不在签到时间|签到尚未开始|签到未开始|尚未开始|未开始|不在.{0,12}签到范围|超出.{0,12}签到范围|定位失败|获取位置失败|请先登录|登录已过期|登录失效|授权已过期|网络错误|网络异常|请求失败|提交失败)/;
    var MANUAL = /(?:验证码|人脸识别|人脸验证|扫码签到|扫描二维码|请.{0,6}开启定位|请.{0,6}打开定位|请.{0,6}允许.{0,6}位置|获取位置中|正在定位|确认提交)/;
    var DETAIL = /^(?:课程编号|课程代码|任务编号|签到编号|课次|上课时间|上课日期|日期|节次|班级)\s*[:：]\s*.+$/;

    function norm(value) { return String(value == null ? "" : value).replace(/\s+/g, "").trim(); }
    function has(list, value) { return list.indexOf(value) !== -1; }
    function under(path, scope) { return path === scope || path.indexOf(scope + ".") === 0; }
    function parent(path) { var p = path.lastIndexOf("."); return p < 0 ? "" : path.slice(0, p); }
    function unique(values) { return values.filter(function (s, i) { return s && values.indexOf(s) === i; }); }
    function strings(shot, scope) {
        var output = [];
        shot.records.forEach(function (r) { if (under(r.path, scope)) output = output.concat(r.values); });
        return unique(output);
    }
    function outcome(status, message, attempted) { return { status: status, message: message, attempted: !!attempted }; }
    function validName(value) {
        var s = norm(value);
        return s.length >= 2 && s.length <= 80 && !/^\d+$/.test(s) && !LABEL.test(s)
            && !/(?:签到|请选择)/.test(s)
            && !/^(?:任课教师|授课教师|教师姓名|学号|姓名|课程编号|课程代码|课次|时间|日期|班级|状态|操作|教师|地点|教室|节次|易班|易广金)(?:[:：]|$)/.test(s);
    }
    function feedback(texts) {
        var state = { signed: false, failure: false, manual: false };
        texts.forEach(function (s) {
            s = norm(s);
            if (SUCCESS.test(s)) state.signed = true;
            if (FAILURE.test(s)) state.failure = true;
            if (MANUAL.test(s)) state.manual = true;
        });
        return state;
    }

    // 只读取明确的课程字段。任意标题、姓名或页面其他文字不会被猜成课程。
    function courseAnchors(shot) {
        var anchors = [];
        shot.records.forEach(function (r) {
            r.values.forEach(function (raw) {
                var text = String(raw).trim(), match = text.match(INLINE), name = "";
                if (match && validName(match[1])) name = match[1].trim();
                if (!name && LABEL.test(text)) {
                    var position = Number(r.path.slice(r.path.lastIndexOf(".") + 1));
                    var neighbor = parent(r.path) + "." + (position + 1);
                    var values = strings(shot, neighbor).filter(validName);
                    if (values.length === 1) name = values[0].trim();
                }
                if (name && !anchors.some(function (a) { return a.path === r.path && norm(a.name) === norm(name); })) {
                    anchors.push({ path: r.path, name: name });
                }
            });
        });
        // WebView 有时会把同一字段的文字同时放在父节点和叶节点上。
        return anchors.filter(function (a) {
            return !anchors.some(function (other) {
                return other.path !== a.path && under(other.path, a.path) && norm(other.name) === norm(a.name);
            });
        });
    }

    function readCourses(shot) {
        if (!shot.foreground) return { status: "WAIT_APP", message: "请打开易班里的学校签到页面。", courses: [] };
        if (!shot.readable || shot.webViews !== 1) return { status: "UNREADABLE", message: "尚未读到签到网页。请进入易班内的签到页。", courses: [] };
        var anchors = courseAnchors(shot);
        if (!anchors.length) return { status: "NO_COURSES", message: "没有读到明确的课程名称字段。请打开签到详情页后刷新；若仍为空，需要按实际页面适配。", courses: [] };
        var courses = anchors.map(function (anchor) {
            var scope = parent(anchor.path) || anchor.path;
            var chosen = scope;
            while (scope) {
                if (anchors.filter(function (a) { return under(a.path, scope); }).length !== 1) break;
                chosen = scope;
                var texts = strings(shot, scope);
                var state = feedback(texts);
                if (shot.actions.some(function (a) { return under(a.path, scope); }) || state.signed || state.failure || state.manual) break;
                scope = parent(scope);
            }
            var groupText = strings(shot, chosen);
            var actions = shot.actions.filter(function (a) { return under(a.path, chosen); });
            var info = feedback(groupText);
            var details = unique(groupText.filter(function (s) { return DETAIL.test(String(s).trim()); }).map(norm));
            var status = "READY", message = "可尝试签到";
            if (info.failure) { status = "BLOCKED"; message = "未开始、已结束或页面异常"; }
            else if (info.manual) { status = "MANUAL"; message = "需要先在原页完成验证或定位"; }
            else if (info.signed) { status = "SIGNED"; message = "页面显示已签到"; }
            else if (actions.length !== 1) { status = "NO_ACTION"; message = actions.length ? "签到按钮不唯一" : "未找到可用签到按钮"; }
            return {
                id: norm(anchor.name) + "|" + chosen + "|" + details.join("|"),
                name: anchor.name, scope: chosen, details: details, status: status, message: message,
                action: actions.length === 1 ? actions[0] : null
            };
        });
        return { status: "FOUND", message: "当前屏幕识别到 " + courses.length + " 门课程；切换页面后点刷新。", courses: courses };
    }

    function submitCourse(io, selected, attempts) {
        var attempted = false;
        if (Object.prototype.hasOwnProperty.call(attempts, selected.id)) {
            return outcome("ALREADY_ATTEMPTED", "本次运行已经尝试过这项签到，请先查看学校记录。", false);
        }
        try {
            var first = readCourses(io.snapshot());
            var matches = first.courses.filter(function (c) { return c.id === selected.id; });
            if (matches.length !== 1 || matches[0].status !== "READY" || !selected.action
                || matches[0].action.key !== selected.action.key) {
                return outcome("PAGE_CHANGED", "课程、状态或按钮已经变化，请刷新面板后查看。没有点击。", false);
            }
            io.sleep(250);
            var current = readCourses(io.snapshot());
            matches = current.courses.filter(function (c) { return c.id === selected.id; });
            if (matches.length !== 1 || matches[0].status !== "READY"
                || matches[0].action.key !== selected.action.key || !io.isForeground()) {
                return outcome("PAGE_CHANGED", "页面发生变化或易班离开前台，没有点击。", false);
            }
            // 先占用本次点击预算，异常和未知结果都不自动重试。
            attempts[selected.id] = true;
            attempted = true;
            io.click(matches[0].action);
            var end = io.now() + 20000;
            while (io.now() < end) {
                io.sleep(450);
                var shot = io.snapshot();
                if (!shot.foreground) return outcome("UNKNOWN", "已尝试点击，随后离开易班。请查看本次签到记录。", true);
                var view = readCourses(shot);
                var same = view.courses.filter(function (c) { return c.id === selected.id; });
                // 不使用其他课程的已签到状态，也不使用失去课程身份的全局提示。
                if (same.length === 1) {
                    if (same[0].status === "BLOCKED") return outcome("PAGE_FAILURE", "原页面出现结束或异常提示，请查看原页说明。", true);
                    if (same[0].status === "MANUAL") return outcome("MANUAL_STEP", "原页面还需验证、定位或确认，请在原页继续处理。", true);
                    if (same[0].status === "SIGNED") return outcome("PAGE_SUCCESS", "这门课的页面新显示“已签到/签到成功”。请核对本次签到记录。", true);
                }
            }
            return outcome("UNKNOWN", "已尝试点击一次，但未读到本项的新成功反馈。请查看学校签到记录，面板不会重复提交。", true);
        } catch (error) {
            return outcome("ERROR", attempted
                ? "尝试点击后读取出错，结果未知。请查看本次签到记录。"
                : "读取页面出错，未尝试点击。请检查无障碍服务后刷新。", attempted);
        }
    }

    function validPackage(value) {
        return typeof value === "string" && value.length <= 255
            && /^[A-Za-z][A-Za-z0-9_]*(?:\.[A-Za-z0-9_]+)+$/.test(value);
    }

    function foregroundPackage() {
        // 已打开窗口的信息不依赖按应用名称枚举已安装软件。
        if (typeof depth === "function") {
            try {
                var root = depth(0).findOnce();
                if (root) {
                    var rootPackage = String(root.packageName());
                    if (validPackage(rootPackage) || rootPackage === "android") return rootPackage;
                }
            } catch (ignored) {}
        }
        try { return String(currentPackage() || ""); } catch (ignoredAgain) { return ""; }
    }

    function lookupPackage(getCached, lookup, ownPackage) {
        var cached = "", named = "";
        try { cached = getCached(); } catch (ignored) {}
        if (validPackage(cached) && cached !== ownPackage) return cached;
        try { named = lookup("易班"); } catch (ignoredAgain) {}
        return validPackage(named) && named !== ownPackage ? named : "";
    }

    function bindingCandidate(ports, ownPackage) {
        var first = ports.foreground();
        ports.sleep(300);
        var second = ports.foreground();
        if (first !== second) return { ok: false, message: "应用正在切换。请停留在易班页面，再点绑定。" };
        if (!validPackage(second) || second === ownPackage
            || /^(?:com\.android\.(?:settings|systemui|launcher\d*)|com\.miui\.home|com\.xiaomi\.launcher)$/.test(second)) {
            return { ok: false, message: "当前读到的是 AutoJs6、桌面或系统窗口。请手动打开易班，收起通知栏后，再点面板上的绑定按钮。" };
        }
        var name = "";
        try { name = String(ports.label(second) || ""); } catch (ignored) {}
        return { ok: true, packageName: second, label: name || "应用名称暂时无法读取" };
    }

    function adapter(packageName) {
        function field(n, method, fallback) {
            var value = n[method]();
            return value == null ? fallback : value;
        }
        function visible(n) {
            if (!n.visibleToUser()) return false;
            var b = n.bounds();
            return b.right > b.left && b.bottom > b.top && b.right > 0 && b.bottom > 0 && b.left < device.width && b.top < device.height;
        }
        function snapshot() {
            var shot = { foreground: foregroundPackage() === packageName, readable: false, webViews: 0, records: [], actions: [] };
            if (!shot.foreground) return shot;
            var roots = className("android.webkit.WebView").packageName(packageName).find(), views = [];
            for (var i = 0; i < roots.size(); i++) if (visible(roots.get(i))) views.push(roots.get(i));
            shot.webViews = views.length;
            if (views.length !== 1) return shot;
            var nodes = [{ node: views[0], path: "0", parent: null, depth: 0 }];
            for (i = 0; i < nodes.length; i++) {
                if (nodes.length > 1000 || nodes[i].depth > 50) throw new Error("控件过多");
                var item = nodes[i], n = item.node;
                if (visible(n) && !n.password() && !n.editable()) {
                    var values = unique([String(field(n, "text", "")), String(field(n, "desc", ""))]);
                    if (values.length) shot.records.push({ path: item.path, values: values });
                }
                for (var j = 0; j < n.childCount(); j++) {
                    var child = n.child(j);
                    if (child) nodes.push({ node: child, path: item.path + "." + j, parent: item, depth: item.depth + 1 });
                }
            }
            nodes.forEach(function (item) {
                var record = shot.records.filter(function (r) { return r.path === item.path; })[0];
                if (!record || !item.node.enabled()) return;
                var labels = record.values.map(norm).filter(function (s) { return has(ACTIONS, s); });
                if (!labels.length) return;
                var target = item.node.clickable() ? item : item.parent;
                if (!target || target.depth === 0 || !target.node.clickable() || !target.node.enabled() || !visible(target.node)) return;
                var b = target.node.bounds();
                if (b.bottom - b.top > device.height * 0.18 || b.left < 0 || b.top < 0 || b.right > device.width || b.bottom > device.height) return;
                if (strings(shot, target.path).some(function (s) { return norm(s) !== labels[0]; })) return;
                var key = target.path + "|" + String(field(target.node, "id", "")) + "|" + [b.left, b.top, b.right, b.bottom].join(",");
                if (!shot.actions.some(function (a) { return a.key === key; })) shot.actions.push({ key: key, path: target.path, label: labels[0], node: target.node });
            });
            shot.readable = shot.records.length > 0;
            shot.foreground = foregroundPackage() === packageName;
            return shot;
        }
        return {
            snapshot: snapshot, sleep: function (ms) { sleep(ms); },
            now: function () { return Number(android.os.SystemClock.elapsedRealtime()); },
            isForeground: function () { return foregroundPackage() === packageName; },
            click: function (action) {
                if (foregroundPackage() !== packageName || !visible(action.node) || !action.node.enabled()) throw new Error("按钮状态变化");
                return Boolean(action.node.click());
            }
        };
    }

    function escapeXml(value) {
        return String(value).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;").replace(/'/g, "&apos;");
    }

    function main() {
        auto.waitFor();
        if (device.sdkInt >= 23 && !android.provider.Settings.canDrawOverlays(context)) {
            app.startActivity({ action: "android.settings.action.MANAGE_OVERLAY_PERMISSION", data: "package:" + context.getPackageName() });
            toast("请允许 AutoJs6 显示悬浮窗，然后重新运行课程面板脚本。");
            return;
        }
        var ownPackage = String(context.getPackageName()), saved = null;
        try { saved = storages.create("ygj_course_panel_binding_v1"); } catch (ignoredStorage) {}
        var pkg = lookupPackage(function () { return saved ? saved.get("packageName", "") : ""; },
            function (name) { var found = app.getPackageName(name); return found == null ? "" : String(found); }, ownPackage);
        // 名称查询失败时仍显示面板，由用户从真实前台应用完成绑定。
        var io = pkg ? adapter(pkg) : null, attempts = Object.create(null), receipts = Object.create(null);
        var busy = new java.util.concurrent.atomic.AtomicBoolean(false);
        var alive = true, autoRead = true, collapsed = false, last = { courses: [] };
        var density = context.getResources().getDisplayMetrics().density;
        function dp(n) { return Math.round(n * density); }
        var width = Math.min(dp(332), device.width - dp(24));
        var engine = engines.myEngine(), win;
        function stop() { alive = false; engine.forceStop(); }
        function setClick(view, fn) { view.setOnClickListener(new android.view.View.OnClickListener({ onClick: fn })); }

        var layout = '<vertical bg="#FFFFFF" padding="12">'
                + '<horizontal gravity="center_vertical">'
                + '<text id="heading" text="课程签到 2.1" textSize="17sp" textColor="#172B4D" layout_weight="1" w="0" padding="4"/>'
                + '<button id="collapse" text="收起" w="62" h="42" textSize="12sp"/>'
                + '<button id="dismissButton" text="关闭" w="62" h="42" textSize="12sp"/>'
                + '</horizontal>'
                + '<vertical id="body">'
                + '<button id="bindApp" text="绑定当前易班" h="44" textSize="13sp"/>'
                + '<text id="hint" text="请进入易班内的学校签到页，正在等待读取课程…" textSize="12sp" textColor="#52647A" marginTop="6"/>'
                + '<scroll h="246"><vertical id="rows"/></scroll>'
                + '<button id="refresh" text="刷新当前页面课程" h="46" textColor="#164CC1"/>'
                + '<text text="仅读取当前可见页面 · 拖动标题可移动" textSize="10sp" textColor="#68778A" gravity="center"/>'
                + '</vertical></vertical>';
        // 窗口创建在脚本线程执行，避免窗口初始化等待 UI 时阻塞 UI 本身。
        win = floaty.rawWindow(ui.inflate(layout));
        ui.run(function () {
            win.setSize(width, -2);
            win.setPosition(dp(12), dp(90));
            setClick(win.dismissButton, stop);
            setClick(win.collapse, function () {
                if (busy.get()) return;
                collapsed = !collapsed;
                win.body.setVisibility(collapsed ? 8 : 0);
                win.collapse.setText(collapsed ? "展开" : "收起");
                win.setSize(collapsed ? Math.min(width, dp(232)) : width, -2);
            });
            var drag = {};
            win.heading.setOnTouchListener(new android.view.View.OnTouchListener({ onTouch: function (v, event) {
                if (busy.get()) return true;
                if (event.getAction() === 0) { drag.x = event.getRawX(); drag.y = event.getRawY(); drag.left = win.getX(); drag.top = win.getY(); }
                if (event.getAction() === 2 && drag.x != null) {
                    win.setPosition(Math.max(0, Math.min(device.width - win.getWidth(), drag.left + event.getRawX() - drag.x)),
                        Math.max(dp(24), Math.min(device.height - dp(64), drag.top + event.getRawY() - drag.y)));
                }
                return true;
            } }));
            setClick(win.refresh, function () { refresh(); });
            setClick(win.bindApp, function () { bindCurrent(); });
        });

        function render(view, message) {
            if (!alive) return;
            last = view;
            ui.run(function () {
                win.hint.setText(message || view.message || "请进入签到页面。");
                win.rows.removeAllViews();
                view.courses.forEach(function (course) {
                    var previous = receipts[course.id];
                    var locked = Object.prototype.hasOwnProperty.call(attempts, course.id);
                    var needsRefresh = previous && !previous.attempted;
                    var enabled = course.status === "READY" && !locked && !needsRefresh;
                    var note = previous ? previous.message : course.message;
                    var label = locked ? "已尝试，请核对记录" : needsRefresh ? "请先刷新" : course.status === "SIGNED" ? "页面已签到" : "签到";
                    var row = ui.inflate('<vertical padding="9" marginTop="8" bg="#F1F5FA">'
                        + '<text text="' + escapeXml(course.name) + '" textSize="16sp" textColor="#172B4D"/>'
                        + '<text text="' + escapeXml(note) + '" textSize="12sp" textColor="#52647A" marginTop="4"/>'
                        + '<button text="' + escapeXml(label) + '" h="46" textColor="#164CC1"/>'
                        + '</vertical>', win.rows, false);
                    var button = row.getChildAt(2);
                    button.setEnabled(enabled);
                    setClick(button, function () { submit(course); });
                    win.rows.addView(row);
                });
                if (!view.courses.length) {
                    win.rows.addView(ui.inflate('<text text="还没有可显示的课程\n请先进入学校签到页" textSize="15sp" textColor="#68778A" padding="14"/>', win.rows, false));
                }
            });
        }

        // 读屏和操作时短暂移开自己的窗口，避免遮挡或读到面板自身。
        function perform(task) {
            if (!alive || !busy.compareAndSet(false, true)) return;
            threads.start(function () {
                var x, y;
                try {
                    ui.run(function () { x = win.getX(); y = win.getY(); win.setTouchable(false); win.setSize(1, 1); win.setPosition(0, 0); });
                    sleep(220);
                    task();
                } catch (error) {
                    if (alive) render({ courses: [], message: "读取或显示页面失败。请检查无障碍权限，回到签到页后刷新。" });
                } finally {
                    if (alive) ui.run(function () {
                        win.setPosition(x == null ? dp(12) : x, y == null ? dp(90) : y);
                        win.setSize(collapsed ? Math.min(width, dp(232)) : width, -2);
                        win.setTouchable(true);
                    });
                    busy.set(false);
                }
            });
        }
        function refresh() {
            if (!io) {
                render({ courses: [], message: "请手动打开已登录的易班，再点上方“绑定当前易班”。无需重新安装或重新登录。" });
                return;
            }
            perform(function () {
                var view = readCourses(io.snapshot());
                if (view.courses.length) autoRead = false;
                Object.keys(receipts).forEach(function (id) { if (!receipts[id].attempted) delete receipts[id]; });
                render(view);
            });
        }
        function bindCurrent() {
            perform(function () {
                var candidate = bindingCandidate({ foreground: foregroundPackage, sleep: function (ms) { sleep(ms); },
                    label: function (name) { return app.getAppName(name); } }, ownPackage);
                if (!candidate.ok) { render({ courses: [], message: candidate.message }); return; }
                // 如果系统隐藏应用名称，也允许用户确认自己刚打开的应用。
                var confirmed = dialogs.confirm("绑定当前打开的易班", "读到的应用：" + candidate.label
                    + "\n应用标识：" + candidate.packageName
                    + "\n\n请确认刚才打开的确实是易班。绑定只记住应用标识，不读取账号密码，也不会提交签到。");
                if (!confirmed) { render({ courses: [], message: "已取消绑定。请打开正确的易班后再绑定。" }); return; }
                sleep(450);
                if (foregroundPackage() !== candidate.packageName) {
                    render({ courses: [], message: "确认后应用窗口变了，尚未绑定。请回到易班重新点绑定。" });
                    return;
                }
                var changed = pkg !== candidate.packageName;
                pkg = candidate.packageName;
                io = adapter(pkg);
                if (changed) { attempts = Object.create(null); receipts = Object.create(null); }
                var remembered = false;
                try { if (saved) { saved.put("packageName", pkg); remembered = true; } } catch (ignoredSave) {}
                autoRead = true;
                readUntil = Date.now() + 3 * 60 * 1000;
                var view = readCourses(io.snapshot());
                if (view.courses.length) autoRead = false;
                render(view, (remembered ? "已绑定并记住易班。" : "本次已绑定易班。") + "请进入学校签到页面，或点击刷新课程。");
                ui.run(function () { win.bindApp.setText("重新绑定当前易班"); });
            });
        }
        function submit(course) {
            if (!alive || !io) return;
            perform(function () {
                autoRead = false;
                toast("正在为“" + course.name + "”处理签到，面板会暂时让开，请勿切换课程。");
                var feedback = submitCourse(io, course, attempts);
                receipts[course.id] = feedback;
                render(last, course.name + "：" + feedback.message);
            });
        }
        events.observeKey();
        events.onKeyDown("volume_down", function () { toast("面板已停止；已尝试过签到时请核对记录。"); stop(); });
        events.on("exit", function () { alive = false; if (win) win.close(); });
        if (pkg) {
            try { if (!app.launchPackage(pkg)) toast("无法自动打开，请手动打开易班；必要时点击重新绑定。"); }
            catch (ignoredLaunch) { toast("无法自动打开，请手动打开易班，面板会继续等待。"); }
        } else {
            render({ courses: [], message: "名称查询暂不可用。请手动打开已登录的易班，再点“绑定当前易班”。" });
        }
        var readUntil = Date.now() + 3 * 60 * 1000;
        setInterval(function () {
            if (alive && io && autoRead && Date.now() < readUntil) refresh();
        }, 2800);
        toast(pkg ? "进入学校签到页后会自动读取课程。" : "请打开易班，再点悬浮面板的“绑定当前易班”。");
    }

    if (typeof auto !== "undefined" && typeof android !== "undefined") main();
    else if (typeof module !== "undefined" && module.exports) module.exports = {
        readCourses: readCourses, submitCourse: submitCourse, courseAnchors: courseAnchors,
        adapter: adapter, escapeXml: escapeXml, lookupPackage: lookupPackage,
        bindingCandidate: bindingCandidate, foregroundPackage: foregroundPackage
    };
}());
