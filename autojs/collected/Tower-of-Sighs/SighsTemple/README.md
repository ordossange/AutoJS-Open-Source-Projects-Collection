# SighsTemple

空白的 `common + targets/<loader>-<minecraft-version>` Minecraft 开发模板。

默认包名与 Gradle group 为 `cc.sighs.temple`，默认 mod id 为 `temple`。

快速迁移请对 AI 这么说：

“使用 https://github.com/Tower-of-Sighs/SighsTemple 框架来重构本项目，第一步先将当前mc版本的所有源码及资源迁移至common部分，第二步将明确查询源码证实了存在明显版本差异的内容转移到targets中的对应版本下，第三步搭建spi模式，将targets中的内容抽象化，只保留具体实现差异，共通逻辑迁移回common部分，第四步将当前targets下的主版本内容移植到全部所有版本。”

## 初始化新项目

`scripts/init-project.ps1` 把模板一次性改写成具体项目：替换包路径、主类名、mod id、`gradle.properties` 的 `mod_*`、metadata 引用和 `assets/<mod id>`，并从 `scripts/templates/` 的专用模板生成**项目版 README.md 和 AGENTS.md**，而不是只替换文档中的名字。

项目文档不再包含一次性初始化教程或迁移话术；保留架构边界、独立构建、IDEA 双模式、AutoJS 热调试、安全与发布要求，详细参考留在 docs。target 矩阵从实际目录及 `ci.properties` 生成，主版本从工作区属性读取；所有目标初始标记为待验证，功能清单和验证记录由维护者补充。不会虚构发布平台 ID、业务功能或测试通过记录。

初始化完成后 `.project-initialized` 标记需随项目提交。脚本再次运行会拒绝，保护后续编辑的 README.md 和 AGENTS.md；即使项目沿用模板标识也不例外。文档此后由维护者管理，不自动覆盖。`-License` 仅设置元数据与文档声明，不会自动替换 LICENSE 正文，请另行核对授权。

```powershell
.\scripts\init-project.ps1 `
    -ProjectName 'Ember Sanctum' `
    -Package 'com.example.ember' `
    -Author 'Zhang San' `
    -License 'MIT' `
    -Description '一个示例模组。'
