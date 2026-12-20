/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.app.Application
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.collect
import java.util.concurrent.atomic.AtomicBoolean

class AgentViewModel(app: Application) : AndroidViewModel(app) {
    val settings = LocalSettings(app)
    val vault = KeyVault(app)
    private val dao = LocalDb.get(app).dao()
    private val api = ModelApi()
    private val files = FileTools(app)
    val conversations = dao.conversations()
    val libraryEntries = dao.entries()
    val usageRecords = dao.usageRecords()
    fun messagesFor(id: String) = dao.messages(id)
    var conversationId by mutableStateOf(settings.activeConversation); private set
    var attachment by mutableStateOf<PhotoAttachment?>(null); private set
    var generatedPicture by mutableStateOf<GeneratedPicture?>(null); private set
    var mediaBusy by mutableStateOf(false); private set
    private var mediaJob: Job? = null
    val audit = dao.audit()
    var accepted by mutableStateOf(settings.accepted); private set
    var profiles by mutableStateOf(settings.profiles()); private set
    var activeId by mutableStateOf(settings.active); private set
    val activeProfile get() = profiles.find { it.id == activeId }
    var status by mutableStateOf(""); private set
    var busy by mutableStateOf(false); private set
    private var network: Job? = null
    private val _partial = MutableStateFlow("")
    val partial = _partial.asStateFlow()
    var usage by mutableStateOf(Usage()); private set
    var modelList by mutableStateOf<List<String>>(activeProfile?.availableModels.orEmpty()); private set
    var proposal by mutableStateOf<AgentPlan?>(null); private set

    var folder by mutableStateOf(settings.folder); private set
    var scan by mutableStateOf<ScanResult?>(null); private set
    var results by mutableStateOf<List<FileEntry>>(emptyList()); private set
    var searched by mutableStateOf(false); private set
    var duplicateReport by mutableStateOf<DuplicateReport?>(null); private set
    val storageStats: List<StorageCategory> by derivedStateOf { files.statistics(scan?.files.orEmpty()) }
    var copyPlan by mutableStateOf<List<CopyItem>>(emptyList()); private set
    var fileBusy by mutableStateOf(false); private set
    var preview by mutableStateOf<Pair<FileEntry, String>?>(null); private set
    var progress by mutableStateOf(""); private set
    private var fileJob: Job? = null
    private val stopCopy = AtomicBoolean(false)
    private var copying = false

    init {
        viewModelScope.launch {
            var wasPending = false
            DeviceService.state.collect { state ->
                if (wasPending && !state.pending) {
                    val outcome = when {
                        state.snapshot != null -> "已读取"
                        state.message.startsWith("已提交一次操作") -> "已提交"
                        else -> "结束或拒绝"
                    }
                    dao.audit(Audit(kind = "设备任务结果", status = outcome))
                }
                wasPending = state.pending
            }
        }
    }

