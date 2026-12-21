package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import org.apache.poi.ss.util.CellRangeAddress
import org.apache.xmlbeans.QNameSet
import org.apache.xmlbeans.XmlObject
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTConditionalFormatting
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidation
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidations
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtension
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfType
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfvoType
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STConditionalFormattingOperator
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STIconSetType
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STTimePeriod
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.util.Locale
import java.util.UUID
import javax.xml.namespace.QName

/**
 * Conditional formats and data validations kept in the x14 extensions of a worksheet (roadmap Q233 (b), decision D413).
 * Excel 2010 and later save a rule whose formulas read another sheet there (`x14:conditionalFormattings` and
 * `x14:dataValidations` in the worksheet's `extLst`), since the 2007 elements do not allow such references; Excel reads
 * the 2007 elements with them as well and moves them on its next save. An x14 rule has the attributes of its 2007
 * counterpart, its formulas in `xm:f`, its ranges in `xm:sqref` and an inline `x14:dxf` instead of a `dxfId`; a data
 * bar of the 2007 elements has an x14 companion rule (named by `x14:id`) that holds no rule of its own.
 * The rules are read through their 2007 counterparts ([cfRule], [dataValidation]), so they read, check, list and copy
 * like every other rule; they are changed in place (ranges and formula texts), and a copy of one goes back into the
 * extensions of the target workbook ([moveFormatting], [moveValidation]).
 * zh-CN: 保存在工作表 x14 扩展中的条件格式与数据有效性 (路线图 Q233 (b), 决策 D413). Excel 2010 及以后的版本把公式读取别的工作表的规则存在这里
 * (工作表 `extLst` 中的 `x14:conditionalFormattings` 与 `x14:dataValidations`), 因为 2007 的元素不允许这类引用; Excel 也能读取 2007 元素中的这类
 * 规则, 并在下次保存时移进扩展. x14 规则的属性与 2007 的对应规则相同, 公式在 `xm:f` 中, 区域在 `xm:sqref` 中, 样式是内联的 `x14:dxf` 而不是 `dxfId`;
 * 2007 元素中的数据条另有一条 x14 配套规则 (以 `x14:id` 对应), 它本身不是一条规则. 这些规则经其 2007 对应形式读取 ([cfRule], [dataValidation]),
 * 因此与其他规则一样读取, 校验, 列出与复制; 修改在原处进行 (区域与公式文本), 复制的规则写回目标工作簿的扩展 ([moveFormatting], [moveValidation]).
 */
internal object X14Rules {

    const val X14 = "http://schemas.microsoft.com/office/spreadsheetml/2009/9/main"
    const val XM = "http://schemas.microsoft.com/office/excel/2006/main"

    /** The worksheet extension of x14 conditional formats. zh-CN: x14 条件格式的工作表扩展. */
    const val FORMATTINGS_URI = "{78C0D931-6437-407d-A8EE-F0AAD7539E65}"

    /** The worksheet extension of x14 data validations. zh-CN: x14 数据有效性的工作表扩展. */
    const val VALIDATIONS_URI = "{CCE6A557-97BC-4b89-ADB6-D9C93CAAB3DF}"

    /** The extension of a 2007 rule naming its x14 companion. zh-CN: 2007 规则中指明其 x14 配套规则的扩展. */
    private const val RULE_ID_URI = "{B025F937-C7B1-47D3-B67F-A62EFF666E3E}"

    private val CONDITIONAL_FORMATTINGS = QName(X14, "conditionalFormattings", "x14")
    private val CONDITIONAL_FORMATTING = QName(X14, "conditionalFormatting", "x14")
    private val CF_RULE = QName(X14, "cfRule", "x14")
    private val DXF = QName(X14, "dxf", "x14")
    private val COLOR_SCALE = QName(X14, "colorScale", "x14")
    private val DATA_BAR = QName(X14, "dataBar", "x14")
    private val ICON_SET = QName(X14, "iconSet", "x14")
    private val CFVO = QName(X14, "cfvo", "x14")
    private val COLOR = QName(X14, "color", "x14")
    private val FILL_COLOR = QName(X14, "fillColor", "x14")
    private val DATA_VALIDATIONS = QName(X14, "dataValidations", "x14")
    private val DATA_VALIDATION = QName(X14, "dataValidation", "x14")
    private val FORMULA1 = QName(X14, "formula1", "x14")
    private val FORMULA2 = QName(X14, "formula2", "x14")
    private val ID = QName(X14, "id", "x14")
    private val F = QName(XM, "f", "xm")
    private val SQREF = QName(XM, "sqref", "xm")

