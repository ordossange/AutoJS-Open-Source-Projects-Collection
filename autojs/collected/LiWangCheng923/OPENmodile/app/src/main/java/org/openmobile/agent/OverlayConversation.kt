/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.*
import java.util.Locale

// Unified, provider-scoped conversation. Screen observations are attached only to the relevant user turn.
internal class OverlayConversation(private val context: Context, private val scope: CoroutineScope,
    private val update: (String, Boolean) -> Unit) {
    private val history get()=ContextManager.turns(context)
    private var job: Job? = null
    private var generation = 0L
    private var tts: TextToSpeech? = null
    private var ready = false
    private var speech = false
    private var current = ""
    private var stopped = false
    private val api = ModelApi()
    private fun render(busy: Boolean, suffix: String = "") {
        val body = history.takeLast(24).joinToString("\n\n") {
            (if (it.role == "user") "You: " else "AI: ") + it.text
        }
        update((body + if (current.isEmpty()) "" else "\n\nAI: $current" + suffix).takeLast(24000), busy)
    }
    fun show() { ContextManager.load(context);render(job?.isActive == true) }
    fun setSpeech(enabled: Boolean) {
        speech = enabled
        if (!enabled) { tts?.stop(); tts?.shutdown(); tts = null; ready = false; return }
        if (tts != null) return
        tts = TextToSpeech(context.applicationContext) { status ->
            if (speech && status == TextToSpeech.SUCCESS) {
                val engine = tts
                val language = if (AssistantPreferences.english(context)) Locale.US else Locale.SIMPLIFIED_CHINESE
                // Prefer an installed voice that does not need a network connection.
                val local = engine?.voices?.firstOrNull { !it.isNetworkConnectionRequired && it.locale.language == language.language }
                ready = local != null && engine?.setVoice(local) == TextToSpeech.SUCCESS
                if (!ready) update("本地语音不可用 / Local TTS voice unavailable", false)
            }
        }
    }
    fun stop() {
        generation++; job?.cancel(); job = null; tts?.stop(); current = ""; stopped = true
        render(false)
    }
    fun close() { stop(); setSpeech(false) }
    fun clear() { stop(); ContextManager.clearConversation(context);render(false) }
    fun recordCommand(text: String) {
        ContextManager.add(context,"user",text,"device");render(false)
    }
    fun recordResult(result: String) { render(false) }
    fun send(value: String) {
        val text=value.trim().take(4000)
        if(text.isBlank()||!LocalSettings(context).accepted)return
        SemanticTaskRouter.clear()
        stop()
        val token=generation
        stopped=false
        val settings=LocalSettings(context)
        val p=settings.profiles().find{it.id==settings.active&&it.model.isNotBlank()}
        val kind=ContextIntent.classify(text)
        val provider=ContextManager.scopeKey(context)
        current="正在感知页面与回忆上下文…";render(true)
        job = scope.launch {
            val started = AgentMetrics.now()
            try {
                val env=DeviceService.observeContext(kind,ContextIntent.screen(kind),fromOverlay=true)
                ensureActive()
                if(generation!=token)return@launch
                val local=if(kind==ContextIntent.Kind.STATUS)ContextManager.taskDescription(context)
                    else DeviceService.localContextAnswer(text,kind,env)
                if(local!=null||p==null){
                    ContextManager.addScoped(context,provider,"user",text,"robot-chat")
                    ContextManager.addScoped(context,provider,"assistant",local?:if(ContextIntent.screen(kind))"未配置模型，当前可观察到：${env.app} · ${env.page}。"+env.reason else "请先配置模型","robot-chat")
                    current="";render(false);return@launch
                }
                val prompt=ContextManager.prompt(context,text,true,env,scope=provider).toMutableList()
                if(env.image!=null){val last=prompt.last();prompt[prompt.lastIndex]=last.copy(imageDataUrl=withContext(Dispatchers.Default){env.image.dataUrl()})}
                ContextManager.addScoped(context,provider,"user",text,"robot-chat");current="";render(true)
                val dao = LocalDb.get(context).dao()
                p.dailyBudget?.let { require(dao.estimatedSince(p.id, WorkspaceTools.startOfToday()) < it) }
                val key = withContext(Dispatchers.IO) { KeyVault(context).get(p.id) }
                val buffer = StringBuilder()
                var last = 0L
                var first = true
                var spokenChars = 0
                val chunks = SpeechChunks { line ->
                    val allowed = spokenChars + line.length <= 12000
                    if (allowed) spokenChars += line.length
                    // Callback from network thread; only the live turn can enqueue audio.
                    scope.launch {
                        if (allowed && generation == token && speech && ready && !stopped)
                            tts?.speak(line, TextToSpeech.QUEUE_ADD, null, java.util.UUID.randomUUID().toString())
                    }
                }
                val answer = withTimeout(120_000L) {
                    api.answer(p, key, prompt, p.streamEnabled) { delta ->
                        if (first) { first = false; AgentMetrics.record("Overlay first text", AgentMetrics.now() - started) }
                        buffer.append(delta)
                        chunks.feed(delta)
                        val now = AgentMetrics.now()
                        if (now - last >= 50L) {
                            last = now
                            val snapshot = buffer.toString().takeLast(16000)
                            scope.launch { if (generation == token) { current = snapshot; render(true) } }
                        }
                    }
                }
                chunks.finish()
                ensureActive()
                if (generation != token) return@launch
                ContextManager.addScoped(context,provider,"assistant",answer.text.take(12000),"robot-chat")
                current = ""; render(false)
                AgentMetrics.record("Overlay chat total", AgentMetrics.now() - started)
                val u = answer.usage
                dao.usage(UsageRecord(profileId = p.id, model = p.model, kind = "悬浮对话", input = u.input.coerceAtLeast(0),
                    output = u.output.coerceAtLeast(0), reported = u.input.toLong() + u.output > 0,
                    estimatedUsd = WorkspaceTools.estimate(u.input.coerceAtLeast(0), u.output.coerceAtLeast(0), p.inputRate, p.outputRate)))
            } catch (e: CancellationException) { throw e }
            catch (_: Exception) {
                if (generation == token) { tts?.stop(); current = "";ContextManager.addScoped(context,provider,"assistant","请求失败，请检查 API 地址、密钥、模型及网络 / Request failed","robot-chat");render(false) }
            } finally { if (generation == token) job = null }
        }
    }
}
