/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import android.net.Uri
import android.provider.DocumentsContract
import androidx.documentfile.provider.DocumentFile
import kotlinx.coroutines.ensureActive
import kotlin.coroutines.coroutineContext
import java.security.MessageDigest

data class FileEntry(val uri: Uri, val name: String, val relative: String, val mime: String, val bytes: Long, val modified: Long = 0)
data class ScanResult(val files: List<FileEntry>, val limited: Boolean)
data class CopyItem(val file: FileEntry, val category: String)
data class CopyResult(val copied: Int, val skipped: Int, val failed: Int, val cancelled: Boolean)
data class DuplicateGroup(val bytes: Long, val items: List<FileEntry>) {
    val extraBytes: Long get() = bytes * (items.size - 1)
}
data class DuplicateReport(val groups: List<DuplicateGroup>, val checked: Int, val skipped: Int, val failed: Int)
data class StorageCategory(val name: String, val count: Int, val bytes: Long)

object FileRules {
    const val OUTPUT = "OpenMobile_归档"
    const val MAX_COPY = 100L * 1024 * 1024
    fun category(name: String): String = when (name.substringAfterLast('.', "").lowercase()) {
        "pdf", "doc", "docx", "txt", "md", "rtf", "odt", "epub" -> "文档"
        "xlsx", "xls", "csv", "ods" -> "表格"
        "ppt", "pptx", "odp" -> "演示文稿"
        "jpg", "jpeg", "png", "gif", "webp", "heic", "bmp" -> "图片"
        "mp4", "mov", "mkv", "webm", "avi" -> "视频"
        "mp3", "wav", "aac", "flac", "m4a", "ogg" -> "音频"
        "zip", "rar", "7z", "tar", "gz" -> "压缩包"
        else -> "其他"
    }
    fun textPreviewable(name: String) = name.substringAfterLast('.', "").lowercase() in
        setOf("txt", "md", "csv", "json", "log", "xml", "html", "ini", "yaml", "yml")
}

class FileTools(private val ctx: Context) {
    private fun root(uri: Uri): DocumentFile =
        DocumentFile.fromTreeUri(ctx, uri)?.takeIf { it.isDirectory && it.canRead() }
            ?: error("文件夹授权已失效，请重新选择")

    suspend fun scan(uri: Uri): ScanResult {
        if(SharedStorageAccess.isShared(uri))return scanShared(uri)
        root(uri) // Preserve the original SAF authorization and directory validation.
        return try { scanBatch(uri) }
        catch (e: kotlinx.coroutines.CancellationException) { throw e }
        catch (_: Exception) { scanLegacy(uri) }
    }