    /** Attributes of a 2007 `cfRule` that an x14 rule shares. zh-CN: x14 规则与 2007 `cfRule` 共有的属性. */
    private val RULE_ATTRIBUTES = listOf("type", "priority", "stopIfTrue", "aboveAverage", "percent", "bottom", "operator", "text", "timePeriod", "rank", "stdDev", "equalAverage")

    /** One x14 element with its `xm:sqref`: a conditional formatting or a validation. zh-CN: 带 `xm:sqref` 的一个 x14 元素: 条件格式或有效性. */
    sealed class Entry(val element: XmlObject) {

        /** The range texts of `xm:sqref`. zh-CN: `xm:sqref` 中的区域文本. */
        val sqref: List<String> get() = element.selectChildren(SQREF).firstOrNull()?.let(::text)?.split(' ')?.filter { it.isNotBlank() }.orEmpty()

        /** The ranges of `xm:sqref` POI can parse. zh-CN: `xm:sqref` 中 POI 能解析的区域. */
        val addresses: List<CellRangeAddress> get() = sqref.mapNotNull { runCatching { CellRangeAddress.valueOf(it) }.getOrNull() }

        fun setSqref(ranges: List<String>) {
            val node = element.selectChildren(SQREF).firstOrNull()
            val value = ranges.joinToString(" ")
            if (node != null) setText(node, value) else element.newCursor().use { c -> c.toEndToken(); c.insertElementWithText(SQREF, value) }
        }

        /** Takes the element out of the worksheet. zh-CN: 把元素从工作表中取下. */
        fun remove() {
            element.newCursor().use { it.removeXml() }
        }
    }

    /** An `x14:conditionalFormatting`. zh-CN: 一个 `x14:conditionalFormatting`. */
    class Formatting(element: XmlObject) : Entry(element) {
        val rules: List<XmlObject> get() = element.selectChildren(CF_RULE).toList()
    }

    /** An `x14:dataValidation`. zh-CN: 一个 `x14:dataValidation`. */
    class Validation(element: XmlObject) : Entry(element) {

        /** The texts of `formula1` and `formula2`, null where absent. zh-CN: `formula1` 与 `formula2` 的文本, 没有时为 null. */
        val formulas: List<String?> get() = listOf(formula(FORMULA1), formula(FORMULA2))

        fun setFormula(index: Int, value: String) {
            val holder = element.selectChildren(if (index == 0) FORMULA1 else FORMULA2).firstOrNull() ?: return
            holder.selectChildren(F).firstOrNull()?.let { setText(it, value) }
        }

        private fun formula(name: QName): String? = element.selectChildren(name).firstOrNull()?.selectChildren(F)?.firstOrNull()?.let(::text)
    }

    // ---------------------------------------------------------------- reading

    /** The x14 conditional formattings of [worksheet] in file order. zh-CN: [worksheet] 的 x14 条件格式, 按文件顺序. */
    fun formattings(worksheet: CTWorksheet): List<Formatting> =
        containers(worksheet, FORMATTINGS_URI, CONDITIONAL_FORMATTINGS).flatMap { it.selectChildren(CONDITIONAL_FORMATTING).map(::Formatting) }

    /** The x14 data validations of [worksheet] in file order. zh-CN: [worksheet] 的 x14 数据有效性, 按文件顺序. */
    fun validations(worksheet: CTWorksheet): List<Validation> =
        containers(worksheet, VALIDATIONS_URI, DATA_VALIDATIONS).flatMap { it.selectChildren(DATA_VALIDATION).map(::Validation) }

