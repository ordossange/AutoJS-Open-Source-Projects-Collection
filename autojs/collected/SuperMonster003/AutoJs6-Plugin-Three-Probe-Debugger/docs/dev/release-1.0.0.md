# 3-Probe Debugger 1.0.0 发布清单

路线图 P7.4 (T29, T190). 本清单由批次 9 的 probe-release 于 2026-11-17 写出, 列出维护者指示发布时要做的步骤与顺序. 本批只做准备: GitHub 建仓, 推送, tag, GitHub Release, 官方索引登记, Marketplace 上架都没有做, 每一步都等维护者逐次指示.

2026-11-18 (批次 12 probe-dbp-dap, Q201 A): 数据断点的插件侧进 1.1.0, master 自此是 1.1.0 开发线; 1.0.0 的发布提交与 tag 做在从发布基点 dac823d 拉出的 `release/1.0` 分支上 (第 3 节).

2026-11-18 (批次 14 probe-gate-warmup, Q218 A): 状态页 VSCode 一项的扩展版本 1.2.0 改为 1.3.0 (master e83b743), 1.0.0 也带上: `release/1.0` 拉出后先挑入这笔提交 (第 3 节第 2 步).

2026-11-27 (批次 21 probe-jb-e4-fix, Q234 A): 1.0.0 也带上 `continued` 顺序修复 ba68a2f (T307 - T309): `release/1.0` 挑入 e83b743 之后再挑入 ba68a2f (第 3 节第 3 步), 发布提交的 `VERSION_BUILD` 因此是 68, 并在 1.0.0 候选上复跑 JVM 单测, `check_continued.py` 与 `check_p33_requests.py --host real`.

2026-11-30 (批次 23 probe-relay-keepalive, Q238 = C): Node.js 中继修复 (保活连接上的 WebSocket 升级, ad8f02f, T319 - T322) 只随 1.1.0 (master), 1.0.0 发布线不带上. 备选: 若维护者要 1.0.0 也带, 在第 3 节第 3 步之后挑入 ad8f02f, 由发布 1.0.0 的卡片问维护者 (第 3 节末尾的备选).

2026-12-05 (批次 26 probe-rel-plugin, finale F-Q20 = A, 维护者 01:58 拍板): 1.0.0 不单独发布. 3-Probe Debugger 的首个公开版本是从 master 发出的 1.1.0 (changelog 保留 v1.0.0 与 v1.1.0 两节, `released_date` 同为发布日, GitHub Release 正文两节都列); 不建 `release/1.0`, 不打 v1.0.0 tag, 所以第 3 节与第 6 节末尾的重跑不再做, 第 3 节末尾的备选与 Q234 的挑入也随之落空 (1.1.0 本来就含 e83b743, ba68a2f 与 ad8f02f). 第 2 节 (建仓与首推), 第 4 节 (Release 的体例) 与第 5 节 (索引准入) 的做法照旧适用, 版本与 tag 换成 1.1.0; 结果记在路线图 P10.3 与 `docs/dev/evidence/release-1.1.0-20261205/`.

## 1. 发布门与先后

