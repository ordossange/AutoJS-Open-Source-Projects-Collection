/**
 * Rapid OCR (https://github.com/RapidAI/RapidOCR) build script (Kotlin DSL).
 *
 * Created by SuperMonster003 on Sep 19, 2024.
 * Transformed by SuperMonster003 on Sep 30, 2025.
 */

import groovy.json.JsonSlurper
import java.net.URI
import java.security.MessageDigest

plugins {
    id("org.autojs.build.utils")
    id("org.autojs.build.properties")
    id("org.autojs.build.jvm-convention")
    id("com.android.library")
    id("kotlin-parcelize")
}

ext {
    set("projectName", "Rapid OCR (PP-OCRv3 Mobile)")
}

val versionMap = mapOf(
    "OFFICIAL_NAME" to "1.3.0", /* From original build.gradle file. */
    "MIN_SDK" to props["MIN_SDK"].toInt(),
    "COMPILE_SDK" to props["COMPILE_SDK"].toInt(),
    "TARGET_SDK" to props["TARGET_SDK"].toInt(),
    "NDK" to props["RAPID_OCR/NDK"],
    "CMAKE" to props["RAPID_OCR/CMAKE"],
    "ONNX" to props["RAPID_OCR/ONNX"],
    "ONNX_RUNTIME" to props["RAPID_OCR/ONNX_RUNTIME"],
    "OPENCV" to props["RAPID_OCR/OPENCV"],
)

val nameMap = mapOf(
    "PROJECT" to extensions.extraProperties["projectName"] as String,
    "ONNX" to "Onnx",
    "OPENCV" to "OpenCV",
    "ONNX_RUNTIME" to "Onnx Runtime",
    "NDK" to "NDK",
    "CMAKE" to "Cmake",
)

val libsToDeploy = listOf(
    utils.newLibDeployer(
        project,
        nameMap["ONNX"] as String,
        "https://github.com/RapidAI/RapidOcrOnnx/releases/download/${versionMap["ONNX"]}/Project_RapidOcrOnnx-${versionMap["ONNX"]}.7z",
    ).apply {
        setSourceDir("/Project_RapidOcrOnnx-${versionMap["ONNX"]}/models/")
        setDestDir("/src/main/assets/models/")
    },
)

utils.configureLibraryLifecycleHooks(
    project,
    nameMap["PROJECT"] as String,
    listOf("ONNX", "ONNX_RUNTIME", "OPENCV", "NDK", "CMAKE")
        .map { "${nameMap[it] ?: it}: ${versionMap[it]}" },
    libsToDeploy,
    "isCleanupRapidOcr",
    listOf(".cxx"),
)

val onnxRuntimeNative by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
    isTransitive = false
}
dependencies {
    onnxRuntimeNative("com.microsoft.onnxruntime:onnxruntime-android:${versionMap["ONNX_RUNTIME"]}@aar")
}
val onnxRuntimeNativeDirectory = layout.buildDirectory.dir("onnxruntime-native")
val extractOnnxRuntimeNative by tasks.registering(Sync::class) {
    from({ zipTree(onnxRuntimeNative.singleFile) }) {
        include("headers/**", "jni/**/libonnxruntime.so")
    }
    into(onnxRuntimeNativeDirectory)
}

val rapidOcrAbis = listOf("armeabi-v7a", "arm64-v8a", "x86_64", "x86")

fun File.sha256String(): String {
    val digest = MessageDigest.getInstance("SHA-256")
    inputStream().use { input ->
        val buffer = ByteArray(1 shl 16)
        while (true) {
            val read = input.read(buffer)
            if (read < 0) break
            digest.update(buffer, 0, read)
        }
    }
    return digest.digest().joinToString("") { "%02x".format(it.toInt() and 0xff) }
}

// Private OpenCV: libRapidOcr.so statically links the core and imgproc libraries of the official
// OpenCV Android SDK. The record pins the release archive and every static library per ABI;
// tools/opencv/opencv_sdk_provenance.py regenerates it for an upgrade.
val openCvVersion = versionMap["OPENCV"] as String
val openCvSdkProvenanceFile = rootProject.file("libs/opencv-android-sdk-$openCvVersion.provenance.json")

@Suppress("UNCHECKED_CAST")
val openCvSdkProvenance = JsonSlurper().parse(openCvSdkProvenanceFile) as Map<String, Any?>

@Suppress("UNCHECKED_CAST")
val openCvSdkUpstream = openCvSdkProvenance["upstream"] as Map<String, Any?>

