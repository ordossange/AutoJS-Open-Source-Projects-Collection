package com.reflow.reader.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.reflow.reader.R
import com.reflow.reader.data.RuleMode
import com.reflow.reader.data.RuleScheme
import com.reflow.reader.domain.TextTransformer

@Composable
fun RuleEditorDialog(
    rule: RuleScheme?,
    onDismiss: () -> Unit,
    onSave: (
        ruleId: String?,
        name: String,
        pattern: String,
        replacement: String,
        mode: RuleMode,
    ) -> String?,
) {
    var name by remember(rule?.id) { mutableStateOf(rule?.name.orEmpty()) }
    var pattern by remember(rule?.id) { mutableStateOf(rule?.pattern.orEmpty()) }
    var replacement by remember(rule?.id) { mutableStateOf(rule?.replacement.orEmpty()) }
    var mode by remember(rule?.id) { mutableStateOf(rule?.mode ?: RuleMode.REGEX) }
    var nameError by remember(rule?.id) { mutableStateOf<String?>(null) }
    var patternError by remember(rule?.id) { mutableStateOf<String?>(null) }
    var generalError by remember(rule?.id) { mutableStateOf<String?>(null) }

    fun attemptSave() {
        generalError = null
        nameError = null
        patternError = null
        val cleanName = name.trim()
        if (cleanName.isEmpty()) {
            nameError = "给这条规则起个名字"
            return
        }
        val localPatternError = TextTransformer.validate(pattern, mode)
        if (localPatternError != null) {
            patternError = localPatternError
            return
        }
        val error = onSave(rule?.id, name, pattern, replacement, mode)
        if (error == null) {
            onDismiss()
        } else if (error.contains("同名") || error.contains("名字")) {
            nameError = error
        } else if (error.contains("正则") || error.contains("查找") || error.contains("填写")) {
            patternError = error
        } else {
            generalError = error
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            ReflowBackdrop()
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding(),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxSize(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp, end = 14.dp, top = 6.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = onDismiss) {
                            Icon(
                                painter = painterResource(R.drawable.ic_close),
                                contentDescription = "关闭",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(23.dp),
                            )
                        }
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 2.dp),
                        ) {
                            Text(
                                text = if (rule == null) "新建规则" else "编辑规则",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                            )
                            Text(
                                text = "所有匹配与替换都在本机完成",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Button(
                            onClick = ::attemptSave,
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 15.dp, vertical = 8.dp),
                            elevation = ButtonDefaults.buttonElevation(0.dp),
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_check),
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.size(4.dp))
                            Text(
                                text = if (rule == null) "创建" else "保存",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                            .padding(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 28.dp),
                    ) {
                        if (generalError != null) {
                            Text(
                                text = generalError.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(bottom = 8.dp),
                            )
                        }

                        OutlinedTextField(
                            value = name,
                            onValueChange = {
                                name = it
                                nameError = null
                                generalError = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("方案名称") },
                            placeholder = {
                                Text(
                                    text = "例如：清理聊天记录里的时间戳",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                                )
                            },
                            singleLine = true,
                            isError = nameError != null,
                            supportingText = nameError?.let { message ->
                                { Text(message, color = MaterialTheme.colorScheme.error) }
                            },
                            shape = RoundedCornerShape(18.dp),
                            colors = reflowFieldColors(),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
                        )

                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = "匹配方式",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 3.dp, bottom = 7.dp),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            ModeOption(
                                title = "正则模式",
                                description = "表达式、捕获组与修饰符",
                                icon = R.drawable.ic_sparkle,
                                selected = mode == RuleMode.REGEX,
                                onClick = {
                                    mode = RuleMode.REGEX
                                    patternError = null
                                    generalError = null
                                },
                                modifier = Modifier.weight(1f),
                            )
                            ModeOption(
                                title = "普通模式",
                                description = "逐行精确查找与替换",
                                icon = R.drawable.ic_edit,
                                selected = mode == RuleMode.PLAIN,
                                onClick = {
                                    mode = RuleMode.PLAIN
                                    patternError = null
                                    generalError = null
                                },
                                modifier = Modifier.weight(1f),
                            )
                        }

                        Spacer(Modifier.height(16.dp))
                        val codeStyle = TextStyle(
                            fontFamily = FontFamily.Monospace,
                            fontSize = 14.sp,
                            lineHeight = 22.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        val patternHelper = if (mode == RuleMode.REGEX) {
                            "默认全局、忽略大小写并跨行匹配；支持 \$1、\$& 等引用，也可粘贴 /表达式/flags。"
                        } else {
                            "每行一条，按行号一一替换；替换行不够时沿用最后一行，留空则删除。"
                        }
                        val replacementHelper = if (mode == RuleMode.REGEX) {
                            "支持 \$1、\$&、\$\$；\\n 与 \\t 会转换为换行和制表符。"
                        } else {
                            "留空代表删除；同样支持 \\n 与 \\t 转义。"
                        }

                        OutlinedTextField(
                            value = pattern,
                            onValueChange = {
                                pattern = it
                                patternError = null
                                generalError = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text(if (mode == RuleMode.REGEX) "查找正则" else "查找内容 · 每行一条") },
                            placeholder = {
                                Text(
                                    text = if (mode == RuleMode.REGEX) {
                                        "例如：第(\\d+)章"
                                    } else {
                                        "例如：\n旧词语A\n需要删除的废话"
                                    },
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.58f),
                                    style = codeStyle,
                                )
                            },
                            textStyle = codeStyle,
                            minLines = 4,
                            maxLines = 8,
                            isError = patternError != null,
                            supportingText = {
                                Text(
                                    text = patternError ?: patternHelper,
                                    color = if (patternError != null) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.labelSmall,
                                )
                            },
                            trailingIcon = if (pattern.isNotEmpty()) {
                                {
                                    TextButton(
                                        onClick = {
                                            pattern = ""
                                            patternError = null
                                        },
                                        contentPadding = PaddingValues(horizontal = 6.dp),
                                    ) {
                                        Text(
                                            text = "清空",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                }
                            } else {
                                null
                            },
                            shape = RoundedCornerShape(18.dp),
                            colors = reflowFieldColors(),
                        )

                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = replacement,
                            onValueChange = {
                                replacement = it
                                generalError = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("替换为") },
                            placeholder = {
                                Text(
                                    text = if (mode == RuleMode.REGEX) "例如：\\n【 第 \$1 节 】" else "留空即删除匹配内容",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.58f),
                                    style = codeStyle,
                                )
                            },
                            textStyle = codeStyle,
                            minLines = 4,
                            maxLines = 8,
                            supportingText = {
                                Text(
                                    text = replacementHelper,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.labelSmall,
                                )
                            },
                            trailingIcon = if (replacement.isNotEmpty()) {
                                {
                                    TextButton(
                                        onClick = {
                                            replacement = ""
                                            generalError = null
                                        },
                                        contentPadding = PaddingValues(horizontal = 6.dp),
                                    ) {
                                        Text(
                                            text = "清空",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                }
                            } else {
                                null
                            },
                            shape = RoundedCornerShape(18.dp),
                            colors = reflowFieldColors(),
                        )

                        Spacer(Modifier.height(14.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "关于引用写法",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "正则模式沿用原版的 JavaScript 替换记号：\$1 到 \$99 是捕获组，\$& 是整个匹配，\$\$ 是字面量 \$。普通模式逐行处理，一行查找对应一行替换。",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 4.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModeOption(
    title: String,
    description: String,
    icon: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = if (selected) colors.primaryContainer.copy(alpha = 0.75f) else colors.surface,
        border = BorderStroke(
            width = if (selected) 1.3.dp else 1.dp,
            color = if (selected) colors.primary.copy(alpha = 0.62f) else colors.outlineVariant.copy(alpha = 0.7f),
        ),
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = if (selected) colors.primary else colors.onSurfaceVariant,
                    modifier = Modifier.size(19.dp),
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (selected) colors.onPrimaryContainer else colors.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Text(
                text = description,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) colors.onPrimaryContainer.copy(alpha = 0.8f) else colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 5.dp),
            )
        }
    }
}

@Composable
private fun reflowFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = MaterialTheme.colorScheme.onSurface,
    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
    focusedContainerColor = MaterialTheme.colorScheme.surface,
    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.95f),
    focusedLabelColor = MaterialTheme.colorScheme.primary,
    unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
    cursorColor = MaterialTheme.colorScheme.primary,
    errorBorderColor = MaterialTheme.colorScheme.error,
    errorLabelColor = MaterialTheme.colorScheme.error,
    errorCursorColor = MaterialTheme.colorScheme.error,
    errorSupportingTextColor = MaterialTheme.colorScheme.error,
    focusedSupportingTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
    unfocusedSupportingTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
)
