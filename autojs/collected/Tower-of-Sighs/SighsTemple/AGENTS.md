# SighsTemple 开发与迁移规范

本仓库使用 `common + targets/<loader>-<minecraft-version>` 结构维护多个 Minecraft 加载器和版本。任何开发者或自动化代理在修改前都必须遵守本文件；更完整的协作、评审和 CI 规则见 [docs/MAINTENANCE_WORKFLOW.md](docs/MAINTENANCE_WORKFLOW.md)。

## 架构边界

```text
common/                         无确证版本差异的共享源码树与共享资源
targets/<loader>-<mc-version>/  一个独立的加载器 + Minecraft 版本工程
gradle/target-conventions/      所有 target 共用的构建约定
```

- `common` 放所有没有确证版本差异的代码，包括引用 Minecraft 与 loader 类型的那部分；依赖平台类型不是拆分理由，Java 版本也不是。
- `targets/*` 只放该 target 的入口、注册、事件、Minecraft API、Mixin、网络、渲染和 metadata。
- 每个 target 通过 source-set sharing 直接编译 `../../common/src/main/java` 原文件，IDE 与编译器使用同一源码，不复制到 build 目录。共享源码通过 `commonJava` 这一 SourceDirectorySet 接入 main；共享测试和资源也直接接入对应源码集。target 不依赖 common jar 或 `project(':common')`。
- 所有 target 在加载插件后应用 `gradle/target-conventions/shared.gradle`，统一属性加载、源码接入、共享资源、本地 jar、测试依赖与基础任务配置；插件、工具链、metadata 和加载器 API 配置仍归 target。`publish.gradle` 只管理发布。
- target 的 settings 不再 `includeBuild('../../common')`；单版本模式在 IDEA 中独立打开一个 target。全版本模式打开 `idea-workspace/`，只完整导入默认主 target `neoforge-1.21.1`；其余 target 是可浏览编辑的普通目录，不挂载 Java 源码根或主 target 的依赖，不承诺其 API 补全。common 原文件只由主 target 索引。不得额外关联 common、仓库根或其他完整 target，以免共享源码根重复归属。
- 工作区独立于根构建，浏览内容根必须是整个仓库，包含 README、AGENTS、docs、scripts、.github、公共 gradle、根配置和全部非主 target，无需文件或版本名单。浏览模块排除主 target 与 common/src，让主模块唯一管理共享源码；common 构建配置仍可浏览。仓库、common、工作区、各 target 的 build/.gradle/.idea/run/runs/out，以及根 .git 和临时目录必须排除，不得把浏览目录声明为 Java 源码根。
- `idea-workspace/gradle.properties` 的 `workspace_main_target` 选择唯一主 target。工作区 composite build 共用工作区的 Gradle/JVM，不使用主 target wrapper；切换前核对兼容性，不能用一个工作区导入全部加载器插件。浏览仓库根不等于导入根 Gradle 工程；各目标独立 wrapper 和根聚合入口仍保留。
- 版本差异的登记点是各 target 的 `commonJava { exclude '<路径>' }` 块，只过滤 common 来源的文件，不影响 target 自己的源码。不得改用 `sourceSets.main.java.exclude` 按相对路径过滤整个 main，也不得重复添加 common 源码目录。修改内容不需要同步任务，修改排除规则或构建配置后需重新加载 Gradle。
- 唯一能把代码从 `common` 拆到 `targets/<loader>-<mc-version>/` 的理由是：经阅读实际源码/API 确证该内容在不同 loader 或不同 Minecraft 版本之间存在差异。不得凭猜测拆分，也不得为了“代码好看”而拆分。
- `common` 现在不是独立的 Gradle 子项目，而是共享源码树：`common/build.gradle` 用 `java-library` + `net.neoforged.moddev.legacyforge 2.0.91`、toolchain 17，对着与 `targets/forge-1.20.1` 相同的 Forge 1.20.1 类路径独立编译与测试（`gradlew -p common build` / `gradlew -p common test`）。
- 不要用运行时版本判断、反射或同名 class 覆盖来兼容不同 target；不同 API 应由各 target 的适配器实现。
- 一个发布 jar 只对应一个 loader 与一个 Minecraft 版本，禁止 universal jar。

## 文件与配置约定

| 内容 | 位置 | 规则 |
| --- | --- | --- |
| 共享 Java 代码 | `common/src/main/java/` | 放所有没有确证版本差异的代码，可引用 Minecraft 与 loader 类型；确证有版本差异的文件在该 target 的 `commonJava` 中 `exclude`。 |
| 共享资源 | `common/src/main/resources/` | 会自动合并到所有 target 的最终 jar。 |
| 目标专属资源 | `targets/<name>/src/main/resources/` | 仅放该版本/loader 专属资源。 |
| Loader metadata | target 的 `src/main/resources/` | 保留在 target；Fabric、Forge、NeoForge 格式不可共用。 |
| 版本/loader 参数 | `targets/<name>/gradle.properties` | 不放在仓库根 `gradle.properties`。 |
| 共享模组信息 | 根 `gradle.properties` | 仅 `mod_*` 和 Gradle 运行参数。 |
| 本地 jar 依赖 | `targets/<name>/libs/` | 自动作为 `implementation` 依赖读取；不需要逐条声明。 |
| 发布配置 | `gradle/target-conventions/publish.gradle` | 统一管理，target 不复制发布逻辑。 |