    fun accept() { settings.accepted = true; accepted = true }
    fun report(s: String) { status = s }
    fun log(kind: String, result: String) = viewModelScope.launch {
        dao.audit(Audit(kind = kind, status = result))
    }
    private fun setConversation(id: String) {
        conversationId = id; settings.activeConversation = id
    }
    fun select(id: String) {
        if (!busy && !mediaBusy) {
            activeId = id; settings.active = id; modelList = profiles.find { it.id == id }?.availableModels.orEmpty(); proposal = null
            setConversation(""); attachment = null
        }
    }
    fun chooseModel(profileId: String, model: String) {
        if (busy || mediaBusy || model.isBlank()) return
        val p = profiles.find { it.id == profileId } ?: return
        if (activeId != profileId) select(profileId)
        profiles = profiles.map { if (it.id == profileId) it.copy(model = model) else it }
        settings.saveProfiles(profiles)
        modelList = p.availableModels
        report("已切换模型")
    }
    fun newConversation() { if (!busy) {ContextManager.clearConversation(getApplication<Application>());setConversation(""); attachment = null; usage = Usage() } }
    fun openConversation(c: Conversation) {
        if (!busy && !mediaBusy) {
            activeId = c.profileId; settings.active = c.profileId
            modelList = profiles.find { it.id == c.profileId }?.availableModels.orEmpty(); proposal = null
            setConversation(c.id); attachment = null; usage = Usage()
            if (activeProfile == null) report("此对话的模型配置已移除，可查看或导出历史")
        }
    }
    fun renameConversation(id: String, name: String) {
        if (busy || name.isBlank()) return
        viewModelScope.launch { dao.renameConversation(id, name.trim().take(80), System.currentTimeMillis()) }
    }
    fun deleteConversation(id: String) {
        if (busy) return
        viewModelScope.launch {
            dao.deleteConversation(id)
            if (conversationId == id) newConversation()
            report("已删除所选本地对话")
        }
    }
    fun saveLibraryEntry(entry: LibraryEntry) {
        if (entry.title.isBlank() || entry.content.isBlank()) return report("标题及正文不得为空")
        require(entry.kind in setOf("prompt", "note"))
        viewModelScope.launch {
            dao.saveEntry(entry.copy(title = entry.title.trim().take(80), content = entry.content.take(12000),
                updated = System.currentTimeMillis()))
            report("资料已保存在本机")
        }
    }
    fun deleteLibraryEntry(id: String) { viewModelScope.launch { dao.deleteEntry(id); report("已删除本地资料") } }
    private suspend fun guardBudget(p: Profile) {
        p.dailyBudget?.let { limit ->
            val used = dao.estimatedSince(p.id, WorkspaceTools.startOfToday())
            require(used < limit) { "本地估算已达到此配置的今日预算；请在设置中审查额度。此限制不代表服务商账单。" }
        }
    }
    private suspend fun recordUsage(p: Profile, kind: String, u: Usage) {
        val input = u.input.coerceAtLeast(0); val output = u.output.coerceAtLeast(0)
        dao.usage(UsageRecord(profileId = p.id, model = p.model, kind = kind, input = input,
            output = output, reported = input.toLong() + output > 0,
            estimatedUsd = WorkspaceTools.estimate(input, output, p.inputRate, p.outputRate)))
    }
    fun clearUsage() { if (!busy) viewModelScope.launch { dao.clearUsage(); report("已清空本地用量记录；服务商账单不受影响") } }
    fun attachPhoto(uri: Uri) = localMedia("处理图片") {
        attachment = withContext(Dispatchers.IO) { ImageTools.prepare(getApplication<Application>(), uri) }
        report("已添加压缩后的图片；确认发送之前不会上传")
    }
    fun attachCameraPreview(bitmap: android.graphics.Bitmap) = localMedia("处理相机图片") {
        attachment = withContext(Dispatchers.Default) { ImageTools.prepareCameraPreview(bitmap) }
        report("已添加相机单帧图片，发送前请确认")
    }
    fun recognizeAttachment(onText: (String) -> Unit) = localMedia("本地文字识别") {
        val photo = attachment ?: error("请先选择图片")
        val value = withContext(Dispatchers.Default) { LocalOcr.recognize(photo) }
        if (value.isBlank()) report("未识别到文字")
        else { onText(value); report("OCR 文字已加入草稿，尚未上传") }
    }

