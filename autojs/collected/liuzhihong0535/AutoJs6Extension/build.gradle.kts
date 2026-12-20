import java.io.File

plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.1.0"
    id("org.jetbrains.intellij.platform")
}

group = "com.autojs6"
version = "2.2.0"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        webstorm("2025.3.2", useInstaller = false)
    }

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")

    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(21)
}

intellijPlatform {
    pluginConfiguration {
        name = "AutoJs6 Connector"
        version = project.version.toString()

        ideaVersion {
            sinceBuild = "253.0"
            untilBuild = provider { null }
        }
    }

    signing {
        certificateChain = System.getenv("CERTIFICATE_CHAIN")
        privateKey = System.getenv("PRIVATE_KEY")
        password = System.getenv("PRIVATE_KEY_PASSWORD")
    }

    publishing {
        token = System.getenv("PUBLISH_TOKEN")
    }
}

val esbuildVersion = "0.24.2"

tasks {
    withType<JavaCompile> {
        sourceCompatibility = "21"
        targetCompatibility = "21"
    }

    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
        }
    }

    test {
        useJUnitPlatform()
    }

    patchPluginXml {
        sinceBuild = "253.0"
        untilBuild = provider { null }
    }

    register<Exec>("downloadEsbuild") {
        group = "build"
        description = "Download esbuild binary via npm for script bundling"
        val osName = System.getProperty("os.name").lowercase()
        val arch = System.getProperty("os.arch").lowercase()
        val npmPackage = when {
            osName.contains("win") && arch.contains("aarch64") -> "@esbuild/win32-arm64"
            osName.contains("win") -> "@esbuild/win32-x64"
            osName.contains("mac") && arch.contains("aarch64") -> "@esbuild/darwin-arm64"
            osName.contains("mac") -> "@esbuild/darwin-x64"
            else -> "@esbuild/linux-x64"
        }
        val outputDir = File(layout.buildDirectory.get().asFile.absolutePath, "esbuild")
        val binaryName = if (osName.contains("win")) "esbuild.exe" else "esbuild"
        val outputFile = File(outputDir, binaryName)
        val tempDir = File(outputDir, "tmp")

        outputs.file(outputFile)

        doFirst {
            tempDir.deleteRecursively()
            tempDir.mkdirs()
            outputDir.mkdirs()
        }

        val npmCmd = if (osName.contains("win")) "npm.cmd" else "npm"
        commandLine(npmCmd, "install", "--prefix", tempDir.absolutePath, "${npmPackage}@${esbuildVersion}", "--no-save")
        isIgnoreExitValue = false

        doLast {
            // Find and copy the esbuild binary from node_modules
            val pkgDir = File(tempDir, "node_modules/${npmPackage.substring(1)}")
            val src = File(pkgDir, binaryName)
            if (!src.exists()) {
                val found = tempDir.walkTopDown().find { it.nameWithoutExtension == "esbuild" && it.isFile }
                if (found != null) {
                    found.copyTo(outputFile, overwrite = true)
                } else {
                    throw GradleException("esbuild binary not found in ${tempDir.absolutePath}")
                }
            } else {
                src.copyTo(outputFile, overwrite = true)
            }
            tempDir.deleteRecursively()
            if (!osName.contains("win")) {
                outputFile.setExecutable(true)
            }
            println("[downloadEsbuild] Saved to ${outputFile.absolutePath}")
        }
    }

    register<Copy>("copyEsbuildToResources") {
        group = "build"
        description = "Copy esbuild binary to plugin resources (build/resources/main/bin/)"
        dependsOn("downloadEsbuild")
        val osName = System.getProperty("os.name").lowercase()
        val binaryName = if (osName.contains("win")) "esbuild.exe" else "esbuild"
        val esbuildDir = File(layout.buildDirectory.get().asFile.absolutePath, "esbuild")
        from(File(esbuildDir, binaryName))
        into(File(layout.buildDirectory.get().asFile.absolutePath, "resources/main/bin"))
    }

    processResources {
        dependsOn("copyEsbuildToResources")
    }
}
