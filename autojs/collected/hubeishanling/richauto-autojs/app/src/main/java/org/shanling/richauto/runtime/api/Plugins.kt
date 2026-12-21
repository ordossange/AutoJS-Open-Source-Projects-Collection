package org.shanling.richauto.runtime.api

import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.content.res.Resources
import android.os.IBinder
import android.os.IInterface
import android.os.Parcel
import android.os.RemoteException
import android.util.Log
import org.shanling.richauto.core.plugin.Plugin
import org.shanling.richauto.core.plugin.Plugin.PluginLoadException
import org.shanling.richauto.engine.encryption.AdvancedEncryptionStandard
import org.shanling.richauto.engine.module.MemoryModuleSourceProvider
import org.shanling.richauto.engine.module.ScriptRegistry
import org.shanling.richauto.execution.ExecutionConfig
import org.shanling.richauto.pio.PFiles.copyAssetDir
import org.shanling.richauto.pio.PFiles.deleteRecursively
import org.shanling.richauto.rhino.TopLevelScope
import org.shanling.richauto.script.EncryptedScriptFileHeader
import org.shanling.richauto.util.MD5Utils
import org.mozilla.javascript.ScriptableObject
import org.mozilla.javascript.commonjs.module.provider.SoftCachingModuleScriptProvider
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile

/**
 * Created by SuperMonster003 on Apr 2, 2024.
 * Transformed by SuperMonster003 on Apr 2, 2024.
 */
// @Reference to Auto.js Pro 9.3.11 by SuperMonster003 on Apr 2, 2024.
class Plugins(private val context: Context, private val runtime: PluginRuntime) {

    private val mPluginCacheDir = File(context.cacheDir, "plugin-scripts/")

    private val mPlugins = ConcurrentHashMap<String, Plugin>()

    fun load(packageNameOrPath: String): Plugin {
        // 如果已经加载过，直接返回
        mPlugins[packageNameOrPath]?.let { return it }

        Log.d(TAG, "开始加载插件: $packageNameOrPath")

        // 1. 检查是否是APK文件路径
        val apkFile = File(packageNameOrPath)
        if (apkFile.exists() && apkFile.extension == "apk") {
            Log.d(TAG, "从APK文件加载: ${apkFile.absolutePath}")
            return loadFromApkFile(apkFile, packageNameOrPath)
        }

        // 2. 在plugins目录中查找APK文件
        val pluginSearchDir = File(runtime.pluginSearchDir)
        if (pluginSearchDir.exists()) {
            // 查找 packageName.apk
            val apkInPluginDir = File(pluginSearchDir, "$packageNameOrPath.apk")
            if (apkInPluginDir.exists()) {
                Log.d(TAG, "在插件目录找到APK: ${apkInPluginDir.absolutePath}")
                return loadFromApkFile(apkInPluginDir, packageNameOrPath)
            }

            // 查找包含此名称的APK
            pluginSearchDir.listFiles { file ->
                file.extension == "apk" && file.nameWithoutExtension.contains(packageNameOrPath, ignoreCase = true)
            }?.firstOrNull()?.let { foundApk ->
                Log.d(TAG, "在插件目录找到匹配的APK: ${foundApk.absolutePath}")
                return loadFromApkFile(foundApk, packageNameOrPath)
            }
        }

        // 3. 尝试从已安装的应用加载
        Log.d(TAG, "尝试从已安装应用加载: $packageNameOrPath")
        var packageContext = packages[packageNameOrPath] ?: loadInstalledPackage(packageNameOrPath) ?: throw Resources.NotFoundException(
            "Plugin $packageNameOrPath not found in: APK file, ${pluginSearchDir.absolutePath}, or installed apps"
        )
        packages.putIfAbsent(packageNameOrPath, packageContext)?.let { packageContext = it }

        val lock = Object()
        synchronized(lock) {
            try {
                val plugin = Plugin.load(context, packageContext, runtime, runtime.topLevelScope)
                val scriptCacheDir = getScriptCacheDir(packageNameOrPath)
                copyAssetDir(packageContext.context.assets, plugin.assetsScriptDir, scriptCacheDir.path)
                plugin.mainScriptPath = File(scriptCacheDir, "index.js").path
                bindService(plugin)
                mPlugins[packageNameOrPath] = plugin
                lock.notify()
                return plugin
            } catch (e: Exception) {
                lock.notify()
                throw PluginLoadException(e)
            }
        }
    }

