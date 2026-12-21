package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.content.Context
import android.os.SystemClock
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Workbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.FileOutputStream

/**
 * The `pluginOds` spike item (roadmap P7.1 - P7.3): the plugin's own ods code path in the build under test, so that a
 * release build shows whether R8 keeps what the ods import, export and encryption need, and whether the device offers
 * the ciphers (AES-256-CBC, Blowfish CFB, AES-256-GCM, PBKDF2) and how long PBKDF2 and Argon2id take. Both fixture
 * flavours open with `BookOpener`, save with `OdsExporter` and open again; the three encrypted LibreOffice fixtures open
 * without, with a wrong and with the right password; an encrypted save and `CryptoOps.encrypt` / `decrypt` round trip.
 * zh-CN: spike 条目 `pluginOds` (路线图 P7.1 - P7.3): 在受测构建中走插件自己的 ods 代码路径, 以便在 release 构建上看出 R8 是否保留了 ods
 * 导入, 导出与加密所需的类, 设备是否提供所需算法 (AES-256-CBC, Blowfish CFB, AES-256-GCM, PBKDF2), 以及 PBKDF2 与 Argon2id 的耗时.
 * 两种口味的夹具经 `BookOpener` 打开, 经 `OdsExporter` 保存后再次打开; 三个 LibreOffice 加密夹具分别不带密码, 带错误密码与带正确密码打开;
 * 加密保存与 `CryptoOps.encrypt` / `decrypt` 往返.
 */
internal class PluginOdsSpike(private val context: Context, private val dir: File) {

    private var copies = 0

    fun run(): String = (FLAVOURS.map(::flavour) + ENCRYPTED.map { (method, asset) -> encrypted(method, asset) } + listOf(seal())).joinToString("; ")

    /** Opens a fixture flavour, saves it as ods and opens the save. zh-CN: 打开一种口味的夹具, 保存为 ods 后再打开. */
    private fun flavour(asset: String): String {
        val source = asset(asset)
        val openStart = SystemClock.elapsedRealtime()
        val saved = File(dir, "plugin-ods-saved.ods")
        val warnings: Int
        open(source, null).use { book ->
            val openMs = SystemClock.elapsedRealtime() - openStart
            check(book.format == XlsxContract.FORMAT_ODS) { "$asset format ${book.format}" }
            check(book.sheets.map { it.name } == listOf("Values", "Second", "Hidden")) { "$asset sheets ${book.sheets.map { it.name }}" }
            checkValues(asset, book.workbook)
            val saveStart = SystemClock.elapsedRealtime()
            warnings = FileOutputStream(saved).use { OdsExporter.write(book.workbook, it, null, dir) }.size
            val saveMs = SystemClock.elapsedRealtime() - saveStart
            open(saved, null).use { checkValues("$asset saved", it.workbook) }
            saved.delete()
            source.delete()
            leftovers(asset)
            return "${asset.substringAfterLast('/')} openMs=$openMs saveMs=$saveMs warnings=$warnings dropped=${(book.info()["warnings"] as? List<*>)?.size ?: 0}"
        }
    }

    /** Opens an encrypted LibreOffice fixture. zh-CN: 打开一个 LibreOffice 加密夹具. */
    private fun encrypted(method: String, asset: String): String {
        val source = asset(asset)
        check(failure { open(source, null).close() } == XlsxErrorCodes.PASSWORD_REQUIRED) { "$method without a password" }
        check(failure { open(source, "wrong").close() } == XlsxErrorCodes.WRONG_PASSWORD) { "$method with a wrong password" }
        val start = SystemClock.elapsedRealtime()
        open(source, PASSWORD).use { book ->
            val openMs = SystemClock.elapsedRealtime() - start
            val secret = book.workbook.getSheet("Secret")
            check(secret.getRow(0).getCell(1).numericCellValue == 42.0) { "$method Secret!B1" }
            check(secret.getRow(0).getCell(0).stringCellValue.startsWith("secret ")) { "$method Secret!A1" }
            source.delete()
            leftovers(method)
            return "$method openMs=$openMs"
        }
    }

