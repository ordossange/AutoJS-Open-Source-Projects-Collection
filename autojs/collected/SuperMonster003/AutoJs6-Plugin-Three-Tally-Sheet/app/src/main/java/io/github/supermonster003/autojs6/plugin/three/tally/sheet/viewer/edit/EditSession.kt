package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleValidator
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.FormulaText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaParseException
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.WorkbookEvaluatorProvider
import org.apache.poi.ss.formula.eval.AreaEval
import org.apache.poi.ss.formula.eval.BlankEval
import org.apache.poi.ss.formula.eval.BoolEval
import org.apache.poi.ss.formula.eval.ErrorEval
import org.apache.poi.ss.formula.eval.NotImplementedException
import org.apache.poi.ss.formula.eval.NumberEval
import org.apache.poi.ss.formula.eval.OperandResolver
import org.apache.poi.ss.formula.eval.RefEval
import org.apache.poi.ss.formula.eval.StringEval
import org.apache.poi.ss.formula.eval.ValueEval
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.DataValidation
import org.apache.poi.ss.usermodel.DataValidationConstraint
import org.apache.poi.ss.formula.DataValidationEvaluator
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.FormulaEvaluator
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.io.Closeable
import java.io.File
import java.util.Locale

/**
 * The editing state of one workbook in the viewer (roadmap P3.2, D134, D135): the command stack with undo and redo,
 * checkpoints for the commands that cannot undo themselves, recalculation after each edit, data validation and the
 * formula preview. Every method runs on the viewer's worker thread.
 * zh-CN: 查看器中一个工作簿的编辑状态 (路线图 P3.2, D134, D135): 带撤销与重做的命令栈, 无法自行撤销的命令所用的检查点, 每次编辑后的重算,
 * 数据有效性与公式预览. 所有方法都在查看器的工作线程上运行.
 */
internal class EditSession(editor: BookEditor, private val checkpoints: File) : Closeable {

    /** The editor; a checkpoint restore replaces it. zh-CN: 编辑器; 从检查点还原时被替换. */
    var editor: BookEditor = editor
        private set

    /** The file is csv or tsv, which keeps values only. zh-CN: 文件是 csv 或 tsv, 只保存值. */
    val csv: Boolean get() = editor.source != null

    /** A style or layout edit of a csv or tsv file, which saving drops (P3.3). zh-CN: csv 或 tsv 文件的样式或布局改动, 保存时会丢弃 (P3.3). */
    var styled: Boolean = false
        private set

    /** A checkpoint could not be restored; the session must end. zh-CN: 无法还原检查点; 必须结束会话. */
    var broken: Boolean = false
        private set

    private class Entry(val id: Long, val command: EditCommand, var checkpoint: File?)

    private val undo = ArrayDeque<Entry>()

    private val redo = ArrayDeque<Entry>()

    private var nextId = 1L

    private var baseId = 0L

    private var savedId = 0L

    /** The checkpoint file the current editor was loaded from, kept until the editor closes. zh-CN: 当前编辑器载入时所用的检查点文件, 编辑器关闭之前保留. */
    private var backing: File? = null

    private var evaluator: FormulaEvaluator? = null

    private var validator: DataValidationEvaluator? = null

    private val formulas = HashSet<Long>()

    private val formatter = DataFormatter(Locale.getDefault())

    val canUndo: Boolean get() = undo.isNotEmpty() && !broken

    val canRedo: Boolean get() = redo.isNotEmpty() && !broken

    /** Edits not saved yet. zh-CN: 有尚未保存的编辑. */
    val dirty: Boolean get() = currentId != savedId

    private val currentId: Long get() = undo.lastOrNull()?.id ?: baseId

    /** Steps that can be undone. zh-CN: 可撤销的步数. */
    val undoCount: Int get() = undo.size

    /** What a command did, for refreshing the grid. zh-CN: 命令的结果, 用于刷新表格. */
    class Change(val sheet: Int, val kind: ChangeKind, val area: CellArea?)