`libs/` 中的普通 jar 不会自动带来传递依赖；依赖的其他 jar 也必须放入同一个 `libs/`，或改用正常的 Maven 依赖声明。不要把 `*-sources.jar`、`*-javadoc.jar` 或构建产物误放入此目录。

共享资源与 target 资源若有同路径文件，必须明确选择唯一归属；不要依赖覆盖顺序。加载器 metadata、Mixin 配置、access widener/access transformer 和版本专属语言文件一律归 target。

## 日常开发

1. 先判断改动是 `common`、单个 target、多个 target，还是构建/发布配置。
2. 单 target 改动只修改对应 `targets/<name>/`；不因方便而改动其他版本。
3. 改动默认放入 `common`；只有经源码确证某段内容存在版本差异时，才把它移入对应 target，并在该 target 的 `commonJava` 里 `exclude` 对应 common 路径。
4. 改动资源、metadata、Mixin、注册、事件、网络或渲染时，除构建外必须做相应的运行验证。
5. 不提交 token、账号、密码、私有仓库凭据、IDE 运行缓存或 `build/` 输出。

### 必须使用 AutoJS 热调试

- 游戏运行时调试与行为验证必须通过 AutoJS MCP 的热执行/热调试完成：先 `status` 确认可用 side 与引擎，再用 `eval_js` 注入短脚本、触发行为、回读真实状态并形成可重复断言。禁止只凭构建成功、源码推测或临时日志宣称运行行为正确。
- 每个 target 在加载器配置完成后应用 `gradle/target-conventions/hot-debug.gradle`；AutoJS 来自 Sighs Maven，Rhino 必需，有对应发布物时加载 KubeJS。坐标只放 target 的 `debug_*` 属性，不维护中央版本名单。Fabric 1.21.1 / 26.1 当前仅有 Rhino 模式，不得伪造 KubeJS 坐标或假定其事件/日志工具存在。
- 调试依赖仅进入开发游戏运行配置；不得写成 common 的编译依赖、嵌入最终 jar、写入玩家端必需 metadata 或发布依赖。Forge 使用重映射配置并显式补齐传递依赖，不得把 SRG 生产 jar 直接当作开发映射 jar。
- 启动前执行 `verifyHotDebug`，再用对应 target 的 `runClient` / `runServer` 启动。默认探活 `http://127.0.0.1:25585/health`，MCP 地址为 `/mcp`；多实例用 `AUTOJS_PORT` 分配不同端口。首次服务端 EULA 由用户阅读并接受，不能代为接受。
- 每次热执行检查 `isError`、`ok` 与 `diagnostics`，成功后还须回读状态。改变权威世界数据使用 server side；界面、输入和后台调试使用 client side，可执行 `AutoJS.background(true)`，结束后恢复。
- 修改脚本用 `reload_scripts`；KubeJS 模式配合 `kubejs_log` 检查错误，Rhino 模式重建作用域后重新注入脚本。配方/标签/战利品表按需另做 `/reload`。Java、Mixin 和启动期注册内容不支持靠脚本重载替换，仍需构建重启后用 AutoJS 验证。
- 端点默认有任意代码执行能力，只允许本机调试；不得暴露公网或用于玩家生产环境。共享环境配置认证 token，不提交凭据，不改动无关世界和文件。详细用法见 README 的 AutoJS 章节与上游 `SKILL.md`（本机 `D:\work\AutoJS\SKILL.md`，或从 AutoJS jar 提取）。
- 提交前记录 target、引擎模式、side、执行的脚本及返回断言。依赖解析失败、端点不可用或实例无法启动时明确报告阻塞，不能跳过 AutoJS 验证后标记完成，也不能用本地替代 jar 冒充 Maven 发布物验证。

### 初始化