| 顺序 | 项目 | 版本 | 条件 |
|---|---|---|---|
| 1 | AutoJs6 宿主 | 6.8.1 | 公开发布, 且发布版 `VERSION_BUILD` (即 versionCode) >= 6641. 共享宿主 master 目前是 6640, 升号由维护者发版时做; 插件 `requiredHostVersion` 为 6641, 低于它的宿主在插件中心显示不兼容 |
| 2 | Node.js 运行时插件 | 2.2.0 | 与宿主同时或之后, 插件之前或同时. 插件不依赖它就能用, 但 Node.js 脚本调试要它 (changelog 写的是 "需要 Node.js 运行时插件 2.2.0 或更高版本"); Node 2.2.0 的 changelog 反过来写 "需要 3-Probe Debugger 1.0.0 或更高版本与 AutoJs6 6.8.1 或更高版本" |
| 2 | TypeScript Engine | 0.7.1 | 已发布 (2026-11-17, 维护者指示; tag v0.7.1 = 7dfb0e8, versionCode 127, 官方索引 2ee82ff), 早于宿主 6.8.1, 这一项的发布门已满足 (Q149 A, T207). 只影响 TypeScript 脚本里使用 `debugging` 模块; `.ts` 断点本身用 0.7.0 也可以 |
| 3 | 3-Probe Debugger | 1.0.0 | 宿主 6.8.1 公开之后 (T29) |
| 4 | VSCode 扩展 | 1.3.0 | 与插件同时或之后 (T190: 调试功能随 1.3.0 一起上架, 不单独发 1.2.0; 上架时间也跟 companion 主题走) |
| 5 | 官方索引登记 | - | 插件 GitHub Release 发布之后 (见第 5 节) |
| 6 | 文档站 | 6.8.1 的文档 | 随宿主部署. 插件 README / 应用内说明 / changelog 与扩展的 "了解更多" 都链接 `https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts` 与 `#/threeProbeDebugger`, 文档站上线后才可访问 |
| 7 | issue #62 答复 | - | 以上公开之后由维护者发表 (草稿 `D:/idea-projects/.claude/boards/notes/3-probe/issue-62-reply-draft.md`) |

三方版本写法 (2026-11-17 核对, 插件 e6a73b5): 插件 changelog / README / 应用内说明写 AutoJs6 6.8.1 (6641), Node.js 运行时插件 2.2.0, TypeScript Engine 0.7.1 (TypeScript 脚本使用 `debugging` 时), AutoJs6 VSCode 扩展 1.3.0. 宿主与文档站的错处记在 `notes/3-probe/release-found-gaps.md`, 已由批次 9 的 probe-host-guide 改好 (R1 宿主 287856198, R2 文档站 b416b76 与离线文档 1cc8b42, R3 无需另改; 见路线图 P7.4).

## 2. GitHub 建仓与首次推送 (维护者指示后)

1. 在 GitHub 建公开仓库 `SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger` (MPL-2.0, 描述可用 `text_plugin_synopsis` 的英文: "Debug scripts in VS Code, JetBrains IDEs and other DAP clients with breakpoints, stepping, call stacks and variables").
2. 仓库 Secrets 设好签名用的四项 (名字与其他官方插件相同): `ANDROID_SIGNING_KEY_BASE64`, `ANDROID_SIGNING_STORE_PASSWORD`, `ANDROID_SIGNING_KEY_ALIAS`, `ANDROID_SIGNING_KEY_PASSWORD`. 不在任何日志中输出它们.
3. 本地: `git remote add origin https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger.git`, 推送前 `py D:/idea-projects/prepush_check.py D:/idea-projects/AutoJs6-Plugin-Three-Probe-Debugger` (2026-11-17 在没有 remote 时运行的结果见第 7 节), 然后 `git push -u origin master` (master 已是 1.1.0 开发线, 推上去不影响 1.0.0 的发布; `release/1.0` 与 tag 在第 3 节推送).
4. 等 `build.yml`, `markdown.yml`, `icon-studio.yml`, `android-test.yml` 通过. 模拟器测试不稳定时 (记忆 ci-prepush-check: 约四成失败来自 GitHub 上的安卓模拟器) 先重跑, 仍失败再看日志.

## 3. 发布提交与 tag (在 `release/1.0` 分支上, Q201 A)

1.0.0 的发布基点: `dac823d1b07b84ba22efa5ba0222b4a9d4e54a00` (dac823d, 2026-11-17 22:54, 路线图 Q201 A / T252). 它是 P10.2d (数据断点的插件侧) 落 master 之前 master 的最后一个提交, 其中没有 1.1.0 的代码; 与第 6 节复核的 release 候选包 (e6a73b5) 相比, `app/`, `.changelog/`, `.readme/`, `libs/`, `locks/` 与构建脚本都没有变化 (之后只改了路线图, 发布清单, `tools/e2e/` 与证据). 自 2026-11-18 起 master 是 1.1.0 开发线 (`VERSION_NAME` 1.1.0, changelog 新开 v1.1.0), 1.0.0 不从 master 发. 做法照 Node.js 运行时插件的 `release/1.x` (从发布点切出的维护分支).