    /** The outcome of [run]. zh-CN: [run] 的结果. */
    sealed class Outcome {

        class Applied(val change: Change) : Outcome()

        /** A data validation rejected the value; the edit was taken back. zh-CN: 数据有效性拒绝了该值; 编辑已撤回. */
        class Rejected(val rule: Rule) : Outcome()

    }

    /**
     * Runs [command] and pushes it onto the undo stack. A failure leaves the workbook as it was and is rethrown. With
     * [allowWarning] a value that breaks a warning or information rule stays; a stop rule always rejects it.
     * zh-CN: 执行 [command] 并压入撤销栈. 失败时工作簿保持原状并重新抛出异常. [allowWarning] 时违反警告或信息规则的值保留; 停止规则总是拒绝.
     */
    fun run(command: EditCommand, allowWarning: Boolean = false): Outcome {
        check(!broken) { "the edit session is broken" }
        val checkpoint = if (command.prepare(editor)) writeCheckpoint() else null
        try {
            command.apply(editor)
        } catch (e: Throwable) {
            recover(command, checkpoint)
            throw e
        }
        if (command.kind == ChangeKind.VALUES && command is EditCommand.SetCell) {
            recalc(command, structural = false)
            val rule = violation(command.sheet, command.row, command.column)
            if (rule != null && (rule.errorStyle == DataValidation.ErrorStyle.STOP || !allowWarning)) {
                command.revert(editor)
                recalc(command, structural = false)
                return Outcome.Rejected(rule)
            }
        } else {
            afterChange(command)
        }
        if (csv && (command.kind == ChangeKind.STYLE || command.kind == ChangeKind.LAYOUT || command is EditCommand.Paste && command.restyles)) styled = true
        redo.forEach { discard(it) }
        redo.clear()
        undo.addLast(Entry(nextId++, command, checkpoint))
        trim()
        return Outcome.Applied(Change(command.sheet, command.kind, command.area))
    }

    /** Undoes the last command. zh-CN: 撤销上一条命令. */
    fun undo(): Change? {
        if (!canUndo) return null
        val entry = undo.removeLast()
        val checkpoint = entry.checkpoint
        if (checkpoint != null) {
            restore(checkpoint)
        } else {
            entry.command.revert(editor)
            afterChange(entry.command)
        }
        redo.addLast(entry)
        val command = entry.command
        return Change(command.undoSheet, if (checkpoint != null) ChangeKind.SHEETS else command.kind, command.area)
    }

    /** Applies the last undone command again. zh-CN: 重新执行上一条被撤销的命令. */
    fun redo(): Change? {
        if (!canRedo) return null
        val entry = redo.last()
        val command = entry.command
        // The checkpoint holds the state before the command, which is the current state again.
        // zh-CN: 检查点保存的是命令执行之前的状态, 即当前状态, 可以沿用.
        if (command.prepare(editor) && entry.checkpoint == null) entry.checkpoint = writeCheckpoint()
        try {
            command.apply(editor)
        } catch (e: Throwable) {
            recover(command, entry.checkpoint)
            throw e
        }
        redo.removeLast()
        afterChange(command)
        undo.addLast(entry)
        return Change(command.sheet, command.kind, command.area)
    }

    /** The current state was saved. zh-CN: 当前状态已保存. */
    fun markSaved() {
        savedId = currentId
        if (!csv) styled = false
    }

    // ----- clipboard (D142) -----

    /** Copies [area] of the 0-based [sheet] for pasting; see [CellClip.capture]. zh-CN: 复制 0 基工作表 [sheet] 的 [area] 以备粘贴; 见 [CellClip.capture]. */
    fun copy(sheet: Int, area: CellArea): CellClip = CellClip.capture(editor, sheet, area)