    /**
     * 从APK文件直接加载插件（无需安装）
     * 优先检查新格式（scripts.dat），如果没有则使用传统格式
     */
    private fun loadFromApkFile(apkFile: File, pluginId: String): Plugin {
        return try {
            Log.d(TAG, "解析APK文件: ${apkFile.absolutePath}")
            
            // 优先尝试新格式：加密的scripts.dat文件
            val hasEncryptedScripts = ZipFile(apkFile).use { zipFile ->
                zipFile.getEntry("assets/scripts.dat") != null
            }
            
            if (hasEncryptedScripts) {
                Log.d(TAG, "检测到加密脚本格式")
                return loadFromEncryptedScripts(apkFile, pluginId)
            }
            
            // 回退到传统格式：assets/scripts/目录
            Log.d(TAG, "使用传统scripts目录格式")
            loadFromScriptsDirectory(apkFile, pluginId)
            
        } catch (e: Exception) {
            Log.e(TAG, "从APK加载插件失败", e)
            throw PluginLoadException("Failed to load plugin from APK: ${e.message}")
        }
    }
    
    /**
     * 从加密的scripts.dat加载插件（新格式）
     * 完全不落盘，所有脚本都在内存中解密和执行
     */
    private fun loadFromEncryptedScripts(apkFile: File, pluginId: String): Plugin {
        Log.d(TAG, "从加密数据加载插件（内存模式）")
        
        // 读取scripts.dat
        val (scriptsMap, config, mainScript) = readEncryptedScripts(apkFile)
        if (scriptsMap.isEmpty()) {
            throw PluginLoadException("scripts.dat中没有脚本数据")
        }
        
        Log.d(TAG, "读取到 ${scriptsMap.size} 个加密脚本")
        
        // 使用配置生成密钥（与打包时一致）
        val key = MD5Utils.md5(config.packageName + config.version + config.mainScript)
        val iv = MD5Utils.md5(config.pluginName + config.author).take(16)
        
        Log.d(TAG, "解密密钥: key=${key.take(8)}..., iv=$iv")
        
        // 创建加密脚本注册器（内存中管理）
        val pluginRegistry = EncryptedScriptRegistry(scriptsMap, key, iv, runtime)
        
        // 将 pluginRegistry 注入到全局作用域，使脚本可以通过 $registry 访问
        try {
            val global = runtime.topLevelScope
            ScriptableObject.putProperty(global, "\$registry", pluginRegistry)
            Log.d(TAG, "已将 pluginRegistry 注入到全局作用域: \$registry")
        } catch (e: Exception) {
            Log.w(TAG, "无法注入 \$registry 到全局作用域: ${e.message}")
        }
        
        // 验证主脚本存在
        val decryptedMain = pluginRegistry.getDecryptedScript(mainScript)
        if (decryptedMain == null) {
            Log.e(TAG, "主脚本解密失败: $mainScript")
            Log.e(TAG, "可用脚本: ${scriptsMap.keys.joinToString()}")
            throw PluginLoadException("主脚本不存在或解密失败: $mainScript")
        }
        
        Log.d(TAG, "主脚本解密成功: $mainScript (${decryptedMain.length} 字符)")
        
        val fakeApplicationInfo = ApplicationInfo().apply {
            packageName = config.packageName
            sourceDir = "memory://"
        }
        
        val pluginPackage = Plugin.Package(context, fakeApplicationInfo, false)
        val plugin = Plugin(pluginRegistry, pluginPackage).apply {
            // 使用虚拟路径
            mainScriptPath = "memory:///$mainScript"
        }
        
        // 注册内存模块提供器到运行时
        pluginRegistry.registerMemoryModuleProvider()
        
        mPlugins[pluginId] = plugin
        Log.d(TAG, "加密插件加载成功（完全内存模式）: $mainScript")
        return plugin
    }
    