1. 从基点拉出发布分支: `git switch -c release/1.0 dac823d1b07b84ba22efa5ba0222b4a9d4e54a00` (发布由维护者指示; 准备阶段的会话不建分支, 不打 tag). 分支上的 `ROADMAP.md` 与本清单停在基点, 不必与 master 同步; 发布结果记在 master 的路线图 (P7.4 结果行) 里.
2. 挑入状态页文案修正 (Q218 A, T281): `git cherry-pick -n e83b74383efd77ad102fa290c74ffb19d47cb82e` (e83b743, 只改 11 个 values 目录 `strings.xml` 里 `status_connect_vscode_body` 的一句, "扩展 1.2.0 或更高版本" 改为 1.3.0, 与第 1 节三方版本写法一致). 这笔提交在 master 上同时把 `VERSION_BUILD` 提到 73, 挑入时只有 `version.properties` 冲突 (strings 无冲突, 2026-11-18 用 `git merge-tree` 对基点核对过): `git checkout HEAD -- version.properties` 保留分支上的 `VERSION_NAME` 1.0.0, 再把 `VERSION_BUILD` 设为 66 (基点的提交数 65 + 1), 按 AGENTS.md "Validation" 跑检查后 `git add` 并提交, 信息沿用原提交: `fix(strings): the status page asks for the AutoJs6 VSCode extension 1.3.0, the first one with debugging, in all 11 value directories`. 只是一句文案, 不算代码变化, 不重做第 6 节的设备复核.
3. 挑入 `continued` 顺序修复 (Q234 A, T307 - T309): `git cherry-pick -n ba68a2fb3d6d06fc3758638b30225a8537d2c16f` (ba68a2f, 只含插件代码, 假宿主, 测试, e2e 脚本与开发文档; 1.0.0 是首个版本, changelog 不写修复条目). 与第 2 步一样只有 `version.properties` 冲突 (2026-11-27 在临时克隆里预演过: 基点挑入 e83b743 之后, 其余 12 个文件无冲突应用, 用到的 `continuedBody` / `continueNotice` / `pauseSerial` / `monotonicMillis` 在基点都已存在): `git checkout HEAD -- version.properties` 保留分支上的 `VERSION_NAME` 1.0.0, 再把 `VERSION_BUILD` 设为 67 (第 2 步之后的提交数 66 + 1), 按 AGENTS.md "Validation" 跑检查后 `git add` 并提交, 信息沿用原提交: `fix(dap): no continued event for the client's own continue / next / stepIn / stepOut, and their responses come before the stops they cause (roadmap Q232 A, T307 - T309)`. 这是代码变化, 在第 5 步的发布提交上复跑 (Q234 A 定的范围, G8441 上约 15 分钟, 结果记进第 6 节): `.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest` (JVM 单测), 再用刚构建的 debug 包 `py tools/e2e/check_continued.py --serial <serial> --apk <debug 包>` 与 `py tools/e2e/check_p33_requests.py --serial <serial> --apk <debug 包> --host real` (两个脚本都要 debug 包里的 E2E 控制接收器).
4. 在 `release/1.0` 上把 10 种语言 `.changelog/lang_*.json` 中 `v1.0.0` 的 `released_date` 改为实际发布日期 (基点上为 2026/11/17, 是最后一次改动 changelog 的日期), 运行 `py .python/generate_markdown.py` 与 `--check`.
5. `VERSION_BUILD` = `git rev-list --count HEAD` + 1 (AGENTS.md; 基点的提交数是 65, 加上第 2 步与第 3 步的两次挑入为 67, 所以发布提交为 68), 按 AGENTS.md "Validation" 跑全部检查后提交, 提交信息照兄弟插件: `docs(changelog): date the 1.0.0 release YYYY/MM/DD in all 10 languages`. 这个 versionCode 会与 master 上同一计数的 1.1.0 开发构建重号, 两者都不会同时上架; 1.1.0 发布时的 versionCode 按 master 的提交数, 一定大于 1.0.0.
6. 在 `release/1.0` 上本地 `.\gradlew.bat :app:appendDigestToReleasedFiles`, 记下 `releases/` 中 APK 的文件名, 体积, sha256, versionCode (= 该提交的 `VERSION_BUILD`). 上架用的 APK 与 2026-11-17 复核的 release 包 (第 6 节) 只差 versionCode, changelog 日期, 第 2 步的一句文案与第 3 步的 `continued` 顺序修复; 除第 3 步 (只复跑那里列出的三项) 之外, 分支上的代码另有变化 (例如之后再从 master 拣选修复) 时要重做第 6 节的设备复核.
7. 在发布提交上打轻量 tag `v1.0.0`, 推送分支与 tag (`git tag v1.0.0 && git push origin release/1.0 v1.0.0`). `release.yml` 会在 CI 上用 Secrets 重新签名构建, 产出 APK, `SHA256SUMS` 与索引清单草稿 (`releases/manifest/<versionCode>.json`, 由 `.python/release_manifest.py` 生成) 作为工作流产物, 不自动发布 Release. 本地与 CI 两次构建的 APK 字节不必相同, Release 用哪一个由维护者定, 第 5 节的清单必须按上传到 Release 的那个文件填写. Release 正文里的 `<sha>` 与清单的 `sourceCommit` 都是 `release/1.0` 上这个发布提交 (不是 master 的提交).
8. 之后的 1.0.x 修复 (如有) 在 `release/1.0` 上拣选并发布, master 上的同一修复随 1.1.0 发出.

