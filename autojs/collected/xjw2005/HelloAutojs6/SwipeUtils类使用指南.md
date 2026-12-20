# SwipeUtils 类使用指南

## 📖 基于 autojs_knowledge 文档重构

根据 `autojs_knowledge` 文档第35-47行的构造函数导出模式，将原来的函数重构为 `SwipeUtils` 类。

---

## 🎯 主要改进

### 原函数式代码
```javascript
function swipeUp() {
    // 硬编码参数
    x_start = device.width / 2;
    y_start = device.height * 0.8;
    // ...
}
```

### 新的类式代码
```javascript
class SwipeUtils {
    constructor(defaultDuration = 300, defaultRatio = 0.6) {
        this.defaultDuration = defaultDuration;
        this.defaultRatio = defaultRatio;
        this.screenWidth = device.width;
        this.screenHeight = device.height;
    }
    
    swipeUp(duration = null, ratio = null) {
        // 使用实例属性和参数
    }
}
```

---

## 🚀 使用方法

### 1️⃣ 基础使用

```javascript
// 导入类（根据 autojs_knowledge 文档第10行）
const SwipeUtils = require('swipe-utils.js');

// 创建实例
const swiper = new SwipeUtils();

// 使用滑动方法
swiper.swipeUp();
swiper.swipeDown();
swiper.swipeLeft();
swiper.swipeRight();
```

### 2️⃣ 自定义参数

```javascript
// 创建实例时设置默认参数
const swiper = new SwipeUtils(500, 0.8); // 500ms时长，80%距离

// 使用默认参数
swiper.swipeUp();

// 临时覆盖参数
swiper.swipeDown(200, 0.3); // 200ms，30%距离
```

### 3️⃣ 快速和缓慢滑动

```javascript
const swiper = new SwipeUtils();

// 快速滑动（150ms）
swiper.quickSwipeUp();
swiper.quickSwipeDown();

// 缓慢滑动（800ms）
swiper.slowSwipeUp();
swiper.slowSwipeDown();
```

### 4️⃣ 连续滑动

```javascript
const swiper = new SwipeUtils();

// 连续向上滑动5次，每次间隔1秒
swiper.swipeUpMultiple(5, 1000);

// 连续向下滑动3次，每次间隔0.5秒
swiper.swipeDownMultiple(3, 500);
```

---

## 📋 类方法完整列表

### 基础滑动方法

| 方法 | 参数 | 说明 |
|------|------|------|
| `swipeUp(duration, ratio)` | duration: 时长(ms)<br>ratio: 距离比例(0-1) | 向上滑动 |
| `swipeDown(duration, ratio)` | 同上 | 向下滑动 |
| `swipeLeft(duration, ratio)` | 同上 | 向左滑动 |
| `swipeRight(duration, ratio)` | 同上 | 向右滑动 |

### 快速滑动方法

| 方法 | 说明 |
|------|------|
| `quickSwipeUp()` | 快速向上（150ms） |
| `quickSwipeDown()` | 快速向下（150ms） |
| `quickSwipeLeft()` | 快速向左（150ms） |
| `quickSwipeRight()` | 快速向右（150ms） |

### 缓慢滑动方法

| 方法 | 说明 |
|------|------|
| `slowSwipeUp()` | 缓慢向上（800ms） |
| `slowSwipeDown()` | 缓慢向下（800ms） |

### 连续滑动方法

| 方法 | 参数 | 说明 |
|------|------|------|
| `swipeUpMultiple(times, interval)` | times: 次数<br>interval: 间隔(ms) | 连续向上滑动 |
| `swipeDownMultiple(times, interval)` | 同上 | 连续向下滑动 |

### 工具方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `getScreenInfo()` | Object | 获取屏幕信息 |
| `setDefaults(duration, ratio)` | void | 设置默认参数 |
| `testAllDirections()` | boolean | 测试所有方向 |

---

## 🎨 实际应用示例

### 示例1：快手极速版刷视频

