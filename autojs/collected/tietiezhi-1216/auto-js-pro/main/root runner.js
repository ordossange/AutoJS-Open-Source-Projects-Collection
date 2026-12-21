/* *********************************配置项********************************* */
var path = `薛洪伟`
var scripts = [
    // "快手养号"//,
    "抖音养号",
    // "QQ浏览器养号",
    // "百度养号"
];



// var path = `王彪雄`
// var scripts = [
//     "得间免费小说(com.chaozh.iReader.dj)",
//     "七读免费小说(com.dj.sevenRead)",
//     "番茄免费小说(com.dragon.read)",
//     "番茄畅听(com.xs.fm)",
//     "茄子免费小说(com.qz.freader)",
//     "快手免费小说(com.kuaishou.kgx.novel)",
//     "星空免费小说(com.xk.qreader)",
// ]
/* *********************************配置项********************************* */

/**
 * @typedef {Object} UiNode
 * @property {string} [text]
 * @property {string} [class]
 * @property {string} [id]
 * @property {string} [desc]
 * @property {string} [clickable]
 * @property {number[]} [bounds]
 * @property {UiNode} [parent]
 * @property {UiNode[]} [children]
 * @property {function(): boolean} click
 */

/**
 * @typedef {Object} TzUiSelector
 * @property {UiNode[]} xml
 * @property {UiNode[]} result
 * @property {function(string): TzUiSelector} id
 * @property {function(string): TzUiSelector} class
 * @property {function(string): TzUiSelector} text
 * @property {function(string): TzUiSelector} desc
 * @property {function(boolean): TzUiSelector} clickable
 * @property {function(): TzUiSelector} parent
 * @property {function(number): TzUiSelector} child
 * @property {function(): TzUiSelector} children
 * @property {function(): UiNode[]} find
 * @property {function(number=): UiNode} findOne
 * @property {function(): UiNode} findOnce
 * @property {function(): boolean} exists
 * @property {function(): TzUiSelector} reset
 */

/** @type {TzUiSelector} */
let tzUiSelector = {
    xml: [],
    result: [],
    _steps: [],

    _init() {
        let path = `${files.cwd()}/xml/ui_dump.xml`;
        files.createWithDirs(path);
        shell(`su -c "uiautomator dump ${path}"`, true);
        let raw = files.read(path);
        this.xml = this._parseNodeTree(raw);
        return this;
    },

    _parseNodeTree(xml) {
        const parseAttrs = (attrStr) => {
            let attrs = {};
            let attrRegex = /(\w+)="([^"]*)"/g;
            let attrMatch;
            while ((attrMatch = attrRegex.exec(attrStr)) !== null) {
                if (attrMatch[1] === "bounds") {
                    let match = attrMatch[2].match(/\[(\d+),(\d+)\]\[(\d+),(\d+)\]/);
                    attrs.bounds = [
                        parseInt(match[1]),
                        parseInt(match[2]),
                        parseInt(match[3]),
                        parseInt(match[4]),
                    ];
                    continue
                }
                attrs[attrMatch[1]] = attrMatch[2];
            }
            attrs.click = function () {
                let [x1, y1, x2, y2] = this.bounds;
                let cx = ~~((x1 + x2) / 2)
                let cy = ~~((y1 + y2) / 2)
                console.log(`点击坐标: (${cx}, ${cy})`)
                shell(`su -c "input tap ${cx} ${cy}"`, true);
                return true;
            };
            return attrs;
        };

        const parse = (xmlStr, parent) => {
            parent = parent || null;
            let results = [];
            let nodeRegex = /<node ([^>]+)>([\s\S]*?)<\/node>/g;
            let selfClosingRegex = /<node ([^>]+)\/>/g;

            let match;

            while ((match = nodeRegex.exec(xmlStr)) !== null) {
                let attrs = parseAttrs(match[1]);
                attrs.parent = parent;
                attrs.children = parse(match[2], attrs);
                results.push(attrs);
            }

            while ((match = selfClosingRegex.exec(xmlStr)) !== null) {
                let attrs = parseAttrs(match[1]);
                attrs.parent = parent;
                attrs.children = [];
                results.push(attrs);
            }

            return results;
        };

        return parse(xml);
    },

    _applySteps() {
        const recursiveFilter = (nodes, predicate) => {
            let results = [];
            for (let node of nodes) {
                if (predicate(node)) {
                    results.push(node);
                }
                if (node.children && node.children.length > 0) {
                    results = results.concat(recursiveFilter(node.children, predicate));
                }
            }
            return results;
        };

        let res = this.xml;

        for (let step of this._steps) {
            if (step.type === "filter") {
                res = recursiveFilter(res, step.fn);
            } else if (step.type === "map") {
                res = step.fn(res);
            }
        }

        this.result = res;
    },

    id(val) {
        this._steps.push({ type: "filter", fn: (n) => n.id === val });
        return this;
    },

    class(val) {
        this._steps.push({ type: "filter", fn: (n) => n.class === val });
        return this;
    },

    text(val) {
        this._steps.push({ type: "filter", fn: (n) => n.text === val });
        return this;
    },

    desc(val) {
        this._steps.push({ type: "filter", fn: (n) => n.desc === val });
        return this;
    },

    clickable(val) {
        this._steps.push({ type: "filter", fn: (n) => n.clickable === String(!!val) });
        return this;
    },

    parent() {
        this._steps.push({
            type: "map",
            fn: (nodes) => nodes.map((n) => n.parent).filter(Boolean),
        });
        return this;
    },

    child(index) {
        this._steps.push({
            type: "map",
            fn: (nodes) =>
                nodes.map((n) => (n.children ? n.children[index] : null)).filter(Boolean),
        });
        return this;
    },

    children() {
        this._steps.push({
            type: "map",
            fn: (nodes) => nodes.reduce((acc, n) => acc.concat(n.children || []), []),
        });
        return this;
    },

    find() {
        this._init();
        this._applySteps();
        return this.result;
    },

    findOne(maxWait) {
        maxWait = maxWait || 0;
        let start = Date.now();
        while (true) {
            this._init();
            this._applySteps();
            if (this.result && this.result.length > 0) {
                return this.result[0];
            }
            if (maxWait !== 0 && Date.now() - start > maxWait) {
                console.log(`Timeout after ${maxWait}ms`);
                return null;
            }
        }
    },

    findOnce() {
        this._init();
        this._applySteps();
        return this.result && this.result.length > 0 ? this.result[0] : null;
    },

    exists() {
        this._init();
        this._applySteps();
        return this.result && this.result.length > 0;
    },

    reset() {
        this._steps = [];
        this.result = [];
        return this;
    },
};