备选 (Q238 = C, 默认不做, 由发布 1.0.0 的卡片问维护者是否挑入): `git cherry-pick -n ad8f02f` (Node.js 中继在保活连接上的升级). 2026-11-30 在临时克隆里预演过: 基点挑入 e83b743, ba68a2f 之后, 代码, 假 Inspector, 单测与仪器测试都无冲突, 冲突的是 changelog 10 语言与它的生成物 (README, `.readme/`, `assets/doc/CHANGELOG*`), `tools/e2e/check_p37_node_relay.py` 与 `version.properties`; 没有编译过. changelog 与生成物用 `git checkout HEAD -- <文件>` 保留分支上的 (1.0.0 是首个版本, changelog 不写修复条目), `check_p37_node_relay.py` 去掉只属于 1.1.0 的 `wait-asked-for` 一项后手工合并, `VERSION_BUILD` 为 68 (第 3 步之后的提交数 67 + 1), 发布提交随之变为 69. 挑入后在第 5 步的发布提交上另外复跑 `check_p37_node_relay.py` 与 `NodeInspectorRelayTest`, `DapPairingTest`.

另: 第 3 步挑入 ba68a2f 之后, `check_p71_matrix.py` 的隧道各格会以 AttributeError 失败 (`tools/e2e/dev_tunnel.py` 的 `TunnelClient` 缺 `trace`, master 上由 114ff50 补上); 在 `release/1.0` 上跑矩阵时要带上那一行 (与是否选这个备选无关).

## 4. GitHub Release

- Tag `v1.0.0`, 标题 `1.0.0`, 不勾 pre-release, 不设 draft.
- 资产: `autojs6-plugin-three-probe-debugger-v1.0.0-<CRC32>.apk` 与 `SHA256SUMS` (插件仓库体例, 与 3-Tally Sheet 1.0.0 相同).
- 正文 (英文, 发布时用; 把 `<sha>` 换成 tag 指向的 40 位提交):

