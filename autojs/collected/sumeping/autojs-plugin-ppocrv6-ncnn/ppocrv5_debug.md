# PPOCRv5 二次启动闪退调试记录

## 问题描述
AutoJs Pro 项目手动停止后 UI 未关闭，第二次启动时 OCR 触发闪退。重启 AutoJs Pro 后正常。

## 根本原因分析

### 问题链路
1. `JNI_OnLoad` 创建 GPU 实例（`g_gpu_instance_created=true`）
2. 第一次 `loadModel`（CPU模式）→ 成功，`g_ppocrv5` 有值
3. `game.js` exit 事件调用 `PPOCRv5Manager.release()` → Java `release()` → native `release()`，`g_ppocrv5=nullptr`，`mInitialized=false`
4. AutoJs Pro 每次脚本启动创建**新的插件实例**，新实例 `mInitialized=false`
5. 第二次 `init()` → 重新调用 `loadModel` → `delete g_ppocrv5`（有值）→ `new PPOCRv5` → `load_model` **崩溃**

### 崩溃原因
`ncnn::Net::load_model` 在 NCNN_VULKAN 编译版本中，第二次调用时尝试重建 Vulkan pipeline 缓存，导致 SIGSEGV。

## 已修改文件

### 1. `ppocrv5ncnn.cpp`（插件 native 层）
- 添加 `g_gpu_instance_created` 标志，防止重复销毁 GPU 实例
- CPU 模式不销毁 GPU 实例（`ncnn::Net::load_model` 内部仍访问 Vulkan 全局状态）
- **关键修复**：`loadModel` 中检查 `g_ppocrv5 != nullptr`，直接复用已加载模型
- 修复销毁顺序：先 `delete g_ppocrv5`，再 `destroy_gpu_instance`
- 添加详细调试日志

### 2. `PPOCRv5Plugin.java`（插件 Java 层）
- 恢复原始逻辑：`if (mInitialized) return true`（不强制 release）

### 3. `game.js`（项目 JS 层）
- `reset()` 只重置 JS 层状态（`ocr=null, isInitialized=false`），不调用 native release
- `release()` 只重置 JS 层状态，不调用 Java `release()`（避免触发重复 loadModel）

## 当前状态（调试中）

### 已解决
- `loadModel` 第二次调用崩溃 → 通过 `g_ppocrv5 != nullptr` 直接复用解决 ✅

### 当前问题：第二次 detectBitmap 卡死/崩溃

#### 最新日志（2026-04-27 14:31-14:32）
```
# 第一次运行 - 线程 5139 ✅
04-27 14:31:16.262  2096  5139 I PPOCRv5Plugin: JNI_OnLoad: PPOCRv5 Plugin
04-27 14:31:16.562  2096  5139 I PPOCRv5Plugin: loadModel: modelId=0, sizeId=0, cpuGpu=0
04-27 14:31:16.563  2096  5139 I PPOCRv5Plugin: loadModel: old instance deleted, g_gpu_instance_created=1
04-27 14:31:16.563  2096  5139 I PPOCRv5Plugin: loadModel: creating new PPOCRv5 instance
04-27 14:31:16.566  2096  5139 I PPOCRv5Plugin: loadModel: loading model files
04-27 14:31:17.532  2096  5139 I PPOCRv5Plugin: loadModel: Success
04-27 14:31:17.568  2096  5139 I PPOCRv5Plugin: detectBitmap: pixels locked, w=242 h=53 stride=968
04-27 14:31:17.573  2096  5139 I PPOCRv5Plugin: detectBitmap: cvtColor done    ← 旧代码日志
04-27 14:31:17.573  2096  5139 I PPOCRv5Plugin: detectBitmap: pixels unlocked
04-27 14:31:17.573  2096  5139 I PPOCRv5Plugin: detectBitmap: lock acquired
04-27 14:31:19.273  2096  5139 I PPOCRv5Plugin: detectBitmap: detect done, objects=1
04-27 14:31:19.279  2096  5139 I PPOCRv5Plugin: detectBitmap: Found 1 text regions

# 第二次运行 - 线程 5338 ❌（约63秒后）
04-27 14:32:20.982  2096  5338 I PPOCRv5Plugin: loadModel: reusing existing model instance  ← 复用成功 ✅
04-27 14:32:21.029  2096  5338 I PPOCRv5Plugin: detectBitmap: pixels locked, w=242 h=53 stride=968
# 之后无任何日志输出 → 卡死
```

