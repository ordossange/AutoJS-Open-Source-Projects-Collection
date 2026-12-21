# AutoJS Pro PP-OCRv6 ncnn Plugin

## Project Overview

AutoJS Pro plugin for PP-OCRv6 text recognition based on Tencent ncnn framework with optional Vulkan GPU backend.

## Architecture

- **Package**: `org.autojs.plugin.ppocrv6`
- **Plugin Entry**: `PPOCRv6Plugin.java` / `PPOCRv6NcnnPlugin.java`
- **Registry**: `PPOCRv6PluginRegistry.java`
- **JNI Wrapper**: `PPOCRv6Ncnn.java`
- **Native Code**: `ppocrv6ncnn.cpp`, `ppocrv6ncnn_core.cpp`
- **JS Glue**: `assets/plugin-ppocrv6/index.js`

## Build Requirements

1. Android Studio bundled JBR / Java 17
2. Android SDK compileSdk 35
3. NDK 27.0.12077973
4. Gradle 8.10.2
5. ncnn-20260113-android-vulkan
6. opencv-mobile-2.4.13.7-android

## Build Commands

```bash
# Debug build
gradlew.bat :app:assembleDebug

# Release build
gradlew.bat :app:assembleRelease
```

## Key APIs

| Method | Description |
|--------|-------------|
| `init(modelType, targetSize, cpuGpu)` | Initialize OCR with custom config |
| `initDefault()` | Initialize with tiny/480/CPU |
| `initGpuDefault()` | Initialize with tiny/480/Vulkan GPU |
| `initAuto(modelType, targetSize)` | Try Vulkan GPU then CPU fallback |
| `detect(image)` | Detect text, returns JSON array |
| `detectText(image, separator)` | Detect and return plain text |
| `reset()` | Explicitly unload current native model |
| `release()` | Release resources |

## Dependencies

- AutoJs Plugin SDK: `com.github.hyb1996:Auto.js-Plugin-SDK:0.2`
- Android Support v4: 24.0.0
- ncnn: 20260113 (Vulkan version)
- OpenCV-mobile: 2.4.13.7