/* 获取截图权限 */
$threads.start(() => {
    requestScreenCapture(false);
})

console.log(tzUiSelector.id("android:id/button1").findOne().click())
9
/* 确保开启悬浮窗权限 */
if (!$floaty.checkPermission()) {
    // 没有悬浮窗权限，提示用户并跳转请求
    toast("本脚本需要悬浮窗权限来显示悬浮窗，请在随后的界面中允许并重新运行本脚本。");
    $floaty.requestPermission();
    exit();
} else {
    console.log('已有悬浮窗权限');
}

/* 创建悬浮窗保证前台调度 */
const renderCloseBtn = () => {
    let float = floaty.rawWindow(
        <frame gravity="left|center" bg="#00000000">
            <button
                id="closeBtn"
                w="15"
                h="15"
                text=""
                style="Widget.AppCompat.Button.Borderless"
                background="#88FF0000"
            />
        </frame>
    );

    // 设置为不可移动、可点击
    float.setTouchable(true);

    // 设置初始位置：左侧中间偏一点（避免和屏幕左边缘重合）
    float.setPosition(0, device.height * (3 / 4));

    // 设置圆形样式（用 Java 接口）
    let radius = 50;
    let drawable = new android.graphics.drawable.GradientDrawable();
    drawable.setColor(android.graphics.Color.parseColor("#88FF0000")); // 半透明红色
    drawable.setCornerRadius(radius);
    float.closeBtn.setBackgroundDrawable(drawable);

    // 点击关闭所有脚本6
    float.closeBtn.setOnClickListener(() => {
        toast("正在关闭所有脚本...");
        engines.all().forEach(engine => {
            if (engine !== engines.myEngine()) {
                engine.forceStop();
            }
        });
        engines.myEngine().forceStop(); // 最后关闭自己
    });
}
/* 洗牌算法 */
const shuffle = (array) => {
    for (let i = array.length - 1; i > 0; i--) {
        var j = Math.floor(random() * (i + 1));
        [array[i], array[j]] = [array[j], array[i]];
    }
    return array;
}

/* 动态加载模块 */
const loadModuleOnce = (path) => {
    let code = $files.read(path)
    let module = { exports: {} };
    new Function("module", "exports", code.replace('../modules', './modules'))(module, module.exports);
    return module.exports;
}

/* 创建本地存储 */
var storage = storages.create("doudoubadingzi");
storage.remove("logs")
storage.remove("startTimes")

renderCloseBtn()

for (let [index, p] of shuffle(scripts).map(name => `./${path}/${name}.js`).entries()) {
    // try {
    console.log(`开始执行第 ${index + 1} 个脚本: ${p}`)
    storage.put("currentScript", {
        id: index,
        script_name: p.split('/').pop().replace('.js', ''),
        app_name: '时光宝器',
        apk_url: 'https://wwvn.lanzoul.com/iPLQo2zqy2rc'
    })
    let startTimes = {}
    startTimes[index] = Date.now()
    storage.put("startTimes", startTimes)
    try {
        var main = loadModuleOnce(p)
        main()
        main = null
        java.lang.System.gc()
    } catch (e) {
        console.error(`脚本 ${p} 执行出错:`, e)
        console.error(`脚本 ${p} 堆栈信息:`, e.stack)
    }
}