```markdown
3-Probe Debugger 1.0.0

Official APK signed with the AutoJs6 release certificate.

Source: `<sha>`

First release.

- Debug AutoJs6 scripts on the phone from VS Code, JetBrains IDEs (LSP4IJ), Neovim (nvim-dap) and other editors that speak the Debug Adapter Protocol (DAP): breakpoints (conditional, hit count, logpoints, exceptions), stepping, pausing, the call stack, variables (also changed in place), watches, hover evaluation and a debug console with completion.
- Three ways to start: launch a script from the computer, attach to a running script, or attach to a script that waits through "Debug run" or `debugging.waitForAttach`; child scripts started by `engines.execScript` join the session or get their own child sessions.
- TypeScript scripts break and step on the `.ts` source through source maps; Node.js scripts started in debug mode wait on their first line for the editor's own Node.js debugger, which the plugin connects through its relay port 8348.
- Three ways to connect: adb forward to the phone's loopback port 8347, a direct LAN connection, or the development connection of AutoJs6 (the VS Code extension needs no port forwarding).
- LAN pairing: the phone asks "Allow and remember / Only this time / Deny" in a notification (full screen while the screen is off; a locked phone is unlocked before allowing) or on the plugin's home page; a remembered computer connects with a pairing key from any address. Token mode for unattended test phones; repeated failures block an address for a while.
- Home page with the service state, connection details (addresses, QR code, adb forward command), open sessions and paused threads, pending pairing requests and, when the system restricts the plugin in the background, how to keep it running on HyperOS, ColorOS and other systems; pages for paired computers and settings; a pause notification with a "Continue" button.
- A single APK for every ABI: the only native library comes from Jetpack Compose and is aligned to 16 KB memory pages.
- Screens, README, Plugin Center instructions and changelog in 10 languages.

Requirements: Android 7.0 or later and AutoJs6 6.8.1 (internal build 6641) or later; turn the plugin on in Plugin Center, then "Debug service" in the drawer of AutoJs6. Node.js scripts need the Node.js Runtime plugin 2.2.0 or later; the `debugging` module in TypeScript scripts needs the TypeScript Engine plugin 0.7.1 or later; debugging in VS Code needs the AutoJs6 VSCode extension 1.3.0 or later. Guide: https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts

SHA256SUMS lists the SHA-256 of the APK.
```

- 正文的中文对照 (供维护者核对, Release 正文按插件仓库体例用英文):

```markdown
3-Probe Debugger 1.0.0

使用 AutoJs6 发布证书签名的官方 APK.

源码: `<sha>`

首个发行版.

- 在 VS Code, JetBrains IDE (LSP4IJ), Neovim (nvim-dap) 等支持调试适配器协议 (DAP) 的编辑器中调试手机上的 AutoJs6 脚本: 断点 (条件, 命中次数, 日志点, 异常), 单步, 暂停, 调用栈, 变量 (可直接修改), 监视, 悬停求值与带补全的调试控制台.
- 三种开始方式: 从电脑启动脚本, 附加到正在运行的脚本, 或附加到经 "调试运行" 或 `debugging.waitForAttach` 等待的脚本; `engines.execScript` 启动的子脚本并入会话或各自开子会话.
- TypeScript 脚本按源映射在 `.ts` 源码上断点与单步; 以调试模式启动的 Node.js 脚本在第一行等待编辑器自带的 Node.js 调试器, 插件经中继端口 8348 把它接上.
- 三种连接方式: adb forward 到手机本机端口 8347, 局域网直连, 或 AutoJs6 的开发连接 (VS Code 扩展不必转发端口).
- 局域网配对: 手机以通知 (熄屏时全屏, 锁定时先解锁才能允许) 或在插件首页询问 "允许并记住 / 仅本次 / 拒绝", 记住的电脑凭配对密钥从任何地址连接. 无人值守的测试机可用令牌模式; 连续失败会暂时封锁地址.
- 首页显示服务状态, 连接信息 (地址, 二维码, adb forward 命令), 打开的会话与暂停的线程, 待确认的配对请求, 以及系统限制后台时如何在 HyperOS, ColorOS 等系统上保持运行; 已配对的电脑与设置页面; 带 "继续" 按钮的暂停通知.
- 所有 ABI 共用一个 APK: 唯一的原生库来自 Jetpack Compose, 已按 16 KB 内存页对齐.
- 界面, README, 插件中心说明与更新日志支持 10 种语言.

要求: Android 7.0 或更高版本, AutoJs6 6.8.1 (内部版本 6641) 或更高版本; 在插件中心启用插件, 再在 AutoJs6 抽屉中打开 "调试服务". Node.js 脚本需要 Node.js 运行时插件 2.2.0 或更高版本; TypeScript 脚本中的 `debugging` 模块需要 TypeScript Engine 插件 0.7.1 或更高版本; 在 VS Code 中调试需要 AutoJs6 VSCode 扩展 1.3.0 或更高版本. 指南: https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts

SHA256SUMS 列出 APK 的 SHA-256.
```

