package org.shanling.richauto.external;

import android.util.Log;

import org.shanling.richauto.AutoJs;
import org.shanling.richauto.execution.ScriptExecution;
import org.shanling.richauto.execution.ScriptExecutionListener;
import org.shanling.richauto.script.ScriptSource;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Rich Auto 脚本事件广播器
 * 监听脚本启动和停止事件，输出到 logcat 供 batch-control 实时监听
 * 
 * 使用方式（batch-control端）：
 * adb logcat -s RichAutoEvent:I
 * 
 * 输出格式：
 * SCRIPT_START: {"name":"test.js","id":0,"timestamp":1234567890}
 * SCRIPT_STOP: {"name":"test.js","id":0,"timestamp":1234567890}
 */
public class ScriptEventBroadcaster {
    
    private static final String TAG = "RichAutoEvent";
    private static ScriptEventBroadcaster instance;
    
    private final ScriptExecutionListener listener = new ScriptExecutionListener() {
        @Override
        public void onStart(ScriptExecution execution) {
            broadcastScriptStart(execution);
        }

        @Override
        public void onSuccess(ScriptExecution execution, Object result) {
            // 脚本自然结束时，引擎已经完成清理，可以立即广播
            broadcastScriptStop(execution, "success");
        }

        @Override
        public void onException(ScriptExecution execution, Throwable e) {
            // 脚本异常结束时，引擎已经完成清理，可以立即广播
            broadcastScriptStop(execution, "error");
        }
    };
    
    private ScriptEventBroadcaster() {
        // 私有构造函数
    }
    
    public static synchronized ScriptEventBroadcaster getInstance() {
        if (instance == null) {
            instance = new ScriptEventBroadcaster();
        }
        return instance;
    }
    
    /**
     * 注册事件监听器
     */
    public void register() {
        try {
            AutoJs.getInstance().getScriptEngineService()
                    .registerGlobalScriptExecutionListener(listener);
            Log.i(TAG, "EVENT_BROADCASTER_REGISTERED");
        } catch (Exception e) {
            Log.e(TAG, "Failed to register event broadcaster: " + e.getMessage());
        }
    }
    
    /**
     * 取消注册事件监听器
     */
    public void unregister() {
        try {
            AutoJs.getInstance().getScriptEngineService()
                    .unregisterGlobalScriptExecutionListener(listener);
            Log.i(TAG, "EVENT_BROADCASTER_UNREGISTERED");
        } catch (Exception e) {
            Log.e(TAG, "Failed to unregister event broadcaster: " + e.getMessage());
        }
    }
    
    /**
     * 广播脚本启动事件
     */
    private void broadcastScriptStart(ScriptExecution execution) {
        try {
            JSONObject event = new JSONObject();
            event.put("id", execution.getId());
            event.put("timestamp", System.currentTimeMillis());
            
            ScriptSource source = execution.getSource();
            if (source != null) {
                event.put("name", source.getName());
                event.put("path", source.toString());
            }
            
            String eventData = event.toString();
            Log.i(TAG, "SCRIPT_START: " + eventData);
            // System.out.println("AUTOJS6_SCRIPT_START:" + eventData);
        } catch (Exception e) {
            Log.e(TAG, "Error broadcasting script start: " + e.getMessage());
        }
    }
    
    /**
     * 广播脚本停止事件
     */
    private void broadcastScriptStop(ScriptExecution execution, String reason) {
        try {
            JSONObject event = new JSONObject();
            event.put("id", execution.getId());
            event.put("reason", reason);
            event.put("timestamp", System.currentTimeMillis());
            
            ScriptSource source = execution.getSource();
            if (source != null) {
                event.put("name", source.getName());
                event.put("path", source.toString());
            }
            
            String eventData = event.toString();
            Log.i(TAG, "SCRIPT_STOP: " + eventData);
            // System.out.println("AUTOJS6_SCRIPT_STOP:" + eventData);
        } catch (Exception e) {
            Log.e(TAG, "Error broadcasting script stop: " + e.getMessage());
        }
    }
    
    /**
     * 广播当前运行状态（包含详细的脚本列表）
     */
    public void broadcastCurrentStatus() {
        try {
            java.util.Collection<ScriptExecution> executions = 
                AutoJs.getInstance().getScriptEngineService().getScriptExecutions();
            
            java.util.Set engines = AutoJs.getInstance().getScriptEngineService().getEngines();
            
            JSONObject event = new JSONObject();
            event.put("running_count", executions.size());
            event.put("engine_count", engines.size());
            event.put("timestamp", System.currentTimeMillis());
            
            // 添加脚本列表
            JSONArray scripts = new JSONArray();
            for (ScriptExecution execution : executions) {
                JSONObject scriptInfo = new JSONObject();
                scriptInfo.put("id", execution.getId());
                
                ScriptSource source = execution.getSource();
                if (source != null) {
                    scriptInfo.put("name", source.getName());
                    scriptInfo.put("path", source.toString());
                }
                
                if (execution.getEngine() != null) {
                    scriptInfo.put("engine_id", execution.getEngine().getId());
                }
                
                scripts.put(scriptInfo);
            }
            event.put("scripts", scripts);
            
            String eventData = event.toString();
            Log.i(TAG, "STATUS_UPDATE: " + eventData);
            System.out.println("AUTOJS6_STATUS_UPDATE:" + eventData);
        } catch (Exception e) {
            Log.e(TAG, "Error broadcasting status: " + e.getMessage());
        }
    }
}



