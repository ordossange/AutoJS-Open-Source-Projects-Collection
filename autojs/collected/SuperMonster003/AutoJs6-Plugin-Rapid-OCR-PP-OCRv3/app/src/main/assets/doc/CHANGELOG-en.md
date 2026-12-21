******

### Release History

******

# v1.0.7

###### 2026/12/04

* `Improvement` Rewrote the instructions shown in Plugin Center in three parts: getting started, using it in scripts and requirements
* `Improvement` Updated the links to autojs6.com to their GitHub addresses (the domain expires in March 2027)

# v1.0.6

###### 2026/10/10

* `Fix` APK assets included an empty model deployment marker file
* `Fix` Native failures during model loading or inference aborted the plugin process; they are now reported to the host as errors
* `Improvement` Plugin Center icons use the sizes, positions, light and dark artwork, and circular backgrounds adjusted in Icon Studio, retaining reproducible sources and parameters
* `Improvement` Android App info icons share Icon Studio artwork and light/dark backgrounds while preserving transparent Plugin Center artwork and existing launcher choices
* `Improvement` The package manifest declares the supported ABIs (`org.autojs.plugin.contract.SUPPORTED_ABIS`) for the AutoJs6 host and the official plugin index, using shared build plugins 1.9.0
* `Improvement` OpenCV is linked statically and privately with only the JNI methods exported; the APK no longer ships libopencv_java4.so, is smaller, and packaged apps can use it alongside another OpenCV version
* `Dependency` Replace the OpenCV 4.8.0 shared runtime with the static libraries of the OpenCV Android SDK 4.8.0

# v1.0.5

###### 2026/09/19

* `Fix` SDK XML v4 parsing warnings with AGP 9.1 and APK native alignment checks incorrectly triggered by JVM unit-test assembly tasks, using shared build plugins 1.8.3
* `Improvement` Raise compileSdk and targetSdk to 37 (Android 17); the plugin's behavior does not depend on the new target

# v1.0.4

###### 2026/09/13

* `Fix` JNI local references accumulated when converting many text blocks, potentially overflowing the reference table on Android 7.x _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `Fix` Native buffers and temporary JNI references retained during initialization string conversion, and incorrect handling of empty strings _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `Fix` Plugin center version and ABI information matches the installed plugin APK
* `Fix` Encoded image input is limited to 64 MiB and supports file descriptors and pipes
* `Fix` Version dates use a consistent English format
* `Improvement` Validate release APK versions, signing and the complete variant set before creating download artifacts
* `Improvement` Images may contain at most 16777216 pixels; raw image buffers are limited to 64 MiB
* `Improvement` Extend native ABI packaging and plugin metadata to arm64-v8a, armeabi-v7a, x86 and x86_64, with matching universal and per-ABI APKs

# v1.0.3

###### 2026/09/12

* `Fix` Incorrect recognized text after plugin service recreation or repeated engine initialization caused by appending the OCR dictionary again
* `Fix` Old ONNX sessions retained during reinitialization and races between initialization and recognition in the same process

# v1.0.2

###### 2026/09/12

* `Fix` Fixed the missing `libc++_shared.so` in the packaged native libraries: CMake now uses the `c++_shared` STL explicitly so AGP bundles the NDK r28.2 libc++ for all 4 ABIs, and the OCR engine loads again on 16 KB page size devices
* `Fix` The `clean` task failed when the Rapid OCR native dependency cleanup flag was not initialized
* `Improvement` Synced the OpenCV 4.8.0 native library to the NDK r28c (Clang 19.0.1) rebuild (donor: AutoJs6-Plugin-OpenCV); `libopencv_java4.so` for all 4 ABIs keeps 16 KB `PT_LOAD` alignment and ships with a provenance manifest

# v1.0.1

###### 2026/09/11

* `Fix` A crash when Paddle OCR and Rapid OCR are used sequentially in the same packaged app
* `Improvement` Rebuilt the RapidOcr native library with NDK r28.2 and explicit 16 KB page link flags; 64-bit RapidOcr and ONNX Runtime libraries use 16 KB `PT_LOAD` alignment
* `Improvement` Build verification of 16 KB page alignment for 64-bit native libraries, including manifest contract checks and JSON reports
* `Dependency` Upgraded ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) version 1.14.0 -> 1.21.1
* `Dependency` Upgraded OpenCV version from 4.5.3 -> 4.8.0

# v1.0.0

###### 2026/09/01

* `Feature` Rapid OCR (PP-OCRv3 Mobile) plugin service, with plugin ID `rapid-ocr-pp-ocrv3`, engine `rapid-ocr`, and variant `pp-ocrv3`
* `Feature` Support discovering and invoking the plugin through the shared OCR AIDL action `org.autojs.plugin.PADDLE_OCR`
* `Feature` Support `ocr.rapid.recognizeText(image)` text recognition and `ocr.rapid.detect(image)` text detection for screenshots, local image files, and raw ARGB_8888 image input
* `Feature` Text detection results include recognized text, confidence scores, and bounding boxes
* `Feature` Bundle PP-OCRv3 Mobile ONNX CPU models from RapidOcrOnnx 1.2.2 and run them with ONNX Runtime 1.14.0 and OpenCV Mobile 4.5.3
* `Feature` Multilingual resources for plugin information, instructions, README, and CHANGELOG: Spanish/French/Russian/Arabic/Japanese/Korean/English/Simplified Chinese/Hong Kong Traditional Chinese/Taiwan Traditional Chinese
* `Improvement` Support ABI-specific APK builds, including `arm64-v8a`/`armeabi-v7a`/`x86_64` and a `universal` package
* `Improvement` Report supported ABI variants in plugin runtime information
* `Improvement` Release APK filenames include project name, version number, and ABI variant
* `Improvement` Provide an additional task that copies release APKs to a separate directory and appends a CRC32 digest to each filename
* `Improvement` Standardize the README layout and Gradle platform version management