    fun removeAttachment() { if (!busy && !mediaBusy) attachment = null }
    private fun localMedia(label: String, block: suspend () -> Unit) {
        if (!accepted || mediaBusy) return
        mediaBusy = true
        mediaJob = viewModelScope.launch {
            try { report(label + "…"); block() }
            catch (e: CancellationException) { report("已停止" + label); throw e }
            catch (e: Exception) { report(e.message ?: "本地操作失败") }
            finally { mediaBusy = false; mediaJob = null }
        }
    }
    private suspend fun writeDocument(uri: Uri, bytes: ByteArray) = withContext(Dispatchers.IO) {
        getApplication<Application>().contentResolver.openOutputStream(uri, "w")?.use { stream ->
            var offset = 0
            while (offset < bytes.size) {
                coroutineContext.ensureActive()
                val n = minOf(65536, bytes.size - offset); stream.write(bytes, offset, n); offset += n
            }
        } ?: error("无法写入所选文件")
    }
    fun exportConversation(id: String, uri: Uri) = localMedia("导出对话") {
        val c = dao.conversation(id) ?: error("对话不存在")
        val messages = dao.exportMessages(id)
        writeDocument(uri, WorkspaceTools.exportMarkdown(c, messages).toByteArray(Charsets.UTF_8))
        report("已导出 Markdown 对话到所选位置")
    }
    fun exportInventory(uri: Uri) = localMedia("导出文件清单") {
        val entries = scan?.files ?: error("请先扫描目录")
        writeDocument(uri, files.inventoryCsv(entries).toByteArray(Charsets.UTF_8))
        report("已导出文件清单 CSV")
    }
    fun generatePicture(model: String, prompt: String, size: String) {
        val p = activeProfile ?: return report("请先添加模型配置")
        startNetwork {
            guardBudget(p)
            generatedPicture = null
            generatedPicture = api.generateImage(p, vault.get(p.id), model.trim(), prompt.trim(), size)
            dao.usage(UsageRecord(profileId = p.id, model = model.trim(), kind = "图像生成",
                input = 0, output = 0, reported = false, estimatedUsd = null))
            report("已生成图片；图像费用请在服务商账单核实")
            log("图像生成", "完成")
        }
    }
    fun editPicture(model: String, prompt: String, size: String, photo: PhotoAttachment) {
        val p = activeProfile ?: return report("请先添加模型配置")
        startNetwork {
            guardBudget(p)
            generatedPicture = api.editImage(p, withContext(Dispatchers.IO) { vault.get(p.id) }, model.trim(), prompt.trim(), size, photo)
            dao.usage(UsageRecord(profileId = p.id, model = model.trim(), kind = "图像编辑",
                input = 0, output = 0, reported = false, estimatedUsd = null))
            report("已生成编辑图片；请核实服务商账单")
        }
    }
    fun clearPicture() { if (!busy && !mediaBusy) generatedPicture = null }
    fun savePicture(uri: Uri) = localMedia("保存图片") {
        val image = generatedPicture ?: error("暂无生成图片")
        writeDocument(uri, image.png)
        report("已保存 PNG 到所选位置")
    }
    fun saveProfile(p: Profile, newKey: String, keepKey: Boolean) {
        if (busy || mediaBusy) return report("请先等待当前任务完成")
        runCatching {
            Endpoint.url(p.base, "models")
            require(p.name.isNotBlank()) { "请填写配置名" }
            require(p.maxOutput in 128..32000) { "输出上限应为 128～32000" }
            require(listOf(p.inputRate, p.outputRate).all { it == null || it.isFinite() && it >= 0 }) { "价格必须为有效非负数" }
            require(p.dailyBudget == null || p.dailyBudget.isFinite() && p.dailyBudget > 0 && p.inputRate != null && p.outputRate != null) { "每日预算必须为正数" }
            val old = profiles.find { it.id == p.id }
            if (keepKey && newKey.isBlank() && vault.exists(p.id)) {
                require(old?.base?.trimEnd('/') == p.base.trimEnd('/')) { "修改接口地址后必须重新填写密钥" }
            } else vault.set(p.id, newKey)
            profiles = profiles.filterNot { it.id == p.id } + p
            settings.saveProfiles(profiles)
            if (activeId != p.id) select(p.id) else modelList = p.availableModels
            report("模型配置已保存到本地")
            log("配置模型", "已保存")
        }.onFailure { report(it.message ?: "配置保存失败") }
    }
    fun deleteProfile(id: String) {
        if (busy || mediaBusy) return report("请先等待当前任务完成")
        vault.remove(id); profiles = profiles.filterNot { it.id == id }; settings.saveProfiles(profiles)
        if (activeId == id) select(profiles.firstOrNull()?.id.orEmpty())
        report("已移除配置和凭据；历史消息需另行清空")
    }
    fun fetchModels() {
        val p = activeProfile ?: return report("请先添加模型配置")
        startNetwork {
            modelList = api.models(p, vault.get(p.id))
            profiles = profiles.map { if (it.id == p.id) it.copy(availableModels = modelList) else it }
            settings.saveProfiles(profiles)
            report("接口返回 ${modelList.size} 个模型；列表不代表实际推理权限")
            log("测试模型列表", "成功")
        }
    }
    private fun sendDeviceCommand(text: String, onQueued: () -> Unit) {
        if (!accepted || busy || mediaBusy) return
        if (!DeviceService.state.value.connected) {
            if(ReplyIntent.parse(text)!=null){
                val ctx=getApplication<Application>()
                val journal=ReplyTaskJournal.start(ctx)
                ReplyTaskJournal.step(ctx,journal,ReplyTaskTrace.ROUTE,ReplyTaskTrace.FAIL,"服务连接","OpenMobile 无障碍服务未连接")
                ReplyTaskJournal.finish(ctx,journal,ReplyTaskTrace.FAIL,"OpenMobile 无障碍服务未连接")
            }
            report("任务启动失败：OpenMobile 无障碍服务未连接，请在系统无障碍设置中启用服务")
            return
        }
        startNetwork {
            val profileId = activeId
            val c = dao.conversation(conversationId)?.takeIf { it.profileId == profileId }
                ?: Conversation(profileId = profileId, title = WorkspaceTools.title(text)).also {
                    dao.createConversation(it); setConversation(it.id)
                }
            dao.message(Message(role = "user", text = text, profileId = profileId, conversationId = c.id))
            onQueued()
            val acceptedCommand = DeviceService.command(text) { result ->
                viewModelScope.launch {
                    dao.message(Message(role = "assistant", text = result, profileId = profileId, conversationId = c.id))
                    dao.touchConversation(c.id, System.currentTimeMillis())
                    report(result)
                }
            }
            if (!acceptedCommand) {
                val result = if(!DeviceService.state.value.connected) "任务启动失败：无障碍服务连接已断开" else "任务启动失败：无障碍服务未接受当前版本数据说明或正在重新连接"
                dao.message(Message(role = "assistant", text = result, profileId = profileId, conversationId = c.id))
                report(result)
            } else report("已交给设备助手；执行结果将返回当前对话")
            dao.touchConversation(c.id, System.currentTimeMillis())
        }
    }
    fun send(input: String,useHistory: Boolean,onQueued: () -> Unit={}) {
        val kind=if(attachment==null)SemanticTaskRouter.kind(getApplication<Application>(),input) else ContextIntent.Kind.CHAT
        if(attachment==null&&ContextIntent.device(kind)){sendDeviceCommand(input.trim(),onQueued);return}
        SemanticTaskRouter.clear()
        if(mediaBusy)return report("请等待本地图片处理完成")
        val photo=attachment
        val text=input.trim().ifBlank{if(photo!=null)"请描述这张图片。" else ""}
        if(text.isBlank()||text.length>20000)return report("请输入 1～20000 字符")
        val p=activeProfile?.takeIf{it.model.isNotBlank()}
        if(p==null&&!ContextIntent.screen(kind)&&kind!=ContextIntent.Kind.STATUS)return report("请先添加模型配置或选择模型")
        val ctx=getApplication<Application>()
        val provider=ContextManager.scopeKey(ctx)
        startNetwork {
            report("正在感知当前页面与相关上下文…")
            val env=if(photo==null)DeviceService.observeContext(kind,ContextIntent.screen(kind)) else null
            val local=when{
                kind==ContextIntent.Kind.STATUS->ContextManager.taskDescription(ctx)
                env!=null->DeviceService.localContextAnswer(text,kind,env)
                else->null
            }
            val pid=p?.id?:activeId
            val c=dao.conversation(conversationId)?.takeIf{it.profileId==pid}
                ?:Conversation(profileId=pid,title=WorkspaceTools.title(text)).also{dao.createConversation(it);setConversation(it.id)}
            val old=if(useHistory)dao.recent(c.id).reversed() else emptyList()
            val turns=ContextManager.prompt(ctx,text,useHistory,env?.takeIf{it.pkg.isNotBlank()||ContextIntent.screen(kind)},
                old.map{Turn(it.role,it.text.take(12000))},provider).toMutableList()
            val image=photo?:env?.image
            if(image!=null){val url=withContext(Dispatchers.Default){image.dataUrl()};turns[turns.lastIndex]=turns.last().copy(imageDataUrl=url)}
            val savedText=if(photo!=null)text+"\n[本轮含图片附件；图片原件不保存、不随历史重传]" else text
            dao.message(Message(role="user",text=savedText,profileId=pid,conversationId=c.id))
            ContextManager.addScoped(ctx,provider,"user",text,"main-chat")
            attachment=null;onQueued()
            if(local!=null||p==null){
                val answer=local?:("未配置模型。"+env?.let{"当前观察：${it.app} · ${it.page}。${it.reason}"}.orEmpty())
                dao.message(Message(role="assistant",text=answer,profileId=pid,conversationId=c.id))
                ContextManager.addScoped(ctx,provider,"assistant",answer,"main-chat")
                dao.touchConversation(c.id,System.currentTimeMillis());report("本地上下文已返回");return@startNetwork
            }
            guardBudget(p)
            val key=vault.get(p.id)
            require(key.isNotBlank()){"请填写 API Key"}
            val output=StringBuilder();var lastFrame=0L
            val answer=try{
                api.answer(p,key,turns,p.streamEnabled){delta->
                    output.append(delta)
                    val now=android.os.SystemClock.elapsedRealtime()
                    if(lastFrame==0L||now-lastFrame>=32L){_partial.value=output.toString();lastFrame=now}
                }
            }catch(e:Exception){if(e !is CancellationException)dao.touchConversation(c.id,System.currentTimeMillis());throw e}
            _partial.value=answer.text
            require(answer.text.isNotBlank()){"模型未返回可显示文字；可检查模型和输出上限"}
            dao.message(Message(role="assistant",text=answer.text,profileId=p.id,conversationId=c.id))
            ContextManager.addScoped(ctx,provider,"assistant",answer.text,"main-chat")
            recordUsage(p,"对话",answer.usage);dao.touchConversation(c.id,System.currentTimeMillis())
            usage=answer.usage;report("请求已完成");log("模型对话","完成")
        }
    }
    fun askTools(input: String, searchEndpoint: String, onQueued: () -> Unit = {}) {
        val p = activeProfile ?: return report("请先选择模型")
        val text = input.trim()
        if (p.api != "chat" || text.length !in 1..1000 || attachment != null)
            return report("工具问答需要 Chat Completions 配置、1–1000 字文字且无图片")
        startNetwork {
            guardBudget(p)
            val key = withContext(Dispatchers.IO) { vault.get(p.id) }
            val c = dao.conversation(conversationId)?.takeIf { it.profileId == p.id }
                ?: Conversation(profileId = p.id, title = WorkspaceTools.title(text)).also {
                    dao.createConversation(it); setConversation(it.id)
                }
            dao.message(Message(role = "user", text = text, profileId = p.id, conversationId = c.id))
            onQueued()
            val answer = withTimeout(90_000L) { api.functionAnswer(p, key, text, searchEndpoint) }
            require(answer.text.isNotBlank()) { "工具问答未返回文本" }
            dao.message(Message(role = "assistant", text = answer.text, profileId = p.id, conversationId = c.id))
            dao.touchConversation(c.id, System.currentTimeMillis())
            recordUsage(p, "工具问答", answer.usage)
            report("工具问答完成")
        }
    }