    /** Whether [worksheet] holds any x14 rule. zh-CN: [worksheet] 是否含任何 x14 规则. */
    fun any(worksheet: CTWorksheet): Boolean = formattings(worksheet).isNotEmpty() || validations(worksheet).isNotEmpty()

    /** The ids of the x14 rules that are companions of 2007 rules (data bars). zh-CN: 作为 2007 规则配套规则的 x14 规则 id (数据条). */
    fun companions(worksheet: CTWorksheet): Set<String> {
        val ids = HashSet<String>()
        for (formatting in worksheet.conditionalFormattingArray) {
            for (rule in formatting.cfRuleArray) {
                if (!rule.isSetExtLst) continue
                for (ext in rule.extLst.extArray) {
                    if (ext.uri != RULE_ID_URI) continue
                    ext.selectChildren(ID).forEach { ids += text(it).trim() }
                }
            }
        }
        return ids
    }

    /** The `id` of an x14 rule, null when it has none. zh-CN: x14 规则的 `id`, 没有时为 null. */
    fun id(rule: XmlObject): String? = attribute(rule, "id")?.trim()

    /** Whether [rule] is the x14 companion of a 2007 rule. zh-CN: [rule] 是否为某条 2007 规则的 x14 配套规则. */
    fun isCompanion(rule: XmlObject, companions: Set<String>): Boolean = id(rule)?.let { it in companions } == true

    /** The priority of an x14 rule, null without one (a companion). zh-CN: x14 规则的优先级, 没有时为 null (配套规则). */
    fun priority(rule: XmlObject): Int? = attribute(rule, "priority")?.trim()?.toIntOrNull()

    fun setPriority(rule: XmlObject, value: Int) = setAttribute(rule, "priority", value.toString())

    /** The formula texts (`xm:f`) of an x14 rule. zh-CN: x14 规则的公式文本 (`xm:f`). */
    fun formulas(rule: XmlObject): List<String> = rule.selectChildren(F).map(::text)

    fun setFormula(rule: XmlObject, index: Int, value: String) {
        rule.selectChildren(F).getOrNull(index)?.let { setText(it, value) }
    }

    /**
     * Every formula text (`xm:f`) of [entry] in document order with a writer for it: the formulas of its rules and the
     * thresholds of their color scales, data bars and icon sets, or the two formulas of a validation (roadmap Q236 (b),
     * decision D433).
     * zh-CN: [entry] 中按文档顺序的每段公式文本 (`xm:f`) 及其写入函数: 其规则的公式与色阶, 数据条, 图标集的阈值, 或有效性的两个公式 (路线图
     * Q236 (b), 决策 D433).
     */
    fun formulaTexts(entry: Entry): List<Pair<String, (String) -> Unit>> {
        val out = ArrayList<Pair<String, (String) -> Unit>>()
        fun walk(node: XmlObject) {
            for (child in node.selectChildren(QNameSet.ALL)) {
                val name = child.newCursor().use { it.name }
                if (name == F) out += text(child) to { value: String -> setText(child, value) } else walk(child)
            }
        }
        walk(entry.element)
        return out
    }

