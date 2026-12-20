# AutoJS 示例库（examples）

> 典型完整脚本示例，供生成 LLM 参考。**每个示例都是完整可用的 action + $p.__result__**。

## 示例1：坐标点击自绘控件（最核心，高德实测）

```javascript
// 场景：高德自绘控件 element.click() 无效，用坐标点击
var t = text("天安门广场").findOne(3000);
if (t) {
  click(t.bounds().centerX(), t.bounds().centerY());  // 坐标点击中心
  sleep(2000);
  $p.__result__ = { ok: true, summary: "点击天安门广场", data: {} };
} else {
  $p.__result__ = { ok: false, error: "未找到天安门广场" };
}
```

## 示例2：输入触发搜索（setText+回车）

```javascript
// 场景：高德终点框输入（input 无效，setText+回车有效）
var tb = text("输入终点").findOne(3000);
if (tb) {
  click(tb.bounds().centerX(), tb.bounds().centerY());  // 坐标点击聚焦（ed.click() 不聚焦）
  sleep(1000);
  // 找可输入 EditText（占位节点可能 enabled=false）
  var eds = className("android.widget.EditText").find();
  var ed = null;
  for (var i=0; i<eds.length; i++) {
    if (eds[i].enabled() && eds[i].bounds().top > 100) { ed = eds[i]; break; }
  }
  if (ed) {
    ed.setText("北京天安门");   // setText 填字
    sleep(500);
    var _sb=text("搜索").findOne(2000); if(_sb) click(_sb.bounds().centerX(),_sb.bounds().centerY()); // 点搜索按钮触发(替代press)车触发搜索
    sleep(2000);
    $p.__result__ = { ok: true, summary: "输入北京天安门", data: { value: ed.text() } };
  } else {
    $p.__result__ = { ok: false, error: "未找到可输入终点框" };
  }
} else {
  $p.__result__ = { ok: false, error: "未找到输入终点" };
}
```

## 示例3：点击搜索结果（找可点击父容器）

```javascript
// 场景：搜索结果项本身不可点（clickable=false），父容器可点
var t = text("天安门广场").findOne(3000);
if (t) {
  var p = t;
  while (p && !p.clickable()) { p = p.parent(); }  // 向上找可点击父容器
  if (p) { p.click(); } else { t.click(); }
  sleep(2500);
  $p.__result__ = { ok: true, summary: "点击搜索结果", data: {} };
}
```

## 示例4：滑动列表翻页

```javascript
// 场景：列表向下滑动加载更多
var w = device.width, h = device.height;
swipe(w/2, h*0.8, w/2, h*0.3, 500);  // 从 80% 高度滑到 30%
sleep(1000);
$p.__result__ = { ok: true, summary: "下滑翻页", data: {} };
```

## 示例5：导航回退（back/home）

```javascript
// 场景：从当前页返回/回桌面
back();        // 返回上一页（注意可能退过头）
sleep(1000);
// home();     // 回桌面
$p.__result__ = { ok: true, summary: "返回", data: {} };
```

## 示例6：探针判断页面（IIFE）

```javascript
// 场景：判断当前是否在目标状态（返回布尔）
(function(){
  var el = id("route_edit_end_text").findOne(3000);
  return el != null && el.text() == "北京天安门";  // 稳定 id + 文本判断
})()
```

## 示例7：打开/关闭 app（navigation）

```javascript
// 打开 app
app.launch("com.autonavi.minimap");
sleep(3000);
$p.__result__ = { ok: true, summary: "打开高德", data: { package: "com.autonavi.minimap" } };
```

## 示例8：点击元素（找可点击祖先 + 结果）

```javascript
// 场景：点击"路线"入口（navigation）
var t = text("路线").findOne(3000);
if (t) {
  var p = t;
  while (p && !p.clickable()) { p = p.parent(); }
  if (p) { p.click(); } else { t.click(); }
  sleep(1500);
  $p.__result__ = { ok: true, summary: "点路线", data: {} };
} else {
  $p.__result__ = { ok: false, error: "未找到路线" };
}
```