    /**
     * Pastes [clip] for the selection [selected] of the 0-based [sheet] ([EditCommand.Paste.target] decides where);
     * [valuesOnly] writes the values and keeps the target's styles.
     * zh-CN: 把 [clip] 粘贴到 0 基工作表 [sheet] 的选区 [selected] (位置由 [EditCommand.Paste.target] 决定); [valuesOnly] 时只写入值, 保留目标的样式.
     */
    fun paste(sheet: Int, selected: CellArea, clip: CellClip, valuesOnly: Boolean): Change {
        val command = EditCommand.Paste(sheet, EditCommand.Paste.target(selected, clip), PasteSource.Cells(clip, valuesOnly))
        return (run(command) as Outcome.Applied).change
    }

    /** What [pasteText] did: the change (null when every cell was skipped) and the cells skipped. zh-CN: [pasteText] 的结果: 改动 (全部单元格都被跳过时为 null) 与跳过的单元格数. */
    class TextPaste(val change: Change?, val skipped: Int)

    /**
     * Pastes tab separated [text] from the system clipboard from the 0-based cell on, each field read as typing it into
     * its cell would (D137). A field that cannot be written (a formula that does not parse, text over the length limit)
     * or that breaks a data validation rule with an error alert is skipped and its cell left as it was.
     * zh-CN: 从 0 基单元格开始粘贴系统剪贴板中制表符分隔的 [text], 每个字段按输入到对应单元格的方式解读 (D137). 无法写入的字段 (无法解析的公式,
     * 超过长度上限的文本) 或违反带出错警告的数据有效性规则的字段被跳过, 其单元格保持原样.
     */
    fun pasteText(sheet: Int, row: Int, column: Int, text: String): TextPaste {
        val fields = TabText.parse(text)
        val columns = fields.maxOfOrNull { it.size } ?: 0
        if (columns == 0) return TextPaste(null, 0)
        val workbook = editor.workbook
        val version = workbook.spreadsheetVersion
        val lastRow = row.toLong() + fields.size - 1
        val lastColumn = column.toLong() + columns - 1
        if (lastRow > version.lastRowIndex || lastColumn > version.lastColumnIndex) throw PasteRefused(PasteRefused.Reason.BEYOND_SHEET)
        val area = CellArea(row, column, lastRow.toInt(), lastColumn.toInt())
        if (area.cellCount > EditLimits.MAX_RANGE_CELLS) throw XlsxFailure.limitExceeded("pasting ${area.cellCount} cells; the editor pastes at most ${EditLimits.MAX_RANGE_CELLS}")
        val parser = FormulaText.of(workbook)
        var skipped = 0
        var probed = false
        val inputs = fields.mapIndexed { r, line ->
            line.mapIndexed { c, field ->
                val at = row + r
                val to = column + c
                val input = input(sheet, at, to, field)
                val writable = when (input) {
                    is CellInput.Text -> input.text.length <= version.maxTextLength
                    is CellInput.Formula -> parser != null && runCatching { parser.parse(input.text, FormulaType.CELL, sheet, at) }.isSuccess
                    else -> true
                }
                val alerting = writable && alerting(sheet, at, to)
                if (alerting) probed = true
                val valid = writable && (!alerting || allowed(sheet, at, to, input))
                if (valid) {
                    input
                } else {
                    skipped++
                    null
                }
            }
        }
        if (probed) {
            evaluator().clearAllCachedResultValues()
            validator?.clearAllCachedValues()
        }
        if (inputs.all { line -> line.all { it == null } }) return TextPaste(null, skipped)
        val outcome = run(EditCommand.Paste(sheet, area, PasteSource.Text(inputs)))
        return TextPaste((outcome as Outcome.Applied).change, skipped)
    }

    /**
     * Whether [input] passes the data validation of the 0-based cell: it is tried in the cell, as the cell editor would,
     * and the cell is put back.
     * zh-CN: [input] 能否通过 0 基单元格的数据有效性: 像单元格编辑器那样在该单元格中试写, 然后还原该单元格.
     */
    private fun allowed(sheet: Int, row: Int, column: Int, input: CellInput): Boolean {
        val probe = EditCommand.SetCell(sheet, row, column, input)
        probe.apply(editor)
        return try {
            evaluator().clearAllCachedResultValues()
            validator?.clearAllCachedValues()
            violation(sheet, row, column) == null
        } finally {
            probe.revert(editor)
        }
    }

