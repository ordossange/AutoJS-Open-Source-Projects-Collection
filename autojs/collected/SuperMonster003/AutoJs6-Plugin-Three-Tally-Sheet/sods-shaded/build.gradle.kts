import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import java.security.MessageDigest

// Roadmap D233, D244 and P6.2: SODS (the ODS engine, Unlicense) with its references to the StAX API (javax.xml.stream,
// absent on Android) rewritten to the package libs/poi-shaded-<poi>.jar relocates it to, plus replacement classes of
// SODS in src/main/java (roadmap Q146 (a), D273, D278: Cell, StylesParser, SettingsParser, OdsReader, OdfEncryption,
// ColumnStyle, SheetParser, OdsWritter, Compressor, ConditionalFormat, StyleWriter) and the bridge class SodsBridge; the project's own classes take precedence over those of the SODS jar when Shadow merges them. Only SODS is merged:
// the StAX API and its aalto-xml implementation stay in the POI jar, which is not rebuilt (its digest stays the same).
// Like poi-shaded, the app module does not depend on this project: it consumes the checked-in copy
// libs/sods-shaded-<version>.jar, verified by SHA-256, and CI rebuilds the jar here and compares it byte for byte
// (.python/verify_poi_shaded.py checks both jars).
// zh-CN: 路线图 D233, D244 与 P6.2: SODS (ODS 引擎, Unlicense), 其对 StAX API (javax.xml.stream, Android 没有) 的引用改写为
// libs/poi-shaded-<poi>.jar 重定位后的包名, 外加 src/main/java 里的 SODS 替换类 (路线图 Q146 (a), D273, D278: Cell, StylesParser,
// SettingsParser, OdsReader, OdfEncryption, ColumnStyle, SheetParser, OdsWritter, Compressor, ConditionalFormat, StyleWriter)
// 与桥接类 SodsBridge; Shadow 合并时工程自身的类先于 SODS jar 里的同名类.
// 只合并 SODS: StAX API 与 aalto-xml 实现仍在 POI jar 里, 该 jar 不重建 (摘要不变).
// 与 poi-shaded 相同, app 模块不依赖本工程: 它使用入库的 libs/sods-shaded-<版本>.jar 并按 SHA-256 校验, CI 在这里重建 jar 并
// 逐字节比对 (.python/verify_poi_shaded.py 校验两个 jar).

plugins {
    `java-library`
    id("com.gradleup.shadow")
}

// The replacement classes are compiled to the Java 8 bytecode level of SODS 1.10.1 with a fixed JDK, so that the rebuilt
// jar is identical byte for byte on every machine.
// zh-CN: 替换类按 SODS 1.10.1 的字节码级别 Java 8 编译, 并固定 JDK, 使重建的 jar 在各机器上逐字节一致.
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(8)
    options.encoding = "UTF-8"
    options.compilerArgs.add("-Xlint:-options")
}

val sodsVersion: String = libs.versions.sods.get()
val relocatedStaxPackage = "io.github.supermonster003.shaded.javax.xml.stream"
val checkedInJar: File = rootProject.file("libs/sods-shaded-$sodsVersion.jar")
val checkedInDigest: File = rootProject.file("libs/sods-shaded.sha256")

dependencies {
    // SODS has no runtime dependencies of its own (its pom lists only test scopes).
    // zh-CN: SODS 自身没有运行时依赖 (pom 里只有测试范围的依赖).
    implementation(libs.sods)
}