    /**
     * 读取加密的脚本数据
     * 返回: Triple(scriptsMap, encryptionConfig, mainScript)
     */
    private fun readEncryptedScripts(apkFile: File): Triple<Map<String, ByteArray>, EncryptionConfig, String> {
        val result = mutableMapOf<String, ByteArray>()
        var config = EncryptionConfig("", "", "", "", "")
        var mainScript = "index.js"
        
        ZipFile(apkFile).use { zipFile ->
            val entry = zipFile.getEntry("assets/scripts.dat")
            if (entry == null) {
                Log.w(TAG, "未找到 assets/scripts.dat")
                return Triple(emptyMap(), config, mainScript)
            }
            
            zipFile.getInputStream(entry).use { input ->
                // 读魔数
                val magic = ByteArray(4)
                readFully(input, magic)
                if (!magic.contentEquals(byteArrayOf(0x41, 0x4A, 0x36, 0x00))) {
                    Log.w(TAG, "scripts.dat魔数不匹配: ${magic.contentToString()}")
                    return Triple(emptyMap(), config, mainScript)
                }
                
                // 读版本
                val version = input.read()
                Log.d(TAG, "scripts.dat版本: $version")
                
                // 读配置信息（用于生成密钥）
                val packageName = readString(input)
                val versionStr = readString(input)
                val pluginName = readString(input)
                val author = readString(input)
                mainScript = readString(input)
                
                config = EncryptionConfig(packageName, versionStr, pluginName, author, mainScript)
                Log.d(TAG, "配置: packageName=$packageName, version=$versionStr, pluginName=$pluginName, author=$author, mainScript=$mainScript")
                
                // 读文件数
                val fileCount = readInt(input)
                Log.d(TAG, "文件数: $fileCount")
                
                // 读每个文件
                repeat(fileCount) {
                    val path = readString(input)
                    val dataSize = readInt(input)
                    val data = ByteArray(dataSize)
                    // 必须完整读取！
                    readFully(input, data)
                    result[path] = data
                    Log.d(TAG, "读取脚本: path=$path, dataSize=$dataSize, bytesRead=${data.size}")
                }
            }
        }
        
        Log.d(TAG, "共读取 ${result.size} 个脚本文件")
        Log.d(TAG, "脚本列表: ${result.keys.joinToString()}")
        
        return Triple(result, config, mainScript)
    }
    
    /**
     * 加密配置
     */
    private data class EncryptionConfig(
        val packageName: String,
        val version: String,
        val pluginName: String,
        val author: String,
        val mainScript: String
    )
    
    private fun readString(input: java.io.InputStream): String {
        val length = readInt(input)
        val bytes = ByteArray(length)
        // 必须完整读取！input.read(bytes) 不保证一次读取完整
        readFully(input, bytes)
        return String(bytes, Charsets.UTF_8)
    }
    
    /**
     * 完整读取指定长度的字节数据
     * InputStream.read(byte[]) 不保证一次读取完整，必须循环读取
     */
    private fun readFully(input: java.io.InputStream, bytes: ByteArray) {
        var offset = 0
        var remaining = bytes.size
        
        while (remaining > 0) {
            val bytesRead = input.read(bytes, offset, remaining)
            if (bytesRead == -1) {
                throw java.io.EOFException("Unexpected end of stream: expected ${bytes.size} bytes, got only $offset bytes")
            }
            offset += bytesRead
            remaining -= bytesRead
        }
    }
    
    private fun readInt(input: java.io.InputStream): Int {
        val b1 = input.read()
        val b2 = input.read()
        val b3 = input.read()
        val b4 = input.read()
        return (b1 shl 24) or (b2 shl 16) or (b3 shl 8) or b4
    }
    