新建项目时运行 `scripts/init-project.ps1`，用法见 [README](README.md#初始化新项目)。除包路径、类名、mod id、元数据和资源命名外，脚本预先读取 `scripts/templates/*.md.template`，按实际 target 描述文件与工作区配置生成项目版 README.md 和 AGENTS.md，不保留模板初始化教程。项目版保留共享源码、独立工具链、IDEA 双模式和 AutoJS 规则，验证状态明确待验证，不编造业务功能。详细维护、发布和迁移参考仍在 docs 中。

初始化写入 `.project-initialized` 标记，必须纳入版本控制；即使项目名、包名和 mod id 与模板相同，也禁止再次初始化覆盖维护者文档。后续手工维护 README.md、AGENTS.md 和支持矩阵，不因开发任务自动重写整份文档。修改模板规则时同步项目文档模板，并在隔离副本验证初始化结果及重复运行拒绝行为。`-License` 仅设置元数据与文档声明，不替换 LICENSE 正文，维护者必须核对授权。

### 构建命令

每个 target 是独立 Gradle 根工程，应在它自己的目录中构建：

```powershell
cd targets\forge-1.20.1
.\gradlew.bat clean build
```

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

根项目仅通过 composite build 导入 `common`，根 `build` 默认构建并测试 common。根构建与 CI 都自动扫描 `targets/` 直属目录，复用 `ci.properties` 的 `ci.enabled` 与 `ci.java`，禁止维护固定版本列表。`-Ptarget=<name> build` 调用对应已启用 target 自己的 wrapper，沿用根 Gradle 的运行 JDK；`-Ptarget` 与 `-PallTargets=true` 不可同时使用。`-PallTargets=true` 聚合所有已启用且 `ci.java` 不高于当前 Gradle JVM 的目标，并打印需要更高 JDK 而跳过的目标。根 wrapper 本身也必须支持所用 JDK；否则应在 target 目录使用其自己的 wrapper 独立构建。

### 发布

在对应 target 内运行 `publishMods` 可手动发布该 target 的 jar 到 CurseForge 和 Modrinth。根 `gradle.properties` 中配置非敏感项目 ID；token 只通过环境变量提供：

```powershell
$env:CURSEFORGE_TOKEN = '...'
$env:MODRINTH_TOKEN = '...'
.\gradlew.bat publishMods
```

发布前必须执行该 target 的 `clean build`，检查 jar 内的 metadata、共享 class、共享资源和版本范围。不要从根项目或错误 target 发布。

## 将既有项目迁入本框架

迁移应以“先可构建、再抽取共享代码、最后验证行为”为顺序，禁止先删除旧工程再尝试恢复。

1. **盘点原项目**：记录 Minecraft 版本、loader、JDK、Gradle、mappings、入口、Mixin、资源、数据生成、依赖与运行配置。
2. **建立 target**：为每个 `(loader, Minecraft 版本)` 建立 `targets/<loader>-<mc-version>/` 独立工程，包含 wrapper、`settings.gradle` 与本地 `gradle.properties`。加载自身插件后应用 `../../gradle/target-conventions/shared.gradle` 直接接入 common 原源码、资源和测试。target settings 不再导入独立 common build；不要复制共享源码、手工重复接入源码集，也不要使用 common jar 或 `project(':common')` 依赖。
3. **复制专属层**：将入口、注册、事件、Mixin、渲染、网络、metadata 和版本专属资源放入对应 target；不要在一个 target 放多版本分支。
4. **抽取 common**：把没有确证版本差异的代码（包括引用 Minecraft 与 loader 类型的那部分）迁到 `common`；只有经源码确证存在版本差异的部分才留在 target，并在该 target 的 `commonJava` 里 `exclude` 对应路径。
5. **迁移资源**：所有 target 共用的 assets/data/lang 放到 `common/src/main/resources/`；将 Fabric/Forge/NeoForge metadata 与版本专属 Mixin 配置保留在 target。
6. **迁移依赖**：可从公开仓库解析的依赖写入对应 target 的 `build.gradle`；仅本地提供的 jar 放入该 target 的 `libs/`。`common` 只用一份固定的 loader 类路径（见 `common/build.gradle`）独立编译，某个 target 专属的加载器依赖仍写在对应 target。
7. **迁移配置**：模组名称、ID、许可证、作者、描述等共享值放根 `gradle.properties`；Minecraft、loader、mappings、版本范围和 JDK 相关值放 target 本地属性。
8. **逐 target 验证**：使用要求的 JDK 运行 `clean build`，检查 jar 内容，并做最小 client 与 dedicated server 启动验证；涉及数据或资源时额外运行 data generation/reload 验证。
9. **记录差异**：不能立即统一的 API 或行为差异写入 `docs/version-differences/`，由 target 适配实现，不能以 common 中的版本判断掩盖。
10. **清理旧结构**：只有所有迁入 target 均可构建且已验证后，才删除旧代码、旧资源与旧构建入口。

## 提交前检查

- `common` 只放没有确证版本差异的代码；有确证差异的文件已在对应 target 的 `commonJava` 中 `exclude` 并改为 target 自己的实现。
- 每个新增/修改的 target 使用正确 JDK 独立构建。
- 最终 jar 含正确 metadata、目标专属资源与共享 class/resources。
- 本地 `libs/` 内容明确且没有误提交的旧 jar。
- 发布相关改动不包含 token；项目 ID、版本类型、依赖关系和 changelog 已确认。
- README、版本差异文档和支持矩阵与实际 target 一致。
