# 二、API 文档

## 1. 自动化 - 控件操作

### 入门介绍

基于控件的操作指的是选择屏幕上的控件，获取其信息或对其进行操作。对于一般软件而言，基于控件的操作对不同机型有很好的兼容性;但是对于游戏而言，由于游戏界面并不是由控件构成，无法采用本章节的方法，也无法使用本章节的函数。有关游戏脚本的编写，请参考 自动化 - 坐标操作。

基于控件的操作依赖于无障碍服务，因此最好在脚本开头使用 auto ( ) 函数来确保无障碍服务已经启用。如果运行到某个需要权限的语句无障碍服务并没启动，则会抛出异常并跳转到无障碍服务界面。这样的用户体验并不好，因为需要重新运行脚本，后续会加入等待无障碍服务启动并让脚本继续运行的函数。

您也可以在脚本开头使用 "auto" ; 表示这个脚本需要无障碍服务，但是不推荐这种做法，因为这个标记必须在脚本的最开头(前面不能有注释或其他语句、空格等)，我们推荐使用 auto ( ) 函数来确保无障碍服务已启用。### 选择器

UiSelector即选择器，用于通过各种条件选取屏幕上的控件，再对这些控件进行点击、长按等动作。控件通常由文本(text)、描述(desc)、类名(className)、id等属性构成，通过组合这些属性可以精确定位控件。

#### 基本使用示例
```javascript
// 点击文本为"发送"的按钮
text("发送").findOne().click();

// 通过描述属性定位搜索图标并点击
desc("搜索").findOne().click();

// 组合条件定位控件
className("ImageView").depth(10).findOne().click();
```

#### 核心属性与方法
1. **文本相关**
   - `text(str)`: 精确匹配文本
   - `textContains(str)`: 包含指定文本
   - `textStartsWith(prefix)`: 以指定前缀开头
   - `textMatches(reg)`: 匹配正则表达式

2. **描述相关**
   - `desc(str)`: 精确匹配描述
   - `descContains(str)`: 包含指定描述文本

3. **ID相关**
   - `id(resId)`: 匹配控件ID，如`id("action_search")`
   - `idContains(str)`: ID包含指定字符串

4. **类名相关**
   - `className(str)`: 匹配控件类名，如`className("TextView")`
   - `classNameEndsWith(suffix)`: 类名以指定后缀结尾

5. **范围相关**
   - `bounds(left, top, right, bottom)`: 精确匹配控件位置范围
   - `boundsInside(left, top, right, bottom)`: 控件在指定范围内

6. **状态相关**
   - `clickable([b=true])`: 控件是否可点击
   - `scrollable([b=true])`: 控件是否可滑动
   - `enabled([b=true])`: 控件是否启用

#### 查找方法
- `findOne()`: 阻塞等待直到找到控件
- `findOne(timeout)`: 超时等待控件，如`findOne(6000)`
- `findOnce()`: 查找一次，不存在返回null
- `find()`: 返回所有匹配的控件集合
- `exists()`: 判断控件是否存在，返回布尔值

#### 控件操作
- `click()`: 点击控件
- `longClick()`: 长按控件
- `setText(text)`: 设置文本内容
- `scrollForward()`/`scrollBackward()`: 滑动控件

#### 高级用法
```javascript
// 筛选文本长度为10的文本控件
var textControls = className("TextView").filter(function(w) {
  return w.text().length == 10;
});

// 等待包含指定文本的控件出现
textContains("加载完成").waitFor();

// 在屏幕上半部分查找可点击控件
var clickableInTopHalf = className("*").clickable()
  .boundsInside(0, 0, device.width, device.height/2)
  .findOne();
```### 控件和控件集合

#### UiObject（单个控件）
UiObject代表屏幕上的单个控件，可通过选择器的`findOne()`、`findOnce()`等方法获取。提供控件操作和属性获取功能。

##### 基本操作方法
| 方法 | 描述 | 示例 |
|------|------|------|
| `click()` | 点击控件，返回是否成功 | `text("确定").findOne().click()` |
| `clickCenter()` | 点击控件中心点 | `desc("菜单").findOne().clickCenter()` |
| `longClick()` | 长按控件 | `id("item").findOne().longClick()` |
| `setText(text)` | 设置输入框文本 | `className("EditText").findOne().setText("内容")` |
| `scrollForward()` | 向前滑动（上/左） | `scrollable().findOne().scrollForward()` |
| `scrollBackward()` | 向后滑动（下/右） | `scrollable().findOne().scrollBackward()` |

##### 文本操作
```javascript
var et = className("EditText").findOne();
et.setSelection(0, 2); // 选中前2个字符
et.copy(); // 复制选中内容
et.cut(); // 剪切选中内容
setClip("粘贴内容"); 
et.paste(); // 粘贴剪贴板内容
```

##### 层次结构方法
- `children()`: 返回子控件集合
- `child(i)`: 获取第i个子控件
- `parent()`: 获取父控件
- `childCount()`: 获取子控件数量

```javascript
// 遍历列表控件的子项
var list = className("AbsListView").findOne();
for (var i = 0; i < list.childCount(); i++) {
  var item = list.child(i);
  log(item.text());
}
```

##### 属性获取
- `bounds()`: 获取控件在屏幕上的位置范围
- `text()`: 获取控件文本内容
- `id()`: 获取控件ID
- `drawingOrder()`: 获取绘制顺序（Android 7.0+）

```javascript
var btn = text("确定").findOne();
var rect = btn.bounds(); // 获取位置
click(rect.centerX(), rect.centerY()); // 坐标点击
```

#### UiCollection（控件集合）
UiCollection是控件对象的集合，通过选择器的`find()`、`untilFind()`方法返回，支持数组操作。

##### 基本属性与方法
- `size()`/`length`: 获取集合大小
- `get(i)`/`[i]`: 获取第i个控件
- `empty()`: 判断是否为空
- `forEach(func)`: 遍历集合

```javascript
// 遍历所有文本控件
className("TextView").find().forEach(function(tv) {
  if (tv.text()) log(tv.text());
});
```

##### 批量操作
集合对象支持直接调用控件方法，对所有元素执行操作：
```javascript
// 点击所有可点击控件
className("*").clickable().find().click();
```

##### 高级查找
- `find(selector)`: 在集合内递归查找符合条件的控件
- `findOne(selector)`: 查找第一个符合条件的控件

```javascript
// 在列表项中查找点赞按钮
var listItems = id("list_item").find();
var likeButtons = listItems.find(id("like_btn"));
```### automator与其他函数

#### auto模块（无障碍服务控制）
提供无障碍服务的启用、配置和状态查询功能，是基于控件操作的基础。

##### 核心方法
| 方法 | 描述 | 示例 |
|------|------|------|
| `auto([mode])` | 启用无障碍服务，mode可选"fast"或"normal" | `auto("fast"); // 快速模式` |
| `auto.waitFor()` | 等待无障碍服务启动，启动后继续执行 | `auto.waitFor(); // 阻塞等待` |
| `auto.setMode(mode)` | 设置无障碍模式 | `auto.setMode("normal");` |
| `auto.setFlags(flags)` | 启用高级特性（需Android 5.0+） | `auto.setFlags(["useShell"]);` |

##### 窗口控制
```javascript
// 设置窗口过滤器，仅在QQ窗口中搜索控件
auto.setWindowFilter(function(window) {
  return window.title == "QQ";
});

// 获取当前窗口根元素
var root = auto.root;
// 获取所有窗口根元素
var roots = auto.windowRoots;
```

#### automator工具函数
提供快捷的界面操作函数，可直接调用或通过automator对象访问。

##### 点击与长按
```javascript
// 点击文本为"确定"的控件
click("确定");

// 长按第2个"选项"文本（索引从0开始）
longClick("选项", 1);

// 坐标区域点击（录制脚本常用）
click(100, 200, 300, 400);
```

##### 滑动操作
```javascript
// 下滑屏幕（默认最大可滑动控件）
scrollDown();

// 上滑第1个可滑动控件（索引0）
scrollUp(0);
```

##### 文本输入
```javascript
// 设置第1个输入框文本（覆盖原有内容）
setText(0, "用户名");

// 向所有输入框追加文本
input("追加内容");
```

##### 高级功能
```javascript
// 无障碍截图（需Android 11+）
var img = automator.takeScreenshot();
images.save(img, "/sdcard/screenshot.png");

// 切换输入法（需Android 11+）
automator.switchToInputMethod("com.sohu.inputmethod.sogou");

// 模拟耳机按键（接听/挂断电话）
automator.headsetHook();
```

#### Rect类（几何区域）
表示控件的边界范围，提供几何计算功能，通过`bounds()`方法获取。

##### 属性与方法
| 成员 | 类型 | 描述 |
|------|------|------|
| `left` | number | 左边界x坐标 |
| `right` | number | 右边界x坐标 |
| `top` | number | 上边界y坐标 |
| `bottom` | number | 下边界y坐标 |
| `centerX()` | function | 返回中心x坐标 |
| `centerY()` | function | 返回中心y坐标 |
| `width()` | function | 返回宽度 |
| `height()` | function | 返回高度 |
| `contains(r)` | function | 判断是否包含另一个Rect |

##### 使用示例
```javascript
var btnBounds = text("按钮").findOne().bounds();
log("宽度: " + btnBounds.width());
log("中心坐标: " + btnBounds.centerX() + "," + btnBounds.centerY());

// 判断点是否在控件内
var point = {x: 500, y: 300};
var isInside = btnBounds.contains({
  left: point.x, top: point.y,
  right: point.x, bottom: point.y
});
```## 2. 自动化 - 坐标操作

基于坐标的操作适用于无控件界面（如游戏），通过屏幕坐标直接模拟触摸动作。支持基础点击滑动、手势模拟及root权限高级操作。

### 屏幕坐标适配
#### `setScreenMetrics(width, height)`
设置脚本设计时的屏幕分辨率，实现不同设备间的坐标自动放缩。

```javascript
// 设计分辨率为1080x1920
setScreenMetrics(1080, 1920);
// 在540x960设备上会自动缩放到(400, 100)
click(800, 200);
```

### 基础触摸操作（Android 7.0+）
无需root权限，通过系统API模拟触摸动作。

| 方法 | 描述 | 示例 |
|------|------|------|
| `click(x, y)` | 点击坐标(x,y) | `click(500, 1000);` |
| `longClick(x, y)` | 长按坐标(x,y) | `longClick(300, 500);` |
| `press(x, y, duration)` | 按住坐标指定时长(ms) | `press(500, 500, 200);` |
| `swipe(x1,y1,x2,y2,duration)` | 滑动操作 | `swipe(100,200,800,200,500);` |

#### 手势与多点触摸
```javascript
// 复杂手势（1秒内画V字）
gesture(1000, [200, 800], [500, 500], [800, 800]);

// 双指捏合（缩小图片）
gestures(
  [0, 500, [800, 300], [500, 600]],  // 手指1：右上→中间
  [0, 500, [300, 900], [500, 600]]   // 手指2：左下→中间
);
```

### Root权限高级操作
需root或adb权限，支持底层触摸模拟，适用于游戏等高实时性场景。

#### 简易命令（异步非阻塞）
```javascript
// 点击(100,200)，需root权限
Tap(100, 200);
sleep(200);  // 必须添加延迟

// 滑动操作，500ms完成
Swipe(100, 500, 800, 500, 500);
sleep(500);
```

#### RootAutomator类（推荐）
```javascript
var ra = new RootAutomator();
events.on('exit', () => ra.exit());  // 确保脚本结束时退出

// 单点点击
ra.tap(500, 500);

// 多点触摸（双指点击）
ra.tap(300, 400, 1);  // 手指1
ra.tap(700, 400, 2);  // 手指2

// 滑动操作
ra.swipe(100, 500, 900, 500, 300);
```

#### RootAutomator2类（兼容性更佳）
支持复杂手势和动态触摸控制：
```javascript
const ra = new RootAutomator2({root: true});

// 长按中心点500ms
ra.press(device.width/2, device.height/2, 500);

// 双指捏合缩放
ra.touchDown([
  {x: 200, y: 200, id: 0},  // 手指0
  {x: 800, y: 800, id: 1}   // 手指1
]);
// 移动手指
ra.touchMove([
  {x: 400, y: 400, id: 0},
  {x: 600, y: 600, id: 1}
]);
ra.touchUp();
ra.flush();  // 等待操作完成
ra.exit();   // 释放资源
```

### 控件与坐标结合使用
```javascript
// 获取控件中心坐标并点击
var btn = id("close_btn").findOne();
var center = btn.bounds().center();
click(center.x, center.y);

// root权限点击
Tap(center.x, center.y);
```## 3. app - 应用

app模块提供应用管理、交互功能，包括启动应用、处理文件、发送意图等核心操作。

### 应用信息获取
#### 版本信息
```javascript
// 获取版本号和版本名称
log("版本号: " + app.versionCode);      // 输出示例: 256
log("版本名称: " + app.versionName);    // 输出示例: "3.0.0 Beta"
```

#### 包名与应用名互转
```javascript
// 根据应用名获取包名
var qqPackage = app.getPackageName("QQ");  // 返回: "com.tencent.mobileqq"

// 根据包名获取应用名
var appName = app.getAppName("com.tencent.mm");  // 返回: "微信"
```

### 应用启动与管理
#### 启动应用
| 方法 | 描述 | 示例 |
|------|------|------|
| `launchApp(name)` | 通过应用名启动 | `launchApp("云控");` |
| `launch(package)` | 通过包名启动 | `launch("com.tencent.mm");` |
| `launchPackage(package)` | 同launch() | `launchPackage("com.tencent.mobileqq");` |

#### 应用设置与卸载
```javascript
// 打开应用设置页面
app.openAppSetting("com.tencent.mm");

// 卸载应用（会弹出系统确认框）
app.uninstall("com.tencent.mobileqq");
```

### 文件操作
#### 查看与编辑文件
```javascript
// 用默认应用查看文件
app.viewFile("/sdcard/Documents/report.pdf");

// 用默认应用编辑文件
app.editFile("/sdcard/Download/note.txt");
```

### 系统交互
#### 打开URL与发送邮件
```javascript
// 用浏览器打开网页
app.openUrl("https://www.example.com");

// 发送邮件
app.sendEmail({
  email: ["user@example.com", "admin@example.com"],  // 收件人
  cc: "cc@example.com",                             // 抄送
  subject: "API使用反馈",                            // 主题
  text: "这是一封测试邮件",                           // 正文
  attachment: "/sdcard/report.pdf"                   // 附件
});
```

### 意图操作（Intent）
通过Intent实现应用间通信，支持启动Activity、发送广播等高级功能。

#### 基础用法
```javascript
// 构造并启动意图（打开图片）
app.startActivity({
  action: "VIEW",          // 动作：查看
  type: "image/png",       // MIME类型
  data: "file:///sdcard/photo.png"  // 数据URI
});
```

#### 高级意图（需root权限）
```javascript
// 跳转到指定应用的特定Activity
app.startActivity({
  packageName: "com.Cloudcontrol.script",
  className: "com.Cloudcontrol.script.SettingsActivity",
  root: true  // 使用root权限
});
```

#### 发送广播
```javascript
// 发送自定义广播
app.sendBroadcast({
  action: "com.example.MY_ACTION",
  extras: { key: "value" }  // 附加数据
});
```

### 应用列表获取
```javascript
// 获取已安装应用列表（仅系统应用）
var systemApps = app.getInstalledApps({
  get: ["meta_data", "permissions"],  // 获取元数据和权限信息
  match: ["system_only"]              // 仅匹配系统应用
});

systemApps.forEach(appInfo => {
  log(appInfo.packageName + ": " + appInfo.name);
});
```## 4. base64

base64模块提供字符串与Base64编码之间的转换功能。

### 核心方法

#### `$base64.encode(str, encoding = 'utf-8')`
**功能**：将字符串进行Base64编码  
**参数**：
- `str`：要编码的字符串
- `encoding`：字符编码，默认'utf-8'  
**返回**：Base64编码后的字符串

```javascript
// 编码示例
var encoded = $base64.encode("test");
log(encoded);  // 输出: dGVzdA==
```

#### `$base64.decode(str, encoding = 'utf-8')`
**功能**：将Base64编码字符串解码  
**参数**：
- `str`：要解码的Base64字符串
- `encoding`：字符编码，默认'utf-8'  
**返回**：解码后的原始字符串

```javascript
// 解码示例
var decoded = $base64.decode("dGVzdA==");
log(decoded);  // 输出: test
```## 5. colors - 颜色

colors模块提供颜色值的解析、转换和通道操作功能，支持RGB和ARGB颜色模型。

### 颜色表示方法
CloudControl支持两种颜色表示形式：
- **字符串格式**：`#AARRGGBB` 或 `#RRGGBB`（AA为透明度，默认FF）
- **整数格式**：`0xAARRGGBB`（32位十六进制整数）

### 核心操作函数

#### 颜色转换
| 方法 | 描述 | 示例 |
|------|------|------|
| `colors.toString(color)` | 整数转字符串 | `colors.toString(0xFFFF0000) → "#FFFF0000"` |
| `colors.parseColor(str)` | 字符串转整数 | `colors.parseColor("#FF0000") → 0xFFFF0000` |

#### 通道提取
```javascript
var color = 0xFFFF8800; // 橙色（不透明）
log("R: " + colors.red(color));   // 255
log("G: " + colors.green(color)); // 136
log("B: " + colors.blue(color));  // 0
log("A: " + colors.alpha(color)); // 255（完全不透明）
```

#### 颜色合成
```javascript
// 创建RGB颜色（默认不透明）
var red = colors.rgb(255, 0, 0);       // 0xFFFF0000

// 创建ARGB颜色（带透明度）
var semiRed = colors.argb(128, 255, 0, 0); // 0x80FF0000（半透明红色）
```

### 预设颜色常量
| 常量 | 颜色值 | 描述 |
|------|--------|------|
| `colors.BLACK` | `#FF000000` | 黑色 |
| `colors.WHITE` | `#FFFFFFFF` | 白色 |
| `colors.RED` | `#FFFF0000` | 红色 |
| `colors.GREEN` | `#FF00FF00` | 绿色 |
| `colors.BLUE` | `#FF0000FF` | 蓝色 |
| `colors.YELLOW` | `#FFFFFF00` | 黄色 |
| `colors.TRANSPARENT` | `#00000000` | 完全透明 |

#### 常量使用示例
```javascript
// 使用预设颜色绘制
var canvas = new Canvas();
canvas.drawColor(colors.YELLOW); // 绘制黄色背景
```## 6. canvas - 画布

canvas模块提供2D图形绘制功能，支持基本图形、文字、图像绘制及矩阵变换，适用于简单游戏开发和图片编辑。

### 基础概念
- **坐标系**：左上角为原点，向右为X轴正方向，向下为Y轴正方向
- **画笔(Paint)**：控制绘制样式（颜色、粗细、填充模式等）
- **路径(Path)**：复杂图形的绘制路径