    /** An encrypted save and the `encrypt` / `decrypt` round trip. zh-CN: 加密保存与 `encrypt` / `decrypt` 往返. */
    private fun seal(): String {
        val source = asset("office/lo-features.ods")
        val sealed = File(dir, "plugin-ods-sealed.ods")
        val plain = File(dir, "plugin-ods-plain.ods")
        val reopened = File(dir, "plugin-ods-reopened.ods")
        val saveMs: Long
        open(source, null).use { book ->
            val start = SystemClock.elapsedRealtime()
            FileOutputStream(sealed).use { OdsExporter.write(book.workbook, it, PASSWORD, dir) }
            saveMs = SystemClock.elapsedRealtime() - start
        }
        check(failure { open(sealed, null).close() } == XlsxErrorCodes.PASSWORD_REQUIRED) { "sealed save without a password" }
        val openStart = SystemClock.elapsedRealtime()
        open(sealed, PASSWORD).use { checkValues("sealed save", it.workbook) }
        val openMs = SystemClock.elapsedRealtime() - openStart

        val encryptStart = SystemClock.elapsedRealtime()
        val encrypt = FileOutputStream(plain).use { CryptoOps.encrypt(source, source.name, PASSWORD, it, dir) }
        val encryptMs = SystemClock.elapsedRealtime() - encryptStart
        check(encrypt.format == XlsxContract.FORMAT_ODS) { "encrypt answered ${encrypt.format}" }
        val decryptStart = SystemClock.elapsedRealtime()
        val decrypt = FileOutputStream(reopened).use { CryptoOps.decrypt(plain, plain.name, PASSWORD, it, dir) }
        val decryptMs = SystemClock.elapsedRealtime() - decryptStart
        check(decrypt.format == XlsxContract.FORMAT_ODS) { "decrypt answered ${decrypt.format}" }
        open(reopened, null).use { checkValues("decrypted", it.workbook) }
        val bytes = sealed.length()
        listOf(source, sealed, plain, reopened).forEach { it.delete() }
        leftovers("seal")
        return "aes256Cbc save saveMs=$saveMs openMs=$openMs encryptMs=$encryptMs decryptMs=$decryptMs bytes=$bytes"
    }

    private fun checkValues(label: String, workbook: Workbook) {
        val values = workbook.getSheet("Values")
        check(values.getRow(0).getCell(1).numericCellValue == 1234.5) { "$label Values!B1" }
        val b8 = values.getRow(7).getCell(1)
        check(b8.cellFormula == "SUM(B1,B6)") { "$label Values!B8 ${b8.cellFormula}" }
        check(Math.abs(b8.numericCellValue - 1334.45) < 1e-9) { "$label Values!B8 ${b8.numericCellValue}" }
    }

    private fun leftovers(label: String) {
        val left = dir.list().orEmpty().filter { name -> INTERMEDIATE.any { name.startsWith(it) } }
        check(left.isEmpty()) { "$label leftovers $left" }
    }

    private fun asset(name: String): File = File(dir, "plugin-ods-" + name.substringAfterLast('/')).apply {
        context.assets.open(name).use { input -> FileOutputStream(this).use { input.copyTo(it) } }
    }

    /** Opens a fresh copy of [file] in full mode. zh-CN: 以 full 模式打开 [file] 的新副本. */
    private fun open(file: File, password: String?): PoiBook {
        val copy = File(dir, "open-ods-${++copies}.ods")
        file.copyTo(copy, overwrite = true)
        return try {
            BookOpener.open(copy, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = copy.name, password = password)) as PoiBook
        } catch (e: Throwable) {
            copy.delete()
            throw e
        }
    }

    private inline fun failure(block: () -> Unit): String? = try {
        block()
        null
    } catch (e: XlsxFailure) {
        e.code
    }

    private companion object {
        const val PASSWORD = "Tally-ODS-2026"
        val FLAVOURS = listOf("office/lo-features.ods", "office/excel-features.ods")
        val ENCRYPTED = listOf(
            "aes256Cbc" to "office/lo-encrypted-odf12.ods",
            "blowfishCfb" to "office/lo-encrypted-odf11.ods",
            "aes256GcmArgon2" to "office/lo-encrypted-latest.ods",
        )
        val INTERMEDIATE = listOf("ods-", "plain-", "sealed-")
    }

}
