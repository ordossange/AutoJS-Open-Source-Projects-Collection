package io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport

import android.annotation.SuppressLint
import android.os.Binder
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.RemoteException
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.DapJson
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.array
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.boolean
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.int
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.long
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.obj
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.string
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonObjectBuilder
import kotlinx.serialization.json.add
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import org.autojs.plugin.debug.adapter.api.IDebugHostBroker
import org.autojs.plugin.debug.adapter.api.IDebugHostCallback
import org.autojs.plugin.debug.adapter.api.IDebugHostEventSink
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executors
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.ScheduledThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicLong
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.autojs.plugin.debug.adapter.api.DebugAdapterFields as F

/**
 * A scriptable stand-in for the host debug broker (roadmap P3.3): it speaks contract version 1 over the real Binder
 * interfaces and runs three tiny scripted programs instead of Rhino, so the instrumented tests and `tools/e2e` can
 * drive every DAP request and event of roadmap D10 without AutoJs6. `docs/dev/dap-server.md` lists the programs.
 *
 * - `demo.js` (any other name): ten lines with a function call, console output, an array of 250 entries, an object
 *   with a getter and 1500 globals.
 * - `loop.js` (a name containing `loop`): an endless loop that runs until it is paused; `ui-loop.js` runs on the main
 *   (UI) thread and continues by itself after `uiThreadPauseTimeoutMs`.
 * - `throws.js` (a name containing `throws`): throws a `TypeError` on line 3.
 *
 * Tests can record calls ([calls], [awaitCall]), replace answers ([on]), delay methods ([delay]), push events
 * ([emit]), start attachable scripts ([spawn]) and child scripts ([spawnChild], roadmap P3.8). The model lives on one
 * worker thread; answers always go out before the events a request caused. Debug builds only.
 * zh-CN: 宿主调试代理的可编程替身 (路线图 P3.3): 经真实 Binder 接口讲契约版本 1, 用三个微型脚本程序代替 Rhino, 让仪器测试与 `tools/e2e`
 * 不经 AutoJs6 就能走遍路线图 D10 的每个 DAP 请求与事件. 程序说明见 `docs/dev/dap-server.md`.
 *
 * - `demo.js` (其他任何名字): 十行, 含函数调用, 控制台输出, 250 项的数组, 带 getter 的对象与 1500 个全局变量.
 * - `loop.js` (名字含 `loop`): 一直运行直到被暂停的死循环; `ui-loop.js` 运行在主 (UI) 线程, 超过 `uiThreadPauseTimeoutMs` 后自行继续.
 * - `throws.js` (名字含 `throws`): 第 3 行抛出 `TypeError`.
 *
 * 测试可以记录调用 ([calls], [awaitCall]), 替换应答 ([on]), 推迟方法 ([delay]), 推送事件 ([emit]), 启动可附加的脚本 ([spawn]) 与子脚本
 * ([spawnChild], 路线图 P3.8).
 * 模型只在一个工作线程上运行; 应答总是先于该请求引起的事件发出. 仅 debug 构建.
 */
