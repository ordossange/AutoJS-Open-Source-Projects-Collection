package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.SystemClock
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.json.JSONObject
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.security.MessageDigest
import java.util.Random
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference

/**
 * Roadmap P2.7 through Binder on a device: `run` encrypts the committed xlsx (agile AES-256 / SHA-512) and xls (RC4
 * CryptoAPI) samples, `open` answers `PASSWORD_REQUIRED` without and `WRONG_PASSWORD` with a wrong password and reads the
 * plain rows in `full` and `stream` mode with the right one, `run` decrypts them back; workbooks encrypted on the device
 * by POI with the other methods (agile default, standard, binary RC4, XOR) open and decrypt as well; the refusals of
 * `encrypt` / `decrypt`; `save` keeping, replacing and removing the password a workbook was opened with (D81, Q16); and
 * the memory mappings of encrypting a large package (POI's file-backed POIFS maps every block
 * it writes, which Android unmaps only through the garbage collector). The services run in the test process, so every
 * call goes through a [MarshallingBinder]. Lines tagged `TALLY_CRYPTO` record the measured numbers.
 * zh-CN: 在设备上经 Binder 验证路线图 P2.7: `run` 加密入库的 xlsx (agile AES-256 / SHA-512) 与 xls (RC4 CryptoAPI) 样例, `open`
 * 不带密码报 `PASSWORD_REQUIRED`, 密码错误报 `WRONG_PASSWORD`, 密码正确时在 `full` 与 `stream` 模式读到明文的行, `run` 再解密回来;
 * 在设备上由 POI 以其他方式 (agile 默认参数, standard, 二进制 RC4, XOR) 加密的工作簿同样能打开与解密; `encrypt` / `decrypt` 的
 * 拒绝情形; `save` 沿用, 更换与去除工作簿打开时的密码 (D81, Q16); 以及加密大包时的内存映射数 (POI 的文件后备 POIFS 为写入的每个块建立映射, Android 只经垃圾回收解除). 服务与测试同进程,
 * 因此每次调用都经 [MarshallingBinder]. 带 `TALLY_CRYPTO` 标签的日志行记录实测数字.
 */
