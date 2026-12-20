package com.buta.butaocr

import android.content.Context
import java.io.File
import java.io.FileOutputStream

object AssetUtils {

    fun copyAssetIfNeeded(context: Context, assetPath: String, outName: String): String {
        val outDir = File(context.filesDir, "ocr")
        if (!outDir.exists()) {
            outDir.mkdirs()
        }

        val outFile = File(outDir, outName)
        if (!outFile.exists()) {
            context.assets.open(assetPath).use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output)
                }
            }
        }
        return outFile.absolutePath
    }

    fun readAssetText(context: Context, assetPath: String): String {
        return context.assets.open(assetPath).bufferedReader(Charsets.UTF_8).use { it.readText() }
    }
}