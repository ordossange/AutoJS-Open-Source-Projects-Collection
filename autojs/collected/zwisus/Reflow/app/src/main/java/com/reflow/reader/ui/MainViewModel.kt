package com.reflow.reader.ui

import android.app.Application
import android.os.SystemClock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.reflow.reader.data.AppPreferences
import com.reflow.reader.data.RuleMode
import com.reflow.reader.data.RuleScheme
import com.reflow.reader.domain.TextTransformer
import com.reflow.reader.domain.TransformResult
import java.util.UUID
import kotlin.math.abs
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class MessageAction {
    UNDO,
    EDIT_RULE,
}

sealed interface UiEvent {
    data class Message(
        val text: String,
        val action: MessageAction? = null,
    ) : UiEvent
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = AppPreferences(application)
    private val initialRules = prefs.loadRules()
    private val initialRuleId = prefs.loadCurrentRuleId()

    var text by mutableStateOf(prefs.loadDraft())
        private set

    var rules by mutableStateOf(initialRules)
        private set

    var currentRuleId by mutableStateOf(
        initialRuleId?.takeIf { id -> initialRules.any { it.id == id } } ?: initialRules.first().id
    )
        private set

    var transforming by mutableStateOf(false)
        private set

    var canUndo by mutableStateOf(false)
        private set

    var canRedo by mutableStateOf(false)
        private set

    var floatyEnabled by mutableStateOf(prefs.isFloatyEnabled())
        private set

    private val undoStack = ArrayDeque<String>()
    private val redoStack = ArrayDeque<String>()
    private var lastTypingRecordAt = 0L
    private var lastRecordWasTyping = false
    private var draftSaveJob: Job? = null

    private val _events = MutableSharedFlow<UiEvent>(extraBufferCapacity = 16)
    val events = _events.asSharedFlow()

    val currentRule: RuleScheme
        get() = rules.firstOrNull { it.id == currentRuleId } ?: rules.first()

    init {
        prefs.saveCurrentRuleId(currentRuleId)
    }

    fun onTextChanged(newText: String) {
        if (newText == text) return
        val oldText = text
        val now = SystemClock.elapsedRealtime()
        val bigJump = abs(newText.length - oldText.length) > 24
        if (!lastRecordWasTyping || now - lastTypingRecordAt > 800L || bigJump) {
            pushUndo(oldText)
            redoStack.clear()
            refreshHistoryFlags()
            lastTypingRecordAt = now
        }
        lastRecordWasTyping = true
        text = newText
        scheduleDraftSave(newText)
    }

    fun undo() {
        val previous = undoStack.removeLastOrNull() ?: return
        pushRedo(text)
        lastRecordWasTyping = false
        text = previous
        refreshHistoryFlags()
        scheduleDraftSave(previous)
        emit("已撤销")
    }

    fun redo() {
        val next = redoStack.removeLastOrNull() ?: return
        pushUndo(text)
        lastRecordWasTyping = false
        text = next
        refreshHistoryFlags()
        scheduleDraftSave(next)
        emit("已重做")
    }

    fun clearText() {
        if (text.isEmpty()) {
            emit("文本已经是空的")
            return
        }
        commitOperation("")
        emit("已清空文本", MessageAction.UNDO)
    }

    fun onClipboardText(clipText: String?) {
        if (clipText.isNullOrEmpty()) {
            emit("剪贴板为空")
            return
        }
        if (clipText == text) {
            emit("剪贴板内容与当前文本相同")
            return
        }
        commitOperation(clipText)
        emit("已粘贴并替换当前文本", MessageAction.UNDO)
    }

    fun notifyCopied() {
        emit("已复制到剪贴板")
    }

    fun importSharedText(sharedText: String) {
        if (sharedText.isBlank()) {
            emit("分享的文本为空")
            return
        }
        if (sharedText == text) {
            emit("分享的文本已经在编辑框中")
            return
        }
        commitOperation(sharedText)
        emit("已导入分享的文本", MessageAction.UNDO)
    }

    fun emitMessage(message: String, action: MessageAction? = null) {
        emit(message, action)
    }

