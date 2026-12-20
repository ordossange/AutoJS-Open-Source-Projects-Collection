"ui";
/**
 * 门店助手 · 人设编辑器（ui 模式子脚本）
 * ============================================================
 * 为什么单独一个文件：
 *   floaty 悬浮窗在 Android 上不接受输入法（overlay 窗口的硬限制），
 *   只有 ui 模式的 Activity 才能弹出键盘。实测已验证。
 *
 * 主脚本 store-guard.js 的调用方式：
 *   1. 写 /sdcard/门店助手/_edit_in.json   {title, mode, items}
 *   2. engines.execScriptFile("edit-persona.js")
 *   3. 轮询 /sdcard/门店助手/_edit_out.json  {ok, items}
 *
 * items 是字符串数组，两种 mode：
 *   mode = "rules"  → 每项是 "关键词|回复|配图(可选)"，界面三个区：关键词 / 回复 / 选图
 *   mode = "lines"  → 每项是一行文本，界面只显示一个输入框
 *
 * 配图是"点着选"的，不让老板手打文件名：
 *   从 /sdcard/门店助手/图片/ 里列出来，带缩略图，点一下就是它。
 * ============================================================
 */

var IN_FILE = "/sdcard/门店助手/_edit_in.json";
var OUT_FILE = "/sdcard/门店助手/_edit_out.json";
var IMG_DIR = "/sdcard/门店助手/图片/";

var cfg = null;
try {
    cfg = JSON.parse(files.read(IN_FILE));
} catch (e) {
    toast("读不到编辑数据");
    exit();
}

var title = cfg.title || "编辑";
var isRule = (cfg.mode === "rules");
var items = (cfg.items || []).slice();
var idx = 0;
var curImg = "";          // 当前这条选的图，多张用英文逗号连着："a.jpg,b.jpg"