    /** The cell has a data validation rule with an error alert. zh-CN: 单元格有带出错警告的数据有效性规则. */
    private fun alerting(sheet: Int, row: Int, column: Int): Boolean = try {
        validator().getValidationForCell(reference(sheet, row, column))?.showErrorBox == true
    } catch (_: RuntimeException) {
        false
    }

    // ----- checkpoints -----

    private fun writeCheckpoint(): File {
        // The directory is made on the first checkpoint, so a file that is only viewed adds nothing to the cache (roadmap P12.5).
        // zh-CN: 目录在写第一个检查点时才建立, 只查看不修改的文件不会在缓存里多出内容 (路线图 P12.5).
        checkpoints.mkdirs()
        val workbook = editor.workbook
        val file = File(checkpoints, "cp-${System.nanoTime()}.${if (workbook is HSSFWorkbook) "xls" else "xlsx"}")
        try {
            file.outputStream().buffered().use { out ->
                // A checkpoint is written without the password; it stays in the app's private cache (D134).
                // zh-CN: 检查点不带密码写出; 它只存放在应用私有缓存中 (D134).
                if (workbook is HSSFWorkbook) XlsCrypto.write(workbook, out, null) else workbook.write(out)
            }
        } catch (e: Throwable) {
            file.delete()
            throw e
        }
        return file
    }

    private fun recover(command: EditCommand, checkpoint: File?) {
        if (checkpoint != null) {
            try {
                restore(checkpoint)
            } finally {
                discardFile(checkpoint)
            }
            return
        }
        // A command without a checkpoint fails before it changes anything, or takes back what it did.
        // zh-CN: 没有检查点的命令要么在改动之前失败, 要么撤回已做的改动.
        runCatching { command.revert(editor) }
        resetEvaluation()
    }

    private fun restore(file: File) {
        val previous = editor
        val format = previous.poi.format
        val book = try {
            PoiBook.open(file, if (previous.workbook is HSSFWorkbook) FORMAT_XLS else format, false)
        } catch (e: XlsxFailure) {
            // Not enough heap for two copies: close the current one and try again. zh-CN: 堆不够容纳两份: 关闭当前的一份后重试.
            runCatching { previous.close() }
            try {
                PoiBook.open(file, if (previous.workbook is HSSFWorkbook) FORMAT_XLS else format, false)
            } catch (again: Throwable) {
                broken = true
                throw again
            }
        }
        editor = BookEditor.restored(previous, book)
        EditClipboard.release(previous.workbook)
        runCatching { previous.close() }
        val released = backing
        backing = file
        if (released != null && !inUse(released)) released.delete()
        resetEvaluation()
    }

    private fun inUse(file: File): Boolean = file == backing || undo.any { it.checkpoint == file } || redo.any { it.checkpoint == file }

    private fun discard(entry: Entry) {
        val file = entry.checkpoint ?: return
        entry.checkpoint = null
        discardFile(file)
    }

    private fun discardFile(file: File) {
        if (!inUse(file)) file.delete()
    }

    private fun trim() {
        while (undo.size > EditLimits.HISTORY || undo.count { it.checkpoint != null } > EditLimits.CHECKPOINTS) {
            val dropped = undo.removeFirst()
            baseId = dropped.id
            discard(dropped)
        }
    }

    override fun close() {
        EditClipboard.release(editor.workbook)
        runCatching { editor.close() }
        undo.forEach { it.checkpoint?.delete() }
        redo.forEach { it.checkpoint?.delete() }
        undo.clear()
        redo.clear()
        backing?.delete()
        backing = null
        checkpoints.listFiles()?.forEach { it.delete() }
        checkpoints.delete()
    }

    // ----- recalculation -----

