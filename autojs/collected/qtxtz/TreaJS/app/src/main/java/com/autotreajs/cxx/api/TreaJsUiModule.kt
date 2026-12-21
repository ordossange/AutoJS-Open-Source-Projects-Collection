package com.autotreajs.cxx.api

import android.content.Context
import android.graphics.Color
import android.os.Handler
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.autotreajs.cxx.floaty.FloatyWindow

/**
 * TreaJsUiModule - UI界面构建API
 * 对应AutoX的 ui 对象 - 支持XML+JS混合界面
 */
class TreaJsUiModule(
    private val context: Context,
    private val handler: Handler
) {
    private var rootLayout: LinearLayout? = null
    private var mainWindow: FloatyWindow? = null

    fun inflate(xmlLayout: String, parent: ViewGroup? = null): View {
        // 简化XML解析，支持常见布局
        rootLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
        }
        parseXml(xmlLayout, rootLayout!!)
        return rootLayout!!
    }

    private fun parseXml(xml: String, parent: ViewGroup) {
        try {
            val factory = android.util.Xml.newPullParser()
            factory.setInput(java.io.StringReader(xml.trim()))
            parseXmlRecursive(factory, parent)
        } catch (e: Exception) {
            // XML 解析失败时回退到简单行解析
            parseXmlFallback(xml, parent)
        }
    }

    private fun parseXmlRecursive(
        parser: org.xmlpull.v1.XmlPullParser,
        parent: ViewGroup
    ) {
        val ctx = this.context
        var eventType = parser.eventType
        while (eventType != org.xmlpull.v1.XmlPullParser.END_DOCUMENT) {
            if (eventType == org.xmlpull.v1.XmlPullParser.START_TAG) {
                val tagName = parser.name.lowercase()
                val view: View? = when (tagName) {
                    "vertical", "horizontal" -> {
                        val orientation = if (tagName == "vertical")
                            LinearLayout.VERTICAL else LinearLayout.HORIZONTAL
                        LinearLayout(ctx).apply {
                            this.orientation = orientation
                            setPadding(4, 4, 4, 4)
                            parseXmlRecursive(parser, this)
                        }
                    }
                    "frame" -> {
                        FrameLayout(ctx).apply {
                            parseXmlRecursive(parser, this)
                        }
                    }
                    "button" -> Button(ctx).apply {
                        text = parser.getAttributeValue(null, "text") ?: ""
                        parser.getAttributeValue(null, "id")?.let { tag = it }
                    }
                    "text" -> {
                        val textAttr = parser.getAttributeValue(null, "text") ?: ""
                        val size = parser.getAttributeValue(null, "textSize")?.toFloatOrNull() ?: 14f
                        val colorAttr = parser.getAttributeValue(null, "textColor")
                        val idAttr = parser.getAttributeValue(null, "id")
                        TextView(ctx).apply {
                            text = textAttr
                            textSize = size
                            if (idAttr != null) tag = idAttr
                            if (colorAttr != null) {
                                try { setTextColor(Color.parseColor(colorAttr)) } catch (_: Exception) {}
                            }
                        }
                    }
                    "input" -> EditText(ctx).apply {
                        hint = parser.getAttributeValue(null, "hint") ?: ""
                        val inputType = parser.getAttributeValue(null, "inputType")
                        val idAttr = parser.getAttributeValue(null, "id")
                        if (idAttr != null) tag = idAttr
                        when (inputType) {
                            "number" -> this.inputType = android.text.InputType.TYPE_CLASS_NUMBER
                            "password" -> this.inputType = android.text.InputType.TYPE_CLASS_TEXT or
                                    android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
                        }
                    }
                    "img", "image" -> ImageView(ctx).apply {
                        val src = parser.getAttributeValue(null, "src")
                        val w = parser.getAttributeValue(null, "w")?.toIntOrNull()
                        val h = parser.getAttributeValue(null, "h")?.toIntOrNull()
                        if (w != null && h != null) {
                            layoutParams = ViewGroup.LayoutParams(w, h)
                        }
                        if (src != null) {
                            try {
                                setImageDrawable(android.graphics.drawable.Drawable.createFromPath(src))
                            } catch (_: Exception) {}
                        }
                    }
                    "checkbox" -> CheckBox(ctx).apply {
                        text = parser.getAttributeValue(null, "text") ?: ""
                        isChecked = parser.getAttributeValue(null, "checked") == "true"
                    }
                    "switch" -> Switch(ctx).apply {
                        text = parser.getAttributeValue(null, "text") ?: ""
                        isChecked = parser.getAttributeValue(null, "checked") == "true"
                    }
                    "progress", "progressbar" -> ProgressBar(ctx)
                    else -> null
                }
                if (view != null) {
                    parent.addView(view)
                }
            }
            eventType = parser.next()
        }
    }

    /**
     * 回退行解析器 - 当 XML 格式不符合标准时使用
     */
    private fun parseXmlFallback(xml: String, parent: ViewGroup) {
        for (line in xml.trim().lines()) {
            val trimmed = line.trim()
            if (trimmed.isEmpty()) continue

            if (trimmed == "<frame>" || trimmed == "</frame>" ||
                trimmed == "<vertical>" || trimmed == "</vertical>" ||
                trimmed == "<horizontal>" || trimmed == "</horizontal>") continue

            when {
                trimmed.startsWith("<button") -> {
                    val text = extractAttr(trimmed, "text")
                    val id = extractAttr(trimmed, "id")
                    val btn = Button(context).apply {
                        this.text = text
                        if (id.isNotEmpty()) tag = id
                    }
                    parent.addView(btn)
                }
                trimmed.startsWith("<text") -> {
                    val text = extractAttr(trimmed, "text")
                    val size = extractAttr(trimmed, "textSize")
                    val color = extractAttr(trimmed, "textColor")
                    val tv = TextView(context).apply {
                        this.text = text
                        if (size.isNotEmpty()) textSize = size.toFloatOrNull() ?: 14f
                        if (color.isNotEmpty()) {
                            try { setTextColor(Color.parseColor(color)) } catch (_: Exception) {}
                        }
                    }
                    parent.addView(tv)
                }
                trimmed.startsWith("<input") -> {
                    val hint = extractAttr(trimmed, "hint")
                    val type = extractAttr(trimmed, "inputType")
                    val et = EditText(context).apply {
                        this.hint = hint
                        if (type == "number") {
                            inputType = android.text.InputType.TYPE_CLASS_NUMBER
                        } else if (type == "password") {
                            inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
                        }
                    }
                    parent.addView(et)
                }
                trimmed.startsWith("<img") -> {
                    val src = extractAttr(trimmed, "src")
                    val width = extractAttr(trimmed, "w").toIntOrNull()
                    val height = extractAttr(trimmed, "h").toIntOrNull()
                    val iv = ImageView(context).apply {
                        if (width != null && height != null) {
                            layoutParams = ViewGroup.LayoutParams(width, height)
                        }
                        try {
                            setImageDrawable(android.graphics.drawable.Drawable.createFromPath(src))
                        } catch (e: Exception) {}
                    }
                    parent.addView(iv)
                }
                trimmed.startsWith("<checkbox") -> {
                    val text = extractAttr(trimmed, "text")
                    val checked = extractAttr(trimmed, "checked")
                    val cb = CheckBox(context).apply {
                        this.text = text
                        this.isChecked = checked == "true"
                    }
                    parent.addView(cb)
                }
                trimmed.startsWith("<switch") -> {
                    val text = extractAttr(trimmed, "text")
                    val checked = extractAttr(trimmed, "checked")
                    val sw = Switch(context).apply {
                        this.text = text
                        this.isChecked = checked == "true"
                    }
                    parent.addView(sw)
                }
                trimmed.startsWith("<progress") -> {
                    parent.addView(ProgressBar(context))
                }
            }
        }
    }

    private fun extractAttr(xml: String, attr: String): String {
        val pattern = Regex("""$attr\s*=\s*"([^"]*)"""")
        return pattern.find(xml)?.groupValues?.getOrNull(1) ?: ""
    }

    fun show(xmlLayout: String) {
        handler.post {
            mainWindow?.hide()
            mainWindow = object : FloatyWindow(context) {
                override fun onCreateView(): View {
                    return inflate(xmlLayout)
                }

                override fun onWindowCreated() {}
                override fun onWindowDestroyed() {}
            }.also {
                it.isDraggable = true
                it.isResizable = true
                it.show()
            }
        }
    }

    fun close() {
        handler.post {
            mainWindow?.hide()
            mainWindow = null
        }
    }

    /**
     * 启动 UI 模板 Activity (Element Plus / FrozenUI)
     * @param template 模板名: elementplus / frozenui / vue3
     * @param params 传给模板的 JSON 参数 (字符串)
     */
    fun showTemplate(template: String, params: String = "{}") {
        handler.post {
            try {
                val intent = android.content.Intent(context, com.autotreajs.cxx.ui.UiTemplateActivity::class.java).apply {
                    putExtra(com.autotreajs.cxx.ui.UiTemplateActivity.EXTRA_TEMPLATE, template)
                    putExtra(com.autotreajs.cxx.ui.UiTemplateActivity.EXTRA_PARAMS, params)
                    addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            } catch (e: Exception) {
                android.widget.Toast.makeText(
                    context,
                    "启动 UI 模板失败: ${e.message}",
                    android.widget.Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun run(xmlLayout: String) {
        show(xmlLayout)
    }

    fun layout(): String {
        val sb = StringBuilder()
        sb.appendLine("""<frame><vertical>""")
        sb.appendLine("""  <button text="确定" id="confirm"/>""")
        sb.appendLine("""  <text text="请选择操作" textSize="16"/>""")
        sb.appendLine("""  <input hint="输入内容" id="input"/>""")
        sb.appendLine("""</vertical></frame>""")
        return sb.toString()
    }

    fun statusBarColor(color: String) {
        handler.post {
            val activity = context as? android.app.Activity ?: return@post
            try {
                val c = try {
                    Color.parseColor(color)
                } catch (e: Exception) {
                    Color.parseColor("#FF000000")
                }
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
                    activity.window?.apply {
                        addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
                        @Suppress("DEPRECATION")
                        statusBarColor = c
                    }
                }
            } catch (e: Exception) {
                // 非 Activity context 或缺少权限时静默失败
            }
        }
    }

    fun inflate(layoutFile: String): View {
        val content = com.autotreajs.cxx.api.TreaJsFilesModule(context).readFile(layoutFile)
        return inflate(content)
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun layout(xml: String) = this@TreaJsUiModule.inflate(xml)
            fun show(xml: String) = this@TreaJsUiModule.show(xml)
            fun close() = this@TreaJsUiModule.close()
            // 启动 UI 模板: 'elementplus' (桌面) / 'frozenui' (移动) / 'vue3' (通用)
            fun showTemplate(template: String, params: String) =
                this@TreaJsUiModule.showTemplate(template, params)
        }
    }
}
