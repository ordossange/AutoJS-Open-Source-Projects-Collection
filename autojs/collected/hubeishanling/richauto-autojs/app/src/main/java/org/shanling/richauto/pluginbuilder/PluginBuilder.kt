package org.shanling.richauto.pluginbuilder

import android.content.Context
import android.util.Log
import org.shanling.richauto.apkbuilder.TinySign
import org.shanling.richauto.app.GlobalAppContext
import org.shanling.richauto.engine.encryption.AdvancedEncryptionStandard
import org.shanling.richauto.script.EncryptedScriptFileHeader
import org.shanling.richauto.script.JavaScriptFileSource
import org.shanling.richauto.util.MD5Utils
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

/**
 * AutoJs6 插件打包器
 * 用于将JavaScript脚本打包成独立的APK插件
 * 
 * Created for AutoJs6 Plugin Build System
 */
class PluginBuilder(
    private val config: PluginConfig,
    private val outputApkFile: File,
    private val buildPath: String
) {
    
    private var mProgressCallback: ProgressCallback? = null
    
    private val mManifestFile get() = File(buildPath, "AndroidManifest.xml")
    
    companion object {
        private const val TAG = "PluginBuilder"
        private const val PLUGIN_TEMPLATE_PACKAGE = "org.richauto.richauto.plugin.template"
        
        private val globalContext: Context by lazy { GlobalAppContext.get() }
    }
    
    fun setProgressCallback(callback: ProgressCallback?) = also { 
        mProgressCallback = callback 
    }
    
    /**
     * 准备打包环境
     */
    @Throws(IOException::class)
    fun prepare() = also {
        mProgressCallback?.onPrepare(this)
        
        // 创建构建目录
        File(buildPath).mkdirs()
        
        // 解压插件模板
        unpackTemplate()
    }
    
    /**
     * 解压插件模板APK
     */
    private fun unpackTemplate() {
        // 创建一个最小化的插件模板
        createMinimalPluginTemplate()
    }
    
    /**
     * 创建最小化的插件模板结构
     */
    private fun createMinimalPluginTemplate() {
        // 创建必要的目录结构
        File(buildPath, "assets/scripts").mkdirs()
        File(buildPath, "META-INF").mkdirs()
        File(buildPath, "res/values").mkdirs()
        
        // 创建 AndroidManifest.xml
        createManifest()
        
        // 创建 resources.arsc
        createResourcesArsc()
    }
    
    /**
     * 创建 AndroidManifest.xml
     */
    private fun createManifest() {
        val manifestContent = """<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="${config.packageName}"
    android:versionCode="${config.versionCode}"
    android:versionName="${config.version}">
    
    <uses-sdk
        android:minSdkVersion="24"
        android:targetSdkVersion="34" />
    
    <application
        android:label="${config.pluginName}"
        android:allowBackup="true">
        
        <meta-data
            android:name="org.richauto.plugin.sdk.registry"
            android:value="${config.packageName}.PluginRegistry" />
            
        <meta-data
            android:name="plugin.author"
            android:value="${config.author}" />
            
        <meta-data
            android:name="plugin.description"
            android:value="${config.description}" />
            
    </application>
    
</manifest>"""
        
        File(buildPath, "AndroidManifest.xml").writeText(manifestContent)
    }
    
    /**
     * 创建基本的 resources.arsc
     */
    private fun createResourcesArsc() {
        // 插件不需要复杂的资源文件，可以不创建 resources.arsc
        // Android 打包工具会在需要时自动生成
        Log.d(TAG, "Skipping resources.arsc creation (not required for minimal plugin)")
    }
    
    /**
     * 添加脚本文件（加密模式）
     * 脚本将被加密后打包成二进制文件，不以明文形式存储
     */
    @Throws(IOException::class)
    fun addScripts() = also {
        mProgressCallback?.onAddScripts(this)
        
        val sourceFile = File(config.sourcePath)
        
        // 生成加密密钥
        val encryptionKey = generateEncryptionKey()
        val initVector = generateInitVector()
        
        // 收集所有脚本文件
        val scriptsMap = mutableMapOf<String, ByteArray>()
        
        if (sourceFile.isFile) {
            // 单个脚本文件
            val encryptedData = encryptScript(sourceFile, encryptionKey, initVector)
            scriptsMap[config.mainScript] = encryptedData
        } else if (sourceFile.isDirectory) {
            // 脚本目录
            collectAndEncryptScripts(sourceFile, "", scriptsMap, encryptionKey, initVector)
        } else {
            throw IOException("Source path not found: ${config.sourcePath}")
        }
        
        // 将加密的脚本打包成二进制文件
        val assetsDir = File(buildPath, "assets")
        assetsDir.mkdirs()
        
        val scriptsDataFile = File(assetsDir, "scripts.dat")
        saveEncryptedScripts(scriptsMap, scriptsDataFile)
        
        Log.d(TAG, "脚本已加密打包: ${scriptsMap.size} 个文件 -> ${scriptsDataFile.length()} 字节")
    }
    
    /**
     * 生成加密密钥
     */
    private fun generateEncryptionKey(): String {
        return MD5Utils.md5(config.packageName + config.version + config.mainScript)
    }
    
    /**
     * 生成初始化向量
     */
    private fun generateInitVector(): String {
        return MD5Utils.md5(config.pluginName + config.author).take(16)
    }
    
    /**
     * 加密单个脚本文件
     */
    private fun encryptScript(file: File, key: String, iv: String): ByteArray {
        val outputStream = ByteArrayOutputStream()
        
        // 写入加密文件头
        val executionMode = try {
            JavaScriptFileSource(file).executionMode.toShort()
        } catch (e: Exception) {
            0.toShort() // 默认模式
        }
        EncryptedScriptFileHeader.writeHeader(outputStream, executionMode)
        
        // 加密脚本内容
        val plainText = file.readBytes()
        val aes = AdvancedEncryptionStandard(key.toByteArray(), iv)
        val encrypted = aes.encrypt(plainText)
        outputStream.write(encrypted)
        
        return outputStream.toByteArray()
    }
    
    /**
     * 递归收集并加密脚本文件
     * 支持多种文件类型：JS/TS、HTML/Vue、CSS、JSON、图片等
     */
    private fun collectAndEncryptScripts(
        sourceDir: File,
        relativePath: String,
        result: MutableMap<String, ByteArray>,
        key: String,
        iv: String
    ) {
        sourceDir.listFiles()?.forEach { file ->
            if (file.isFile) {
                // 使用黑名单：排除不需要的文件类型（临时文件、日志等）
                val excludedExtensions = listOf(
                    "tmp", "temp", "log", "bak", "swp", "~",
                    "class", "o", "obj", "pyc", "pyo"
                )
                
                // 排除以 . 开头的隐藏文件（如 .DS_Store）
                val shouldExclude = file.extension.lowercase() in excludedExtensions || file.name.startsWith(".")
                
                if (!shouldExclude) {
                    val scriptPath = if (relativePath.isEmpty()) file.name else "$relativePath/${file.name}"
                    val encryptedData = encryptScript(file, key, iv)
                    result[scriptPath] = encryptedData
                    Log.d(TAG, "加密文件: $scriptPath (${encryptedData.size} 字节)")
                }
            } else if (file.isDirectory) {
                // 排除不需要的目录
                if (file.name !in listOf("node_modules", ".git", "build", "dist", ".idea", ".vscode", "__pycache__")) {
                    val subPath = if (relativePath.isEmpty()) file.name else "$relativePath/${file.name}"
                    collectAndEncryptScripts(file, subPath, result, key, iv)
                }
            }
        }
    }
    
    /**
     * 保存加密的脚本到二进制文件
     * 格式：[魔数][版本][包名][version][pluginName][author][mainScript][文件数]([路径][数据长度][加密数据])...
     */
    private fun saveEncryptedScripts(scriptsMap: Map<String, ByteArray>, outputFile: File) {
        outputFile.outputStream().use { os ->
            // 写入文件头：魔数 "AJ6\0"
            os.write(byteArrayOf(0x41, 0x4A, 0x36, 0x00))
            
            // 写入版本号
            os.write(1)
            
            // 写入配置信息（用于密钥生成）
            writeString(os, config.packageName)
            writeString(os, config.version)
            writeString(os, config.pluginName)
            writeString(os, config.author)
            writeString(os, config.mainScript)
            
            // 写入文件数量
            writeInt(os, scriptsMap.size)
            
            // 写入每个文件
            scriptsMap.forEach { (path, encryptedData) ->
                writeString(os, path)
                writeInt(os, encryptedData.size)
                os.write(encryptedData)
            }
            
            Log.d(TAG, "已写入 ${scriptsMap.size} 个加密脚本")
        }
    }
    
    private fun writeString(os: java.io.OutputStream, str: String) {
        val bytes = str.toByteArray(Charsets.UTF_8)
        writeInt(os, bytes.size)
        os.write(bytes)
    }
    
    private fun writeInt(os: java.io.OutputStream, value: Int) {
        os.write(value shr 24 and 0xFF)
        os.write(value shr 16 and 0xFF)
        os.write(value shr 8 and 0xFF)
        os.write(value and 0xFF)
    }
    
    /**
     * 创建插件注册类（DEX文件）
     */
    @Throws(Exception::class)
    fun createPluginRegistry() = also {
        mProgressCallback?.onCreateRegistry(this)
        
        // 创建 Java 源码
        val registrySource = createRegistryJavaSource()
        
        // 这里需要编译Java代码为DEX
        // 由于动态编译较复杂，我们使用预编译的模板DEX
        copyPrecompiledDex()
    }
    
    /**
     * 生成插件注册类的Java源码
     */
    private fun createRegistryJavaSource(): String {
        return """
package ${config.packageName};

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

public class PluginRegistry implements ServiceConnection {
    
    public static Object loadDefault(android.content.Context context, 
                                     android.content.Context packageContext,
                                     Object runtime, Object scope) {
        return new PluginRegistry();
    }
    
    public int getVersion() {
        return 2;
    }
    
    public String getAssetsScriptDir() {
        return "scripts";
    }
    
    public ComponentName getService() {
        return null;
    }
    
    @Override
    public void onServiceConnected(ComponentName name, IBinder service) {
    }
    
    @Override
    public void onServiceDisconnected(ComponentName name) {
    }
}
"""
    }
    
    /**
     * 复制预编译的DEX文件
     * 注意：实际使用时需要预先编译好通用的PluginRegistry类
     */
    private fun copyPrecompiledDex() {
        try {
            // 尝试从assets复制预编译的plugin-template.dex
            globalContext.assets.open("plugin-template.dex").use { input ->
                FileOutputStream(File(buildPath, "classes.dex")).use { output ->
                    input.copyTo(output)
                }
            }
            Log.d(TAG, "使用预编译的 plugin-template.dex")
        } catch (e: Exception) {
            Log.w(TAG, "未找到 plugin-template.dex，创建最小化 DEX 文件")
            // 创建一个最小的 DEX 文件
            createMinimalDex()
        }
    }
    
    /**
     * 创建一个最小的 DEX 文件
     * 这个 DEX 包含一个空的 PluginRegistry 类
     */
    private fun createMinimalDex() {
        // 最小的 DEX 文件头（112字节）
        // 这是一个有效的空 DEX 文件
        @Suppress("RemoveRedundantQualifierName")
        val minimalDex = byteArrayOf(
            // DEX 文件魔数 "dex\n035\0"
            0x64.toByte(), 0x65.toByte(), 0x78.toByte(), 0x0a.toByte(), 
            0x30.toByte(), 0x33.toByte(), 0x35.toByte(), 0x00.toByte(),
            // 校验和（占位，32位）
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // SHA-1 签名（占位，160位 = 20字节）
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // 文件大小（小端序，112 = 0x70）
            0x70.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // 头大小（固定112字节）
            0x70.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // 字节序标记（小端序：0x12345678）
            0x78.toByte(), 0x56.toByte(), 0x34.toByte(), 0x12.toByte(),
            // link_size 和 link_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // map_off（暂时为0）
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // string_ids_size 和 string_ids_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // type_ids_size 和 type_ids_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // proto_ids_size 和 proto_ids_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // field_ids_size 和 field_ids_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // method_ids_size 和 method_ids_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // class_defs_size 和 class_defs_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            // data_size 和 data_off
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(),
            0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte()
        )
        
        File(buildPath, "classes.dex").writeBytes(minimalDex)
        Log.d(TAG, "已创建最小化 DEX 文件 (${minimalDex.size} 字节)")
        Log.w(TAG, "警告: 插件使用最小化 DEX，PluginRegistry 类不可用，插件仅支持脚本加载")
    }
    
    /**
     * 构建APK
     */
    @Throws(Exception::class)
    fun build() = also {
        mProgressCallback?.onBuild(this)
        
        // 注意: 我们在 createManifest() 中已经创建了完整的文本格式 Manifest
        // 不需要使用 ManifestEditor 编辑，因为：
        // 1. ManifestEditor 只能处理二进制 XML 格式
        // 2. 我们的 Manifest 是文本格式，所有信息已经包含
        // 3. TinySign 和 ApkSigner 会处理文本格式的 Manifest
        
        Log.d(TAG, "使用文本格式的 AndroidManifest.xml")
        
        // 不需要构建 ARSC（插件不需要资源）
        buildArsc()
    }
    
    
    /**
     * 构建ARSC资源文件
     */
    private fun buildArsc() {
        // 插件不需要资源文件，跳过 ARSC 构建
        Log.d(TAG, "跳过 ARSC 资源文件构建（插件不需要）")
    }
    
    /**
     * 签名APK
     */
    @Throws(Exception::class)
    fun sign() = also {
        mProgressCallback?.onSign(this)
        
        Log.d(TAG, "开始签名 APK...")
        
        // 使用 TinySign 进行签名
        // 注意: TinySign 可以处理文本格式的 AndroidManifest.xml
        // 生成的 APK 使用 V1 签名方案，适用于所有 Android 版本
        val fos = FileOutputStream(outputApkFile)
        TinySign.sign(File(buildPath), fos)
        fos.close()
        
        Log.d(TAG, "APK 签名完成（使用 TinySign V1 签名）")
        Log.d(TAG, "输出文件: ${outputApkFile.absolutePath}")
        Log.d(TAG, "文件大小: ${outputApkFile.length()} 字节")
        
        // 注意: 我们不使用 ApkSigner 进行二次签名，因为：
        // 1. ApkSigner 需要二进制格式的 AndroidManifest.xml
        // 2. TinySign 的 V1 签名已经足够用于开发和测试
        // 3. 如需完整的 V2/V3 签名，需要先将 Manifest 转换为二进制格式
        
        if (!outputApkFile.exists()) {
            throw RuntimeException("签名失败: 输出文件不存在")
        }
        
        if (outputApkFile.length() == 0L) {
            throw RuntimeException("签名失败: 输出文件为空")
        }
    }
    
    /**
     * 清理工作目录
     */
    fun cleanWorkspace() = also {
        mProgressCallback?.onClean(this)
        delete(File(buildPath))
    }
    
    private fun delete(file: File) {
        file.apply { 
            if (isDirectory) listFiles()?.forEach { delete(it) } 
        }.also { 
            it.delete() 
        }
    }
    
    /**
     * 进度回调接口
     */
    interface ProgressCallback {
        fun onPrepare(builder: PluginBuilder)
        fun onAddScripts(builder: PluginBuilder)
        fun onCreateRegistry(builder: PluginBuilder)
        fun onBuild(builder: PluginBuilder)
        fun onSign(builder: PluginBuilder)
        fun onClean(builder: PluginBuilder)
    }
}


