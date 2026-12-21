package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.app.NotificationManager
import android.content.ClipboardManager
import android.content.Context
import android.graphics.BitmapFactory
import android.os.Build
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasNoClickAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextReplacement
import androidx.core.app.NotificationCompat
import androidx.core.content.edit
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.AutoJs6Scripts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptCodeTags
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.ToolboxTestEnvironment
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home.HomeActivity
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.nio.charset.Charset

/**
 * Each wizard of the toolbox once on a device (roadmap P4.2): the wizard opens from home, takes its input (the merge
 * adds its second file through the built-in file browser), the options are chosen through their dialogs and fields,
 * the task runs in the foreground service and ends with the result next to the source name (appendix D Q2 (a)), the
 * facts of the result page and a finished notification. The inputs and the results stay in the plugin's own external
 * files folder, which the built-in browser can list without all files access.
 * zh-CN: 在设备上把工具箱的每个向导各跑一次 (路线图 P4.2): 向导从首页打开, 接收输入 (合并经内置文件浏览器添加第二个文件), 选项经对话框与输入框选择,
 * 任务在前台服务中运行, 结束时结果以源文件名加后缀命名 (附录 D Q2 (a)), 结果页列出要点并发出结束通知. 输入与结果都放在插件自己的外部文件目录,
 * 内置浏览器无需所有文件访问权限即可列出.
 */