    private fun evaluator(): FormulaEvaluator {
        evaluator?.let { return it }
        val workbook = editor.workbook
        val created = workbook.creationHelper.createFormulaEvaluator()
        formulas.clear()
        for (index in 0 until workbook.numberOfSheets) {
            for (row in workbook.getSheetAt(index)) {
                for (cell in row) if (cell.cellType == CellType.FORMULA) formulas += key(index, cell.rowIndex, cell.columnIndex)
            }
        }
        evaluator = created
        return created
    }

    private fun resetEvaluation() {
        evaluator = null
        validator = null
    }

    private fun afterChange(command: EditCommand) {
        when (command.kind) {
            ChangeKind.VALUES -> recalc(command, structural = false)
            ChangeKind.STRUCTURE, ChangeKind.SHEETS -> recalc(command, structural = true)
            ChangeKind.STYLE, ChangeKind.LAYOUT, ChangeKind.CHARTS -> Unit
        }
    }

    /**
     * Evaluates the formulas again after [command]: all of them while there are at most [EditLimits.RECALC_ALL],
     * otherwise those in the command's area, the rest at saving (the editor stays stale).
     * zh-CN: 在 [command] 之后重新计算公式: 公式不超过 [EditLimits.RECALC_ALL] 个时全部计算, 否则只计算命令区域中的公式, 其余在保存时计算
     * (编辑器保持过期标记).
     */
    private fun recalc(command: EditCommand, structural: Boolean) {
        if (structural) resetEvaluation()
        val ev = evaluator()
        ev.clearAllCachedResultValues()
        validator?.clearAllCachedValues()
        val workbook = editor.workbook
        val area = command.area
        if (!structural && area != null && command.sheet in 0 until workbook.numberOfSheets) rescan(command.sheet, area)
        if (formulas.size <= EditLimits.RECALC_ALL) {
            for (key in formulas.toList()) evaluate(ev, cellAt(key) ?: continue)
        } else if (area != null && command.sheet in 0 until workbook.numberOfSheets) {
            val sheet = workbook.getSheetAt(command.sheet)
            for (row in rowsIn(sheet, area)) {
                for (cell in row) if (cell.columnIndex in area.columns && cell.cellType == CellType.FORMULA) evaluate(ev, cell)
            }
        }
        editor.edited()
    }

    private fun evaluate(ev: FormulaEvaluator, cell: Cell) {
        try {
            ev.evaluateFormulaCell(cell)
        } catch (_: RuntimeException) {
            // The cell keeps its cached value; saving reports the failure. zh-CN: 单元格保留缓存值; 保存时报告该失败.
        } catch (_: StackOverflowError) {
        }
    }

    private fun rescan(sheetIndex: Int, area: CellArea) {
        formulas.removeAll { (it ushr SHEET_SHIFT).toInt() == sheetIndex && ((it ushr ROW_SHIFT) and ROW_MASK).toInt() in area.rows && (it and COLUMN_MASK).toInt() in area.columns }
        val sheet = editor.workbook.getSheetAt(sheetIndex)
        for (row in rowsIn(sheet, area)) {
            for (cell in row) {
                if (cell.columnIndex in area.columns && cell.cellType == CellType.FORMULA) formulas += key(sheetIndex, cell.rowIndex, cell.columnIndex)
            }
        }
    }

    private fun rowsIn(sheet: Sheet, area: CellArea) =
        if (area.lastRow - area.firstRow + 1 > sheet.physicalNumberOfRows) sheet.filter { it.rowNum in area.rows } else area.rows.mapNotNull { sheet.getRow(it) }

    private fun cellAt(key: Long): Cell? {
        val workbook = editor.workbook
        val sheetIndex = (key ushr SHEET_SHIFT).toInt()
        if (sheetIndex >= workbook.numberOfSheets) return null
        return workbook.getSheetAt(sheetIndex).getRow(((key ushr ROW_SHIFT) and ROW_MASK).toInt())?.getCell((key and COLUMN_MASK).toInt())
    }

    // ----- validation -----

