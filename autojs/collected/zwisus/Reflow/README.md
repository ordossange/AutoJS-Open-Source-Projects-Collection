# Reflow 1.0.1 · 原生 Android 版

这是 AutoJS6 单文件脚本 `Reflow.js` 的独立原生重写：**Kotlin + Jetpack Compose**，不依赖 AutoJS6、JavaScript 引擎或无障碍服务。应用包名 `com.reflow.reader`，版本 `1.0.1`，`minSdk 26`（Android 8.0+），`compileSdk/targetSdk 35`。

![Reflow 界面总览](docs/screenshots/overview.png)

## 1.0.1 更新

- **提示条不再遮住正文**：移除全部悬浮 Snackbar（包括底部 `SnackbarHost`），改成占布局空间的顶部内联提示条。提示出现时由布局腾出高度，消失时收回；薄荷绿用于普通消息，淡珊瑚红用于错误消息，不再使用黑底气泡。普通提示自动收起，带「撤销 / 编辑规则」的消息保留手动关闭按钮；错误提示可直接点「编辑规则」打开对应规则。
- **语速真正可调**：部分 OEM 语音引擎（实测 `com.xiaomi.mibrain.speech`）对 Android `setSpeechRate` 的响应幅度很小，并忽略每次请求 Bundle 里的 `rate`。现在由系统 TTS 逐段离线合成到应用缓存，再交给 `MediaPlayer` 的 `PlaybackParams` 按所选倍率播放；朗读中切换语速会实时生效，不会从当前段开头重新读。

## 功能与升级

| 能力 | 原 AutoJS6 脚本 | 原生 Android 版 |
| --- | --- | --- |
| 运行方式 | 安装 AutoJS6 后运行脚本 | 独立 APK，安装即用 |
| 界面 | 单页脚本 UI、浅色 | 暖纸色 + 松绿色的编辑阅读主题；深色模式；横屏双栏；字体缩放适配 |
| 文本处理 | 正则/普通双模式、单步撤销 | 同样的双模式与 JavaScript 风格引用写法；多步撤销/重做；后台线程执行；顶部内联提示条不遮挡正文 |
| 规则管理 | 切换/新建/更新/删除 | 规则卡片库；新建/编辑/删除确认；规则语法校验；切换即生效 |
| 默认示例 | 注释清理与章节提取合在一条规则里 | 拆成「章节标题整理」「清理 HTML 注释」两条清晰示例，另保留「多词组批量替换」 |
| 朗读 | 系统 TTS、智能分段、暂停/继续/停止 | 保留 100/350/400 字分段逻辑；系统 TTS 逐段合成 + `MediaPlayer` 播放，语速真实可调；播放完成、重播、音频焦点、前台服务与通知栏控制；离开应用仍可继续 |
| 悬浮条 | AutoJS floaty 窗口 | 原生 `TYPE_APPLICATION_OVERLAY` 悬浮条；拖动、左右磁吸、位置记忆、点按返回 |
| 草稿 | 进程退出即丢失 | 自动保存草稿、规则、当前方案、语速和悬浮条位置 |
| 导入文本 | 粘贴 | 保留粘贴，并新增系统「分享」到 Reflow |

### 文本规则

- 正则模式默认全局、忽略大小写、多行（对应原版的 `gim`）。可直接粘贴 `/表达式/flags`；支持 `i`、`m`、`s` 标志。
- 替换内容兼容原脚本的 JavaScript 替换记号：`$1`–`$99`、`$&`、``$` ``、`$'`、`$$`、`$<name>`。
- 文本里的 `\n`、`\t` 会转换；普通模式一行查找对应一行替换，替换行不足时沿用最后一行，留空即删除。
- 默认示例：`^第(\d+)章[ \t]*` → `【 第 $1 节 】`；清理注释示例：`<!--[\s\S]*?-->\n*` → 空。若要还原原脚本的合并示例，新建一条规则即可。
- 规则在新建/编辑保存时会校验名称、重名和正则语法。执行时若文本被修改，会放弃过期结果而不是覆盖新内容。

