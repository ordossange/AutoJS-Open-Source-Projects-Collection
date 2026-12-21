# Upgrade Guide

> ⚠️ Legacy note: this file was written for the old PP-OCRv5 branch and is kept
> only as historical migration material. The current project is PP-OCRv6 +
> ncnn/Vulkan. Use `README.md`, `app/build.gradle`, and
> `app/src/main/jni/CMakeLists.txt` as the source of truth for current versions.

This guide covers how to adapt the AutoJs Pro PPOCRv5 Plugin when upstream dependencies release new versions.

## Table of Contents

- [Current Versions](#current-versions)
- [1. Upgrade PP-OCR Model](#1-upgrade-pp-ocr-model)
- [2. Upgrade ncnn](#2-upgrade-ncnn)
- [3. Upgrade OpenCV-mobile](#3-upgrade-opencv-mobile)
- [4. Upgrade Android SDK / NDK / Gradle](#4-upgrade-android-sdk--ndk--gradle)
- [Checklist](#checklist)

---

## Current Versions

| Dependency | Version | Source |
|---|---|---|
| PP-OCR Model | v5 (mobile + server) | [PaddleOCR](https://github.com/PaddlePaddle/PaddleOCR) |
| ncnn | 20260113-android-vulkan | [ncnn releases](https://github.com/Tencent/ncnn/releases) |
| OpenCV-mobile | 2.4.13.7-android | [opencv-mobile releases](https://github.com/nicehash/opencv-mobile/releases) |
| Android Gradle Plugin | 8.7.3 | `build.gradle` |
| Gradle | 8.10.2 | `gradle-wrapper.properties` |
| NDK | 29.0.14206865 | `app/build.gradle` |
| compileSdk / targetSdk | 33 | `app/build.gradle` |
| AutoJs Plugin SDK | 0.2 (hyb1996) | `app/build.gradle` |

---

## 1. Upgrade PP-OCR Model

When PaddlePaddle releases a new OCR model version (e.g. PP-OCRv6):

### 1.1 Obtain ncnn Format Models

PP-OCR models are originally in PaddlePaddle format. You need ncnn-converted versions:

- Check [ncnn official examples](https://github.com/nihui/ncnn-android-ppocrv5) for pre-converted models
- Or manually convert: PaddlePaddle → ONNX → ncnn (using `paddle2onnx` + `onnx2ncnn`)

Each model version consists of 4 files per variant (mobile/server):

```
PP_OCRv5_mobile_det.ncnn.param   # Detection model parameters
PP_OCRv5_mobile_det.ncnn.bin     # Detection model weights
PP_OCRv5_mobile_rec.ncnn.param   # Recognition model parameters
PP_OCRv5_mobile_rec.ncnn.bin     # Recognition model weights
```

### 1.2 Replace Model Files

Place new model files into:

```
app/src/main/assets/
```

### 1.3 Update Model File Name Mapping

In `app/src/main/jni/ppocrv5ncnn.cpp` (line 130-136), the model file names are constructed from a prefix:

```cpp
const char* modeltypes[2] = {"mobile", "server"};
std::string det_parampath = std::string("PP_OCRv5_") + modeltypes[(int)modelId] + "_det.ncnn.param";
```

If the new model uses a different naming convention (e.g. `PP_OCRv6_`), update the prefix string accordingly.

### 1.4 Update Character Dictionary

If the new model has a different character set:

- Replace `app/src/main/jni/ppocrv5_dict.h` with the new dictionary
- Ensure the array is named `character_dict` and `character_dict_size` is defined

### 1.5 Verify Network Layer Names

In `app/src/main/jni/ppocrv5.cpp`, the input/output layer names are hardcoded:

```cpp
// Detection network (line 215-218)
ex.input("in0", in_pad);
ex.extract("out0", out);

// Recognition network (line 318-321)
ex.input("in0", in);
ex.extract("out0", out);
```

Open the new `.param` file and check the first and last layer names. If they differ from `in0`/`out0`, update these strings.

### 1.6 Verify Preprocessing Parameters

In `app/src/main/jni/ppocrv5.cpp`, check if the new model requires different preprocessing:

| Parameter | Location (line) | Current Value | Description |
|---|---|---|---|
| Det mean | 209 | `{0.485*255, 0.456*255, 0.406*255}` | ImageNet normalization |
| Det norm | 210 | `{1/0.229/255, 1/0.224/255, 1/0.225/255}` | ImageNet normalization |
| Det threshold | 227 | `0.3` | Binary threshold |
| Det box_thresh | 231 | `0.6` | Contour score filter |
| Det enlarge_ratio | 232 | `1.95` | Bounding box expansion |
| Det target_stride | 181 | `32` | Input alignment stride |
| Rec mean | 312 | `{127.5, 127.5, 127.5}` | Normalize to [-1, 1] |
| Rec norm | 313 | `{1/127.5, 1/127.5, 1/127.5}` | Normalize to [-1, 1] |
| Rec input height | 50 | `48` | Recognition crop height |

### 1.7 Verify CTC Decoding Logic

In `app/src/main/jni/ppocrv5.cpp` (line 323-354), the recognition output is decoded using CTC greedy decoding. If the new model changes the blank token index (currently `0`) or the character ID offset (currently `index - 1` at line 350), update accordingly.

---

## 2. Upgrade ncnn

When Tencent releases a new ncnn version:

### 2.1 Download Pre-built Libraries

From [ncnn releases](https://github.com/Tencent/ncnn/releases), download the `ncnn-YYYYMMDD-android-vulkan.zip` package.

### 2.2 Replace Library Directory

```
app/src/main/jni/ncnn-20260113-android-vulkan/    ← Delete this
app/src/main/jni/ncnn-XXXXXXXX-android-vulkan/    ← Extract new one here
```

### 2.3 Update CMakeLists.txt

In `app/src/main/jni/CMakeLists.txt` (line 8), update the directory name:

```cmake
# Before
set(ncnn_DIR ${CMAKE_SOURCE_DIR}/ncnn-20260113-android-vulkan/${ANDROID_ABI}/lib/cmake/ncnn)

# After
set(ncnn_DIR ${CMAKE_SOURCE_DIR}/ncnn-XXXXXXXX-android-vulkan/${ANDROID_ABI}/lib/cmake/ncnn)
```

### 2.4 Check API Compatibility

The following ncnn APIs are used in this project. Verify they remain unchanged:

| API | Used In |
|---|---|
| `ncnn::Net`, `ncnn::Extractor`, `ncnn::Mat` | `ppocrv5.cpp` |
| `ncnn::Mutex`, `ncnn::MutexLockGuard` | `ppocrv5ncnn.cpp` |
| `ncnn::create_gpu_instance()` / `ncnn::destroy_gpu_instance()` | `ppocrv5ncnn.cpp` (JNI_OnLoad/OnUnload) |
| `ncnn::Mat::from_pixels()` / `from_pixels_resize()` | `ppocrv5.cpp` |
| `ncnn::copy_make_border()` | `ppocrv5.cpp` |
| `ncnn::get_big_cpu_count()` | `ppocrv5.cpp` |
| `ncnn::create_gpu_instance("libvulkan_freedreno.so")` (Turnip) | `ppocrv5ncnn.cpp` |

### 2.5 Check Vulkan/GPU Changes

If the Turnip GPU driver loading mechanism changes, update `ppocrv5ncnn.cpp` line 149:

```cpp
ncnn::create_gpu_instance("libvulkan_freedreno.so");
```

---

## 3. Upgrade OpenCV-mobile

### 3.1 Download Pre-built Libraries

From [opencv-mobile releases](https://github.com/nicehash/opencv-mobile/releases), download the Android version.

### 3.2 Replace Library Directory

```
app/src/main/jni/opencv-mobile-2.4.13.7-android/    ← Delete this
app/src/main/jni/opencv-mobile-X.X.X-android/        ← Extract new one here
```

### 3.3 Update CMakeLists.txt

In `app/src/main/jni/CMakeLists.txt` (line 5), update the directory name:

```cmake
# Before
set(OpenCV_DIR ${CMAKE_SOURCE_DIR}/opencv-mobile-2.4.13.7-android/sdk/native/jni)

# After
set(OpenCV_DIR ${CMAKE_SOURCE_DIR}/opencv-mobile-X.X.X-android/sdk/native/jni)
```

### 3.4 Check API Compatibility

Only `core` and `imgproc` modules are used. The APIs involved are very stable:

- `cv::Mat`, `cv::RotatedRect`, `cv::Point`, `cv::Point2f`
- `cv::cvtColor`, `cv::resize`, `cv::threshold`
- `cv::findContours`, `cv::minAreaRect`, `cv::fillPoly`
- `cv::getAffineTransform`, `cv::warpAffine`
- `cv::boundingRect`, `cv::mean`

**Note**: If upgrading from OpenCV 2.x to 4.x, the `findContours` signature changes (OpenCV 4.x no longer requires the `hierarchy` output parameter as mandatory). Check for any breaking changes in function signatures.

---

## 4. Upgrade Android SDK / NDK / Gradle

### 4.1 Update NDK Version

In `app/build.gradle` (line 8):

```groovy
ndkVersion "29.0.14206865"    // ← Change to new NDK version
```

Ensure ncnn and OpenCV-mobile pre-built libraries are compatible with the new NDK.

### 4.2 Update compileSdk / targetSdk

In `app/build.gradle` (line 7, 13):

```groovy
compileSdk 33       // ← Update as needed
targetSdkVersion 33 // ← Update as needed
```

### 4.3 Update Gradle Wrapper

In `gradle/wrapper/gradle-wrapper.properties`, update `distributionUrl` to the new Gradle version.

### 4.4 Update Android Gradle Plugin

In root `build.gradle` (line 2):

```groovy
id 'com.android.application' version '8.7.3' apply false    // ← Update version
```

Check the [AGP-Gradle compatibility matrix](https://developer.android.com/build/releases/gradle-plugin#updating-gradle) to ensure the AGP version matches the Gradle version.

### 4.5 Add New ABI Support

If you need to support additional architectures (e.g. `x86_64` for emulators):

1. Update `app/build.gradle` (line 24):
   ```groovy
   abiFilters 'armeabi-v7a', 'arm64-v8a'    // ← Add new ABIs
   ```

2. Ensure both ncnn and OpenCV-mobile have pre-built libraries for the target ABI.

---

## Checklist

Use this checklist before building after any upgrade:

### Model Upgrade

- [ ] New `.param` and `.bin` files placed in `app/src/main/assets/`
- [ ] File name prefix updated in `ppocrv5ncnn.cpp` if changed
- [ ] Character dictionary `ppocrv5_dict.h` replaced if character set changed
- [ ] Network layer names (`in0`/`out0`) verified in new `.param` files
- [ ] Preprocessing parameters (mean, norm, thresholds) verified
- [ ] Recognition input height (48px) verified
- [ ] CTC decoding blank token index verified

### ncnn Upgrade

- [ ] New ncnn directory extracted to `app/src/main/jni/`
- [ ] `CMakeLists.txt` path updated to new directory name
- [ ] API compatibility verified (Net, Extractor, Mat, Mutex, GPU instance)
- [ ] Vulkan/Turnip GPU initialization verified

### OpenCV-mobile Upgrade

- [ ] New OpenCV-mobile directory extracted to `app/src/main/jni/`
- [ ] `CMakeLists.txt` path updated to new directory name
- [ ] API compatibility verified (especially `findContours` if crossing major versions)

### Android Toolchain Upgrade

- [ ] NDK version updated in `app/build.gradle`
- [ ] compileSdk / targetSdk updated in `app/build.gradle`
- [ ] Gradle wrapper version updated in `gradle-wrapper.properties`
- [ ] AGP version updated in root `build.gradle`
- [ ] AGP-Gradle compatibility confirmed
- [ ] ABI filters match available pre-built native libraries

### Post-Upgrade Verification

- [ ] `gradlew.bat assembleDebug` builds successfully
- [ ] Plugin installs on target device
- [ ] `initDefault()` returns `true`
- [ ] `detect()` returns valid JSON with recognized text
- [ ] GPU mode works (if applicable)
- [ ] No crashes in logcat (`adb logcat -s PPOCRv5Plugin`)

### Documentation

- [ ] `CLAUDE.md` updated with new dependency versions
- [ ] `README.md` updated if API changes
