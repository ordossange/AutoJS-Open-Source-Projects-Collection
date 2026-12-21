package org.apache.poi.ooxml

/**
 * Detaches and reattaches a relation of an OOXML part while keeping its id, for copying a sheet without the parts
 * `XSSFWorkbook.cloneSheet` would share between the source and the copy (comments, VML, tables, pivot tables). It lives
 * in the package of [POIXMLDocumentPart] because `removeRelation` is protected (Java protected includes the package).
 * zh-CN: 在保持关系 id 的前提下拆下并装回 OOXML 部件的关系, 用于复制工作表时避开 `XSSFWorkbook.cloneSheet` 会让源表与副本共用的部件
 * (批注, VML, 表格, 数据透视表). 放在 [POIXMLDocumentPart] 所在的包中, 因为 `removeRelation` 是 protected (Java 的 protected 包含包内访问).
 */
internal object PartRelations {

    /** A relation taken off a part. zh-CN: 从部件上拆下的一条关系. */
    class Detached(val id: String, val relation: POIXMLRelation, val child: POIXMLDocumentPart)

    /**
     * Removes the relations of [parent] whose part satisfies [take], leaving the parts themselves in the package.
     * zh-CN: 删除 [parent] 上部件满足 [take] 的关系, 部件本身留在包中.
     */
    fun detach(parent: POIXMLDocumentPart, take: (POIXMLDocumentPart) -> Boolean, relationOf: (String) -> POIXMLRelation?): List<Detached> {
        val detached = parent.relationParts.mapNotNull { part ->
            val child = part.getDocumentPart<POIXMLDocumentPart>()
            if (!take(child)) return@mapNotNull null
            val relation = relationOf(part.relationship.relationshipType) ?: return@mapNotNull null
            Detached(part.relationship.id, relation, child)
        }
        detached.forEach { parent.removeRelation(it.child, false) }
        return detached
    }

    /** Puts [detached] back on [parent] with their former ids. zh-CN: 以原 id 把 [detached] 装回 [parent]. */
    fun attach(parent: POIXMLDocumentPart, detached: List<Detached>) {
        detached.forEach { parent.addRelation(it.id, it.relation, it.child) }
    }

    /**
     * Removes the relation of [parent] to [child] (a chart of a drawing, roadmap P8.2), leaving the part in the package
     * for the caller to prune. Answers false when there is no such relation.
     * zh-CN: 删除 [parent] 到 [child] 的关系 (绘图中的图表, 路线图 P8.2), 部件留在包中由调用方清理. 没有这条关系时返回 false.
     */
    fun remove(parent: POIXMLDocumentPart, child: POIXMLDocumentPart): Boolean = parent.removeRelation(child, false)

}
