/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import kotlinx.coroutines.launch

import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.DateFormat
import java.util.Date
import java.util.Locale

@Composable internal fun SessionDialog(sessions: List<Conversation>, vm: AgentViewModel,
                                      dismiss: () -> Unit, open: (Conversation) -> Unit) {
    var search by remember { mutableStateOf("") }
    var rename by remember { mutableStateOf<Conversation?>(null) }
    var remove by remember { mutableStateOf<Conversation?>(null) }
    var title by remember { mutableStateOf("") }
    AlertDialog(onDismissRequest = dismiss, title = { Text("历史对话") }, text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Field(search, { search = it }, "搜索对话标题")
            val filtered = sessions.filter { it.title.contains(search, true) }
            if (filtered.isEmpty()) Hint("没有匹配的本地会话")
            LazyColumn(Modifier.heightIn(max = 360.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                items(filtered, key = { it.id }) { c ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { open(c) }, modifier = Modifier.weight(1f), enabled = !vm.busy) {
                            Column(Modifier.fillMaxWidth()) {
                                Text(c.title, maxLines = 2, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold)
                                Hint((vm.profiles.find { it.id == c.profileId }?.name ?: "已移除配置") + " · " +
                                    DateFormat.getDateInstance().format(Date(c.updated)))
                            }
                        }
                        IconButton(onClick = { title = c.title; rename = c }) { Icon(Icons.Outlined.Edit, "重命名") }
                        IconButton(onClick = { remove = c }) { Icon(Icons.Outlined.DeleteOutline, "删除") }
                    }
                    HorizontalDivider(color = Line)
                }
            }
        }
    }, confirmButton = { TextButton(onClick = dismiss) { Text("关闭") } })
    rename?.let { c ->
        AlertDialog(onDismissRequest = { rename = null }, title = { Text("重命名对话") },
            text = { Field(title, { title = it.take(80) }, "对话名称") },
            confirmButton = { Button(onClick = { vm.renameConversation(c.id, title); rename = null }, enabled = title.isNotBlank()) { Text("保存") } },
            dismissButton = { TextButton(onClick = { rename = null }) { Text("取消") } })
    }
    remove?.let { c -> Confirm("删除本地对话？", "将永久删除“${c.title}”及其聊天文字，不影响第三方 API 的保留记录。", { remove = null }, "删除") {
        vm.deleteConversation(c.id); remove = null
    } }
}

@Composable internal fun WorkbenchScreen(vm: AgentViewModel, onPlan: (AgentPlan) -> Unit, addToChat: (String) -> Unit) {
    var section by remember { mutableStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 17.dp).horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("智能任务", "本地资料", "图像工作室").forEachIndexed { i, label ->
                FilterChip(selected = section == i, onClick = { section = i }, label = { Text(label) })
            }
        }
        Box(Modifier.weight(1f)) {
            when (section) {
                0 -> TaskScreen(vm, onPlan)
                1 -> LibraryScreen(vm, addToChat)
                2 -> ImageStudio(vm)
            }
        }
    }
}

@Composable private fun LibraryScreen(vm: AgentViewModel, addToChat: (String) -> Unit) {
    val entries by vm.libraryEntries.collectAsState(initial = emptyList())
    var filter by remember { mutableStateOf("all") }
    var search by remember { mutableStateOf("") }
    var editor by remember { mutableStateOf<LibraryEntry?>(null) }
    var removing by remember { mutableStateOf<LibraryEntry?>(null) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(17.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Heading("本地资料库", "保存常用指令与个人笔记；由你选择是否加入对话。")
        Block {
            Text("常用提示词", fontWeight = FontWeight.Bold)
            WorkspaceTools.presets.forEach { (title, text) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(title, fontWeight = FontWeight.Medium)
                        Hint(text.take(82))
                    }
                    TextButton(onClick = { addToChat(text) }) { Text("使用") }
                    IconButton(onClick = {
                        editor = LibraryEntry(kind = "prompt", title = title, content = text)
                    }) { Icon(Icons.Outlined.BookmarkAdd, "保存为可编辑提示词") }
                }
                HorizontalDivider(color = Line)
            }
        }
        Block {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("我的资料", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                FilledTonalIconButton(onClick = { editor = LibraryEntry(kind = "note", title = "", content = "") }) { Icon(Icons.Outlined.Add, "新建资料") }
            }
            Field(search, { search = it }, "搜索标题、内容")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("all" to "全部", "prompt" to "提示词", "note" to "笔记").forEach { (id, text) ->
                    FilterChip(filter == id, { filter = id }, label = { Text(text) })
                }
            }
            val shown = entries.filter { (filter == "all" || filter == it.kind) &&
                (it.title.contains(search, true) || it.content.contains(search, true)) }
            if (shown.isEmpty()) Hint("暂无匹配的本地资料")
            shown.forEach { e ->
                HorizontalDivider(color = Line)
                Text(e.title, fontWeight = FontWeight.SemiBold)
                Hint(if (e.kind == "prompt") "提示词" else "笔记")
                SelectionContainer { Text(e.content.take(300) + if (e.content.length > 300) "…" else "", fontSize = 14.sp) }
                Row {
                    TextButton(onClick = { addToChat(if (e.kind == "note") "参考以下我有权提供的笔记：\n" + e.content else e.content) }) { Text("加入草稿") }
                    TextButton(onClick = { editor = e }) { Text("编辑") }
                    TextButton(onClick = { removing = e }) { Text("删除") }
                }
            }
        }
        Hint("资料由 Room 本地存储，未额外加密；不自动搜索、注入或上传。仅主动加入草稿并确认发送后进入模型请求。")
    }
    editor?.let { entry -> LibraryEditor(entry, { editor = null }) { e ->
        vm.saveLibraryEntry(e); editor = null
    } }
    removing?.let { e -> Confirm("删除资料", "删除“${e.title}”的本地副本，此操作不可撤销。", { removing = null }, "删除") {
        vm.deleteLibraryEntry(e.id); removing = null
    } }
}