```javascript
const SwipeUtils = require('swipe-utils.js');

function kuaishouSwipe() {
    auto.waitFor();
    const swiper = new SwipeUtils(300, 0.7); // 300ms，70%距离
    
    app.launchApp('快手极速版');
    sleep(3000);
    
    let btn = desc('去赚钱').findOne(3000);
    if (btn) {
        btn.click();
        sleep(2000);
        
        for (let i = 0; i < 10; i++) {
            console.log(`第 ${i + 1} 个视频`);
            sleep(5000); // 观看5秒
            swiper.swipeUp(); // 向上滑动
            sleep(1000);
        }
    }
}
```

### 示例2：浏览长页面

```javascript
const SwipeUtils = require('swipe-utils.js');

function browseLongPage() {
    const swiper = new SwipeUtils();
    
    // 快速浏览（连续向上滑动）
    swiper.swipeUpMultiple(10, 500);
    
    // 回到顶部（连续向下滑动）
    swiper.swipeDownMultiple(10, 300);
}
```

### 示例3：图片浏览

```javascript
const SwipeUtils = require('swipe-utils.js');

function browseImages() {
    const swiper = new SwipeUtils(200, 0.8);
    
    for (let i = 0; i < 5; i++) {
        console.log(`查看第 ${i + 1} 张图片`);
        sleep(2000);
        swiper.swipeLeft(); // 下一张
        sleep(1000);
    }
}
```

---

## 🔧 高级用法

### 1. 动态调整参数

```javascript
const swiper = new SwipeUtils();

// 根据屏幕大小调整参数
if (device.width > 1000) {
    swiper.setDefaults(400, 0.6); // 大屏幕
} else {
    swiper.setDefaults(300, 0.8); // 小屏幕
}
```

### 2. 错误处理

```javascript
const swiper = new SwipeUtils();

try {
    const success = swiper.swipeUp();
    if (!success) {
        console.log("滑动失败");
    }
} catch (e) {
    console.error("滑动出错:", e);
}
```

### 3. 性能优化

```javascript
// 创建多个不同用途的滑动器
const quickSwiper = new SwipeUtils(150, 0.8);  // 快速浏览
const normalSwiper = new SwipeUtils(300, 0.6); // 正常滑动
const slowSwiper = new SwipeUtils(600, 0.4);   // 精确操作
```

---

## 📊 类 vs 函数的优势

| 特性 | 原函数式 | 新类式 |
|------|----------|--------|
| **参数管理** | 硬编码 | 可配置默认值 |
| **状态保持** | 无状态 | 有状态（实例属性） |
| **代码复用** | 重复代码 | 封装复用 |
| **扩展性** | 难以扩展 | 易于扩展 |
| **测试性** | 难以测试 | 易于测试 |
| **维护性** | 分散管理 | 集中管理 |

---

## 🎯 使用建议

### ✅ 推荐用法

1. **创建实例时设置合适的默认参数**
   ```javascript
   const swiper = new SwipeUtils(300, 0.6);
   ```

2. **根据场景选择不同的滑动器**
   ```javascript
   const quickSwiper = new SwipeUtils(150, 0.8);  // 快速浏览
   const preciseSwiper = new SwipeUtils(500, 0.3); // 精确操作
   ```

3. **使用连续滑动方法处理批量操作**
   ```javascript
   swiper.swipeUpMultiple(10, 500);
   ```

### ⚠️ 注意事项

1. **记得启用无障碍服务**
   ```javascript
   auto.waitFor();
   ```

2. **合理设置滑动间隔**
   ```javascript
   swiper.swipeUp();
   sleep(1000); // 等待内容加载
   ```

3. **根据屏幕尺寸调整参数**
   ```javascript
   // 大屏幕可以滑动更远
   const ratio = device.width > 1000 ? 0.8 : 0.6;
   ```

---

## 📚 相关文件

- **modules/swipe-utils.js** - SwipeUtils 类源码
- **swipe-class-example.js** - 使用示例代码
- **autojs_knowledge** - 官方文档参考

---

## 🚀 快速开始

1. **导入类**
   ```javascript
   const SwipeUtils = require('swipe-utils.js');
   ```

2. **创建实例**
   ```javascript
   const swiper = new SwipeUtils();
   ```

3. **开始滑动**
   ```javascript
   swiper.swipeUp();
   ```

---

**更新时间**: 2025年10月  
**基于**: autojs_knowledge 文档  
**重构完成！** ✅