@Suppress("UNCHECKED_CAST")
val openCvSdkStaticLibraries = openCvSdkProvenance["staticLibraries"] as Map<String, Map<String, String>>
require(openCvSdkProvenance["opencvVersion"] == openCvVersion) {
    "${openCvSdkProvenanceFile.name} does not describe OpenCV $openCvVersion"
}
require(rapidOcrAbis.all(openCvSdkStaticLibraries::containsKey)) {
    "${openCvSdkProvenanceFile.name} must record the static libraries of every ABI: $rapidOcrAbis"
}
val openCvSdkArchive = layout.projectDirectory.file("cache/opencv-$openCvVersion-android-sdk.zip").asFile
val openCvSdkDirectory = layout.buildDirectory.dir("opencv-android-sdk-$openCvVersion")

val downloadOpenCvSdk by tasks.registering {
    group = "rapidocr"
    description = "Downloads and verifies the official OpenCV $openCvVersion Android SDK."
    inputs.file(openCvSdkProvenanceFile)
    outputs.file(openCvSdkArchive)
    doLast {
        val expected = openCvSdkUpstream["archiveSha256"] as String
        if (!openCvSdkArchive.isFile || !openCvSdkArchive.sha256String().equals(expected, ignoreCase = true)) {
            val url = openCvSdkUpstream["archive"] as String
            val partial = File(openCvSdkArchive.path + ".part")
            openCvSdkArchive.parentFile.mkdirs()
            logger.lifecycle("Downloading OpenCV $openCvVersion Android SDK: $url")
            URI(url).toURL().openStream().use { input -> partial.outputStream().use { output -> input.copyTo(output) } }
            val actual = partial.sha256String()
            if (!actual.equals(expected, ignoreCase = true)) {
                partial.delete()
                throw GradleException("SHA-256 mismatch for $url: expected=$expected actual=$actual")
            }
            openCvSdkArchive.delete()
            check(partial.renameTo(openCvSdkArchive)) { "Unable to move ${partial.path} to ${openCvSdkArchive.path}" }
        }
    }
}

val extractOpenCvSdk by tasks.registering(Sync::class) {
    group = "rapidocr"
    description = "Extracts and verifies the static OpenCV $openCvVersion libraries for libRapidOcr.so."
    dependsOn(downloadOpenCvSdk)
    inputs.file(openCvSdkProvenanceFile)
    from({ zipTree(openCvSdkArchive) }) {
        include(
            "OpenCV-android-sdk/sdk/native/jni/**",
            "OpenCV-android-sdk/sdk/native/staticlibs/**",
            "OpenCV-android-sdk/sdk/native/3rdparty/**",
            // Only for the SDK's CMake export check; libRapidOcr.so never links or ships it.
            "OpenCV-android-sdk/sdk/native/libs/**",
        )
        // Keep sdk/native: the SDK's CMake exports locate libraries relative to that layout.
        eachFile { relativePath = RelativePath(true, *relativePath.segments.drop(1).toTypedArray()) }
        includeEmptyDirs = false
    }
    into(openCvSdkDirectory)
    doLast {
        val nativeDir = openCvSdkDirectory.get().dir("sdk/native").asFile
        rapidOcrAbis.forEach { abi ->
            openCvSdkStaticLibraries.getValue(abi).forEach { (relative, expected) ->
                val actual = nativeDir.resolve(relative).takeIf(File::isFile)?.sha256String()
                if (!expected.equals(actual, ignoreCase = true)) {
                    throw GradleException("OpenCV static library mismatch for $abi/$relative: expected=$expected actual=$actual")
                }
            }
        }
    }
}