## 5. 官方索引准入 (`D:/idea-projects/AutoJs6-Official-Plugins-Index`, 本批不改)

照 3-Tally Sheet 1.0.0 的准入提交 (f382465 "feat(index): admit 3-Tally Sheet v1.0.0") 做, 一笔提交:

1. `official-repositories.json` 加 `"AutoJs6-Plugin-Three-Probe-Debugger"` (58 -> 59 个官方项目), 索引 README 十语言里的项目数随之改.
2. 准入清单 `release-manifests/io.github.supermonster003.autojs6.plugin.three.probe.debugger/<versionCode>.json`: 用 CI 产物里的草稿或本地 `py .python/release_manifest.py --apk <apk> --tag v1.0.0 --commit <tag 的 40 位提交> --build-tools <build-tools 目录>` 生成, 内容必须对应上传到 Release 的 APK. 字段: `schemaVersion` 1, `owner` SuperMonster003, `repository`, `releaseTag` v1.0.0, `sourceCommit`, `packageName` `io.github.supermonster003.autojs6.plugin.three.probe.debugger`, `versionName` 1.0.0, `versionCode`, `signerSha256` [`31a681fcfffb3e428420cae280ded89292b12a3b0f59e19b7a73e32a8ae4c213`], `artifacts` [{name, sha256, sizeBytes}], `supportedAbis` [`arm64-v8a`, `armeabi-v7a`, `x86_64`, `x86`] (APK 编译清单的 `SUPPORTED_ABIS`, 来自 Compose 的原生库). 没有 `runtimeComponent` (插件不声明 `plugin_runtime_component`). 2026-11-17 用 release 候选包试跑脚本: `MANIFEST_OK ... versionCode=55 artifacts=1`, 字段齐全 (草稿已删, 发布时重新生成).
3. 目录图标: 复制发布提交的 `app/src/main/res/mipmap/ic_plugin_center.png` (日) 与 `mipmap-night/ic_plugin_center.png` (夜) 到 `icons/io.github.supermonster003.autojs6.plugin.three.probe.debugger/<sha256>.png`, `catalog-icons.json` 加条目: `repository`, `sourceCommit`, `sourceDirty` false, `recipeSha256` (`.icons/recipe.json` 的 sha256), `generatorVersion` 1.4.0, `backgrounds` {day `#fafafa`, night `#212121`}, `day` / `night` 的 path 与 sha256. 2026-11-17 的值 (图标与配方自 P0.5 未变, 发布前再核对一次): 日 432 x 432 sha256 `186d69fb976f8f9733f9fc83ffd11a7f5d9b9f809fd16f8ff2d5433833a69e9a`, 夜 432 x 432 sha256 `67d4bff5b28c3cb30f773e1d06eb93de8ab1688f7feadbc85020aa9eae335a95`, `recipeSha256` `5baf0007a710af237c878bb4c08be875ce45af7e212602aaabd95458a7e74fb8`.
4. 生成: `python tools/generate_official_plugin_index.py` (会下载各 Release 的 APK 核对, Node.js 运行时插件一次约 8 分钟, 放后台), 单测 `python -m unittest discover -s tools -p 'test_*.py' -v`, `git diff --check`. 期望 `plugins.official.generated.json` 只有本插件的条目变化 (`requiresHostVersion` 6641, 路由 `three-probe-debugger` / `debug-adapter` / `default`, 16 KB 原生页对齐).
5. 并发 (记忆 official-index-admission-concurrency): 推送 main 会触发 `plugin-index.yml`, 机器人几分钟后提交 "chore: update official plugin index" (读到已发布未登记的 Release 但没有清单字段); 其他会话也可能在同一副本提交. 推送被拒时 `git rebase origin/main`, 冲突只在 `plugins.official.generated.json` 时用自己生成的文件, 再逐条目比对 (顶层不变, 只有本插件条目不同), 跑单测与 `git diff --check` 后再推. 不代推他人的提交.

