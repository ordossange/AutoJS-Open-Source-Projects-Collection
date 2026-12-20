# 前后diff验证法

## 核心原则

**不依赖"知道目标页面叫什么"，依赖"检测到页面变了"。**

```
操作前：记录全部可见文字（before）
操作后：记录全部可见文字（after）
diff = {added: after有before没有的, removed: before有after没有的}

diff有实质变化 → 操作成功 ✅
diff无变化     → 操作失败 ❌ → 重试或降级
```

## 为什么比"判断到达页"更好

| 方法 | 问题 | diff方式 |
|------|------|---------|
| "到小说页了吗？→看有没有推荐榜" | 网络不行→推荐榜没加载→判负 | 变了就行→不管到了哪 |
| "到我的页了吗？→看有没有我的收益" | 首页也显示金币内容→误判 | before也有金币→diff=0→没变 |
| "页面变了但不知道叫什么" | 卡住不知下一步 | 记录diff→AI分析→决策 |

## 测试fun是否有效的标准方法

```javascript
// 1. BEFORE
var b = [];
var e0 = className("android.widget.TextView").find();
for (var i = 0; i < e0.length; i++) {
    var s = e0[i].text();
    if (s && !isFinite(s)) b.push(s);
}

// 2. 执行操作
click(element);
sleep(5000);

// 3. AFTER
var a = [];
var e1 = className("android.widget.TextView").find();
for (var i = 0; i < e1.length; i++) {
    var s = e1[i].text();
    if (s && !isFinite(s)) a.push(s);
}

// 4. DIFF
var added = a.filter(x => b.indexOf(x) < 0);
var removed = b.filter(x => a.indexOf(x) < 0);
console.log("DIFF:" + JSON.stringify({
    added: added.slice(0, 8),
    addedCount: added.length,
    removedCount: removed.length
}));

// 5. 判断
if (added.length > 0 || removed.length > 0) {
    // ✅ 操作有效
} else {
    // ❌ 操作无效（页面没变化）
}
```

## 探针写法（基于diff分析）

diff分析后，选择**新增文字中最独特、最稳定**的一条作为probe目标：

| diff发现 | 探针 |
|---------|------|
| 新增"推荐榜/新书榜/今日必读" | `textContains("推荐榜").findOne(3000)` |
| 新增"我的收益/我的金币" | `textContains("我的收益").findOne(3000)` |
| 新增"全部/新剧/漫剧" | `textContains("全部").findOne(3000)` |
| 新增"来一发弹幕吧" | `textContains("来一发弹幕吧").findOne(3000)` |
| 新增"阅读30秒领" | `textContains("阅读30秒领").findOne(3000)` |
