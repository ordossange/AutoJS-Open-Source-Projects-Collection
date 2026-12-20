# 页面分析方法论

## 核心原则

**每次都做完整分析，不要只检查你关心的那个特征。** 漏掉浮窗、弹窗、Tab状态是页面分析不完整的根源。

## 分析步骤

### 1. 基础信息（总是先做）

```javascript
// 查当前页面身份
console.log("ACT:" + currentActivity() + " PKG:" + currentPackage());

// 查底部Tab选中状态
var bars = className("android.widget.LinearLayout").find();
for (var i = 0; i < bars.length; i++) {
    if (bars[i].childCount() == 4 && bars[i].bounds().top > 1400) {
        for (var j = 0; j < 4; j++) {
            var c = bars[i].child(j);
            console.log("TAB:" + j + " selected=" + c.selected());
        }
        break;
    }
}
```

### 2. 全量文字扫描

```javascript
var all = [];
var e = className("android.widget.TextView").find();
for (var i = 0; i < e.length; i++) {
    var s = e[i].text();
    if (s && s.trim()) {
        all.push({text: s.trim().slice(0, 40), bounds: JSON.stringify(e[i].bounds())});
    }
}
console.log("TOTAL:" + all.length + " visible:" + all.filter(x => x.v).length);
// 打印前40条——不要只看前5条
console.log("ALL:" + JSON.stringify(all.slice(0, 40)));
```

### 3. 检查浮窗/弹窗

**警惕：浮窗文字可能不触发 visibleToUser() 的 'true'，或者位于不同的视图层。**

找的特征：
- 屏幕居中、尺寸较小（宽<400, 高<500）的容器
- 有"X"、"关闭"、"知道了"、"好的"字样的元素
- ImageView 位于屏幕非内容区域（右上角 y<200, left>500）
- 系统级弹窗可能不在同一个 layout.xml 中（需要用 perceive 的截图辅助判断）

```javascript
// 找右上角的可点击关闭按钮
var imgs = className("android.widget.ImageView").clickable(true).find();
for (var i = 0; i < imgs.length; i++) {
    var b = imgs[i].bounds();
    // 右上角区域
    if (b.top < 200 && b.left > 500) {
        console.log("CLOSE_BTN: bounds=" + JSON.stringify(b));
    }
}
```

### 4. 检查关键操作元素是否存在

```javascript
// 目标元素是否存在？坐标在哪？是否可见？
var target = textStartsWith("目标文字").visibleToUser().findOne(1000);
if (target) {
    var b = target.bounds();
    console.log("TARGET: text=" + target.text() + 
                " clickable=" + target.clickable() + 
                " bounds=" + JSON.stringify(b));
} else {
    // 降级：不限制visibleToUser再找一次
    target = textStartsWith("目标文字").findOne(1000);
    if (target) console.log("FOUND_NOT_VISIBLE: bounds=" + JSON.stringify(target.bounds()));
}
```

### 5. 检查 Activity 和包名

**注意：currentPackage() 在荣耀设备上不可靠**（高德地图内容已在屏幕但返回 launcher）。

```javascript
// 以页面文字为准，不单信包名
if (currentPackage().indexOf("com.hihonor.android.launcher") >= 0) {
    // 检查是否有高德地图页面文字
    if (textStartsWith("热剧").exists() || textStartsWith("推荐").exists()) {
        console.log("WARN: 包名是launcher但内容在，以页面文字为准");
    }
}
```

## 常见坑点

| 坑 | 后果 | 解决 |
|----|------|------|
| 只看前5条文字 | 漏掉浮窗/弹窗/页面下方的关键内容 | 至少看前40条，全量count |
| 没查底部Tab选中状态 | 不知道在哪个Tab | 查childCount==4且top>1400的容器 |
| 只信currentPackage() | 荣耀设备上误判为未启动 | 同时检查页面文字 |
| 没查元素clickable属性 | 以为点击了其实没生效 | 找不到了用clickCenter(坐标) |
| visibleToUser过滤太严格 | 漏掉叠加层的浮窗元素 | 不用visibleToUser降级一次 |
| XML分析走错目录 | 拿到了旧的数据 | 用最晚的时间戳目录，或用实时脚本查 |
| **设尺寸限制过滤浮窗** | 浮窗容器可能超出预期尺寸（如538x616） | 不设w<500/h<500固定值，直接用全量文字定位 |
| **关键词搜索漏弹窗** | 弹窗按钮文字不可预测（如"开心收下"不是"关闭/X/知道了"） | 不设关键词，全量visibleToUser文字扫一眼就能看到 |
| **看一眼CLOSE_CLICKED就认为成功** | 点了关闭但页面没变，误报成功 | 点击后查AFTER页面是否真的变了，闭包检查"已成功领取"是否还在 |