## 6. 设备复核 (2026-11-17, release 候选包)

- 包: `releases/autojs6-plugin-three-probe-debugger-v1.0.0-9ac03015.apk` (插件 e6a73b5 构建, versionCode 55), 2,158,119 字节, CRC32 `9ac03015`, sha256 `d366ed0667ba04349fc9f50d73810a358e46d6b69ad1323bae074489c5390c4b`; v2 签名, 证书 SHA-256 `31a681fc...4c213` (官方); 原生库只有 `libandroidx.graphics.path.so` x 4 ABI, 16 KB 对齐 (`verifyReleaseNativePageAlignment` 与 `zipalign -c -P 16` 通过).
- 设备: Sony XQ-AT72 (QV710AF65F, Android 12) 装宿主隔离克隆 (宿主 2cb05feae, 克隆内 VERSION_BUILD 6641, debug), Node.js 运行时 2.2.0 (396), TypeScript Engine 0.7.0 (123), 本包; 只读 AVD_API_35_16K (x86_64, 16 KB 页) 装同一宿主的 x86_64 包与本包.
- P7.1 矩阵 (`p71-matrix-XQ-AT72-6641-20261117-release.md`): 37 格, PASS 26, FAIL 0; N/A 11 = Node.js 附加两格 (T17 设计如此) + 局域网 9 格 (本次 `--no-lan`). 局域网格要维护者在手机上切监听范围并点 "允许并记住", 另跑一次 (`--release --no-install --only rhino-lan-launch,rhino-lan-attach,rhino-lan-wait,typescript-lan-launch,typescript-lan-attach,typescript-lan-wait,node-lan-launch,node-lan-attach,node-lan-wait,extra-node-tunnel-lan,extra-rhino-lan-token --label release-lan`); 2026-11-17 11:49 维护者切换监听范围并点一次 "允许并记住" 后跑完 (`p71-matrix-XQ-AT72-6641-20261117-release-lan.md`): 11 格 PASS 9 (含 typescript-lan-wait 与 extra-node-tunnel-lan), N/A 1 (node-lan-attach, T17), SKIP 1 (令牌格); 令牌格在 release 包上记 SKIP (令牌只能从 debug 包读取, debug 包已覆盖).
- TypeScript Engine 0.7.1 (`debugging` 声明, Q149 A) 接缝 (`p71-matrix-XQ-AT72-6641-20261117-release-ts071.md`): 装 TypeScript Engine 0.7.1 调试包 (8a2ed2d 起的构建, versionCode 126), 矩阵脚本去掉 `declare const debugging` 之后, typescript-adb-wait 与 typescript-tunnel-wait PASS (`.ts` 直接调用 `debugging.waitForAttach`); typescript-lan-wait 在局域网格中 PASS.
- P7.2 门禁 (`p72-stability-XQ-AT72-6641-20261117-release.md`, 不含 1 小时空闲): restriction, host-kill, plugin-kill (AutoJs6 在前台, `am crash` 结束监听进程, 1.6 s 后恢复) PASS; plugin-kill-background SKIP: AutoJs6 在后台时监听以前台服务运行, `am crash` 会让 Android 显示崩溃对话框且对话框关闭前 (约 5 分钟) 进程不退出, release 包没有 root 就没有别的结束办法; 由 debug 包的 SIGKILL 运行覆盖 (重启代码两种包相同).
- 插件中心: XQ-AT72 上 `device_plugin_center_check.py` (发现 INFO / DEBUG_ADAPTER 服务, 唤醒活动, 启动器入口) PASS; 只读 AVD 上加 `--wake` (需要 adb root) PASS, 插件中心截图显示 "3-Probe Debugger 1.0.0 (55)", 默认关闭. AVD 冷引导后约 1 分钟内低内存杀手会杀掉刚启动的插件进程, 要等稳定再跑 (第一次 `--wake` 因此 FAIL, 重跑 PASS).
- 没有发现 R8 的问题 (DAP 请求, Rhino / TypeScript / Node.js 三种引擎, 子会话, 中继, 重启恢复, 插件发现都在 release 包上走过).
- 发布时若代码有变化 (不只是 changelog 日期, `VERSION_BUILD` 与第 3 节第 2 步的文案), 用新的 release 包重跑: `py tools/e2e/check_p71_matrix.py --serial <serial> --release [--apk <apk>] --report docs/dev/evidence --label release` (局域网格要维护者在手机上切监听范围并点一次 "允许并记住"), `py tools/e2e/check_p72_stability.py --serial <serial> --release --only restriction,host-kill,plugin-kill,plugin-kill-background --report docs/dev/evidence --label release`.

