# 底部Tab坐标发现方案

## 问题

底部Tab可能用 ImageView 实现（非 TextView），`text()` 或 `textContains()` 找不到文字。

## 发现流程（优先级）

1. `text("Tab名").findOne(2000)` → 找到则click
2. `textContains("Tab名").findOne(2000)` → 找到则click
3. `textStartsWith("Tab名").findOne(2000)` → 找到则click
4. 坐标点击 → 按Tab数量和屏幕宽度估算x坐标
5. 遍历所有View查找contentDescription

## 坐标估算

屏幕宽720，7个底部Tab均匀分布：

| Tab | x坐标 | y坐标 |
|-----|-------|-------|
| 热剧 | ~50 | 1570 |
| 找剧 | ~150 | 1570 |
| 推荐 | ~250 | 1570 |
| 首页 | ~360 | 1570 |
| 小说 | ~460 | 1570 |
| 赚现金 | ~560 | 1570 |
| 我的 | ~650 | 1570 |

```javascript
// ❌ 禁硬编码像素(504,1570 是估算, 换设备失效)
// ✅ 基于控件 bounds 自适应
var tab = text("我的").findOne(2000);
if (tab) click(tab.bounds().centerX(), tab.bounds().centerY());
```

## 快速探查当前哪些Tab可见

```javascript
var texts = [];
var elems = className("android.widget.TextView").find();
for (var i = 0; i < elems.length; i++) {
    var t = elems[i].text();
    if (t && !isFinite(t) && t.length < 5) texts.push(t);
}
console.log("TABS:" + JSON.stringify(texts));
```