    fun plan(input: String) {
        val p = activeProfile ?: return report("请先添加模型配置")
        if (input.isBlank() || input.length > 4000) return report("任务应为 1～4000 字符")
        startNetwork {
            proposal = null
            guardBudget(p)
            val answer = api.answer(p, vault.get(p.id), listOf(Turn("system", Planner.system),
                Turn("user", input)), false)
            recordUsage(p, "任务规划", answer.usage)
            proposal = Planner.parse(answer.text)
            report("已生成待审查计划，尚未执行"); log("模型规划", "待确认")
        }
    }
    fun clearProposal() { proposal = null }
    private fun startNetwork(block: suspend () -> Unit) {
        if (!accepted || busy) return
        busy = true; status = "正在连接用户配置的接口…"; _partial.value = ""
        network = viewModelScope.launch {
            try { block() } catch (e: CancellationException) {
                status = "已停止请求；已产生的 API 费用可能仍会计费"
                throw e
            } catch (e: Exception) { report(e.message ?: "请求失败"); log("模型请求", "失败") }
            finally { busy = false; _partial.value = ""; network = null }
        }
    }
    fun clearHistory() { if (!busy) viewModelScope.launch { dao.clearConversations(); ContextManager.clearDialogues(getApplication<Application>()); newConversation(); log("清空记录", "完成") } }
    fun clearAudit() { viewModelScope.launch { dao.clearAudit() } }