```

- `ProjectName` 同时用作 `mod_name`、根工程名和主类前缀：`Ember Sanctum` 会得到 `EmberSanctumCommon`、`EmberSanctumForge`、`EmberSanctumFabric`、`EmberSanctumNeoForge121`、`EmberSanctumNeoForge261`。
- `-ModId` 可省略，默认取 `ProjectName` 去掉非 `[a-z0-9_]` 字符后的小写形式；不合适时显式传入。
- 省略参数时 PowerShell 会交互提示输入。
- 脚本只对未初始化的模板运行一次，已初始化会直接报错退出。
- 作者、简介中的非 ASCII 字符以 `\uXXXX` 写入 `gradle.properties`，因为 Gradle 按 ISO-8859-1 读取 properties。
- 初始化后旧的 `build/` 产物仍在，执行一次 `clean build` 即可。

## IDEA

支持两个独立入口，均直接使用 common 原文件，不复制共享源码。

### 单版本开发

直接打开一个 `targets/<loader>-<version>/` 目录。IDEA 导入当前 target，直接把 `common/src/main/java` 原目录作为该 target 的共享源码根，按当前 target 的 Minecraft / loader 类路径解析；不再导入独立 common 模块，也不索引 build 中的共享源码副本。

从旧版升级后执行一次 **Reload All Gradle Projects**。如果曾手工关联 common 或仓库根工程，先在当前窗口取消关联；多个 target 请分别在不同窗口打开，避免同一源码根归属多个模块。无需删除用户的整个 `.idea` 目录。

同步后普通 common Java 内容修改应直接由 IDEA 的文件索引感知，不需要运行 build 或同步源码任务。跳转到共享类时应落在 `common/src/main/java` 而非 `build/generated/common-main`。旧生成目录不再接入源码集，可随该 target 的 `clean` 清理。修改构建配置或 `commonJava` 排除规则仍需重新加载 Gradle；运行中的游戏仍需按 Java 热替换/重启规则更新，IDE 即时索引不等于游戏代码热更新。

### 全版本工作区

在 IDEA 中打开 **`idea-workspace/`**，Gradle JVM 选 **JDK 21**，使用工作区自己的 wrapper。默认完整导入 **NeoForge 1.21.1**：common 与主 target 的代码补全、跳转和运行配置按该版本解析。

工作区以**仓库根目录**作为普通浏览内容根，包含 `README.md`、`AGENTS.md`、`docs/`、`scripts/`、`.github/`、公共 `gradle/`、根 Gradle 配置、common 构建配置以及其他版本目录，可在同一窗口搜索和编辑；新增文件和 target 目录自动可见，无需维护版本列表。

主 target 与 `common/src` 从浏览模块排除，由完整主 target 模块管理，共享源码只挂载一次。仓库及各工程的 `build`、`.gradle`、`.idea`、`run` 等缓存与运行目录，以及 `.git` 和临时目录不纳入浏览。浏览模块不声明 Java 源码根，不下载非主版本依赖、不编译这些版本，也不承诺其 Minecraft/loader API 补全。

升级后执行一次 **Reload All Gradle Projects**，在 Project 视图展开工作区模块的仓库根内容节点，即可看到文档、脚本和全局配置。不要把浏览根目录另行关联成根 Gradle 工程，也不要额外关联全部 target 或独立 common 工程，否则会重新引入共享源码归属冲突。

主版本在 `idea-workspace/gradle.properties` 配置：

```properties
workspace_main_target=neoforge-1.21.1
```

更改后重新加载 Gradle。切换主 target 前核对工作区 Gradle/JVM 是否满足其插件要求：composite build 共用工作区的 Gradle/JVM，**不会使用被包含 target 的 wrapper**。例如切换 26.1 时还需要兼容的 Gradle 9 和 JDK 25；普通浏览 26.1 文件不需要。独立 target 模式始终使用它自己的工具链。

工作区命令（在 `idea-workspace/` 内执行）：

```powershell
.\gradlew.bat workspaceInfo
.\gradlew.bat :main-neoforge-1.21.1:build
.\gradlew.bat :main-neoforge-1.21.1:runClient
```

切换主版本后，把任务路径中的 `main-neoforge-1.21.1` 换成 `main-<所选目录名>`。非主 target 的构建/运行仍在其目录内使用独立 wrapper；浏览和编辑成功不等于完成该版本编译或 AutoJS 运行验证。根目录的原有聚合构建入口保持不变。

## Target

| Target | Gradle JVM |
| --- | --- |
| `forge-1.20.1` | JDK 21 |
| `forge-1.19.2` | JDK 21 |
| `forge-1.18.2` | JDK 21 |
| `fabric-1.20.1` | JDK 17 |
| `fabric-1.21.1` | JDK 21 |
| `fabric-26.1` | JDK 25 |
| `neoforge-1.21.1` | JDK 21 |
| `neoforge-26.1` | JDK 25 |

设置对应 JDK 后，在 target 自己的目录使用它自己的 wrapper：

```powershell
cd targets\forge-1.20.1
.\gradlew.bat clean build
```

也可以在仓库根目录执行 `.\scripts\build-target.ps1 -Target forge-1.20.1`，脚本会切换工作目录并调用该 target 的 wrapper。仅从根目录调用 target wrapper 的路径不会自动切换 Gradle 项目。

根项目仅通过 composite build 导入 `common`，不导入任何 target；根 `build` 默认构建并测试 `common`。目标列表自动扫描 `targets/` 的直属目录，以各目录的 `ci.properties` 为准，不在构建脚本维护版本列表。`-Ptarget` 选择一个已启用目标；`-PallTargets=true` 构建所有已启用且 `ci.java` 不高于当前 Gradle JVM 版本的目标，并明确打印被跳过的目标：

```powershell
.\gradlew.bat '-Ptarget=forge-1.20.1' build
.\gradlew.bat '-Ptarget=fabric-1.20.1' build
.\gradlew.bat -PallTargets=true build
```

根入口调用所选 target 自己的 wrapper，并沿用根 Gradle 的运行 JDK；不会替 target 切换 JDK。`-Ptarget` 与 `-PallTargets=true` 不可同时使用。`fabric-26.1` 与 `neoforge-26.1` 因 JDK 25 与 Gradle 9 要求，使用 JDK 25 在各自目录独立构建。

## 结构

- `common/`: 所有没有确证版本差异的共享代码与共享资源，可以引用 Minecraft 与 loader 类型。
- `targets/*`: loader 和版本专属入口、metadata、资源及 API 适配。
- `gradle/target-conventions/shared.gradle`: 所有 target 共用的属性加载、源码/资源共享、本地依赖和测试约定。
- `gradle/target-conventions/publish.gradle`: 仅管理发布约定，不负责源码或依赖接入。

每个 target 在加载自身插件后应用 `shared.gradle`，通过 `commonJava` SourceDirectorySet 将 `../../common/src/main/java` 原文件直接接入 main 源码集；不再复制文件，也不依赖同步任务。共享代码与 target 源码在同一次 Java 编译中使用当前 target 的依赖，源码 jar 也直接包含原文件。工具链、加载器配置、metadata 和确证差异仍保留在 target。

`common` 保留自己的独立构建入口，但不作为 target 的独立 IDE 模块导入：

```powershell
.\gradlew.bat -p common build
```

经源码确证有差异的 common 文件，在该 target 的配置块中排除，再由 target 提供适配实现。排除只作用于共享源码，不能改成对整个 main 的路径排除：

```groovy
commonJava {
    exclude 'com/example/network/ChunkPacket.java'
}
```

旧项目迁移时，将 `tasks.named('prepareCommonSources', Sync).configure` 内的 `exclude` 规则移到 `commonJava`，删除 target settings 中的 common `includeBuild`，移除额外的共享源码目录和同步任务依赖，再重新加载 Gradle。不要保留原目录和生成副本两套源码根。

## 共享资源

将所有加载器和版本共用的资源放在 `common/src/main/resources/`。构建任意 target 时，该目录会与 target 自己的 `src/main/resources/` 合并并写入最终 jar。

加载器 metadata 仍必须保留在 target 中：Fabric 使用 `fabric.mod.json`，Forge 使用 `META-INF/mods.toml`，NeoForge 使用 `META-INF/neoforge.mods.toml`。

## 本地依赖

每个 target 都会自动将自身 `libs/` 目录中的 `*.jar` 作为 `implementation` 依赖。将 jar 放入对应目录后不需要在 `build.gradle` 中逐条声明；`*-sources.jar` 和 `*-javadoc.jar` 会被忽略。

```text
targets/forge-1.20.1/libs/
targets/forge-1.19.2/libs/
targets/forge-1.18.2/libs/
targets/fabric-1.20.1/libs/
targets/fabric-1.21.1/libs/
targets/fabric-26.1/libs/
targets/neoforge-1.21.1/libs/
targets/neoforge-26.1/libs/
```

本地 jar 的传递依赖无法自动推导。若某个 jar 还依赖其他库，需要将这些库也放入同一个 `libs/` 目录，或按常规方式声明依赖。

## AutoJS 热调试与热执行

**运行时调试必须使用 AutoJS 做热执行、状态检查和脚本热重载**，不要仅靠静态阅读、临时日志或重复重启游戏推测结果。AutoJS 从 Sighs Maven 下载：`com.sighs.autojs:AutoJS-<target目录名>:<debug_autojs_version>`；当前各 target 配置为 `1.0.1`。

所有 target 在加载器配置之后应用 `gradle/target-conventions/hot-debug.gradle`，只向开发游戏运行环境加入 AutoJS、Rhino 和可用的 KubeJS，不作为模组源码的编译依赖，不打入最终 jar，也不增加玩家端 metadata 依赖。Forge 使用 ModDevGradle 的重映射配置，Fabric 使用 Loom 的本地运行配置；不要把生产映射的 Forge jar 直接塞进普通 `runtimeOnly`。

- Forge 1.18.2 / 1.19.2 / 1.20.1、Fabric 1.20.1、NeoForge 1.21.1 / 26.1：Rhino + KubeJS 模式，补齐对应 Architectury / MixinExtras 等运行依赖。
- Fabric 1.21.1 / 26.1：没有对应 KubeJS Fabric 发布物，仅 Rhino 模式；不提供 KubeJS 事件和 `kubejs_log`。
- 版本和完整坐标保存在各 target 的 `gradle.properties`：`debug_autojs_version`、`debug_rhino`、可选的 `debug_kubejs`、`debug_support_mods` 与 `debug_libraries`。新增 target 时填写对应坐标即可，不增加中央版本分支。Forge 重映射依赖不自动引入传递依赖，必须显式补齐支持模组和普通库。

在 target 自己的目录、使用要求的 JDK 执行：

```powershell
.\gradlew.bat verifyHotDebug
.\gradlew.bat runClient
# 或 runServer；首次专用服务器启动需自行阅读并接受 Minecraft EULA
```

`verifyHotDebug` 只检查依赖解析，**不等于启动或热执行验证通过**。依赖仓库不可用时应报告阻塞，不要静默换成本地 jar 或声称已经完成运行验证。

启动后默认端点为 `http://127.0.0.1:25585/mcp`，`GET /health` 用于探活。游戏目录下 `config/autojs.json` 管理配置；多实例运行时设置各进程的 `AUTOJS_PORT`，避免端口冲突。可用 MCP 客户端连接，也可直接发送 JSON-RPC：

```powershell
$endpoint = 'http://127.0.0.1:25585/mcp'
$body = @{ jsonrpc = '2.0'; id = 1; method = 'tools/call'; params = @{ name = 'status'; arguments = @{} } } | ConvertTo-Json -Depth 8
Invoke-RestMethod -Uri $endpoint -Method Post -ContentType 'application/json' -Body $body

$body = @{ jsonrpc = '2.0'; id = 2; method = 'tools/call'; params = @{ name = 'eval_js'; arguments = @{ side = 'server'; code = 'AutoJS.snapshot()'; timeout_ms = 10000 } } } | ConvertTo-Json -Depth 8
Invoke-RestMethod -Uri $endpoint -Method Post -ContentType 'application/json' -Body $body
```

调试流程：先 `status` 确认 side 和模式，再 `eval_js` 执行短脚本、读取状态、触发行为并回读断言；每次都检查 `isError`、`ok`、`diagnostics`，不能把无异常当作行为正确。客户端自动调试可先执行 `AutoJS.background(true)`，结束后恢复。服务器未启动或客户端未进入世界时，不要向不可用的 server side 发请求。

修改脚本后调用 `reload_scripts`，明确指定 `side`；KubeJS 模式重跑该侧脚本，并用 `kubejs_log` 查看错误。Rhino 模式重建作用域，需重新注入验证脚本。配方、标签和战利品表还可能需要数据包 `/reload`。**AutoJS 不是 Java 热替换工具**：Java/Mixin 改动和新增注册表内容仍需重新构建、重启，再用 AutoJS 验证行为。

端点拥有执行任意 Java 的权限，默认只监听回环地址；不得暴露到公网或玩家服务器。在共享环境配置 token，请求携带 `Authorization: Bearer <token>`，不要提交 token。上游操作手册见 AutoJS 项目的 `SKILL.md`（本机 `D:\work\AutoJS\SKILL.md`，发布 jar 内也包含该文件）。

## 发布

每个 target 都提供 `publishMods`，可手动发布其自身的产物至 CurseForge 与 Modrinth。两个平台的项目 ID 是所有 target 共用的非敏感信息，在根 `gradle.properties` 中取消注释并填写：

```properties
publish_curseforge_project_id=你的CurseForge项目ID
publish_modrinth_project_id=你的Modrinth项目ID
```

token 只从环境变量读取，不要写入仓库。PowerShell 示例：

```powershell
$env:CURSEFORGE_TOKEN = '...'
$env:MODRINTH_TOKEN = '...'
$env:PUBLISH_CHANGELOG = '本次版本的更新说明' # 可选

cd targets\forge-1.20.1
.\gradlew.bat publishMods
```

将目录替换为其他 target 即可单独发布对应加载器和 Minecraft 版本。Fabric 会上传重映射后的 jar；Forge 与 NeoForge 上传各自的最终 jar。

`publish` 任务会把 target 的 Java component 发布到 Sighs Maven 仓库，细节见 [Publishing](docs/PUBLISHING.md)。

## 版本参考

- [Minecraft 1.20.1、1.21.1、26.1 完整迁移差异参考](docs/version-differences/README.md)
- [多版本日常维护工作流](docs/MAINTENANCE_WORKFLOW.md)
- [Target CI 自动发现](docs/CI_TARGET_DISCOVERY.md)
