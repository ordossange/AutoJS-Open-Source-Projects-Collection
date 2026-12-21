package org.apache.poi.xssf.usermodel

import org.apache.poi.openxml4j.opc.TargetMode

/**
 * Binds the hyperlinks of a sheet that point outside the workbook to relationships of the sheet part. A link made in
 * memory has none: POI adds a new relationship each time it writes the sheet, after `XSSFWorkbook.cloneSheet` has
 * copied the relationships of the source, so the copy refers to a relationship it lacks. A bound link keeps its
 * relationship on every write. It lives in the package of [XSSFHyperlink] because the constructor taking a relationship
 * is protected (Java protected includes the package).
 * zh-CN: 把工作表中指向工作簿外部的超链接绑定到工作表部件的关系上. 内存中生成的链接没有关系: POI 每次写出工作表时都新增一条关系, 而这发生在
 * `XSSFWorkbook.cloneSheet` 复制源表的关系之后, 于是副本引用了它没有的关系. 绑定后的链接在每次写出时沿用其关系. 放在 [XSSFHyperlink]
 * 所在的包中, 因为接受关系的构造函数是 protected (Java 的 protected 包含包内访问).
 */
internal object HyperlinkRelations {

    fun bind(sheet: XSSFSheet) {
        val links = sheet.hyperlinkList.toList()
        if (links.none { it.needsRelationToo() }) return
        val part = sheet.packagePart
        val bound = links.map { link ->
            if (!link.needsRelationToo()) return@map link
            val ct = link.ctHyperlink
            val address = link.address
            // A relationship that gives back the same address is kept. zh-CN: 能还原出相同地址的关系保留使用.
            val kept = ct.id?.let { part.getRelationship(it) }?.takeIf { relation ->
                relation.targetMode == TargetMode.EXTERNAL && relation.targetURI.toString() + (ct.location?.let { "#$it" } ?: "") == address
            }
            val relation = kept ?: run {
                if (ct.isSetLocation) ct.unsetLocation()
                part.addExternalRelationship(address, XSSFRelation.SHEET_HYPERLINKS.relation).also { ct.id = it.id }
            }
            XSSFHyperlink(ct, relation)
        }
        links.forEach { sheet.removeHyperlink(it) }
        bound.forEach { sheet.addHyperlink(it) }
    }

}
