# 构建与运行

> 分离自 `AGENTS.md`。


Java 21 必需（本机：`G:\dev\Annihilation Protocol\tool\zulu-21`）。
**必须每次显式设 `JAVA_HOME=tool\zulu-21`**：本机环境变量默认指向 `C:\Program Files\Java\jre7`（Java 1.7.0_65），
不覆盖它 gradlew 会拿 jre7 启动 Gradle 8.8，直接失败并打印
`Gradle 8.8 requires Java 1.8 or later to run. You are currently using Java 1.7.`
依赖已缓存在工作区内的 `G:\dev\Annihilation Protocol\tool\.gradle`，gradle user home 指向该目录：

```powershell
$env:JAVA_HOME='G:\dev\Annihilation Protocol\tool\zulu-21'
./gradlew.bat -g "G:\dev\Annihilation Protocol\tool\.gradle" build        # 构建（本机失败，见下）
./gradlew.bat -g "G:\dev\Annihilation Protocol\tool\.gradle" runClient    # 客户端（agent 可后台自起，配合 AutoJS 自测）
./gradlew.bat -g "G:\dev\Annihilation Protocol\tool\.gradle" runServer
./gradlew.bat -g "G:\dev\Annihilation Protocol\tool\.gradle" runData
./gradlew.bat -g "G:\dev\Annihilation Protocol\tool\.gradle" runGameTestServer
```

> **本机现状：整包 `build` 跑不通，验收只到 `compileJava`**。`build/` 目录（含 `build/generated/sources/modMetadata/...`）
> 的 ACL 不含当前身份，写进去就是“拒绝访问”——这是环境问题，不要去改源码绕。能跑通的是（`--rerun-tasks` 强制实跑，避免 UP-TO-DATE 假通过）：
>
> ```powershell
> $env:JAVA_HOME='G:\dev\Annihilation Protocol\tool\zulu-21'
> & .\gradlew.bat -g 'G:\dev\Annihilation Protocol\tool\.gradle' `
>   --project-cache-dir 'G:\dev\Annihilation Protocol\tool\gradle-project-cache' `
>   -I 'G:\dev\Annihilation Protocol\tool\stage1-build-dirs.init.gradle' compileJava --rerun-tasks --console=plain
> ```
>
> `tool/stage1-build-dirs.init.gradle` 是会话内临时的重定向脚本（`tool/` 不入库）：它把 `buildDir` 挪到 `tool/gradle-build/`，
> 并注册 `exportRuntimeClasspath` 把运行时 classpath 写到 `tool/runtime-cp.txt`——裸 JVM 跑 `battle.Selftest`（不启动游戏）就靠它：
> `java -cp "tool/compile-out;<runtime-cp.txt>" SelftestRunner`。

若 gradle home 不在工作区内（沙箱会拒绝写入），可改用只读依赖缓存 + 工作区内可写 home，
无需联网（`--offline`）：

```powershell
$env:GRADLE_RO_DEP_CACHE='G:\.gradle\caches'
& 'G:\.gradle\wrapper\dists\gradle-8.8-bin\dl7vupf4psengwqhwktix4v1\gradle-8.8\bin\gradle.bat' `
  --offline -g "$PWD\.gradle-home" --console=plain build
```

> 注意：`GRADLE_RO_DEP_CACHE` 与 `-g` **不能指向同一个目录**（会报 `already open with different lock options`）。

Agent 可以自行实测：由自己后台 `runClient` 拉起客户端，再用 AutoJS（MCP 端点 `http://127.0.0.1:25585`，client / server 两端各自可调）在活着的游戏里跑脚本自测——建世界、摆方块、召唤实体、执行 `/ap` 命令并读回显、跑 `/ap selftest`。

回退条件只有两个：AutoJS 不可用（`run/mods` 里没有 AutoJS、端点探不通、两端都未注册），或需要人工判断画面/手感。此时才给出具体测试清单并请用户手测，并在报告里写明触发的是哪一条。

## 源码编码

`build.gradle` 里已设 `options.encoding = 'UTF-8'`：源码与 lang 文件含中文，Windows 默认 GBK 会乱码，**不要删掉这一行**。
