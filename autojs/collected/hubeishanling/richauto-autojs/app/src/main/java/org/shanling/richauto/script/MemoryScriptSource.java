package org.shanling.richauto.script;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.shanling.richauto.engine.module.ScriptRegistry;

import java.io.Reader;
import java.io.StringReader;

/**
 * 内存脚本源 - 从 ScriptRegistry 加载脚本
 * 支持从加密的插件包或其他内存注册器中加载脚本
 */
public class MemoryScriptSource extends JavaScriptSource {

    private static final String TAG = "MemoryScriptSource";
    
    private final String mPath;
    private final ScriptRegistry mRegistry;
    private String mScript;

    /**
     * 创建内存脚本源
     * 
     * @param path 脚本路径（如 "main.js" 或 "lib/utils.js"）
     * @param registry 脚本注册器
     */
    public MemoryScriptSource(@NonNull String path, @NonNull ScriptRegistry registry) {
        super(extractScriptName(path));
        this.mPath = normalizePath(path);
        this.mRegistry = registry;
        
        Log.d(TAG, "创建内存脚本源: path=" + mPath);
    }

    @NonNull
    @Override
    public String getScript() {
        if (mScript == null) {
            Log.d(TAG, "从 registry 加载脚本: " + mPath);
            mScript = mRegistry.getDecryptedScript(mPath);
            if (mScript == null) {
                String error = "无法从内存加载脚本: " + mPath;
                Log.e(TAG, error);
                throw new RuntimeException(error);
            }
            Log.d(TAG, "脚本加载成功，长度: " + mScript.length());
        }
        return mScript;
    }

    @Nullable
    @Override
    public Reader getScriptReader() {
        return new StringReader(getScript());
    }
    
    /**
     * 获取脚本路径
     */
    public String getPath() {
        return mPath;
    }
    
    /**
     * 获取 ScriptRegistry
     */
    public ScriptRegistry getRegistry() {
        return mRegistry;
    }

    @NonNull
    @Override
    public String toString() {
        return "memory:///" + mPath;
    }

    /**
     * 规范化路径
     * - 移除 "memory://" 前缀
     * - 移除前导斜杠
     * - 自动添加 .js 扩展名（如果缺失）
     */
    private static String normalizePath(String path) {
        String normalized = path;
        
        // 移除 memory:// 前缀
        if (normalized.startsWith("memory://")) {
            normalized = normalized.substring("memory://".length());
        }
        
        // 移除前导斜杠
        while (normalized.startsWith("/")) {
            normalized = normalized.substring(1);
        }
        
        // 自动添加 .js 扩展名
        if (!normalized.toLowerCase().endsWith(".js") && 
            !normalized.toLowerCase().endsWith(".json")) {
            normalized = normalized + ".js";
        }
        
        return normalized;
    }
    
    /**
     * 从路径中提取脚本名称（不含扩展名）
     */
    private static String extractScriptName(String path) {
        String normalized = normalizePath(path);
        
        // 提取文件名
        int lastSlash = normalized.lastIndexOf('/');
        String fileName = lastSlash >= 0 ? normalized.substring(lastSlash + 1) : normalized;
        
        // 移除扩展名
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0) {
            return fileName.substring(0, lastDot);
        }
        
        return fileName;
    }
}