    /**
     * The 2007 counterpart of an x14 `cfRule`, detached and without a style: the shared attributes, the formulas, and a
     * color scale, data bar or icon set whose thresholds and colors the 2007 elements can hold (a custom icon set or an
     * icon set of x14 only is left out, so the rule reads as an unknown one).
     * zh-CN: x14 `cfRule` 的 2007 对应形式, 不附着于文档, 不带样式: 共有的属性, 公式, 以及 2007 元素能容纳其阈值与颜色的色阶, 数据条或图标集
     * (自定义图标集或 x14 独有的图标集不转换, 因而该规则读作未知规则).
     */
    fun cfRule(rule: XmlObject): CTCfRule {
        val ct = CTConditionalFormatting.Factory.newInstance().addNewCfRule()
        attribute(rule, "type")?.let { STCfType.Enum.forString(it) }?.let { ct.type = it }
        attribute(rule, "priority")?.toIntOrNull()?.let { ct.priority = it }
        bool(rule, "stopIfTrue")?.let { ct.stopIfTrue = it }
        attribute(rule, "operator")?.let { STConditionalFormattingOperator.Enum.forString(it) }?.let { ct.operator = it }
        attribute(rule, "rank")?.toLongOrNull()?.let { ct.rank = it }
        bool(rule, "bottom")?.let { ct.bottom = it }
        bool(rule, "percent")?.let { ct.percent = it }
        bool(rule, "aboveAverage")?.let { ct.aboveAverage = it }
        bool(rule, "equalAverage")?.let { ct.equalAverage = it }
        attribute(rule, "stdDev")?.toIntOrNull()?.let { ct.stdDev = it }
        attribute(rule, "text")?.let { ct.text = it }
        attribute(rule, "timePeriod")?.let { STTimePeriod.Enum.forString(it) }?.let { ct.timePeriod = it }
        formulas(rule).forEach(ct::addFormula)
        rule.selectChildren(COLOR_SCALE).firstOrNull()?.let { scale ->
            val out = ct.addNewColorScale()
            scale.selectChildren(CFVO).forEach { cfvo(it, out.addNewCfvo()) }
            scale.selectChildren(COLOR).forEach { color(it, out.addNewColor()) }
        }
        rule.selectChildren(DATA_BAR).firstOrNull()?.let { bar ->
            val out = ct.addNewDataBar()
            attribute(bar, "minLength")?.toLongOrNull()?.let { out.minLength = it }
            attribute(bar, "maxLength")?.toLongOrNull()?.let { out.maxLength = it }
            bool(bar, "showValue")?.let { out.showValue = it }
            bar.selectChildren(CFVO).forEach { cfvo(it, out.addNewCfvo()) }
            bar.selectChildren(FILL_COLOR).firstOrNull()?.let { color(it, out.addNewColor()) }
        }
        rule.selectChildren(ICON_SET).firstOrNull()?.let { icons ->
            val set = attribute(icons, "iconSet")?.let { STIconSetType.Enum.forString(it) }
            if (bool(icons, "custom") != true && (set != null || attribute(icons, "iconSet") == null)) {
                val out = ct.addNewIconSet()
                set?.let { out.iconSet = it }
                bool(icons, "showValue")?.let { out.showValue = it }
                bool(icons, "percent")?.let { out.percent = it }
                bool(icons, "reverse")?.let { out.reverse = it }
                icons.selectChildren(CFVO).forEach { cfvo(it, out.addNewCfvo()) }
            }
        }
        return ct
    }

    /** The inline style of an x14 `cfRule`, null without one. zh-CN: x14 `cfRule` 的内联样式, 没有时为 null. */
    fun dxf(rule: XmlObject): CTDxf? {
        val dxf = rule.selectChildren(DXF).firstOrNull() ?: return null
        return try {
            CTDxf.Factory.parse(dxf.xmlText())
        } catch (e: Exception) {
            null
        }
    }

    /** The 2007 counterpart of an x14 `dataValidation`, detached. zh-CN: x14 `dataValidation` 的 2007 对应形式, 不附着于文档. */
    fun dataValidation(validation: Validation): CTDataValidation {
        val ct = CTDataValidations.Factory.newInstance().addNewDataValidation()
        copyAttributes(validation.element, ct, emptySet())
        val (first, second) = validation.formulas
        first?.let { ct.formula1 = it }
        second?.let { ct.formula2 = it }
        ct.setSqref(validation.sqref)
        return ct
    }

    private fun cfvo(from: XmlObject, to: CTCfvo) {
        attribute(from, "type")?.let { STCfvoType.Enum.forString(it) }?.let { to.type = it }
        bool(from, "gte")?.let { to.gte = it }
        from.selectChildren(F).firstOrNull()?.let { to.`val` = text(it) }
    }

    private fun color(from: XmlObject, to: CTColor) {
        bool(from, "auto")?.let { to.auto = it }
        attribute(from, "indexed")?.toLongOrNull()?.let { to.indexed = it }
        attribute(from, "rgb")?.let { hex -> runCatching { to.rgb = hex.chunked(2).map { it.toInt(16).toByte() }.toByteArray() } }
        attribute(from, "theme")?.toLongOrNull()?.let { to.theme = it }
        attribute(from, "tint")?.toDoubleOrNull()?.let { to.tint = it }
    }