/** XML 转义：文件名里可能有 & < > " 这些字符 */
function xmlEsc(s) {
    s = ("" + (s === null || typeof s === "undefined" ? "" : s));
    return s.replace(/&/g, "&amp;").replace(/</g, "&lt;")
        .replace(/>/g, "&gt;").replace(/"/g, "&quot;");
}

ui.layout(
    '<vertical bg="#F2F3F5">' +
    '  <vertical bg="#FFFFFF" padding="18">' +
    '    <text id="tvTitle" textSize="18sp" textColor="#111111" />' +
    '    <text id="tvPos" textSize="12sp" textColor="#999999" marginTop="6" />' +
    '  </vertical>' +

    '  <vertical bg="#FFFFFF" padding="18" marginTop="10">' +
    '    <text id="lbl1" text="关键词" textSize="13sp" textColor="#666666" />' +
    '    <input id="et1" textSize="16sp" w="*" marginTop="8" />' +
    '    <text id="lbl2" text="回复内容" textSize="13sp" textColor="#666666" marginTop="18" />' +
    '    <input id="et2" textSize="16sp" w="*" h="120" gravity="top" marginTop="8" />' +

    '    <vertical id="boxImg" w="*">' +
    '      <text text="配图（可选）" textSize="13sp" textColor="#666666" marginTop="18" />' +
    '      <horizontal w="*" marginTop="8" gravity="center_vertical">' +
    '        <text id="tvImg" text="未选择" textSize="15sp" textColor="#999999" layout_weight="1" />' +
    '        <button id="btnPick" text="选图片" textSize="13sp" />' +
    '        <button id="btnClear" text="清除" textSize="13sp" marginLeft="6" />' +
    '      </horizontal>' +
    '      <vertical id="picker" w="*" bg="#F7F8FA" padding="10" marginTop="8" visibility="gone">' +
    '        <text text="点一下选中，再点一下取消（最多 3 张，只列 jpg / png / webp）" textSize="12sp" textColor="#888888" />' +
    '        <scroll w="*" h="230" marginTop="8">' +
    '          <vertical id="pickerList" w="*" />' +
    '        </scroll>' +
    '        <button id="btnPickerClose" text="收起" textSize="13sp" marginTop="8" />' +
    '      </vertical>' +
    '      <text text="选了图就会：先发上面那段回复，再把图发过去。可以选两三张（最多 3 张），会连着发。" textSize="11sp" textColor="#AAAAAA" marginTop="8" />' +
    '    </vertical>' +

    '    <text text="提示：关键词可以用 / 隔开多个说法" textSize="11sp" textColor="#AAAAAA" marginTop="10" />' +
    '  </vertical>' +

    '  <vertical bg="#FFFFFF" padding="18" marginTop="10">' +
    '    <horizontal w="*">' +
    '      <button id="btnPrev" text="上一条" layout_weight="1" />' +
    '      <button id="btnNext" text="下一条" layout_weight="1" marginLeft="10" />' +
    '    </horizontal>' +
    '    <horizontal w="*" marginTop="10">' +
    '      <button id="btnAdd" text="新增一条" layout_weight="1" />' +
    '      <button id="btnDel" text="删掉这条" layout_weight="1" marginLeft="10" />' +
    '    </horizontal>' +
    '  </vertical>' +

    '  <button id="btnSave" text="保存并返回" w="*" margin="18" />' +
    '  <text text="按手机返回键 = 不保存" textSize="11sp" textColor="#AAAAAA" gravity="center" marginBottom="20" />' +
    '</vertical>'
);

/**
 * 解析一行：关键词|回复|配图(可选)
 * 最后一段是图片文件名才算配图，否则属于回复正文（回复里允许有竖线）
 */
function parseRule(s) {
    s = ("" + s).trim();
    var i = s.indexOf("|");
    if (i < 0) return { k: s, r: "", img: "" };
    var k = s.substring(0, i).trim();
    var rest = s.substring(i + 1);
    var img = "";
    var lastBar = rest.lastIndexOf("|");
    if (lastBar >= 0) {
        var tail = rest.substring(lastBar + 1).trim();
        if (/\.(jpe?g|png|webp)$/i.test(tail)) {
            img = tail;
            rest = rest.substring(0, lastBar);
        }
    }
    return { k: k, r: rest.trim(), img: img };
}

/** 列出图片目录里的图 */
function listImages() {
    var out = [];
    try {
        var names = files.listDir(IMG_DIR, function (n) {
            // 排除我们自己产生的临时副本（_待发_xxx.jpg），别污染老板选图
            return /\.(jpe?g|png|webp)$/i.test(n) && n.indexOf("_待发_") !== 0;
        });
        for (var i = 0; i < names.length; i++) out.push(names[i]);
        out.sort();
    } catch (e) {
        return [];
    }
    return out;
}

/** 当前这条配的图还在不在目录里 */
function imgExists(name) {
    if (!name) return false;
    try { return files.exists(IMG_DIR + name); } catch (e) { return false; }
}

/** 当前这条配了哪几张（逗号分隔存一个字符串） */
function imgList() {
    if (!curImg) return [];
    var a = ("" + curImg).split(",");
    var out = [];
    for (var i = 0; i < a.length; i++) {
        var t = ("" + a[i]).replace(/^\s+|\s+$/g, "");
        if (t) out.push(t);
    }
    return out;
}

function hasImg(name) {
    var l = imgList();
    for (var i = 0; i < l.length; i++) if (l[i] === name) return true;
    return false;
}

/** 选中 / 取消一张；超过 3 张就拦住 */
function toggleImg(name) {
    var l = imgList();
    var out = [], hit = false;
    for (var i = 0; i < l.length; i++) {
        if (l[i] === name) { hit = true; continue; }
        out.push(l[i]);
    }
    if (!hit) {
        if (out.length >= 3) {
            toast("最多配 3 张");
            return false;
        }
        out.push(name);
    }
    curImg = out.join(",");
    return true;
}

/** 刷新「当前配图」那一行 */
function showImg() {
    var l = imgList();
    try {
        if (l.length === 0) {
            ui.tvImg.setText("未选择（只发文字）");
            ui.tvImg.setTextColor(android.graphics.Color.parseColor("#999999"));
            return;
        }
        var missing = [];
        for (var i = 0; i < l.length; i++) {
            if (!imgExists(l[i])) missing.push(l[i]);
        }
        if (missing.length) {
            ui.tvImg.setText("⚠ 目录里没有：" + missing.join("、"));
            ui.tvImg.setTextColor(android.graphics.Color.parseColor("#C0392B"));
        } else {
            ui.tvImg.setText("✓ " + l.length + " 张：" + l.join("、"));
            ui.tvImg.setTextColor(android.graphics.Color.parseColor("#1B7F4B"));
        }
    } catch (e) { }
}

/** 把图片列表画进选择区（缩略图 + 文件名） */
function fillPicker() {
    try { ui.pickerList.removeAllViews(); } catch (e) { }
    var names = listImages();

    if (names.length === 0) {
        var tip = ui.inflate(
            '<text text="这里还没有图片。\n\n把图放到 内部存储/门店助手/图片/ 里，再点「选图片」。" ' +
            'textSize="13sp" textColor="#999999" padding="12" />',
            ui.pickerList, false);
        ui.pickerList.addView(tip);
        return;
    }

    for (var i = 0; i < names.length; i++) {
        (function (name) {
            var isCur = hasImg(name);
            var row = ui.inflate(
                '<horizontal w="*" bg="' + (isCur ? "#E8F5EC" : "#FFFFFF") + '" padding="8" marginBottom="4" gravity="center_vertical">' +
                '  <img src="file://' + xmlEsc(IMG_DIR + name) + '" w="46" h="46" scaleType="centerCrop" bg="#EEEEEE" />' +
                '  <text text="' + xmlEsc(name) + '" textSize="15sp" textColor="#111111" marginLeft="10" layout_weight="1" />' +
                '  <text text="' + (isCur ? "已选" : "选它") + '" textSize="12sp" textColor="' + (isCur ? "#1B7F4B" : "#3C6FD1") + '" />' +
                '</horizontal>',
                ui.pickerList, false);
            row.on("click", function () {
                toggleImg(name);
                showImg();
                fillPicker();          // 重画一遍，勾没勾上一眼能看出来
                toast(hasImg(name) ? ("已选：" + name) : ("取消：" + name));
            });
            ui.pickerList.addView(row);
        })(names[i]);
    }
}

function render() {
    ui.tvTitle.setText(title);

    if (items.length === 0) {
        ui.tvPos.setText("还没有内容，点「新增一条」开始");
        ui.et1.setText("");
        ui.et2.setText("");
        curImg = "";
        showImg();
        try { ui.boxImg.setVisibility(isRule ? 0 : 8); } catch (e2) { }
        try { ui.picker.setVisibility(8); } catch (e3) { }
        return;
    }

    ui.tvPos.setText("第 " + (idx + 1) + " / " + items.length + " 条");

    var s = "" + items[idx];
    if (isRule) {
        var p = parseRule(s);
        ui.lbl1.setText("关键词（用 / 隔开多个说法）");
        ui.et1.setText(p.k);
        ui.et2.setText(p.r);
        curImg = p.img || "";
        showImg();
        try { ui.boxImg.setVisibility(0); } catch (e0) { }
        try { ui.picker.setVisibility(8); } catch (e4) { }
    } else {
        ui.lbl1.setText("内容（一行一条）");
        ui.et1.setText(s);
        ui.et2.setText("");
        curImg = "";
        try { ui.boxImg.setVisibility(8); } catch (e1) { }
    }
}

function collect() {
    if (items.length === 0) return;
    var a = "" + ui.et1.text();
    if (isRule) {
        var b = "" + ui.et2.text();
        items[idx] = a + "|" + b + (curImg ? ("|" + curImg) : "");
    } else {
        items[idx] = a;
    }
}

function clean() {
    var out = [];
    for (var i = 0; i < items.length; i++) {
        var s = ("" + items[i]).trim();
        if (!s) continue;
        if (isRule) {
            var p = parseRule(s);
            if (!p.k || !p.r) continue;      // 缺关键词或缺回复的，丢掉
            out.push(p.k + "|" + p.r + (p.img ? ("|" + p.img) : ""));
        } else {
            out.push(s);
        }
    }
    return out;
}

ui.btnPick.on("click", function () {
    fillPicker();
    try { ui.picker.setVisibility(0); } catch (e) { }
});

ui.btnPickerClose.on("click", function () {
    try { ui.picker.setVisibility(8); } catch (e) { }
});

ui.btnClear.on("click", function () {
    curImg = "";
    showImg();
    try { fillPicker(); } catch (e) { }
    toast("已清除配图（只发文字）");
});

ui.btnPrev.on("click", function () {
    collect();
    if (idx > 0) idx--;
    else toast("已经是第一条");
    render();
});

ui.btnNext.on("click", function () {
    collect();
    if (idx < items.length - 1) idx++;
    else toast("已经是最后一条");
    render();
});

ui.btnAdd.on("click", function () {
    collect();
    items.push(isRule ? "新关键词|新回复" : "");
    idx = items.length - 1;
    render();
    try { ui.et1.requestFocus(); } catch (e) { }
});

ui.btnDel.on("click", function () {
    if (items.length === 0) {
        toast("没有可删的");
        return;
    }
    var s = ("" + items[idx]).trim();
    if (!confirm("删掉这条？\n\n" + (s.length > 40 ? s.substring(0, 40) + "..." : s))) return;
    items.splice(idx, 1);
    if (idx >= items.length) idx = Math.max(0, items.length - 1);
    render();
});

ui.btnSave.on("click", function () {
    collect();
    var out = clean();
    try {
        files.write(OUT_FILE, JSON.stringify({ ok: true, items: out }));
    } catch (e) {
        toast("保存失败：" + e);
        return;
    }
    toast("已保存 " + out.length + " 条");
    ui.finish();
});

// 返回键 = 取消（不保存），但要告诉主脚本一声，不然它会一直等
ui.emitter.on("back_pressed", function (e) {
    e.consumed = true;
    try { files.write(OUT_FILE, JSON.stringify({ ok: false, items: [] })); } catch (err) { }
    ui.finish();
});

render();