#### ⚠️ 重要发现：APK 未更新！
日志顺序暴露了一个事实：**模拟器里跑的仍然是旧版 APK**。

证据：
- **旧版代码**的日志顺序：`pixels locked` → `cvtColor done` → `pixels unlocked` → `lock acquired`
- **新版代码**（当前源码第220-235行）的日志顺序应该是：
  `pixels locked` → `creating rgba Mat` → `pixel data copied` → `pixels unlocked` → `starting cvtColor` → `cvtColor done`
- 第一次运行的日志完全匹配**旧版**的顺序，没有出现任何新增日志

**结论**：深拷贝改进和密集日志都没有生效。必须重新编译并安装新 APK。

#### 卡死分析（基于旧版代码逻辑）

在旧版代码中，`detectBitmap` 的流程大致是：
```
1. lockPixels             → "pixels locked"     ✅ 打印了
2. cv::cvtColor(直接引用pixels) → "cvtColor done"  ← 第二次卡在这之前
3. unlockPixels           → "pixels unlocked"
4. MutexLockGuard(g_lock) → "lock acquired"
5. detect_and_recognize   → "detect done"
```

旧版代码中 `cv::Mat` 直接引用 Bitmap 的 pixel 指针（不拷贝），如果第二次调用时 Bitmap 底层内存已经被 GC 回收或 Java 端回收了：
- `lockPixels` 可能返回成功（JNI 层 lock 对已回收 Bitmap 可能不报错）
- 但 `pixels` 指针指向的内存已无效
- `cv::cvtColor` 读取无效内存 → **SIGSEGV 崩溃**
- 因为只过滤了 `PPOCRv5Plugin:V` tag，看不到 native crash 的 `DEBUG` 日志

### 确认方案

**首要步骤：确认是崩溃还是挂起**

用扩展 logcat 命令再次复现：
```cmd
adb.exe -s 127.0.0.1:16416 logcat PPOCRv5Plugin:V DEBUG:V AndroidRuntime:E *:S
```

**但更重要的是：先安装新版 APK！** 新代码的深拷贝已经解决了悬挂指针问题，不需要再在旧版上调试。

## 关键日志模式

### 正常（第一次）
```
JNI_OnLoad: PPOCRv5 Plugin
loadModel: modelId=0, sizeId=0, cpuGpu=0
loadModel: Success
detectBitmap: Found 1 text regions
```

### 复用成功（第二次 loadModel）
```
loadModel: reusing existing model instance  ← 复用成功
detectBitmap: ???  ← 当前旧 APK 卡死，需安装新 APK 验证
```

### 崩溃模式（修复前的 loadModel 崩溃）
```
loadModel: loading det model  ← 无后续日志，崩溃在此
```

## 调试命令

### 仅插件日志（当前使用）
```cmd
adb.exe -s 127.0.0.1:16416 logcat -s PPOCRv5Plugin:V
```

### ⚠️ 推荐：捕获崩溃信号（下次请用这个）
```cmd
adb.exe -s 127.0.0.1:16416 logcat PPOCRv5Plugin:V DEBUG:V AndroidRuntime:E *:S
```
这会同时捕获：
- `PPOCRv5Plugin` — 插件日志
- `DEBUG` — Native crash 的 tombstone 信息（SIGSEGV 等）
- `AndroidRuntime` — Java 层异常

## 文件路径
- 插件项目：`C:\Users\SHANG\Desktop\autojs-plugin-ppocrv5`
- 使用项目：`C:\Users\SHANG\Documents\insider_v1.1.5NewCode`
- 关键文件：
  - `app\src\main\jni\ppocrv5ncnn.cpp`
  - `app\src\main\jni\ppocrv5.cpp`
  - `app\src\main\java\org\autojs\plugin\ppocrv5\PPOCRv5Plugin.java`
  - `src\core\game.js`（使用项目）

## 下一步
1. ❌ ~~已增加像素数据深拷贝~~ → 代码已修改但 APK 未更新到模拟器
2. ❌ ~~已增加更密集的日志~~ → 同上
3. ⬜ **重新编译并安装新 APK 到模拟器**
4. ⬜ 使用扩展 logcat 命令验证：
   ```cmd
   adb.exe -s 127.0.0.1:16416 logcat PPOCRv5Plugin:V DEBUG:V AndroidRuntime:E *:S
   ```
5. ⬜ 验证新版 APK 第二次调用是否正常