    // ---------------------------------------------------------------- changing

    /**
     * Drops the emptied x14 containers of [worksheet] (and its `extLst` when nothing is left) and recounts the
     * validations; call it after taking elements out.
     * zh-CN: 删除 [worksheet] 中已清空的 x14 容器 (什么都不剩时连同 `extLst`), 并重新统计有效性条数; 在取下元素之后调用.
     */
    fun tidy(worksheet: CTWorksheet) {
        if (!worksheet.isSetExtLst) return
        val list = worksheet.extLst
        for (i in list.sizeOfExtArray() - 1 downTo 0) {
            val ext = list.getExtArray(i)
            val (holder, item) = when (ext.uri) {
                FORMATTINGS_URI -> CONDITIONAL_FORMATTINGS to CONDITIONAL_FORMATTING
                VALIDATIONS_URI -> DATA_VALIDATIONS to DATA_VALIDATION
                else -> continue
            }
            val containers = ext.selectChildren(holder)
            val items = containers.sumOf { it.selectChildren(item).size }
            if (items == 0) {
                list.removeExt(i)
                continue
            }
            if (ext.uri == VALIDATIONS_URI) containers.forEach { setAttribute(it, "count", it.selectChildren(item).size.toString()) }
        }
        if (list.sizeOfExtArray() == 0) worksheet.unsetExtLst()
    }

    /**
     * Moves the conditional formatting just added at [index] of [worksheet] into the x14 extension (a copy of a rule
     * that came from there): its rules become x14 rules with their styles inline. Only rules of the styled types are
     * moved; the 2007 element stays for any other.
     * zh-CN: 把刚加在 [worksheet] 第 [index] 个位置的条件格式移进 x14 扩展 (复制来自扩展的规则时): 其规则变为 x14 规则, 样式内联. 只移动带样式
     * 类型的规则; 其他类型保留 2007 元素.
     */
    fun moveFormatting(workbook: XSSFWorkbook, worksheet: CTWorksheet, index: Int) {
        val formatting = worksheet.getConditionalFormattingArray(index)
        val rules = formatting.cfRuleArray
        if (rules.isEmpty() || rules.any { it.type?.toString() !in ConditionalFormats.STYLED }) return
        val container = container(worksheet, FORMATTINGS_URI, CONDITIONAL_FORMATTINGS)
        container.newCursor().use { c ->
            c.toEndToken()
            c.beginElement(CONDITIONAL_FORMATTING)
            c.insertNamespace("xm", XM)
            for (rule in rules) {
                c.beginElement(CF_RULE)
                rule.newCursor().use { src ->
                    if (src.toFirstAttribute()) {
                        do {
                            val name = src.name
                            if (name.namespaceURI.isEmpty() && name.localPart in RULE_ATTRIBUTES) c.insertAttributeWithValue(name, src.textValue)
                        } while (src.toNextAttribute())
                    }
                }
                c.insertAttributeWithValue("id", "{" + UUID.randomUUID().toString().uppercase(Locale.ROOT) + "}")
                for (text in rule.formulaArray) c.insertElementWithText(F, text)
                if (rule.isSetDxfId) {
                    val styles = workbook.stylesSource
                    val id = rule.dxfId.toInt()
                    if (id in 0 until styles._getDXfsSize()) {
                        c.beginElement(DXF)
                        styles.getDxfAt(id).newCursor().use { it.copyXmlContents(c) }
                        c.toEndToken()
                        c.toNextToken()
                    }
                }
                c.toEndToken()
                c.toNextToken()
            }
            c.insertElementWithText(SQREF, formatting.sqref.orEmpty().joinToString(" ") { it.toString() })
        }
        worksheet.removeConditionalFormatting(index)
    }

