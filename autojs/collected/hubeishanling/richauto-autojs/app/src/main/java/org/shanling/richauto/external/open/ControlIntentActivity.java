package org.shanling.richauto.external.open;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;

import org.shanling.richauto.AutoJs;
import org.shanling.richauto.engine.ScriptEngine;
import org.shanling.richauto.execution.ExecutionConfig;
import org.shanling.richauto.execution.ScriptExecution;
import org.shanling.richauto.script.JavaScriptFileSource;
import org.shanling.richauto.script.ScriptSource;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.util.Collection;
import java.util.Set;

/**
 * RichAuto 控制接口Activity
 * 用于处理脚本的启动、停止和查询状态等控制操作
 * 
 * 使用方式：
 * 1. 停止所有脚本：
 *    adb shell am start -n org.richauto.autojs6/.external.open.ControlIntentActivity --es action "stop_all"
 * 
 * 2. 启动指定脚本：
 *    adb shell am start -n org.richauto.autojs6/.external.open.ControlIntentActivity --es action "run_script" --es script_path "/sdcard/script.js"
 * 
 * 3. 查询运行状态：
 *    adb shell am start -n org.richauto.autojs6/.external.open.ControlIntentActivity --es action "query_status"
 *    结果会输出到 Logcat，tag 为 "RichAutoControl"
 */
public class ControlIntentActivity extends Activity {

    private static final String TAG = "RichAutoControl";
    private static final String EXTRA_ACTION = "action";
    private static final String EXTRA_SCRIPT_PATH = "script_path";
    private static final String ACTION_STOP_ALL = "stop_all";
    private static final String ACTION_RUN_SCRIPT = "run_script";
    private static final String ACTION_QUERY_STATUS = "query_status";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            handleIntent(getIntent());
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "Error handling intent: " + e.getMessage());
        }
        finish();
    }

    private void handleIntent(Intent intent) {
        String action = intent.getStringExtra(EXTRA_ACTION);
        
        if (action == null) {
            Log.e(TAG, "No action specified");
            return;
        }

        Log.d(TAG, "Received action: " + action);

        switch (action) {
            case ACTION_STOP_ALL:
                handleStopAll();
                break;
            case ACTION_RUN_SCRIPT:
                handleRunScript(intent);
                break;
            case ACTION_QUERY_STATUS:
                handleQueryStatus();
                break;
            default:
                Log.e(TAG, "Unknown action: " + action);
                break;
        }
    }

    /**
     * 停止所有正在运行的脚本
     */
    private void handleStopAll() {
        try {
            int count = AutoJs.getInstance().getScriptEngineService().stopAll();
            Log.i(TAG, "STOP_ALL_RESULT: " + count);
            System.out.println("RICHAUTO_STOP_ALL_RESULT:" + count);
            
            // 注意：不需要延迟查询状态
            // ScriptEngineService 会在引擎真正移除时自动广播 STATUS_UPDATE 事件
        } catch (Exception e) {
            Log.e(TAG, "Error stopping scripts: " + e.getMessage());
            System.out.println("RICHAUTO_STOP_ALL_ERROR:" + e.getMessage());
        }
    }

    /**
     * 运行指定路径的脚本
     */
    private void handleRunScript(Intent intent) {
        try {
            String scriptPath = intent.getStringExtra(EXTRA_SCRIPT_PATH);
            
            if (scriptPath == null || scriptPath.isEmpty()) {
                Log.e(TAG, "No script path specified");
                System.out.println("RICHAUTO_RUN_SCRIPT_ERROR:No script path specified");
                return;
            }

            File scriptFile = new File(scriptPath);
            if (!scriptFile.exists()) {
                Log.e(TAG, "Script file not found: " + scriptPath);
                System.out.println("RICHAUTO_RUN_SCRIPT_ERROR:Script file not found: " + scriptPath);
                return;
            }

            JavaScriptFileSource source = new JavaScriptFileSource(scriptFile);
            ExecutionConfig config = new ExecutionConfig();
            
            ScriptExecution execution = AutoJs.getInstance()
                    .getScriptEngineService()
                    .execute(source, config);
            
            if (execution != null) {
                Log.i(TAG, "RUN_SCRIPT_RESULT: Script started successfully - " + scriptPath + " [ID: " + execution.getId() + "]");
                System.out.println("RICHAUTO_RUN_SCRIPT_RESULT:" + execution.getId() + "," + scriptPath);
            } else {
                Log.e(TAG, "Failed to start script: " + scriptPath);
                System.out.println("RICHAUTO_RUN_SCRIPT_ERROR:Failed to start script: " + scriptPath);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error running script: " + e.getMessage());
            System.out.println("RICHAUTO_RUN_SCRIPT_ERROR:" + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 查询当前脚本运行状态
     */
    private void handleQueryStatus() {
        try {
            Collection<ScriptExecution> executions = AutoJs.getInstance()
                    .getScriptEngineService()
                    .getScriptExecutions();
            
            Set<ScriptEngine<? extends ScriptSource>> engines = AutoJs.getInstance()
                    .getScriptEngineService()
                    .getEngines();

            JSONObject status = new JSONObject();
            status.put("running_count", executions.size());
            status.put("engine_count", engines.size());

            JSONArray scripts = new JSONArray();
            for (ScriptExecution execution : executions) {
                JSONObject scriptInfo = new JSONObject();
                scriptInfo.put("id", execution.getId());
                
                ScriptSource source = execution.getSource();
                if (source != null) {
                    scriptInfo.put("name", source.getName());
                    scriptInfo.put("path", source.toString());
                }
                
                ScriptEngine<? extends ScriptSource> engine = execution.getEngine();
                if (engine != null) {
                    scriptInfo.put("engine_id", engine.getId());
                }
                
                scripts.put(scriptInfo);
            }
            status.put("scripts", scripts);

            String result = status.toString();
            Log.i(TAG, "QUERY_STATUS_RESULT: " + result);
            System.out.println("RICHAUTO_QUERY_STATUS_RESULT:" + result);
        } catch (Exception e) {
            Log.e(TAG, "Error querying status: " + e.getMessage());
            System.out.println("RICHAUTO_QUERY_STATUS_ERROR:" + e.getMessage());
        }
    }
}