internal class ScriptedHostBroker(
    private val methods: Set<String> = DEFAULT_METHODS,
    private val features: Set<String> = DEFAULT_FEATURES,
    private val evaluateContexts: Set<String> = ALL_CONTEXTS,
    private val maxSessions: Int = C.MAX_SESSIONS,
    private val maxInlineJsonBytes: Int = C.MAX_INLINE_JSON_BYTES,
    preloaded: Boolean = true,
) : IDebugHostBroker.Stub() {

    /** One recorded broker call. zh-CN: 一次已记录的代理调用. */
    data class Call(val sessionId: Int, val method: String, val arguments: JsonObject, val clientName: String?, val viaPipe: Boolean)

    sealed interface Answer {
        data class Result(val result: JsonObject) : Answer
        data class Error(val code: String, val message: String) : Answer
    }

    /** Replaces the model's answer; null keeps it. zh-CN: 替换模型的应答; 返回 null 时沿用模型. */
    fun interface Handler {
        fun answer(call: Call): Answer?
    }

    private val worker = ScheduledThreadPoolExecutor(1) { task -> Thread(task, "probe-scripted-broker").apply { isDaemon = true } }

    private val pipeWriters = Executors.newCachedThreadPool { task -> Thread(task, "probe-scripted-pipe").apply { isDaemon = true } }

    private val sinks = CopyOnWriteArrayList<IDebugHostEventSink>()

    /** Guarded by itself. zh-CN: 受自身保护. */
    private val recorded = ArrayList<Call>()

    private val handlers = ConcurrentHashMap<String, Handler>()

    private val delays = ConcurrentHashMap<String, Long>()

    private val lateAnswers = ConcurrentHashMap<String, Long>()

    private val sequence = AtomicLong()

    @Volatile
    private var destroyed = false

    /**
     * How long a Node.js launch waits for a CDP front end before it fails (the runtime's default 30 s, Q53); tests
     * shorten it.
     * zh-CN: Node.js 启动等待 CDP 前端的时长, 超时即失败 (运行时默认 30 s, Q53); 测试会缩短它.
     */
    @Volatile
    var nodeWaitForFrontendMs: Long = 30_000L

    /**
     * Whether a Node.js launch may ask for its wait (`inspectorWaitForFrontendTimeoutMs`, roadmap Q236); false is a host
     * from before it, which ignores the argument.
     * zh-CN: Node.js 启动能否指定等待时长 (`inspectorWaitForFrontendTimeoutMs`, 路线图 Q236); false 表示此前的宿主, 会忽略这个参数.
     */
    @Volatile
    var nodeWaitArgument: Boolean = true

    /**
     * How long a child held for a session of its own waits before it joins the parent's session (the host's
     * `CHILD_HOLD_TIMEOUT_MS`); tests shorten it.
     * zh-CN: 为独立会话持有的子脚本在并入父会话之前等待的时长 (宿主的 `CHILD_HOLD_TIMEOUT_MS`); 测试会缩短它.
     */
    @Volatile
    var childHoldTimeoutMs: Long = C.CHILD_HOLD_TIMEOUT_MS

    /** The fake Inspectors of running Node.js targets, by target id. zh-CN: 运行中 Node.js 目标的假 Inspector, 以目标 id 为键. */
    private val nodeInspectors = ConcurrentHashMap<String, FakeNodeInspector>()

    // The model; touched only on [worker]. zh-CN: 模型; 只在 [worker] 上访问.

    private val targets = LinkedHashMap<String, Target>()

    private val sessions = HashMap<Int, SessionState>()

    private val waiters = ArrayList<Waiter>()

    private val outbox = ArrayList<Bundle>()

    private val contentReferences = HashMap<String, Int>()

    private var nextTarget = 1

    private var nextThread = 1

    private var nextBreakpoint = 1

    private var nextReference = FIRST_CONTENT_REFERENCE

    init {
        if (preloaded) worker.execute { createRunning(BACKGROUND_NAME) }
        worker.scheduleWithFixedDelay(::tick, TICK_MS, TICK_MS, TimeUnit.MILLISECONDS)
    }

    // Test API. zh-CN: 测试接口.

    fun calls(): List<Call> = synchronized(recorded) { recorded.toList() }

    fun calls(method: String): List<Call> = calls().filter { it.method == method }

    /** Whether a sink is subscribed (tests of the listener restart). zh-CN: 是否有接收端订阅 (监听重启的测试使用). */
    val hasSink: Boolean get() = synchronized(sinks) { sinks.isNotEmpty() }

    /**
     * The first call of [method] at index [after] or later, waiting at most [timeoutMs].
     * zh-CN: 下标不小于 [after] 的第一个 [method] 调用, 最多等待 [timeoutMs].
     */
    fun awaitCall(method: String, timeoutMs: Long = 5_000L, after: Int = 0): Call? {
        val deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs)
        synchronized(recorded) {
            while (true) {
                for (index in after until recorded.size) if (recorded[index].method == method) return recorded[index]
                val remaining = TimeUnit.NANOSECONDS.toMillis(deadline - System.nanoTime())
                if (remaining <= 0) return null
                (recorded as Object).wait(remaining)
            }
        }
    }

    fun on(method: String, handler: Handler?) {
        if (handler == null) handlers.remove(method) else handlers[method] = handler
    }

    fun delay(method: String, millis: Long) {
        if (millis <= 0) delays.remove(method) else delays[method] = millis
    }

    /**
     * Q232 A (T308): the events of [method] go out at once and its answer [millis] later, as when AutoJs6's answer to a
     * continue or a step comes after the `continued` and the next `stopped` (they travel on two Binder callbacks).
     * zh-CN: Q232 A (T308): [method] 的事件立即发出, 应答晚 [millis] 毫秒, 与 AutoJs6 对继续或单步的应答晚于 `continued` 和下一次 `stopped` 时相同
     * (二者走两条 Binder 回调).
     */
    fun answerLate(method: String, millis: Long) {
        if (millis <= 0) lateAnswers.remove(method) else lateAnswers[method] = millis
    }

    /**
     * Sends one debug event as the host would (a negative [sessionId] leaves the session out).
     * zh-CN: 像宿主那样发送一个调试事件 ([sessionId] 为负时不带会话).
     */
    fun emit(type: String, targetId: String?, sessionId: Int, body: JsonObject, dropped: Int = 0) {
        worker.execute {
            outbox += eventBundle(type, targetId, sessionId.takeIf { it >= 0 }, body, dropped)
            flush()
        }
    }

    /** Starts an uncontrolled running script and returns its target id. zh-CN: 启动一个无人控制的运行中脚本, 返回其目标 id. */
    fun spawn(name: String): String = onWorker {
        val target = createRunning(name)
        checkWaiters()
        flush()
        target.id
    }

    /**
     * Roadmap P3.8: the script [parentTargetId] starts a child script [name] (like `engines.execScriptFile`) and the
     * child's id is returned. As in the host: a parent whose session asked for `childSessions` gets the child held,
     * announced with `childTargetStarted` to that session, and merged after [childHoldTimeoutMs] unless another session
     * attaches and sends `target.configurationDone`; with `debugChildScripts` (default) the child joins the parent's
     * session at once (thread "<script> / <thread>"); otherwise, or without a controlled parent, it runs undebugged.
     * zh-CN: 路线图 P3.8: 脚本 [parentTargetId] 启动子脚本 [name] (类似 `engines.execScriptFile`), 返回子脚本 id. 与宿主相同: 父脚本的会话
     * 要求了 `childSessions` 时, 子脚本被持有, 以 `childTargetStarted` 告知该会话, 若 [childHoldTimeoutMs] 内没有其他会话附加并发出
     * `target.configurationDone` 就并入父会话; 有 `debugChildScripts` (默认) 时子脚本立即并入父会话 (线程 "<脚本> / <线程>"); 否则, 或父脚本
     * 无人控制时, 子脚本不受调试地运行.
     */
    fun spawnChild(parentTargetId: String, name: String): String = onWorker {
        val parent = targets[parentTargetId]?.takeIf { it.state != C.TARGET_STATE_EXITED } ?: error("no running target $parentTargetId")
        val child = Target("${C.ENGINE_RHINO}:${nextTarget++}", name, Script.of(name), "$SCRIPTS_DIR/$name", 0, null, C.ENGINE_RHINO)
        // A Node.js parent adopts its children only with nodeChildTargets (Q99 B). zh-CN: Node.js 父脚本只有带 nodeChildTargets 才收养子脚本 (Q99 B).
        val adopted = parent.engine != C.ENGINE_NODE || parent.nodeChildTargets
        child.parentId = parent.id.takeIf { adopted }
        child.stopAllThreads = parent.stopAllThreads
        child.debugChildScripts = parent.debugChildScripts
        child.childSessions = parent.childSessions
        targets[child.id] = child
        val session = parent.controller?.takeIf { adopted }
        when {
            session == null || !parent.debugChildScripts -> {
                child.state = C.TARGET_STATE_RUNNING
                child.holdReason = null
            }
            parent.childSessions && C.FEATURE_CHILD_SESSIONS in features -> {
                child.holdReason = C.HOLD_REASON_CHILD
                outbox += eventBundle(C.DEBUG_EVENT_TARGET_STARTED, child.id, null, buildJsonObject { put(F.TARGET, targetJson(child)) }, 0)
                outbox += eventBundle(C.DEBUG_EVENT_CHILD_TARGET_STARTED, child.id, session, buildJsonObject { put(F.TARGET, targetJson(child)) }, 0)
                worker.schedule({
                    if (child.state == C.TARGET_STATE_HELD && child.controller == null && sessions.containsKey(session)) merge(child, session)
                    flush()
                }, childHoldTimeoutMs, TimeUnit.MILLISECONDS)
            }
            else -> merge(child, session)
        }
        checkWaiters()
        flush()
        child.id
    }

    /** The target's state, or null when it is unknown. zh-CN: 目标状态, 未知目标为 null. */
    fun targetState(targetId: String): String? = onWorker { targets[targetId]?.state }

    /** The broker session that controls the target. zh-CN: 控制该目标的代理会话. */
    fun controllerOf(targetId: String): Int? = onWorker { targets[targetId]?.controller }

    /** Ids of the targets named [name], oldest first. zh-CN: 名为 [name] 的目标 id, 按创建先后排列. */
    fun targetIds(name: String): List<String> = onWorker { targets.values.filter { it.name == name }.map { it.id } }

    /** The fake Inspector of a running Node.js target. zh-CN: 运行中 Node.js 目标的假 Inspector. */
    fun nodeInspector(targetId: String): FakeNodeInspector? = nodeInspectors[targetId]

    fun shutdown() {
        worker.shutdownNow()
        pipeWriters.shutdownNow()
        for (inspector in nodeInspectors.values) inspector.close()
        nodeInspectors.clear()
    }

    private fun <T> onWorker(block: () -> T): T = worker.submit(block).get(5, TimeUnit.SECONDS)

    // IDebugHostBroker. zh-CN: IDebugHostBroker.

    override fun getBrokerInfo(): Bundle = Bundle().apply {
        putInt(C.KEY_CONTRACT_VERSION, C.CONTRACT_VERSION)
        putString(C.KEY_BROKER_ID, "scripted-${Process.myPid()}")
        putLong(C.KEY_BROKER_HOST_VERSION_CODE, FakeHostBrokerService.HOST_VERSION_CODE)
        putString(C.KEY_BROKER_HOST_VERSION_NAME, "scripted")
        putStringArray(C.KEY_BROKER_METHODS, methods.toTypedArray())
        putStringArray(C.KEY_BROKER_ENGINES, arrayOf(C.ENGINE_RHINO, C.ENGINE_NODE))
        putStringArray(C.KEY_BROKER_FEATURES, features.toTypedArray())
        putStringArray(C.KEY_BROKER_EXCEPTION_FILTERS, arrayOf(C.EXCEPTION_FILTER_ALL, C.EXCEPTION_FILTER_UNCAUGHT))
        putStringArray(C.KEY_BROKER_EVALUATE_CONTEXTS, evaluateContexts.toTypedArray())
        putInt(C.KEY_BROKER_MAX_SESSIONS, maxSessions)
        putInt(C.KEY_BROKER_MAX_CONCURRENT_CALLS, C.MAX_CONCURRENT_CALLS_PER_SESSION)
        putInt(C.KEY_BROKER_MAX_INLINE_JSON_BYTES, maxInlineJsonBytes)
        putInt(C.KEY_BROKER_MAX_PAYLOAD_BYTES, C.MAX_PAYLOAD_BYTES)
    }

    override fun dispatch(request: Bundle?, callback: IDebugHostCallback?) {
        if (request == null || callback == null) return
        val requestId = request.getLong(C.KEY_REQUEST_ID, -1L)
        val sessionId = request.getInt(C.KEY_REQUEST_SESSION_ID, 0)
        val method = request.getString(C.KEY_REQUEST_METHOD).orEmpty()
        val clientName = request.getString(C.KEY_REQUEST_CLIENT_NAME)
        val inline = request.getString(C.KEY_REQUEST_ARGUMENTS_JSON)
        val payloadBytes = request.getLong(C.KEY_PAYLOAD_BYTES, -1L)

        @Suppress("DEPRECATION")
        val original = request.getParcelable(C.KEY_REQUEST_ARGUMENTS_FD) as? ParcelFileDescriptor
        // The caller closes its read side once dispatch returns (in this process it is the same object), so keep a copy.
        // zh-CN: 调用方在 dispatch 返回后关闭其读端 (同进程时是同一个对象), 所以先复制一份.
        val fd = original?.let { runCatching { it.dup() }.getOrNull() }
        if (original != null && Binder.getCallingPid() != Process.myPid()) original.closeQuietly()
        val task = Runnable { handle(requestId, sessionId, method, clientName, inline, fd, payloadBytes, callback) }
        try {
            val delay = delays[method] ?: 0L
            if (delay > 0) worker.schedule(task, delay, TimeUnit.MILLISECONDS) else worker.execute(task)
        } catch (_: RejectedExecutionException) {
            fd.closeQuietly()
        }
    }

    /**
     * Like AutoJs6's broker (`DebugHostBrokerStub`): one sink at a time, a new one replaces it and null clears it,
     * whoever subscribed (roadmap P7.1: a restarted listener must not lose its events to the old channel's unsubscribe).
     * zh-CN: 与 AutoJs6 的代理 (`DebugHostBrokerStub`) 一致: 同时只有一个接收端, 新的替换旧的, null 清除当前的, 不论是谁订阅的 (路线图 P7.1:
     * 重启的监听不能因旧通道的取消订阅而丢失事件).
     */
    override fun subscribe(sink: IDebugHostEventSink?) {
        synchronized(sinks) {
            sinks.clear()
            if (sink != null) sinks += sink
        }
    }

    override fun destroy(reason: Bundle?) {
        destroyed = true
    }

    // Requests. zh-CN: 请求.

    private fun handle(
        requestId: Long,
        sessionId: Int,
        method: String,
        clientName: String?,
        inline: String?,
        fd: ParcelFileDescriptor?,
        payloadBytes: Long,
        callback: IDebugHostCallback,
    ) {
        val arguments = try {
            val text = if (fd != null) readAll(fd, payloadBytes) else inline
            if (text.isNullOrEmpty()) EMPTY else DapJson.parseToJsonElement(text) as? JsonObject ?: throw IllegalArgumentException()
        } catch (_: IOException) {
            null
        } catch (_: IllegalArgumentException) {
            null
        }
        if (arguments == null) {
            respond(callback, requestId, Answer.Error(C.DEBUG_ERROR_INVALID_ARGUMENTS, "the arguments are not a JSON object"))
            return
        }
        val call = Call(sessionId, method, arguments, clientName, fd != null)
        synchronized(recorded) {
            recorded += call
            (recorded as Object).notifyAll()
        }
        var answered = false
        val reply: (Answer) -> Unit = { answer ->
            if (!answered) {
                answered = true
                respond(callback, requestId, answer)
            }
        }
        val answer = try {
            answer(call, reply)
        } catch (error: Failure) {
            Answer.Error(error.code, error.message)
        } catch (error: RuntimeException) {
            Answer.Error(C.ERROR_INTERNAL, "the scripted broker failed (${error.javaClass.simpleName})")
        }
        val late = lateAnswers[method] ?: 0L
        if (answer != null && late > 0) {
            flush()
            worker.schedule({ reply(answer) }, late, TimeUnit.MILLISECONDS)
            return
        }
        answer?.let(reply)
        flush()
    }

    /**
     * The answer to [call], or null when [reply] answers later (`target.attach` with `waitForTarget`).
     * zh-CN: 对 [call] 的应答; 由 [reply] 稍后应答时返回 null (带 `waitForTarget` 的 `target.attach`).
     */
    private fun answer(call: Call, reply: (Answer) -> Unit): Answer? {
        handlers[call.method]?.answer(call)?.let { return it }
        if (destroyed) return Answer.Error(C.DEBUG_ERROR_BROKER_DESTROYED, "the scripted broker was destroyed")
        if (call.method !in methods) return Answer.Error(C.DEBUG_ERROR_UNSUPPORTED_METHOD, "this broker does not offer ${call.method}")
        if (call.method == C.METHOD_SESSION_CLOSE) return closeSession(call.sessionId)
        val session = sessions[call.sessionId] ?: run {
            if (sessions.size >= maxSessions) {
                return Answer.Error(C.DEBUG_ERROR_TOO_MANY_SESSIONS, "the scripted broker serves at most $maxSessions sessions")
            }
            SessionState(call.sessionId).also { sessions[call.sessionId] = it }
        }
        val arguments = call.arguments
        return when (call.method) {
            C.METHOD_TARGETS_LIST -> ok { putJsonArray(F.TARGETS) { for (target in live()) add(targetJson(target)) } }
            C.METHOD_TARGET_LAUNCH -> launch(session, call)
            C.METHOD_TARGET_ATTACH -> attach(session, call, reply)
            C.METHOD_TARGET_CONFIGURATION_DONE -> {
                for (target in controlled(session).filter { it.state == C.TARGET_STATE_HELD }) release(target)
                ok()
            }
            C.METHOD_TARGET_DETACH -> detach(session, arguments)
            C.METHOD_TARGET_TERMINATE -> terminate(session, arguments)
            C.METHOD_BREAKPOINTS_SET -> setBreakpoints(session, arguments)
            C.METHOD_BREAKPOINTS_LOCATIONS -> breakpointLocations(session, arguments)
            C.METHOD_EXCEPTIONS_SET_FILTERS -> {
                session.filters.clear()
                for (element in arguments.array(F.FILTERS).orEmpty()) element.text()?.let { session.filters += it }
                ok()
            }
            C.METHOD_THREADS_LIST -> ok {
                // Node.js targets are debugged over CDP, so they have no broker threads. zh-CN: Node.js 目标走 CDP 调试, 没有代理线程.
                putJsonArray(F.THREADS) { for (target in controlled(session).filter { it.state == C.TARGET_STATE_RUNNING && it.engine == C.ENGINE_RHINO }) add(threadJson(target)) }
            }
            C.METHOD_THREAD_PAUSE -> {
                val target = thread(session, arguments)
                if (target.stop == null && target.state == C.TARGET_STATE_RUNNING) stopAt(target, C.STOP_REASON_PAUSE)
                ok()
            }
            C.METHOD_THREAD_CONTINUE -> {
                val target = stoppedThread(session, arguments)
                post(C.DEBUG_EVENT_CONTINUED, target) {
                    put(F.THREAD_ID, target.threadId)
                    put(F.ALL_THREADS_CONTINUED, true)
                    put(F.REASON, C.CONTINUE_REASON_REQUEST)
                }
                resume(target, Mode.CONTINUE)
                ok { put(F.ALL_THREADS_CONTINUED, true) }
            }
            C.METHOD_THREAD_NEXT -> step(session, arguments, Mode.NEXT)
            C.METHOD_THREAD_STEP_IN -> step(session, arguments, Mode.STEP_IN)
            C.METHOD_THREAD_STEP_OUT -> step(session, arguments, Mode.STEP_OUT)
            C.METHOD_STACK_FRAMES -> stackFrames(session, arguments)
            C.METHOD_STACK_SCOPES -> scopes(session, arguments)
            C.METHOD_VARIABLES_LIST -> variables(session, arguments)
            C.METHOD_VARIABLES_SET -> setVariable(session, arguments)
            C.METHOD_EVALUATE -> evaluate(session, arguments)
            C.METHOD_COMPLETIONS -> completions(session, arguments)
            C.METHOD_EXCEPTION_INFO -> exceptionInfo(session, arguments)
            C.METHOD_SOURCES_LIST -> ok { putJsonArray(F.SOURCES) { for (target in controlled(session).filter { it.engine == C.ENGINE_RHINO }) add(sourceJson(target)) } }
            C.METHOD_SOURCES_CONTENT -> sourceContent(arguments)
            else -> Answer.Error(C.DEBUG_ERROR_UNSUPPORTED_METHOD, "the scripted broker does not model ${call.method}")
        }
    }

    private fun launch(session: SessionState, call: Call): Answer {
        val arguments = call.arguments
        val program = arguments.string(F.PROGRAM)?.takeIf { it.isNotEmpty() }
        val content = arguments.string(F.CONTENT)
        val project = arguments.string(F.PROJECT)?.takeIf { it.isNotEmpty() }
        if (listOfNotNull(program, content, project).size != 1) fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "target.launch needs exactly one of program, content and project")
        val engine = arguments.string(F.ENGINE) ?: C.LAUNCH_ENGINE_AUTO
        if (engine != C.LAUNCH_ENGINE_AUTO && engine != C.ENGINE_RHINO && engine != C.ENGINE_NODE) fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "unknown engine")
        val path = program ?: project?.let { "${it.trimEnd('/')}/main.js" }
        val name = when {
            content != null -> arguments.string(F.NAME)?.takeIf { it.isNotEmpty() } ?: "script.js"
            else -> path.orEmpty().substringAfterLast('/')
        }
        if (name.startsWith("missing")) return Answer.Error(C.DEBUG_ERROR_LAUNCH_FAILED, "Cannot find the script ${path ?: name}")
        val node = engine == C.ENGINE_NODE || (engine == C.LAUNCH_ENGINE_AUTO && (name.endsWith(".mjs") || name.endsWith(".cjs")))
        if (node) {
            if (C.FEATURE_NODE_LAUNCH !in features) return Answer.Error(C.DEBUG_ERROR_ENGINE_UNAVAILABLE, "no Node.js runtime plugin")
            val target = Target("${C.ENGINE_NODE}:${nextTarget++}", name, Script.DEMO, path, 0, null, C.ENGINE_NODE)
            target.state = C.TARGET_STATE_RUNNING
            target.holdReason = null
            target.controller = session.id
            // Q99 B: like the host, Rhino scripts this Node.js script starts become its children only when asked.
            // zh-CN: Q99 B: 与宿主相同, 只有要求时这个 Node.js 脚本启动的 Rhino 脚本才成为它的子脚本.
            if (C.FEATURE_NODE_CHILD_TARGETS in features && arguments.boolean(F.NODE_CHILD_TARGETS) == true) {
                target.nodeChildTargets = true
                options(target, arguments)
            }
            targets[target.id] = target
            // Like the host: the answer carries the device-local Inspector once the runtime waits for a front end.
            // zh-CN: 与宿主相同: 运行时开始等待前端后, 应答带上设备本机的 Inspector.
            @SuppressLint("SdCardPath") // A path the fake Inspector reports, never opened. zh-CN: 假 Inspector 报告的路径, 从不打开.
            val remoteRoot = "/data/user/0/org.autojs.autojs6.nodejs/files/executions/${target.id.substringAfter(':')}"
            val asked = arguments.long(F.INSPECTOR_WAIT_FOR_FRONTEND_TIMEOUT_MS)
            if (nodeWaitArgument && asked != null && asked < 0) fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "${F.INSPECTOR_WAIT_FOR_FRONTEND_TIMEOUT_MS} must not be negative")
            val waitMs = asked?.takeIf { nodeWaitArgument && it > 0 }?.coerceAtMost(MAX_NODE_WAIT_MS) ?: nodeWaitForFrontendMs
            val inspector = FakeNodeInspector("file://$remoteRoot/$name", waitMs) { exitCode, error ->
                runCatching {
                    worker.execute {
                        exit(target, error, exitCode)
                        flush()
                    }
                }
            }
            nodeInspectors[target.id] = inspector
            return ok {
                put(F.TARGET, targetJson(target))
                put(F.PROTOCOL, C.PROTOCOL_CDP)
                put(F.RELAY_PORT, C.DEFAULT_RELAY_PORT)
                putJsonObject(F.NODE) {
                    put(F.EXECUTION_ID, "exec-${target.id.substringAfter(':')}")
                    put(F.INSPECTOR_HOST, "127.0.0.1")
                    put(F.INSPECTOR_PORT, inspector.port)
                    put(F.INSPECTOR_ENTRY_URL, inspector.entryUrl)
                    put(F.INSPECTOR_REMOTE_ROOT, remoteRoot)
                    put(F.INSPECTOR_WAIT_FOR_FRONTEND_TIMEOUT_MS, waitMs)
                    put(F.INSPECTOR_WAIT_TIMEOUT_ACTION, "fail")
                }
            }
        }
        val reference = if (content != null) contentReferences.getOrPut(name) { nextReference++ } else 0
        val target = Target("${C.ENGINE_RHINO}:${nextTarget++}", name, Script.of(name), path, reference, content, C.ENGINE_RHINO)
        target.controller = session.id
        target.clientName = call.clientName
        target.stopOnEntry = arguments.boolean(F.STOP_ON_ENTRY) ?: false
        options(target, arguments)
        targets[target.id] = target
        return ok {
            put(F.TARGET, targetJson(target))
            put(F.PROTOCOL, C.PROTOCOL_DAP)
        }
    }

    private fun options(target: Target, arguments: JsonObject) {
        arguments.boolean(F.STOP_ALL_THREADS)?.let { target.stopAllThreads = it }
        arguments.long(F.UI_THREAD_PAUSE_TIMEOUT_MS)?.let { target.uiTimeoutMs = it }
        arguments.boolean(F.DEBUG_CHILD_SCRIPTS)?.let { target.debugChildScripts = it }
        arguments.boolean(F.CHILD_SESSIONS)?.let { target.childSessions = it }
    }

    /**
     * A child joins the session of its parent and starts running; like the host, the session's pending breakpoints on
     * the child's source are placed now and announced with `breakpointChanged`.
     * zh-CN: 子脚本并入父脚本的会话并开始运行; 与宿主相同, 该会话在子脚本源上的待定断点此时落位, 并以 `breakpointChanged` 告知.
     */
    private fun merge(child: Target, session: Int) {
        child.controller = session
        child.merged = true
        val state = sessions[session]
        for ((key, placed) in state?.breakpoints.orEmpty()) {
            if (key !in child.keys) continue
            for (breakpoint in placed.filter { it.reason == C.BREAKPOINT_REASON_PENDING }) {
                val actual = child.script.executable.filter { it >= breakpoint.line }.minOrNull()
                if (actual == null) {
                    breakpoint.reason = C.BREAKPOINT_REASON_FAILED
                    breakpoint.message = "line ${breakpoint.line} has no code"
                } else {
                    breakpoint.line = actual
                    breakpoint.verified = true
                    breakpoint.reason = null
                    breakpoint.message = null
                }
                post(C.DEBUG_EVENT_BREAKPOINT_CHANGED, child) {
                    putJsonObject(F.BREAKPOINT) {
                        put(F.ID, breakpoint.id)
                        put(F.VERIFIED, breakpoint.verified)
                        put(F.LINE, breakpoint.line)
                        put(F.SOURCE, sourceJson(child))
                        breakpoint.message?.let { put(F.MESSAGE, it) }
                        breakpoint.reason?.let { put(F.REASON, it) }
                    }
                }
            }
        }
        release(child)
    }

    private fun attach(session: SessionState, call: Call, reply: (Answer) -> Unit): Answer? {
        val arguments = call.arguments
        val targetId = arguments.string(F.TARGET_ID)
        if (targetId != null && targetId.startsWith("${C.ENGINE_NODE}:")) {
            return Answer.Error(C.DEBUG_ERROR_NOT_ATTACHABLE, "Node.js targets are attached over the inspector relay")
        }
        val waiter = Waiter(session, call, reply, System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(arguments.long(F.WAIT_TIMEOUT_MS) ?: DEFAULT_WAIT_MS))
        findAttachable(waiter)?.let { return attachTo(session, call, it) }
        if (arguments.boolean(F.WAIT_FOR_TARGET) != true) return Answer.Error(C.DEBUG_ERROR_NO_SUCH_TARGET, "no script matches the attach request")
        waiters += waiter
        return null
    }

    private fun findAttachable(waiter: Waiter): Target? {
        val arguments = waiter.call.arguments
        val targetId = arguments.string(F.TARGET_ID)
        val targetName = arguments.string(F.TARGET_NAME)
        return when {
            targetId != null -> targets[targetId]?.takeIf { it.state != C.TARGET_STATE_EXITED }
            targetName != null -> live().lastOrNull { it.name == targetName }
            else -> live().lastOrNull { it.controller == null && it.engine == C.ENGINE_RHINO }
        }
    }

    private fun attachTo(session: SessionState, call: Call, target: Target): Answer {
        val owner = target.controller
        if (owner != null && owner != session.id) return Answer.Error(C.DEBUG_ERROR_ALREADY_CONTROLLED, "another debug session controls ${target.name}")
        target.controller = session.id
        target.clientName = call.clientName
        target.threadAnnounced = true
        options(target, call.arguments)
        return ok {
            put(F.TARGET, targetJson(target))
            put(F.PROTOCOL, C.PROTOCOL_DAP)
        }
    }

    private fun checkWaiters() {
        if (waiters.isEmpty()) return
        val now = System.nanoTime()
        val iterator = waiters.iterator()
        while (iterator.hasNext()) {
            val waiter = iterator.next()
            val found = findAttachable(waiter)
            when {
                sessions[waiter.session.id] !== waiter.session -> iterator.remove()
                found != null -> {
                    iterator.remove()
                    waiter.reply(attachTo(waiter.session, waiter.call, found))
                }
                now >= waiter.deadline -> {
                    iterator.remove()
                    waiter.reply(Answer.Error(C.DEBUG_ERROR_WAIT_TIMEOUT, "no matching script started in time"))
                }
            }
        }
    }

    private fun detach(session: SessionState, arguments: JsonObject): Answer {
        val terminate = arguments.boolean(F.TERMINATE_DEBUGGEE) ?: false
        val chosen = arguments.string(F.TARGET_ID)?.let { id -> controlled(session).filter { it.id == id } } ?: controlled(session)
        for (target in chosen) if (terminate) exit(target, null, null) else letGo(target)
        return ok()
    }

    private fun terminate(session: SessionState, arguments: JsonObject): Answer {
        val target = arguments.string(F.TARGET_ID)?.let { targets[it] }?.takeIf { it.state != C.TARGET_STATE_EXITED }
            ?: return Answer.Error(C.DEBUG_ERROR_NO_SUCH_TARGET, "the script is not running")
        val owner = target.controller
        if (owner != null && owner != session.id) return Answer.Error(C.DEBUG_ERROR_ALREADY_CONTROLLED, "another debug session controls ${target.name}")
        exit(target, null, null)
        return ok()
    }

    private fun closeSession(sessionId: Int): Answer {
        val session = sessions.remove(sessionId) ?: return ok()
        for (target in controlled(session)) letGo(target)
        waiters.removeAll { it.session === session }
        return ok()
    }

    /**
     * Ends control without ending the script: it runs on without breakpoints (its events reach nobody).
     * zh-CN: 结束控制但不结束脚本: 脚本在没有断点的情况下继续运行 (其事件无人接收).
     */
    private fun letGo(target: Target) {
        target.controller = null
        target.clientName = null
        val wasHeld = target.state == C.TARGET_STATE_HELD
        target.state = C.TARGET_STATE_RUNNING
        target.holdReason = null
        val stop = target.stop
        target.stop = null
        when {
            stop?.exception != null -> exit(target, stop.exception, 1)
            target.script != Script.LOOP && (wasHeld || stop != null) -> advance(target, Mode.CONTINUE, resuming = stop != null)
        }
    }

    private fun release(target: Target) {
        target.state = C.TARGET_STATE_RUNNING
        target.holdReason = null
        target.threadAnnounced = true
        post(C.DEBUG_EVENT_THREAD_STARTED, target) { put(F.THREAD, threadJson(target)) }
        if (C.FEATURE_LOADED_SOURCES in features) {
            post(C.DEBUG_EVENT_SOURCE_LOADED, target) {
                put(F.REASON, C.CHANGE_REASON_NEW)
                put(F.SOURCE, sourceJson(target))
            }
        }
        when {
            target.stopOnEntry -> stopAt(target, C.STOP_REASON_ENTRY)
            target.script != Script.LOOP -> advance(target, Mode.CONTINUE, resuming = false)
        }
    }

    private fun step(session: SessionState, arguments: JsonObject, mode: Mode): Answer {
        val target = stoppedThread(session, arguments)
        // Like AutoJs6 (DebugTarget.step): a step announces that its thread goes on (Q232 A drops it in the plugin).
        // zh-CN: 与 AutoJs6 (DebugTarget.step) 相同: 单步宣告其线程继续 (Q232 A 下插件不转发它).
        post(C.DEBUG_EVENT_CONTINUED, target) {
            put(F.THREAD_ID, target.threadId)
            put(F.ALL_THREADS_CONTINUED, false)
            put(F.REASON, C.CONTINUE_REASON_REQUEST)
        }
        resume(target, mode)
        return ok()
    }

    // Breakpoints. zh-CN: 断点.

    private fun setBreakpoints(session: SessionState, arguments: JsonObject): Answer {
        val source = arguments.obj(F.SOURCE) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "breakpoints.set needs a source")
        val key = sourceKey(source) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "breakpoints.set needs a source")
        val target = controlled(session).lastOrNull { key in it.keys }
        val script = target?.script ?: Script.of(source.string(F.NAME) ?: source.string(F.PATH).orEmpty().substringAfterLast('/'))
        val placed = ArrayList<Breakpoint>()
        for (element in arguments.array(F.BREAKPOINTS).orEmpty()) {
            val request = element as? JsonObject ?: continue
            val line = request.int(F.LINE) ?: continue
            val breakpoint = Breakpoint(nextBreakpoint++, line)
            breakpoint.condition = request.string(F.CONDITION)
            breakpoint.hitCondition = request.string(F.HIT_CONDITION)
            breakpoint.logMessage = request.string(F.LOG_MESSAGE)
            val actual = script.executable.filter { it >= line }.minOrNull()
            when {
                target == null -> {
                    breakpoint.reason = C.BREAKPOINT_REASON_PENDING
                    breakpoint.message = "the script is not loaded yet"
                }
                actual == null -> {
                    breakpoint.reason = C.BREAKPOINT_REASON_FAILED
                    breakpoint.message = "line $line has no code"
                }
                breakpoint.hitCondition != null && hitMatches(breakpoint.hitCondition.orEmpty(), 1) == null -> {
                    breakpoint.reason = C.BREAKPOINT_REASON_FAILED
                    breakpoint.message = "the hit condition must look like 3, >= 3, == 3 or % 3"
                }
                else -> {
                    breakpoint.line = actual
                    breakpoint.verified = true
                }
            }
            placed += breakpoint
        }
        session.breakpoints[key] = placed
        return ok {
            putJsonArray(F.BREAKPOINTS) {
                for (breakpoint in placed) {
                    addJsonObject {
                        put(F.ID, breakpoint.id)
                        put(F.VERIFIED, breakpoint.verified)
                        put(F.LINE, breakpoint.line)
                        put(F.SOURCE, source)
                        breakpoint.message?.let { put(F.MESSAGE, it) }
                        breakpoint.reason?.let { put(F.REASON, it) }
                    }
                }
            }
        }
    }

    private fun breakpointLocations(session: SessionState, arguments: JsonObject): Answer {
        val source = arguments.obj(F.SOURCE) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "breakpoints.locations needs a source")
        val key = sourceKey(source)
        val script = controlled(session).lastOrNull { key in it.keys }?.script ?: Script.of(source.string(F.NAME).orEmpty())
        val line = arguments.int(F.LINE) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "breakpoints.locations needs a line")
        val endLine = arguments.int(F.END_LINE) ?: line
        return ok {
            putJsonArray(F.BREAKPOINTS) {
                for (executable in script.executable.filter { it in line..endLine }.sorted()) {
                    addJsonObject {
                        put(F.LINE, executable)
                        put(F.COLUMN, 1)
                    }
                }
            }
        }
    }

    /**
     * Whether a breakpoint stops [target] before [step]; log points print and go on, a failing condition stops.
     * zh-CN: 断点是否让 [target] 停在 [step] 之前; 日志点输出后继续, 条件出错时停下.
     */
    private fun breakpointStops(target: Target, step: Step): Boolean {
        val session = target.controller?.let { sessions[it] } ?: return false
        val hits = ArrayList<Int>()
        for (breakpoint in session.breakpoints.filterKeys { it in target.keys }.values.flatten()) {
            if (!breakpoint.verified || breakpoint.line != step.line) continue
            breakpoint.condition?.let { condition ->
                val value = try {
                    evaluateIn(target, condition, top(target), C.EVALUATE_CONTEXT_REPL)
                } catch (error: Failure) {
                    stopAt(target, C.STOP_REASON_CONDITION_ERROR, hit = listOf(breakpoint.id), text = error.message)
                    return true
                }
                if (!value.truthy) continue
            }
            breakpoint.hits++
            breakpoint.hitCondition?.let { if (hitMatches(it, breakpoint.hits) != true) continue }
            val message = breakpoint.logMessage
            if (message != null) {
                output(target, interpolate(target, message), step.line, C.OUTPUT_LEVEL_INFO)
                continue
            }
            hits += breakpoint.id
        }
        if (hits.isEmpty()) return false
        stopAt(target, C.STOP_REASON_BREAKPOINT, hit = hits)
        return true
    }

    private fun interpolate(target: Target, message: String): String = PLACEHOLDER.replace(message) { match ->
        try {
            evaluateIn(target, match.groupValues[1], top(target), C.EVALUATE_CONTEXT_REPL).display
        } catch (error: Failure) {
            "<${error.message}>"
        }
    }

    // Execution. zh-CN: 执行.

    private fun resume(target: Target, mode: Mode) {
        val stop = target.stop ?: return
        target.stop = null
        stop.exception?.let {
            exit(target, it, 1)
            return
        }
        val topLevel = target.stepAt(target.pc)?.inWork != true
        if (target.script == Script.LOOP && (mode == Mode.CONTINUE || (mode == Mode.STEP_OUT && topLevel))) {
            target.resuming = true
            return
        }
        advance(target, mode, resuming = true)
    }

    /**
     * Runs [target] until a stop, the end, or [budget] executed steps. [resuming] skips the breakpoint check at the
     * position it stopped at.
     * zh-CN: 运行 [target] 直到停下, 结束或执行满 [budget] 步. [resuming] 表示跳过停下位置的断点检查.
     */
    private fun advance(target: Target, mode: Mode, resuming: Boolean, budget: Int = Int.MAX_VALUE) {
        val startDepth = target.stepAt(target.pc)?.depth ?: 0
        var executed = 0
        while (target.state == C.TARGET_STATE_RUNNING && target.stop == null) {
            val step = target.stepAt(target.pc) ?: return exit(target, null, 0)
            if (executed > 0) {
                val stepDone = when (mode) {
                    Mode.STEP_IN -> true
                    Mode.NEXT -> step.depth <= startDepth
                    Mode.STEP_OUT -> step.depth < startDepth
                    Mode.CONTINUE -> false
                }
                if (stepDone) return stopAt(target, C.STOP_REASON_STEP)
            }
            if ((executed > 0 || !resuming) && breakpointStops(target, step)) return
            val thrown = execute(target, step)
            if (thrown != null) return threw(target, thrown)
            target.pc++
            executed++
            if (executed >= budget) return
        }
    }

    /** Runs one step; returns the error text when it throws. zh-CN: 执行一步; 抛出异常时返回错误文字. */
    private fun execute(target: Target, step: Step): String? {
        when (target.script) {
            Script.DEMO -> when {
                step.inWork -> target.count *= 2
                step.line == 5 -> output(target, "start", 5, C.OUTPUT_LEVEL_INFO)
                step.line == 10 -> output(target, "done ${target.count}", 10, C.OUTPUT_LEVEL_INFO)
            }
            Script.LOOP -> if (step.line == 3) target.ticks++
            Script.THROWS -> when (step.line) {
                2 -> output(target, "before", 2, C.OUTPUT_LEVEL_INFO)
                3 -> return THROWS_ERROR
                4 -> output(target, "unreachable", 4, C.OUTPUT_LEVEL_INFO)
            }
        }
        return null
    }

    private fun threw(target: Target, error: String) {
        val filters = target.controller?.let { sessions[it] }?.filters.orEmpty()
        if (C.EXCEPTION_FILTER_ALL !in filters && C.EXCEPTION_FILTER_UNCAUGHT !in filters) return exit(target, error, 1)
        val mode = if (C.EXCEPTION_FILTER_ALL in filters) C.BREAK_MODE_ALWAYS else C.BREAK_MODE_UNHANDLED
        stopAt(target, C.STOP_REASON_EXCEPTION, text = error, exception = error, breakMode = mode)
    }

    private fun stopAt(
        target: Target,
        reason: String,
        hit: List<Int> = emptyList(),
        text: String? = null,
        exception: String? = null,
        breakMode: String? = null,
    ) {
        val stop = Stop(reason, ++target.epoch, exception, breakMode)
        target.stop = stop
        val remaining = target.uiTimeoutMs.takeIf { target.ui && it > 0 }
        post(C.DEBUG_EVENT_STOPPED, target) {
            put(F.THREAD_ID, target.threadId)
            put(F.REASON, reason)
            put(F.ALL_THREADS_STOPPED, target.stopAllThreads)
            if (hit.isNotEmpty()) putJsonArray(F.HIT_BREAKPOINT_IDS) { for (id in hit) add(id) }
            text?.let { put(F.TEXT, it) }
            if (target.ui) {
                put(F.UI_THREAD, true)
                remaining?.let { put(F.UI_THREAD_PAUSE_REMAINING_MS, it) }
            }
        }
        if (remaining != null) {
            worker.schedule({
                if (target.stop === stop) {
                    target.stop = null
                    target.resuming = true
                    post(C.DEBUG_EVENT_CONTINUED, target) {
                        put(F.THREAD_ID, target.threadId)
                        put(F.ALL_THREADS_CONTINUED, true)
                        put(F.REASON, C.CONTINUE_REASON_UI_THREAD_TIMEOUT)
                    }
                    flush()
                }
            }, remaining, TimeUnit.MILLISECONDS)
        }
    }

    private fun exit(target: Target, error: String?, exitCode: Int?) {
        if (target.state == C.TARGET_STATE_EXITED) return
        nodeInspectors.remove(target.id)?.close()
        // Like AutoJs6, the end of a child that joined its parent's session announces no threadExited (roadmap P3.8).
        // zh-CN: 与 AutoJs6 相同, 并入父会话的子脚本结束时不发 threadExited (路线图 P3.8).
        val announced = target.threadAnnounced && !target.merged
        if (announced) post(C.DEBUG_EVENT_THREAD_EXITED, target) { put(F.THREAD_ID, target.threadId) }
        post(C.DEBUG_EVENT_TARGET_EXITED, target) {
            exitCode?.let { put(F.EXIT_CODE, it) }
            error?.let { put(F.ERROR, it) }
        }
        target.state = C.TARGET_STATE_EXITED
        target.stop = null
    }

    private fun output(target: Target, text: String, line: Int, level: String) {
        post(C.DEBUG_EVENT_OUTPUT, target) {
            put(F.CATEGORY, C.OUTPUT_CATEGORY_CONSOLE)
            put(F.LEVEL, level)
            put(F.OUTPUT, text)
            put(F.SOURCE, sourceJson(target))
            put(F.LINE, line)
        }
    }

    private fun tick() {
        try {
            for (target in targets.values.toList()) {
                if (target.script == Script.LOOP && target.state == C.TARGET_STATE_RUNNING && target.stop == null && target.controller != null) {
                    val resuming = target.resuming
                    target.resuming = false
                    advance(target, Mode.CONTINUE, resuming, budget = 1)
                }
            }
            checkWaiters()
        } catch (_: RuntimeException) {
        }
        flush()
    }

    // Stack, scopes, variables. zh-CN: 调用栈, 作用域, 变量.

    private fun stackFrames(session: SessionState, arguments: JsonObject): Answer {
        val target = stoppedThread(session, arguments)
        val frames = frames(target)
        val start = (arguments.int(F.START_FRAME) ?: 0).coerceAtLeast(0)
        val levels = arguments.int(F.LEVELS)?.takeIf { it > 0 } ?: C.MAX_STACK_FRAMES_PAGE
        return ok {
            putJsonArray(F.STACK_FRAMES) {
                for (frame in frames.drop(start).take(levels)) {
                    addJsonObject {
                        put(F.ID, target.threadId * FRAME_SLOTS + frame)
                        when (frame) {
                            FRAME_WORK -> {
                                put(F.NAME, "work")
                                put(F.SOURCE, sourceJson(target))
                                put(F.LINE, 7)
                            }
                            FRAME_SCRIPT -> {
                                put(F.NAME, "(script)")
                                put(F.SOURCE, sourceJson(target))
                                put(F.LINE, if (target.inWork) 9 else target.stepAt(target.pc)?.line ?: 1)
                            }
                            else -> {
                                put(F.NAME, "require")
                                putJsonObject(F.SOURCE) {
                                    put(F.NAME, BUILTIN_NAME)
                                    put(F.SOURCE_REFERENCE, BUILTIN_REFERENCE)
                                    put(F.ORIGIN, C.SOURCE_ORIGIN_BUILTIN)
                                    put(F.INTERNAL, true)
                                }
                                put(F.LINE, 12)
                                put(F.PRESENTATION_HINT, "subtle")
                            }
                        }
                        put(F.COLUMN, 1)
                    }
                }
            }
            put(F.TOTAL_FRAMES, frames.size)
        }
    }

    private fun frames(target: Target): List<Int> =
        if (target.inWork) listOf(FRAME_WORK, FRAME_SCRIPT, FRAME_BUILTIN) else listOf(FRAME_SCRIPT, FRAME_BUILTIN)

    private fun top(target: Target): Int = frames(target).first()

    /** The stopped target and frame slot of a frame id. zh-CN: 帧 id 对应的已停止目标与帧槽位. */
    private fun frameOf(session: SessionState, frameId: Int): Pair<Target, Int> {
        val target = controlled(session).firstOrNull { it.threadId == frameId / FRAME_SLOTS && it.stop != null }
        val frame = frameId % FRAME_SLOTS
        if (target == null || frame !in frames(target)) fail(C.DEBUG_ERROR_NO_SUCH_FRAME, "the frame is no longer valid")
        return target to frame
    }

    private fun scopes(session: SessionState, arguments: JsonObject): Answer {
        val frameId = arguments.int(F.FRAME_ID) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "stack.scopes needs a frameId")
        val (target, frame) = frameOf(session, frameId)
        val base = target.threadId * REFERENCE_SLOTS
        return ok {
            putJsonArray(F.SCOPES) {
                if (frame != FRAME_BUILTIN) {
                    addJsonObject {
                        put(F.NAME, "Local")
                        put(F.KIND, C.SCOPE_KIND_LOCALS)
                        put(F.VARIABLES_REFERENCE, base + if (frame == FRAME_WORK) REF_WORK_LOCALS else REF_LOCALS)
                        put(F.NAMED_VARIABLES, locals(target, frame).size)
                        put(F.EXPENSIVE, false)
                    }
                }
                addJsonObject {
                    put(F.NAME, "Global")
                    put(F.KIND, C.SCOPE_KIND_GLOBAL)
                    put(F.VARIABLES_REFERENCE, base + REF_GLOBALS)
                    put(F.NAMED_VARIABLES, GLOBAL_COUNT)
                    put(F.EXPENSIVE, true)
                }
            }
        }
    }

    /** The stopped target and slot of a variables reference. zh-CN: 变量引用对应的已停止目标与槽位. */
    private fun referenceOf(session: SessionState, reference: Int): Pair<Target, Int> {
        val target = controlled(session).firstOrNull { it.threadId == reference / REFERENCE_SLOTS && it.stop != null }
            ?: fail(C.DEBUG_ERROR_NO_SUCH_REFERENCE, "the variables reference is no longer valid")
        val slot = reference % REFERENCE_SLOTS
        val valid = when (slot) {
            REF_LOCALS, REF_GLOBALS -> true
            REF_ITEMS, REF_OBJ -> target.script == Script.DEMO
            REF_WORK_LOCALS -> target.inWork
            else -> false
        }
        if (!valid) fail(C.DEBUG_ERROR_NO_SUCH_REFERENCE, "the variables reference is no longer valid")
        return target to slot
    }

    private fun variables(session: SessionState, arguments: JsonObject): Answer {
        val reference = arguments.int(F.VARIABLES_REFERENCE) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "variables.list needs a variablesReference")
        val (target, slot) = referenceOf(session, reference)
        val filter = arguments.string(F.FILTER)
        val start = (arguments.int(F.START) ?: 0).coerceAtLeast(0)
        val count = arguments.int(F.COUNT) ?: C.MAX_VARIABLES_PAGE
        if (count !in 1..C.MAX_VARIABLES_PAGE) fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "count must be 1 to ${C.MAX_VARIABLES_PAGE}")
        val all: List<JsonObject> = when (slot) {
            REF_LOCALS -> locals(target, FRAME_SCRIPT)
            REF_WORK_LOCALS -> locals(target, FRAME_WORK)
            REF_GLOBALS -> (0 until GLOBAL_COUNT).map { variable(globalName(it), Value.Num(it.toLong()), globalName(it)) }
            REF_ITEMS -> {
                val indexed = target.items.indices.map { variable("[$it]", Value.Num(target.items[it]), "items[$it]") }
                val named = listOf(variable("length", Value.Num(target.items.size.toLong()), "items.length", readOnly = true))
                when (filter) {
                    C.VARIABLES_FILTER_INDEXED -> indexed
                    C.VARIABLES_FILTER_NAMED -> named
                    else -> indexed + named
                }
            }
            else -> listOf(
                variable("lazy", Value.Getter, "obj.lazy", readOnly = true),
                variable("name", Value.Str(target.objName), "obj.name"),
            )
        }
        return ok { putJsonArray(F.VARIABLES) { for (entry in all.drop(start).take(count)) add(entry) } }
    }

    private fun locals(target: Target, frame: Int): List<JsonObject> = when {
        frame == FRAME_WORK -> listOf(variable("n", Value.Num(target.count), "n"))
        target.script == Script.DEMO -> listOf(
            variable("count", Value.Num(target.count), "count"),
            variable("items", itemsValue(target), "items"),
            variable("obj", objValue(target), "obj"),
        )
        target.script == Script.LOOP -> listOf(variable("ticks", Value.Num(target.ticks), "ticks"))
        else -> listOf(variable("value", Value.Undefined, "value"))
    }

    private fun variable(name: String, value: Value, evaluateName: String, readOnly: Boolean = false): JsonObject = buildJsonObject {
        put(F.NAME, name)
        putValue(value, F.VALUE)
        put(F.EVALUATE_NAME, evaluateName)
        if (readOnly || value == Value.Getter) put(F.READ_ONLY, true)
    }

    private fun setVariable(session: SessionState, arguments: JsonObject): Answer {
        val reference = arguments.int(F.VARIABLES_REFERENCE) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "variables.set needs a variablesReference")
        val name = arguments.string(F.NAME) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "variables.set needs a name")
        val text = arguments.string(F.VALUE) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "variables.set needs a value")
        val (target, slot) = referenceOf(session, reference)
        val frame = if (slot == REF_WORK_LOCALS) FRAME_WORK else FRAME_SCRIPT
        val value = evaluateIn(target, text, frame, C.EVALUATE_CONTEXT_REPL)
        fun number(): Long = (value as? Value.Num)?.value ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "$name needs a number")
        when {
            slot == REF_LOCALS && name == "count" && target.script == Script.DEMO -> target.count = number()
            slot == REF_LOCALS && name == "ticks" && target.script == Script.LOOP -> target.ticks = number()
            slot == REF_ITEMS && ITEM_NAME.matches(name) -> {
                val index = name.trim('[', ']').toInt()
                if (index !in target.items.indices) fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "$name is outside the array")
                target.items[index] = number()
            }
            slot == REF_OBJ && name == "name" -> target.objName = (value as? Value.Str)?.value ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "name needs a string")
            slot == REF_OBJ && name == "lazy" -> fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "lazy is a getter without a setter, so it cannot be changed")
            else -> fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "$name cannot be changed here")
        }
        return ok { putValue(value, F.VALUE) }
    }

    // Evaluate and completions. zh-CN: 求值与补全.

    private fun evaluate(session: SessionState, arguments: JsonObject): Answer {
        val expression = arguments.string(F.EXPRESSION) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "evaluate needs an expression")
        val context = arguments.string(F.CONTEXT) ?: C.EVALUATE_CONTEXT_REPL
        val (target, frame) = arguments.int(F.FRAME_ID)?.let { frameOf(session, it) }
            ?: controlled(session).firstOrNull { it.stop != null }?.let { it to top(it) }
            ?: fail(C.DEBUG_ERROR_NOT_STOPPED, "the script is running; evaluation needs a paused thread")
        val value = evaluateIn(target, expression, frame, context)
        return ok { putValue(value, F.RESULT) }
    }

    /**
     * The scripted evaluator: literals, the program's names and paths, `a + b`, `a - b`, `a * b`, `work(n)` (it never
     * stops at breakpoints, Q57) and `repeat(n)` (a long string). Hover accepts names and property paths only and never
     * calls getters (Q58); loops time out.
     * zh-CN: 脚本化求值器: 字面量, 程序里的名字与路径, `a + b`, `a - b`, `a * b`, `work(n)` (从不在断点处停下, Q57) 与 `repeat(n)` (长字符串).
     * 悬停只接受名字与属性路径, 从不调用 getter (Q58); 循环会超时.
     */
    private fun evaluateIn(target: Target, expression: String, frame: Int, context: String): Value {
        val text = expression.trim()
        if (text.isEmpty()) fail(C.DEBUG_ERROR_EVALUATION_FAILED, "SyntaxError: empty expression")
        if (context == C.EVALUATE_CONTEXT_HOVER) {
            if (!HOVER_PATH.matches(text)) fail(C.DEBUG_ERROR_EVALUATION_SIDE_EFFECT, "hover evaluates names and property paths only")
            if (text == "obj.lazy") fail(C.DEBUG_ERROR_EVALUATION_SIDE_EFFECT, "hover does not call getters")
        }
        if (LOOPING.containsMatchIn(text)) fail(C.DEBUG_ERROR_EVALUATION_TIMEOUT, "the expression did not finish within ${C.MAX_EVALUATE_TIMEOUT_MS} ms")
        BINARY.matchEntire(text)?.let { match ->
            val left = atom(target, match.groupValues[1].trim(), frame)
            val right = atom(target, match.groupValues[3].trim(), frame)
            return combine(left, match.groupValues[2], right)
        }
        return atom(target, text, frame)
    }

    private fun atom(target: Target, text: String, frame: Int): Value {
        INTEGER.matchEntire(text)?.let { return Value.Num(text.toLongOrNull() ?: fail(C.DEBUG_ERROR_EVALUATION_FAILED, "RangeError: the number is too large")) }
        STRING.matchEntire(text)?.let { return Value.Str(it.groupValues[1]) }
        REPEAT.matchEntire(text)?.let { return Value.Str("x".repeat(it.groupValues[1].toInt().coerceAtMost(MAX_REPEAT))) }
        GLOBAL.matchEntire(text)?.let { match ->
            val index = match.groupValues[1].toInt()
            if (index < GLOBAL_COUNT) return Value.Num(index.toLong())
        }
        when (target.script) {
            Script.DEMO -> {
                when (text) {
                    "count" -> return Value.Num(target.count)
                    "items" -> return itemsValue(target)
                    "items.length" -> return Value.Num(target.items.size.toLong())
                    "obj" -> return objValue(target)
                    "obj.name" -> return Value.Str(target.objName)
                    "obj.lazy" -> return Value.Num(target.count * 10)
                    "n" -> if (frame == FRAME_WORK) return Value.Num(target.count)
                }
                ITEM.matchEntire(text)?.let { match ->
                    val index = match.groupValues[1].toInt()
                    return if (index in target.items.indices) Value.Num(target.items[index]) else Value.Undefined
                }
                WORK.matchEntire(text)?.let { match ->
                    val argument = atom(target, match.groupValues[1].trim(), frame) as? Value.Num
                        ?: fail(C.DEBUG_ERROR_EVALUATION_FAILED, "TypeError: work needs a number")
                    return Value.Num(argument.value * 2)
                }
            }
            Script.LOOP -> if (text == "ticks") return Value.Num(target.ticks)
            Script.THROWS -> when (text) {
                "value" -> return Value.Undefined
                "value.size" -> fail(C.DEBUG_ERROR_EVALUATION_FAILED, "TypeError: Cannot read property \"size\" from undefined")
            }
        }
        if (IDENTIFIER.matches(text)) fail(C.DEBUG_ERROR_EVALUATION_FAILED, "ReferenceError: \"$text\" is not defined.")
        fail(C.DEBUG_ERROR_EVALUATION_FAILED, "SyntaxError: the scripted broker cannot evaluate this expression")
    }

    private fun combine(left: Value, operator: String, right: Value): Value {
        if (left is Value.Num && right is Value.Num) {
            return Value.Num(
                when (operator) {
                    "+" -> left.value + right.value
                    "-" -> left.value - right.value
                    else -> left.value * right.value
                },
            )
        }
        if (operator == "+" && (left is Value.Str || right is Value.Str)) return Value.Str(left.plain + right.plain)
        fail(C.DEBUG_ERROR_EVALUATION_FAILED, "TypeError: the operands are not numbers")
    }

    private fun completions(session: SessionState, arguments: JsonObject): Answer {
        val text = arguments.string(F.TEXT) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "completions needs a text")
        val column = arguments.int(F.COLUMN) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "completions needs a column")
        val target = controlled(session).firstOrNull()
        val before = text.take((column - 1).coerceIn(0, text.length))
        val token = TOKEN_TAIL.find(before)?.value.orEmpty()
        val dot = token.lastIndexOf('.')
        val partial = if (dot >= 0) token.substring(dot + 1) else token
        val candidates: List<Pair<String, String>> = when {
            target == null -> emptyList()
            dot >= 0 -> when (token.substring(0, dot)) {
                "obj" -> listOf("lazy" to "property", "name" to "property")
                "items" -> listOf("length" to "property")
                "console" -> listOf("log" to "method")
                else -> emptyList()
            }
            else -> when (target.script) {
                Script.DEMO -> listOf("count" to "variable", "items" to "variable", "obj" to "variable", "work" to "function")
                Script.LOOP -> listOf("ticks" to "variable")
                Script.THROWS -> listOf("value" to "variable")
            } + ("console" to "module")
        }
        return ok {
            putJsonArray(F.ITEMS) {
                for ((label, type) in candidates.filter { it.first.startsWith(partial) }) {
                    addJsonObject {
                        put(F.LABEL, label)
                        put(F.TYPE, type)
                        put(F.START, column - partial.length)
                        put(F.LENGTH, partial.length)
                    }
                }
            }
        }
    }

    private fun exceptionInfo(session: SessionState, arguments: JsonObject): Answer {
        val target = stoppedThread(session, arguments)
        val stop = target.stop
        val error = stop?.exception ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "the thread is not stopped on an exception")
        return ok {
            put(F.EXCEPTION_ID, "TypeError")
            put(F.DESCRIPTION, error)
            put(F.BREAK_MODE, stop.breakMode ?: C.BREAK_MODE_ALWAYS)
            putJsonObject(F.DETAILS) {
                put(F.MESSAGE, error)
                put(F.TYPE_NAME, "TypeError")
                put(F.FULL_TYPE_NAME, "TypeError")
                put(F.STACK_TRACE, "\tat ${target.name}:3")
                put(F.JAVA_CLASS_NAME, "org.mozilla.javascript.EcmaError")
                putJsonArray(F.INNER_EXCEPTION) {
                    addJsonObject {
                        put(F.MESSAGE, "size of undefined")
                        put(F.TYPE_NAME, "NullPointerException")
                        put(F.FULL_TYPE_NAME, "java.lang.NullPointerException")
                        put(F.JAVA_CLASS_NAME, "java.lang.NullPointerException")
                    }
                }
            }
        }
    }

    private fun sourceContent(arguments: JsonObject): Answer {
        val source = arguments.obj(F.SOURCE)
        val reference = arguments.int(F.SOURCE_REFERENCE) ?: source?.int(F.SOURCE_REFERENCE)
        if (reference == BUILTIN_REFERENCE) {
            return ok {
                put(F.CONTENT, BUILTIN_TEXT)
                put(F.MIME_TYPE, MIME_JAVASCRIPT)
            }
        }
        val path = source?.string(F.PATH)
        val target = targets.values.lastOrNull { (reference != null && reference > 0 && it.sourceReference == reference) || (path != null && it.path == path) }
            ?: return Answer.Error(C.DEBUG_ERROR_NO_SUCH_SOURCE, "no source matches the request")
        return ok {
            put(F.CONTENT, target.text)
            put(F.MIME_TYPE, MIME_JAVASCRIPT)
        }
    }

    // Model helpers. zh-CN: 模型辅助.

    private fun createRunning(name: String): Target {
        val target = Target("${C.ENGINE_RHINO}:${nextTarget++}", name, Script.of(name), "$SCRIPTS_DIR/$name", 0, null, C.ENGINE_RHINO)
        target.state = C.TARGET_STATE_RUNNING
        target.holdReason = null
        targets[target.id] = target
        return target
    }

    private fun live(): List<Target> = targets.values.filter { it.state != C.TARGET_STATE_EXITED }

    private fun controlled(session: SessionState): List<Target> = live().filter { it.controller == session.id }

    private fun thread(session: SessionState, arguments: JsonObject): Target {
        val threadId = arguments.int(F.THREAD_ID) ?: fail(C.DEBUG_ERROR_INVALID_ARGUMENTS, "the request needs a threadId")
        return controlled(session).firstOrNull { it.threadId == threadId } ?: fail(C.DEBUG_ERROR_NO_SUCH_THREAD, "thread $threadId is not part of this session")
    }

    private fun stoppedThread(session: SessionState, arguments: JsonObject): Target {
        val target = thread(session, arguments)
        if (target.stop == null) fail(C.DEBUG_ERROR_NOT_STOPPED, "the thread is running")
        return target
    }

    private fun itemsValue(target: Target) = Value.Ref("Array(${target.items.size})", target.threadId * REFERENCE_SLOTS + REF_ITEMS, 1, target.items.size)

    private fun objValue(target: Target) = Value.Ref("Object", target.threadId * REFERENCE_SLOTS + REF_OBJ, 2, null)

    private fun targetJson(target: Target): JsonObject = buildJsonObject {
        put(F.TARGET_ID, target.id)
        put(F.NAME, target.name)
        put(F.ENGINE, target.engine)
        put(F.STATE, target.state)
        target.holdReason?.let { put(F.HOLD_REASON, it) }
        if (target.controller != null) put(F.CONTROLLER, C.CONTROLLER_REMOTE)
        put(F.START_TIME, target.startTime)
        target.path?.let { put(F.PROGRAM, it) }
        target.parentId?.let { put(F.PARENT_TARGET_ID, it) }
    }

    private fun threadJson(target: Target): JsonObject = buildJsonObject {
        put(F.THREAD_ID, target.threadId)
        // Like the host, a child that joined its parent's session is named "<script> / <thread>" (roadmap D19).
        // zh-CN: 与宿主相同, 并入父会话的子脚本命名为 "<脚本> / <线程>" (路线图 D19).
        put(F.NAME, if (target.ui) "main (UI)" else if (target.merged) "${target.name} / script thread" else "${target.name} (script thread)")
        put(F.JAVA_NAME, if (target.ui) "main" else "Script-${target.threadId}")
        put(F.ROLE, if (target.ui) C.THREAD_ROLE_UI else C.THREAD_ROLE_MAIN)
        put(F.STATE, if (target.stop != null) C.THREAD_STATE_STOPPED else C.THREAD_STATE_RUNNING)
        put(F.TARGET_ID, target.id)
    }

    private fun sourceJson(target: Target): JsonObject = buildJsonObject {
        put(F.NAME, target.name)
        // Q104 B: the full name, the launch name of a text source. zh-CN: Q104 B: 完整源名, 文本源为启动名.
        if (C.FEATURE_SOURCE_NAMES in features) put(F.SOURCE_NAME, if (target.sourceReference > 0) target.name else target.path ?: target.name)
        if (target.sourceReference > 0) {
            put(F.SOURCE_REFERENCE, target.sourceReference)
            put(F.ORIGIN, C.SOURCE_ORIGIN_REMOTE)
        } else {
            target.path?.let { put(F.PATH, it) }
            put(F.ORIGIN, C.SOURCE_ORIGIN_FILE)
        }
    }

    private fun post(type: String, target: Target, body: JsonObjectBuilder.() -> Unit) {
        // Events of uncontrolled targets reach no session. zh-CN: 无人控制的目标的事件不发给任何会话.
        val sessionId = target.controller ?: return
        outbox += eventBundle(type, target.id, sessionId, buildJsonObject(body), 0)
    }

    private fun eventBundle(type: String, targetId: String?, sessionId: Int?, body: JsonObject, dropped: Int) = Bundle().apply {
        putString(C.KEY_DEBUG_EVENT_TYPE, type)
        targetId?.let { putString(C.KEY_DEBUG_EVENT_TARGET_ID, it) }
        sessionId?.let { putInt(C.KEY_DEBUG_EVENT_SESSION_ID, it) }
        putLong(C.KEY_DEBUG_EVENT_SEQUENCE, sequence.incrementAndGet())
        putLong(C.KEY_DEBUG_EVENT_TIMESTAMP, System.currentTimeMillis())
        putString(C.KEY_DEBUG_EVENT_BODY_JSON, body.toString())
        if (dropped > 0) putInt(C.KEY_DEBUG_EVENT_DROPPED_COUNT, dropped)
    }

    private fun flush() {
        if (outbox.isEmpty()) return
        val events = outbox.toList()
        outbox.clear()
        for (event in events) {
            for (sink in sinks) {
                try {
                    sink.onEvent(event)
                } catch (_: RemoteException) {
                    sinks.remove(sink)
                }
            }
        }
    }

    private fun respond(callback: IDebugHostCallback, requestId: Long, answer: Answer) {
        val response = Bundle().apply { putLong(C.KEY_REQUEST_ID, requestId) }
        var readSide: ParcelFileDescriptor? = null
        when (answer) {
            is Answer.Result -> {
                response.putBoolean(C.KEY_RESPONSE_OK, true)
                if (answer.result.isNotEmpty()) {
                    val json = answer.result.toString()
                    val bytes = json.encodeToByteArray()
                    if (bytes.size > maxInlineJsonBytes) {
                        val pipe = try {
                            ParcelFileDescriptor.createPipe()
                        } catch (_: IOException) {
                            respond(callback, requestId, Answer.Error(C.ERROR_INTERNAL, "no pipe for the result"))
                            return
                        }
                        readSide = pipe[0]
                        response.putParcelable(C.KEY_RESPONSE_RESULT_FD, pipe[0])
                        response.putLong(C.KEY_PAYLOAD_BYTES, bytes.size.toLong())
                        pipeWriters.execute {
                            try {
                                ParcelFileDescriptor.AutoCloseOutputStream(pipe[1]).use { it.write(bytes) }
                            } catch (_: IOException) {
                            }
                        }
                    } else {
                        response.putString(C.KEY_RESPONSE_RESULT_JSON, json)
                    }
                }
            }
            is Answer.Error -> {
                response.putBoolean(C.KEY_RESPONSE_OK, false)
                response.putString(C.KEY_ERROR_CODE, answer.code)
                response.putString(C.KEY_ERROR_MESSAGE, answer.message)
            }
        }
        try {
            callback.onResponse(response)
        } catch (_: RemoteException) {
        } finally {
            // In this process the caller reads and closes the very same descriptor; across processes Binder sent a copy.
            // zh-CN: 同进程时调用方读取并关闭同一个描述符; 跨进程时 Binder 发送的是副本.
            if (callback !is IDebugHostCallback.Stub) readSide.closeQuietly()
        }
    }

    // Model types. zh-CN: 模型类型.

    private enum class Script(val text: String, val executable: Set<Int>, private val steps: List<Step>) {
        DEMO(DEMO_TEXT, setOf(1, 2, 3, 4, 5, 7, 9, 10), listOf(1, 2, 3, 4, 5, 9).map { Step(it, false) } + Step(7, true) + Step(10, false)),
        LOOP(LOOP_TEXT, setOf(1, 3, 4), emptyList()),
        THROWS(THROWS_TEXT, setOf(1, 2, 3, 4), listOf(1, 2, 3, 4).map { Step(it, false) });

        /** LOOP runs line 1, then lines 3 and 4 forever. zh-CN: LOOP 先执行第 1 行, 然后无限交替执行第 3, 4 行. */
        fun stepAt(pc: Int): Step? = if (this == LOOP) Step(if (pc == 0) 1 else if (pc % 2 == 1) 3 else 4, false) else steps.getOrNull(pc)

        companion object {
            fun of(name: String): Script = when {
                "throws" in name -> THROWS
                "loop" in name -> LOOP
                else -> DEMO
            }
        }
    }

    private class Step(val line: Int, val inWork: Boolean) {
        val depth: Int get() = if (inWork) 1 else 0
    }

    private enum class Mode { CONTINUE, NEXT, STEP_IN, STEP_OUT }

    private class Stop(val reason: String, val epoch: Int, val exception: String?, val breakMode: String?)

    private class Breakpoint(val id: Int, var line: Int) {
        var verified = false
        var condition: String? = null
        var hitCondition: String? = null
        var logMessage: String? = null
        var message: String? = null
        var reason: String? = null
        var hits = 0
    }

    private class SessionState(val id: Int) {
        val breakpoints = LinkedHashMap<String, List<Breakpoint>>()
        val filters = LinkedHashSet<String>()
    }

    private class Waiter(val session: SessionState, val call: Call, val reply: (Answer) -> Unit, val deadline: Long)

    private inner class Target(
        val id: String,
        val name: String,
        val script: Script,
        val path: String?,
        val sourceReference: Int,
        content: String?,
        val engine: String,
    ) {
        val text: String = content ?: script.text
        val threadId = nextThread++
        val startTime = System.currentTimeMillis()
        val ui = name.startsWith("ui-")
        val keys: Set<String> = setOfNotNull(
            "$KEY_REFERENCE${sourceReference}".takeIf { sourceReference > 0 },
            path?.let { "$KEY_PATH$it" },
            "$KEY_NAME$name",
        )
        var state = C.TARGET_STATE_HELD
        var holdReason: String? = C.HOLD_REASON_LAUNCH
        var controller: Int? = null
        var clientName: String? = null
        var threadAnnounced = false
        var stopOnEntry = false
        var stopAllThreads = true
        var uiTimeoutMs = C.DEFAULT_UI_THREAD_PAUSE_TIMEOUT_MS
        var pc = 0
        var stop: Stop? = null
        var epoch = 0
        var resuming = false
        var count = 1L
        val items = MutableList(ITEM_COUNT) { (it * it).toLong() }
        var objName = "probe"
        var ticks = 0L

        /** Roadmap P3.8. zh-CN: 路线图 P3.8. */
        var parentId: String? = null
        var nodeChildTargets = false
        var merged = false
        var debugChildScripts = true
        var childSessions = false

        fun stepAt(pc: Int): Step? = script.stepAt(pc)

        val inWork: Boolean get() = stepAt(pc)?.inWork == true
    }

    private sealed interface Value {
        data class Num(val value: Long) : Value
        data class Str(val value: String) : Value
        data class Ref(val label: String, val reference: Int, val named: Int?, val indexed: Int?) : Value
        data object Undefined : Value

        /** A script getter in a variables listing (Q56: never called). zh-CN: 变量列表里的脚本 getter (Q56: 从不调用). */
        data object Getter : Value
    }

    private val Value.display: String
        get() = when (this) {
            is Value.Num -> value.toString()
            is Value.Str -> "\"$value\""
            is Value.Ref -> label
            Value.Undefined -> "undefined"
            Value.Getter -> "[Getter]"
        }

    private val Value.plain: String get() = if (this is Value.Str) value else display

    private val Value.truthy: Boolean
        get() = when (this) {
            is Value.Num -> value != 0L
            is Value.Str -> value.isNotEmpty()
            is Value.Ref -> true
            Value.Undefined, Value.Getter -> false
        }

    /**
     * Writes [value] under [key] with its type, children and truncation (values longer than MAX_VALUE_BYTES).
     * zh-CN: 把 [value] 写到 [key] 下, 带上类型, 子项与截断标记 (超过 MAX_VALUE_BYTES 的值).
     */
    private fun JsonObjectBuilder.putValue(value: Value, key: String) {
        val display = value.display
        val bytes = display.encodeToByteArray()
        if (bytes.size > C.MAX_VALUE_BYTES) {
            put(key, bytes.copyOf(C.MAX_VALUE_BYTES).decodeToString().trimEnd(Char(0xFFFD)))
            put(F.VALUE_TRUNCATED, true)
        } else {
            put(key, display)
        }
        put(
            F.TYPE,
            when (value) {
                is Value.Num -> "number"
                is Value.Str -> "string"
                is Value.Ref -> "object"
                Value.Undefined -> "undefined"
                Value.Getter -> "function"
            },
        )
        if (value is Value.Ref) {
            put(F.VARIABLES_REFERENCE, value.reference)
            value.named?.let { put(F.NAMED_VARIABLES, it) }
            value.indexed?.let { put(F.INDEXED_VARIABLES, it) }
        }
    }

    private class Failure(val code: String, override val message: String) : RuntimeException(message)

    private fun fail(code: String, message: String): Nothing = throw Failure(code, message)

    private fun ok(body: JsonObjectBuilder.() -> Unit = {}): Answer = Answer.Result(buildJsonObject(body))

    private fun sourceKey(source: JsonObject): String? {
        source.int(F.SOURCE_REFERENCE)?.takeIf { it > 0 }?.let { return "$KEY_REFERENCE$it" }
        if (C.FEATURE_SOURCE_NAMES in features) {
            source.string(F.SOURCE_NAME)?.takeIf { it.isNotEmpty() }?.let { return if (it.startsWith('/')) "$KEY_PATH$it" else "$KEY_NAME$it" }
        }
        source.string(F.PATH)?.takeIf { it.isNotEmpty() }?.let { return "$KEY_PATH$it" }
        return source.string(F.NAME)?.takeIf { it.isNotEmpty() }?.let { "$KEY_NAME$it" }
    }

    private fun hitMatches(condition: String, hits: Int): Boolean? {
        val match = HIT_CONDITION.matchEntire(condition.replace(" ", "")) ?: return null
        val limit = match.groupValues[2].toIntOrNull() ?: return null
        return when (match.groupValues[1]) {
            "", ">=" -> hits >= limit
            ">" -> hits > limit
            "==" -> hits == limit
            "<" -> hits < limit
            "<=" -> hits <= limit
            "%" -> limit > 0 && hits % limit == 0
            else -> null
        }
    }

    private fun kotlinx.serialization.json.JsonElement.text(): String? =
        (this as? kotlinx.serialization.json.JsonPrimitive)?.takeIf { it.isString }?.content

    companion object {

        /** The longest wait of a Node.js launch, as in the host (Q53). zh-CN: Node.js 启动最长的等待, 与宿主相同 (Q53). */
        const val MAX_NODE_WAIT_MS = 600_000L

        const val DEMO_NAME = "demo.js"

        const val LOOP_NAME = "loop.js"

        const val UI_LOOP_NAME = "ui-loop.js"

        const val THROWS_NAME = "throws.js"

        /** The script running from the start, uncontrolled, for attach. zh-CN: 一开始就在运行, 无人控制的脚本, 供 attach 使用. */
        const val BACKGROUND_NAME = "background-loop.js"

        /**
         * AutoJs6's default script directory as editors write it; only a name in the model, no file is read.
         * zh-CN: 编辑器写出的 AutoJs6 默认脚本目录; 只是模型里的名字, 不读任何文件.
         */
        @SuppressLint("SdCardPath")
        const val SCRIPTS_DIR = "/sdcard/Scripts"

        const val BUILTIN_NAME = "init.js"

        const val BUILTIN_REFERENCE = 900

        const val GLOBAL_COUNT = 1500

        const val ITEM_COUNT = 250

        val DEMO_TEXT = """
            var count = 1;
            var items = [];
            for (var i = 0; i < 250; i++) items.push(i * i);
            var obj = { name: "probe", get lazy() { return count * 10; } };
            console.log("start");
            function work(n) {
                return n * 2;
            }
            count = work(count);
            console.log("done " + count);
        """.trimIndent()

        val LOOP_TEXT = """
            var ticks = 0;
            while (true) {
                ticks++;
                sleep(100);
            }
        """.trimIndent()

        val THROWS_TEXT = """
            var value = undefined;
            console.log("before");
            var size = value.size;
            console.log("unreachable");
        """.trimIndent()

        const val THROWS_ERROR = "TypeError: Cannot read property \"size\" from undefined"

        val ALL_CONTEXTS: Set<String> = setOf(
            C.EVALUATE_CONTEXT_WATCH, C.EVALUATE_CONTEXT_HOVER, C.EVALUATE_CONTEXT_REPL, C.EVALUATE_CONTEXT_CLIPBOARD,
        )

        val DEFAULT_METHODS: Set<String> = C.METHODS - C.RESERVED_METHODS

        val DEFAULT_FEATURES: Set<String> = setOf(
            C.FEATURE_CONDITIONAL_BREAKPOINTS, C.FEATURE_HIT_CONDITIONAL_BREAKPOINTS, C.FEATURE_LOG_POINTS,
            C.FEATURE_BREAKPOINT_LOCATIONS, C.FEATURE_EXCEPTION_INFO, C.FEATURE_SET_VARIABLE, C.FEATURE_COMPLETIONS,
            C.FEATURE_LOADED_SOURCES, C.FEATURE_JUST_MY_CODE, C.FEATURE_UI_THREAD_PAUSE, C.FEATURE_NODE_LAUNCH,
            C.FEATURE_CHILD_SESSIONS, C.FEATURE_SOURCE_NAMES, C.FEATURE_NODE_CHILD_TARGETS,
        )

        private val EMPTY = JsonObject(emptyMap())

        private const val TICK_MS = 50L

        private const val DEFAULT_WAIT_MS = 30_000L

        private const val FIRST_CONTENT_REFERENCE = 1000

        private const val MAX_REPEAT = 100_000

        private const val FRAME_SLOTS = 10
        private const val FRAME_SCRIPT = 1
        private const val FRAME_WORK = 2
        private const val FRAME_BUILTIN = 3

        private const val REFERENCE_SLOTS = 100
        private const val REF_LOCALS = 10
        private const val REF_GLOBALS = 11
        private const val REF_ITEMS = 12
        private const val REF_OBJ = 13
        private const val REF_WORK_LOCALS = 14

        private const val KEY_REFERENCE = "ref:"
        private const val KEY_PATH = "path:"
        private const val KEY_NAME = "name:"

        private const val MIME_JAVASCRIPT = "text/javascript"

        private const val BUILTIN_TEXT = "// AutoJs6 built-in module (scripted stand-in)\nmodule.exports = {};\n"

        // Android's ICU patterns need `]` and `}` escaped outside a class. zh-CN: Android 的 ICU 正则要求字符类之外的 `]` 与 `}` 转义.
        private val HOVER_PATH = Regex("""^[A-Za-z_$][\w$]*(\.[A-Za-z_$][\w$]*|\[\d+\])*$""")
        private val LOOPING = Regex("""\bwhile\b|\bfor\s*\(""")
        private val BINARY = Regex("""^(.+?)\s+([+*-])\s+(.+)$""")
        private val INTEGER = Regex("""^-?\d+$""")
        private val STRING = Regex("""^"([^"]*)"$""")
        private val REPEAT = Regex("""^repeat\((\d{1,9})\)$""")
        private val GLOBAL = Regex("""^g(\d{4})$""")
        private val ITEM = Regex("""^items\[(\d{1,6})\]$""")
        private val ITEM_NAME = Regex("""^\[\d{1,6}\]$""")
        private val WORK = Regex("""^work\((.+)\)$""")
        private val IDENTIFIER = Regex("""^[A-Za-z_$][\w$]*$""")
        private val TOKEN_TAIL = Regex("""[A-Za-z_$][\w$]*(\.[\w$]*)*$""")
        private val PLACEHOLDER = Regex("""\{([^}]*)\}""")
        private val HIT_CONDITION = Regex("""^(>=|<=|==|>|<|%)?(\d{1,9})$""")

        private fun globalName(index: Int) = "g" + index.toString().padStart(4, '0')

        private fun readAll(fd: ParcelFileDescriptor, payloadBytes: Long): String =
            ParcelFileDescriptor.AutoCloseInputStream(fd).use { input ->
                if (payloadBytes < 0) {
                    input.readBytes().decodeToString()
                } else {
                    val buffer = ByteArray(payloadBytes.toInt())
                    var offset = 0
                    while (offset < buffer.size) {
                        val read = input.read(buffer, offset, buffer.size - offset)
                        if (read < 0) throw IOException("the pipe ended early")
                        offset += read
                    }
                    buffer.decodeToString()
                }
            }

        private fun ParcelFileDescriptor?.closeQuietly() {
            try {
                this?.close()
            } catch (_: IOException) {
            }
        }

    }

}