tasks.named<ShadowJar>("shadowJar") {
    archiveBaseName.set("sods-shaded")
    archiveVersion.set(sodsVersion)
    archiveClassifier.set("")

    // Reproducible output: the jar is checked in and compared after every rebuild.
    // zh-CN: 可复现的输出: jar 入库, 每次重建后比对.
    isPreserveFileTimestamps = false
    isReproducibleFileOrder = true

    relocate("javax.xml.stream", relocatedStaxPackage)
    // Nothing of javax ships in this jar: the relocated StAX API comes from libs/poi-shaded-<poi>.jar.
    // zh-CN: 本 jar 不带任何 javax 类: 重定位后的 StAX API 来自 libs/poi-shaded-<poi>.jar.
    exclude("javax/**")
    exclude("module-info.class")
    exclude("META-INF/versions/**")
    exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA", "META-INF/*.EC")
    exclude("META-INF/maven/**")
    exclude("META-INF/INDEX.LIST")
}

// Copies the rebuilt jar into libs/ and rewrites libs/sods-shaded.sha256. Run it only when the SODS version or a
// replacement class changes.
// zh-CN: 把重建的 jar 复制到 libs/ 并改写 libs/sods-shaded.sha256. 仅在 SODS 版本或替换类变化时运行.
tasks.register("updateSodsShadedJar") {
    group = "sods-shaded"
    description = "Copies the rebuilt SODS jar into libs/ and updates its SHA-256 file."
    val shadowJar = tasks.named<ShadowJar>("shadowJar")
    dependsOn(shadowJar)
    doLast {
        val built = shadowJar.get().archiveFile.get().asFile
        rootProject.file("libs").listFiles { file -> file.name.matches(Regex("sods-shaded-.+\\.jar")) && file != checkedInJar }
            ?.forEach { it.delete() }
        built.copyTo(checkedInJar, overwrite = true)
        checkedInDigest.writeText("${sha256(checkedInJar)}  ${checkedInJar.name}\n")
        println("Updated ${checkedInJar.name}: ${sha256(checkedInJar)} (${checkedInJar.length()} bytes)")
    }
}

// Rebuilds the jar and fails unless it equals the checked-in copy byte for byte.
// zh-CN: 重建 jar, 与入库副本不完全一致时失败.
tasks.register("verifySodsShadedJar") {
    group = "sods-shaded"
    description = "Rebuilds the SODS jar and compares it with the checked-in copy."
    val shadowJar = tasks.named<ShadowJar>("shadowJar")
    dependsOn(shadowJar)
    doLast {
        val built = shadowJar.get().archiveFile.get().asFile
        val expected = checkedInDigest.readText().trim().substringBefore(' ')
        val actualBuilt = sha256(built)
        val actualCheckedIn = sha256(checkedInJar)
        check(actualCheckedIn == expected) {
            "${checkedInJar.name} does not match libs/sods-shaded.sha256: $actualCheckedIn != $expected"
        }
        check(actualBuilt == expected) {
            "The rebuilt ${built.name} differs from the checked-in copy: $actualBuilt != $expected"
        }
        println("SODS_SHADED_VERIFY|PASS|$actualBuilt")
    }
}

// The Maven modules merged into the jar, as `group:artifact=version` (roadmap D46, D244). .python/generate_third_party_notices.py
// reads this lock; verifySodsShadedModulesLock runs with verifySodsShadedJar in CI.
// zh-CN: 合并进 jar 的 Maven 模块, 每行 `group:artifact=version` (路线图 D46, D244). .python/generate_third_party_notices.py 读取
// 此锁; verifySodsShadedModulesLock 在 CI 中随 verifySodsShadedJar 运行.
val sodsShadedModulesLock: File = rootProject.file("locks/sods-shaded-modules.lock")

fun sodsShadedModulesLockText(modules: List<String>): String = buildString {
    append("# Maven modules merged into libs/sods-shaded-$sodsVersion.jar (roadmap D244), from the runtimeClasspath of :sods-shaded.\n")
    append("# Generated by `gradlew :sods-shaded:writeSodsShadedModulesLock`; `:sods-shaded:verifySodsShadedModulesLock` fails when the\n")
    append("# resolved graph differs. After a change, run `py .python/generate_third_party_notices.py`.\n")
    append("format=1\n")
    modules.forEach { append(it).append('\n') }
}

fun sodsShadedModules(): Provider<List<String>> = configurations.named("runtimeClasspath").flatMap { configuration ->
    configuration.incoming.artifacts.resolvedArtifacts.map { artifacts ->
        artifacts.mapNotNull { artifact ->
            (artifact.id.componentIdentifier as? ModuleComponentIdentifier)?.let { "${it.group}:${it.module}=${it.version}" }
        }.distinct().sortedBy { it.substringBefore('=') }
    }
}

tasks.register("writeSodsShadedModulesLock") {
    group = "sods-shaded"
    description = "Rewrites locks/sods-shaded-modules.lock from the runtime classpath of :sods-shaded."
    val modules = sodsShadedModules()
    val lockFile = sodsShadedModulesLock
    outputs.file(lockFile)
    outputs.upToDateWhen { false }
    doLast {
        lockFile.writeText(sodsShadedModulesLockText(modules.get()), Charsets.UTF_8)
        println("Wrote ${modules.get().size} modules to $lockFile")
    }
}

tasks.register("verifySodsShadedModulesLock") {
    group = "sods-shaded"
    description = "Fails when locks/sods-shaded-modules.lock differs from the runtime classpath of :sods-shaded."
    val modules = sodsShadedModules()
    val lockFile = sodsShadedModulesLock
    inputs.file(lockFile)
    mustRunAfter("writeSodsShadedModulesLock")
    doLast {
        val resolved = modules.get()
        check(lockFile.readText() == sodsShadedModulesLockText(resolved)) {
            "locks/sods-shaded-modules.lock is stale. Run `gradlew :sods-shaded:writeSodsShadedModulesLock`, " +
                "then `py .python/generate_third_party_notices.py`."
        }
        println("SODS_SHADED_MODULES_LOCK|PASS|${resolved.size}")
    }
}

fun sha256(file: File): String = MessageDigest.getInstance("SHA-256").let { digest ->
    file.inputStream().use { input ->
        val buffer = ByteArray(1 shl 16)
        while (true) {
            val read = input.read(buffer)
            if (read < 0) break
            digest.update(buffer, 0, read)
        }
    }
    digest.digest().joinToString("") { "%02x".format(it) }
}
