# 生成脚本模板（yanghao.js兼容）

generate 模式产出的脚本继承 yanghao.js 的格式。

## 完整脚本结构

```javascript
/*
 * 名称: 自动签到脚本
 * App: 高德地图（com.autonavi.minimap）
 * 版本: 1.0
 * 目标: 每日自动完成签到
 *
 * 任务拆解:
 *   1. 打开App
 *   2. 进入签到页
 *   3. 点击签到
 *   4. 验证结果
 */
$params = (typeof $params !== 'undefined') ? $params : {};

var CONFIG = {
    packageName: "com.autonavi.minimap",
};

var DEFAULT_TASKS = [
    { name: "打开App", waitMax: 10 },
    { name: "进入签到页" },
    { name: "点击签到" },
    { name: "验证结果" },
];

function cp(step, desc, status, extra) {
    var point = {task: "auto_sign", step: step, desc: desc,
                  status: status, ts: new Date().toTimeString().slice(0,8)};
    if (extra) point.reason = extra;
    console.log("CHECKPOINT: " + JSON.stringify(point));
}

var BizTask = {
    OpenApp: function() {
        cp("1/4", "打开App", "ok");
        app.launch(CONFIG.packageName);
        var ok = false;
        for (var i = 0; i < 3; i++) {
            sleep(2000);
            var e = className("android.widget.TextView").find();
            for (var j = 0; j < e.length; j++) {
                if (["首页","热剧"].indexOf(e[j].text()) >= 0) { ok = true; break; }
            }
            if (ok) break;
        }
        console.log("PROBE_RESULT:" + JSON.stringify({step:"打开App", passed: ok}));
        return { status: ok ? "success" : "failed", step: "OpenApp" };
    },
};

(function(){
    for (var i = 0; i < DEFAULT_TASKS.length; i++) {
        var task = DEFAULT_TASKS[i];
        var fn = BizTask[task.name];
        if (fn) {
            var result = fn();
            if (result.status === "failed") return result;
        }
    }
    return { status: "success" };
})();
```

## 关键规范

| 元素 | 说明 |
|------|------|
| `$params` | 参数注入（兼容yanghao.js） |
| `CONFIG` | 配置（包名等） |
| `DEFAULT_TASKS` | 任务列表（向用户展示确认用） |
| `cp()` | CHECKPOINT（进度追踪） |
| `BizTask.xxx` | 单个任务实现 |
| `PROBE_RESULT` | 探针验证结果 |

## 注释原则

- 每段任务开头写注释：做什么、为什么这么做、验证什么
- 不每行注释，只注释必要关键点