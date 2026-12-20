# 底部Tab导航 — 完整经验汇总

## 获取底部Tab栏

不依赖文字，靠结构+位置：

```javascript
var bars = className("android.widget.LinearLayout").find();
for (var i = 0; i < bars.length; i++) {
    if (bars[i].childCount() == 4 && bars[i].bounds().top > 1400) {
        bars[i].child(1).click();  // 第2个 = 福利/赚现金
        break;
    }
}
```

## Tab文字clickable=false

底部Tab的文字元素 `clickable=false`，直接 `click()` 无反应。解决方案：

1. **坐标点击**（穿透到父容器）：
```javascript
var e = textStartsWith("赚现金").findOne(2000);
if (e) { var b = e.bounds(); click(b.centerX(), b.centerY()); }
```

2. **找父容器按位置点**（推荐）：
```javascript
var bar = className("android.widget.LinearLayout").find();
for (var i = 0; i < bar.length; i++) {
    if (bar[i].childCount() == 4 && bar[i].bounds().top > 1400) {
        bar[i].child(1).click(); break;
    }
}
```

## Tab名称会变化

同一个位置Tab在不同页面状态显示不同文字：

| 位置 | 首页状态 | 其他页面 |
|------|---------|---------|
| 第2个 | 赚现金 | 福利 |
| 第4个 | 我的 | 我的（不变） |

**不要依赖文字，依赖位置。**

```javascript
// ❌ text("赚现金").click()  — 在部分页面叫"福利"
// ✅ 找位置 + text双保险
var tab = text("赚现金").findOne(2000) || text("福利").findOne(2000);
if (tab) { var b = tab.bounds(); click(b.centerX(), b.centerY()); }
```

## 顶部Tab vs 底部Tab

同一页可能有相同的文字但位置不同：

| 位置 | y坐标 | 用途 |
|------|-------|------|
| 顶部Tab（热剧/找剧/推荐） | y≈69-153 | 分类筛选 |
| 底部Tab（首页/福利/小说/我的） | y>1493 | 页面导航 |

用 `bounds().top > 1400` 区分底部Tab。

## 底部Tab只显示3-4个

底部Tab栏分两屏：首屏=首页+福利+小说+我的，次屏可能隐藏额外Tab。
确保选择器检查 `childCount==4` 而不是硬编码6。