### 画布准备
```javascript
// 创建画笔
let paint = new Paint();
paint.setColor(colors.RED);       // 设置颜色
paint.setStyle(Paint.Style.FILL); // 填充模式
paint.setStrokeWidth(5);          // 线条宽度

// 获取画布（假设在UI中已有Canvas控件）
let canvas = ui.canvasView.getCanvas();
```

### 绘制颜色
| 方法 | 描述 | 示例 |
|------|------|------|
| `drawRGB(r, g, b)` | 填充RGB颜色 | `canvas.drawRGB(255, 255, 0);` |
| `drawARGB(a, r, g, b)` | 填充ARGB颜色 | `canvas.drawARGB(128, 255, 0, 0);` |
| `drawColor(color)` | 填充颜色值 | `canvas.drawColor(colors.YELLOW);` |

### 几何图形绘制
#### 点和线
```javascript
// 绘制单点
canvas.drawPoint(100, 200, paint);

// 绘制多点
canvas.drawPoints([100, 200, 300, 400, 500, 600], paint);

// 绘制线段
canvas.drawLine(0, 0, canvas.getWidth(), canvas.getHeight(), paint);

// 绘制多线段
canvas.drawLines([0,0, 100,100, 200,200, 300,300], paint);
```

#### 矩形和圆角矩形
```javascript
// 绘制矩形（填充）
canvas.drawRect(100, 100, 300, 300, paint);

// 绘制圆角矩形（描边）
paint.setStyle(Paint.Style.STROKE);
canvas.drawRoundRect(400, 100, 600, 300, 20, 20, paint); // rx, ry为圆角半径
```

#### 圆形和椭圆
```javascript
// 绘制圆形
canvas.drawCircle(500, 500, 100, paint); // 圆心(500,500)，半径100

// 绘制椭圆
canvas.drawOval(200, 700, 600, 900, paint); // 外接矩形
```

#### 圆弧和扇形
```javascript
// 绘制圆弧（扇形）
canvas.drawArc(200, 200, 400, 400, 0, 120, true, paint); 
// 参数：外接矩形、起始角(0°为3点方向)、扫过角度、是否连接圆心

// 绘制圆弧（弧线）
paint.setStyle(Paint.Style.STROKE);
canvas.drawArc(200, 200, 400, 400, 180, 180, false, paint);
```

### 文字绘制
```javascript
paint.setTextSize(40); // 设置文字大小
paint.setTextAlign(Paint.Align.CENTER); // 文字对齐方式

// 绘制普通文字
canvas.drawText("Hello Canvas", canvas.getWidth()/2, 500, paint);

// 沿路径绘制文字
let path = new Path();
path.moveTo(100, 600);
path.quadTo(300, 400, 500, 600); // 二次贝塞尔曲线
canvas.drawTextOnPath("Curved Text", path, 0, 0, paint);
```

### 图像绘制
```javascript
// 绘制位图
let bitmap = images.read("/sdcard/image.png");
canvas.drawBitmap(bitmap, 100, 100, paint);

// 绘制图章
let picture = new Picture();
// ... 录制图章内容 ...
canvas.drawPicture(picture);
```

### 矩阵变换
变换会影响后续所有绘制操作，可通过`save()`和`restore()`保存/恢复状态。

```javascript
canvas.save(); // 保存当前状态

// 平移
canvas.translate(200, 300);

// 缩放（以(100,100)为中心放大2倍）
canvas.scale(2, 2, 100, 100);

// 旋转（以中心旋转30度）
canvas.rotate(30, canvas.getWidth()/2, canvas.getHeight()/2);

// 切变
canvas.skew(0.5, 0);

// 绘制变换后的图形
canvas.drawRect(0, 0, 100, 100, paint);

canvas.restore(); // 恢复到保存前的状态
```

### 常用属性
```javascript
// 获取画布尺寸
let width = canvas.getWidth();
let height = canvas.getHeight();
```