### 朗读服务

- `ReaderService` 是 `mediaPlayback` 类型前台服务；通知栏提供暂停/继续/停止，锁屏可见。
- `ReaderEngine` 统一管理 `TextToSpeech` 合成、`MediaPlayer` 播放、朗读分段、语速、音频焦点和通知状态。每段调用 `synthesizeToFile` 生成临时缓存音频，随后用 `PlaybackParams` 按所选倍速播放，并预合成下一段以减少段间等待；停止或播放完成后清理缓存。离开应用或锁屏时由前台服务继续保持；在应用内播放时屏幕保持常亮。
- 语速档位为 0.8× / 1.0× / 1.2× / 1.5×（内部允许 0.6–2.0）。在「朗读与后台」中切换会实时作用于当前播放，不重读当前段；暂停后切换则在继续时生效。逐段合成后自行控制播放速度，不依赖 OEM 引擎对 `setSpeechRate` 的实现，仍然不联网、不引入第三方 SDK。
- 首次点按播放时会请求通知权限（Android 13+）。拒绝也不影响播放，只是通知栏控制不可见。
- 语音由系统 TTS 引擎提供；可在「朗读与后台 → 语音设置」打开系统页面更换引擎/安装中文语音包。本机实测引擎为 `com.xiaomi.mibrain.speech`。
- **Android 11+ 必须在 Manifest 的 `<queries>` 中声明 `android.intent.action.TTS_SERVICE`**，否则系统会以 `AppsFilter BLOCKED` 拒绝绑定 TTS 引擎，表现为 `TextToSpeech` 初始化返回 `-1`。本项目已声明并实测。

### 悬浮条

- 在「朗读与后台」打开开关，按系统提示授予「显示在其他应用的上层」。
- 离开 Reflow 后显示在屏幕边缘；上下拖动后松手会吸附到最近的左右边缘并记忆位置；点按可把 Reflow 带回前台。
- `FloatingBallService` 只在后台显示时处于 `specialUse` 前台状态；回到应用后立即移除悬浮条和它的通知。

### 其他细节

- 支持从任意应用分享 `text/plain` 文本到 Reflow（写入后可通过「撤销」恢复原草稿）。
- 大屏横屏自动使用左右双栏：左侧编辑、右侧规则/朗读/小贴士；窄屏为单列。
- 打开键盘时收起多余装饰，只聚焦编辑区；「全屏专注编辑」隐藏头部与播放器。
- 所有数据（草稿、规则、偏好、悬浮条位置）只存在本机 `SharedPreferences`；`allowBackup=false` 并显式排除备份/设备迁移。
- 无网络权限，无统计分析，无第三方 SDK。
- `ui/Notice.kt` 的 `NoticeSlot` / `NoticeBar` 是唯一的状态提示 UI：占位的 `AnimatedContent` 插入页面布局，出现时顺次下移规则条/编辑卡片/规则列表，不覆盖文字或按钮。普通消息 4 秒、带操作的消息 6.5 秒自动收起；带「编辑规则」的错误提示保留到用户关闭或点按修复。主界面（含键盘显示、双栏、专注编辑）和规则库都接入该提示槽。

## 目录结构