@Composable private fun LibraryEditor(entry: LibraryEntry, dismiss: () -> Unit, save: (LibraryEntry) -> Unit) {
    var title by remember { mutableStateOf(entry.title) }
    var content by remember { mutableStateOf(entry.content) }
    var kind by remember { mutableStateOf(entry.kind) }
    AlertDialog(onDismissRequest = dismiss, title = { Text("编辑本地资料") }, text = {
        Column(Modifier.heightIn(max = 460.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(kind == "note", { kind = "note" }, label = { Text("笔记") })
                FilterChip(kind == "prompt", { kind = "prompt" }, label = { Text("提示词") })
            }
            Field(title, { title = it.take(80) }, "标题")
            Field(content, { content = it.take(12000) }, "正文", 5)
            Hint("${content.length} / 12,000 字符")
        }
    }, confirmButton = {
        Button(onClick = { save(entry.copy(title = title, kind = kind, content = content)) }, enabled = title.isNotBlank() && content.isNotBlank()) { Text("保存") }
    }, dismissButton = { TextButton(onClick = dismiss) { Text("取消") } })
}

@Composable private fun ImageStudio(vm: AgentViewModel) {
    val profile = vm.activeProfile
    var model by remember(profile?.id) { mutableStateOf("") }
    var prompt by remember { mutableStateOf("") }
    var size by remember { mutableStateOf("1024x1024") }
    var confirm by remember { mutableStateOf(false) }
    var editSource by remember { mutableStateOf<PhotoAttachment?>(null) }
    var loading by remember { mutableStateOf(false) }
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    val editPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) scope.launch {
            loading = true
            try { editSource = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { ImageTools.prepare(context, uri) } }
            catch (e: kotlinx.coroutines.CancellationException) { throw e }
            catch (_: Exception) { vm.report("无法读取编辑原图") }
            finally { loading = false }
        }
    }
    val picture = vm.generatedPicture
    val export = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("image/png")) { uri -> uri?.let(vm::savePicture) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(17.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Heading("图像工作室", "用户自配图像模型；从文字到本地作品。")
        Block {
            Text(if (editSource == null) "文字生成图片" else "编辑选定图片", fontWeight = FontWeight.Bold)
            OutlinedButton(onClick = { editPicker.launch("image/*") }, enabled = !vm.busy && !loading) {
                Text(if (loading) "读取中…" else "选择编辑原图")
            }
            editSource?.let { image ->
                Hint("已选择 ${image.width} × ${image.height} 图片")
                TextButton(onClick = { editSource = null }, enabled = !vm.busy) { Text("移除原图") }
            }
            Hint("生成使用 /images/generations；编辑使用 /images/edits。仅支持实际提供对应接口的模型服务。")
            Field(model, { model = it.take(150) }, "图像模型 ID", enabled = !vm.busy)
            Field(prompt, { prompt = it.take(4000) }, "描述你想生成的图片", 5, enabled = !vm.busy)
            Text("画幅")
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                listOf("1024x1024" to "方形", "1536x1024" to "横图", "1024x1536" to "竖图").forEach { (value, label) ->
                    FilterChip(size == value, { size = value }, label = { Text(label) }, enabled = !vm.busy)
                }
            }
            Button(onClick = { confirm = true }, enabled = profile != null && model.isNotBlank() && prompt.isNotBlank() && !vm.busy && !loading,
                modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Outlined.AutoAwesome, null); Spacer(Modifier.width(8.dp)); Text(if (editSource == null) "生成一张图片" else "提交图片编辑")
            }
            if (profile == null) Hint("请先在设置添加模型服务配置。")
            Hint("模型、尺寸及返回格式因服务商而异；仅接受内联 b64_json 图片，不自动访问外链。图像费用不纳入文字 Token 估算。")
        }
        picture?.let {
            Block {
                Text("本次生成结果", fontWeight = FontWeight.SemiBold, color = Mint)
                val bitmap = remember(it) { BitmapFactory.decodeByteArray(it.png, 0, it.png.size,
                    BitmapFactory.Options().apply { inSampleSize = if (maxOf(it.width, it.height) > 1200) 2 else 1 })?.asImageBitmap() }
                if (bitmap != null) Image(bitmap, "生成的图片", Modifier.fillMaxWidth().heightIn(max = 440.dp), contentScale = ContentScale.Fit)
                Hint("${it.width} × ${it.height} · PNG · ${it.png.size/1024} KB")
                Button(onClick = { export.launch("OpenMobile-image.png") }, enabled = !vm.mediaBusy, modifier = Modifier.fillMaxWidth()) { Text("保存到所选位置") }
                TextButton(onClick = vm::clearPicture, enabled = !vm.busy && !vm.mediaBusy) { Text("清除内存图片") }
            }
        }
        Hint("可在对话页选择手机里的图片做理解、OCR 提示或解释。图像生成与理解是两种不同的 API 能力，不保证每个模型或账户都支持。")
    }
    if (confirm && profile != null) Confirm("生成图片", "向 ${profile.base} 发送图像提示词。\n模型：$model\n尺寸：$size\n可能产生独立图像费用。若已选择编辑原图，将上传该图片。不提交其他相册或聊天历史。",
        { confirm = false }, "生成") { confirm = false; val image = editSource; if (image == null) vm.generatePicture(model, prompt, size) else vm.editPicture(model, prompt, size, image) }
}