@RunWith(AndroidJUnit4::class)
class CryptoDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    private val tokenDirectory: File
        get() = File(File(context.cacheDir, "xlsx"), token)

    @Test
    fun runEncryptsAndDecryptsAndOpenNeedsThePassword() {
        withPlugin { plugin ->
            for (name in listOf("multi-sheet.xlsx", "multi-sheet.xls")) {
                val format = name.substringAfterLast('.')
                val plain = asset(name)
                val expected = contents(plugin, plain, name, null)
                val encrypted = scratch("enc-$name")
                val decrypted = scratch("dec-$name")
                try {
                    val document = result(runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, name, PASSWORD), plain, encrypted))
                    assertEquals(name, format, document.getString("format"))
                    assertEquals(name, encrypted.length(), document.getLong("sizeBytes"))
                    assertEquals(name, expected.map { it.first }, sheetNames(document))
                    assertEquals(name, if (format == "xls") "cryptoAPI" else "agile/aes256/sha512", method(encrypted, format))
                    checkEncrypted(plugin, encrypted, name, expected)

                    val failed = runOp(plugin, cryptRequest(XlsxOps.DECRYPT, name, "wrong"), encrypted, decrypted)
                    assertEquals(name, XlsxErrorCodes.WRONG_PASSWORD, failed.getString(XlsxContract.KEY_ERROR_CODE))
                    assertEquals("a failed run leaves an empty output", 0L, decrypted.length())

                    val back = result(runOp(plugin, cryptRequest(XlsxOps.DECRYPT, name, PASSWORD), encrypted, decrypted))
                    assertEquals(name, 0, back.getJSONArray("warnings").length())
                    assertEquals(name, decrypted.length(), back.getLong("sizeBytes"))
                    // The package of an xlsx comes back byte for byte; HSSF rewrites an xls. zh-CN: xlsx 的包逐字节还原; xls 由 HSSF 重写.
                    if (format == "xlsx") assertArrayEquals(name, plain.readBytes(), decrypted.readBytes())
                    assertNull(name, method(decrypted, format))
                    assertEquals(name, expected, contents(plugin, decrypted, name, null))
                } finally {
                    encrypted.delete()
                    decrypted.delete()
                }
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun workbooksEncryptedByOtherMethodsOpenAndDecrypt() {
        withPlugin { plugin ->
            val samples = linkedMapOf(
                "agile-default.xlsx" to encryptXlsx(asset("multi-sheet.xlsx"), EncryptionInfo(EncryptionMode.agile)),
                "standard.xlsx" to encryptXlsx(asset("multi-sheet.xlsx"), EncryptionInfo(EncryptionMode.standard)),
                "binary-rc4.xls" to encryptXls(asset("multi-sheet.xls"), EncryptionMode.binaryRC4),
                "xor.xls" to encryptXls(asset("multi-sheet.xls"), EncryptionMode.xor),
            )
            val expected = mapOf(
                "xlsx" to contents(plugin, asset("multi-sheet.xlsx"), "multi-sheet.xlsx", null),
                "xls" to contents(plugin, asset("multi-sheet.xls"), "multi-sheet.xls", null),
            )
            for ((name, bytes) in samples) {
                val format = name.substringAfterLast('.')
                val encrypted = scratch("other-$name").apply { writeBytes(bytes) }
                val decrypted = scratch("other-dec-$name")
                try {
                    checkEncrypted(plugin, encrypted, name, expected.getValue(format))
                    result(runOp(plugin, cryptRequest(XlsxOps.DECRYPT, name, PASSWORD), encrypted, decrypted))
                    assertNull(name, method(decrypted, format))
                    assertEquals(name, expected.getValue(format), contents(plugin, decrypted, name, null))
                } finally {
                    encrypted.delete()
                    decrypted.delete()
                }
            }
        }
    }

    @Test
    fun runRefusesWhatItCannotEncrypt() {
        withPlugin { plugin ->
            val name = "multi-sheet.xlsx"
            val plain = asset(name)
            val output = scratch("refused-$name")
            val again = scratch("refused-again-$name")
            try {
                val missing = runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, name, null), plain, output)
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, missing.getString(XlsxContract.KEY_ERROR_CODE))
                result(runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, name, PASSWORD), plain, output))
                val twice = runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, name, PASSWORD), output, again)
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, twice.getString(XlsxContract.KEY_ERROR_CODE))
                val csv = runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, "sales.csv", PASSWORD), asset("sales.csv"), again)
                assertEquals(XlsxErrorCodes.UNSUPPORTED, csv.getString(XlsxContract.KEY_ERROR_CODE))
                val required = runOp(plugin, cryptRequest(XlsxOps.DECRYPT, name, null), output, again)
                assertEquals(XlsxErrorCodes.PASSWORD_REQUIRED, required.getString(XlsxContract.KEY_ERROR_CODE))

                // Decrypting a plain workbook copies it with a warning. zh-CN: 解密未加密的工作簿时原样复制并附警告.
                val copied = result(runOp(plugin, cryptRequest(XlsxOps.DECRYPT, name, PASSWORD), plain, again))
                assertEquals(1, copied.getJSONArray("warnings").length())
                assertArrayEquals(plain.readBytes(), again.readBytes())
            } finally {
                output.delete()
                again.delete()
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun saveKeepsReplacesOrRemovesThePassword() {
        withPlugin { plugin ->
            val sources = linkedMapOf(
                "run.xlsx" to scratch("source-run.xlsx").also { result(runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, "multi-sheet.xlsx", PASSWORD), asset("multi-sheet.xlsx"), it)) },
                "standard.xlsx" to scratch("source-standard.xlsx").apply { writeBytes(encryptXlsx(asset("multi-sheet.xlsx"), EncryptionInfo(EncryptionMode.standard))) },
                "run.xls" to scratch("source-run.xls").also { result(runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, "multi-sheet.xls", PASSWORD), asset("multi-sheet.xls"), it)) },
                "binary-rc4.xls" to scratch("source-binary-rc4.xls").apply { writeBytes(encryptXls(asset("multi-sheet.xls"), EncryptionMode.binaryRC4)) },
            )
            // xlsx is always written as agile AES-256 / SHA-512, xls keeps the method of its source (D81).
            // zh-CN: xlsx 一律写成 agile AES-256 / SHA-512, xls 沿用源文件的方式 (D81).
            val methods = mapOf("run.xlsx" to AGILE, "standard.xlsx" to AGILE, "run.xls" to "cryptoAPI", "binary-rc4.xls" to "binaryRC4")
            try {
                for ((name, source) in sources) {
                    val format = name.substringAfterLast('.')
                    val kept = scratch("kept-$name")
                    val renewed = scratch("renewed-$name")
                    val removed = scratch("removed-$name")
                    val blank = scratch("blank-$name")
                    try {
                        result(editAndSave(plugin, source, name, PASSWORD, "kept", kept))
                        assertEquals(name, methods.getValue(name), method(kept, format))
                        assertEquals(name, XlsxErrorCodes.PASSWORD_REQUIRED, openFailure(plugin, kept, name, null))
                        assertEquals(name, "kept", firstCell(plugin, kept, name, PASSWORD))

                        result(editAndSave(plugin, kept, name, PASSWORD, "renewed", renewed, XlsxContract.KEY_PASSWORD to RENEWED))
                        assertEquals(name, methods.getValue(name), method(renewed, format, RENEWED))
                        assertEquals(name, XlsxErrorCodes.WRONG_PASSWORD, openFailure(plugin, renewed, name, PASSWORD))
                        assertEquals(name, "renewed", firstCell(plugin, renewed, name, RENEWED))

                        // Q16 (a): a password carried as null removes the encryption, an empty one too.
                        // zh-CN: Q16 (a): 以 null 携带的密码去除加密, 空密码同样如此.
                        result(editAndSave(plugin, renewed, name, RENEWED, "removed", removed, XlsxContract.KEY_PASSWORD to null))
                        result(editAndSave(plugin, renewed, name, RENEWED, "blank", blank, XlsxContract.KEY_PASSWORD to ""))
                        for ((file, mark) in listOf(removed to "removed", blank to "blank")) {
                            assertNull("$name $mark", method(file, format))
                            assertEquals("$name $mark", mark, firstCell(plugin, file, name, null))
                        }
                    } finally {
                        listOf(kept, renewed, removed, blank).forEach { it.delete() }
                    }
                }
                // csv cannot be encrypted: a requested password fails, an inherited one is dropped with a warning (D15, D81).
                // zh-CN: csv 不能加密: 请求的密码报错, 沿用的密码被去掉并给出警告 (D15, D81).
                val csv = scratch("saved.csv")
                try {
                    val refused = editAndSave(plugin, sources.getValue("run.xlsx"), "run.xlsx", PASSWORD, "csv", csv, XlsxContract.KEY_FORMAT to "csv", XlsxContract.KEY_PASSWORD to "x")
                    assertEquals(XlsxErrorCodes.UNSUPPORTED, refused.getString(XlsxContract.KEY_ERROR_CODE))
                    val plain = result(editAndSave(plugin, sources.getValue("run.xlsx"), "run.xlsx", PASSWORD, "csv", csv, XlsxContract.KEY_FORMAT to "csv"))
                    // The other warning of a multi-sheet source says only one sheet was written.
                    // zh-CN: 多工作表源文件的另一条警告说明只写出了一个工作表.
                    val warnings = plain.getJSONArray("warnings").let { array -> List(array.length()) { array.getString(it) } }
                    assertEquals(warnings.toString(), 1, warnings.count { "opened with a password" in it })
                    assertTrue(csv.readText().dropWhile { it.code == 0xFEFF }.startsWith("csv"))
                } finally {
                    csv.delete()
                }
            } finally {
                sources.values.forEach { it.delete() }
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun encryptingALargePackageKeepsItsMappingsBounded() {
        val plain = scratch("large-plain.bin")
        val encrypted = scratch("large-enc.bin")
        val decrypted = scratch("large-dec.bin")
        try {
            val random = Random(LARGE_MB.toLong())
            val block = ByteArray(1 shl 20)
            val digest = MessageDigest.getInstance("SHA-256")
            FileOutputStream(plain).use { out ->
                repeat(LARGE_MB) {
                    random.nextBytes(block)
                    digest.update(block)
                    out.write(block)
                }
            }
            val baseline = mappings()
            val peak = AtomicInteger(baseline)
            val running = AtomicBoolean(true)
            val sampler = Thread {
                while (running.get()) {
                    peak.accumulateAndGet(mappings()) { a, b -> maxOf(a, b) }
                    SystemClock.sleep(SAMPLE_MS)
                }
            }.apply { start() }
            val started = SystemClock.elapsedRealtime()
            try {
                OoxmlCrypto.encrypt(plain, encrypted, PASSWORD)
            } finally {
                running.set(false)
                sampler.join()
            }
            val encryptMs = SystemClock.elapsedRealtime() - started
            val after = mappings()
            val decryptStarted = SystemClock.elapsedRealtime()
            OoxmlCrypto.decrypt(encrypted, decrypted, PASSWORD)
            val decryptMs = SystemClock.elapsedRealtime() - decryptStarted
            Log.i(
                TAG,
                "TALLY_CRYPTO|largeEncrypt|api=${Build.VERSION.SDK_INT}|mb=$LARGE_MB|encryptMs=$encryptMs|decryptMs=$decryptMs" +
                    "|mapsBaseline=$baseline|mapsPeak=${peak.get()}|mapsAfter=$after|encryptedBytes=${encrypted.length()}",
            )
            val back = MessageDigest.getInstance("SHA-256").also { check -> FileInputStream(decrypted).use { input -> input.copyToDigest(check) } }
            assertArrayEquals("the package decrypts to the same bytes", digest.digest(), back.digest())
            assertTrue("peak mappings ${peak.get()} over a baseline of $baseline", peak.get() - baseline < MAPPING_HEADROOM)
        } finally {
            plain.delete()
            encrypted.delete()
            decrypted.delete()
        }
    }

    // ---- helpers ----------------------------------------------------------------------------------------------------

    /** Opening [file] fails without and with a wrong password and reads [expected] with the right one. zh-CN: 打开 [file] 的三种情形. */
    private fun checkEncrypted(plugin: IXlsxPlugin, file: File, name: String, expected: List<Pair<String, List<Any?>>>) {
        assertEquals(name, XlsxErrorCodes.PASSWORD_REQUIRED, openFailure(plugin, file, name, null))
        assertEquals(name, XlsxErrorCodes.WRONG_PASSWORD, openFailure(plugin, file, name, "wrong"))
        for (mode in listOf(XlsxContract.MODE_FULL, XlsxContract.MODE_STREAM)) {
            val workbook = open(plugin, file, XlsxContract.KEY_DISPLAY_NAME to name, XlsxContract.KEY_PASSWORD to PASSWORD, XlsxContract.KEY_MODE to mode)
            try {
                val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
                assertTrue("$name $mode", info.getBoolean("encrypted"))
                assertEquals("$name $mode", file.length(), info.getLong("sizeBytes"))
                assertEquals("$name $mode", expected, sheets(workbook, info))
            } finally {
                workbook.close()
            }
        }
    }

    /**
     * Opens [source] with [password], writes [mark] to A1 of the first sheet and saves the workbook to [target] with the
     * request [entries]; answers the Bundle of `onComplete` or `onError`.
     * zh-CN: 以 [password] 打开 [source], 把 [mark] 写到第一个工作表的 A1, 再以请求 [entries] 保存到 [target]; 返回 `onComplete` 或
     * `onError` 的 Bundle.
     */
    private fun editAndSave(plugin: IXlsxPlugin, source: File, name: String, password: String, mark: String, target: File, vararg entries: Pair<String, Any?>): Bundle {
        val workbook = open(plugin, source, XlsxContract.KEY_DISPLAY_NAME to name, XlsxContract.KEY_PASSWORD to password)
        try {
            workbook.setCells(request(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":"$mark"}]""")).ok()
            return save(workbook, target, request(*entries))
        } finally {
            workbook.close()
        }
    }

    private fun firstCell(plugin: IXlsxPlugin, file: File, name: String, password: String?): Any? {
        val entries = listOfNotNull(XlsxContract.KEY_DISPLAY_NAME to name, password?.let { XlsxContract.KEY_PASSWORD to it })
        val workbook = open(plugin, file, *entries.toTypedArray())
        try {
            val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
            val first = readAll(workbook, info.getJSONArray("sheets").getJSONObject(0).getString("name")).first() as List<*>
            return first.first()
        } finally {
            workbook.close()
        }
    }

    private fun contents(plugin: IXlsxPlugin, file: File, name: String, password: String?): List<Pair<String, List<Any?>>> {
        val entries = listOfNotNull(XlsxContract.KEY_DISPLAY_NAME to name, password?.let { XlsxContract.KEY_PASSWORD to it })
        val workbook = open(plugin, file, *entries.toTypedArray())
        try {
            val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
            assertTrue(name, !info.getBoolean("encrypted"))
            return sheets(workbook, info)
        } finally {
            workbook.close()
        }
    }

    private fun sheets(workbook: IXlsxWorkbook, info: JSONObject): List<Pair<String, List<Any?>>> {
        val sheets = info.getJSONArray("sheets")
        return (0 until sheets.length()).map { index ->
            val sheet = sheets.getJSONObject(index).getString("name")
            sheet to readAll(workbook, sheet)
        }
    }

    private fun readAll(workbook: IXlsxWorkbook, sheet: String): List<Any?> {
        val rows = ArrayList<Any?>()
        var from: Int? = null
        while (true) {
            val scratch = File.createTempFile("device-crypto-chunk-", ".json", context.cacheDir)
            try {
                val entries = listOfNotNull(XlsxContract.KEY_SHEET to sheet, from?.let { XlsxContract.KEY_FROM to it })
                val answer = ParcelFileDescriptor.open(scratch, ParcelFileDescriptor.MODE_READ_WRITE).use { fallback ->
                    workbook.readRows(request(*entries.toTypedArray()), fallback)
                }.ok()
                rows.addAll(RowJson.decode(scratch.readBytes().copyOf(answer.getInt(XlsxContract.KEY_CHUNK_BYTES))))
                if (!answer.getBoolean(XlsxContract.KEY_HAS_MORE)) return rows
                from = answer.getInt(XlsxContract.KEY_NEXT_ROW)
            } finally {
                scratch.delete()
            }
        }
    }

    private fun sheetNames(document: JSONObject): List<String> {
        val sheets = document.getJSONArray("sheets")
        return (0 until sheets.length()).map { sheets.getJSONObject(it).getString("name") }
    }

    /**
     * The encryption method of [file]: `cryptoAPI` / `binaryRC4` / `xor` for xls, `<mode>/<cipher>/<hash>` for an
     * encrypted OOXML container, null for a plain workbook.
     * zh-CN: [file] 的加密方式: xls 为 `cryptoAPI` / `binaryRC4` / `xor`, 加密 OOXML 容器为 `<方式>/<算法>/<散列>`, 明文工作簿为 null.
     */
    private fun method(file: File, format: String, password: String = PASSWORD): String? {
        if (format == "xls") {
            return XlsCrypto.withPassword(password) { FileInputStream(file).use { HSSFWorkbook(it) } }.use { workbook ->
                (workbook.internalWorkbook.findFirstRecordBySid(FilePassRecord.sid) as FilePassRecord?)?.encryptionInfo?.encryptionMode?.name
            }
        }
        val head = FileInputStream(file).use { input -> ByteArray(2).also { input.read(it) } }
        if (head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte()) return null
        return POIFSFileSystem(file, true).use { fs ->
            val info = EncryptionInfo(fs)
            "${info.encryptionMode.name}/${info.header.cipherAlgorithm.name}/${info.header.hashAlgorithm.name}"
        }
    }

    private fun encryptXlsx(plain: File, info: EncryptionInfo): ByteArray = POIFSFileSystem().use { fs ->
        val encryptor = info.encryptor
        encryptor.confirmPassword(PASSWORD)
        encryptor.getDataStream(fs).use { out -> FileInputStream(plain).use { it.copyTo(out) } }
        ByteArrayOutputStream().also { fs.writeFilesystem(it) }.toByteArray()
    }

    /** [plain] with a `FilePass` record of [mode] written with the password. zh-CN: 加入 [mode] 的 `FilePass` 记录并以密码写出的 [plain]. */
    private fun encryptXls(plain: File, mode: EncryptionMode): ByteArray = FileInputStream(plain).use { HSSFWorkbook(it) }.use { workbook ->
        workbook.internalWorkbook.workbookRecordList.add(1, FilePassRecord(mode))
        XlsCrypto.withPassword(PASSWORD) { ByteArrayOutputStream().also { workbook.write(it) }.toByteArray() }
    }

    private fun cryptRequest(op: String, name: String, password: String?): Bundle {
        val entries = listOfNotNull(XlsxContract.KEY_OP to op, XlsxContract.KEY_DISPLAY_NAMES to arrayOf(name), password?.let { XlsxContract.KEY_PASSWORD to it })
        return request(*entries.toTypedArray())
    }

    private fun result(answer: Bundle): JSONObject = JSONObject(answer.ok().getString(XlsxContract.KEY_RESULT)!!)

    private fun openFailure(plugin: IXlsxPlugin, file: File, name: String, password: String?): String? {
        val entries = listOfNotNull(XlsxContract.KEY_DISPLAY_NAME to name, password?.let { XlsxContract.KEY_PASSWORD to it })
        val error = assertThrows(IllegalStateException::class.java) { open(plugin, file, *entries.toTypedArray()).close() }
        assertTrue("the refused open leaves no copy", tokenDirectory.listFiles().orEmpty().none { it.name.startsWith("wb-") })
        return XlsxErrorCodes.decode(error.message)?.first
    }

    private fun leftovers(): List<String> = tokenDirectory.list().orEmpty().filter { name -> INTERMEDIATE.any { name.startsWith(it) } }

    private fun mappings(): Int = File("/proc/self/maps").useLines { it.count() }

    private fun FileInputStream.copyToDigest(digest: MessageDigest) {
        val buffer = ByteArray(1 shl 16)
        while (true) {
            val count = read(buffer)
            if (count < 0) return
            digest.update(buffer, 0, count)
        }
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-crypto-$name").apply { delete() }

    /** `save` to [output]; answers the Bundle of `onComplete` or `onError`. zh-CN: 保存到 [output]; 返回 `onComplete` 或 `onError` 的 Bundle. */
    private fun save(workbook: IXlsxWorkbook, output: File, request: Bundle): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val callback = object : IXlsxProgressCallback.Stub() {
            override fun onProgress(opId: Long, progress: Bundle) = Unit

            override fun onComplete(opId: Long, result: Bundle) {
                end.set(remarshal(result))
                done.countDown()
            }

            override fun onError(opId: Long, error: Bundle) {
                end.set(remarshal(error))
                done.countDown()
            }
        }
        val target = ParcelFileDescriptor.open(output, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE)
        try {
            workbook.save(request, target, callback)
        } catch (e: IllegalStateException) {
            // A refusal before the operation starts comes back as the exception of the call. zh-CN: 操作开始前的拒绝以调用异常返回.
            return Bundle().apply { putString(XlsxContract.KEY_ERROR_CODE, XlsxErrorCodes.decode(e.message)?.first) }
        } finally {
            target.close()
        }
        assertTrue("the save ends within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    /** `run` with one input and one output; answers the Bundle of `onComplete` or `onError`. zh-CN: 一个输入一个输出的 `run`. */
    private fun runOp(plugin: IXlsxPlugin, request: Bundle, input: File, output: File): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val callback = object : IXlsxProgressCallback.Stub() {
            override fun onProgress(opId: Long, progress: Bundle) = Unit

            override fun onComplete(opId: Long, result: Bundle) {
                end.set(remarshal(result))
                done.countDown()
            }

            override fun onError(opId: Long, error: Bundle) {
                end.set(remarshal(error))
                done.countDown()
            }
        }
        val source = ParcelFileDescriptor.open(input, ParcelFileDescriptor.MODE_READ_ONLY)
        val target = ParcelFileDescriptor.open(output, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE)
        try {
            assertTrue(plugin.run(request, arrayOf(source), arrayOf(target), callback) > 0)
        } finally {
            source.close()
            target.close()
        }
        assertTrue("the operation ends within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    private fun open(plugin: IXlsxPlugin, file: File, vararg entries: Pair<String, Any?>): IXlsxWorkbook =
        ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { source ->
            IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.open(source, request(*entries)).asBinder()))
        }

    private fun asset(name: String): File = File(context.cacheDir, "device-$name").apply {
        if (!exists()) InstrumentationRegistry.getInstrumentation().context.assets.open(name).use { input -> outputStream().use { input.copyTo(it) } }
    }

    private fun request(vararg entries: Pair<String, Any?>): Bundle = Bundle().apply {
        putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
        entries.forEach { (key, value) ->
            when (value) {
                null -> putString(key, null)
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Array<*> -> putStringArray(key, value.map { it as String }.toTypedArray())
                else -> error("unsupported request value for $key: $value")
            }
        }
    }

    private fun Bundle.ok(): Bundle = apply {
        assertNull("${getString(XlsxContract.KEY_ERROR_CODE)}: ${getString(XlsxContract.KEY_ERROR_MESSAGE)}", getString(XlsxContract.KEY_ERROR_CODE))
    }

    /** What the host receives: the Bundle written to a Parcel and read back. zh-CN: 宿主收到的形式: 写入 Parcel 再读回的 Bundle. */
    private fun remarshal(bundle: Bundle): Bundle {
        val parcel = Parcel.obtain()
        try {
            parcel.writeBundle(bundle)
            parcel.setDataPosition(0)
            return requireNotNull(parcel.readBundle(javaClass.classLoader)).apply { size() }
        } finally {
            parcel.recycle()
        }
    }

    private fun withPlugin(block: (IXlsxPlugin) -> Unit) {
        // Left-overs of an earlier test whose unbind has not reached the service yet. zh-CN: 先前测试解绑尚未到达服务时的残留.
        TallyEngine.get(context).closeToken(token)
        val binderReference = AtomicReference<IBinder>()
        val connected = CountDownLatch(1)
        val connection = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName, service: IBinder) {
                binderReference.set(service)
                connected.countDown()
            }

            override fun onServiceDisconnected(name: ComponentName) = Unit
        }
        val explicit = Intent().setComponent(ComponentName(context.packageName, ThreeTallySheetService::class.java.name))
        assertTrue("bindService returned false", context.bindService(explicit, connection, Context.BIND_AUTO_CREATE))
        try {
            assertTrue("timed out waiting for the service", connected.await(10, TimeUnit.SECONDS))
            block(IXlsxPlugin.Stub.asInterface(MarshallingBinder(binderReference.get())))
        } finally {
            context.unbindService(connection)
        }
    }

    private companion object {
        const val TAG = "TALLY_CRYPTO"
        const val PASSWORD = "tally-p2-7"
        const val RENEWED = "tally-p2-7-renewed"
        const val AGILE = "agile/aes256/sha512"
        const val LARGE_MB = 48
        const val SAMPLE_MS = 20L

        /** Mappings the large encryption may add over the baseline; the process limit is 65530. zh-CN: 加密大包允许新增的映射数; 进程上限为 65530. */
        const val MAPPING_HEADROOM = 30_000
        val INTERMEDIATE = listOf("src-", "plain-", "enc-", "save-")
    }

}