    /**
     * 从传统的scripts目录加载插件
     */
    private fun loadFromScriptsDirectory(apkFile: File, pluginId: String): Plugin {
        Log.d(TAG, "从scripts目录解压")
        
        val scriptCacheDir = getScriptCacheDir(pluginId)
        scriptCacheDir.mkdirs()

        ZipFile(apkFile).use { zipFile ->
            val entries = zipFile.entries()
            var hasScripts = false
            
            while (entries.hasMoreElements()) {
                val entry = entries.nextElement()
                val entryName = entry.name
                
                if (entryName.startsWith("assets/scripts/") && !entry.isDirectory) {
                    hasScripts = true
                    val relativePath = entryName.substring("assets/scripts/".length)
                    val outputFile = File(scriptCacheDir, relativePath)
                    
                    outputFile.parentFile?.mkdirs()
                    
                    zipFile.getInputStream(entry).use { input ->
                        FileOutputStream(outputFile).use { output ->
                            input.copyTo(output)
                        }
                    }
                    
                    Log.d(TAG, "解压文件: $relativePath")
                }
            }
            
            if (!hasScripts) {
                throw PluginLoadException("APK中未找到 assets/scripts/ 目录")
            }
        }

        val plugin = createScriptOnlyPlugin(scriptCacheDir, pluginId)
        mPlugins[pluginId] = plugin
        
        Log.d(TAG, "插件加载成功（传统模式）")
        return plugin
    }

    /**
     * 创建一个仅用于脚本加载的插件对象
     */
    private fun createScriptOnlyPlugin(scriptDir: File, pluginId: String): Plugin {
        // 检查是否有index.js
        val indexFile = File(scriptDir, "index.js")
        if (!indexFile.exists()) {
            // 如果没有index.js，查找第一个.js文件
            val jsFiles = scriptDir.listFiles { file -> file.extension == "js" }
            if (jsFiles.isNullOrEmpty()) {
                throw PluginLoadException("插件目录中没有找到JavaScript文件")
            }
        }

        // 创建一个假的ApplicationInfo
        val fakeApplicationInfo = ApplicationInfo().apply {
            packageName = pluginId
            sourceDir = scriptDir.absolutePath
        }

        val pluginPackage = Plugin.Package(context, fakeApplicationInfo, false)
        
        // 创建插件注册器
        val pluginRegistry = SimplePluginRegistry(scriptDir)
        
        return Plugin(pluginRegistry, pluginPackage).apply {
            mainScriptPath = indexFile.absolutePath
        }
    }


    private fun bindService(plugin: Plugin) {
        if (plugin.version < 2) return
        val componentName = plugin.componentName ?: return
        if (plugin.pkg.installed) {
            val intent = Intent().apply { setComponent(componentName) }
            context.applicationContext.bindService(intent, plugin, Context.BIND_AUTO_CREATE)
        } else {
            val service = UnsupportedConnection().asBinder()
            plugin.onServiceConnected(componentName, service)
        }
    }

    private fun getScriptCacheDir(packageName: String): File {
        return File(mPluginCacheDir, packageName + File.separator).apply { mkdirs() }
    }

    fun clear() {
        deleteRecursively(mPluginCacheDir)
    }

    private fun loadInstalledPackage(packageName: String) = try {
        val applicationInfo = context.packageManager.getApplicationInfo(packageName, PackageManager.GET_META_DATA)
        val ctx = context.createPackageContext(packageName, Context.CONTEXT_INCLUDE_CODE or Context.CONTEXT_IGNORE_SECURITY)
        Plugin.Package(ctx, applicationInfo, true)
    } catch (_: PackageManager.NameNotFoundException) {
        null
    }

    @JvmRecord
    data class PluginRuntime(val topLevelScope: TopLevelScope, val pluginSearchDir: String, val engine: String) {
        fun createScopedAppContext(hostContext: Context, selfContext: Context?) = ScopedAppContext(hostContext, selfContext)
    }

    class ScopedAppContext(private val hostContext: Context, selfContext: Context?) : ContextWrapper(selfContext) {
        override fun getApplicationContext() = this

        override fun getCacheDir(): File = hostContext.cacheDir

        override fun getDataDir(): File = hostContext.dataDir

        override fun getDatabasePath(name: String): File = hostContext.getDatabasePath(name)

        override fun getFilesDir(): File = hostContext.filesDir
    }

    private class UnsupportedConnection : ServiceProxy(null), IRemoteCall {
        override fun call(action: String, args: Map<Any?, Any?>, callback: IRemoteCallback): Map<Any?, Any?> {
            throw UnsupportedOperationException("Unsupported plugin connection")
        }
    }

    open class ServiceProxy(private val iBinder: IBinder?) : IScriptServiceInterface {
        override fun asBinder(): IBinder? = iBinder

