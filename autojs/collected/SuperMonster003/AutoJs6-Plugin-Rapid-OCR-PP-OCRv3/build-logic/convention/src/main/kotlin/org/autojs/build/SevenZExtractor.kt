package org.autojs.build

import org.apache.commons.compress.archivers.sevenz.SevenZFile
import org.apache.commons.io.IOUtils
import org.tukaani.xz.FilterOptions
import java.io.File

object SevenZExtractor {

    @JvmStatic
    fun extractDirectoryFrom7z(
        archive: File,
        sourceDir: String,
        outDir: File,
        shouldPrintProgress: Boolean = true
    ): Long {
        require(archive.isFile) { "7z archive not found: ${archive.absolutePath}" }
        // Gradle also ships Commons Compress. Its parent classloader cannot see
        // this plugin's XZ dependency, so decode with the resolved jars in a JVM.
        val classpath = listOf(
            SevenZExtractorCli::class.java,
            SevenZFile::class.java,
            IOUtils::class.java,
            FilterOptions::class.java,
        ).map { type ->
            File(requireNotNull(type.protectionDomain.codeSource).location.toURI()).absolutePath
        }.distinct().joinToString(File.pathSeparator)
        val executable = if (System.getProperty("os.name").startsWith("Windows")) "java.exe" else "java"
        val java = File(System.getProperty("java.home"), "bin/$executable")
        if (shouldPrintProgress) println("Extracting 7z model archive with isolated Java decoder")
        val process = ProcessBuilder(
            java.absolutePath, "-cp", classpath, SevenZExtractorCli::class.java.name,
            archive.absolutePath, sourceDir, outDir.absolutePath,
        ).inheritIO().start()
        check(process.waitFor() == 0) { "Isolated 7z model extraction failed" }
        return outDir.walkTopDown().filter { it.isFile }.sumOf { it.length() }
    }
}
