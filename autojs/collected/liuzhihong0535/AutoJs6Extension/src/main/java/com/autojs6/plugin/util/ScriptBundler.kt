package com.autojs6.plugin.util

import com.autojs6.plugin.AutoJs6Plugin
import com.intellij.openapi.diagnostic.Logger
import java.io.File
import java.util.concurrent.TimeUnit

object ScriptBundler {

    private val LOG = Logger.getInstance(ScriptBundler::class.java)
    private var cachedBinary: File? = null
    private const val BINARY_NAME_WINDOWS = "esbuild.exe"
    private const val BINARY_NAME_UNIX = "esbuild"

    fun bundle(scriptContent: String, filePath: String): String {
        if (!scriptContent.contains("require(") && !scriptContent.contains("import ")) {
            return scriptContent
        }

        val esbuildBinary = getEsbuildBinary()
        if (esbuildBinary == null) {
            val msg = "esbuild binary not available, sending script as-is"
            LOG.warn(msg)
            AutoJs6Plugin.getInstance().log("warn", "[Bundler] $msg")
            return scriptContent
        }

        val parentDir = File(filePath).parentFile ?: run {
            LOG.warn("Cannot determine parent directory for $filePath")
            return scriptContent
        }

        val tempEntry = File(parentDir, ".autojs6_bundle_${System.currentTimeMillis()}.js")
        val tempOutput = File(System.getProperty("java.io.tmpdir"), "autojs6_bundle_${System.currentTimeMillis()}.js")

        try {
            tempEntry.writeText(scriptContent)

            val cmd = listOf(
                esbuildBinary.absolutePath,
                tempEntry.absolutePath,
                "--bundle",
                "--format=iife",
                "--platform=browser",
                "--outfile=${tempOutput.absolutePath}",
                "--allow-overwrite"
            )

            LOG.info("[Bundler] Running: ${cmd.joinToString(" ")}")
            AutoJs6Plugin.getInstance().log("info", "[Bundler] Running esbuild...")

            val process = ProcessBuilder(cmd)
                .directory(parentDir)
                .redirectErrorStream(true)
                .start()

            val output = process.inputStream.bufferedReader().readText()
            val finished = process.waitFor(60, TimeUnit.SECONDS)

            if (!finished) {
                process.destroyForcibly()
                val msg = "esbuild timed out after 60s"
                LOG.warn(msg)
                AutoJs6Plugin.getInstance().log("warn", "[Bundler] $msg")
                return scriptContent
            }

            if (process.exitValue() != 0) {
                val msg = "esbuild failed (exit ${process.exitValue()}): $output"
                LOG.warn(msg)
                AutoJs6Plugin.getInstance().log("warn", "[Bundler] $msg")
                return scriptContent
            }

            val bundled = tempOutput.readText()
            AutoJs6Plugin.getInstance().log("info", "[Bundler] Success: ${scriptContent.length} -> ${bundled.length} bytes")
            return bundled
        } catch (e: Exception) {
            val msg = "esbuild bundle failed: ${e.message}"
            LOG.warn(msg, e)
            AutoJs6Plugin.getInstance().log("warn", "[Bundler] $msg")
            return scriptContent
        } finally {
            tempEntry.delete()
            tempOutput.delete()
        }
    }

    private fun getEsbuildBinary(): File? {
        cachedBinary?.let {
            if (it.exists()) return it
            cachedBinary = null
        }

        val binaryName = if (System.getProperty("os.name").lowercase().contains("win")) {
            BINARY_NAME_WINDOWS
        } else {
            BINARY_NAME_UNIX
        }

        val resourcePath = "bin/$binaryName"
        LOG.info("[Bundler] Looking for resource: $resourcePath")

        try {
            val resource = ScriptBundler::class.java.classLoader.getResource(resourcePath)
            if (resource == null) {
                LOG.warn("[Bundler] Resource not found: $resourcePath")
                AutoJs6Plugin.getInstance().log("warn", "[Bundler] esbuild binary resource not found in plugin JAR")
                return null
            }

            val suffix = if (binaryName.endsWith(".exe")) ".exe" else ""
            val tempFile = File(System.getProperty("java.io.tmpdir"), "autojs6_esbuild_${System.currentTimeMillis()}$suffix")

            resource.openStream().use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }

            if (!System.getProperty("os.name").lowercase().contains("win")) {
                tempFile.setExecutable(true)
            }

            cachedBinary = tempFile
            LOG.info("[Bundler] esbuild binary extracted to ${tempFile.absolutePath} (${tempFile.length()} bytes)")
            AutoJs6Plugin.getInstance().log("info", "[Bundler] esbuild extracted (${tempFile.length()} bytes)")
            return tempFile
        } catch (e: Exception) {
            val msg = "Failed to extract esbuild binary: ${e.message}"
            LOG.warn(msg, e)
            AutoJs6Plugin.getInstance().log("warn", "[Bundler] $msg")
            return null
        }
    }
}