> **参考**：[Android Canvas 官方文档](https://developer.android.com/reference/android/graphics/Canvas)## 7. console - 控制台

console模块提供调试信息输出、用户交互和日志管理功能，支持多种日志级别和控制台控制。

### 控制台显示控制
```javascript
// 显示控制台悬浮窗（需悬浮窗权限）
console.show();

// 设置控制台位置和大小
console.setPosition(100, 200); // 坐标(x, y)
console.setSize(500, 400);     // 宽高(px)

// 隐藏控制台
console.hide();

// 清空控制台内容
console.clear();
```

### 日志输出
支持不同级别日志，显示颜色和优先级不同：

| 方法 | 颜色 | 描述 | 示例 |
|------|------|------|------|
| `log()` | 默认 | 普通日志 | `console.log("调试信息")` |
| `verbose()` | 灰色 | 详细日志（低优先级） | `console.verbose("详细过程")` |
| `info()` | 绿色 | 重要信息 | `console.info("操作成功")` |
| `warn()` | 蓝色 | 警告信息 | `console.warn("内存不足")` |
| `error()` | 红色 | 错误信息 | `console.error("文件不存在")` |

#### 格式化输出
```javascript
let name = "CloudControl";
let version = "3.0";
console.log("欢迎使用 %s v%s", name, version); // 占位符替换
console.log("数值:", 123, "布尔值:", true);   // 多参数输出
```

### 调试工具
#### 断言
```javascript
// 断言失败时输出错误并停止脚本
console.assert(1 + 1 === 2, "数学计算错误");
```

#### 性能计时
```javascript
console.time("循环耗时"); // 启动定时器
for (let i = 0; i < 100000; i++) {
  // 执行测试代码
}
console.timeEnd("循环耗时"); // 结束计时并输出（单位：ms）
```

#### 堆栈跟踪
```javascript
function test() {
  console.trace("追踪调用栈"); // 输出当前调用栈信息
}
test();
```

### 用户输入交互
#### 带计算的输入
```javascript
// 输入内容会被eval计算
let num = console.input("请输入数字:");
log("结果:", num * 2); // 输入"5" → 输出10
```

#### 原始输入
```javascript
// 直接返回输入字符串
let text = console.rawInput("请输入文本:");
log("你输入了:", text); // 输入"5" → 输出"5"
```

### 日志配置
```javascript
// 配置日志保存到文件
console.setGlobalLogConfig({
  file: "/sdcard/script_log.txt",       // 日志文件路径
  maxFileSize: 1024 * 1024,             // 最大文件大小(1MB)
  maxBackupSize: 3,                     // 最大备份文件数
  rootLevel: "INFO",                    // 日志级别(只保存INFO及以上)
  filePattern: "%d{yyyy-MM-dd HH:mm:ss} [%p] %m%n" // 日志格式
});
```

### 全局函数
```javascript
// 等价于console.log()
log("全局日志函数");

// 等价于console.log()
print("另一个全局日志函数");
```## 8. crypto - 加解密与消息摘要

crypto模块提供消息摘要、对称加密、非对称加密功能，支持MD5、SHA、AES、RSA等算法（Pro 8.0.0+可用）。

### 消息摘要
计算数据的哈希值，支持MD5、SHA系列算法。

#### `$crypto.digest(data, algorithm[, options])`
**参数**：
- `data`：输入数据（字符串、文件路径等）
- `algorithm`：算法名称（MD5、SHA-1、SHA-256等）
- `options`：输入输出格式配置

**示例**：
```javascript
// 字符串MD5摘要（默认输出hex）
console.log($crypto.digest("abc", "MD5")); // 900150983cd24fb0d6963f7d28e17f72

// 文件SHA-256摘要
console.log($crypto.digest("/sdcard/test.txt", "SHA-256", {
  input: "file",
  output: "hex"
}));

// 自定义输入输出格式
let result = $crypto.digest("test", "SHA-1", {
  input: "string",
  output: "base64",
  encoding: "utf-8"
});
```

### 对称加密
使用相同密钥进行加密和解密，支持AES等算法。

#### `$crypto.encrypt(data, key, algorithm[, options])`
#### `$crypto.decrypt(data, key, algorithm[, options])`

**示例 - AES加密解密**：
```javascript
// 创建128位密钥（AES-128要求16字节）
let key = new $crypto.Key("1234567890123456"); // 16字符=128位

// 加密字符串
let cipherText = $crypto.encrypt("Hello World", key, "AES", {
  output: "base64"
});
log("加密结果:", cipherText);

// 解密
let plainText = $crypto.decrypt(cipherText, key, "AES", {
  input: "base64",
  output: "string"
});
log("解密结果:", plainText); // Hello World
```

**支持的AES模式**：
- AES/ECB/PKCS5Padding（默认）
- AES/CBC/PKCS5Padding（需指定IV向量）
- AES/CTR/NoPadding等

### 非对称加密
使用公钥/私钥对进行加密解密，支持RSA算法。

#### 密钥对生成与使用
```javascript
// 生成RSA密钥对（默认2048位）
let keyPair = $crypto.generateKeyPair("RSA");
log("公钥:", keyPair.publicKey);
log("私钥:", keyPair.privateKey);

// 公钥加密，私钥解密
let encrypted = $crypto.encrypt("机密数据", keyPair.publicKey, "RSA/ECB/PKCS1Padding", {
  output: "base64"
});

let decrypted = $crypto.decrypt(encrypted, keyPair.privateKey, "RSA/ECB/PKCS1Padding", {
  input: "base64",
  output: "string"
});
log("解密结果:", decrypted);
```

### 密钥对象
#### Key（对称密钥）
```javascript
// 从字符串创建密钥
let key = new $crypto.Key("mysecretkey123");

// 从base64创建密钥
let keyFromBase64 = new $crypto.Key("bXlzZWNyZXRrZXkxMjM=", {
  input: "base64"
});

// 获取密钥二进制数据
let keyBytes = key.data;
```

#### KeyPair（非对称密钥对）
```javascript
// 从公钥/私钥数据创建密钥对
let keyPair = new $crypto.KeyPair(publicKeyData, privateKeyData, {
  input: "base64"
});

// 访问公钥和私钥
let publicKey = keyPair.publicKey;
let privateKey = keyPair.privateKey;
```

### 输入输出格式配置
通过`options`参数控制数据格式：

| 选项 | 描述 | 可选值 |
|------|------|--------|
| `input` | 输入数据类型 | string, base64, hex, bytes, file |
| `output` | 输出数据类型 | string, base64, hex, bytes, file |
| `dest` | 输出文件路径（output为file时） | 文件系统路径 |
| `encoding` | 字符串编码 | utf-8, gbk等 |
| `iv` | 初始化向量（AES-CBC等模式） | 二进制或base64字符串 |

**文件加密示例**：
```javascript
// 加密文件并输出到新文件
$crypto.encrypt("/sdcard/input.txt", key, "AES", {
  input: "file",
  output: "file",
  dest: "/sdcard/encrypted.bin"
});
```## 9. debug - 调试工具

debug模块提供高级调试功能，包括内存分析、错误跟踪和内存泄露检测（Pro 8.7.0+可用）。

### 内存转储
#### `$debug.dumpHprof(file)`
将进程内存状态转储到文件，用于诊断内存问题。

**参数**：
- `file`：输出文件路径

**示例**：
```javascript
// 转储内存到文件（可能需要几分钟）
$debug.dumpHprof("/sdcard/debug/memory_dump.hprof");
log("内存转储完成");
```

> **注意**：转储过程中进程会暂时无响应，请勿操作设备。

#### `$debug.dumpAndSendHprof([file])`
转储内存并压缩为ZIP文件，方便发送给开发者分析。

**示例**：
```javascript
// 自动压缩并保存到默认路径
$debug.dumpAndSendHprof(); 
// 或指定路径
$debug.dumpAndSendHprof("/sdcard/debug/dump.zip");
```

### 错误跟踪
#### `$debug.getStackTrace(error)`
获取异常的详细堆栈跟踪信息。

**示例**：
```javascript
try {
  // 故意引发错误
  undefinedVariable++;
} catch (e) {
  // 输出详细堆栈
  console.error("错误堆栈:\n" + $debug.getStackTrace(e));
}
```

### 内存泄露检测
#### `$debug.setMemoryLeakDetectionEnabled(enabled)`
启用/禁用内存泄露检测，监控未手动回收的资源（如图片）。

**示例**：
```javascript
// 启用内存泄露检测
$debug.setMemoryLeakDetectionEnabled(true);

// 以下代码会导致内存泄露（未回收图片）
requestScreenCapture();
for (let i = 0; i < 10; i++) {
  let img = captureScreen().clone();
  // 正确做法：使用后调用 img.recycle()
}

// 触发垃圾回收，检测泄露
$debug.gc();
// 检查日志中的泄露提示
```

### 垃圾回收
#### `$debug.gc()`
建议JVM执行垃圾回收（非强制）。

**示例**：
```javascript
// 手动触发垃圾回收
$debug.gc();
log("已建议JVM进行垃圾回收");
```## 10. device - 设备

device模块提供设备硬件信息查询和系统设置控制功能，包括屏幕、音量、电源等管理。

### 设备基本信息
#### 硬件与系统信息
| 属性 | 描述 | 示例值 |
|------|------|--------|
| `width` | 屏幕宽度(px) | `1080` |
| `height` | 屏幕高度(px) | `1920` |
| `brand` | 设备品牌 | `"Xiaomi"` |
| `model` | 设备型号 | `"MI 8"` |
| `sdkInt` | Android API版本 | `28` (Android 9) |
| `release` | Android系统版本 | `"9"` |
| `fingerprint` | 设备唯一标识 | `"xiaomi/dipper/dipper:9/PKQ1.180729.001/V10.2.2.0.PEACNXM"` |

#### 标识符获取
```javascript
// 获取设备标识
log("IMEI: " + device.getIMEI());
log("Android ID: " + device.getAndroidId());
log("MAC地址: " + device.getMacAddress()); // 需要WLAN连接
```

### 显示控制
#### 亮度管理
```javascript
// 获取当前亮度(0-255)
let brightness = device.getBrightness();
log("当前亮度: " + brightness);

// 设置手动亮度
device.setBrightness(150); // 需要"修改系统设置"权限

// 获取亮度模式(0:手动, 1:自动)
let mode = device.getBrightnessMode();
// 设置为自动亮度
device.setBrightnessMode(1);
```

### 音量控制
#### 音量获取与设置
```javascript
// 获取媒体音量
let musicVol = device.getMusicVolume();
log("媒体音量: " + musicVol + "/" + device.getMusicMaxVolume());

// 设置通知音量(0-最大音量)
device.setNotificationVolume(5); // 需要"修改系统设置"权限

// 调整闹钟音量
device.setAlarmVolume(device.getAlarmMaxVolume() * 0.8);
```

### 电源与内存
#### 电池与内存信息
```javascript
// 电池状态
log("电量: " + device.getBattery() + "%");
log("充电中: " + device.isCharging());

// 内存信息
let totalMem = device.getTotalMem() / (1024 * 1024); // 转为MB
let availMem = device.getAvailMem() / (1024 * 1024);
log(`总内存: ${totalMem.toFixed(1)}MB, 可用: ${availMem.toFixed(1)}MB`);
```

### 屏幕管理
#### 屏幕状态控制
```javascript
// 检查屏幕是否亮屏
if (!device.isScreenOn()) {
  device.wakeUp(); // 唤醒屏幕
}

// 保持屏幕常亮(1小时)
device.keepScreenOn(3600 * 1000);

// 保持屏幕常亮但允许变暗
device.keepScreenDim();

// 取消屏幕常亮
device.cancelKeepingAwake();
```

### 硬件控制
#### 震动控制
```javascript
// 震动2秒
device.vibrate(2000);

// 取消震动
setTimeout(() => {
  device.cancelVibration();
}, 1000);
```

> **注意**：部分功能（如修改亮度、音量）需要"修改系统设置"权限，首次调用会跳转权限申请界面。## 11. dialogs - 对话框

dialogs模块提供多种用户交互对话框，支持基础提示、输入、选择及自定义界面，适用于同步和UI异步场景。

### 基础对话框
#### 警告框（alert）
```javascript
// 简单提示
dialogs.alert("操作成功", "数据已保存");

// UI模式下的Promise回调
"ui";
dialogs.alert("提示", "请先登录")
  .then(() => {
    // 点击确定后执行
    openLoginPage();
  });
```

#### 确认框（confirm）
```javascript
// 同步模式
let agree = dialogs.confirm("确认", "是否删除该文件?");
if (agree) {
  deleteFile();
}

// 异步回调模式
dialogs.confirm("提示", "退出当前账号?", (agree) => {
  if (agree) {
    logout();
  }
});
```

#### 输入框
| 方法 | 描述 | 示例 |
|------|------|------|
| `rawInput()` | 返回原始字符串 | `let name = dialogs.rawInput("姓名", "张三");` |
| `input()` | 自动eval输入内容 | `let age = dialogs.input("年龄", "18"); // 返回数字18` |
| `prompt()` | 同rawInput() | `let addr = dialogs.prompt("地址");` |

### 选择对话框
#### 列表选择（select）
```javascript
let options = ["选项A", "选项B", "选项C"];
let index = dialogs.select("请选择", options);
if (index >= 0) {
  log("选择了: " + options[index]);
}
```

#### 单选框（singleChoice）
```javascript
let fruits = ["苹果", "香蕉", "橙子"];
let selected = dialogs.singleChoice("水果偏好", fruits, 1); // 默认选中第二项
log("你喜欢: " + fruits[selected]);
```

#### 多选框（multiChoice）
```javascript
let hobbies = ["读书", "运动", "游戏"];
let selectedIndices = dialogs.multiChoice("兴趣爱好", hobbies, [0, 2]); // 默认选中0和2项
log("选中的索引: " + selectedIndices);
```

### 自定义对话框（build）
通过`dialogs.build()`创建高度自定义的对话框：

#### 基础配置
```javascript
dialogs.build({
  title: "自定义对话框",
  content: "这是一个带按钮的对话框",
  positive: "确定",    // 右侧按钮
  negative: "取消",    // 左侧按钮
  neutral: "帮助"      // 中间按钮
})
.on("positive", () => {
  toast("点击了确定");
})
.on("negative", () => {
  toast("点击了取消");
})
.on("neutral", () => {
  app.openUrl("https://help.example.com");
})
.show();
```

#### 进度对话框
```javascript
let progressDialog = dialogs.build({
  title: "下载中",
  progress: {
    max: -1,         // -1表示无限循环进度条
    horizontal: true // 水平样式
  },
  cancelable: false  // 不可取消
}).show();

// 模拟下载完成后关闭
setTimeout(() => {
  progressDialog.dismiss();
}, 3000);
```

#### 输入对话框
```javascript
dialogs.build({
  title: "账号登录",
  inputHint: "请输入手机号",
  inputPrefill: "13800138000"
})
.on("input", (text) => {
  log("输入的手机号: " + text);
})
.show();
```

#### 列表对话框
```javascript
dialogs.build({
  title: "单选列表",
  items: ["红色", "绿色", "蓝色"],
  itemsSelectMode: "single",
  itemsSelectedIndex: 1
})
.on("single_choice", (index, item) => {
  toast("选择了: " + item);
})
.show();
```

### 对话框事件
自定义对话框支持多种事件监听：

| 事件 | 触发时机 | 回调参数 |
|------|----------|----------|
| `show` | 对话框显示时 | dialog |
| `dismiss` | 对话框消失时 | dialog |
| `cancel` | 对话框被取消时 | dialog |
| `positive` | 确定按钮点击 | dialog |
| `negative` | 取消按钮点击 | dialog |
| `neutral` | 中性按钮点击 | dialog |
| `input` | 输入框确定时 | text, dialog |
| `single_choice` | 单选确定时 | index, item, dialog |
| `multi_choice` | 多选确定时 | indices, items, dialog |

### 对话框类型设置
```javascript
// 设置默认对话框类型
dialogs.setDefaultDialogType("foreground-or-overlay");
// 可选类型: overlay, app, app-or-overlay, foreground-or-overlay
```

> **注意**：UI模式下所有对话框操作均为异步，需使用回调或Promise处理结果。## 12. engines - 脚本引擎

engines模块提供脚本执行环境管理功能，支持运行外部脚本、控制脚本生命周期及跨脚本通信。

### 脚本执行
#### 运行字符串脚本
```javascript
// 简单执行
engines.execScript("hello", "toastLog('Hello World')");

// 循环执行（10次，间隔3秒）
engines.execScript("loop", "toastLog('循环执行')", {
  loopTimes: 10,
  interval: 3000
});
```

#### 运行脚本文件
```javascript
// 运行JS脚本
engines.execScriptFile("/sdcard/scripts/task.js");

// 运行录制文件
engines.execAutoFile("/sdcard/recorders/login.auto");
```

#### 带参数执行
```javascript
// 封装函数执行
function runWithParams(func, args) {
  const code = `(${func.toString()})(${JSON.stringify(args)})`;
  return engines.execScript(func.name, code);
}

// 执行加法函数
const result = runWithParams(({a, b}) => a + b, {a: 2, b: 3});
```

### 引擎管理
#### 停止脚本
```javascript
// 停止所有脚本（包括当前脚本）
engines.stopAll();

// 停止所有脚本并提示数量
engines.stopAllAndToast();
```

#### 引擎信息
```javascript
// 获取当前脚本引擎
const myEngine = engines.myEngine();
log("当前引擎ID: " + myEngine.id);
log("工作目录: " + myEngine.cwd());

// 获取所有运行中的引擎
const allEngines = engines.all();
log("运行中脚本数量: " + allEngines.length);
```

### 悬浮控制器（Pro）
```javascript
// 启动带控制器的脚本
engines.startFloatingController("/sdcard/scripts/main.js", {
  loopTimes: 0,  // 无限循环
  interval: 1000
}, {
  runImmediately: true  // 立即启动
});
```

### 跨脚本通信
#### 发送事件
```javascript
// 启动接收脚本
const receiver = engines.execScriptFile("/sdcard/scripts/receiver.js");

// 等待启动完成
sleep(2000);

// 发送事件
receiver.getEngine().emit("message", "来自主脚本的消息");
```

#### 接收事件（receiver.js）
```javascript
// 监听事件
events.on("message", (data) => {
  toastLog("收到消息: " + data);
});

// 保持脚本运行
setInterval(() => {}, 1000);
```

### 配置参数
| 参数 | 类型 | 描述 |
|------|------|------|
| `delay` | number | 延迟执行时间(ms) |
| `loopTimes` | number | 循环次数(0为无限) |
| `interval` | number | 循环间隔(ms) |
| `path` | string/array | 模块搜索路径 |

### ScriptEngine对象
| 方法 | 描述 |
|------|------|
| `forceStop()` | 强制停止引擎 |
| `cwd()` | 获取工作目录 |
| `getSource()` | 获取脚本源信息 |
| `emit(event, ...args)` | 发送事件 |## 13. events - 事件与监听

events模块提供系统事件监听功能，支持按键、触摸、通知、Toast等事件的捕获与处理，基于EventEmitter实现事件驱动编程。

### 按键事件
#### 基础监听
```javascript
// 启用按键监听（需无障碍服务）
events.observeKey();

// 监听音量上键按下
events.onKeyDown("volume_up", (event) => {
  toast("音量上键被按下");
});

// 监听Home键弹起
events.onKeyUp("home", (event) => {
  toast("Home键弹起");
  exit(); // 退出脚本
});
```

#### 一次性监听
```javascript
// 监听一次菜单键按下
events.onceKeyDown("menu", () => {
  toast("菜单键已按下，仅此一次");
});
```

#### 按键屏蔽
```javascript
// 屏蔽音量键原有功能
events.setKeyInterceptionEnabled("volume_up", true);
events.setKeyInterceptionEnabled("volume_down", true);

// 监听屏蔽后的按键
events.onKeyDown("volume_up", () => {
  log("音量+键被屏蔽并捕获");
});
```

### 触摸事件（需root）
```javascript
// 启用触摸监听
events.observeTouch();

// 设置触摸事件间隔（避免过度触发）
events.setTouchEventTimeout(50); // 50ms间隔

// 监听触摸位置
events.onTouch((point) => {
  log(`触摸坐标: (${point.x}, ${point.y})`);
});

// 移除所有触摸监听
// events.removeAllTouchListeners();
```

### 通知与Toast监听
#### 通知监听
```javascript
// 启用通知监听（需通知权限）
events.observeNotification();

// 监听通知事件
events.on("notification", (n) => {
  log(`收到通知:
  应用: ${n.getPackageName()}
  标题: ${n.getTitle()}
  内容: ${n.getText()}
  时间: ${new Date(n.when)}`);
  
  // 点击通知
  if (n.getPackageName() === "com.tencent.mm") {
    n.click(); // 点击微信通知
  }
});
```

#### Toast监听
```javascript
// 启用Toast监听（需无障碍服务）
events.observeToast();

// 监听Toast消息
events.on("toast", (toast) => {
  log(`Toast: ${toast.getText()} (${toast.getPackageName()})`);
});
```

### EventEmitter基础
events模块本身是一个EventEmitter实例，支持标准事件操作：

#### 事件注册与触发
```javascript
// 创建自定义事件发射器
const emitter = events.emitter();

// 注册事件
emitter.on("greet", (name) => {
  toast(`Hello, ${name}!`);
});

// 触发事件
emitter.emit("greet", "CloudControl");

// 一次性事件
emitter.once("init", () => {
  log("初始化完成");
});
```

#### 事件管理
```javascript
// 移除指定监听器
const handler = () => log("事件触发");
emitter.on("test", handler);
emitter.removeListener("test", handler);

// 移除所有监听器
emitter.removeAllListeners("test");

// 设置最大监听器数量
emitter.setMaxListeners(20);
```

### 跨脚本广播
通过`events.broadcast`实现脚本间通信：

#### 发送广播（脚本A）
```javascript
// 发送全局广播
events.broadcast.emit("message", "来自脚本A的消息");
```

#### 接收广播（脚本B）
```javascript
// 监听全局广播
events.broadcast.on("message", (data) => {
  log("收到广播:", data);
});

// 保持脚本运行
setInterval(() => {}, 1000);
```

### 关键事件类型
| 事件名 | 触发时机 | 回调参数 |
|--------|----------|----------|
| `key_down` | 按键按下 | keyCode, KeyEvent |
| `key_up` | 按键弹起 | keyCode, KeyEvent |
| `touch` | 屏幕触摸 | Point(x, y) |
| `notification` | 收到通知 | Notification对象 |
| `toast` | 显示Toast | Toast对象 |
| `exit` | 脚本退出 | - |

> **注意**：事件处理是单线程的，耗时操作会阻塞后续事件处理。## 14. floaty - 悬浮窗

floaty模块提供悬浮窗创建与管理功能，支持标准悬浮窗（带调整控件）和原始悬浮窗（完全自定义），适用于显示工具面板、快捷操作等场景。

### 悬浮窗权限
```javascript
// 检查悬浮窗权限
if (!floaty.checkPermission()) {
  toast("请授予悬浮窗权限");
  floaty.requestPermission(); // 跳转权限设置界面
  exit();
}
```

### 标准悬浮窗（window）
自带位置调整、大小调整和关闭按钮，适合快速创建交互界面。

#### 基础用法
```javascript
// 创建悬浮窗
const w = floaty.window(
  <frame gravity="center">
    <text id="text" textSize="18sp">悬浮窗示例</text>
    <button id="btn" text="点击" w="80dp" h="40dp"/>
  </frame>
);

// 访问控件（类似ui模块）
w.btn.on("click", () => {
  // UI操作需在UI线程执行
  ui.run(() => {
    w.text.setText("按钮已点击");
  });
});

// 设置位置（x, y）
w.setPosition(500, 300);

// 2秒后关闭
setTimeout(() => {
  w.close();
}, 2000);
```

#### 调整功能控制
```javascript
// 禁用调整功能（隐藏调整按钮）
w.setAdjustEnabled(false);

// 启用调整功能（默认）
w.setAdjustEnabled(true);
```

### 原始悬浮窗（rawWindow）
无默认控件，完全自定义，支持全屏覆盖，适合制作护眼模式、悬浮菜单等。

#### 全屏半透明示例
```javascript
// 创建全屏半透明悬浮窗
const w = floaty.rawWindow(
  <frame bg="#88000000"> <!-- 半透明黑色 -->
    <text text="护眼模式" textColor="#ffffff" textSize="24sp" gravity="center"/>
  </frame>
);

// 设置全屏
w.setSize(-1, -1); // -1表示占满全屏

// 设置不可触摸（事件穿透）
w.setTouchable(false);

// 5秒后关闭
setTimeout(() => w.close(), 5000);
```

### 悬浮窗管理
#### 位置与大小
```javascript
// 设置位置
w.setPosition(100, 200);
log(`当前位置: (${w.getX()}, ${w.getY()})`);

// 设置大小
w.setSize(300, 200); // 宽300px，高200px
log(`当前大小: ${w.getWidth()}x${w.getHeight()}`);
```

#### 生命周期控制
```javascript
// 关闭悬浮窗
w.close();

// 关闭所有悬浮窗
floaty.closeAll();

// 悬浮窗关闭时退出脚本
w.exitOnClose();
```

### FloatyWindow vs FloatyRawWindow
| 特性 | FloatyWindow（标准） | FloatyRawWindow（原始） |
|------|---------------------|------------------------|
| 默认控件 | 带调整/关闭按钮 | 无任何默认控件 |
| 全屏支持 | 不支持 | 支持（setSize(-1,-1)） |
| 事件穿透 | 不支持 | 支持（setTouchable(false)） |
| 自定义程度 | 中等 | 完全自定义 |

> **注意**：所有UI操作（如修改控件属性）必须在UI线程执行，使用`ui.run(() => { ... })`包裹。## 15. files - 文件系统

files模块提供全面的文件系统操作功能，包括文件读写、目录管理、路径处理和文件流操作，支持文本和二进制文件。

### 文件检查与路径处理
#### 路径操作
```javascript
// 路径拼接
let fullPath = files.join("/sdcard", "documents", "note.txt");

// 获取文件名
log(files.getName(fullPath)); // "note.txt"
log(files.getNameWithoutExtension(fullPath)); // "note"
log(files.getExtension(fullPath)); // "txt"

// 相对路径转绝对路径
let absPath = files.path("./data/config.json"); // 基于脚本所在目录
```

#### 文件/目录判断
```javascript
let path = "/sdcard/test.txt";

// 判断类型
if (files.exists(path)) {
  log(files.isFile(path) ? "是文件" : "是目录");
  if (files.isDir(path)) {
    log("是否为空目录: " + files.isEmptyDir(path));
  }
} else {
  log("文件不存在");
}
```

### 文件读写
#### 文本文件
```javascript
// 写入文本
files.write("/sdcard/hello.txt", "Hello World!", "utf-8");

// 追加文本
files.append("/sdcard/hello.txt", "\n追加内容");

// 读取文本
let content = files.read("/sdcard/hello.txt");
log("文件内容:\n" + content);
```

#### 二进制文件
```javascript
// 读取二进制文件
let bytes = files.readBytes("/sdcard/image.png");
log("文件大小: " + bytes.length + "字节");

// 写入二进制文件
files.writeBytes("/sdcard/copy.png", bytes);
```

### 目录操作
```javascript
// 创建目录
files.create("/sdcard/newDir");

// 创建多级目录
files.createWithDirs("/sdcard/level1/level2/level3");

// 确保目录存在
files.ensureDir("/sdcard/existingDir");

// 列出目录内容
let filesInDir = files.listDir("/sdcard", (name) => {
  // 过滤txt文件
  return name.endsWith(".txt") && files.isFile(files.join("/sdcard", name));
});
log("TXT文件列表: " + filesInDir);

// 删除空目录
files.remove("/sdcard/emptyDir");

// 删除非空目录
files.removeDir("/sdcard/fullDir");
```

### 文件操作
```javascript
// 复制文件
files.copy("/sdcard/source.txt", "/sdcard/Download/copy.txt");

// 移动文件
files.move("/sdcard/temp.txt", "/sdcard/Documents/permanent.txt");

// 重命名文件
files.rename("/sdcard/oldname.txt", "newname.txt");
files.renameWithoutExtension("/sdcard/image.jpg", "photo"); // 变为photo.jpg
```

### 文件流操作（大文件处理）
#### 读取大文件
```javascript
let file = open("/sdcard/large.log", "r");
try {
  let line;
  // 逐行读取
  while ((line = file.readline()) !== null) {
    if (line.includes("error")) {
      log("错误行: " + line);
    }
  }
} finally {
  file.close(); // 务必关闭文件
}
```

#### 写入大文件
```javascript
let writer = open("/sdcard/log.txt", "w");
try {
  for (let i = 0; i < 1000; i++) {
    writer.writeline(`日志行 ${i}`); // 自动添加换行符
  }
  writer.flush(); // 手动刷新缓冲区
} finally {
  writer.close(); // 关闭时会自动刷新
}
```

### 系统路径
```javascript
// 获取SD卡路径
log("SD卡路径: " + files.getSdcardPath());

// 获取当前工作目录（脚本所在目录）
log("工作目录: " + files.cwd());
```

> **注意**：操作大文件时推荐使用文件流（open()）并确保关闭文件，避免内存占用过高。## 16. globals - 全局变量与函数

全局变量和函数在所有模块中均可直接使用，提供基础工具功能、系统交互和环境控制能力。

### 基础工具函数
#### 程序控制
```javascript
// 暂停执行（毫秒）
sleep(2000); // 暂停2秒

// 退出脚本
exit();
```

#### 信息提示
```javascript
// 显示Toast消息（异步）
toast("操作成功");

// 显示Toast并打印日志
toastLog("调试信息");
```

#### 随机数
```javascript
// 生成整数随机数 [min, max]
let num = random(1, 100); // 1-100之间的随机整数

// 生成浮点数随机数 [0, 1)
let floatNum = random(); // 例如0.123456
```

### 系统状态获取
#### 当前应用信息
```javascript
// 获取当前前台应用包名
let pkg = currentPackage();
log("当前应用: " + pkg); // 如"com.tencent.mm"（微信）

// 获取当前Activity
let activity = currentActivity();
log("当前界面: " + activity);
```

#### 剪贴板操作
```javascript
// 设置剪贴板内容
setClip("Hello, Clipboard!");

// 获取剪贴板内容
let clipText = getClip();
toast("剪贴板: " + clipText);
```

### 等待函数
#### 界面等待
```javascript
// 等待微信启动
waitForPackage("com.tencent.mm");
log("微信已打开");

// 等待特定Activity
waitForActivity("com.tencent.mm.ui.LauncherUI");
log("微信主界面已加载");
```

### 版本与权限控制
#### 兼容性检查
```javascript
// 要求Android API 24+（Android 7.0+）
requiresApi(24);

// 要求CloudControl版本 4.0+
requiresAutojsVersion("4.0.0");
```

#### 权限申请
```javascript
// 请求GPS权限
runtime.requestPermissions(["access_fine_location"]);

// 请求录音权限
runtime.requestPermissions(["record_audio"]);
```

### 高级功能
#### 动态加载外部库
```javascript
// 加载Jar文件
runtime.loadJar("/sdcard/libs/jsoup.jar");
importClass(org.jsoup.Jsoup); // 使用jsoup库

// 加载Dex文件（性能优于Jar）
runtime.loadDex("/sdcard/libs/mylib.dex");
```

#### 全局Context
```javascript
// 获取应用上下文（ApplicationContext）
let appContext = context;
log("应用包名: " + appContext.getPackageName());
```

> **注意**：`context`为ApplicationContext，不可用于创建界面或对话框，需使用Activity上下文时需通过其他方式获取。## 17. http - HTTP 网络请求

http模块提供HTTP/HTTPS网络请求功能，支持GET、POST、JSON、文件上传等多种请求方式，以及响应内容解析。

### GET请求
#### 基础用法
```javascript
// 同步请求
let res = http.get("https://www.baidu.com");
log("状态码: " + res.statusCode);
log("响应内容: " + res.body.string());

// 带请求头
let res = http.get("https://api.example.com/data", {
  headers: {
    "User-Agent": "CloudControl/1.0",
    "Accept-Language": "zh-CN"
  }
});
```

#### 异步请求
```javascript
http.get("https://api.example.com/data", (res, err) => {
  if (err) {
    console.error("请求失败: " + err);
    return;
  }
  log("异步响应: " + res.body.string());
});
```

### POST请求
#### 表单提交（x-www-form-urlencoded）
```javascript
let data = {
  username: "test",
  password: "123456"
};

// 同步提交
let res = http.post("https://api.example.com/login", data);
log("登录结果: " + res.body.string());
```

#### JSON提交
```javascript
let jsonData = {
  action: "query",
  params: { id: 123 }
};

// 自动设置Content-Type: application/json
let res = http.postJson("https://api.example.com/json", jsonData);
let result = res.body.json(); // 解析JSON响应
log("JSON响应: " + JSON.stringify(result));
```

### 文件上传（multipart/form-data）
```javascript
// 上传单个文件
let res = http.postMultipart("https://api.example.com/upload", {
  file: open("/sdcard/test.jpg"), // 本地文件
  description: "测试图片" // 附加表单字段
});

// 上传多个文件
let res = http.postMultipart("https://api.example.com/upload", {
  file1: [ "doc1.txt", "/sdcard/doc1.txt" ],
  file2: [ "image.png", "image/png", "/sdcard/image.png" ]
});
```

### 通用请求（request）
支持PUT、DELETE等方法及自定义配置：
```javascript
let res = http.request("https://api.example.com/data/123", {
  method: "PUT",
  headers: {
    "Authorization": "Bearer token123"
  },
  contentType: "application/json",
  body: JSON.stringify({ name: "new name" })
});

log("PUT结果: " + res.statusCode);
```

### 响应处理
#### 响应对象属性
| 属性 | 描述 |
|------|------|
| `statusCode` | HTTP状态码（如200、404） |
| `statusMessage` | 状态信息（如"OK"、"Not Found"） |
| `headers` | 响应头对象 |
| `body` | 响应内容对象 |
| `url` | 请求URL |
| `method` | 请求方法 |

#### 内容解析
```javascript
let res = http.get("https://api.example.com/weather");

// 字符串
let html = res.body.string();

// JSON
let json = res.body.json();

// 二进制
let bytes = res.body.bytes();
files.writeBytes("/sdcard/download.jpg", bytes);
```

#### 状态码处理
```javascript
if (res.statusCode === 200) {
  log("请求成功");
} else if (res.statusCode === 401) {
  log("未授权，请登录");
} else {
  log(`请求失败: ${res.statusCode} ${res.statusMessage}`);
}
```

> **注意**：同步请求会阻塞脚本执行，建议在UI模式或耗时操作中使用异步回调方式。## 18. images - 图片处理

images模块提供全面的图片处理功能，包括图片读写、编辑、屏幕截图及找图找色，支持OpenCV级别的图像处理操作。

### 图片基础操作
#### 读取与保存
```javascript
// 读取本地图片
let img = images.read("/sdcard/pic.jpg");
if (!img) {
  toast("图片不存在");
  exit();
}

// 保存图片（支持png/jpg/webp）
images.save(img, "/sdcard/saved.png", "png", 90); // 质量90%

// 从Base64创建图片
let base64Img = images.fromBase64("iVBORw0KGgoAAAANSUhEUgAA...");

// 图片转Base64
let base64Str = images.toBase64(img, "jpg", 80);
```

#### 图片属性与回收
```javascript
log("宽度: " + img.getWidth());
log("高度: " + img.getHeight());

// 像素操作
let color = img.pixel(100, 200); // 获取(100,200)处颜色
log("像素颜色: " + colors.toString(color));

// 回收图片（避免内存泄漏）
img.recycle();
```

### 图片编辑
#### 裁剪与缩放
```javascript
// 裁剪图片（x, y, 宽, 高）
let cropped = images.clip(img, 100, 100, 300, 200);

// 调整大小
let resized = images.resize(img, [400, 300], "CUBIC"); // 三次样条插值

// 按比例缩放
let scaled = images.scale(img, 0.5, 0.5); // 缩小为50%
```

#### 旋转与拼接
```javascript
// 旋转图片（顺时针90度）
let rotated = images.rotate(img, 90);

// 拼接图片（横向）
let combined = images.concat(img1, img2, "RIGHT");
```

#### 滤镜与效果
```javascript
// 灰度化
let gray = images.grayscale(img);

// 二值化
let binary = images.threshold(gray, 127, 255, "BINARY");

// 高斯模糊
let blurred = images.gaussianBlur(img, [5, 5], 1.5);
```

### 屏幕截图
#### 基础截图
```javascript
// 请求截图权限
if (!requestScreenCapture()) {
  toast("请求截图权限失败");
  exit();
}

// 截取屏幕
let screen = captureScreen();
screen.saveTo("/sdcard/screen.png");

// 直接保存截图
captureScreen("/sdcard/quick_screen.png");
```

#### 异步截图（Pro）
```javascript
// 请求异步截图
requestScreenCapture({ async: true });

// 监听截图事件
$images.on("screen_capture", (capture) => {
  log("截图尺寸: " + capture.getWidth() + "x" + capture.getHeight());
  // 处理截图...
});
```

### 找图找色
#### 单点找色
```javascript
// 在全屏找红色
let point = findColor(screen, "#ff0000", { threshold: 10 });
if (point) {
  toast(`找到红色: (${point.x}, ${point.y})`);
}

// 区域找色
let regionPoint = images.findColorInRegion(screen, "#00ff00", 0, 0, 500, 500);
```

#### 多点找色
```javascript
// 多点找色（基准点+相对点）
let multiPoint = images.findMultiColors(screen, "#123456", [
  [10, 20, "#ffffff"],  // 相对基准点(10,20)为白色
  [30, 40, "#000000"]   // 相对基准点(30,40)为黑色
], { region: [0, 0, 1080, 1920] });
```

#### 模板匹配
```javascript
// 加载模板图片
let template = images.read("/sdcard/template.png");

// 找图
let matchPoint = findImage(screen, template, { threshold: 0.8 });
if (matchPoint) {
  click(matchPoint.x, matchPoint.y); // 点击找到的位置
}

template.recycle();
```

### 特征匹配（全分辨率找图）
```javascript
// 计算模板特征
let targetImg = images.read("/sdcard/target.jpg");
let targetFeatures = $images.detectAndComputeFeatures(targetImg);

// 实时匹配
while (true) {
  let screen = captureScreen();
  let sceneFeatures = $images.detectAndComputeFeatures(screen);
  
  // 特征匹配
  let result = $images.matchFeatures(sceneFeatures, targetFeatures);
  if (result) {
    log("找到目标，中心坐标: " + result.centerX + "," + result.centerY);
    break;
  }
  
  sceneFeatures.recycle();
  sleep(1000);
}

// 回收资源
targetFeatures.recycle();
targetImg.recycle();
```

> **注意**：所有图片操作完成后务必调用`recycle()`回收资源，尤其是在循环或频繁操作中。## 19. keys - 按键模拟

keys模块提供系统按键和物理按键的模拟功能，部分函数依赖无障碍服务或root权限，适用于自动化操作中的按键交互。

### 无障碍服务按键（无需root）
| 函数 | 描述 | 示例 |
|------|------|------|
| `back()` | 模拟返回键 | `back(); // 返回上一界面` |
| `home()` | 模拟Home键 | `home(); // 返回桌面` |
| `powerDialog()` | 弹出电源菜单 | `powerDialog();` |
| `notifications()` | 拉出通知栏 | `notifications();` |
| `quickSettings()` | 显示快速设置 | `quickSettings();` |
| `recents()` | 显示最近任务 | `recents();` |
| `splitScreen()` | 分屏操作（系统支持时） | `splitScreen();` |

**使用示例**：
```javascript
// 返回桌面并打开通知栏
home();
sleep(500);
notifications();
```

### Root权限按键（需root）
| 函数 | 描述 | 示例 |
|------|------|------|
| `Home()` | 模拟Home键 | `Home();` |
| `Back()` | 模拟返回键 | `Back();` |
| `Power()` | 模拟电源键 | `Power();` |
| `VolumeUp()` | 音量加 | `VolumeUp();` |
| `VolumeDown()` | 音量减 | `VolumeDown();` |
| `Camera()` | 相机键 | `Camera();` |
| `Up()/Down()/Left()/Right()` | 方向键 | `Up(); // 上方向键` |
| `OK()` | 确定键 | `OK();` |

**使用示例**：
```javascript
// 调节音量（需root）
VolumeUp(); // 音量+
sleep(200);
VolumeDown(); // 音量-
```

### 文本输入与KeyCode
#### 英文输入
```javascript
// 输入英文文本（仅支持英文和符号）
Text("hello123!");
```

#### 按键代码模拟
```javascript
// 通过KeyCode模拟按键
KeyCode("KEYCODE_A"); // 按下A键
KeyCode(66); // 按下Enter键（66对应KEYCODE_ENTER）
```

### 常用KeyCode对照表
| 按键名称 | KeyCode | 描述 |
|----------|---------|------|
| KEYCODE_HOME | 3 | Home键 |
| KEYCODE_BACK | 4 | 返回键 |
| KEYCODE_VOLUME_UP | 24 | 音量+ |
| KEYCODE_VOLUME_DOWN | 25 | 音量- |
| KEYCODE_POWER | 26 | 电源键 |
| KEYCODE_ENTER | 66 | 回车键 |
| KEYCODE_SPACE | 62 | 空格键 |
| KEYCODE_DEL | 67 | 删除键 |
| KEYCODE_A-Z | 29-54 | 字母A-Z |
| KEYCODE_0-9 | 7-16 | 数字0-9 |

**使用示例**：
```javascript
// 模拟按下数字5
KeyCode(12); // KEYCODE_5对应12

// 模拟按下空格键
KeyCode("KEYCODE_SPACE");
```

> **注意**：大写开头的函数（如Home()、Back()）需要root权限，小写开头的函数（如back()、home()）需要无障碍服务。## 20. media - 多媒体

media模块提供音乐播放控制和媒体文件管理功能，支持后台音乐播放、进度调整及媒体库更新。

### 媒体文件扫描
#### `media.scanFile(path)`
将文件添加到系统媒体库（如相册、音乐库）。

```javascript
// 将图片添加到相册
media.scanFile("/sdcard/Download/photo.jpg");
toast("图片已添加到相册");
```

### 音乐播放控制
#### 基础播放
```javascript
// 播放音乐（音量1.0，不循环）
media.playMusic("/sdcard/Music/song.mp3");

// 循环播放（音量0.8）
media.playMusic("/sdcard/Music/loop.mp3", 0.8, true);

// 等待播放完成
sleep(media.getMusicDuration());
```

#### 播放状态控制
```javascript
// 暂停播放
media.pauseMusic();

// 继续播放
media.resumeMusic();

// 停止播放
media.stopMusic();
```

### 播放进度管理
```javascript
// 播放音乐
media.playMusic("/sdcard/Music/song.mp3");

// 跳转到30秒位置
media.musicSeekTo(30 * 1000); // 单位：毫秒

// 定时检查进度
let interval = setInterval(() => {
  let current = media.getMusicCurrentPosition();
  let total = media.getMusicDuration();
  log(`播放进度: ${Math.floor(current/1000)}/${Math.floor(total/1000)}秒`);
  
  if (current >= total - 1000) {
    clearInterval(interval);
    log("播放完成");
  }
}, 1000);
```

### 播放状态查询
```javascript
// 检查是否正在播放
if (media.isMusicPlaying()) {
  log("当前音量: " + media.getMusicVolume());
  log("总时长: " + media.getMusicDuration() + "ms");
  log("当前进度: " + media.getMusicCurrentPosition() + "ms");
} else {
  log("未在播放音乐");
}
```

> **注意**：音乐播放为后台异步执行，脚本结束后会自动停止播放。如需完整播放，需确保脚本运行时间覆盖播放时长。## 21. module - 模块

module模块实现了简单的模块化系统，每个文件对应一个模块，支持变量和函数的导出与导入，实现代码复用和作用域隔离。

### 模块基础
CloudControl中每个文件就是一个独立模块，模块内的变量和函数默认私有，通过`module.exports`导出后可被其他模块使用。

### 模块导出
#### 导出对象
```javascript
// circle.js
const PI = Math.PI; // 私有变量

// 定义模块内容
const circle = {
  area(r) {
    return PI * r * r;
  },
  circumference(r) {
    return 2 * PI * r;
  }
};

// 导出对象
module.exports = circle;
```

#### 导出函数
```javascript
// square.js
// 导出构造函数
module.exports = function(width) {
  return {
    area() {
      return width * width;
    }
  };
};
```

#### 部分导出
```javascript
// utils.js
exports.add = (a, b) => a + b;
exports.sub = (a, b) => a - b;

// 等价于
// module.exports.add = ...
```

### 模块导入
使用`require()`函数导入其他模块，路径支持相对路径和模块名。

#### 导入整个模块
```javascript
// 导入circle模块
const circle = require('./circle.js');
log("圆面积:", circle.area(4)); // 50.265...
log("圆周长:", circle.circumference(4)); // 25.132...
```

#### 导入构造函数
```javascript
// 导入square模块
const Square = require('./square.js');
const mySquare = Square(2);
log("正方形面积:", mySquare.area()); // 4
```

#### 导入部分方法
```javascript
// 导入utils模块的add方法
const { add } = require('./utils.js');
log("1+2=", add(1, 2)); // 3
```

### 作用域
- 模块内的变量和函数默认私有，仅在模块内部可见
- 通过`module.exports`导出的成员才可以被外部访问
- 不同模块可以有同名变量，互不干扰

**示例**：
```javascript
// moduleA.js
const count = 10; // 私有变量
module.exports.getCount = () => count;

// moduleB.js
const count = 20; // 私有变量，与moduleA不冲突
module.exports.getCount = () => count;

// main.js
const a = require('./moduleA');
const b = require('./moduleB');
log(a.getCount()); // 10
log(b.getCount()); // 20
```

### 注意事项
1. **路径解析**：
   - 相对路径需以`./`或`../`开头，如`require('./lib/helper.js')`
   - 省略扩展名时，默认查找`.js`文件

2. **exports与module.exports**：
   - `exports`是`module.exports`的引用
   - 直接赋值`exports = ...`会断开引用，需使用`module.exports = ...`

3. **循环依赖**：模块间循环引用可能导致未预期结果，应避免设计此类依赖关系## 22. ocr - 文字识别

ocr模块提供基于PaddleOCR的文字识别功能，支持图片文字检测、识别结果处理及定位点击，适用于验证码识别、屏幕文字提取等场景（Pro 9.2+，仅支持64位系统）。

### OCR初始化
#### `$ocr.create([options])`
创建OCR识别实例，支持模型选择和性能配置。

```javascript
// 创建基础OCR实例（默认模型）
let ocr = $ocr.create();

// 创建轻量模型OCR（速度更快）
let fastOcr = $ocr.create({
  models: 'slim',          // 轻量模型
  cpuPowerMode: 'LITE_POWER_NO_BIND', // 不绑核模式
  parallelThreads: 2       // 2线程
});
```

**配置选项**：
| 参数 | 描述 | 可选值 |
|------|------|--------|
| `models` | 模型类型 | 'default'（高精度）/'slim'（轻量） |
| `cpuPowerMode` | CPU模式 | 'LITE_POWER_HIGH'/'LITE_POWER_NO_BIND'等 |
| `parallelThreads` | 并行线程数 | 1-8（默认4） |
| `useOpenCL` | 是否使用OpenCL加速 | true/false（默认false） |

### 文字检测
#### `OCR.detect(image[, options])`
识别图片中的文字，返回包含文本内容、位置和可信度的结果数组。

```javascript
// 截图识别示例
requestScreenCapture();
let screen = captureScreen();

// 全图识别
let results = ocr.detect(screen);

// 区域识别（左上角(100,100)，宽500，高300）
let regionResults = ocr.detect(screen, {
  region: [100, 100, 500, 300],
  detectRotation: true // 检测文字旋转角度
});

// 处理结果
results.forEach(item => {
  log(`文本: ${item.text}, 可信度: ${item.confidence.toFixed(2)}`);
  log(`位置: ${JSON.stringify(item.bounds)}`);
});
```

### 识别结果（OCRResult）
每个识别结果包含以下属性和方法：

| 属性/方法 | 类型 | 描述 |
|-----------|------|------|
| `text` | string | 识别的文字内容 |
| `confidence` | number | 可信度（0-1，越高越准确） |
| `bounds` | Rect | 文字区域（包含centerX()/centerY()等方法） |
| `rotation` | number | 文字旋转角度（需detectRotation=true） |
| `clickCenter()` | function | 点击文字区域中心 |

**结果应用示例**：
```javascript
// 查找包含"确定"的文字并点击
let confirmBtn = results.find(item => 
  item.text.includes("确定") && item.confidence > 0.8
);

if (confirmBtn) {
  confirmBtn.clickCenter(); // 点击中心位置
  log(`点击了"${confirmBtn.text}"`);
}

// 提取所有高可信度文字
let highConfTexts = results
  .filter(item => item.confidence > 0.9)
  .map(item => item.text);
log("高可信度文字: " + highConfTexts.join(", "));
```

### 资源释放
#### `OCR.release()`
释放OCR资源，建议在不使用时显式调用。

```javascript
// 使用完毕释放资源
ocr.release();
```

### 兼容性处理（32位系统）
32位系统需使用MLKitOCR插件：
```javascript
// 加载MLKitOCR插件（打包时需勾选）
let MLKitOCR = $plugins.load("org.autojs.autojspro.plugin.mlkit.ocr");
let ocr = new MLKitOCR();
// 使用方式与内置OCR一致
let results = ocr.detect(captureScreen());
```

> **注意**：首次识别耗时较长（模型加载），建议预热；识别性能受图片大小和内容复杂度影响较大。## 23. plugins - 插件

plugins模块提供插件加载与管理功能，支持集成第三方APK插件，扩展核心功能，适用于需要原生Android能力（如Activity、Service）的场景。

### 插件加载
#### `$plugins.load(packageName)`
加载已安装的插件，返回插件导出的API对象。

```javascript
try {
  // 加载插件（需先安装插件APK）
  const helloPlugin = $plugins.load("com.cloud.plugin.demo");
  
  // 调用插件API
  log(helloPlugin.getStringFromJava()); // 调用Java方法
  helloPlugin.say("Hello from main script"); // 启动插件Activity
} catch (e) {
  toast("插件加载失败: " + e.message);
}
```

### 插件开发流程
#### 1. SDK集成
在Android项目的`build.gradle`中添加依赖：
```gradle
allprojects {
  repositories {
    maven { url 'https://jitpack.io' }
  }
}

dependencies {
  implementation 'com.github.CloudControlPro:sdk:1.0.0'
}
```

#### 2. 插件实现
创建插件主类继承`Plugin`：
```java
public class MyPlugin extends Plugin {
  public MyPlugin(Context context, Context selfContext, Object runtime, Object topLevelScope) {
    super(context, selfContext, runtime, topLevelScope);
  }

  // 暴露给JS的方法
  public String getVersion() {
    return "1.0.0";
  }

  // 返回JS胶水层目录
  @Override
  public String getAssetsScriptDir() {
    return "js-plugin"; // assets/js-plugin/index.js
  }
}
```

#### 3. 注册插件
创建`PluginRegistry`实现类：
```java
public class MyPluginRegistry extends PluginRegistry {
  static {
    registerDefaultPlugin(context -> new MyPlugin(context));
  }
}
```

在`AndroidManifest.xml`中配置：
```xml
<application>
  <meta-data
    android:name="org.cloud.plugin.sdk.registry"
    android:value="com.example.MyPluginRegistry" />
</application>
```

#### 4. JS胶水层
在`assets/js-plugin/index.js`中编写导出逻辑：
```javascript
module.exports = function(plugin) {
  return {
    version: plugin.getVersion(),
    // 包装原生方法
    showToast: (msg) => plugin.showToast(msg)
  };
};
```

### AIDL服务通信（高级）
通过Service实现跨进程通信：

#### 插件端Service
```java
public class MyPluginService extends PluginService {
  @Override
  protected Result onRemoteCall(String action, Map<String, Object> args, RemoteCallback callback) {
    if ("add".equals(action)) {
      double sum = (double) args.get("a") + (double) args.get("b");
      return new Result(Map.of("sum", sum));
    }
    return Result.notImplemented(action);
  }
}
```

#### JS调用服务
```javascript
// 胶水层代码
plugin.remoteAdd = (a, b) => {
  return plugin.waitForConnection()
    .call("add", {a, b})
    .get("sum");
};

// 主脚本调用
log(helloPlugin.remoteAdd(2, 3)); // 输出5
```

### 注意事项
1. **插件安装**：使用前需确保插件APK已安装，或打包时合并到主应用
2. **权限声明**：插件所需权限需在主应用Manifest中声明
3. **版本兼容性**：插件与主应用版本需匹配
4. **资源释放**：大型插件使用后建议调用`plugin.release()`释放资源

> **参考**：[插件开发完整示例](https://github.com/CloudControlPro/sdk)## 24. power_manager - 电源管理

power_manager模块提供电池优化设置控制功能，允许查询和请求忽略系统电池优化，确保后台任务正常运行（v8.3.3+）。

### 电池优化状态查询
#### `$power_manager.isIgnoringBatteryOptimizations([pkg])`
检查应用是否已启用“忽略电池优化”。

```javascript
// 检查当前应用
let isIgnoring = $power_manager.isIgnoringBatteryOptimizations();
log("是否忽略电池优化: " + isIgnoring);

// 检查其他应用
let otherAppStatus = $power_manager.isIgnoringBatteryOptimizations("com.tencent.mm");
```

### 请求忽略电池优化
#### `$power_manager.requestIgnoreBatteryOptimizations(forceRequest, pkg)`
请求用户将应用加入电池优化白名单。

```javascript
// 检查并请求权限
if (!$power_manager.isIgnoringBatteryOptimizations()) {
  toast("需要开启忽略电池优化以保证后台运行");
  // 请求权限（forceRequest=false表示已开启则不重复请求）
  $power_manager.requestIgnoreBatteryOptimizations(false);
}

// 强制请求（即使已开启）
// $power_manager.requestIgnoreBatteryOptimizations(true);
```

### 注意事项
1. **用户交互**：请求会触发系统弹窗，需要用户手动确认
2. **权限影响**：开启后应用后台运行不受电池优化限制，但会增加电量消耗
3. **适用场景**：长时间运行的脚本（如定时任务、监控程序）

> **提示**：在Android设置中，“忽略电池优化”通常位于：设置 → 应用 → 特殊应用权限 → 忽略电池优化## 25. sensors - 传感器

sensors模块提供设备传感器数据获取功能，支持加速度、光线、距离等多种传感器，适用于运动检测、环境感知等场景。

### 传感器注册与注销
#### 注册传感器监听
```javascript
// 注册光线传感器（默认更新频率）
const lightSensor = sensors.register("light");
if (!lightSensor) {
  toast("设备不支持光线传感器");
  exit();
}

// 注册加速度传感器（游戏级频率）
const accSensor = sensors.register("accelerometer", sensors.delay.game);
```

#### 注销传感器
```javascript
// 注销单个传感器
sensors.unregister(lightSensor);

// 注销所有传感器
sensors.unregisterAll();
```

### 常用传感器类型及参数
| 传感器名称 | 参数 | 描述 |
|------------|------|------|
| `accelerometer` | (event, ax, ay, az) | 加速度传感器（m/s²） |
| `gyroscope` | (event, wx, wy, wz) | 陀螺仪（弧度/s） |
| `magnetic_field` | (event, bx, by, bz) | 磁场传感器（uT） |
| `gravity` | (event, gx, gy, gz) | 重力传感器（m/s²） |
| `light` | (event, light) | 光线传感器（lux） |
| `proximity` | (event, distance) | 距离传感器（cm） |
| `orientation` | (event, azimuth, pitch, roll) | 方向传感器（角度） |

### 数据监听
#### 基础监听示例
```javascript
// 监听光线强度
lightSensor.on("change", (event, light) => {
  log(`光线强度: ${light} lux`);
  // 自动调节屏幕亮度
  if (light > 1000) {
    device.setBrightness(255);
  } else {
    device.setBrightness(light / 4);
  }
});

// 监听加速度（摇一摇检测）
let lastShakeTime = 0;
accSensor.on("change", (event, ax, ay, az) => {
  const now = Date.now();
  // 检测时间间隔限制（500ms）
  if (now - lastShakeTime < 500) return;
  
  // 计算加速度矢量模长
  const total = Math.sqrt(ax*ax + ay*ay + az*az);
  // 摇一摇阈值（约2倍重力加速度）
  if (total > 20) {
    toast("检测到摇一摇");
    lastShakeTime = now;
  }
});
```

#### 精度变化监听
```javascript
// 监听传感器精度变化
accSensor.on("accuracy_change", (accuracy) => {
  const levels = ["未连接", "不可读", "低精度", "中精度", "高精度"];
  log(`传感器精度变化: ${levels[accuracy + 1]}`);
});
```

### 数据记录示例
```javascript
// 记录传感器数据到CSV文件
const csvPath = "/sdcard/sensor_data.csv";
const file = open(csvPath, "w");
file.writeline("时间,光线,加速度X,加速度Y,加速度Z");

// 注册传感器
const lightSensor = sensors.register("light");
const accSensor = sensors.register("accelerometer");

let lightValue = 0;
let ax = 0, ay = 0, az = 0;

// 更新数据
lightSensor.on("change", (event, light) => {
  lightValue = light;
});

accSensor.on("change", (event, x, y, z) => {
  ax = x;
  ay = y;
  az = z;
});

// 每1秒写入一次数据
const timer = setInterval(() => {
  const time = new Date().toLocaleTimeString();
  file.writeline(`${time},${lightValue},${ax.toFixed(2)},${ay.toFixed(2)},${az.toFixed(2)}`);
}, 1000);

// 10秒后停止并查看文件
setTimeout(() => {
  clearInterval(timer);
  file.close();
  sensors.unregisterAll();
  app.viewFile(csvPath);
}, 10000);
```

### 不支持传感器处理
```javascript
// 忽略不支持的传感器（避免null判断）
sensors.ignoresUnsupportedSensor = true;

// 监听不支持的传感器事件
sensors.on("unsupported_sensor", (sensorName) => {
  log(`不支持的传感器: ${sensorName}`);
});

// 尝试注册多种传感器
sensors.register("temperature").on("change", (t) => {
  log(`温度: ${t}°C`);
});
```

### 更新频率设置
```javascript
// 四种更新频率
const delays = {
  normal: sensors.delay.normal,    // 正常（~200ms）
  ui: sensors.delay.ui,            // UI级（~60ms）
  game: sensors.delay.game,        // 游戏级（~20ms）
  fastest: sensors.delay.fastest   // 最快（~5ms）
};

// 游戏级频率监听陀螺仪
const gyroSensor = sensors.register("gyroscope", delays.game);
```

> **注意**：传感器监听会使脚本保持运行状态，不再需要时务必注销；部分传感器（如温度、湿度）可能设备不支持。## 26. shell - Shell 命令

shell模块提供执行系统Shell命令的功能，支持普通权限和root权限执行，适用于系统级操作和应用管理。

### 单次命令执行
#### `shell(cmd[, root])`
执行单个Shell命令，返回包含执行结果的对象。

```javascript
// 普通权限执行
let result = shell("ls /sdcard");
log("返回码: " + result.code);
log("输出: " + result.result);
log("错误: " + result.error);

// root权限执行（强制停止应用）
let stopResult = shell("am force-stop com.tencent.mm", true);
if (stopResult.code === 0) {
  toast("微信已停止");
}
```

### Shell对象（多命令执行）
创建Shell实例高效执行多个命令，避免重复创建进程。

#### 基础用法
```javascript
// 创建root权限Shell实例
const sh = new Shell(true);

// 设置输出回调
sh.setCallback({
  onNewLine: (line) => {
    log("Shell输出: " + line);
  }
});

// 执行多个命令
sh.exec("echo '开始执行'");
sh.exec("pm list packages | grep 'tencent'"); // 列出腾讯系应用
sh.exec("am display-size 1080x1920"); // 设置分辨率

// 等待命令完成并退出
setTimeout(() => {
  sh.exitAndWaitFor();
}, 3000);
```

#### Shell对象方法
| 方法 | 描述 |
|------|------|
| `exec(cmd)` | 执行命令（异步） |
| `exit()` | 强制退出Shell |
| `exitAndWaitFor()` | 正常退出并等待完成 |
| `setCallback(cb)` | 设置输出回调 |

### am命令（Activity管理）
用于管理应用活动、服务和系统设置。

#### 应用控制
```javascript
// 启动应用
shell("am start -n com.tencent.mm/.ui.LauncherUI", true);

// 启动服务
shell("am startservice -n com.example.app/.MyService", true);

// 强制停止应用
shell("am force-stop com.tencent.mobileqq", true);
```

#### 系统设置
```javascript
// 修改屏幕分辨率
shell("am display-size 1280x720", true);

// 修改屏幕密度
shell("am display-density 320", true);

// 恢复默认分辨率
shell("am display-size reset", true);
```

### pm命令（包管理）
用于应用安装、卸载、启用/禁用等管理操作。

#### 应用管理
```javascript
// 安装应用
shell("pm install -r /sdcard/app-debug.apk", true);

// 卸载应用（保留数据）
shell("pm uninstall -k com.example.test", true);

// 冻结应用
shell("pm disable com.tencent.mm", true);

// 解冻应用
shell("pm enable com.tencent.mm", true);
```

#### 权限管理
```javascript
// 授予权限
shell("pm grant com.example.app android.permission.CAMERA", true);

// 撤销权限
shell("pm revoke com.example.app android.permission.READ_EXTERNAL_STORAGE", true);
```

### 其他常用命令
#### 系统信息
```javascript
// 屏幕截图
shell("screencap /sdcard/screenshot.png", true);

// 获取设备信息
let info = shell("getprop ro.product.model", true);
log("设备型号: " + info.result.trim());
```

#### 文件操作
```javascript
// 列出目录
let files = shell("ls -l /sdcard/Documents", true);
log("文件列表:\n" + files.result);

// 创建目录
shell("mkdir /sdcard/backup", true);

// 复制文件
shell("cp /sdcard/file.txt /sdcard/backup/", true);
```

### 注意事项
1. **权限要求**：修改系统设置、冻结应用等操作需要root权限
2. **异步执行**：Shell对象的exec()方法是异步的，需注意命令执行顺序
3. **错误处理**：通过返回码（code）判断命令是否执行成功（0为成功）
4. **安全风险**：谨慎执行未知命令，避免系统损坏

> **提示**：使用`shell("cmd", {adb: true})`可通过ADB权限执行命令（需连接电脑）## 27. storages - 本地存储

storages模块提供持久化键值对存储功能，支持跨脚本数据共享，适用于保存用户配置、状态信息等非敏感数据。

### 存储创建与管理
#### 创建存储实例
```javascript
// 创建命名存储（建议使用唯一标识避免冲突）
const userSettings = storages.create("com.example.app:settings");

// 创建临时存储
const tempStorage = storages.create("temp_data");
```

#### 删除存储
```javascript
// 删除指定存储及其所有数据
const isRemoved = storages.remove("old_data");
if (isRemoved) {
  toast("存储已删除");
}
```

### 数据操作
#### 基本读写
```javascript
// 保存数据
userSettings.put("username", "CloudUser");
userSettings.put("age", 25);
userSettings.put("isPremium", true);

// 读取数据（带默认值）
const name = userSettings.get("username", "Guest");
const theme = userSettings.get("theme", "light"); // 不存在时返回"light"

// 检查键是否存在
if (userSettings.contains("isPremium")) {
  log("高级用户: " + userSettings.get("isPremium"));
}
```

#### 复杂对象存储
```javascript
// 存储对象
const userProfile = {
  name: "张三",
  preferences: {
    notifications: true,
    fontSize: 16
  }
};
userSettings.put("profile", userProfile);

// 读取对象
const loadedProfile = userSettings.get("profile");
log("用户名: " + loadedProfile.name);
log("通知设置: " + loadedProfile.preferences.notifications);
```

#### 数据删除
```javascript
// 删除单个键
userSettings.remove("age");

// 清空所有数据
userSettings.clear();
```

### 跨脚本数据共享
#### 脚本A（写入数据）
```javascript
const sharedStorage = storages.create("com.example.shared:data");
sharedStorage.put("lastUpdate", new Date().toISOString());
sharedStorage.put("counter", 1);
```

#### 脚本B（读取数据）
```javascript
const sharedStorage = storages.create("com.example.shared:data");
log("最后更新: " + sharedStorage.get("lastUpdate"));

// 原子操作（递增计数器）
const current = sharedStorage.get("counter", 0);
sharedStorage.put("counter", current + 1);
```

### 数据类型支持
支持存储的类型包括：
- 基本类型：string、number、boolean、null
- 复杂类型：Object、Array（通过JSON序列化）

**不支持**的类型：
- 函数、正则表达式、Date对象（会被序列化为字符串）
- 循环引用对象（JSON.stringify会失败）

### 注意事项
1. **命名冲突**：使用唯一命名（如"邮箱:功能:名称"）避免不同脚本数据冲突
2. **数据大小**：不建议存储大量数据，可能影响性能
3. **敏感信息**：不适合存储密码等敏感数据（无加密）
4. **数据持久化**：除非卸载应用或主动删除，数据会永久保存

> **提示**：对于复杂数据结构，建议结合`JSON.stringify`和`JSON.parse`手动处理，以获得更好的类型控制。## 28. settings - 设置

settings模块提供CloudControl应用内部设置的管理功能，支持启用/禁用特定功能（v8.2.0+）。

### 设置管理
#### `$settings.setEnabled(key, value)`
启用或禁用指定设置项。

```javascript
// 禁用音量上键停止所有脚本
$settings.setEnabled('stop_all_on_volume_up', false);

// 启用前台服务（保活）
$settings.setEnabled('foreground_service', true);

// 启动时不显示日志界面
$settings.setEnabled('not_show_console', true);
```

#### `$settings.isEnabled(key)`
查询指定设置项的启用状态。

```javascript
// 检查当前设置状态
log("音量上键停止脚本: " + $settings.isEnabled('stop_all_on_volume_up'));
log("前台服务启用: " + $settings.isEnabled('foreground_service'));
log("启动不显示日志: " + $settings.isEnabled('not_show_console'));
```

### 支持的设置项
| 设置项 | 描述 | 默认值 |
|--------|------|--------|
| `stop_all_on_volume_up` | 音量上键按下时停止所有脚本 | true |
| `not_show_console` | 启动时不自动显示日志界面 | false |
| `foreground_service` | 启用前台服务通知（提高后台保活能力） | true |

### 注意事项
1. 设置变更立即生效，无需重启应用
2. 部分设置（如foreground_service）可能影响应用性能和电池消耗
3. 未来版本可能增加更多系统设置控制功能

> **提示**：通过组合settings和events模块，可以实现动态调整应用行为的高级功能。## 29. threads - 多线程

threads模块提供多线程支持，允许创建并行执行的代码块，适用于CPU密集型任务和并发操作。

### 线程创建与管理
#### 创建线程
```javascript
// 启动新线程执行任务
const thread = threads.start(() => {
  let count = 0;
  while (true) {
    log(`子线程计数: ${count++}`);
    sleep(1000);
    // 执行10次后退出
    if (count >= 10) break;
  }
});

// 主线程继续执行
log("主线程继续运行...");

// 等待子线程完成
thread.join();
log("子线程已结束");
```

#### 线程控制
```javascript
// 中断线程
const longThread = threads.start(() => {
  while (true) {
    log("持续运行中...");
    sleep(500);
  }
});

// 3秒后中断线程
setTimeout(() => {
  longThread.interrupt();
  log("线程已中断");
}, 3000);

// 检查线程状态
log("线程是否存活: " + longThread.isAlive());
```

### 线程安全
多线程共享变量需注意线程安全问题，可通过原子变量、锁或同步函数解决。

#### 原子变量
```javascript
// 创建原子整数（初始值0）
const counter = threads.atomic();

// 多线程安全自增
for (let i = 0; i < 5; i++) {
  threads.start(() => {
    for (let j = 0; j < 1000; j++) {
      counter.incrementAndGet(); // 原子自增
    }
  });
}

// 等待所有线程完成
sleep(2000);
log("最终计数: " + counter.get()); // 应输出5000
```

#### 锁机制
```javascript
const lock = threads.lock();
let sharedData = 0;

// 多线程安全修改共享数据
threads.start(() => {
  lock.lock();
  try {
    sharedData += 10;
    log("子线程修改后: " + sharedData);
  } finally {
    lock.unlock(); // 确保释放锁
  }
});

// 主线程访问
lock.lock();
try {
  log("主线程读取: " + sharedData);
} finally {
  lock.unlock();
}
```

#### 同步函数
```javascript
// 创建同步函数
let sum = 0;
const syncAdd = sync((a) => {
  sum += a;
  return sum;
});

// 多线程调用
threads.start(() => syncAdd(5));
threads.start(() => syncAdd(10));

sleep(1000);
log("同步函数结果: " + sum); // 15
```

### 线程通信
#### Disposable（一次性结果）
```javascript
// 创建结果容器
const result = threads.disposable();

// 子线程计算并设置结果
threads.start(() => {
  let total = 0;
  for (let i = 1; i <= 100; i++) total += i;
  result.setAndNotify(total); // 通知主线程
});

// 主线程等待结果
log("1-100求和结果: " + result.blockedGet()); // 5050
```

#### 事件通信
```javascript
// 创建指定线程的事件发射器
const emitter = events.emitter(threads.currentThread());

// 子线程发送事件
threads.start(() => {
  emitter.emit("message", "来自子线程的消息");
  emitter.emit("progress", { percent: 50 });
});

// 主线程监听事件
emitter.on("message", (data) => {
  log("收到消息: " + data);
});

emitter.on("progress", (data) => {
  log("进度: " + data.percent + "%");
});
```

### 线程定时器
线程对象支持定时器API，在指定线程执行定时任务：
```javascript
const worker = threads.start(() => {
  // 子线程内部定时器
  setInterval(() => {
    log("子线程定时器");
  }, 1000);
});

// 主线程中向子线程添加定时器
worker.waitFor(); // 等待线程启动
worker.setTimeout(() => {
  log("主线程添加的子线程定时器");
  worker.interrupt(); // 执行后中断线程
}, 3000);
```

### 注意事项
1. **全局变量共享**：所有线程共享全局变量，但操作不保证原子性
2. **线程生命周期**：主线程会等待所有子线程结束后才退出
3. **异常处理**：子线程异常不会影响主线程，需自行捕获
4. **性能考量**：过多线程会导致性能下降，建议控制在CPU核心数以内
5. **UI操作限制**：子线程中不能直接操作UI，需通过事件通知主线程处理

> **提示**：复杂线程同步场景可使用Java并发类库，如`java.util.concurrent.BlockingQueue`## 30. timers - 定时器

timers模块提供定时执行函数的功能，基于Android Looper-Handler机制实现，支持一次性、周期性和立即执行的任务调度。

### 一次性定时器
#### `setTimeout(callback, delay[, ...args])`
延迟指定毫秒后执行一次回调函数。

```javascript
// 基本用法
const timeoutId = setTimeout(() => {
  toast("5秒后执行");
}, 5000);

// 带参数
setTimeout((name, age) => {
  log(`姓名: ${name}, 年龄: ${age}`);
}, 2000, "张三", 25);

// 取消定时器
const id = setTimeout(() => {
  log("这个不会执行");
}, 1000);
clearTimeout(id);
```

### 周期性定时器
#### `setInterval(callback, delay[, ...args])`
每隔指定毫秒重复执行回调函数。

```javascript
// 基本用法
let count = 0;
const intervalId = setInterval(() => {
  log(`第${++count}次执行`);
  if (count >= 5) {
    clearInterval(intervalId); // 执行5次后取消
    log("定时器已取消");
  }
}, 1000);

// 带参数的周期性任务
setInterval((a, b) => {
  log(`${a} + ${b} = ${a + b}`);
}, 2000, 3, 5); // 每2秒计算3+5
```

### 立即执行任务
#### `setImmediate(callback[, ...args])`
在当前事件循环结束后立即执行回调，优先级低于I/O事件。

```javascript
// 执行顺序示例
console.log("1. 开始");

setImmediate(() => {
  console.log("3. 立即执行回调");
});

console.log("2. 结束");
// 输出顺序: 1 → 2 → 3

// 嵌套立即执行
setImmediate(() => {
  console.log("A");
  setImmediate(() => {
    console.log("B");
  });
});
setImmediate(() => {
  console.log("C");
});
// 输出顺序: A → C → B (同一轮事件循环按注册顺序执行)
```

### 定时器特性与注意事项
1. **单线程执行**
   - 定时器回调在同一线程执行，若主线程被阻塞（如`sleep`或死循环），定时器会延迟执行
   ```javascript
   // 示例：定时器延迟执行
   setTimeout(() => {
     log("应该5秒后执行，但实际10秒后执行");
   }, 5000);
   sleep(10000); // 主线程阻塞10秒
   ```

2. **时间精度**
   - 定时器不保证精确执行时间，受系统负载影响可能有±10ms误差
   - 最小延迟为1ms，小于0的延迟会被视为0

3. **内存管理**
   - 未取消的周期性定时器会导致脚本持续运行
   - 页面跳转或组件销毁时务必清除定时器

### 定时器ID管理
所有定时器函数返回唯一ID，用于取消操作：
```javascript
// 统一管理定时器ID
const timers = {
  timeouts: [],
  intervals: [],
  immediates: []
};

// 封装定时器函数
function safeSetTimeout(...args) {
  const id = setTimeout(...args);
  timers.timeouts.push(id);
  return id;
}

// 批量清除定时器
function clearAllTimers() {
  timers.timeouts.forEach(clearTimeout);
  timers.intervals.forEach(clearInterval);
  timers.immediates.forEach(clearImmediate);
  timers.timeouts = [];
  timers.intervals = [];
  timers.immediates = [];
}

// 应用退出时清理
events.on("exit", clearAllTimers);
```

> **提示**：长时间运行的脚本应定期检查并重启定时器，避免因系统休眠导致的定时偏差。## 31. work_manager - 定时与任务

work_manager模块提供系统级定时任务管理功能，支持按时间、周期和系统事件触发脚本执行，适用于自动化任务调度和后台运行场景。

### 任务类型与创建
#### 每日任务
```javascript
// 创建每日13:14执行的任务
const dailyTask = $work_manager.addDailyTask({
  path: "/sdcard/scripts/daily_clean.js", // 脚本路径
  time: new Date(2024, 0, 1, 13, 14, 0),  // 时间（仅时分秒有效）
  loopTimes: 1,                           // 执行次数
  interval: 0                             // 间隔（毫秒）
});
log("每日任务ID: " + dailyTask.id);
```

#### 每周任务
```javascript
// 创建每周一、三、五 08:00执行的任务
const weeklyTask = $work_manager.addWeeklyTask({
  path: "/sdcard/scripts/backup.js",
  time: "08:00",                         // 支持字符串时间格式
  daysOfWeek: ["一", "三", "五"],         // 星期几（中文或英文）
  loopTimes: 0,                           // 0表示无限循环
  interval: 24 * 60 * 60 * 1000          // 24小时间隔
});
```

#### 一次性任务
```javascript
// 创建2024-12-31 23:59执行的任务
const onceTask = $work_manager.addDisposableTask({
  path: "/sdcard/scripts/new_year.js",
  time: new Date(2024, 11, 31, 23, 59, 0), // 具体日期时间
  delay: 3000                             // 延迟3秒执行
});
```

#### 事件触发任务
```javascript
// 监听电量变化事件
const batteryTask = $work_manager.addIntentTask({
  path: "/sdcard/scripts/battery_monitor.js",
  action: "android.intent.action.BATTERY_CHANGED" // 电量变化Action
});

// 监听网络变化事件
const ConnectivityManager = android.net.ConnectivityManager;
const netTask = $work_manager.addIntentTask({
  path: "/sdcard/scripts/net_monitor.js",
  action: ConnectivityManager.CONNECTIVITY_ACTION
});
```

### 任务管理
#### 查询任务
```javascript
// 查询所有定时任务
const allTasks = $work_manager.queryTimedTasks();
log("定时任务数量: " + allTasks.length);

// 按路径查询任务
const scriptTasks = $work_manager.queryTimedTasks({
  path: "/sdcard/scripts/backup.js"
});

// 查询事件任务
const intentTasks = $work_manager.queryIntentTasks({
  action: "android.intent.action.SCREEN_ON"
});
```

#### 删除任务
```javascript
// 删除指定ID的定时任务
const isRemoved = $work_manager.removeTimedTask(taskId);
if (isRemoved) {
  toast("任务已删除");
}

// 批量删除某脚本的所有任务
const tasks = $work_manager.queryTimedTasks({ path: "/sdcard/old_script.js" });
tasks.forEach(t => $work_manager.removeTimedTask(t.id));
```

### 任务参数与事件处理
#### 任务对象属性
| 属性 | 类型 | 描述 |
|------|------|------|
| `id` | number | 任务唯一ID |
| `scriptPath` | string | 脚本路径 |
| `millis` | number | 执行时间戳 |
| `delay` | number | 延迟毫秒数 |
| `interval` | number | 循环间隔 |
| `loopTimes` | number | 循环次数 |
| `action` | string | 触发事件Action（仅事件任务） |

#### 广播事件参数获取
在事件触发的脚本中获取广播参数：
```javascript
// battery_monitor.js
const intent = $engines.myEngine().execArgv.intent;
if (!intent) {
  log("非广播触发");
  exit();
}

// 获取电量信息
const BatteryManager = android.os.BatteryManager;
const level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
const scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, 100);
const percent = (level / scale) * 100;
log(`当前电量: ${percent.toFixed(1)}%`);
```

### 常见系统广播Action
| Action | 触发时机 |
|--------|----------|
| `android.intent.action.BOOT_COMPLETED` | 系统启动完成 |
| `android.intent.action.SCREEN_ON` | 屏幕点亮 |
| `android.intent.action.SCREEN_OFF` | 屏幕关闭 |
| `android.intent.action.USER_PRESENT` | 屏幕解锁 |
| `android.intent.action.BATTERY_CHANGED` | 电量变化 |
| `android.intent.action.POWER_CONNECTED` | 充电连接 |
| `android.intent.action.POWER_DISCONNECTED` | 充电断开 |
| `android.net.conn.CONNECTIVITY_CHANGE` | 网络状态变化 |

### 注意事项
1. **权限要求**：
   - 需开启"忽略电池优化"以确保后台任务执行
   - 部分系统广播需要特定权限（如网络状态需ACCESS_NETWORK_STATE）

2. **执行可靠性**：
   - 受系统休眠和后台限制影响，定时任务可能延迟执行
   - 建议重要任务添加执行日志和重试机制

3. **资源清理**：
   - 不再需要的任务务必删除，避免资源浪费
   - 应用卸载前需清除所有创建的任务

> **提示**：结合`power_manager`模块请求忽略电池优化，可显著提高任务执行成功率。## 32. ui - 用户界面

### ui 入门介绍

ui模块提供用户界面构建功能，支持XML布局定义和事件驱动交互，适用于创建图形化交互界面。

#### 基础概念
- **UI模式声明**：脚本开头必须使用`"ui";`声明UI模式
- **视图体系**：界面由**控件**（Widget）和**布局**（Layout）组成
  - **控件**：显示内容或交互元素（按钮、文本、输入框等）
  - **布局**：控制子视图排列方式（垂直、水平、帧布局等）

#### 第一个UI示例
```javascript
"ui"; // 声明UI模式

// 定义布局
ui.layout(
  <vertical bg="#f0f0f0">
    <text text="Hello UI" textSize="24sp" gravity="center" padding="16dp"/>
    <button id="btn" text="点击我" w="200dp" h="50dp" margin="10dp"/>
  </vertical>
);

// 添加按钮点击事件
ui.btn.on("click", () => {
  toast("按钮被点击");
});
```

#### 布局类型
| 布局标签 | 描述 | 示例 |
|----------|------|------|
| `<vertical>` | 垂直排列子视图 | `<vertical><text/><button/></vertical>` |
| `<horizontal>` | 水平排列子视图 | `<horizontal><img/><text/></horizontal>` |
| `<frame>` | 帧布局（重叠显示） | `<frame><img/><text gravity="center"/></frame>` |
| `<scroll>` | 滚动布局 | `<scroll><vertical>...</vertical></scroll>` |
| `<grid>` | 网格布局 | `<grid columns="2"><text/><text/></grid>` |

#### 常用属性
- **尺寸单位**：`dp`（设备无关像素）、`sp`（缩放独立像素，用于字体）
- **通用属性**：
  - `id`：控件唯一标识（用于事件绑定）
  - `w`/`h`：宽度/高度（支持`match_parent`/`wrap_content`/具体数值）
  - `bg`：背景颜色（如`#ff0000`红色）
  - `padding`/`margin`：内边距/外边距
  - `gravity`：内容对齐方式（`center`/`left`/`right`等）

#### 事件处理
通过控件ID绑定事件：
```javascript
// 输入框文本变化事件
ui.input.on("textChanged", (text) => {
  log("输入内容: " + text);
});

// 复选框状态变化
ui.checkbox.on("check", (checked) => {
  toast("复选框状态: " + checked);
});
```

#### 布局嵌套示例
```javascript
ui.layout(
  <vertical>
    <text text="个人信息" textSize="20sp" padding="10dp"/>
    
    <horizontal padding="10dp">
      <text text="姓名:" w="80dp"/>
      <input id="name" hint="请输入姓名"/>
    </horizontal>
    
    <horizontal padding="10dp">
      <text text="年龄:" w="80dp"/>
      <input id="age" inputType="number" hint="请输入年龄"/>
    </horizontal>
    
    <button id="submit" text="提交" margin="10dp"/>
  </vertical>
);

ui.submit.on("click", () => {
  const name = ui.name.text();
  const age = ui.age.text();
  toast(`姓名: ${name}, 年龄: ${age}`);
});
```

> **提示**：UI布局遵循Android视图体系，可参考Android官方文档了解更多控件属性和方法。### 基础布局与控件

#### 通用视图属性（View）
所有控件和布局的基础属性：

| 属性 | 类型 | 描述 | 示例 |
|------|------|------|------|
| `w`/`h` | 尺寸 | 宽/高，支持`match_parent`/`wrap_content`/数值 | `w="200dp"`, `h="wrap_content"` |
| `id` | 字符串 | 唯一标识，用于事件绑定 | `id="submitBtn"` |
| `gravity` | 对齐方式 | 内容对齐（center/left/right/top/bottom） | `gravity="center_vertical"` |
| `layout_gravity` | 对齐方式 | 自身在父容器中的对齐 | `layout_gravity="right"` |
| `margin` | 尺寸 | 外边距（上右下左） | `margin="10dp"`, `marginLeft="5dp"` |
| `padding` | 尺寸 | 内边距 | `padding="8dp"`, `paddingTop="10dp"` |
| `bg` | 颜色/资源 | 背景 | `bg="#ff0000"`, `bg="@drawable/bg"` |
| `alpha` | 浮点数 | 透明度（0-1） | `alpha="0.5"` |
| `visibility` | 字符串 | 可见性（visible/invisible/gone） | `visibility="gone"` |
| `rotation` | 角度 | 旋转角度 | `rotation="45"` |

#### 基础控件
##### 文本控件（text）
```xml
<text 
  text="Hello World" 
  textColor="#333333" 
  textSize="18sp" 
  textStyle="bold|italic" 
  lines="2" 
  maxLines="3" 
  ellipsize="end" 
  autoLink="web|email"
  padding="10dp"
/>
```

| 属性 | 描述 |
|------|------|
| `text` | 显示文本 |
| `textColor` | 文本颜色 |
| `textSize` | 字体大小（sp单位） |
| `textStyle` | 字体样式（normal/bold/italic） |
| `ellipsize` | 文本过长时省略方式（end/middle/marquee） |
| `autoLink` | 自动识别链接（none/web/email/phone/map/all） |

##### 按钮控件（button）
```xml
<button 
  id="confirmBtn"
  text="确定" 
  w="match_parent" 
  h="48dp" 
  bg="#2196F3" 
  textColor="#ffffff"
  textSize="16sp"
  margin="10dp"
/>
```

事件处理：
```javascript
ui.confirmBtn.on("click", () => {
  toast("按钮点击");
});

ui.confirmBtn.on("long_click", () => {
  toast("长按事件");
  return true; // 消费事件
});
```

##### 输入框控件（input）
```xml
<input 
  id="username"
  hint="请输入用户名" 
  textColorHint="#999999"
  inputType="text" 
  maxLines="1"
  singleLine="true"
  textSize="16sp"
  padding="10dp"
  margin="5dp"
  bg="#ffffff"
  borderWidth="1dp"
  borderColor="#dddddd"
  radius="4dp"
/>
```

| `inputType` 选项 | 描述 |
|------------------|------|
| `text` | 普通文本 |
| `textPassword` | 密码（隐藏输入） |
| `number` | 数字输入 |
| `phone` | 电话号码 |
| `email` | 邮箱地址 |
| `textMultiLine` | 多行文本 |

##### 图片控件（img）
```xml
<img 
  src="https://example.com/image.jpg" 
  w="100dp" 
  h="100dp" 
  scaleType="centerCrop"
  radius="8dp"
  circle="true" <!-- 圆形图片 -->
  borderWidth="2dp"
  borderColor="#ff0000"
  tint="#888888" <!-- 颜色滤镜 -->
/>
```

| `scaleType` 选项 | 描述 |
|------------------|------|
| `fitXY` | 拉伸填充 |
| `centerCrop` | 居中裁剪 |
| `centerInside` | 保持比例居中 |
| `fitCenter` | 保持比例居中 |
| `matrix` | 自定义矩阵 |

#### 基础布局
##### 垂直布局（vertical）
子控件垂直排列：
```xml
<vertical padding="10dp" bg="#f5f5f5">
  <text text="垂直布局示例" textSize="18sp"/>
  <button text="按钮1" margin="5dp"/>
  <button text="按钮2" margin="5dp"/>
  <button text="按钮3" margin="5dp"/>
</vertical>
```

##### 水平布局（horizontal）
子控件水平排列：
```xml
<horizontal padding="10dp" gravity="center_vertical">
  <img src="@drawable/icon" w="40dp" h="40dp"/>
  <text text="水平排列" marginLeft="10dp"/>
  <button text="操作" marginLeft="auto"/> <!-- auto表示自动填充剩余空间 -->
</horizontal>
```

##### 线性布局权重（layout_weight）
按比例分配空间：
```xml
<horizontal w="match_parent" h="60dp">
  <button text="1/3" layout_weight="1" bg="#ff5722"/>
  <button text="2/3" layout_weight="2" bg="#4caf50"/>
</horizontal>
```

##### 帧布局（frame）
子控件重叠显示：
```xml
<frame w="200dp" h="200dp">
  <img src="@drawable/background" w="match_parent" h="match_parent"/>
  <text text="前景文字" gravity="center" textColor="#ffffff"/>
</frame>
```

##### 相对布局（relative）
基于参照物定位：
```xml
<relative w="match_parent" h="100dp">
  <button id="centerBtn" text="居中" centerInParent="true"/>
  <button text="上方" above="centerBtn" alignLeft="centerBtn"/>
  <button text="下方" below="centerBtn" alignRight="centerBtn"/>
  <button text="左侧" leftOf="centerBtn" alignTop="centerBtn"/>
  <button text="右侧" rightOf="centerBtn" alignBottom="centerBtn"/>
</relative>
```

#### 通用事件
| 事件名 | 触发时机 | 回调参数 |
|--------|----------|----------|
| `click` | 点击时 | (view) |
| `long_click` | 长按（>500ms） | (view) → 返回true消费事件 |
| `touch` | 触摸动作 | (event) |
| `focus_change` | 焦点变化 | (hasFocus) |

事件绑定示例：
```javascript
// 点击事件
ui.btn.on("click", (view) => {
  log("点击了: " + view.text());
});

// 触摸事件
ui.container.on("touch", (event) => {
  log(`触摸动作: ${event.action}, 坐标: (${event.x}, ${event.y})`);
});
```

> **提示**：布局可以嵌套使用，通过组合不同布局实现复杂界面。### 其他布局与控件

#### 选择控件
##### 复选框（checkbox）
```xml
<checkbox 
  id="agree" 
  text="同意协议" 
  checked="true" 
  textSize="14sp"
  textColor="#666666"
  margin="5dp"
/>
```

**事件与方法**：
```javascript
// 监听选中状态变化
ui.agree.on("check", (checked) => {
  log("同意协议: " + checked);
  ui.submit.setEnabled(checked); // 控制提交按钮状态
});

// 获取选中状态
let isChecked = ui.agree.isChecked();
```

##### 单选框与单选组（radio/radioGroup）
```xml
<radiogroup id="genderGroup" orientation="horizontal" margin="10dp">
  <radio id="male" text="男" checked="true" marginRight="20dp"/>
  <radio id="female" text="女"/>
</radiogroup>
```

**事件处理**：
```javascript
ui.genderGroup.on("check", (checkedId) => {
  let gender = checkedId === ui.male.id ? "男" : "女";
  toast("选择性别: " + gender);
});

// 获取选中ID
let checkedId = ui.genderGroup.getCheckedRadioButtonId();
```

##### 开关控件（Switch）
```xml
<Switch 
  id="autoSave" 
  text="自动保存" 
  checked="true" 
  textOn="开启" 
  textOff="关闭"
  thumbTint="#2196F3"
  trackTint="#BBDEFB"
  margin="10dp"
/>
```

#### 进度与滑块控件
##### 进度条（progressbar）
```xml
<!-- 确定进度 -->
<progressbar 
  id="downloadProgress"
  progress="30" 
  max="100" 
  w="match_parent" 
  h="4dp"
  progressTint="#4CAF50"
  progressBackgroundTint="#EEEEEE"
  margin="10dp"
/>

<!-- 不确定进度（加载中） -->
<progressbar 
  indeterminate="true" 
  w="40dp" 
  h="40dp" 
  style="?android:attr/progressBarStyleLarge"
  gravity="center"
/>
```

**动态更新进度**：
```javascript
// 模拟下载进度
let progress = 0;
const progressBar = ui.downloadProgress;
const timer = setInterval(() => {
  progress += 5;
  progressBar.setProgress(progress);
  if (progress >= 100) {
    clearInterval(timer);
  }
}, 500);
```

##### 拖动条（seekbar）
```xml
<seekbar 
  id="volumeControl"
  progress="50" 
  max="100" 
  w="match_parent" 
  h="wrap_content"
  thumbTint="#FF5722"
  progressTint="#FF9800"
  margin="10dp"
/>
```

**监听进度变化**：
```javascript
ui.volumeControl.on("progress", (progress) => {
  log("音量: " + progress + "%");
});
```

#### 列表与选择控件
##### 下拉菜单（spinner）
```xml
<spinner 
  id="citySpinner"
  entries="北京,上海,广州,深圳" 
  prompt="选择城市"
  textSize="16sp"
  textColor="#333333"
  popupBackground="#ffffff"
  dropDownWidth="match_parent"
  margin="10dp"
/>
```

**事件处理**：
```javascript
ui.citySpinner.on("item_select", (index, item) => {
  toast("选择城市: " + item);
});

// 设置选中项
ui.citySpinner.setSelection(2); // 选中第三项（广州）
```

#### 日期与时间选择器
##### 时间选择器（timePicker）
```xml
<timePicker 
  id="alarmTime"
  timePickerMode="spinner" 
  hour="8" 
  minute="30"
  layout_width="match_parent"
  layout_height="wrap_content"
/>
```

##### 日期选择器（datePicker）
```xml
<datePicker 
  id="birthDate"
  datePickerMode="calendar" 
  year="2000" 
  month="0" 
  day="1"
  layout_width="match_parent"
  layout_height="wrap_content"
/>
```

#### 特殊功能控件
##### 浮动按钮（fab）
```xml
<fab 
  id="addBtn"
  src="@drawable/ic_add" 
  w="56dp" 
  h="56dp"
  bg="#2196F3"
  rippleColor="#FFFFFF"
  elevation="6dp"
  layout_gravity="bottom|right"
  margin="16dp"
/>
```

##### 标题栏（toolbar）
```xml
<toolbar 
  id="mainToolbar"
  title="我的应用" 
  titleTextColor="#ffffff"
  bg="#2196F3"
  logo="@drawable/ic_logo"
  navigationIcon="@drawable/ic_menu"
  w="match_parent"
  h="56dp"
/>
```

**添加菜单**：
```javascript
// 创建菜单
ui.mainToolbar.inflateMenu(`
  <menu>
    <item id="search" title="搜索" icon="@drawable/ic_search"/>
    <item id="settings" title="设置" icon="@drawable/ic_settings"/>
  </menu>
`);

// 菜单点击事件
ui.mainToolbar.on("menu_click", (itemId) => {
  if (itemId === "search") {
    toast("搜索");
  } else if (itemId === "settings") {
    toast("设置");
  }
});
```

#### 高级布局技巧
##### 滚动布局（scroll）
处理内容超出屏幕的情况：
```xml
<scroll w="match_parent" h="match_parent">
  <vertical padding="10dp">
    <!-- 长内容 -->
    <text text="很长的文本内容..." lines="50"/>
    <button text="底部按钮" margin="10dp"/>
  </vertical>
</scroll>
```

##### 网格布局（grid）
```xml
<grid columns="3" spacing="10dp" padding="10dp">
  <button text="1" bg="#F44336"/>
  <button text="2" bg="#2196F3"/>
  <button text="3" bg="#4CAF50"/>
  <button text="4" bg="#FF9800"/>
  <button text="5" bg="#9C27B0"/>
  <button text="6" bg="#00BCD4"/>
</grid>
```

> **提示**：复杂界面建议结合UI设计工具（如Android Studio）生成XML布局，再移植到脚本中使用。### api 文档

#### UI核心API
| 方法 | 描述 | 示例 |
|------|------|------|
| `$ui.layout(xml)` | 渲染XML布局并设置为当前视图 | `$ui.layout(&lt;vertical&gt;&lt;/vertical&gt;)` |
| `$ui.layoutFile(path)` | 从文件加载布局 | `$ui.layoutFile("/sdcard/layout.xml")` |
| `$ui.inflate(xml[, parent])` | 动态渲染布局片段 | `let view = $ui.inflate(&lt;text/&gt;, parent)` |
| `$ui.findView(id)` | 根据ID查找控件 | `let btn = $ui.findView("submitBtn")` |
| `$ui.finish()` | 关闭当前UI界面 | `$ui.finish()` |
| `$ui.post(callback[, delay])` | 在UI线程执行回调 | `$ui.post(() => {}, 1000)` |
| `$ui.run(callback)` | 立即在UI线程执行 | `$ui.run(() => ui.text.setText("Hello"))` |

#### 布局管理
```javascript
// 动态加载布局
const subView = $ui.inflate(`
  <horizontal>
    <text text="动态视图"/>
    <button id="dynBtn" text="动态按钮"/>
  </horizontal>
`);

// 添加到现有布局
ui.container.addView(subView);

// 动态修改布局参数
const params = ui.btn.getLayoutParams();
params.width = 300; // 设置宽度为300px
ui.btn.setLayoutParams(params);
```

#### 资源管理
```javascript
// 使用Android系统资源
$ui.useAndroidResources();
ui.img.src = "@android:drawable/ic_menu_share";

// 清除图片缓存
$ui.imageCache.clearMemory();
$ui.imageCache.clearDiskCache();
```

#### 界面样式控制
```javascript
// 设置状态栏颜色
$ui.statusBarColor("#2196F3");

// 设置全屏模式
$activity.getWindow().setFlags(
  android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,
  android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN
);
```

#### 线程安全操作
UI操作必须在UI线程执行：
```javascript
// 正确：使用post在UI线程执行
$ui.post(() => {
  ui.result.setText("计算结果: " + result);
}, 1000);

// 正确：使用run立即执行
$ui.run(() => {
  ui.progress.setProgress(50);
});

// 错误：非UI线程直接操作
setTimeout(() => {
  // 可能导致崩溃或异常
  // ui.text.setText("错误示例");
}, 1000);
```

#### 自定义控件注册
```javascript
// 注册自定义控件
$ui.registerWidget("MyButton", JavaAdapter(android.widget.Button, {
  constructor: function(context) {
    super(context);
    this.setText("自定义按钮");
    this.setBackgroundColor(0xffff0000);
  }
}));

// 使用自定义控件
ui.layout(`
  <vertical>
    <MyButton id="myBtn"/>
  </vertical>
`);
```

> **注意**：所有UI相关操作必须在声明`"ui";`模式的脚本中执行，否则会抛出异常。### 自定义控件

自定义控件允许开发者创建具有特定功能和样式的复合视图，扩展UI系统的能力。以下是创建自定义控件的基本方法和示例：

#### 基础自定义控件
通过继承Android原生控件或组合现有控件创建新控件：

```javascript
"ui";

// 创建自定义计数器控件
const CounterView = JavaAdapter(android.widget.LinearLayout, {
    constructor: function(context) {
        super(context);
        this.orientation = android.widget.LinearLayout.HORIZONTAL;
        
        // 添加减号按钮
        this.minusBtn = new android.widget.Button(context);
        this.minusBtn.setText("-");
        this.minusBtn.setTextSize(20);
        this.minusBtn.setLayoutParams(new android.widget.LinearLayout.LayoutParams(
            80, // 宽度
            80  // 高度
        ));
        
        // 添加计数文本
        this.countText = new android.widget.TextView(context);
        this.countText.setText("0");
        this.countText.setTextSize(20);
        this.countText.setGravity(android.view.Gravity.CENTER);
        this.countText.setLayoutParams(new android.widget.LinearLayout.LayoutParams(
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
            android.view.ViewGroup.LayoutParams.MATCH_PARENT
        ));
        
        // 添加加号按钮
        this.plusBtn = new android.widget.Button(context);
        this.plusBtn.setText("+");
        this.plusBtn.setTextSize(20);
        this.plusBtn.setLayoutParams(new android.widget.LinearLayout.LayoutParams(
            80, 
            80
        ));
        
        // 添加子视图
        this.addView(this.minusBtn);
        this.addView(this.countText);
        this.addView(this.plusBtn);
        
        // 绑定事件
        let count = 0;
        const self = this;
        this.minusBtn.onClickListener = new android.view.View.OnClickListener({
            onClick: function() {
                count = Math.max(0, count - 1);
                self.countText.setText(count + "");
                self.onCountChanged(count);
            }
        });
        
        this.plusBtn.onClickListener = new android.view.View.OnClickListener({
            onClick: function() {
                count++;
                self.countText.setText(count + "");
                self.onCountChanged(count);
            }
        });
    },
    
    // 自定义方法：设置当前值
    setValue: function(value) {
        this.countText.setText(value + "");
    },
    
    // 自定义方法：获取当前值
    getValue: function() {
        return parseInt(this.countText.getText());
    },
    
    // 事件回调：当计数变化时
    onCountChanged: function(count) {
        // 空实现，由使用者重写
    }
});

// 注册自定义控件
$ui.registerWidget("CounterView", CounterView);

// 使用自定义控件
ui.layout(`
    <vertical padding="16dp">
        <text text="自定义计数器" textSize="20sp" marginBottom="16dp"/>
        <CounterView id="counter" w="match_parent" h="wrap_content"/>
        <text id="result" text="当前值: 0" textSize="16sp" marginTop="16dp"/>
    </vertical>
`);

// 监听计数变化
ui.counter.onCountChanged = function(count) {
    ui.result.setText("当前值: " + count);
};

// 设置初始值
ui.counter.setValue(5);
```

#### 复合自定义控件
组合多个基础控件实现复杂功能：

```javascript
"ui";

// 创建带清除按钮的输入框
const ClearableInput = JavaAdapter(android.widget.RelativeLayout, {
    constructor: function(context) {
        super(context);
        
        // 创建输入框
        this.editText = new android.widget.EditText(context);
        const inputParams = new android.widget.RelativeLayout.LayoutParams(
            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
        inputParams.setMargins(0, 0, 100, 0); // 右侧留出清除按钮空间
        this.editText.setLayoutParams(inputParams);
        this.editText.setHint("带清除按钮的输入框");
        this.editText.setTextSize(16);
        this.addView(this.editText);
        
        // 创建清除按钮
        this.clearBtn = new android.widget.Button(context);
        const btnParams = new android.widget.RelativeLayout.LayoutParams(
            90, // 宽度
            android.view.ViewGroup.LayoutParams.MATCH_PARENT
        );
        btnParams.addRule(android.widget.RelativeLayout.ALIGN_PARENT_RIGHT);
        this.clearBtn.setLayoutParams(btnParams);
        this.clearBtn.setText("清除");
        this.clearBtn.setTextSize(14);
        this.addView(this.clearBtn);
        
        // 绑定清除事件
        const self = this;
        this.clearBtn.onClickListener = function() {
            self.editText.setText("");
        };
        
        // 监听文本变化，控制清除按钮显示
        this.editText.addTextChangedListener(new android.text.TextWatcher({
            onTextChanged: function(s, start, before, count) {
                self.clearBtn.setVisibility(s.length() > 0 ? 
                    android.view.View.VISIBLE : 
                    android.view.View.GONE);
            },
            beforeTextChanged: function() {},
            afterTextChanged: function() {}
        }));
        
        // 默认隐藏清除按钮
        this.clearBtn.setVisibility(android.view.View.GONE);
    },
    
    // 暴露EditText的方法
    getText: function() {
        return this.editText.getText().toString();
    },
    
    setText: function(text) {
        this.editText.setText(text);
    },
    
    setHint: function(hint) {
        this.editText.setHint(hint);
    }
});

// 注册并使用
$ui.registerWidget("ClearableInput", ClearableInput);

ui.layout(`
    <vertical padding="16dp">
        <ClearableInput id="searchInput" hint="请输入搜索内容"/>
        <button text="获取内容" onClick="getInputContent" marginTop="10dp"/>
    </vertical>
`);

function getInputContent() {
    toast("输入内容: " + ui.searchInput.getText());
}
```

#### 自定义属性
通过XML属性配置自定义控件：

```javascript
"ui";

// 创建带自定义属性的进度条
const CustomProgressBar = JavaAdapter(android.view.View, {
    constructor: function(context, attrs) {
        super(context, attrs);
        this.progress = 0;
        this.max = 100;
        this.barColor = 0xffff0000; // 默认红色
        
        // 解析自定义属性（需在Android项目中定义attrs.xml）
        if (attrs) {
            const ta = context.obtainStyledAttributes(attrs, 
                $resources.getIdentifier("CustomProgressBar", "styleable", context.packageName));
            this.max = ta.getInt($resources.getIdentifier("CustomProgressBar_max", "attr", context.packageName), 100);
            this.barColor = ta.getColor($resources.getIdentifier("CustomProgressBar_barColor", "attr", context.packageName), 0xffff0000);
            ta.recycle();
        }
    },
    
    onDraw: function(canvas) {
        super.onDraw(canvas);
        const paint = new android.graphics.Paint();
        paint.setColor(0xffeeeeee); // 背景色
        canvas.drawRect(0, 0, this.width, this.height, paint);
        
        paint.setColor(this.barColor); // 进度条颜色
        const progressWidth = (this.progress / this.max) * this.width;
        canvas.drawRect(0, 0, progressWidth, this.height, paint);
    },
    
    setProgress: function(progress) {
        this.progress = Math.min(this.max, Math.max(0, progress));
        this.invalidate(); // 重绘
    },
    
    setMax: function(max) {
        this.max = max;
        this.invalidate();
    },
    
    setBarColor: function(color) {
        this.barColor = color;
        this.invalidate();
    }
});

// 注册控件
$ui.registerWidget("CustomProgressBar", CustomProgressBar);

// 使用自定义控件（假设已在资源中定义自定义属性）
ui.layout(`
    <vertical padding="16dp">
        <text text="自定义进度条" textSize="20sp" marginBottom="10dp"/>
        <CustomProgressBar 
            id="customProgress" 
            w="match_parent" 
            h="20dp" 
            max="50" 
            barColor="#4CAF50"
            marginBottom="10dp"/>
        <button text="增加进度" onClick="increaseProgress"/>
    </vertical>
`);

let progress = 0;
function increaseProgress() {
    progress += 5;
    ui.customProgress.setProgress(progress);
    if (progress >= 50) progress = 0;
}
```

> **提示**：完整的自定义控件开发通常需要在Android项目中定义属性和样式，然后通过插件方式集成到CloudControl中。复杂自定义控件建议参考Android官方文档的自定义视图开发指南。### 使用 Web 编写界面

通过WebView控件可以将HTML/CSS/JavaScript编写的网页作为应用界面，实现复杂交互和动态效果。以下是使用Web技术开发界面的基本方法：

#### 基础WebView使用
```javascript
"ui";

ui.layout(`
    <vertical>
        <webview 
            id="webView" 
            w="match_parent" 
            h="match_parent"
            url="https://www.example.com"
        />
    </vertical>
`);

// 加载本地HTML文件
ui.webView.loadUrl("file:///sdcard/www/index.html");

// 加载HTML字符串
const html = `
    <!DOCTYPE html>
    <html>
    <head>
        <meta charset="UTF-8">
        <title>本地HTML</title>
        <style>
            body {background: #f5f5f5;}
            h1 {color: #333;}
        </style>
    </head>
    <body>
        <h1>使用Web技术编写界面</h1>
        <button onclick="window.android.toast('Hello from Web')">点击调用原生</button>
    </body>
    </html>
`;
ui.webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
```

#### Web与原生交互
##### 1. Web调用原生方法
```javascript
// 注册JavaScript接口
ui.webView.addJavascriptInterface({
    toast: function(message) {
        $ui.run(() => toast(message));
    },
    getDeviceInfo: function() {
        return JSON.stringify({
            model: device.model,
            sdk: device.sdkInt,
            brand: device.brand
        });
    }
}, "android");
```

在HTML中调用：
```html
<script>
    // 调用原生toast
    document.getElementById("btn").addEventListener("click", () => {
        window.android.toast("Web调用原生成功");
    });
    
    // 获取设备信息
    async function getInfo() {
        const info = JSON.parse(window.android.getDeviceInfo());
        document.getElementById("info").innerText = `型号: ${info.model}, 品牌: ${info.brand}`;
    }
</script>
```

##### 2. 原生调用Web方法
```javascript
// 调用Web页面中的函数
ui.webView.evaluateJavascript(`
    window.updateProgress(50);
`, (result) => {
    log("Web返回结果: " + result);
});
```

Web端定义函数：
```javascript
window.updateProgress = function(percent) {
    document.getElementById("progress").style.width = percent + "%";
    return "进度已更新";
};
```

#### 高级配置
```javascript
// 获取WebSettings对象
const settings = ui.webView.getSettings();

// 启用JavaScript
settings.setJavaScriptEnabled(true);

// 启用本地存储
settings.setDomStorageEnabled(true);
settings.setDatabaseEnabled(true);

// 支持缩放
settings.setSupportZoom(true);
settings.setBuiltInZoomControls(true);

// 设置缓存模式
settings.setCacheMode(android.webkit.WebSettings.LOAD_DEFAULT);

// 允许文件访问
settings.setAllowFileAccess(true);

// 处理页面加载事件
ui.webView.setWebViewClient({
    onPageStarted: function(view, url, favicon) {
        log("开始加载: " + url);
    },
    onPageFinished: function(view, url) {
        log("加载完成: " + url);
        // 页面加载完成后注入JS
        view.evaluateJavascript("window.nativeReady = true;", null);
    },
    shouldOverrideUrlLoading: function(view, url) {
        // 拦截URL加载
        if (url.startsWith("myapp://")) {
            log("处理自定义协议: " + url);
            return true; // 自己处理
        }
        return false; // 正常加载
    }
});

// 处理JavaScript错误
ui.webView.setWebChromeClient({
    onConsoleMessage: function(consoleMessage) {
        log("Web错误: " + consoleMessage.message());
    }
});
```

#### 本地Web资源
将HTML/CSS/JS文件放在本地存储，通过file协议加载：
```
/sdcard/webapp/
├── index.html
├── css/
│   └── style.css
├── js/
│   └── app.js
└── img/
    └── logo.png
```

加载本地应用：
```javascript
ui.webView.loadUrl("file:///sdcard/webapp/index.html");
```

#### 框架集成示例（Vue.js）
1. 创建Vue应用并构建为静态文件
2. 将dist目录复制到设备存储
3. 通过WebView加载index.html

```javascript
"ui";

ui.layout(`
    <vertical>
        <webview 
            id="appView" 
            w="match_parent" 
            h="match_parent"
            url="file:///sdcard/vue-app/dist/index.html"
        />
    </vertical>
`);

// 配置Vue应用所需的WebSettings
const settings = ui.appView.getSettings();
settings.setJavaScriptEnabled(true);
settings.setDomStorageEnabled(true);
settings.setAllowFileAccess(true);

// 注册与Vue通信的接口
ui.appView.addJavascriptInterface({
    callNative: function(data) {
        const params = JSON.parse(data);
        switch(params.action) {
            case "toast":
                toast(params.message);
                break;
            case "getStorage":
                return storages.create("webapp").get(params.key);
            case "setStorage":
                storages.create("webapp").put(params.key, params.value);
                break;
        }
    }
}, "nativeBridge");
```

> **提示**：使用Web技术开发界面适合需要复杂交互和动态效果的场景，可充分利用前端生态系统（Vue/React/Angular等框架）提高开发效率。## 33. util - 工具

util模块提供通用工具函数，包括类型判断、对象操作、Java交互辅助等功能，是日常开发的基础工具集。

### Java交互辅助
#### 类型判断与转换
```javascript
// 判断对象类型
const list = new java.util.ArrayList();
log($util.java.instanceOf(list, "java.util.List")); // true
log($util.java.instanceOf(list, "java.util.ArrayList")); // true

// 创建Java数组
const intArray = $util.java.array("int", 5); // int[5]
const strArray = $util.java.array("java.lang.String", 3); // String[3]

// Java集合转JS数组
const javaList = java.util.Arrays.asList("a", "b", "c");
const jsArray = $util.java.toJsArray(javaList); // ["a", "b", "c"]

// Java对象转JS映射
const javaObj = new android.util.Pair("key", "value");
const jsMap = $util.java.objectToMap(javaObj); // {first: "key", second: "value"}
```

### 格式化与检查
#### 字符串格式化
```javascript
// 类似printf的格式化
const str = $util.format("Hello %s, you have %d messages", "Alice", 5);
log(str); // "Hello Alice, you have 5 messages"

// 支持多种格式说明符
log($util.format("PI: %.2f", Math.PI)); // "PI: 3.14"
log($util.format("Hex: %x", 255)); // "Hex: ff"
```

#### 对象检查
```javascript
// 详细打印对象结构
const obj = {a: 1, b: [2, 3], c: {d: 4}};
log($util.inspect(obj, {depth: null})); // 递归打印所有层级

// 类型判断
log($util.isArray([1,2,3])); // true
log($util.isDate(new Date())); // true
log($util.isRegExp(/test/)); // true
log($util.isObject({})); // true
log($util.isNullOrUndefined(null)); // true
```

### 对象操作
#### 合并对象
```javascript
const target = {a: 1, b: 2};
const source = {b: 3, c: 4};
$util.extend(target, source);
log(target); // {a: 1, b: 3, c: 4}

// 深度合并（需递归实现）
function deepExtend(target, source) {
  for (const key in source) {
    if ($util.isObject(source[key]) && !$util.isArray(source[key])) {
      target[key] = deepExtend(target[key] || {}, source[key]);
    } else {
      target[key] = source[key];
    }
  }
  return target;
}
```

#### 类型转换工具
```javascript
// 安全类型转换
function safeParseInt(str, defaultValue = 0) {
  if ($util.isNumber(str)) return str;
  const num = parseInt(str);
  return isNaN(num) ? defaultValue : num;
}

// 日期格式化
function formatDate(date, format = "yyyy-MM-dd HH:mm:ss") {
  if (!$util.isDate(date)) date = new Date(date);
  const o = {
    "M+": date.getMonth() + 1,
    "d+": date.getDate(),
    "H+": date.getHours(),
    "m+": date.getMinutes(),
    "s+": date.getSeconds(),
    "q+": Math.floor((date.getMonth() + 3) / 3),
    "S": date.getMilliseconds()
  };
  if (/(y+)/.test(format)) {
    format = format.replace(RegExp.$1, (date.getFullYear() + "").substr(4 - RegExp.$1.length));
  }
  for (const k in o) {
    if (new RegExp("(" + k + ")").test(format)) {
      format = format.replace(RegExp.$1, (RegExp.$1.length === 1) ? 
        (o[k]) : (("00" + o[k]).substr(("" + o[k]).length)));
    }
  }
  return format;
}
```

### 实用工具函数
#### 数组操作
```javascript
// 数组去重
function uniqueArray(arr) {
  return [...new Set(arr)];
}

// 数组分组
function groupBy(arr, key) {
  return arr.reduce((groups, item) => {
    const groupKey = item[key];
    groups[groupKey] = groups[groupKey] || [];
    groups[groupKey].push(item);
    return groups;
  }, {});
}
```

#### 函数工具
```javascript
// 防抖函数
function debounce(func, wait) {
  let timeout;
  return function(...args) {
    clearTimeout(timeout);
    timeout = setTimeout(() => func.apply(this, args), wait);
  };
}

// 节流函数
function throttle(func, interval) {
  let lastTime = 0;
  return function(...args) {
    const now = Date.now();
    if (now - lastTime >= interval) {
      func.apply(this, args);
      lastTime = now;
    }
  };
}
```

> **提示**：util模块的Java交互功能在处理Android原生API时非常有用，可简化类型转换和对象操作。## 34. WebSocket

WebSocket模块提供全双工通信协议支持，允许客户端与服务器建立持久连接并进行双向数据传输，适用于实时通信场景（如聊天、实时数据更新）。

### 连接创建与生命周期
#### 创建WebSocket连接
```javascript
// 创建WebSocket实例
const ws = $web.newWebSocket("wss://echo.websocket.org");

// 监听连接状态
ws.on("open", () => {
  log("WebSocket连接已打开");
  ws.send("Hello WebSocket!"); // 连接成功后发送消息
});

ws.on("message", (data) => {
  log("收到消息: " + data);
  ws.close(1000, "正常关闭"); // 收到消息后关闭连接
});

ws.on("close", (code, reason) => {
  log(`连接关闭: 代码=${code}, 原因=${reason}`);
});

ws.on("error", (error) => {
  log("连接错误: " + error);
});
```

#### 连接状态
WebSocket经历以下状态生命周期：
1. **connecting**：初始状态，正在连接
2. **open**：连接成功，可收发消息
3. **closing**：正在关闭，仍会传输队列中的消息
4. **closed**：正常关闭，所有消息已传输完成
5. **canceled**：异常关闭，连接中断

### 消息发送与接收
#### 发送文本消息
```javascript
// 发送文本
ws.send("这是一条文本消息");

// 发送JSON数据
const data = {
  action: "update",
  timestamp: new Date().getTime(),
  content: "实时数据更新"
};
ws.send(JSON.stringify(data));
```

#### 发送二进制数据
```javascript
// 发送字节数组
const bytes = [0x48, 0x65, 0x6c, 0x6c, 0x6f]; // "Hello"的ASCII码
ws.send(bytes);

// 从文件发送二进制数据
const fileBytes = files.readBytes("/sdcard/binary.dat");
ws.send(fileBytes);
```

#### 接收消息处理
```javascript
ws.on("message", (data) => {
  if (typeof data === "string") {
    // 文本消息
    try {
      const jsonData = JSON.parse(data);
      handleJsonMessage(jsonData); // 处理JSON消息
    } catch (e) {
      handleTextMessage(data); // 处理普通文本
    }
  } else {
    // 二进制消息（Uint8Array）
    handleBinaryMessage(data);
  }
});
```

### 连接管理
#### 关闭连接
```javascript
// 正常关闭（状态码1000表示正常关闭）
ws.close(1000, "会话结束");

// 异常关闭（状态码4000-4999为自定义错误码）
ws.close(4001, "认证失败");
```

#### 取消连接
```javascript
// 立即取消连接，丢弃所有未发送消息
ws.cancel();
```

### 心跳与重连机制
```javascript
let ws;
let reconnectTimer;
const RECONNECT_DELAY = 5000; // 重连延迟（毫秒）

// 创建连接函数
function createWebSocket() {
  // 关闭现有连接
  if (ws) {
    ws.cancel();
  }

  ws = $web.newWebSocket("wss://example.com/realtime");
  
  // 心跳定时器
  let heartbeatTimer;
  ws.on("open", () => {
    log("连接成功");
    // 启动心跳
    heartbeatTimer = setInterval(() => {
      ws.send(JSON.stringify({type: "heartbeat"}));
    }, 30000);
  });
  
  ws.on("close", () => {
    log("连接关闭，准备重连");
    clearInterval(heartbeatTimer);
    // 安排重连
    reconnectTimer = setTimeout(createWebSocket, RECONNECT_DELAY);
  });
  
  ws.on("error", (error) => {
    log("连接错误: " + error);
  });
}

// 初始化连接
createWebSocket();

// 应用退出时清理
events.on("exit", () => {
  if (ws) ws.close();
  clearTimeout(reconnectTimer);
});
```

### 常用状态码
| 状态码 | 名称 | 描述 |
|--------|------|------|
| 1000 | CLOSE_NORMAL | 正常关闭 |
| 1001 | CLOSE_GOING_AWAY | 端点离开（如服务器关闭） |
| 1002 | CLOSE_PROTOCOL_ERROR | 协议错误 |
| 1003 | CLOSE_UNSUPPORTED | 不支持的数据类型 |
| 1005 | CLOSE_NO_STATUS | 无状态码 |
| 1006 | CLOSE_ABNORMAL | 异常关闭 |
| 1011 | INTERNAL_ERROR | 服务器内部错误 |
| 4000-4999 | 自定义错误 | 应用特定错误码 |

> **注意**：WebSocket连接可能受网络环境影响，实际应用中应实现重连机制和错误处理，确保通信可靠性。## 35. zip - 压缩与解压

zip模块提供文件和文件夹的压缩解压功能，支持密码保护和多种压缩算法，基于zip4j库实现。

### 快速压缩
#### 压缩文件夹
```javascript
// 基本压缩
$zip.zipDir("/sdcard/documents", "/sdcard/backup/documents.zip");

// 加密压缩
$zip.zipDir("/sdcard/photos", "/sdcard/backup/photos.zip", {
  password: "mypassword",
  encryptionMethod: "AES",
  compressionLevel: "ULTRA"
});
```

#### 压缩单个文件
```javascript
$zip.zipFile("/sdcard/report.pdf", "/sdcard/report.zip", {
  compressionMethod: "DEFLATE",
  compressionLevel: "MAXIMUM"
});
```

#### 压缩多个文件
```javascript
// 压缩指定文件列表
$zip.zipFiles([
  "/sdcard/file1.txt",
  "/sdcard/image.jpg",
  "/sdcard/data.csv"
], "/sdcard/files.zip", {
  includeRootFolder: false // 不创建根文件夹
});
```

### 快速解压
#### 基本解压
```javascript
// 解压到指定目录
$zip.unzip("/sdcard/backup.zip", "/sdcard/restore");

// 解压加密压缩包
$zip.unzip("/sdcard/encrypted.zip", "/sdcard/decrypt", {
  password: "mypassword"
});
```

### 高级操作（ZipFile对象）
#### 创建压缩包
```javascript
// 创建ZipFile实例
const zip = $zip.open("/sdcard/custom.zip");

// 设置密码
zip.setPassword("secure123");

// 添加文件
zip.addFile("/sdcard/text.txt", {
  fileNameInZip: "docs/note.txt" // 压缩包内路径
});

// 添加文件夹
zip.addFolder("/sdcard/images", {
  folderNameInZip: "pics" // 压缩包内文件夹名
});

// 完成压缩
zip.close();
```

#### 解压指定文件
```javascript
const zip = $zip.open("/sdcard/archive.zip");
zip.setPassword("password");

// 查看压缩包内容
const files = zip.getFileHeaders();
files.forEach(file => {
  log("压缩包内文件: " + file.fileName);
});

// 解压单个文件
zip.extractFile("docs/readme.txt", "/sdcard/temp", {
  newFileName: "readme_copy.txt" // 重命名
});

// 解压所有文件
zip.extractAll("/sdcard/extract", {
  overwrite: true // 覆盖已存在文件
});

zip.close();
```

### 压缩选项
| 参数 | 描述 | 可选值 |
|------|------|--------|
| `password` | 加密密码 | 字符串 |
| `encryptionMethod` | 加密方式 | "AES"/"ZIP_STANDARD" |
| `compressionMethod` | 压缩算法 | "DEFLATE"/"STORE" |
| `compressionLevel` | 压缩级别 | "FASTEST"/"FAST"/"NORMAL"/"MAXIMUM"/"ULTRA" |
| `includeRootFolder` | 是否包含根文件夹 | true/false |
| `fileNameInZip` | 压缩包内文件名 | 字符串路径 |

### 解压选项
| 参数 | 描述 | 可选值 |
|------|------|--------|
| `password` | 解压密码 | 字符串 |
| `overwrite` | 是否覆盖现有文件 | true/false |
| `newFileName` | 解压后重命名 | 字符串 |
| `charset` | 文件名编码 | "UTF-8"/"GBK"等 |

### 示例：备份与恢复
```javascript
// 备份函数
function backupData() {
  const timestamp = new Date().toISOString().replace(/[:.]/g, "-");
  const zipPath = `/sdcard/backups/data-${timestamp}.zip`;
  
  try {
    $zip.zipDir("/sdcard/data", zipPath, {
      password: "backup123",
      compressionLevel: "MAXIMUM"
    });
    toast("备份成功: " + zipPath);
  } catch (e) {
    toast("备份失败: " + e.message);
  }
}

// 恢复函数
function restoreData(zipPath) {
  try {
    $zip.unzip(zipPath, "/sdcard/restored", {
      password: "backup123",
      overwrite: true
    });
    toast("恢复成功");
  } catch (e) {
    toast("恢复失败: " + e.message);
  }
}

// 使用
backupData();
// restoreData("/sdcard/backups/data-xxx.zip");
```

> **注意**：处理大文件或文件夹时可能需要较长时间，建议在子线程中执行压缩解压操作，避免阻塞UI。## 三、进阶 和 Java 交互

Rhino引擎提供了JavaScript与Java无缝交互的能力，支持创建Java对象、调用Java方法、实现Java接口等高级功能，扩展了脚本的系统级能力。

### Java类访问基础
#### 创建Java对象
```javascript
// 创建Java字符串
const javaStr = new java.lang.String("Hello Java");
log(javaStr.length()); // 10

// 创建Android上下文对象
const context = context; // 全局上下文对象
log("应用包名: " + context.getPackageName());

// 创建集合对象
const arrayList = new java.util.ArrayList();
arrayList.add("item1");
arrayList.add("item2");
log("列表大小: " + arrayList.size()); // 2
```

#### 调用Java方法
```javascript
// 调用静态方法
const currentTime = java.lang.System.currentTimeMillis();
log("当前时间戳: " + currentTime);

// 调用实例方法
const math = java.lang.Math;
const random = math.random(); // 静态方法
const maxVal = math.max(10, 20); // 静态方法

// 方法链调用
const stringBuilder = new java.lang.StringBuilder();
stringBuilder.append("Hello")
             .append(" ")
             .append("World")
             .append("!");
log(stringBuilder.toString()); // "Hello World!"
```

### JavaBean属性访问
JavaBean风格的getter/setter方法可直接作为属性访问：

```javascript
// 假设有Java类:
// public class User {
//     private String name;
//     private int age;
//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }
//     public int getAge() { return age; }
//     public void setAge(int age) { this.age = age; }
// }

// 创建对象
const user = new com.example.User();

// 设置属性（调用setName()）
user.name = "张三";

// 获取属性（调用getName()）
log("姓名: " + user.name); // "张三"

// 混合使用属性和方法
user.setAge(25);
log("年龄: " + user.getAge()); // 25
```

### 导入Java类和包
使用`importClass`和`importPackage`简化类访问：

```javascript
// 导入单个类
importClass(java.util.HashMap);
const map = new HashMap();
map.put("key", "value");

// 导入包（不推荐，可能与JS对象冲突）
importPackage(java.util);
const list = new ArrayList(); // 无需写完整包名

// 推荐使用全限定名避免冲突
const set = new java.util.HashSet();
```

### 实现Java接口
使用`JavaAdapter`实现Java接口，实现回调和事件处理：

#### 简单接口实现
```javascript
// 实现Runnable接口
const runnable = new JavaAdapter(java.lang.Runnable, {
    run: function() {
        log("在Java线程中执行");
    }
});

// 在新线程中执行
const thread = new java.lang.Thread(runnable);
thread.start();
thread.join(); // 等待线程完成
```

#### Android事件监听
```javascript
// 实现View.OnClickListener接口
const onClickListener = new JavaAdapter(android.view.View.OnClickListener, {
    onClick: function(view) {
        toast("按钮被点击");
    }
});

// 给按钮设置监听器
ui.btn.setOnClickListener(onClickListener);
```

### 扩展Java类
继承Java类并覆盖方法：

```javascript
// 继承Android的Toast类
const CustomToast = JavaAdapter(android.widget.Toast, {
    constructor: function(context) {
        super(context);
        this.setDuration(android.widget.Toast.LENGTH_LONG);
    },
    
    // 覆盖show方法
    show: function() {
        this.setText("自定义Toast: " + this.getMessage());
        super.show();
    }
});

// 使用自定义Toast
const toast = new CustomToast(context);
toast.setMessage("Hello");
toast.show();
```

### 类型转换
JavaScript与Java类型自动转换规则：

| JavaScript类型 | Java类型 |
|----------------|----------|
| String | java.lang.String |
| Number | java.lang.Double/Long/Integer |
| Boolean | java.lang.Boolean |
| Array | java.util.List (部分操作支持) |
| Object | java.util.Map |
| Function | 实现单一方法的接口 |

#### 手动类型转换
```javascript
// JS数组转Java数组
const jsArray = [1, 2, 3];
const javaIntArray = java.lang.reflect.Array.newInstance(java.lang.Integer.TYPE, jsArray.length);
for (let i = 0; i < jsArray.length; i++) {
    javaIntArray[i] = jsArray[i];
}

// Java集合转JS数组
const javaList = java.util.Arrays.asList("a", "b", "c");
const jsArray = Java.from(javaList); // ["a", "b", "c"]
```

### 异常处理
Java异常可被JavaScript的try-catch捕获：

```javascript
try {
    // 可能抛出异常的Java调用
    const file = new java.io.File("/invalid/path");
    const fis = new java.io.FileInputStream(file);
} catch (e) {
    // 捕获Java异常
    log("Java异常: " + e.getMessage());
    log("异常类型: " + e.getClass().getName());
}
```

### 高级应用：调用Android系统API
```javascript
// 获取系统服务
const windowManager = context.getSystemService(android.content.Context.WINDOW_SERVICE);
const display = windowManager.getDefaultDisplay();

// 获取屏幕尺寸
const point = new android.graphics.Point();
display.getRealSize(point);
log("屏幕尺寸: " + point.x + "x" + point.y);

// 发送系统广播
const intent = new android.content.Intent(android.content.Intent.ACTION_SEND);
intent.setType("text/plain");
intent.putExtra(android.content.Intent.EXTRA_TEXT, "分享内容");
context.startActivity(android.content.Intent.createChooser(intent, "分享到"));
```

> **注意**：Java交互功能强大但也有风险，错误的类型转换或方法调用可能导致应用崩溃。建议在调用前查阅Android官方文档，了解方法参数和返回值类型。
