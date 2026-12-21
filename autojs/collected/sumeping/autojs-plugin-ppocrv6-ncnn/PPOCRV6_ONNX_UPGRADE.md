# PP-OCRv6 ONNX Runtime 升级说明

> ⚠️ 历史文档：当前仓库主线是 `PP-OCRv6 + ncnn/Vulkan`，包名为
> `org.autojs.plugin.ppocrv6`。本文记录的是早期 ONNX Runtime 迁移方案，
> 不代表当前构建链路。当前使用说明请以 `README.md` 为准。

本项目已从旧的 `PP-OCRv5 + ncnn + JNI` 运行路径迁移到官方 PaddleOCR Android SDK 的
`PP-OCRv6 + ONNX Runtime` 运行路径。

保留不变：

- AutoJS Pro 插件包名：`org.autojs.plugin.ppocrv5`
- JS 加载方式：`$plugins.load("org.autojs.plugin.ppocrv5")`
- JS API：`init/initDefault/detect/detectText/release`
- 二次启动稳定性策略：同配置复用模型，不热切换，不在 `release()` 中卸载进程级模型

## 模型文件放置位置

请从 PaddleOCR 官方 Android 部署文档下载 PP-OCRv6 ONNX 模型：

- 官方 Android 文档：<https://www.paddleocr.ai/latest/en/version3.x/inference_deployment/cross_platform/android_deployment.html>
- 官方仓库：<https://github.com/PaddlePaddle/PaddleOCR>

将模型放到以下目录：

```text
app/src/main/assets/models/ppocrv6_tiny/
├── det/
│   └── inference.onnx
└── rec/
    ├── inference.onnx
    └── inference.yml

app/src/main/assets/models/ppocrv6_small/
├── det/
│   └── inference.onnx
└── rec/
    ├── inference.onnx
    └── inference.yml
```

当前 JS 常量映射：

```javascript
ocr.MODEL_MOBILE = 0  // PP-OCRv6 tiny
ocr.MODEL_SERVER = 1  // PP-OCRv6 small
ocr.DEVICE_CPU = 0    // 当前唯一支持
```

`DEVICE_GPU` 和 `DEVICE_TURNIP` 在 ONNX Runtime 版本中暂未启用；传入非 CPU 会初始化失败，
避免误以为实际使用了 GPU。

## 当前 Gradle 变化

- 新增本地模块：`ppocr-sdk`
- 新增依赖：`onnxruntime-android:1.21.1`
- 新增依赖：`com.quickbirdstudios:opencv:4.5.3`
- app `minSdkVersion` 升到 `26`
- app `compileSdk/targetSdk` 升到 `35`
- app 不再编译旧 `app/src/main/jni` 下的 ncnn/CMake 代码

旧 ncnn 源码仍保留在 `app/src/main/jni`，便于回滚；但当前 Gradle 已不再编译 native CMake。
旧 PP-OCRv5 ncnn 模型已移到 `legacy/ppocrv5-ncnn-assets/`，不会再打包进 APK。

## 验证方式

安装模型文件后，在 AutoJS Pro 中继续使用：

```javascript
let ocr = $plugins.load("org.autojs.plugin.ppocrv5");
if (!ocr.init(ocr.MODEL_MOBILE, ocr.SIZE_480, ocr.DEVICE_CPU)) {
    throw new Error("OCR init failed");
}
let img = captureScreen();
let results = ocr.detect(img);
console.log(JSON.stringify(results));
img.recycle();
ocr.release();
```

如果模型缺失，logcat 会出现类似：

```text
PPOCRv6Onnx: Missing PP-OCRv6 model asset: models/ppocrv6_tiny/det/inference.onnx
```