    fun setFolder(uri: Uri) {
        if (fileBusy) return
        val resolver = getApplication<Application>().contentResolver
        runCatching {
            resolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
        }.recoverCatching {
            resolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }.onSuccess {
            val previous = folder
            folder = uri.toString(); settings.folder = folder
            if (previous.isNotBlank() && previous != folder) release(Uri.parse(previous))
            scan = null; results = emptyList(); searched = false; copyPlan = emptyList(); preview = null; duplicateReport = null
            progress = "目录授权成功"; log("目录授权", "完成"); scanFiles()
        }.onFailure { report("无法保存目录授权，请尝试其他文件夹") }
    }
    fun useSharedStorage() {
        if(!accepted||fileBusy)return
        runCatching{SharedStorageAccess.rootUri()}.onSuccess{uri->
            val previous=folder
            folder=uri.toString();settings.folder=folder
            if(previous.isNotBlank()&&previous!=folder)release(Uri.parse(previous))
            scan=null;results=emptyList();searched=false;copyPlan=emptyList();preview=null;duplicateReport=null
            progress="已选内部共享存储（只读索引）";log("共享存储","已选择");scanFiles()
        }.onFailure{report("请先在系统设置允许管理所有文件")}
    }
    fun refreshFilePermission() {
        if(folder.isBlank()||!SharedStorageAccess.isShared(Uri.parse(folder))||SharedStorageAccess.granted())return
        fileJob?.cancel();folder="";settings.folder=""
        scan=null;results=emptyList();searched=false;copyPlan=emptyList();preview=null;duplicateReport=null
        progress="文件管理权限已撤销；共享存储索引已清除"
    }
    private fun release(uri: Uri) {
        val r = getApplication<Application>().contentResolver
        val grant = r.persistedUriPermissions.find { it.uri == uri } ?: return
        var flags = 0
        if (grant.isReadPermission) flags = flags or Intent.FLAG_GRANT_READ_URI_PERMISSION
        if (grant.isWritePermission) flags = flags or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
        runCatching { r.releasePersistableUriPermission(uri, flags) }
    }
    fun revokeFolder() {
        if (fileBusy) return
        if (folder.isNotBlank()) release(Uri.parse(folder))
        folder = ""; settings.folder = ""; scan = null; results = emptyList()
        searched = false; copyPlan = emptyList(); preview = null; duplicateReport = null; progress = "已撤销目录授权"
        log("目录授权", "已撤销")
    }
    private fun fileTask(block: suspend () -> Unit) {
        if (!accepted || fileBusy) return
        if (folder.isBlank()) { progress = "请先授权目录"; return }
        if(SharedStorageAccess.isShared(Uri.parse(folder))&&!SharedStorageAccess.granted()){refreshFilePermission();return}
        fileBusy = true; stopCopy.set(false)
        fileJob = viewModelScope.launch {
            try { block() }
            catch (e: CancellationException) { progress = "已停止文件任务"; throw e }
            catch (e: Exception) { progress = e.message ?: "文件操作失败"; log("文件任务", "失败") }
            finally { fileBusy = false; copying = false; fileJob = null }
        }
    }
    fun scanFiles() = fileTask {
        progress = "正在扫描授权目录…"; copyPlan = emptyList(); results = emptyList(); searched = false; duplicateReport = null; preview = null
        scan = withContext(Dispatchers.IO) { files.scan(Uri.parse(folder)) }
        progress = "已扫描 ${scan?.files?.size ?: 0} 个文件" + if (scan?.limited == true) "（达到范围上限）" else ""
        log("本地扫描", "完成")
    }
    fun find(query: String, content: Boolean) = fileTask {
        progress = "正在本地搜索…"; searched = false
        val data = scan ?: withContext(Dispatchers.IO) { files.scan(Uri.parse(folder)) }.also { scan = it }
        results = withContext(Dispatchers.IO) { files.search(data.files, query, content) }
        searched = true
        progress = "找到 ${results.size} 个匹配文件（最多显示 200 个）"; log("本地搜索", "完成")
    }
    fun browseLargest() = fileTask {
        val data = scan ?: withContext(Dispatchers.IO) { files.scan(Uri.parse(folder)) }.also { scan = it }
        results = withContext(Dispatchers.Default) { data.files.sortedByDescending { it.bytes }.take(200) }
        searched = true; progress = "显示扫描范围内最大的 ${results.size} 个文件"
    }
    fun detectDuplicates() = fileTask {
        duplicateReport = null
        progress = "重新扫描目录并计算 SHA-256…"
        val data = withContext(Dispatchers.IO) { files.scan(Uri.parse(folder)) }; scan = data
        duplicateReport = withContext(Dispatchers.IO) { files.duplicates(data.files) }
        progress = "重复文件检测完成：${duplicateReport?.groups?.size ?: 0} 组"
        log("重复文件检测", "完成")
    }
    fun makeCopyPlan() = fileTask {
        require(!SharedStorageAccess.isShared(Uri.parse(folder))){"归档请先选择具体授权文件夹"}
        val data = withContext(Dispatchers.IO) { files.scan(Uri.parse(folder)) }; scan = data
        copyPlan = files.plan(data.files)
        progress = "预览：${copyPlan.size} 个文件 · 仅复制，原文件保留"
    }
    fun dismissCopyPlan() { copyPlan = emptyList() }
    fun runCopy(items: List<CopyItem>) = fileTask {
        require(items.all { it in copyPlan }) { "归档计划已经过期" }
        copying = true; progress = "正在复制归档…"
        val target = Uri.parse(folder)
        val result = withContext(Dispatchers.IO) {
            files.copy(target, items, { stopCopy.get() }) { n, total ->
                viewModelScope.launch { progress = "正在复制 $n/$total" }
            }
        }
        copyPlan = emptyList()
        progress = "已复制 ${result.copied} · 跳过 ${result.skipped} · 失败 ${result.failed}" +
            if (result.cancelled) " · 已停止" else " · 原文件保留"
        log("复制归档", if (result.cancelled) "停止" else "结束")
    }
    fun previewFile(entry: FileEntry) = fileTask {
        require(scan?.files?.contains(entry) == true)
        preview = entry to withContext(Dispatchers.IO) { files.preview(entry) }
        progress = "纯文本预览（最多 16,000 字符）"
    }
    fun closePreview() { preview = null }
    fun stopAll() {
        network?.cancel(); mediaJob?.cancel(); stopCopy.set(true)
        if (!copying) fileJob?.cancel()
        DeviceService.stop()
        proposal = null
        report("已发出停止指令；已完成操作不会自动撤销")
        log("紧急停止", "已请求")
    }
    override fun onCleared() {
        stopCopy.set(true); DeviceService.stop(); super.onCleared()
    }
}