        @Throws(RemoteException::class)
        override fun call(executionConfig: ExecutionConfig?, b: Boolean): Int {
            val data = Parcel.obtain()
            val reply = Parcel.obtain()
            try {
                data.writeInterfaceToken(DESCRIPTOR)
                data.writeInt(1)
                executionConfig?.writeToParcel(data, 0)
                data.writeInt(if (b) 1 else 0)
                if (iBinder == null || !iBinder.transact(TRANSACTION_call, data, reply, 0)) {
                    // @Dubious by SuperMonster003 on Apr 2, 2024.
                    return TRANSACTION_EMPTY_RESULT
                }
                reply.readException()
                return reply.readInt()
            } finally {
                reply.recycle()
                data.recycle()
            }
        }
    }

    interface IScriptServiceInterface : IInterface {
        @Throws(RemoteException::class)
        fun call(executionConfig: ExecutionConfig?, b: Boolean): Int

    }

    interface IRemoteCallback : IInterface {
        @Throws(RemoteException::class)
        fun call(event: String, args: Map<Any?, Any?>): Map<Any?, Any?>

    }

    interface IRemoteCall : IInterface {
        @Throws(RemoteException::class)
        fun call(action: String, args: Map<Any?, Any?>, callback: IRemoteCallback): Map<Any?, Any?>

    }

    companion object {

        private const val TAG = "Plugins"

        val DESCRIPTOR: String = IScriptServiceInterface::class.java.name

        private const val TRANSACTION_EMPTY_RESULT = 0

        @Suppress("ConstPropertyName")
        private const val TRANSACTION_call = IBinder.FIRST_CALL_TRANSACTION + 0

        private val packages = ConcurrentHashMap<String, Plugin.Package>()

    }

}

/**
 * 简单的PluginRegistry实现
 * 用于从APK文件加载插件（无需DEX中的真实PluginRegistry类）
 * 
 * 注意：这个类必须是包级别的（非嵌套），以便Plugin类能够通过反射访问其方法
 */
internal class SimplePluginRegistry(
    private val scriptDir: File
) : android.content.ServiceConnection {
    
    /**
     * Plugin类会通过反射调用这个方法
     * 必须是public的
     */
    @JvmName("getVersion")
    fun getVersion(): Int {
        Log.d("SimplePluginRegistry", "getVersion() 被调用")
        return 2  // 返回插件SDK版本2
    }
    
    /**
     * Plugin类会通过反射调用这个方法
     * 必须是public的
     */
    @JvmName("getAssetsScriptDir")
    fun getAssetsScriptDir(): String {
        Log.d("SimplePluginRegistry", "getAssetsScriptDir() 被调用")
        return "scripts"  // 固定返回scripts目录
    }
    
    /**
     * Plugin类会通过反射调用这个方法（可选）
     * 必须是public的
     */
    @JvmName("getService")
    fun getService(): android.content.ComponentName? {
        Log.d("SimplePluginRegistry", "getService() 被调用")
        return null  // 脚本插件不需要Service
    }
    
    override fun onServiceConnected(name: android.content.ComponentName?, service: android.os.IBinder?) {
        // 脚本插件不需要Service连接
    }
    
    override fun onServiceDisconnected(name: android.content.ComponentName?) {
        // 脚本插件不需要Service断开处理
    }
}

/**
 * 加密脚本注册器
 * 用于加载加密打包的插件（scripts.dat格式）
 * 完全在内存中解密和执行，不落盘
 * 
 * 注意：这个类必须是包级别的（非嵌套），以便Plugin类能够通过反射访问其方法
 */
