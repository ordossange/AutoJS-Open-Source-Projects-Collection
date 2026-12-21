package org.shanling.richauto.external

import android.content.Context
import android.content.Intent
import org.shanling.richauto.AutoJs
import org.shanling.richauto.execution.ExecutionConfig
import org.shanling.richauto.model.script.PathChecker
import org.shanling.richauto.script.JavaScriptFileSource
import org.shanling.richauto.script.ScriptSource
import org.shanling.richauto.script.SequenceScriptSource
import org.shanling.richauto.script.StringScriptSource
import org.shanling.richauto.util.WorkingDirectoryUtils
import org.json.JSONException
import org.json.JSONObject
import java.io.File

/**
 * Created by Stardust on Apr 1, 2017.
 * Modified by SuperMonster003 as of Mar 25, 2023.
 * Transformed by SuperMonster003 on Mar 25, 2023.
 */
object ScriptIntents {

    const val EXTRA_KEY_PATH = "path"
    const val EXTRA_KEY_PRE_EXECUTE_SCRIPT = "script"
    const val EXTRA_KEY_LOOP_TIMES = "loop"
    const val EXTRA_KEY_LOOP_INTERVAL = "interval"
    const val EXTRA_KEY_DELAY = "delay"
    const val EXTRA_KEY_JSON = "json"
    const val EXTRA_KEY_NAME = "name"

    @JvmStatic
    fun isTaskerJsonObjectValid(json: JSONObject) = json.has(EXTRA_KEY_PATH) || json.has(EXTRA_KEY_PRE_EXECUTE_SCRIPT)

    @JvmStatic
    fun handleIntent(context: Context?, intent: Intent) {
        var path = getPath(intent)
        var script = intent.getStringExtra(EXTRA_KEY_PRE_EXECUTE_SCRIPT)
        var name = intent.getStringExtra(EXTRA_KEY_NAME)

        if (intent.hasExtra(EXTRA_KEY_JSON)) {
            try {
                JSONObject(intent.getStringExtra(EXTRA_KEY_JSON)!!).let {
                    if (it.has(EXTRA_KEY_PATH)) {
                        path = it[EXTRA_KEY_PATH] as String
                    }
                    if (it.has(EXTRA_KEY_PRE_EXECUTE_SCRIPT)) {
                        script = it[EXTRA_KEY_PRE_EXECUTE_SCRIPT] as String
                    }
                    if (it.has(EXTRA_KEY_NAME)) {
                        name = it[EXTRA_KEY_NAME] as String
                    }
                }
            } catch (e: JSONException) {
                /* Ignored. */
            }
        }
        ExecutionConfig().let { config ->
            config.apply {
                delay = intent.getLongExtra(EXTRA_KEY_DELAY, 0)
                loopTimes = intent.getIntExtra(EXTRA_KEY_LOOP_TIMES, 1)
                interval = intent.getLongExtra(EXTRA_KEY_LOOP_INTERVAL, 0)
                config.workingDirectory = WorkingDirectoryUtils.path
                setArgument("intent", intent)
            }
            var source: ScriptSource? = null
            when {
                path == null && script != null -> {
                    // 只有脚本内容，没有路径
                    val scriptName = name ?: "IntentScript"
                    source = StringScriptSource(scriptName, script)
                }
                path != null && PathChecker(context).checkAndToastError(path) -> {
                    JavaScriptFileSource(path).let { fss: JavaScriptFileSource ->
                        source = script?.let { 
                            // 有预执行脚本
                            val preScriptName = name ?: "PreExecuteScript"
                            SequenceScriptSource(fss.name, StringScriptSource(preScriptName, it), fss) 
                        } ?: fss
                    }
                    File(path!!).parent?.let { config.workingDirectory = it }
                }
            }
            source?.let { AutoJs.instance.scriptEngineService.execute(it, config) }
        }
    }

    private fun getPath(intent: Intent) = intent.data?.path ?: intent.getStringExtra(EXTRA_KEY_PATH)

}