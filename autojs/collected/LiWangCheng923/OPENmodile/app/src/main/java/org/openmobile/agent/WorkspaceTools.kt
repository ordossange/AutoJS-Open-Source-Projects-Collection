/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import java.util.Calendar

/** Reconstructed local workspace helpers absent from the supplied incremental source archive. */
internal object WorkspaceTools {
    val presets = listOf(
        "总结文本" to "请用清晰的要点总结以下内容，并保留重要事实。",
        "翻译" to "请准确翻译以下文字，保留原意和语气。",
        "整理计划" to "请把以下目标拆解成简明可执行的任务清单。",
        "检查文字" to "请检查以下文本的语法、逻辑和表达，给出改进建议。",
        "回复草稿" to "请根据我提供的聊天上下文起草自然简短的回复，不虚构未知信息。"
    )
    fun title(text: String): String = text.trim().replace(Regex("\\s+")," ").take(40).ifBlank { "新对话" }
    fun startOfToday(): Long = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY,0);set(Calendar.MINUTE,0);set(Calendar.SECOND,0);set(Calendar.MILLISECOND,0)
    }.timeInMillis
    fun startOfMonth(): Long = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_MONTH,1)
        set(Calendar.HOUR_OF_DAY,0);set(Calendar.MINUTE,0);set(Calendar.SECOND,0);set(Calendar.MILLISECOND,0)
    }.timeInMillis
    fun estimate(input: Int,output: Int,inputRate: Double?,outputRate: Double?): Double? {
        if(input < 0 || output < 0 || input.toLong()+output == 0L) return null
        if(inputRate == null || outputRate == null || !inputRate.isFinite() || !outputRate.isFinite() ||
            inputRate < 0 || outputRate < 0) return null
        return ((input.toDouble()*inputRate+output.toDouble()*outputRate)/1_000_000.0).takeIf { it.isFinite() }
    }
    fun exportMarkdown(conversation: Conversation,messages: List<Message>): String = buildString {
        append("# ").append(conversation.title.replace('\n',' ').replace('\r',' ')).append("\n\n")
        for(message in messages) {
            append("## ").append(when(message.role) { "user"->"用户";"assistant"->"助手";"system"->"系统";else->message.role })
            append("\n\n").append(message.text).append("\n\n")
        }
    }
}