```text
app/src/main/java/com/reflow/reader/
├── MainActivity.kt            入口；分享导入、前后台悬浮条同步
├── ReflowApplication.kt       初始化 TTS 引擎
├── data/
│   ├── AppPreferences.kt      JSON 规则与本地偏好
│   └── RuleScheme.kt
├── domain/
│   ├── TextTransformer.kt     正则/普通替换引擎
│   └── TextSegmenter.kt       智能分段
├── floating/
│   └── FloatingBallService.kt 原生边缘悬浮条
├── reader/
│   ├── ReaderEngine.kt        逐段 TTS 合成 + MediaPlayer 变速播放、音频焦点
│   ├── ReaderNotifications.kt 通知与渠道
│   ├── ReaderService.kt       朗读前台服务
│   └── ReaderState.kt
└── ui/
    ├── ReflowApp.kt           顶层路由、权限、提示状态与自动收起
    ├── Notice.kt              顶部内联提示条（不遮挡布局）
    ├── MainScreen.kt          主界面、焦点编辑、横屏双栏
    ├── RulesScreen.kt         规则库
    ├── RuleEditorDialog.kt    规则编辑器
    ├── SettingsSheet.kt       朗读与后台设置
    ├── MainViewModel.kt       编辑历史、规则、事件
    ├── Components.kt          主题组件与播放器卡片
    └── theme/Theme.kt         Material 3 配色与字体
```

## 构建

要求：JDK 17、Android SDK Platform 35、Build-Tools 35.0.0。仓库带 Gradle Wrapper 8.10.2；首次构建需要访问 Maven（Google/Maven Central）。仓库只包含源码，不包含 APK 或签名私钥。

```powershell
# Windows（在仓库根目录）
$env:ANDROID_HOME = "C:\Users\you\AppData\Local\Android\Sdk"
.\gradlew.bat assembleDebug

# Linux / macOS
export ANDROID_HOME="$HOME/Android/Sdk"
./gradlew assembleDebug
```

也可以写 `local.properties`：`sdk.dir=...`。debug 产物在 `app/build/outputs/apk/debug/app-debug.apk`。

### 生成自己的 release 签名

仓库不包含发布签名文件。需要 release 构建时，请使用自己的 keystore：

```bash
mkdir -p signing
keytool -genkeypair -v -keystore signing/release.jks -alias reflow -keyalg RSA -keysize 4096 -validity 10000
cp keystore.properties.example keystore.properties
# 编辑 keystore.properties，填入刚才设置的路径和口令，然后：
./gradlew assembleRelease
```

`keystore.properties` 和 `signing/` 已在 `.gitignore` 中；请不要提交任何私钥或口令。未配置签名时 AGP 会产出未签名的 release 包，无法直接覆盖安装。

常用检查：

```bash
./gradlew testDebugUnitTest    # 24 个 JVM 单元测试
./gradlew lintDebug            # Android Lint
./gradlew assembleRelease      # 使用你自己的 keystore 生成签名 release APK
```

## 已验证范围

- JVM 单元测试：24 个全部通过（文本替换、分段、默认规则、播放进度状态）。
- Android Lint：`lintDebug` 通过（0 errors）。
- 真机：Xiaomi 25079RPDCC / Android 17 / 1880×3008 / 450dpi，安装、分享导入、规则新增/校验/删除/切换、应用替换、撤销/重做、内联提示条（主界面/规则库/深色/错误+编辑入口）、TTS 起播/暂停/继续/停止/完成、多段预合成、语速切换、播放前台服务与通知、后台朗读、悬浮条显示/拖动/左右吸附/点按返回、浅色/深色、竖屏/横屏，均按上述路径通过。
- 1.0.1 语速实测（同一句 21 字，release 构建）：0.8× 播放 5.29 秒，1.0× 4.63 秒，1.5× 3.18–3.23 秒，2.0× 2.67 秒；播放中通过设置面板从 1.0× 切到 1.5×，当前段继续播放且后续段沿用 1.5×，没有重新起播。
- 截图见上方总览与 `docs/screenshots/overview.png`。

## 说明

- 朗读音色和离线语音数据取决于系统 TTS 引擎与中文语音包；播放速度由应用内 MediaPlayer 控制。没有中文语音包时，应用会显示可操作的错误提示并提供系统语音设置入口。
- Android 8.0–10 与其它厂商 ROM 未实机覆盖；代码按 `minSdk 26` 构建并做了版本分支。极端省电策略可能影响后台朗读，如遇到可将 Reflow 设为「不限制电量」。
- 仅面向个人侧载使用，未准备应用商店上架材料。