    /** A data validation rule of a cell, as the editor shows it. zh-CN: 单元格的数据有效性规则, 按编辑器的显示方式整理. */
    class Rule(
        /** Values of a list rule, null for other rules. zh-CN: 列表规则的值, 其他规则为 null. */
        val list: List<String>?,
        val promptTitle: String?,
        val prompt: String?,
        /** `DataValidation.ErrorStyle`. */
        val errorStyle: Int,
        val errorTitle: String?,
        val error: String?,
    )

    private fun validator(): DataValidationEvaluator =
        validator ?: RuleValidator(editor.workbook, evaluator() as WorkbookEvaluatorProvider).also { validator = it }

    private fun reference(sheet: Int, row: Int, column: Int) = CellReference(editor.workbook.getSheetName(sheet), row, column, false, false)

    /** The rule of a cell, or null. zh-CN: 单元格的规则, 或 null. */
    fun rule(sheet: Int, row: Int, column: Int): Rule? {
        val reference = reference(sheet, row, column)
        val validation = try {
            validator().getValidationForCell(reference)
        } catch (_: RuntimeException) {
            null
        } ?: return null
        val list = if (validation.validationConstraint.validationType == DataValidationConstraint.ValidationType.LIST) {
            try {
                validator().getValidationValuesForCell(reference)?.map { text(it) }
            } catch (_: RuntimeException) {
                null
            }
        } else {
            null
        }
        return Rule(
            list = list,
            promptTitle = validation.promptBoxTitle?.takeIf { validation.showPromptBox },
            prompt = validation.promptBoxText?.takeIf { validation.showPromptBox },
            errorStyle = validation.errorStyle,
            errorTitle = validation.errorBoxTitle,
            error = validation.errorBoxText,
        )
    }

    /** The rule the cell breaks, or null; a rule without an error alert never rejects (as in Excel). zh-CN: 单元格违反的规则, 或 null; 不显示出错警告的规则从不拒绝 (同 Excel). */
    private fun violation(sheet: Int, row: Int, column: Int): Rule? {
        val reference = reference(sheet, row, column)
        val validation = try {
            validator().getValidationForCell(reference)
        } catch (_: RuntimeException) {
            null
        } ?: return null
        if (!validation.showErrorBox) return null
        val valid = try {
            validator().isValidCell(reference)
        } catch (_: RuntimeException) {
            true
        }
        return if (valid) null else rule(sheet, row, column)
    }

    // ----- preview -----

    /** The formula preview of the cell editor. zh-CN: 单元格编辑器的公式预览. */
    sealed class Preview {

        data class Value(val text: String) : Preview()

        /** The formula does not parse; it cannot be committed. zh-CN: 公式无法解析; 不能提交. */
        data class Invalid(val message: String) : Preview()

        /** The formula parses but cannot be evaluated here (such as a function POI lacks); it can be committed. zh-CN: 公式可以解析但无法在此计算 (例如 POI 缺少的函数); 可以提交. */
        data class Unsupported(val message: String) : Preview()

    }

    /** Evaluates [formula] (without `=`) as if it were in the cell. zh-CN: 把 [formula] (不含 `=`) 当作位于该单元格中计算. */
    fun preview(sheet: Int, row: Int, column: Int, formula: String): Preview {
        val provider = evaluator() as WorkbookEvaluatorProvider
        val value = try {
            provider._getWorkbookEvaluator().evaluate(formula, reference(sheet, row, column))
        } catch (e: FormulaParseException) {
            return Preview.Invalid(e.message.orEmpty())
        } catch (e: NotImplementedException) {
            return Preview.Unsupported(e.cause?.message ?: e.message.orEmpty())
        } catch (e: RuntimeException) {
            return Preview.Unsupported(e.message.orEmpty())
        } catch (_: StackOverflowError) {
            return Preview.Unsupported("")
        }
        val single = single(value, row, column)
        if (single is NumberEval) {
            val cell = editor.workbook.getSheetAt(sheet).getRow(row)?.getCell(column)
            val style = cell?.cellStyle
            return Preview.Value(
                if (style == null) Saver.plain(single.numberValue)
                else formatter.formatRawCellContents(single.numberValue, style.dataFormat.toInt() and 0xFFFF, style.dataFormatString ?: "General"),
            )
        }
        return Preview.Value(text(single))
    }

