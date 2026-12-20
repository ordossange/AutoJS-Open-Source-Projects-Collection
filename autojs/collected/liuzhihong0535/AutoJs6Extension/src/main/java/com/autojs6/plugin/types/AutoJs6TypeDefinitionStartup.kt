package com.autojs6.plugin.types

import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.StartupActivity
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.openapi.vfs.VfsUtil
import java.io.File

class AutoJs6TypeDefinitionStartup : StartupActivity {

    override fun runActivity(project: Project) {
        val baseDir = project.basePath
        if (baseDir == null) return

        val typesDir = File(baseDir, ".autojs6-types")
        if (!typesDir.exists()) typesDir.mkdirs()

        val dtsFile = File(typesDir, "autojs6.d.ts")
        val content = AutoJs6TypeDefinitionStartup::class.java.classLoader
            .getResource("autojs6-types/autojs6.d.ts")
            ?.readText() ?: return

        dtsFile.writeText(content)

        val gitignore = File(typesDir, ".gitkeep")
        if (!gitignore.exists()) gitignore.writeText("")

        val typesVDir = LocalFileSystem.getInstance().findFileByPath(typesDir.absolutePath)
        if (typesVDir != null) {
            VfsUtil.markDirtyAndRefresh(false, true, false, typesVDir)
        }

        ensureJsConfigIncludesTypes(baseDir)
    }

    private fun ensureJsConfigIncludesTypes(baseDir: String) {
        val jsConfigFile = File(baseDir, JS_CONFIG_FILENAME)
        val existingConfig = jsConfigFile.takeIf { it.exists() }?.readText()

        if (existingConfig != null && existingConfig.contains(AUTOJS6_TYPES_INCLUDE)) return

        val content = if (existingConfig != null) {
            mergeJsConfig(existingConfig)
        } else {
            DEFAULT_JS_CONFIG
        }

        jsConfigFile.writeText(content)

        val vFile = LocalFileSystem.getInstance().findFileByPath(jsConfigFile.absolutePath)
        if (vFile != null) {
            VfsUtil.markDirtyAndRefresh(false, true, false, vFile)
        }
    }

    private fun mergeJsConfig(existing: String): String {
        try {
            val json = com.google.gson.Gson().fromJson(existing, com.google.gson.JsonObject::class.java)
            val includeArray = json.getAsJsonArray("include")
            if (includeArray != null && includeArray.any { it.asString == AUTOJS6_TYPES_INCLUDE }) return existing

            if (includeArray == null) {
                json.add("include", com.google.gson.JsonArray())
            }
            json.getAsJsonArray("include").add(com.google.gson.JsonPrimitive(AUTOJS6_TYPES_INCLUDE))
            return com.google.gson.GsonBuilder().setPrettyPrinting().create().toJson(json)
        } catch (_: Exception) {
            return DEFAULT_JS_CONFIG
        }
    }

    companion object {
        private const val JS_CONFIG_FILENAME = "jsconfig.json"
        private const val AUTOJS6_TYPES_INCLUDE = ".autojs6-types/**"
        private const val DEFAULT_JS_CONFIG = """{"include":[".autojs6-types/**"]}"""
    }
}
