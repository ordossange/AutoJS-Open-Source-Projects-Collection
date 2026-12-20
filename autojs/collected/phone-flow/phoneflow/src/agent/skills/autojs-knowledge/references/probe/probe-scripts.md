# 探针脚本模板

## 通用模板

```javascript
// 操作代码放这里
操作代码...

// 探针：等3秒，循环3次，每次间隔2秒
sleep(3000);
var passed = false;
for (var i = 0; i < 3; i++) {
    passed = textContains("预期变化的特征").findOne(1000) != null;
    if (passed) break;
    sleep(2000);
}
console.log("PROBE_RESULT:" + JSON.stringify({passed: passed}));
```

## 场景模板

### 页面导航（新页面出现特征）

```javascript
click("小说");
sleep(3000);
var passed = textContains("推荐榜").findOne(1000) != null;
// 等不到→再等2秒→再试
for (var i = 0; i < 2; i++) {
    if (passed) break;
    sleep(2000);
    passed = textContains("推荐榜").findOne(1000) != null;
}
console.log("PROBE_RESULT:" + JSON.stringify({passed: passed}));
```

### 元素变化（文字消失）

```javascript
click("展开");
sleep(3000);
var passed = !textContains("展开").exists();
console.log("PROBE_RESULT:" + JSON.stringify({passed: passed}));
```

### 签到（状态切换）

```javascript
click("立即签到");
sleep(3000);
var passed = textContains("已签到").exists() || textContains("明日签到").exists();
console.log("PROBE_RESULT:" + JSON.stringify({passed: passed}));
```

### 全量探针（返回全部文字，AI分析）

```javascript
var texts = [];
var elems = className("android.widget.TextView").find();
for (var i = 0; i < elems.length; i++) {
    var t = elems[i].text();
    if (t) texts.push(t);
}
console.log("PROBE_FULL:" + JSON.stringify({texts: texts.slice(0, 30)}));
```
