# 底部Tab检测实战经验

## 坑点：文字clickable=false

底部Tab的文字元素 `clickable=false`，`text("首页").click()` 点了白点，不传播到父容器。

```javascript
// ❌ 文字不可点击
text("首页").findOne(2000).click();  // clickable=false

// ✅ 坐标点击（穿透到可点击的父容器）
var e = textStartsWith("赚现金").findOne(2000);
if (e) { var b = e.bounds(); click(b.centerX(), b.centerY()); }

// ✅ className+position（推荐）
var bar = className("android.widget.LinearLayout").find();
for (var i = 0; i < bar.length; i++) {
    if (bar[i].childCount() == 4 && bar[i].bounds().top > 1400) {
        bar[i].child(1).click(); break;
    }
}
```

## 坑点：顶部Tab vs 底部Tab同名

同一页面可能有顶部和底部两份相同文字（如"推荐"同时出现在顶部筛选Tab和底部导航），用y坐标区分：

```javascript
var all = textStartsWith("推荐").find();
var bottomOne = null;
for (var i = 0; i < all.length; i++) {
    if (all[i].bounds().top > 1400) { bottomOne = all[i]; break; }
}
```

## 坑点：Tab文字随页面切换

同一个Tab在不同页面可能有不同名称（"赚现金"↔"福利"），但位置不变：

```javascript
// 找到Tab容器→按位置点，不依赖文字
var bar = className("android.widget.LinearLayout").find();
for (var i = 0; i < bar.length; i++) {
    if (bar[i].childCount() == 4 && bar[i].bounds().top > 1400) {
        bar[i].child(1).click();  // 永远点第2个，不管它叫什么
        break;
    }
}
```

## 确定底部Tab布局

Tab 数量和应用版本有关。已知 高德地图 有两种布局：

| 版本 | Tab数 | 说明 |
|------|-------|------|
| 老版本（2026-06） | 4个 | 首页·福利/赚现金·小说·我的 |
| 新版本（2026-07） | 7个 | 热剧·找剧·推荐·首页·赚现金·小说·我的 |

### 结构差异

新版本的底部Tab栏仍是 `LinearLayout` 包裹多个 `FrameLayout`，但每个 FrameLayout 内可能包含多行文字（如"热剧" 及其图标），因此 childCount 可能是 4~5 而不是 7。

**推荐使用 text 查找 + parent 链到 clickable FrameLayout：**

```javascript
var tabs = className("android.widget.TextView").filter(function(t){
  var txt = t.text();
  return txt && (
    txt.indexOf("首页")>=0 || txt.indexOf("小说")>=0 || 
    txt.indexOf("赚现金")>=0 || txt.indexOf("我的")>=0
  );
}).find();
for(var i=0;i<tabs.length;i++){
  var t = tabs[i];
  var b = t.bounds();
  if(b.top > 1400){
    var p = t.parent();
    while(p && !p.clickable()){ p = p.parent(); }
    if(p && p.clickable()){ p.click(); break; }
  }
}
```

### FrameLayout 结构（XML 示例）

```xml
<LinearLayout bounds="[0,1481][720,1573]" clickable="false">    ← Tab栏容器
  <FrameLayout bounds="[0,1481][180,1573]" clickable="true">    ← "首页" Tab
    <ImageView id="select_icon"/>
    <TextView id="select_tab_text" text="首页 " clickable="false"/>
  </FrameLayout>
  <FrameLayout bounds="[180,1481][360,1573]" clickable="true">  ← Tab2
    ...
  </FrameLayout>
  ...
</LinearLayout>
```

关键发现：**文字 `select_tab_text.clickable=false`，实际点击由外层的 `FrameLayout` 接管。** 直接 `text("首页").click()` 可能不工作。

### 7个Tab时的坐标计算（720×1600 分辨率）

```
Tab位置:  首页 | 推荐 | 找剧 | 热剧 | 赚现金 | 小说 | 我的
中心X:    90  | 180  | 310  | 410  | 515   | 615  | 690
Tab栏Y范围: 1481~1573，中心Y: 1527
```

**注意：** 坐标随设备分辨率变化，从 XML 的 `bounds` 动态获取更可靠。
