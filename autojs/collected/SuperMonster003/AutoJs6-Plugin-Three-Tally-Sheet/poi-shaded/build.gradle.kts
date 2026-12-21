import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import java.security.MessageDigest

// Roadmap D26, D27 and P0.1: Apache POI with every dependency it needs on Android merged into one jar, with the StAX
// API (javax.xml.stream, absent on Android) relocated together with its aalto-xml implementation. The app module does
// not depend on this project: it consumes the checked-in copy libs/poi-shaded-5.5.1.jar, verified by SHA-256, and CI
// rebuilds the jar here and compares it byte for byte (.python/verify_poi_shaded.py).
// zh-CN: 路线图 D26, D27 与 P0.1: Apache POI 连同它在 Android 上所需的全部依赖合并为一个 jar, StAX API (javax.xml.stream,
// Android 没有) 与它的 aalto-xml 实现一起重定位. app 模块不依赖本工程: 它使用入库的 libs/poi-shaded-5.5.1.jar 并按 SHA-256
// 校验, CI 在这里重建 jar 并逐字节比对 (.python/verify_poi_shaded.py).

plugins {
    `java-library`
    id("com.gradleup.shadow")
}

val poiVersion: String = libs.versions.poi.get()
val relocatedStaxPackage = "io.github.supermonster003.shaded.javax.xml.stream"
val checkedInJar: File = rootProject.file("libs/poi-shaded-$poiVersion.jar")
val checkedInDigest: File = rootProject.file("libs/poi-shaded.sha256")

// The replacement classes in src/main/java (CleanerUtil, ZipArchiveEntry) are compiled for Java 8, the bytecode level of
// POI 5.5.1, with a pinned JDK so that the rebuilt jar stays byte-identical across machines.
// zh-CN: src/main/java 里的替代类 (CleanerUtil, ZipArchiveEntry) 按 POI 5.5.1 的字节码级别 Java 8 编译, 并固定 JDK, 使重建的 jar 在各机器上逐字节一致.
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

dependencies {
    implementation(libs.poi)
    implementation(libs.poi.ooxml)
    implementation(libs.poi.ooxml.lite)
    implementation(libs.xmlbeans)
    // aalto-xml brings stax2-api; stax-api supplies the javax.xml.stream interfaces themselves (Apache-2.0, the API
    // jar of poi-on-android). Both are relocated with the package below.
    // zh-CN: aalto-xml 带入 stax2-api; stax-api 提供 javax.xml.stream 接口本身 (Apache-2.0, poi-on-android 所用的 API jar).
    // 两者都随下面的包一起重定位.
    implementation(libs.aalto.xml)
    implementation(libs.stax.api)
}