    private fun single(value: ValueEval, row: Int, column: Int): ValueEval = when (value) {
        is AreaEval -> value.getRelativeValue(0, 0)
        is RefEval -> value.getInnerValueEval(value.firstSheetIndex)
        else -> value
    }.let { if (it is RefEval || it is AreaEval) single(it, row, column) else it }

    private fun text(value: ValueEval): String = when (value) {
        is StringEval -> value.stringValue
        is NumberEval -> Saver.plain(value.numberValue)
        is BoolEval -> if (value.booleanValue) "TRUE" else "FALSE"
        is ErrorEval -> value.errorString
        is BlankEval -> ""
        else -> try {
            OperandResolver.coerceValueToString(value)
        } catch (_: RuntimeException) {
            ""
        }
    }

    // ----- styles -----

    /** The style of a cell as the toolbar shows it. zh-CN: 工具栏显示的单元格样式. */
    class StyleState(
        val bold: Boolean,
        val italic: Boolean,
        val underline: Boolean,
        val wrap: Boolean,
        val align: String,
        val valign: String,
        val numFmt: String,
    )

    fun styleState(sheet: Int, row: Int, column: Int): StyleState {
        val workbook = editor.workbook
        val style = workbook.getSheetAt(sheet).getRow(row)?.getCell(column)?.cellStyle ?: workbook.getCellStyleAt(0)
        val font = workbook.getFontAt(style.fontIndex)
        return StyleState(
            bold = font.bold,
            italic = font.italic,
            underline = font.underline != Font.U_NONE,
            wrap = style.wrapText,
            align = StyleSpec.ALIGNS.entries.firstOrNull { it.value == style.alignment }?.key ?: "general",
            valign = StyleSpec.VALIGNS.entries.firstOrNull { it.value == style.verticalAlignment }?.key ?: "bottom",
            numFmt = style.dataFormatString ?: "General",
        )
    }

    /** The text the cell editor starts with. zh-CN: 单元格编辑器的初始文本. */
    fun editText(sheet: Int, row: Int, column: Int): String =
        CellInput.editText(editor.workbook.getSheetAt(sheet).getRow(row)?.getCell(column), editor.poi.date1904)

    /** The number format and whether it is a date format, for [CellInput.parse]. zh-CN: 单元格的数字格式及其是否为日期格式, 供 [CellInput.parse] 使用. */
    fun formatOf(sheet: Int, row: Int, column: Int): Pair<String?, Boolean> {
        val style = editor.workbook.getSheetAt(sheet).getRow(row)?.getCell(column)?.cellStyle ?: return null to false
        return style.dataFormatString to editor.styles.isDateStyle(style)
    }

    /** Parses [text] typed into a cell. zh-CN: 解析输入单元格的 [text]. */
    fun input(sheet: Int, row: Int, column: Int, text: String): CellInput {
        val (format, dated) = formatOf(sheet, row, column)
        return CellInput.parse(text, csv, format, dated, editor.poi.date1904)
    }

    /** The workbook has macros (xlsm). zh-CN: 工作簿含宏 (xlsm). */
    val macros: Boolean get() = (editor.workbook as? XSSFWorkbook)?.isMacroEnabled == true

    companion object {

        private const val FORMAT_XLS = "xls"

        private const val SHEET_SHIFT = 34

        private const val ROW_SHIFT = 14

        private const val ROW_MASK = (1L shl 20) - 1

        private const val COLUMN_MASK = (1L shl 14) - 1

        private fun key(sheet: Int, row: Int, column: Int): Long = (sheet.toLong() shl SHEET_SHIFT) or (row.toLong() shl ROW_SHIFT) or column.toLong()

    }

}
