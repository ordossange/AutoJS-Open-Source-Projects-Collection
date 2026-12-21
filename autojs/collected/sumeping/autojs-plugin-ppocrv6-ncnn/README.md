# AutoJS Pro PP-OCRv6 ncnn Vulkan Plugin

这是一个 AutoJS Pro 插件项目，提供 PP-OCRv6 + ncnn/Vulkan OCR 能力。

当前 APK 包名为：

```text
org.autojs.plugin.ppocrv6
```

> 说明：项目目录名保留 `ppocrv6-ncnn`，native 库名为 `ppocrv6ncnn`；
> 但为了兼容现有 AutoJS 插件缓存/加载路径，最终插件包名使用 `org.autojs.plugin.ppocrv6`。

## 当前状态

工程、JNI、AutoJS API、ncnn Vulkan 初始化路径以及 tiny/small ncnn 模型文件已放入仓库：

```text
app/src/main/assets/models/ppocrv6_tiny/det/inference.ncnn.param
app/src/main/assets/models/ppocrv6_tiny/det/inference.ncnn.bin
app/src/main/assets/models/ppocrv6_tiny/rec/inference.ncnn.param
app/src/main/assets/models/ppocrv6_tiny/rec/inference.ncnn.bin

app/src/main/assets/models/ppocrv6_small/det/inference.ncnn.param
app/src/main/assets/models/ppocrv6_small/det/inference.ncnn.bin
app/src/main/assets/models/ppocrv6_small/rec/inference.ncnn.param
app/src/main/assets/models/ppocrv6_small/rec/inference.ncnn.bin
```

> 注意：本项目不再打包 ONNX 模型。ncnn 后端需要 `.param` + `.bin`。

## 依赖版本

| 依赖 | 当前版本 |
|---|---|
| Android Gradle Plugin | 8.7.3 |
| Gradle | 8.10.2 |
| compileSdk / targetSdk | 35 |
| minSdk | 26 |
| NDK | 27.0.12077973 |
| ncnn | 20260113 Android Vulkan |
| OpenCV-mobile | 2.4.13.7 Android |
| AutoJS Plugin SDK | `com.github.hyb1996:Auto.js-Plugin-SDK:0.2` |
| ABI | `arm64-v8a` |

## 构建

PowerShell 下执行：

```powershell
cd C:\Users\SHANG\Desktop\autojs-plugin-ppocrv6-ncnn
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat :app:assembleRelease
```

输出：

```text
app/build/outputs/apk/release/app-release.apk
```

## 从 GitHub 克隆后构建

新电脑或其他用户从 GitHub 下载本项目后，可以按下面流程构建。

### 1. 克隆仓库

```powershell
git clone https://github.com/你的用户名/autojs-plugin-ppocrv6-ncnn.git
cd autojs-plugin-ppocrv6-ncnn
```

如果是直接下载 ZIP，解压后进入项目根目录即可。

### 2. 安装本机环境

需要准备：

- Android Studio bundled JBR / Java 17
- Android SDK `compileSdk 35`
- Android NDK `27.0.12077973`
- Gradle Wrapper 会自动下载 Gradle `8.10.2`
- 网络可访问 `google()`、`mavenCentral()`、`jitpack.io`

当前项目只构建：

```text
arm64-v8a
```

### 3. 配置 Android SDK 路径

`local.properties` 不会提交到 Git，需要在本机生成。

如果用 Android Studio 打开项目，通常会自动生成。也可以手动创建：

```properties
sdk.dir=C\:\\Users\\你的用户名\\AppData\\Local\\Android\\Sdk
```

注意 Windows 路径里的 `\` 需要转义成 `\\`。

### 4. 构建 Debug APK

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat :app:assembleDebug
```

输出：

```text
app/build/outputs/apk/debug/app-debug.apk
```

### 5. 构建 Release APK

```powershell
.\gradlew.bat :app:assembleRelease
```

输出：

```text
app/build/outputs/apk/release/app-release.apk
```

当前 `release` 使用本机 debug keystore 签名：

```text
%USERPROFILE%\.android\debug.keystore
```

如果新电脑没有该文件，可以先执行一次 Debug 构建，或用 Android Studio/SDK 自动生成。
正式发布时请改成自己的 release keystore，不要提交私钥到 Git。

### 6. 克隆后必须存在的关键文件

如果这些文件没有上传到 GitHub，克隆后会无法正常构建或运行 OCR：

```text
app/src/main/assets/models/
app/src/main/jni/ncnn-20260113-android-vulkan/arm64-v8a/
app/src/main/jni/opencv-mobile-2.4.13.7-android/
app/src/main/jni/ppocrv6ncnn.cpp
app/src/main/jni/ppocrv6ncnn_core.cpp
```

本仓库的 `.gitignore` 已排除构建缓存和 APK，但不会排除当前 arm64-v8a 需要的模型与 native 依赖。

## AutoJS 使用

```js
const ocr = $plugins.load("org.autojs.plugin.ppocrv6");

ocr.initDefault();       // CPU
ocr.initGpuDefault();    // ncnn Vulkan GPU
ocr.init(ocr.MODEL_TINY, ocr.SIZE_480, ocr.DEVICE_GPU);

let img = images.captureScreen();
let text = ocr.detectText(img, "\n");
console.log(text);
img.recycle();
```

## 设备参数

```js
ocr.DEVICE_CPU     // 0
ocr.DEVICE_GPU     // 1，ncnn Vulkan
ocr.DEVICE_VULKAN  // 1，同上
ocr.DEVICE_TURNIP  // 2，尝试 libvulkan_freedreno.so
```

## 日志

```bat
adb -s 127.0.0.1:16384 logcat -d -v time -s PPOCRv6Ncnn:I PPOCRv6Ncnn:E PPOCRv6NcnnPlugin:I PPOCRv6NcnnPlugin:E *:S
```

如果模型没有放好，会看到 `Failed to load model, ret=-1/-2/-3/-4`。

## 重要说明

ncnn Vulkan 可行，但关键风险在 PP-OCRv6 ONNX → ncnn 转换：

1. `.param/.bin` 必须转换成功。
2. 输入/输出层名要和 native 代码一致，目前代码默认使用：
   - det input: `in0`
   - det output: `out0`
   - rec input: `in0`
   - rec output: `out0`
3. 如果转换后的 param 层名不同，需要修改：
   - `app/src/main/jni/ppocrv6ncnn_core.cpp`

建议先只转换 tiny 模型，跑通后再测试 small。

## 上传 Git 前注意

仓库已配置 `.gitignore`，会排除本机 Gradle 缓存、Python 虚拟环境、构建产物、APK、签名文件和 `local.properties`。

不要提交：

- `.gradle/`
- `.gradle-home/`
- `.venv/`
- `app/build/`
- `tools/`
- `local.properties`
- 私钥、keystore、发布签名文件