class EncryptedScriptRegistry(
    private val scriptsMap: Map<String, ByteArray>,
    private val encryptionKey: String,
    private val initVector: String,
    private val runtime: Plugins.PluginRuntime
) : android.content.ServiceConnection, ScriptRegistry {
    
    private val TAG = "EncryptedScriptRegistry"
    
    // 缓存解密后的脚本
    private val decryptedScripts = mutableMapOf<String, String>()
    
    // 内存模块提供器
    private var memoryModuleProvider: MemoryModuleSourceProvider? = null
    
    // 存储 context（通过 setContext 方法设置）
    private var contextRef: android.content.Context? = null
    
    // 当前执行的脚本路径（用于相对路径解析）
    private var currentScriptPath: String = ""
    
    /**
     * Plugin类会通过反射调用这个方法
     */
    @JvmName("getVersion")
    @org.shanling.richauto.annotation.ScriptInterface
    fun getVersion(): Int {
        Log.d(TAG, "getVersion() 被调用")
        return 2
    }
    
    /**
     * Plugin类会通过反射调用这个方法
     */
    @JvmName("getAssetsScriptDir")
    @org.shanling.richauto.annotation.ScriptInterface
    fun getAssetsScriptDir(): String {
        Log.d(TAG, "getAssetsScriptDir() 被调用")
        return "memory"  // 内存模式
    }
    
    /**
     * Plugin类会通过反射调用这个方法
     */
    @JvmName("getService")
    @org.shanling.richauto.annotation.ScriptInterface
    fun getService(): android.content.ComponentName? {
        Log.d(TAG, "getService() 被调用")
        return null
    }
    
    /**
     * 注册内存模块提供器到运行时
     */
    fun registerMemoryModuleProvider() {
        try {
            memoryModuleProvider = MemoryModuleSourceProvider(this)
            
            // 使用反射创建自定义的 Require
            val topLevelScope = runtime.topLevelScope
            val context = org.mozilla.javascript.Context.getCurrentContext()
            
            if (context != null) {
                // 创建新的 Require，使用内存模块提供器
                val requireBuilder = org.mozilla.javascript.commonjs.module.RequireBuilder()
                requireBuilder.setModuleScriptProvider(
                    SoftCachingModuleScriptProvider(memoryModuleProvider)
                )
                requireBuilder.setSandboxed(true)
                
                val memoryRequire = requireBuilder.createRequire(context, topLevelScope)
                
                // 将内存 require 保存到全局作用域（使用特殊的属性名）
                topLevelScope.put("__memory_require__", topLevelScope, memoryRequire)
                
                Log.d(TAG, "内存模块提供器注册成功")
            } else {
                Log.w(TAG, "无法获取当前 Rhino Context")
            }
        } catch (e: Exception) {
            Log.e(TAG, "注册内存模块提供器失败", e)
        }
    }
    
    /**
     * 规范化路径，支持 ./ 和 ../
     * @param path 原始路径
     * @param basePath 基准路径（默认使用 currentScriptPath）
     * @return 规范化后的路径
     */
    private fun normalizePath(path: String, basePath: String = currentScriptPath): String {
        // 先处理 memory:// 前缀，直接转为注册表键（去掉 scheme 与前导斜杠）
        if (path.startsWith("memory:///")) {
            var s = path.removePrefix("memory:///")
            while (s.startsWith("/")) s = s.substring(1)
            return s
        }
        if (path.startsWith("memory://")) {
            var s = path.removePrefix("memory://")
            while (s.startsWith("/")) s = s.substring(1)
            return s
        }
        if (path.startsWith("memory:/")) {
            var s = path.removePrefix("memory:/")
            while (s.startsWith("/")) s = s.substring(1)
            return s
        }

        // 如果不是相对路径，直接返回
        if (!path.startsWith("./") && !path.startsWith("../")) {
            return path
        }

        var effectiveBasePath = basePath
        if (effectiveBasePath.isEmpty()) {
            getCurrentScriptPathFromStack()?.let { effectiveBasePath = it }
        }

        Log.d(TAG, "规范化路径: path=$path, basePath=$effectiveBasePath")

        // 获取基准路径所在目录
        val baseDir = if (effectiveBasePath.contains("/")) {
            effectiveBasePath.substringBeforeLast("/")
        } else {
            ""
        }

        // 解析路径
        val parts = if (baseDir.isNotEmpty()) {
            baseDir.split("/").toMutableList()
        } else {
            mutableListOf()
        }

        path.split("/").forEach { part ->
            when (part) {
                ".", "" -> { }
                ".." -> {
                    if (parts.isNotEmpty()) {
                        parts.removeAt(parts.size - 1)
                    }
                }
                else -> parts.add(part)
            }
        }

        val normalizedPath = parts.joinToString("/")
        Log.d(TAG, "规范化结果: $normalizedPath")
        return normalizedPath
    }

    private fun getCurrentScriptPathFromStack(): String? = try {
        val linep = intArrayOf(0)
        val sourceName = org.mozilla.javascript.Context.getSourcePositionFromStack(linep) ?: return null
        var s = sourceName.replace('\\', '/')
        if (s.startsWith("memory:///")) s = s.removePrefix("memory:///")
        while (s.startsWith("/")) s = s.substring(1)
        Log.d(TAG, "从Rhino堆栈推断当前脚本: $s")
        s
    } catch (e: Throwable) {
        Log.w(TAG, "无法从Rhino堆栈获取当前脚本路径: ${e.message}")
        null
    }
    
    /**
     * 获取解密后的脚本内容（文本形式）
     */
    @org.shanling.richauto.annotation.ScriptInterface
    override fun getDecryptedScript(path: String): String? {
        // 规范化路径
        val normalizedPath = normalizePath(path)
        
        // 先检查缓存
        decryptedScripts[normalizedPath]?.let { return it }
        
        // 从加密数据中解密
        val encryptedData = scriptsMap[normalizedPath] ?: run {
            Log.w(TAG, "脚本未找到: $normalizedPath (原始路径: $path)")
            return null
        }
        
        try {
            // 检查文件头
            if (!EncryptedScriptFileHeader.isValidFile(encryptedData)) {
                Log.w(TAG, "文件未加密或格式错误: $path")
                return String(encryptedData)
            }
            
            // 解密
            val aes = AdvancedEncryptionStandard(encryptionKey.toByteArray(), initVector)
            val decrypted = aes.decrypt(
                encryptedData,
                EncryptedScriptFileHeader.BLOCK_SIZE,
                encryptedData.size
            )
            
            val scriptContent = String(decrypted)
            decryptedScripts[normalizedPath] = scriptContent
            
            Log.d(TAG, "解密文件成功: $normalizedPath (${scriptContent.length} 字符)")
            return scriptContent
            
        } catch (e: Exception) {
            Log.e(TAG, "解密文件失败: $normalizedPath", e)
            return null
        }
    }
    
    /**
     * 获取解密后的文件内容（字节形式）
     * 用于图片、字体等二进制文件
     */
    @org.shanling.richauto.annotation.ScriptInterface
    override fun getDecryptedBytes(path: String): ByteArray? {
        // 规范化路径
        val normalizedPath = normalizePath(path)
        
        // 从加密数据中解密
        val encryptedData = scriptsMap[normalizedPath] ?: run {
            Log.w(TAG, "文件未找到: $normalizedPath (原始路径: $path)")
            return null
        }
        
        try {
            // 检查文件头
            if (!EncryptedScriptFileHeader.isValidFile(encryptedData)) {
                Log.w(TAG, "文件未加密或格式错误: $path")
                return encryptedData
            }
            
            // 解密
            val aes = AdvancedEncryptionStandard(encryptionKey.toByteArray(), initVector)
            val decrypted = aes.decrypt(
                encryptedData,
                EncryptedScriptFileHeader.BLOCK_SIZE,
                encryptedData.size
            )
            
            Log.d(TAG, "解密二进制文件成功: $normalizedPath (${decrypted.size} 字节)")
            return decrypted
            
        } catch (e: Exception) {
            Log.e(TAG, "解密二进制文件失败: $normalizedPath", e)
            return null
        }
    }
    
    /**
     * 获取所有文件路径
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun getScriptPaths(): Array<String> {
        return scriptsMap.keys.toTypedArray()
    }
    
    /**
     * 检查文件是否存在
     */
    @org.shanling.richauto.annotation.ScriptInterface
    override fun hasFile(path: String): Boolean {
        val normalizedPath = normalizePath(path)
        return scriptsMap.containsKey(normalizedPath)
    }
    
    /**
     * 获取文件列表（按类型）
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun getFilesByExtension(extension: String): List<String> {
        return scriptsMap.keys.filter { it.endsWith(".$extension", ignoreCase = true) }
    }
    
    /**
     * 设置当前脚本路径（用于相对路径解析）
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun setCurrentScriptPath(path: String) {
        currentScriptPath = path
        Log.d(TAG, "设置当前脚本路径: $path")
    }
    
    /**
     * 获取文本资源（getDecryptedScript 的别名）
     * 支持相对路径：./file.txt, ../data/config.json
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun getTextResource(path: String): String? {
        return getDecryptedScript(path)
    }
    
    /**
     * 获取二进制资源（getDecryptedBytes 的别名）
     * 支持相对路径：./image.png, ../assets/icon.jpg
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun getBinaryResource(path: String): ByteArray? {
        return getDecryptedBytes(path)
    }
    
    /**
     * 设置 Context（供 JavaScript 调用）
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun setContext(ctx: android.content.Context) {
        contextRef = ctx
        Log.d(TAG, "Context 已设置")
    }
    
    /**
     * 获取 Context（供内部使用）
     */
    override fun getContext(): android.content.Context? {
        return contextRef
    }
    
    override fun onServiceConnected(name: android.content.ComponentName?, service: android.os.IBinder?) {
        // 加密插件不需要Service
    }
    
    override fun onServiceDisconnected(name: android.content.ComponentName?) {
        // 加密插件不需要Service
    }
}

