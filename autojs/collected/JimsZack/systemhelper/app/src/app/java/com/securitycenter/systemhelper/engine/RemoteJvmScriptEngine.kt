package com.securitycenter.systemhelper.engine

import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourceExecutionControl
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourceExecutionSink
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourcePublicDiagnosticFormatter
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourcePublicDiagnosticPolicy
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourcePublicObservationFormatter
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourcePublicObservationPolicy
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourceUserExperiencePolicy
import com.securitycenter.systemhelper.core.plugin.jvm.JvmSourceUserFacingException
import com.securitycenter.systemhelper.core.plugin.jvm.RemoteJvmScriptResult
import com.securitycenter.systemhelper.core.plugin.jvm.RemoteJvmSourceException
import com.securitycenter.systemhelper.core.plugin.jvm.RemoteJvmSourceHost
import com.securitycenter.systemhelper.execution.ExecutionConfig
import com.securitycenter.systemhelper.runtime.api.Console
import com.securitycenter.systemhelper.script.JvmFileSource
import org.autojs.plugin.jvmsource.api.JvmDiagnosticSeverity
import org.autojs.plugin.jvmsource.api.JvmSourceDiagnostic
import org.autojs.plugin.jvmsource.api.JvmSourceObservation
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference

/**
 * Host-only facade. User bytecode is compiled and loaded by the provider worker; this engine never
 * receives generated artifacts or performs in-process dynamic code loading.
 */
class RemoteJvmScriptEngine internal constructor(
    private val host: RemoteJvmSourceHost,
    private val console: Console,
) : ScriptEngine.AbstractScriptEngine<JvmFileSource>() {
    private val active = AtomicReference<JvmSourceExecutionControl?>()
    private val stopping = AtomicBoolean(false)

    override fun put(name: String, value: Any?) = Unit

    override fun init() {
        check(!isDestroyed && !stopping.get()) { "Remote JVM script engine is stopped" }
    }

    override fun execute(scriptSource: JvmFileSource): Any {
        check(!isDestroyed && !stopping.get()) { "Remote JVM script engine is stopped" }
        val control = JvmSourceExecutionControl()
        check(active.compareAndSet(null, control)) { "Remote JVM script engine already has an active execution" }
        if (stopping.get()) {
            active.compareAndSet(control, null)
            control.close()
            error("Remote JVM script engine is stopped")
        }
        return try {
            val argsJson = try {
                executionArgumentsJson()
            } catch (_: IllegalArgumentException) {
                throw JvmSourceUserFacingException(JvmSourceUserExperiencePolicy.invalidArguments())
            }
            host.execute(scriptSource, control, ConsoleSink(), argsJson)
        } catch (error: RemoteJvmSourceException) {
            // ScriptEngineService is a user-facing boundary. Do not surface the internal cause
            // chain: transport failures may contain component, Binder, UID/PID, or path details.
            throw error.toUserFacingException()
        } catch (error: JvmSourceUserFacingException) {
            throw error
        } catch (_: RuntimeException) {
            // selectedComponent, snapshot, and adapter implementations are outside the stable UX
            // contract. Their arbitrary messages must not become user-visible diagnostics.
            throw JvmSourceUserFacingException(JvmSourceUserExperiencePolicy.hostUnavailable())
        } finally {
            active.compareAndSet(control, null)
        }
    }

    override fun forceStop() {
        stopping.set(true)
        active.get()?.close()
    }

    @Synchronized
    override fun destroy() {
        if (isDestroyed) return
        forceStop()
        host.close()
        super.destroy()
    }

    private fun executionArgumentsJson(): String = when (val config = getTag(ExecutionConfig.tag)) {
        null -> JvmExecutionArgumentMapper.encode(emptyMap<String, Any?>())
        is ExecutionConfig -> JvmExecutionArgumentMapper.encode(config.arguments)
        else -> throw IllegalArgumentException(
            "JVM source execution config tag has unsupported type ${config.javaClass.name}",
        )
    }

    /**
     * Publishes as the execution progresses instead of only on success: a compilation failure must
     * still show its ECJ diagnostics, otherwise the user only sees a stable error code.
     * zh-CN: 按执行过程发布而非仅成功时发布, 否则编译失败只剩一个错误码, 看不到 ECJ 报错.
     */
    private inner class ConsoleSink : JvmSourceExecutionSink {
        override fun publishDiagnostics(diagnostics: List<JvmSourceDiagnostic>) {
            diagnostics.forEach { diagnostic ->
                val projected = JvmSourcePublicDiagnosticPolicy.project(diagnostic)
                val message = JvmSourcePublicDiagnosticFormatter.format(projected)
                when (projected.severity) {
                    JvmDiagnosticSeverity.INFO -> console.info(message)
                    JvmDiagnosticSeverity.WARNING -> console.warn(message)
                    JvmDiagnosticSeverity.ERROR -> console.error(message)
                }
            }
        }

        override fun publishOutput(stdout: String, stderr: String) {
            if (stdout.isNotEmpty()) console.log(stdout)
            if (stderr.isNotEmpty()) console.error(stderr)
        }

        override fun publishObservation(observation: JvmSourceObservation) {
            console.info(
                JvmSourcePublicObservationFormatter.format(
                    JvmSourcePublicObservationPolicy.project(observation),
                ),
            )
        }
    }
}