private fun usd(value: Double): String = String.format(Locale.US, "$%.4f", value)

@Composable internal fun UsageDashboard(vm: AgentViewModel) {
    val records by vm.usageRecords.collectAsState(initial = emptyList())
    var clear by remember { mutableStateOf(false) }
    val today = records.filter { it.created >= WorkspaceTools.startOfToday() }
    val month = records.filter { it.created >= WorkspaceTools.startOfMonth() }
    val active = vm.activeProfile
    val activeToday = today.filter { it.profileId == active?.id }
    val estimate = today.mapNotNull { it.estimatedUsd }.sum()
    val activeEstimated = activeToday.mapNotNull { it.estimatedUsd }.sum()
    Block {
        Text("用量与预算", fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(Modifier.weight(1f)) {
                Hint("今日已知估算")
                Text(if (today.any { it.estimatedUsd != null }) usd(estimate) else "—", color = Mint, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Hint("${today.size} 次完成请求")
            }
            Column(Modifier.weight(1f)) {
                Hint("本月已知估算")
                Text(if (month.any { it.estimatedUsd != null }) usd(month.mapNotNull { it.estimatedUsd }.sum()) else "—", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Hint("${month.sumOf { it.input.toLong() + it.output }} Tokens")
            }
        }
        active?.dailyBudget?.let { budget ->
            Text("当前配置：今日预算 ${usd(budget)}")
            LinearProgressIndicator(progress = (activeEstimated / budget).toFloat().coerceIn(0f, 1f), modifier = Modifier.fillMaxWidth())
            Hint("预算仅比较已知估算；达到配置额度后阻止新的模型请求。不能限制实际账单。")
        }
        Hint("最近 1,000 条完成请求的本地统计；${records.count { it.estimatedUsd == null }} 条缺少可估价信息。输入/输出单价由你手动配置，不包含缓存折扣、图像、取消或失败产生的费用。")
        records.take(8).forEach { r ->
            HorizontalDivider(color = Line)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(r.kind + " · " + r.model, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Hint(if (r.reported) "${r.input} → ${r.output} Tokens" else "用量未返回")
                }
                Text(r.estimatedUsd?.let(::usd) ?: "未知", color = Mint)
            }
        }
        TextButton(onClick = { clear = true }, enabled = !vm.busy) { Text("清空本地用量记录") }
    }
    if (clear) Confirm("清空用量记录", "清空本地统计也会重置本地预算计数；不会改变第三方实际账单。", { clear = false }, "清空") {
        clear = false; vm.clearUsage()
    }
}