## 7. 发布后要回头改的地方

- 插件: `release/1.0` 上无 (changelog 日期在第 3 节发布提交里改; 若发布日与 changelog 日期不同, 照第 3 节再改一次). master 上 changelog 的 v1.0.0 条目同样改成实际发布日期 (10 种语言, 内容不动), 路线图 P7.4 写结果行 (分支, 发布提交, tag, APK).
- VSCode 扩展 (`D:/idea-projects/AutoJs6-VSCode-Extension`): 发行历史 v1.2.0 与 v1.3.0 的日期在实际上架时一起改 (T190); "了解更多" (`DEBUG_DOCS_URL`) 已指向 `https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts`, 文档站上线后才可访问, 上架前打开一次确认; 上架前从当时的 master 重新打包 vsix (根目录现有的 `autojs6-vscode-ext-1.3.0.vsix` 在批次 9 的提交之后已过时) 并按 T188 隔离安装复验 (`AJ6_ITEST_VSIX=<vsix>`).
- 文档站: 插件页与指南里写的版本号随发布核对 (见 `notes/3-probe/release-found-gaps.md`).
- issue #62: 发布后由维护者发表答复 (草稿位置见第 1 节).
- 推送前检查: `py D:/idea-projects/prepush_check.py` 在没有 remote 时的结果见路线图 P7.4 的准备结果行; 有 remote 后再跑一次.

## 8. 仍挂着的维护者待办

- P4 界面观感目检 (路线图附录 H): 首页, 已配对的电脑, 设置三页的间距, 折叠项, 键值块对齐, 配色与二维码大小, 看 `docs/images/evidence/p4-*.png`; 外观设置的切换效果与真机通知外观顺带目检.
- GitHub 建仓, 各仓库推送, Node.js 运行时插件 2.2.0 的发布 (TypeScript Engine 0.7.1 已于 2026-11-17 发布), 宿主 6.8.1 的升号与发布, 文档站部署, VSCode 扩展 1.3.0 上架, 官方索引登记, issue #62 答复.