// Provenance records pin the exact ONNX Runtime AAR and model assets validated on 4 KB and 16 KB devices.
// zh-CN: 来源记录固定了在 4 KB 与 16 KB 设备上验证过的 ONNX Runtime AAR 与模型资产.
val onnxRuntimeProvenanceFile = layout.projectDirectory.file("onnxruntime.provenance.json")
val modelsProvenanceFile = layout.projectDirectory.file("models.provenance.json")
val modelsDirectory = layout.projectDirectory.dir("src/main/assets/models")
val expectedOnnxRuntimeVersion = versionMap["ONNX_RUNTIME"] as String
val expectedModelsVersion = versionMap["ONNX"] as String
val verifyThirdPartyProvenance by tasks.registering {
    group = "verification"
    description = "Verifies the ONNX Runtime AAR and bundled models against the recorded SHA-256 provenance"
    val onnxRuntimeAar = onnxRuntimeNative
    val stamp = layout.buildDirectory.file("provenance/verified.txt")
    inputs.files(onnxRuntimeAar).withPropertyName("onnxRuntimeAar")
    inputs.files(onnxRuntimeProvenanceFile, modelsProvenanceFile).withPropertyName("provenance")
    inputs.files(fileTree(modelsDirectory)).withPropertyName("models")
    outputs.file(stamp)
    doLast {
        fun sha256(file: File): String {
            val digest = MessageDigest.getInstance("SHA-256")
            file.inputStream().use { input ->
                val buffer = ByteArray(1 shl 16)
                while (true) {
                    val read = input.read(buffer)
                    if (read < 0) break
                    digest.update(buffer, 0, read)
                }
            }
            return digest.digest().joinToString("") { "%02x".format(it.toInt() and 0xff) }
        }

        fun verify(label: String, file: File, bytes: Long, expectedSha256: String) {
            check(file.isFile) { "$label is missing: $file" }
            check(file.length() == bytes) { "$label size mismatch: expected=$bytes actual=${file.length()} ($file)" }
            val actual = sha256(file)
            check(actual.equals(expectedSha256, ignoreCase = true)) {
                "$label SHA-256 mismatch: expected=$expectedSha256 actual=$actual ($file)"
            }
        }

        val slurper = JsonSlurper()
        val onnxRuntime = slurper.parse(onnxRuntimeProvenanceFile.asFile) as Map<*, *>
        check(onnxRuntime["version"] == expectedOnnxRuntimeVersion) {
            "onnxruntime.provenance.json records ${onnxRuntime["version"]}, but RAPID_OCR_ONNX_RUNTIME_VERSION is $expectedOnnxRuntimeVersion"
        }
        val artifact = onnxRuntime["artifact"] as Map<*, *>
        verify("ONNX Runtime AAR", onnxRuntimeAar.singleFile, (artifact["bytes"] as Number).toLong(), artifact["sha256"] as String)

        val models = slurper.parse(modelsProvenanceFile.asFile) as Map<*, *>
        check(models["version"] == expectedModelsVersion) {
            "models.provenance.json records ${models["version"]}, but RAPID_OCR_ONNX_VERSION is $expectedModelsVersion"
        }
        val assets = models["assets"] as List<*>
        check(assets.isNotEmpty()) { "models.provenance.json lists no assets" }
        // Everything in the directory is packaged into APK assets, so unrecorded files are rejected.
        // zh-CN: 目录中的全部文件都会打包进 APK assets, 因此拒绝未记录的文件.
        val recorded = assets.map { (it as Map<*, *>)["file"] as String }.toSet()
        val present = modelsDirectory.asFile.listFiles()?.map { it.name }?.toSet().orEmpty()
        check(present == recorded) {
            "Model assets differ from models.provenance.json: unexpected=${(present - recorded).sorted()} missing=${(recorded - present).sorted()}"
        }
        assets.forEach { entry ->
            val asset = entry as Map<*, *>
            val name = asset["file"] as String
            verify("Model asset $name", modelsDirectory.file(name).asFile, (asset["bytes"] as Number).toLong(), asset["sha256"] as String)
        }

        stamp.get().asFile.apply {
            parentFile.mkdirs()
            writeText("onnxruntime=${artifact["sha256"]}\nmodels=${assets.size}\n")
        }
    }
}
extractOnnxRuntimeNative.configure { dependsOn(verifyThirdPartyProvenance) }

tasks.configureEach {
    if (name == "preBuild" || name.startsWith("configureCMake") || name.startsWith("buildCMake")) {
        dependsOn(verifyThirdPartyProvenance, extractOnnxRuntimeNative, extractOpenCvSdk)
    }
}

android {

    namespace = "com.benjaminwan.ocrlibrary"
    version = versionMap["OFFICIAL_NAME"] as String

    ndkVersion = versionMap["NDK"] as String
    compileSdk = versionMap["COMPILE_SDK"] as Int

    defaultConfig {
        minSdk = versionMap["MIN_SDK"] as Int

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")

        externalNativeBuild {
            cmake {
                arguments += "-DOPENCV_SDK_NATIVE_DIR=${openCvSdkDirectory.get().dir("sdk/native").asFile.invariantSeparatorsPath}"
                arguments += "-DONNXRUNTIME_NATIVE_DIR=${onnxRuntimeNativeDirectory.get().asFile.invariantSeparatorsPath}"
                arguments += "-DANDROID_STL=c++_shared"
                abiFilters += rapidOcrAbis
            }
        }
    }

    lint {
        targetSdk = versionMap["TARGET_SDK"] as Int
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = versionMap["CMAKE"] as String
        }
    }
}

dependencies {
    implementation(fileTree(mapOf("include" to listOf("*.jar"), "dir" to "libs")))

    testImplementation(libs.junit)
    androidTestImplementation(libs.test.ext.junit)
    androidTestImplementation(libs.test.espresso.core)

    implementation(libs.core.ktx)
    implementation(libs.appcompat)
}
