package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import org.apache.xmlbeans.XmlCursor
import org.apache.xmlbeans.XmlObject
import javax.xml.namespace.QName

/**
 * A read-only element tree copied out of an XMLBeans object through a cursor (roadmap D265: typed getters need schema
 * types the lite jar may lack, and the DOM route fails on Android). Attributes are keyed by local name; those of the
 * relationships namespace as `r:<name>`.
 * zh-CN: 经游标从 XMLBeans 对象复制出的只读元素树 (路线图 D265: 类型化 getter 需要 lite jar 可能没有的 schema 类型, DOM 做法在 Android 上不行).
 * 属性以本地名为键; 关系命名空间的属性为 `r:<名称>`.
 */
internal class XNode(
    val ns: String,
    val name: String,
    val attrs: Map<String, String>,
    val children: List<XNode>,
    /** The text of an element without element children, else "". zh-CN: 没有子元素时的文本, 否则为 "". */
    val text: String,
) {

    fun attr(key: String): String? = attrs[key]

    fun child(name: String): XNode? = children.firstOrNull { it.name == name }

    fun all(name: String): List<XNode> = children.filter { it.name == name }

    /** The `val` attribute of child [name]. zh-CN: 子元素 [name] 的 `val` 属性. */
    fun value(name: String): String? = child(name)?.attr("val")

    /** The first descendant named [name], depth first. zh-CN: 深度优先的第一个名为 [name] 的后代. */
    fun find(name: String): XNode? {
        for (c in children) {
            if (c.name == name) return c
            c.find(name)?.let { return it }
        }
        return null
    }

    companion object {

        const val R_NS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships"

        /**
         * The tree of [obj]. A parsed part and a new fragment both put the cursor on a STARTDOC token, which becomes a
         * nameless root whose children are the top-level elements.
         * zh-CN: [obj] 的元素树. 解析出的部件与新建的片段, 游标都落在 STARTDOC 记号上, 它成为无名的根, 子元素即顶层元素.
         */
        fun of(obj: XmlObject): XNode {
            val cursor = obj.newCursor()
            try {
                return node(cursor)
            } finally {
                cursor.close()
            }
        }

        /** The node at [cursor] (a START or STARTDOC token); the cursor stays there. zh-CN: [cursor] 处 (START 或 STARTDOC 记号) 的节点; 游标留在原处. */
        fun node(cursor: XmlCursor): XNode {
            val qname = cursor.name ?: QName("", "")
            val attrs = LinkedHashMap<String, String>()
            if (cursor.toFirstAttribute()) {
                do {
                    val a = cursor.name
                    attrs[if (a.namespaceURI == R_NS) "r:${a.localPart}" else a.localPart] = cursor.textValue
                } while (cursor.toNextAttribute())
                cursor.toParent()
            }
            val children = ArrayList<XNode>()
            if (cursor.toFirstChild()) {
                do {
                    children += node(cursor)
                } while (cursor.toNextSibling())
                cursor.toParent()
            }
            return XNode(qname.namespaceURI, qname.localPart, attrs, children, if (children.isEmpty()) cursor.textValue else "")
        }

    }

}
