******

### 发行历史

******

# v1.0.7

###### 2026/12/04

* `优化` 插件中心中的使用说明重新编写, 分为开始使用, 在脚本中使用与运行要求三部分
* `优化` 指向 autojs6.com 的链接改为 GitHub 上的地址 (该域名将于 2027 年 3 月到期)

# v1.0.6

###### 2026/10/10

* `修复` 安装包 assets 中多出 0 字节模型部署标记文件的问题
* `修复` 模型加载或推理出现原生异常时插件进程直接崩溃的问题, 现改为向宿主返回错误
* `优化` 插件中心图标采用统一工作台调整后的尺寸, 位置, 亮暗图稿与圆形底色, 保留可重建原稿和参数
* `优化` Android 系统应用信息图标与图标工作台共用图稿和亮暗底色, 保留插件中心透明图稿及现有启动器选项
* `优化` 安装包清单声明插件支持的 ABI (`org.autojs.plugin.contract.SUPPORTED_ABIS`), 供 AutoJs6 宿主与官方插件索引读取 (共享构建插件 1.9.0)
* `优化` OpenCV 改为私有静态链接, 只导出 JNI 方法, APK 不再携带 libopencv_java4.so 且体积更小, 打包应用中可与其他版本的 OpenCV 同时使用
* `依赖` 替换 OpenCV 共享运行库 版本 4.8.0 为 OpenCV Android SDK 静态库 版本 4.8.0

# v1.0.5

###### 2026/09/19

* `修复` AGP 9.1 构建时的 SDK XML v4 解析警告, 以及 JVM 单元测试误触发 APK 原生库对齐检查的问题 (共享构建插件 1.8.3)
* `优化` compileSdk/targetSdk 升级至 37 (Android 17)

# v1.0.4

###### 2026/09/13

* `修复` 识别结果包含大量文本块时, JNI 局部引用持续累积, 可能导致 Android 7.x 引用表溢出的问题 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `修复` 初始化字符串转换遗留原生缓冲区和 JNI 临时引用, 以及空字符串处理异常的问题 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `修复` 插件中心显示的版本及 ABI 信息与实际安装包不一致的问题
* `修复` 编码图像的文件描述符及管道输入兼容性问题 (文件大小上限为 64 MiB)
* `修复` 版本日期受构建环境语言影响, 未统一使用英文格式的问题
* `优化` 发布前校验 APK 版本, 签名及变体完整性
* `优化` 图像最多包含 16777216 个像素, 原始图像缓冲区上限为 64 MiB
* `优化` 原生库支持 arm64-v8a/armeabi-v7a/x86/x86_64, 并提供通用及各 ABI 独立安装包

# v1.0.3

###### 2026/09/12

* `修复` 插件服务重建或重复初始化引擎时, 字典重复追加导致识别文字偏移的问题
* `修复` 重新初始化时遗留旧 ONNX Session 的问题, 并串行处理同一进程内的初始化与识别以避免状态竞争

# v1.0.2

###### 2026/09/12

* `修复` 原生库缺少 libc++_shared.so 而无法加载的问题, 四种 ABI 均随包提供所需运行库
* `修复` 原生依赖清理开关未初始化时 clean 任务执行失败的问题
* `优化` OpenCV 4.8.0 原生库改用 NDK r28c (Clang 19.0.1) 构建, 4 个 ABI 均支持 16 KB 内存页并附带构建来源清单 (来源: AutoJs6-Plugin-OpenCV)

# v1.0.1

###### 2026/09/11

* `修复` 在同一个打包应用中依次使用 Paddle OCR 和 Rapid OCR 时可能崩溃的问题
* `优化` RapidOcr 原生库改用 NDK r28.2 构建并显式指定 16 KB 内存页链接参数, 64 位 RapidOcr 与 ONNX Runtime 原生库均按 16 KB 内存页对齐
* `优化` 构建阶段校验 64 位原生库的 16 KB 内存页对齐及 Manifest 配置, 并输出校验报告
* `依赖` 升级 ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) 版本 1.14.0 -> 1.21.1
* `依赖` 升级 OpenCV 版本 4.5.3 -> 4.8.0

# v1.0.0

###### 2026/09/01

* `新增` Rapid OCR (PP-OCRv3 Mobile) 插件服务, 插件 ID 为 `rapid-ocr-pp-ocrv3`, 引擎为 `rapid-ocr`, 变体为 `pp-ocrv3`
* `新增` 支持通过共享 OCR 接口发现及调用插件 (org.autojs.plugin.PADDLE_OCR)
* `新增` 支持 `ocr.rapid.recognizeText(image)` 文本识别和 `ocr.rapid.detect(image)` 文本检测, 覆盖截图, 本地图像文件和原始 ARGB_8888 图像输入
* `新增` 文本检测结果包含识别文本, 置信度和边界框信息
* `新增` 内置来自 RapidOcrOnnx 1.2.2 的 PP-OCRv3 Mobile ONNX CPU 模型, 基于 ONNX Runtime 1.14.0 和 OpenCV Mobile 4.5.3 运行
* `新增` 插件信息, 使用说明, README 及 CHANGELOG 支持 10 种语言 (西班牙语/法语/俄语/阿拉伯语/日语/韩语/英语/简体中文/香港繁体/台湾繁体)
* `优化` 支持按 ABI 构建 APK, 包括 `arm64-v8a`/`armeabi-v7a`/x86_64 以及 universal 通用包
* `优化` 插件运行时信息上报支持的 ABI 列表, 便于宿主识别可用变体
* `优化` 发布 APK 文件名包含项目名, 版本号和 ABI 变体
* `优化` 提供附加任务, 将发布 APK 复制到独立目录并为文件名追加 CRC32 摘要
* `优化` 统一 README 版式与 Gradle 平台版本管理方式