    /**
     * Moves the validation just added at [index] of [worksheet]'s `dataValidations` into the x14 extension.
     * zh-CN: 把刚加在 [worksheet] 的 `dataValidations` 第 [index] 个位置的有效性移进 x14 扩展.
     */
    fun moveValidation(worksheet: CTWorksheet, index: Int) {
        val validations = worksheet.dataValidations
        val dv = validations.getDataValidationArray(index)
        val container = container(worksheet, VALIDATIONS_URI, DATA_VALIDATIONS)
        container.newCursor().use { c ->
            c.toEndToken()
            c.beginElement(DATA_VALIDATION)
            dv.newCursor().use { src ->
                if (src.toFirstAttribute()) {
                    do {
                        val name = src.name
                        if (name.namespaceURI.isEmpty() && name.localPart != "sqref") c.insertAttributeWithValue(name, src.textValue)
                    } while (src.toNextAttribute())
                }
            }
            for ((holder, text) in listOf(FORMULA1 to dv.formula1.takeIf { dv.isSetFormula1 }, FORMULA2 to dv.formula2.takeIf { dv.isSetFormula2 })) {
                text ?: continue
                c.beginElement(holder)
                c.insertElementWithText(F, text)
                c.toEndToken()
                c.toNextToken()
            }
            c.insertElementWithText(SQREF, dv.sqref.orEmpty().joinToString(" ") { it.toString() })
        }
        validations.removeDataValidation(index)
        if (validations.sizeOfDataValidationArray() == 0) worksheet.unsetDataValidations() else validations.count = validations.sizeOfDataValidationArray().toLong()
        tidy(worksheet)
    }

    /** The holders ([holder] elements) in the extensions [uri] of [worksheet]. zh-CN: [worksheet] 的 [uri] 扩展中的容器 ([holder] 元素). */
    private fun containers(worksheet: CTWorksheet, uri: String, holder: QName): List<XmlObject> {
        if (!worksheet.isSetExtLst) return emptyList()
        return worksheet.extLst.extArray.filter { it.uri == uri }.flatMap { it.selectChildren(holder).toList() }
    }

    /** The first holder of [uri], created (with its extension, the formats before the validations) when missing. */
    private fun container(worksheet: CTWorksheet, uri: String, holder: QName): XmlObject {
        containers(worksheet, uri, holder).firstOrNull()?.let { return it }
        val list = if (worksheet.isSetExtLst) worksheet.extLst else worksheet.addNewExtLst()
        // Excel writes the extension of the formats before that of the validations. zh-CN: Excel 把条件格式的扩展写在有效性的扩展之前.
        val before = if (uri == FORMATTINGS_URI) list.extArray.indexOfFirst { it.uri == VALIDATIONS_URI } else -1
        val ext: CTExtension = if (before >= 0) list.insertNewExt(before) else list.addNewExt()
        ext.uri = uri
        ext.newCursor().use { c ->
            c.toNextToken()
            c.insertNamespace("x14", X14)
            c.toParent()
            c.toEndToken()
            c.beginElement(holder)
            if (holder == DATA_VALIDATIONS) {
                c.insertAttributeWithValue("count", "0")
                c.insertNamespace("xm", XM)
            }
        }
        return ext.selectChildren(holder).first()
    }

    // ---------------------------------------------------------------- XML helpers

    private fun text(node: XmlObject): String = node.newCursor().use { it.textValue }

    private fun setText(node: XmlObject, value: String) = node.newCursor().use { it.textValue = value }

    private fun attribute(node: XmlObject, name: String): String? = node.newCursor().use { it.getAttributeText(QName(name)) }

    private fun setAttribute(node: XmlObject, name: String, value: String) {
        node.newCursor().use { it.setAttributeText(QName(name), value) }
    }

    private fun bool(node: XmlObject, name: String): Boolean? = when (attribute(node, name)?.trim()) {
        "1", "true" -> true
        "0", "false" -> false
        else -> null
    }

    /** Copies the attributes without a namespace of [from] to the element [to], leaving out [skip]. */
    private fun copyAttributes(from: XmlObject, to: XmlObject, skip: Set<String>) {
        from.newCursor().use { src ->
            if (!src.toFirstAttribute()) return
            to.newCursor().use { dst ->
                dst.toNextToken()
                do {
                    val name = src.name
                    if (name.namespaceURI.isEmpty() && name.localPart !in skip) dst.insertAttributeWithValue(name, src.textValue)
                } while (src.toNextAttribute())
            }
        }
    }

}