    private suspend fun scanShared(uri: Uri): ScanResult {
        val base=SharedStorageAccess.checkedFile(uri,true)
        val entries=ArrayList<FileEntry>()
        var visited=0
        var limited=false
        suspend fun walk(dir: java.io.File,depth: Int){
            coroutineContext.ensureActive()
            check(SharedStorageAccess.granted()){"文件管理权限已撤销"}
            if(depth>8){limited=true;return}
            for(child in dir.listFiles().orEmpty()){
                coroutineContext.ensureActive()
                if(visited++>=2200||entries.size>=2000){limited=true;return}
                if(child.name==FileRules.OUTPUT)continue
                val relative=child.relativeTo(base).invariantSeparatorsPath
                if(!SharedStoragePolicy.allowedRelative(relative))continue
                val safe=runCatching{SharedStorageAccess.checkedFile(Uri.fromFile(child))}.getOrNull()?:continue
                if(safe.isDirectory)walk(safe,depth+1)
                else if(safe.isFile&&safe.canRead()){
                    val ext=safe.extension.lowercase()
                    val mime=android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext)?:"application/octet-stream"
                    entries.add(FileEntry(Uri.fromFile(safe),safe.name,relative,mime,safe.length(),safe.lastModified()))
                }
                if(entries.size>=2000||visited>=2200){limited=true;return}
            }
        }
        walk(base,0)
        return ScanResult(entries,limited)
    }

    private fun openRead(entry: FileEntry): java.io.InputStream? =
        if(SharedStorageAccess.isShared(entry.uri))SharedStorageAccess.checkedFile(entry.uri,false).inputStream()
        else ctx.contentResolver.openInputStream(entry.uri)

    private data class Child(val id: String, val name: String, val mime: String,
                             val size: Long, val modified: Long)

    private suspend fun scanBatch(uri: Uri): ScanResult {
        val files = ArrayList<FileEntry>()
        val projection = arrayOf(
            DocumentsContract.Document.COLUMN_DOCUMENT_ID,
            DocumentsContract.Document.COLUMN_DISPLAY_NAME,
            DocumentsContract.Document.COLUMN_MIME_TYPE,
            DocumentsContract.Document.COLUMN_SIZE,
            DocumentsContract.Document.COLUMN_LAST_MODIFIED
        )
        var limited = false
        var visited = 0
        suspend fun walk(id: String, prefix: String, depth: Int) {
            coroutineContext.ensureActive()
            if (depth > 8 || visited >= 2200 || files.size >= 2000) { limited = true; return }
            val children = ArrayList<Child>()
            val childUri = DocumentsContract.buildChildDocumentsUriUsingTree(uri, id)
            ctx.contentResolver.query(childUri, projection, null, null, null)?.use { cursor ->
                val idCol = cursor.getColumnIndexOrThrow(projection[0])
                val nameCol = cursor.getColumnIndexOrThrow(projection[1])
                val mimeCol = cursor.getColumnIndexOrThrow(projection[2])
                val sizeCol = cursor.getColumnIndexOrThrow(projection[3])
                val timeCol = cursor.getColumnIndexOrThrow(projection[4])
                while (cursor.moveToNext()) {
                    coroutineContext.ensureActive()
                    if (children.size >= 2200 - visited) { limited = true; break }
                    val childId = cursor.getString(idCol) ?: continue
                    val name = cursor.getString(nameCol) ?: continue
                    val mime = cursor.getString(mimeCol) ?: error("文件类型不可用")
                    children.add(Child(childId, name, mime, cursor.getLong(sizeCol).coerceAtLeast(0),
                        cursor.getLong(timeCol).coerceAtLeast(0)))
                }
            } ?: error("文件提供方不支持批量查询")
            for (child in children) {
                coroutineContext.ensureActive()
                if (visited++ >= 2200 || files.size >= 2000) { limited = true; return }
                if (child.mime == DocumentsContract.Document.MIME_TYPE_DIR) {
                    if (child.name != FileRules.OUTPUT && child.id != id)
                        walk(child.id, "$prefix${child.name}/", depth + 1)
                } else if (child.mime.isNotBlank()) {
                    files.add(FileEntry(DocumentsContract.buildDocumentUriUsingTree(uri, child.id),
                        child.name, "$prefix${child.name}", child.mime, child.size, child.modified))
                }
            }
        }
        walk(DocumentsContract.getTreeDocumentId(uri), "", 0)
        return ScanResult(files, limited)
    }

    private suspend fun scanLegacy(uri: Uri): ScanResult {
        val files = ArrayList<FileEntry>()
        var limited = false
        var visited = 0
        suspend fun walk(dir: DocumentFile, prefix: String, depth: Int) {
            coroutineContext.ensureActive()
            if (depth > 8) { limited = true; return }
            for (child in dir.listFiles()) {
                coroutineContext.ensureActive()
                if (visited++ >= 2200 || files.size >= 2000) { limited = true; return }
                val name = child.name ?: continue
                if (child.isDirectory) {
                    if (name != FileRules.OUTPUT) walk(child, "$prefix$name/", depth + 1)
                } else if (child.isFile) {
                    files.add(FileEntry(child.uri, name, "$prefix$name", child.type ?: "", child.length(), child.lastModified()))
                }
            }
        }
        walk(root(uri), "", 0)
        return ScanResult(files, limited)
    }
    suspend fun search(entries: List<FileEntry>, query: String, content: Boolean): List<FileEntry> {
        val terms = query.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        require(terms.isNotEmpty()) { "请输入搜索关键词" }
        val result = ArrayList<FileEntry>()
        var contentScans = 0
        for (entry in entries) {
            coroutineContext.ensureActive()
            if (terms.all { entry.relative.contains(it, true) }) result.add(entry)
            else if (content && contentScans < 250 && FileRules.textPreviewable(entry.name)) {
                contentScans++
                val text = try { preview(entry) }
                catch (e: kotlinx.coroutines.CancellationException) { throw e }
                catch (_: Exception) { "" }
                if (terms.all { (entry.relative + "\n" + text).contains(it, true) }) result.add(entry)
            }
            if (result.size >= 200) break
        }
        return result
    }
    fun preview(entry: FileEntry): String {
        require(FileRules.textPreviewable(entry.name)) { "仅支持纯文本预览，不解析 PDF/Office 等二进制格式" }
        return openRead(entry)?.use { stream ->
            val bytes = ByteArray(32768)
            var count = 0
            while (count < bytes.size) {
                val n = stream.read(bytes, count, bytes.size - count)
                if (n <= 0) break
                count += n
            }
            String(bytes, 0, count, Charsets.UTF_8).take(16000)
        } ?: error("无法读取该文件")
    }
    fun plan(entries: List<FileEntry>): List<CopyItem> =
        entries.filter { it.bytes in 1..FileRules.MAX_COPY }.take(100).map { CopyItem(it, FileRules.category(it.name)) }

    fun statistics(entries: List<FileEntry>): List<StorageCategory> =
        entries.groupBy { FileRules.category(it.name) }.map { (name, items) ->
            StorageCategory(name, items.size, items.sumOf { it.bytes.coerceIn(0L, 1_000_000_000_000L) })
        }.sortedByDescending { it.bytes }

    suspend fun duplicates(entries: List<FileEntry>): DuplicateReport {
        // Same-size only, then SHA-256. Read limits bound CPU and battery consumption.
        val candidates = entries.filter { it.bytes > 0 }.groupBy { it.bytes }
            .values.filter { it.size > 1 }.flatten().sortedBy { it.bytes }
        val digests = linkedMapOf<Pair<Long, String>, MutableList<FileEntry>>()
        var checked = 0; var skipped = 0; var failed = 0
        var consumed = 0L
        for (file in candidates) {
            coroutineContext.ensureActive()
            if (file.bytes > FileRules.MAX_COPY || checked + failed >= 300 ||
                consumed + file.bytes > 512L * 1024 * 1024) { skipped++; continue }
            consumed += file.bytes
            try {
                val digest = MessageDigest.getInstance("SHA-256")
                var read = 0L
                openRead(file)?.use { stream ->
                    val buf = ByteArray(65536)
                    while (true) {
                        coroutineContext.ensureActive()
                        val n = stream.read(buf)
                        if (n < 0) break
                        if (n == 0) continue
                        read += n
                        check(read <= file.bytes) { "文件扫描后发生变化" }
                        digest.update(buf, 0, n)
                    }
                } ?: error("无法读取")
                check(read == file.bytes) { "文件长度变化" }
                val hex = "0123456789abcdef"
                val value = buildString(64) {
                    for (byte in digest.digest()) {
                        val n = byte.toInt() and 255
                        append(hex[n ushr 4]); append(hex[n and 15])
                    }
                }
                digests.getOrPut(file.bytes to value) { mutableListOf() }.add(file)
                checked++
            } catch (e: kotlinx.coroutines.CancellationException) { throw e }
            catch (_: Exception) { failed++ }
        }
        return DuplicateReport(digests.values.filter { it.size > 1 }.map { DuplicateGroup(it.first().bytes, it) }
            .sortedByDescending { it.extraBytes }, checked, skipped, failed)
    }

    fun inventoryCsv(entries: List<FileEntry>): String {
        fun csv(v: String): String {
            val lead = v.trimStart().firstOrNull()
            val safe = if (lead != null && lead in listOf('=', '+', '-', '@')) "'" + v else v
            return "\"" + safe.replace("\"", "\"\"") + "\""
        }
        return buildString {
            append("﻿文件名,相对路径,类别,字节数,MIME,修改时间(milliseconds)\r\n")
            entries.forEach {
                append(listOf(it.name, it.relative, FileRules.category(it.name), it.bytes.toString(), it.mime,
                    it.modified.toString()).joinToString(",") { value -> csv(value) }).append("\r\n")
            }
        }
    }

    // Copies only; never overwrite or delete any original. A failed partial copy is removed when possible.
    suspend fun copy(uri: Uri, plan: List<CopyItem>, stopped: () -> Boolean,
                     progress: (Int, Int) -> Unit): CopyResult {
        require(plan.size <= 100)
        require(!SharedStorageAccess.isShared(uri)){"共享存储扫描为只读；归档请选择具体文件夹"}
        val folder = root(uri)
        require(folder.canWrite()) { "当前目录没有写权限" }
        val output = folder.findFile(FileRules.OUTPUT) ?: folder.createDirectory(FileRules.OUTPUT)
            ?: error("无法创建归档目录")
        require(output.isDirectory)
        var copied = 0; var skipped = 0; var failed = 0; var stoppedEarly = false
        for ((i, item) in plan.withIndex()) {
            if (stopped()) { stoppedEarly = true; break }
            coroutineContext.ensureActive()
            var dest: DocumentFile? = null
            try {
                val category = output.findFile(item.category) ?: output.createDirectory(item.category)
                    ?: error("无法创建分类目录")
                if (!category.isDirectory || category.findFile(item.file.name) != null) skipped++
                else {
                    // SAF providers may rename documents. Never use an existing document for output.
                    val newDoc = category.createFile(item.file.mime.ifBlank { "application/octet-stream" }, item.file.name)
                        ?: error("无法创建归档文件")
                    require(newDoc.uri != item.file.uri) { "文件提供方返回了原文件，已拒绝写入" }
                    dest = newDoc
                    ctx.contentResolver.openInputStream(item.file.uri)?.use { input ->
                        ctx.contentResolver.openOutputStream(newDoc.uri, "w")?.use { out ->
                            val buf = ByteArray(65536)
                            var total = 0L
                            while (true) {
                                coroutineContext.ensureActive()
                                if (stopped()) throw InterruptedException()
                                val n = input.read(buf)
                                if (n <= 0) break
                                total += n
                                require(total <= FileRules.MAX_COPY) { "文件大小超限" }
                                out.write(buf, 0, n)
                            }
                        } ?: error("无法写入")
                    } ?: error("无法读取")
                    copied++
                }
            } catch (e: kotlinx.coroutines.CancellationException) {
                runCatching { dest?.delete() }; throw e
            } catch (e: InterruptedException) {
                val removed = runCatching { dest?.delete() ?: true }.getOrDefault(false)
                if (!removed) failed++
                stoppedEarly = true; break
            } catch (e: Exception) {
                runCatching { dest?.delete() }; failed++
            }
            progress(i + 1, plan.size)
        }
        return CopyResult(copied, skipped, failed, stoppedEarly)
    }
}