tasks.named<ShadowJar>("shadowJar") {
    archiveBaseName.set("poi-shaded")
    archiveVersion.set(poiVersion)
    archiveClassifier.set("")

    // Reproducible output: the jar is checked in and compared after every rebuild.
    // zh-CN: 可复现的输出: jar 入库, 每次重建后比对.
    isPreserveFileTimestamps = false
    isReproducibleFileOrder = true

    relocate("javax.xml.stream", relocatedStaxPackage)
    // Duplicate service files (POI providers, the three StAX factories, log4j property sources) must all reach the
    // merging transformer; every other duplicate keeps the default EXCLUDE.
    // zh-CN: 重复的服务文件 (POI provider, 三个 StAX 工厂, log4j 属性源) 都要交给合并转换器; 其他重复项保持默认的 EXCLUDE.
    filesMatching("META-INF/services/**") {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }
    mergeServiceFiles()

    // Android ships javax.xml.namespace and javax.xml.XMLConstants since API 8; only javax.xml.stream is missing.
    // zh-CN: Android 自 API 8 起自带 javax.xml.namespace 与 javax.xml.XMLConstants; 缺的只有 javax.xml.stream.
    exclude("javax/xml/namespace/**")
    exclude("javax/xml/XMLConstants.class")

    exclude("module-info.class")
    // Android has no multi-release jar support; the Java 9 variants would only clash with the base classes.
    // zh-CN: Android 不支持多版本 jar; Java 9 变体只会与基础类冲突.
    exclude("META-INF/versions/**")
    exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA", "META-INF/*.EC")
    exclude("META-INF/maven/**")
    exclude("META-INF/INDEX.LIST")
}

// Copies the rebuilt jar into libs/ and rewrites libs/poi-shaded.sha256. Run it only when the dependency line changes.
// zh-CN: 把重建的 jar 复制到 libs/ 并改写 libs/poi-shaded.sha256. 仅在依赖线变化时运行.
tasks.register("updatePoiShadedJar") {
    group = "poi-shaded"
    description = "Copies the rebuilt shaded jar into libs/ and updates its SHA-256 file."
    val shadowJar = tasks.named<ShadowJar>("shadowJar")
    dependsOn(shadowJar)
    doLast {
        val built = shadowJar.get().archiveFile.get().asFile
        built.copyTo(checkedInJar, overwrite = true)
        checkedInDigest.writeText("${sha256(checkedInJar)}  ${checkedInJar.name}\n")
        println("Updated ${checkedInJar.name}: ${sha256(checkedInJar)} (${checkedInJar.length()} bytes)")
    }
}

// Rebuilds the jar and fails unless it equals the checked-in copy byte for byte.
// zh-CN: 重建 jar, 与入库副本不完全一致时失败.
tasks.register("verifyPoiShadedJar") {
    group = "poi-shaded"
    description = "Rebuilds the shaded jar and compares it with the checked-in copy."
    val shadowJar = tasks.named<ShadowJar>("shadowJar")
    dependsOn(shadowJar)
    doLast {
        val built = shadowJar.get().archiveFile.get().asFile
        val expected = checkedInDigest.readText().trim().substringBefore(' ')
        val actualBuilt = sha256(built)
        val actualCheckedIn = sha256(checkedInJar)
        check(actualCheckedIn == expected) {
            "${checkedInJar.name} does not match libs/poi-shaded.sha256: $actualCheckedIn != $expected"
        }
        check(actualBuilt == expected) {
            "The rebuilt ${built.name} differs from the checked-in copy: $actualBuilt != $expected"
        }
        println("POI_SHADED_VERIFY|PASS|$actualBuilt")
    }
}

// The Maven modules merged into the jar, as `group:artifact=version` (roadmap D46). .python/generate_third_party_notices.py
// reads this lock next to locks/runtime-dependencies.lock; verifyPoiShadedModulesLock runs with verifyPoiShadedJar in CI.
// zh-CN: 合并进 jar 的 Maven 模块, 每行 `group:artifact=version` (路线图 D46). .python/generate_third_party_notices.py 与
// locks/runtime-dependencies.lock 一起读取此锁; verifyPoiShadedModulesLock 在 CI 中随 verifyPoiShadedJar 运行.
val poiShadedModulesLock: File = rootProject.file("locks/poi-shaded-modules.lock")

fun poiShadedModulesLockText(modules: List<String>): String = buildString {
    append("# Maven modules merged into libs/poi-shaded-$poiVersion.jar (roadmap D26, D46), from the runtimeClasspath of :poi-shaded.\n")
    append("# Generated by `gradlew :poi-shaded:writePoiShadedModulesLock`; `:poi-shaded:verifyPoiShadedModulesLock` fails when the\n")
    append("# resolved graph differs. After a change, run `py .python/generate_third_party_notices.py`.\n")
    append("format=1\n")
    modules.forEach { append(it).append('\n') }
}

fun poiShadedModules(): Provider<List<String>> = configurations.named("runtimeClasspath").flatMap { configuration ->
    configuration.incoming.artifacts.resolvedArtifacts.map { artifacts ->
        artifacts.mapNotNull { artifact ->
            (artifact.id.componentIdentifier as? ModuleComponentIdentifier)?.let { "${it.group}:${it.module}=${it.version}" }
        }.distinct().sortedBy { it.substringBefore('=') }
    }
}

tasks.register("writePoiShadedModulesLock") {
    group = "poi-shaded"
    description = "Rewrites locks/poi-shaded-modules.lock from the runtime classpath of :poi-shaded."
    val modules = poiShadedModules()
    val lockFile = poiShadedModulesLock
    outputs.file(lockFile)
    outputs.upToDateWhen { false }
    doLast {
        lockFile.writeText(poiShadedModulesLockText(modules.get()), Charsets.UTF_8)
        println("Wrote ${modules.get().size} modules to $lockFile")
    }
}

tasks.register("verifyPoiShadedModulesLock") {
    group = "poi-shaded"
    description = "Fails when locks/poi-shaded-modules.lock differs from the runtime classpath of :poi-shaded."
    val modules = poiShadedModules()
    val lockFile = poiShadedModulesLock
    inputs.file(lockFile)
    mustRunAfter("writePoiShadedModulesLock")
    doLast {
        val resolved = modules.get()
        check(lockFile.readText() == poiShadedModulesLockText(resolved)) {
            "locks/poi-shaded-modules.lock is stale. Run `gradlew :poi-shaded:writePoiShadedModulesLock`, " +
                "then `py .python/generate_third_party_notices.py`."
        }
        println("POI_SHADED_MODULES_LOCK|PASS|${resolved.size}")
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