    fun applyCurrentRule() {
        if (transforming) return
        val input = text
        if (input.isBlank()) {
            emit("请先输入或粘贴要处理的文本")
            return
        }
        val rule = currentRule
        if (rule.pattern.isEmpty()) {
            emit("当前规则还没有查找内容", MessageAction.EDIT_RULE)
            return
        }

        transforming = true
        viewModelScope.launch {
            val result = try {
                withContext(Dispatchers.Default) {
                    TextTransformer.transform(input, rule.pattern, rule.replacement, rule.mode)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                TransformResult.Failure("规则执行失败：${e.message ?: "未知错误"}")
            } finally {
                transforming = false
            }

            if (text != input) {
                emit("文本在处理期间发生变化，请重新执行本次规则")
                return@launch
            }
            when (result) {
                is TransformResult.Success -> {
                    if (result.text == input) {
                        emit("已应用「${rule.name}」，文本没有变化")
                        return@launch
                    }
                    pushUndo(input)
                    redoStack.clear()
                    refreshHistoryFlags()
                    lastRecordWasTyping = false
                    text = result.text
                    scheduleDraftSave(result.text)
                    val delta = input.length - result.text.length
                    val summary = when {
                        result.text.isBlank() -> "规则已执行，结果为空文本"
                        delta > 0 -> "已应用「${rule.name}」· 减少 $delta 字"
                        delta < 0 -> "已应用「${rule.name}」· 增加 ${-delta} 字"
                        else -> "已应用「${rule.name}」"
                    }
                    emit(summary, MessageAction.UNDO)
                }

                is TransformResult.Failure -> {
                    emit("规则执行失败：${result.message}", MessageAction.EDIT_RULE)
                }
            }
        }
    }

    fun selectRule(id: String) {
        val rule = rules.firstOrNull { it.id == id } ?: return
        if (rule.id != currentRuleId) {
            currentRuleId = rule.id
            prefs.saveCurrentRuleId(rule.id)
            emit("已切换到「${rule.name}」")
        }
    }

    /**
     * Creates or updates a rule. Returns a validation message for the editor, or
     * null when the rule was saved.
     */
    fun saveRule(
        ruleId: String?,
        name: String,
        pattern: String,
        replacement: String,
        mode: RuleMode,
    ): String? {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return "给这条规则起个名字"
        if (rules.any { it.id != ruleId && it.name.equals(cleanName, ignoreCase = true) }) {
            return "已有同名规则，请换一个名字"
        }
        val patternError = TextTransformer.validate(pattern, mode)
        if (patternError != null) return patternError

        if (ruleId == null) {
            val newRule = RuleScheme(
                id = UUID.randomUUID().toString(),
                name = cleanName,
                pattern = pattern,
                replacement = replacement,
                mode = mode,
            )
            rules = rules + newRule
            currentRuleId = newRule.id
        } else {
            val existing = rules.firstOrNull { it.id == ruleId } ?: return "这条规则已经不存在"
            val updated = existing.copy(
                name = cleanName,
                pattern = pattern,
                replacement = replacement,
                mode = mode,
            )
            rules = rules.map { if (it.id == ruleId) updated else it }
        }
        prefs.saveRules(rules)
        prefs.saveCurrentRuleId(currentRuleId)
        emit(if (ruleId == null) "已新建并切换到「$cleanName」" else "已保存规则「$cleanName」")
        return null
    }

    fun deleteRule(id: String): Boolean {
        if (rules.size <= 1) {
            emit("至少保留一条规则")
            return false
        }
        val index = rules.indexOfFirst { it.id == id }
        if (index < 0) return false
        val removed = rules[index]
        val updated = rules.filterNot { it.id == id }
        rules = updated
        if (currentRuleId == id) {
            currentRuleId = updated[index.coerceAtMost(updated.lastIndex)].id
            prefs.saveCurrentRuleId(currentRuleId)
        }
        prefs.saveRules(updated)
        emit("已删除规则「${removed.name}」")
        return true
    }

    fun updateFloatyEnabled(enabled: Boolean) {
        floatyEnabled = enabled
        prefs.setFloatyEnabled(enabled)
    }

    private fun commitOperation(newText: String) {
        pushUndo(text)
        redoStack.clear()
        refreshHistoryFlags()
        lastRecordWasTyping = false
        text = newText
        scheduleDraftSave(newText)
    }

    private fun pushUndo(value: String) {
        if (undoStack.size >= HISTORY_LIMIT) undoStack.removeFirst()
        undoStack.addLast(value)
    }

    private fun pushRedo(value: String) {
        if (redoStack.size >= HISTORY_LIMIT) redoStack.removeFirst()
        redoStack.addLast(value)
    }

    private fun refreshHistoryFlags() {
        canUndo = undoStack.isNotEmpty()
        canRedo = redoStack.isNotEmpty()
    }

    private fun scheduleDraftSave(value: String) {
        draftSaveJob?.cancel()
        draftSaveJob = viewModelScope.launch {
            delay(250L)
            prefs.saveDraft(value)
        }
    }

    private fun emit(message: String, action: MessageAction? = null) {
        _events.tryEmit(UiEvent.Message(message, action))
    }

    override fun onCleared() {
        draftSaveJob?.cancel()
        prefs.saveDraft(text)
        super.onCleared()
    }

    private companion object {
        const val HISTORY_LIMIT = 60
    }
}