@RunWith(AndroidJUnit4::class)
class ToolboxWizardDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val environment = ToolboxTestEnvironment("toolbox-wizard-test")

    private val context get() = environment.context

    private val instrumentation get() = InstrumentationRegistry.getInstrumentation()

    private lateinit var inputs: File

    private lateinit var output: File

    @Before
    fun setUp() {
        environment.prepare()
        context.getSharedPreferences(ToolboxPreferences.FILE, Context.MODE_PRIVATE).edit { remove(CsvHints.KEY_GB18030_SEEN) }
        val base = File(checkNotNull(context.getExternalFilesDir(null)), "toolbox-wizard-test")
        base.deleteRecursively()
        inputs = File(base, "in").apply { mkdirs() }
        output = File(base, "out").apply { mkdirs() }
    }

    @After
    fun tearDown() {
        instrumentation.runOnMainSync {
            ToolTasks.tasks.filter { it.finished }.forEach { ToolTasks.dismiss(context, it) }
        }
        inputs.parentFile?.deleteRecursively()
        environment.restore()
    }

    @Test
    fun convertWritesTheChosenSheetAsCsv() {
        val book = File(inputs, "book.xlsx")
        XSSFWorkbook().use { workbook ->
            listOf("Jan" to listOf("Apple" to 3), "Feb" to listOf("Pear" to 5, "Plum" to 7)).forEach { (name, rows) ->
                val sheet = workbook.createSheet(name)
                sheet.createRow(0).apply {
                    createCell(0).setCellValue("Item")
                    createCell(1).setCellValue("Qty")
                }
                rows.forEachIndexed { index, (item, qty) ->
                    sheet.createRow(index + 1).apply {
                        createCell(0).setCellValue(item)
                        createCell(1).setCellValue(qty.toDouble())
                    }
                }
            }
            book.outputStream().use(workbook::write)
        }
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.CONVERT)
            addInputs(model, book)
            choose("tally.wizard.format", "tally.dialog.format", model.convertTargets.indexOf(XlsxContract.FORMAT_CSV))
            awaitCondition { model.convertFormat == XlsxContract.FORMAT_CSV }
            choose("tally.wizard.sheet", "tally.dialog.sheet", 1)
            awaitCondition { model.chosenSheet?.name == "Feb" }

            val result = run(model)
            val file = result.files.single()
            assertEquals("book-converted.csv", file.name)
            assertEquals(output.absolutePath, file.parent)
            assertEquals(listOf("Item,Qty", "Pear,5", "Plum,7"), lines(file, Charset.forName(model.outputEncoding)))
            awaitTag("tally.wizard.result.path")
            awaitTag("tally.wizard.open")
        }
    }

    /**
     * "Script code" on the confirm page names the planned output, on the result page the written one (roadmap P12.4);
     * "Copy" puts the code on the clipboard, and without the host only "Copy" is offered.
     * zh-CN: 确认页的 "脚本代码" 写出计划的输出, 结果页写出实际的输出 (路线图 P12.4); "复制" 把代码放进剪贴板, 宿主未安装时只提供 "复制".
     */
    @Test
    fun scriptCodeNamesThePlannedAndTheWrittenOutput() {
        val book = File(inputs, "code.xlsx")
        XSSFWorkbook().use { workbook ->
            workbook.createSheet("Data").createRow(0).createCell(0).setCellValue("x")
            book.outputStream().use(workbook::write)
        }
        File(output, "code-converted.csv").writeText("taken")
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.CONVERT)
            addInputs(model, book)
            choose("tally.wizard.format", "tally.dialog.format", model.convertTargets.indexOf(XlsxContract.FORMAT_CSV))
            awaitCondition { model.convertFormat == XlsxContract.FORMAT_CSV }

            click("tally.wizard.code")
            awaitTag(ScriptCodeTags.TEXT)
            val planned = codeText()
            assertTrue(planned, planned.contains("xlsx.convert("))
            assertTrue(planned, planned.contains("'" + book.absolutePath + "'"))
            // The name the run would take now, past the file already there. zh-CN: 现在开始时将使用的名称, 避开已有的文件.
            assertTrue(planned, planned.contains("'" + File(output, "code-converted-2.csv").absolutePath + "'"))
            if (AutoJs6Scripts.hostVersionCode(context) == null) {
                assertTrue("no host, no new script", compose.onAllNodesWithTag(ScriptCodeTags.NEW_SCRIPT).fetchSemanticsNodes().isEmpty())
            } else if (AutoJs6Scripts.isAvailable(context)) {
                awaitTag(ScriptCodeTags.NEW_SCRIPT)
            }
            click(ScriptCodeTags.COPY)
            awaitTag(ScriptCodeTags.COPIED)
            // Android 13 shows its clipboard overlay over the app right after a copy and withholds the clip from an app
            // without focus until it is gone. zh-CN: Android 13 复制后会在应用上方显示剪贴板浮层, 应用失去焦点期间读不到剪贴板, 浮层消失后再读.
            var clip: String? = null
            val deadline = System.currentTimeMillis() + TIMEOUT_MILLIS
            while (clip == null && System.currentTimeMillis() < deadline) {
                instrumentation.runOnMainSync {
                    clip = context.getSystemService(ClipboardManager::class.java)?.primaryClip?.getItemAt(0)?.text?.toString()
                }
                if (clip == null) Thread.sleep(500)
            }
            assertEquals(planned, clip?.trimEnd())
            click(ScriptCodeTags.CLOSE)
            compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag(ScriptCodeTags.TEXT).fetchSemanticsNodes().isEmpty() }

            val result = run(model)
            assertEquals("code-converted-2.csv", result.files.single().name)
            click("tally.wizard.result.code")
            awaitTag(ScriptCodeTags.TEXT)
            val written = codeText()
            assertTrue(written, written.contains("'" + result.files.single().absolutePath + "'"))
            click(ScriptCodeTags.CLOSE)
        }
    }

    @Test
    fun mergeTakesTheSecondFileFromTheBrowserAndAlignsTheColumns() {
        val a = File(inputs, "a.csv").apply { writeText(csv("Name,Qty", "x,1")) }
        File(inputs, "b.csv").writeText(csv("Qty,Name", "2,y"))
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.MERGE)
            addInputs(model, a)
            assertEquals(WizardViewModel.Blocker.MERGE_COUNT, model.blocker)

            // The built-in browser opens in the folder of the last input. zh-CN: 内置浏览器在最后一个输入所在目录打开.
            node("tally.wizard.add").performClick()
            click("browser.entry.b.csv")
            click("browser.confirm")
            awaitCondition { model.inputs.size == 2 && model.blocker == null }
            assertEquals(listOf("a.csv", "b.csv"), model.inputs.map { it.source.displayName })

            choose("tally.wizard.mergeMode", "tally.dialog.mergeMode", 1)
            awaitCondition { model.mergeMode == XlsxContract.MERGE_MODE_ROWS }
            choose("tally.wizard.format", "tally.dialog.format", model.mergeFormats.indexOf(XlsxContract.FORMAT_CSV))
            awaitCondition { model.mergeFormat == XlsxContract.FORMAT_CSV }
            assertTrue(model.header)

            val result = run(model)
            val file = result.files.single()
            assertEquals("a-merged.csv", file.name)
            assertEquals(listOf("Name,Qty", "x,1", "y,2"), lines(file, Charset.forName(ToolboxPreferences.csvWriteEncoding(context))))
        }
    }

    @Test
    fun splitByRowsThenByAColumnWritesTwoFolders() {
        val teams = listOf("A", "B", "C")
        val rows = (1..10).map { "${teams[(it - 1) % teams.size]},$it" }
        val data = File(inputs, "data.csv").apply { writeText(csv("Team,Score", *rows.toTypedArray())) }
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.SPLIT)
            addInputs(model, data)
            assertEquals(XlsxContract.SPLIT_BY_ROWS, model.splitBy)
            node("tally.wizard.count").performTextReplacement("4")
            awaitCondition { model.splitRows == 4 }

            val byRows = run(model)
            assertEquals("data${ToolRunner.SPLIT_SUFFIX}", checkNotNull(byRows.folder).name)
            assertEquals(listOf(4, 4, 2), byRows.files.sortedBy { it.name }.map { records(it).size - 1 })
            byRows.files.forEach { assertEquals("Team,Score", records(it).first()) }
            awaitTag("tally.wizard.result.parts")

            // Back to the options: the same input, now by the values of column A. zh-CN: 回到选项: 同一输入, 改为按 A 列的值拆分.
            click("tally.wizard.again")
            choose("tally.wizard.splitBy", "tally.dialog.splitBy", model.splitModes.indexOf(XlsxContract.SPLIT_BY_COLUMN))
            awaitCondition { model.splitBy == XlsxContract.SPLIT_BY_COLUMN }
            choose("tally.wizard.column", "tally.dialog.column", 0)
            awaitCondition { model.splitColumn == 1 }

            val byColumn = run(model)
            assertEquals("data${ToolRunner.SPLIT_SUFFIX}-2", checkNotNull(byColumn.folder).name)
            assertEquals(teams.size, byColumn.files.size)
            val groups = byColumn.files.map { file -> records(file).drop(1).map { it.substringBefore(',') }.toSet() }
            assertTrue("one team in each part: $groups", groups.all { it.size == 1 })
            assertEquals(teams.toSet(), groups.flatten().toSet())
            assertEquals(rows.size, byColumn.files.sumOf { records(it).size - 1 })
        }
    }

    @Test
    fun recodeShowsTheDetectionAndWritesTheChosenEncoding() {
        val text = csv("名称,数量", "苹果,3", "香蕉,12")
        val list = File(inputs, "list.csv").apply { writeBytes(text.toByteArray(Charsets.UTF_8)) }
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.RECODE)
            addInputs(model, list)
            assertEquals("UTF-8", model.firstInfo?.csv?.encoding)
            awaitText("tally.wizard.detected", "UTF-8")
            choose("tally.wizard.encoding", "tally.dialog.encoding", ToolboxPreferences.ENCODINGS.indexOf(GB18030))
            awaitCondition { model.recodeEncoding == GB18030 }

            // The one-time hint on how Excel opens a GB18030 csv (appendix D Q145 (b), D381).
            // zh-CN: Excel 如何打开 GB18030 csv 的一次性提示 (附录 D Q145 (b), D381).
            click("tally.hint.gb18030.ok")
            compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag("tally.hint.gb18030").fetchSemanticsNodes().isEmpty() }
            assertTrue(CsvHints.seen(context))

            val result = run(model)
            val file = result.files.single()
            assertEquals("list-gb18030.csv", file.name)
            // GB18030 is not a Unicode encoding: no byte order mark. zh-CN: GB18030 不是 Unicode 编码: 没有字节顺序标记.
            assertTrue(file.readBytes().contentEquals(text.toByteArray(Charset.forName(GB18030))))
        }
    }

    @Test
    fun dedupePreviewsAndRemovesTheRowsOfTheChosenColumns() {
        val dup = File(inputs, "dup.csv").apply { writeText(csv("K,V", "a,1", "b,2", "a,1", "a,3")) }
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.DEDUPE)
            addInputs(model, dup)

            node("tally.wizard.columns").performClick()
            click("tally.dialog.columns.0")
            click("tally.dialog.columns.confirm")
            awaitCondition { model.dedupeColumns == setOf(1) }
            choose("tally.wizard.keep", "tally.dialog.keep", 1)
            awaitCondition { model.keep == XlsxContract.KEEP_LAST }

            node("tally.wizard.preview").performClick()
            awaitCondition { model.preview != null || model.previewFailure != null }
            assertNull(model.previewFailure)
            assertEquals(2, model.preview)
            awaitTag("tally.wizard.preview.result")

            val result = run(model)
            assertEquals(2, result.removed)
            val file = result.files.single()
            assertEquals("dup-deduped.csv", file.name)
            assertEquals(listOf("K,V", "b,2", "a,3"), lines(file, Charsets.UTF_8))
            awaitTag("tally.wizard.result.removed")
        }
    }

    /**
     * The template fill wizard (roadmap P12.2, D379): the template is the input, the JSON data file comes from the built-in
     * browser (D382), and a placeholder without a value is kept as chosen; the filled workbook opens in the viewer.
     * zh-CN: 模板填充向导 (路线图 P12.2, D379): 模板是输入, JSON 数据文件经内置浏览器选择 (D382), 没有值的占位符按所选策略保留; 填充结果可在查看器中打开.
     */
    @Test
    fun fillWritesTheTemplateWithTheJsonData() {
        val template = File(inputs, "invoice.xlsx")
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            sheet.createRow(0).createCell(0).setCellValue("Invoice {{no}}")
            sheet.createRow(1).createCell(0).setCellValue("{{customer}}")
            template.outputStream().use(workbook::write)
        }
        File(inputs, "data.json").writeText("""{"no": "A-7"}""")
        File(inputs, "broken.json").writeText("[1, 2]")
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.FILL)
            addInputs(model, template)
            assertEquals(WizardViewModel.Blocker.NO_DATA, model.blocker)
            awaitTag("tally.wizard.data.empty")

            // A JSON array is not usable data. zh-CN: JSON 数组不能作为数据.
            click("tally.wizard.data.choose")
            click("browser.entry.broken.json")
            awaitCondition { model.fillData?.failure != null }
            assertEquals(WizardViewModel.Blocker.DATA_INVALID, model.blocker)

            click("tally.wizard.data.choose")
            click("browser.entry.data.json")
            awaitCondition { model.fillData?.keys == 1 && model.blocker == null }
            assertEquals("data.json", model.fillData?.name)
            awaitTag("tally.wizard.data.summary")

            choose("tally.wizard.missing", "tally.dialog.missing", WizardViewModel.MISSING_POLICIES.indexOf(XlsxContract.MISSING_KEEP))
            awaitCondition { model.fillMissing == XlsxContract.MISSING_KEEP }

            val result = run(model)
            val file = result.files.single()
            assertEquals("invoice-filled.xlsx", file.name)
            assertEquals(output.absolutePath, file.parent)
            XSSFWorkbook(file).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertEquals("Invoice A-7", sheet.getRow(0).getCell(0).stringCellValue)
                assertEquals("{{customer}}", sheet.getRow(1).getCell(0).stringCellValue)
            }
            awaitTag("tally.wizard.open")
        }
    }

    /**
     * The image wizard (roadmap P12.2, D380): a range, a scale and the headings are chosen, a wrong range blocks the start,
     * and the result page previews the image.
     * zh-CN: 转为图片向导 (路线图 P12.2, D380): 选择范围, 缩放与表头, 错误的范围会阻止开始, 结果页预览图片.
     */
    @Test
    fun renderDrawsTheChosenRangeAndPreviewsIt() {
        val book = File(inputs, "book.xlsx")
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            (0 until 6).forEach { r ->
                sheet.createRow(r).apply {
                    createCell(0).setCellValue("Row $r")
                    createCell(1).setCellValue(r.toDouble())
                    createCell(2).setCellValue("x".repeat(r + 1))
                }
            }
            book.outputStream().use(workbook::write)
        }
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val model = openWizard(scenario, ToolKind.RENDER)
            addInputs(model, book)
            // One sheet: the row names it and cannot be changed; the subtitle counts the sheets (Q260 (a)).
            // zh-CN: 只有一张工作表: 该行显示其名称且不可更改; 副标题为工作表个数 (Q260 (a)).
            awaitText("tally.wizard.sheet", "Sheet1")
            node("tally.wizard.sheet").assert(hasNoClickAction())
            awaitText("tally.wizard.input.0.summary", context.resources.getQuantityString(R.plurals.wizard_input_sheets, 1, "XLSX", 1))
            node("tally.wizard.range").performTextReplacement("B2:")
            awaitCondition { model.blocker == WizardViewModel.Blocker.RANGE }
            node("tally.wizard.range").performTextReplacement("A1:B3")
            awaitCondition { model.renderRange == "A1:B3" && model.blocker == null }
            choose("tally.wizard.scale", "tally.dialog.scale", WizardViewModel.RENDER_SCALES.indexOf(1.0))
            awaitCondition { model.renderScale == 1.0 }
            click("tally.wizard.headings")
            awaitCondition { model.renderHeadings }

            val result = run(model)
            val file = result.files.single()
            assertEquals("book-image.png", file.name)
            assertNull(result.folder)
            val signature = byteArrayOf(0x89.toByte(), 'P'.code.toByte(), 'N'.code.toByte(), 'G'.code.toByte())
            assertTrue(file.readBytes().copyOf(4).contentEquals(signature))
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeFile(file.path, bounds)
            assertTrue("drawn: ${bounds.outWidth}x${bounds.outHeight}", bounds.outWidth > 0 && bounds.outHeight > 0)
            awaitTag("tally.wizard.result.preview")
            awaitTag("tally.wizard.open")
        }
    }

    // ---- Steps. zh-CN: 步骤. ----

    /** Opens the wizard of [kind] from home and answers its model. zh-CN: 从首页打开 [kind] 的向导并返回其模型. */
    private fun openWizard(scenario: ActivityScenario<HomeActivity>, kind: ToolKind): WizardViewModel {
        awaitTag("tally.home")
        node("tally.home.tool.${kind.id}").performClick()
        awaitTag("tally.wizard")
        var model: WizardViewModel? = null
        scenario.onActivity { activity ->
            val entry = checkNotNull(activity.navigation?.currentBackStackEntry)
            assertEquals(HomeActivity.ROUTE_TOOL, entry.destination.route)
            model = ViewModelProvider(entry)[WizardViewModel::class.java]
        }
        return checkNotNull(model).also { assertEquals(kind, it.kind) }
    }

    /** Adds [files] as picked files and sends the results to [output]. zh-CN: 把 [files] 作为选中的文件加入, 结果写到 [output]. */
    private fun addInputs(model: WizardViewModel, vararg files: File) {
        instrumentation.runOnMainSync {
            model.addFiles(files.toList())
            model.folder = output
        }
        awaitCondition { model.inputs.size == files.size && model.inputs.all { it.ready } }
    }

    /**
     * Starts the task with the start button and waits for its result page and its finished notification.
     * zh-CN: 用开始按钮启动任务, 等待结果页与结束通知.
     */
    private fun run(model: WizardViewModel): ToolResult {
        assertNull("blocked: ${model.blocker}", model.blocker)
        click("tally.wizard.start")
        awaitCondition { model.task?.finished == true }
        val task = checkNotNull(model.task)
        val state = task.state
        assertTrue("the task failed: ${(state as? ToolTask.State.Failed)?.failure?.details}", state is ToolTask.State.Done)
        awaitTag("tally.wizard.done")
        val manager = checkNotNull(context.getSystemService(NotificationManager::class.java))
        // Notification channels exist from API 26 on; before that only the id is compared.
        // zh-CN: 通知渠道从 API 26 起才有, 更早的版本只比较 id.
        awaitCondition {
            manager.activeNotifications.any {
                it.id == FINISHED_ID_BASE + task.id &&
                    (Build.VERSION.SDK_INT < Build.VERSION_CODES.O || NotificationCompat.getChannelId(it.notification) == TaskNotifications.CHANNEL_TASKS)
            }
        }
        return (state as ToolTask.State.Done).result
    }

    /** The text of the open "Script code" dialog. zh-CN: 打开中的 "脚本代码" 对话框的文本. */
    private fun codeText(): String =
        compose.onNodeWithTag(ScriptCodeTags.TEXT).fetchSemanticsNode().config[SemanticsProperties.Text].joinToString("") { it.text }

    /** Opens [row], picks option [index] of [dialog] and confirms it. zh-CN: 打开 [row], 选择 [dialog] 的第 [index] 项并确认. */
    private fun choose(row: String, dialog: String, index: Int) {
        assertTrue("$dialog has no option $index", index >= 0)
        node(row).performClick()
        click("$dialog.$index")
        compose.onNodeWithTag("$dialog.confirm").performClick()
        compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag("$dialog.confirm").fetchSemanticsNodes().isEmpty() }
    }

    /**
     * The node of [tag], brought into view: a row of a lazy list that is not composed yet is scrolled to first.
     * zh-CN: [tag] 对应的节点并滚动到可见: 懒加载列表中尚未组合的行先滚动到它.
     */
    private fun node(tag: String): SemanticsNodeInteraction {
        if (compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isEmpty()) {
            LISTS.firstOrNull { compose.onAllNodesWithTag(it).fetchSemanticsNodes().isNotEmpty() }
                ?.let { compose.onNodeWithTag(it).performScrollToNode(hasTestTag(tag)) }
        }
        awaitTag(tag)
        val node = compose.onNodeWithTag(tag)
        val scrolls = node.fetchSemanticsNode().let { found ->
            generateSequence(found.parent) { it.parent }.any { SemanticsActions.ScrollBy in it.config }
        }
        if (scrolls) node.performScrollTo()
        return node
    }

    private fun click(tag: String) {
        node(tag).performClick()
    }

    private fun awaitCondition(condition: () -> Boolean) {
        compose.waitUntil(TIMEOUT_MILLIS) { condition() }
    }

    private fun awaitTag(tag: String) {
        compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }
    }

    /** Waits until a text of the node tagged [tag] contains [expected]. zh-CN: 等到带 [tag] 标签的节点有文本包含 [expected]. */
    private fun awaitText(tag: String, expected: String) {
        compose.waitUntil(TIMEOUT_MILLIS) {
            compose.onAllNodesWithTag(tag).fetchSemanticsNodes().any { node ->
                node.config.getOrNull(SemanticsProperties.Text)?.any { expected in it.text } == true
            }
        }
    }

    private fun csv(vararg rows: String): String = rows.joinToString("") { it + CRLF }

    /** The records of a text result without its byte order mark. zh-CN: 去掉字节顺序标记后的文本结果记录. */
    private fun lines(file: File, charset: Charset): List<String> =
        file.readBytes().toString(charset).removePrefix(BOM).split(CRLF).dropLastWhile(String::isEmpty)

    private fun records(file: File): List<String> = lines(file, Charset.forName(ToolboxPreferences.csvWriteEncoding(context)))

    private companion object {
        const val TIMEOUT_MILLIS = 20_000L
        const val GB18030 = "GB18030"
        const val CRLF = "\r\n"
        val BOM = 0xFEFF.toChar().toString()

        /** The id base of the finished notifications of [ToolTaskService]. zh-CN: [ToolTaskService] 结束通知的 id 基数. */
        const val FINISHED_ID_BASE = 4_200

        /** The lazy lists a tagged row may still have to be scrolled into. zh-CN: 带标签的行可能尚需滚动进入的懒加载列表. */
        val LISTS = listOf("tally.wizard", "tally.home")
    }

}