/**
 * 文件系统脚本注册器（用于开发模式）
 * 从本地文件系统读取文件，与 EncryptedScriptRegistry 接口兼容
 */
class FileSystemScriptRegistry(
    private val projectPath: String
) : ScriptRegistry {
    
    private val TAG = "FileSystemScriptRegistry"
    private var contextRef: android.content.Context? = null
    
    /**
     * 从本地文件系统读取文本文件
     */
    @org.shanling.richauto.annotation.ScriptInterface
    override fun getDecryptedScript(path: String): String? {
        return try {
            val fullPath = resolveToFullPath(path)
            val file = java.io.File(fullPath)
            if (!file.exists()) {
                Log.w(TAG, "文件不存在: $fullPath")
                null
            } else {
                file.readText()
            }
        } catch (e: Exception) {
            Log.e(TAG, "读取文件失败 $path", e)
            null
        }
    }
    
    /**
     * 从本地文件系统读取二进制文件
     */
    @org.shanling.richauto.annotation.ScriptInterface
    override fun getDecryptedBytes(path: String): ByteArray? {
        return try {
            val fullPath = resolveToFullPath(path)
            val file = java.io.File(fullPath)
            if (!file.exists()) {
                Log.w(TAG, "文件不存在: $fullPath")
                null
            } else {
                file.readBytes()
            }
        } catch (e: Exception) {
            Log.e(TAG, "读取文件失败 $path", e)
            null
        }
    }
    
    /**
     * 检查文件是否存在
     */
    @org.shanling.richauto.annotation.ScriptInterface
    override fun hasFile(path: String): Boolean {
        val fullPath = resolveToFullPath(path)
        return java.io.File(fullPath).exists()
    }
    
    /**
     * 设置 Context
     */
    @org.shanling.richauto.annotation.ScriptInterface
    fun setContext(ctx: android.content.Context) {
        contextRef = ctx
    }
    
    /**
     * 获取 Context
     */
    override fun getContext(): android.content.Context? {
        return contextRef
    }

    private fun resolveToFullPath(path: String): String {
        val isRelative = path.startsWith("./") || path.startsWith("../")
        if (!isRelative) return if (projectPath.isEmpty()) path else "$projectPath/$path"

        val caller = getCurrentScriptPathFromStack()
        val baseDir = caller?.replace('\\', '/')?.let { s -> if (s.contains("/")) s.substringBeforeLast("/") else "" } ?: ""
        val parts = if (baseDir.isNotEmpty()) baseDir.split("/").toMutableList() else mutableListOf()
        path.split("/").forEach { part ->
            when (part) {
                ".", "" -> { }
                ".." -> if (parts.isNotEmpty()) parts.removeAt(parts.size - 1)
                else -> parts.add(part)
            }
        }
        val rel = parts.joinToString("/")
        return if (projectPath.isEmpty()) rel else "$projectPath/$rel"
    }

    private fun getCurrentScriptPathFromStack(): String? = try {
        val linep = intArrayOf(0)
        val sourceName = org.mozilla.javascript.Context.getSourcePositionFromStack(linep) ?: return null
        sourceName
    } catch (_: Throwable) {
        null
    }
}
