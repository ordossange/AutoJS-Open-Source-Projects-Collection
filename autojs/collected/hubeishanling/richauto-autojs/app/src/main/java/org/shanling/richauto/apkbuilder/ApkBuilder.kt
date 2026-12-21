package org.shanling.richauto.apkbuilder

import android.content.Context
import android.content.pm.PackageManager.ApplicationInfoFlags
import android.content.pm.PackageManager.GET_SHARED_LIBRARY_FILES
import android.content.res.AssetManager
import android.graphics.Bitmap
import android.os.Build
import android.util.Log
import com.mcal.apksigner.ApkSigner
import com.reandroid.arsc.chunk.TableBlock
import org.apache.commons.io.FileUtils
import org.shanling.richauto.AbstractAutoJs.Companion.isInrt
import org.shanling.richauto.apkbuilder.keystore.AESUtils
import org.shanling.richauto.app.GlobalAppContext
import org.shanling.richauto.pio.PFiles
import org.shanling.richauto.pluginbuilder.PluginBuilder
import org.shanling.richauto.pluginbuilder.PluginConfig
import org.shanling.richauto.project.BuildInfo
import org.shanling.richauto.project.LaunchConfig
import org.shanling.richauto.project.ProjectConfig
import org.shanling.richauto.project.ProjectConfig.CONFIG_FILE_NAME
import org.shanling.richauto.R
import pxb.android.StringItem
import pxb.android.axml.AxmlWriter
import zhao.arsceditor.ResDecoder.ARSCDecoder
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream

/**
 * Created by Stardust on Oct 24, 2017.
 * Modified by SuperMonster003 as of Jul 8, 2022.
 */
open class ApkBuilder(apkInputStream: InputStream?, private val outApkFile: File, private val buildPath: String) {

    private var mProgressCallback: ProgressCallback? = null
    private var mArscPackageName: String? = null
    private var mManifestEditor: ManifestEditor? = null

    private lateinit var mProjectConfig: ProjectConfig

    private val mApkPackager = ApkPackager(apkInputStream, buildPath)

    private val mAssetManager: AssetManager by lazy { globalContext.assets }

    private var mLibsIncludes = Libs.defaultLibsToInclude.toMutableList()
    private var mAssetsFileIncludes = Libs.defaultAssetFilesToInclude.toMutableList()
    private var mAssetsDirExcludes = Libs.defaultAssetDirsToExclude.toMutableList()

    private var mSplashThemeId: Int = 0
    private var mNoSplashThemeId: Int = 0

    private val mManifestFile
        get() = File(buildPath, "AndroidManifest.xml")

    private val mResourcesArscFile
        get() = File(buildPath, "resources.arsc")

    init {
        PFiles.ensureDir(outApkFile.path)
    }

    fun setProgressCallback(callback: ProgressCallback?) = also { mProgressCallback = callback }

    @Throws(IOException::class)
    fun prepare() = also {
        mProgressCallback?.let { callback -> GlobalAppContext.post { callback.onPrepare(this) } }
        File(buildPath).mkdirs()
        mApkPackager.unzip()
    }

    @Throws(IOException::class)
    fun setScriptFile(path: String?) = also {
        path?.let {
            // 检查是否需要打包成插件
            if (mProjectConfig.isEncryptAsPlugin) {
                packageScriptAsPlugin(it)
            } else {
                when {
                    PFiles.isDir(it) -> copyDir(it, "assets/project/")
                    else -> replaceFile(it, "assets/project/main.js")
                }
            }
        }
    }

    @Throws(IOException::class)
    @Suppress("SameParameterValue")
    private fun copyDir(srcPath: String, relativeDestPath: String) {
        copyDir(File(srcPath), relativeDestPath)
    }

    @Throws(IOException::class)
    fun copyDir(srcFile: File, relativeDestPath: String) {
        val destDirFile = File(buildPath, relativeDestPath).apply { mkdir() }
        srcFile.listFiles()?.forEach { srcChildFile ->
            if (srcChildFile.isFile) {
                srcChildFile.copyTo(File(destDirFile, srcChildFile.name), true)
            } else {
                if (!mProjectConfig.excludedDirs.contains(srcChildFile)) {
                    copyDir(srcChildFile, PFiles.join(relativeDestPath, srcChildFile.name + File.separator))
                }
            }
        }
    }

    /**
     * 将脚本项目打包成插件并集成到应用中
     */
    @Throws(Exception::class)
    private fun packageScriptAsPlugin(sourcePath: String) {
        mProgressCallback?.let { callback ->
            GlobalAppContext.post {
                Log.d(TAG, "开始将脚本打包成插件...")
            }
        }

        // 创建插件配置
        val pluginConfig = PluginConfig(
            pluginName = mProjectConfig.name,
            packageName = "${mProjectConfig.packageName}.plugin",
            version = mProjectConfig.versionName,
            versionCode = mProjectConfig.versionCode,
            author = mProjectConfig.pluginAuthor,
            description = mProjectConfig.pluginDescription,
            sourcePath = sourcePath,
            mainScript = mProjectConfig.mainScriptFileName
        )

        // 创建插件构建目录
        val pluginBuildPath = "$buildPath/plugin_build"
        // @Hint by SuperMonster003 on Jan 31, 2025.
        //  ! 插件放在 assets/project/plugins/ 下，这样会随 project 目录一起被复制到 files 目录
        //  ! 安装后路径为: /data/data/{packageName}/files/project/plugins/xxx.plugin.apk
        //  ! zh-CN: Plugin is placed in assets/project/plugins/ so it will be copied to files/project/ directory
        //  ! After installation path will be: /data/data/{packageName}/files/project/plugins/xxx.plugin.apk
        val pluginOutputFile = File(buildPath, "assets/project/plugins/${mProjectConfig.packageName}.plugin.apk")

        // 确保插件输出目录存在
        pluginOutputFile.parentFile?.mkdirs()

        // 构建插件
        val pluginBuilder = PluginBuilder(pluginConfig, pluginOutputFile, pluginBuildPath)

        pluginBuilder.setProgressCallback(object : PluginBuilder.ProgressCallback {
            override fun onPrepare(builder: PluginBuilder) {
                Log.d(TAG, "插件打包 - 准备阶段")
            }

            override fun onAddScripts(builder: PluginBuilder) {
                Log.d(TAG, "插件打包 - 添加脚本")
            }

            override fun onCreateRegistry(builder: PluginBuilder) {
                Log.d(TAG, "插件打包 - 创建注册类")
            }

            override fun onBuild(builder: PluginBuilder) {
                Log.d(TAG, "插件打包 - 构建阶段")
            }

            override fun onSign(builder: PluginBuilder) {
                Log.d(TAG, "插件打包 - 签名阶段")
            }

            override fun onClean(builder: PluginBuilder) {
                Log.d(TAG, "插件打包 - 清理阶段")
            }
        })

        try {
            pluginBuilder
                .prepare()
                .addScripts()
                .createPluginRegistry()
                .build()
                .sign()
                .cleanWorkspace()

            // 验证插件 APK 是否创建成功
            if (!pluginOutputFile.exists()) {
                throw RuntimeException("插件 APK 创建失败: 文件不存在")
            }

            val pluginSize = pluginOutputFile.length()
            if (pluginSize == 0L) {
                throw RuntimeException("插件 APK 创建失败: 文件大小为 0")
            }

            Log.d(TAG, "插件打包完成: ${pluginOutputFile.absolutePath}")
            Log.d(TAG, "插件 APK 大小: $pluginSize 字节")
            Log.d(TAG, "插件 APK 在构建目录中的相对路径: assets/project/plugins/${pluginOutputFile.name}")

            // 创建插件加载入口脚本
            createPluginLoaderScript()

            // 再次验证插件 APK 仍然存在
            if (!pluginOutputFile.exists()) {
                Log.e(TAG, "警告: 插件 APK 在创建加载脚本后消失了！")
            }

        } catch (e: Exception) {
            Log.e(TAG, "插件打包失败", e)
            throw RuntimeException("插件打包失败: ${e.message}", e)
        }
    }

    /**
     * 创建插件加载入口脚本和项目配置文件
     * 这个脚本会在应用启动时加载插件
     */
    private fun createPluginLoaderScript() {
        // 1. 创建或更新 project.json
        val projectJsonFile = File(buildPath, "assets/project/$CONFIG_FILE_NAME")
        projectJsonFile.parentFile?.mkdirs()

        // 创建项目配置（保留必要的配置信息）
        val loaderProjectConfig = ProjectConfig().apply {
            setName(mProjectConfig.name)
            setPackageName(mProjectConfig.packageName)
            setVersionName(mProjectConfig.versionName)
            setVersionCode(mProjectConfig.versionCode)
            setMainScriptFileName(mProjectConfig.mainScriptFileName)
            setBuildInfo(mProjectConfig.buildInfo)
            setLaunchConfig(mProjectConfig.launchConfig)
            setAbis(mProjectConfig.abis)
            setLibs(mProjectConfig.libs)
            setPermissions(mProjectConfig.permissions)
            setSignatureScheme(mProjectConfig.signatureScheme)
        }
        projectJsonFile.writeText(loaderProjectConfig.toJson())
        Log.d(TAG, "已创建项目配置文件: ${projectJsonFile.absolutePath}")

        // 2. 创建入口脚本
        // 使用相对路径，让插件加载器自动在插件目录查找
        val mainScriptContent = """
'ui';

let plugin = plugins.load('${mProjectConfig.packageName}.plugin');

""".trimIndent()

        // 写入入口脚本
        val mainScriptFile = File(buildPath, "assets/project/${mProjectConfig.mainScriptFileName}")
        mainScriptFile.parentFile?.mkdirs()
        mainScriptFile.writeText(mainScriptContent)

        Log.d(TAG, "已创建插件加载入口脚本: ${mainScriptFile.absolutePath}")
    }


    @Throws(IOException::class)
    fun replaceFile(srcPath: String, relativeDestPath: String) = replaceFile(File(srcPath), relativeDestPath)

    @Throws(IOException::class)
    fun replaceFile(srcFile: File, relativeDestPath: String) = also {
        val destFile = File(buildPath, relativeDestPath)
        srcFile.copyTo(destFile, true)
    }

    @Throws(IOException::class)
    fun withConfig(config: ProjectConfig) = also {
        config.also { mProjectConfig = it }.run {
            retrieveSplashThemeResources(launchConfig)
            prepareManifestConfiguration(this)
            setArscPackageName(packageName)
            updateProjectConfig(this)
            copyAssetsRecursively("", File(buildPath, "assets"))
            copyLibrariesByConfig(this)
            setScriptFile(sourcePath)
        }
    }

    private fun prepareManifestConfiguration(config: ProjectConfig) {
        mManifestEditor = editManifest()
            .setAppName(config.name)
            .setVersionName(config.versionName)
            .setVersionCode(config.versionCode)
            .setPackageName(config.packageName)
    }

    private fun retrieveSplashThemeResources(launchConfig: LaunchConfig) {
        if (launchConfig.isSplashVisible) {
            // @Hint by SuperMonster003 on Jan 23, 2024.
            //   ! Members `mSplashThemeId` and `mNoSplashThemeId` will keep their default values.
            //   ! zh-CN: 成员变量 `mSplashThemeId` 及 `mNoSplashThemeId` 将保持其默认值.
            return
        }
        try {
            val tableBlock = TableBlock.load(mResourcesArscFile)
            val packageName = "${GlobalAppContext.get().packageName}.inrt"
            val packageBlock = tableBlock.getOrCreatePackage(0x7f, packageName).also {
                tableBlock.currentPackage = it
            }
            packageBlock.getEntry("", "style", "AppTheme.Splash")?.let {
                mSplashThemeId = it.resourceId
            }
            packageBlock.getEntry("", "style", "AppTheme.SevereTransparent")?.let {
                mNoSplashThemeId = it.resourceId
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @Throws(FileNotFoundException::class)
    fun editManifest(): ManifestEditor = ManifestEditorWithAuthorities(FileInputStream(mManifestFile)).also { mManifestEditor = it }

    private fun updateProjectConfig(config: ProjectConfig) {

        // 这里为什么要有这样的一个方法? (
        //     会不会是因为有些配置需要写入到文件中, 这些配置包括自增的版本号, 用户的选择或键入值等等
        // )
        // 参数 config 只是获取了一部分的字段用于设置新的 projectConfig, 为什么不直接使用全部的字段? (
        //     因为有些不需要更新. 如果我们需要将所有设置开放到 Activity 页面中, 那么其实所有配置都是需要更新的
        // )
        // 像 abis, libs, signatureScheme 等信息就全部丢失了. (
        //     所以需要添加到这个方法中
        // )

        val projectConfig = run {
            if (PFiles.isDir(config.sourcePath)) {
                // @Hint by SuperMonster003 on Jan 23, 2025.
                //  ! Project directory packaging.
                //  ! zh-CN: 打包项目目录.
                ProjectConfig.fromProjectDir(config.sourcePath)?.let { sourceProjectConfig ->
                    sourceProjectConfig
                        .setBuildInfo(BuildInfo.generate(sourceProjectConfig.buildInfo.buildNumber + 1))
                    File(ProjectConfig.configFileOfDir(config.sourcePath)).writeText(sourceProjectConfig.toJson())
                    return@run sourceProjectConfig
                }
            }
            // @Hint by SuperMonster003 on Jan 23, 2025.
            //  ! Single file packaging.
            //  ! zh-CN: 打包单独文件.
            return@run ProjectConfig().also { newProjectConfig ->
                newProjectConfig
                    .setName(config.name)
                    .setPackageName(config.packageName)
                    .setVersionName(config.versionName)
                    .setVersionCode(config.versionCode)
                    .setBuildInfo(BuildInfo.generate(newProjectConfig.versionCode.toLong()))

                // @Hint by SuperMonster003 on Jan 31, 2025.
                //  ! 在插件打包模式下，project.json 会在 createPluginLoaderScript() 中创建
                //  ! 这里只处理非插件模式的单文件打包
                //  ! zh-CN: In plugin packaging mode, project.json will be created in createPluginLoaderScript()
                //  ! Only handle non-plugin mode single file packaging here.
                if (!config.isEncryptAsPlugin) {
                    File(buildPath, "assets/project/$CONFIG_FILE_NAME").also { file ->
                        file.parentFile?.let { parent -> if (!parent.exists()) parent.mkdirs() }
                    }.writeText(newProjectConfig.toJson())
                }
            }

        }

        Libs.entries.forEach { entry ->
            if (config.libs.contains(entry.label)) {
                mLibsIncludes += entry.libsToInclude.toSet()
                mAssetsFileIncludes += entry.assetFilesToInclude.toSet()
                mAssetsDirExcludes -= entry.assetDirsToExclude.toSet()
            }
        }
    }

    @Throws(Exception::class)
    fun build() = also {
        mProgressCallback?.let { callback -> GlobalAppContext.post { callback.onBuild(this) } }
        mProjectConfig.iconBitmapGetter?.let { callable ->
            runCatching {
                val bitmap = callable.call()
                if (bitmap == null) {
                    Log.w(TAG, "图标位图为 null，跳过图标设置")
                    return@let
                }
                Log.d(TAG, "开始设置应用图标，尺寸: ${bitmap.width}x${bitmap.height}")
                applyAppIcon(bitmap)
            }.onFailure {
                Log.e(TAG, "设置图标时出错", it)
                throw RuntimeException("设置应用图标失败: ${it.message}", it)
            }
        } ?: Log.d(TAG, "未配置图标，使用默认图标")
        mManifestEditor?.let {
            it.commit()
            it.writeTo(FileOutputStream(mManifestFile))
        }
        mArscPackageName?.let { buildArsc() }
    }

    private fun applyAppIcon(bitmap: Bitmap) {
        var replacedCount = 0
        val resDir = File(buildPath, "res")
        if (resDir.exists()) {
            resDir.walkTopDown()
                .filter { it.isFile }
                .filter {
                    val lower = it.name.lowercase()
                    (lower.endsWith(".png") || lower.endsWith(".webp")) &&
                            lower.substringBeforeLast('.')
                                .startsWith("ic_launcher")
                }
                .forEach { file ->
                    runCatching {
                        val isWebp = file.extension.equals("webp", ignoreCase = true)
                        val format = if (isWebp) Bitmap.CompressFormat.WEBP else Bitmap.CompressFormat.PNG
                        FileOutputStream(file).use { fos -> bitmap.compress(format, 100, fos) }
                        replacedCount++
                        Log.d(TAG, "已写入图标: ${file.absolutePath}")
                    }.onFailure { e ->
                        Log.w(TAG, "写入图标失败: ${file.absolutePath}", e)
                    }
                }
        }
        if (replacedCount > 0) {
            Log.d(TAG, "共替换 $replacedCount 个图标资源")
            return
        }

        runCatching {
            val tableBlock = TableBlock.load(mResourcesArscFile)
            val packageName = "${GlobalAppContext.get().packageName}.inrt"
            val packageBlock = tableBlock.getOrCreatePackage(0x7f, packageName).also {
                tableBlock.currentPackage = it
            }
            val appIcon = packageBlock.getOrCreate("", ICON_RES_DIR, ICON_NAME)
            val appIconPath = appIcon.resValue?.decodeValue()
            if (appIconPath.isNullOrEmpty()) {
                Log.w(TAG, "未找到可写入的图标资源路径，跳过")
                return
            }
            val file = File(buildPath, appIconPath).also {
                if (!it.exists()) {
                    it.parentFile?.mkdirs()
                    it.createNewFile()
                }
            }
            FileOutputStream(file).use { fos ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos)
            }
            Log.d(TAG, "通过 ARSC 写入图标: ${file.absolutePath}")
        }.onFailure { e ->
            Log.w(TAG, "通过 ARSC 写入图标失败", e)
        }
    }

    private fun copyAssetsRecursively(assetPath: String, targetFile: File) {
        if (targetFile.isFile && targetFile.exists()) return
        val list = mAssetManager.list(assetPath) ?: return
        if (list.isEmpty()) /* asset is a file */ {
            // 使用黑名单：排除不需要的文件类型
            val fileName = assetPath.substringAfterLast('/')
            val fileExt = fileName.substringAfterLast('.', "").lowercase()
            val excludedExtensions = listOf("tmp", "temp", "log", "bak", "swp")
            
            // 检查是否在白名单中（保留向后兼容）或不在黑名单中
            val isInWhitelist = !assetPath.contains(File.separatorChar) && mAssetsFileIncludes.contains(assetPath)
            val isNotExcluded = fileExt !in excludedExtensions && !fileName.startsWith(".")
            
            if (isInWhitelist || isNotExcluded) {
                mAssetManager.open(assetPath).use { input ->
                    FileOutputStream(targetFile.absolutePath).use { output ->
                        input.copyTo(output)
                        output.flush()
                    }
                }
            }
        } else /* asset is folder */ {
            if (mAssetsDirExcludes.any { assetPath.matches(Regex("$it(/[^/]+)*")) }) {
                return
            }
            targetFile.delete()
            targetFile.mkdir()
            list.forEach {
                val sourcePath = if (assetPath.isEmpty()) it else "$assetPath/$it"
                copyAssetsRecursively(sourcePath, File(targetFile, it))
            }
        }
    }

    @Throws(Exception::class)
    fun sign() = also {
        mProgressCallback?.let { callback -> GlobalAppContext.post { callback.onSign(this) } }

        // 打包前检查插件 APK 是否存在
        if (mProjectConfig.isEncryptAsPlugin) {
            val pluginApkPath = File(buildPath, "assets/project/plugins/${mProjectConfig.packageName}.plugin.apk")
            if (pluginApkPath.exists()) {
                Log.d(TAG, "签名前确认: 插件 APK 存在，大小 = ${pluginApkPath.length()} 字节")
            } else {
                Log.e(TAG, "签名前警告: 插件 APK 不存在！路径 = ${pluginApkPath.absolutePath}")
            }
        }

        val fos = FileOutputStream(outApkFile)
        TinySign.sign(File(buildPath), fos)
        fos.close()

        // 签名后验证插件 APK 是否被打包进去
        if (mProjectConfig.isEncryptAsPlugin) {
            Log.d(TAG, "TinySign 完成，验证插件 APK 是否在生成的 APK 中...")
            try {
                val apkFile = java.util.zip.ZipFile(outApkFile)
                val pluginEntry = apkFile.getEntry("assets/project/plugins/${mProjectConfig.packageName}.plugin.apk")
                if (pluginEntry != null) {
                    Log.d(TAG, "✓ 插件 APK 已成功打包，压缩后大小: ${pluginEntry.compressedSize} 字节")
                } else {
                    Log.e(TAG, "✗ 插件 APK 未被打包进 APK 文件！")
                    // 列出所有 assets 目录内容
                    Log.e(TAG, "APK 中的 assets 内容:")
                    apkFile.entries().asSequence()
                        .filter { it.name.startsWith("assets/") }
                        .forEach { Log.e(TAG, "  - ${it.name}") }
                }
                apkFile.close()
            } catch (e: Exception) {
                Log.e(TAG, "验证插件 APK 失败", e)
            }
        }

        val defaultKeyStoreFile = File(buildPath, "default_key_store.bks")
        val tmpOutputApk = File(buildPath, "temp.apk")
        FileUtils.copyInputStreamToFile(GlobalAppContext.get().assets.open("default_key_store.bks"), defaultKeyStoreFile)

        val signer = ApkSigner(outApkFile, tmpOutputApk).apply {
            useDefaultSignatureVersion = false
            v1SigningEnabled = "V1" in mProjectConfig.signatureScheme
            v2SigningEnabled = "V2" in mProjectConfig.signatureScheme
            v3SigningEnabled = "V3" in mProjectConfig.signatureScheme
            v4SigningEnabled = "V4" in mProjectConfig.signatureScheme
        }

        var keyStoreFile = defaultKeyStoreFile
        var password = "AutoJs6"
        var alias = "AutoJs6"
        var aliasPassword = "AutoJs6"

        mProjectConfig.keyStore?.let {
            keyStoreFile = File(it.absolutePath)
            password = AESUtils.decrypt(it.password)
            alias = it.alias
            aliasPassword = AESUtils.decrypt(it.aliasPassword)
        }

        // 使用 ApkSigner 重新签名
        if (!signer.signRelease(keyStoreFile, password, alias, aliasPassword)) {
            throw java.lang.RuntimeException("Failed to re-sign using ApkSigner")
        }

        try {
            FileUtils.copyFile(tmpOutputApk, outApkFile)
        } catch (e: java.lang.Exception) {
            throw java.lang.RuntimeException(e)
        }
    }

    fun cleanWorkspace() = also {
        mProgressCallback?.let { callback -> GlobalAppContext.post { callback.onClean(this) } }
        delete(File(buildPath))
    }

    @Throws(IOException::class)
    fun setArscPackageName(packageName: String?) = also { mArscPackageName = packageName }

    @Throws(IOException::class)
    private fun buildArsc() {
        val oldArsc = File(buildPath, "resources.arsc")
        val newArsc = File(buildPath, "resources.arsc.new")
        val decoder = ARSCDecoder(BufferedInputStream(FileInputStream(oldArsc)), null, false)
        decoder.CloneArsc(FileOutputStream(newArsc), mArscPackageName, true)
        oldArsc.delete()
        newArsc.renameTo(oldArsc)
    }

    private fun delete(file: File) {
        file.apply { if (isDirectory) listFiles()?.forEach { delete(it) } }.also { it.delete() }
    }

    interface ProgressCallback {

        fun onPrepare(builder: ApkBuilder)
        fun onBuild(builder: ApkBuilder)
        fun onSign(builder: ApkBuilder)
        fun onClean(builder: ApkBuilder)

    }

    private inner class ManifestEditorWithAuthorities(manifestInputStream: InputStream?) : ManifestEditor(manifestInputStream) {
        override fun onAttr(attr: AxmlWriter.Attr) {
            attr.apply {

                // @Reference to aiselp (https://github.com/aiselp) by SuperMonster003 on Jan 18, 2025.
                //  ! https://github.com/aiselp/AutoX/blob/5b3303926082d591a166b1845702357406811aaf/app/src/main/java/org/autojs/autojs/build/ApkBuilder.kt#L175-L188
                if (!mProjectConfig.launchConfig.isSplashVisible && mSplashThemeId != 0 && value == mSplashThemeId) {
                    value = mNoSplashThemeId
                }

                when {
                    name.data == "authorities" -> (value as? StringItem)?.apply {
                        // @Reference to aiselp (https://github.com/aiselp) by SuperMonster003 on Apr 12, 2025.
                        //  ! https://github.com/aiselp/AutoX/commit/d085ccd41aafcf74d503bdf5ac08d021567945b2#diff-97c191813b60e8f000917ca5fe93dced97e688bdd48b25d212d03152d5f1678cR432
                        data = data.replace(INRT_APP_ID, mProjectConfig.packageName)
                    }
                    else -> super.onAttr(this)
                }
            }
        }

        override fun isPermissionRequired(permissionName: String): Boolean {
            return mProjectConfig.permissions.contains(permissionName)
        }
    }

    private fun copyLibrariesByConfig(config: ProjectConfig) {

        // @Hint by SuperMonster003 on Dec 11, 2023.
        //  ! The list contains only abi names not matching the canonical name itself.
        //  ! zh-CN: 这个列表仅含有不匹配规范名称本身的 abi 名称.
        val potentialAbiAliasList = mapOf(
            "arm64-v8a" to "arm64",
            "armeabi-v7a" to "arm",
        )

        config.abis.forEach { abiCanonicalName ->
            copyLibrariesByAbi(abiCanonicalName, abiCanonicalName)
            potentialAbiAliasList[abiCanonicalName]?.let { abiAliasName ->
                copyLibrariesByAbi(abiAliasName, abiCanonicalName)
            }
        }
    }

    private fun copyLibrariesByAbi(abiSrcName: String, abiDestName: String) {

        // @Reference to LZX284 (https://github.com/LZX284) by SuperMonster003 on Dec 11, 2023.
        //  ! http://pr.autojs6.com/187/files#diff-d932ac49867d4610f8eeb21b59306e8e923d016cbca192b254caebd829198856R61
        val srcLibDir = File(appApkFile.parent, LIBRARY_DIR).path

        mLibsIncludes.distinct().forEach { libName ->
            runCatching {
                File(srcLibDir, "$abiSrcName/$libName").takeIf { it.exists() }?.copyTo(
                    File(buildPath, "lib/$abiDestName/$libName"),
                    overwrite = true
                )
            }.onFailure { it.printStackTrace() }
        }
    }

    companion object {

        const val ICON_NAME = "ic_launcher"
        const val ICON_RES_DIR = "mipmap"
        const val LIBRARY_DIR = "lib"

        const val TEMPLATE_APK_NAME = "template.apk"
        const val INRT_APP_ID = "org.richauto.autojs6.inrt"

        private val TAG = ApkBuilder::class.java.simpleName

        private val globalContext: Context by lazy { GlobalAppContext.get() }

        val appApkFile by lazy {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                File(globalContext.packageManager.getApplicationInfo(globalContext.packageName, ApplicationInfoFlags.of(GET_SHARED_LIBRARY_FILES.toLong())).sourceDir)
            } else {
                File(globalContext.packageManager.getApplicationInfo(globalContext.packageName, 0).sourceDir)
            }
        }

    }

    @Suppress("SpellCheckingInspection")
    enum class Libs(
        @JvmField val label: String,
        @JvmField val aliases: List<String> = emptyList(),
        @JvmField val enumerable: Boolean = true,
        internal val libsToInclude: List<String> = emptyList(),
        internal val assetFilesToInclude: List<String> = emptyList(),
        internal val assetDirsToExclude: List<String> = emptyList(),
    ) {

        TERMINAL_EMULATOR(
            label = "Terminal Emulator",
            enumerable = false,
            libsToInclude = listOf(
                "libjackpal-androidterm5.so",
                "libjackpal-termexec2.so",
            ),
        ),

        OPENCV(
            label = "OpenCV",
            aliases = listOf("cv"),
            libsToInclude = listOf(
                "libc++_shared.so",
                "libopencv_java4.so",
            ),
        ),

        MLKIT_OCR(
            label = "MLKit OCR",
            aliases = listOf("mlkit", "mlkitocr", "mlkit-ocr", "mlkit_ocr"),
            libsToInclude = listOf(
                "libmlkit_google_ocr_pipeline.so",
            ),
            assetDirsToExclude = listOf(
                "mlkit-google-ocr-models",
            ),
        ),

        PADDLE_OCR(
            label = "Paddle OCR",
            aliases = listOf("paddle", "paddleocr", "paddle-ocr", "paddle_ocr"),
            libsToInclude = listOf(
                "libc++_shared.so",
                "libpaddle_light_api_shared.so",
                "libNative.so",
                "libhiai.so",
                "libhiai_ir.so",
                "libhiai_ir_build.so",
            ),
            assetDirsToExclude = listOf(
                "models",
            )
        ),

        RAPID_OCR(
            label = "Rapid OCR",
            aliases = listOf("rapid", "rapidocr", "rapid-ocr", "rapid_ocr"),
            libsToInclude = listOf(
                "libRapidOcr.so",
            ),
            assetDirsToExclude = listOf(
                "labels",
            ),
        ),

        OPENCC(
            label = "OpenCC",
            aliases = listOf("cc"),
            libsToInclude = listOf(
                "libChineseConverter.so",
            ),
            assetDirsToExclude = listOf(
                "openccdata",
            ),
        ),

        PINYIN(
            label = "Pinyin",
            aliases = listOf("pin"),
            assetFilesToInclude = listOf(
                "dict-chinese-words.db.gzip",
                "dict-chinese-phrases.db.gzip",
                "dict-chinese-chars.db.gzip",
                "prob_emit.txt",
            ),
        ),

        MLKIT_BARCODE(
            label = "MLKit Barcode",
            aliases = listOf("barcode", "mlkit-barcode", "mlkit_barcode"),
            libsToInclude = listOf(
                "libbarhopper_v3.so",
            ),
            assetDirsToExclude = listOf(
                "mlkit_barcode_models",
            ),
        ),

        MEDIA_INFO(
            label = "MediaInfo",
            aliases = listOf("mediainfo", "media-info", "media_info"),
            libsToInclude = listOf(
                "libmediainfo.so",
            ),
        ),

        IMAGE_QUANT(
            label = "Image Quantization",
            aliases = listOf("imagequant", "image-quant", "image-quantization", "image_quant", "image_quantization"),
            libsToInclude = listOf(
                "libpng.so",
                "libpng16d.so",
                "libpngquant_bridge.so",
            ),
        ),

        NCNN_YOLOV8_SEG(
            label = "YOLO NCNN",
            aliases = listOf("yolo", "yolov8", "yolo-ncnn", "ncnn-yolo", "ncnn_yolov8_seg"),
            libsToInclude = listOf(
                "libyolov8ncnn.so",
                "libncnn.so",
                "libc++_shared.so",
            ),
        ),

        ;

        fun ensureLibFiles(moduleName: String = label) {
            if (!isInrt) return
            val nativeLibraryDir = File(globalContext.applicationInfo.nativeLibraryDir)
            val primaryNativeLibraries = nativeLibraryDir.list()?.toList() ?: emptyList()
            if (!primaryNativeLibraries.containsAll(libsToInclude)) {
                throw Exception(globalContext.getString(R.string.error_module_does_not_work_due_to_the_lack_of_necessary_library_files, moduleName))
            }
        }

        companion object {

            val defaultLibsToInclude = listOf(
                TERMINAL_EMULATOR,
            ).flatMap { it.libsToInclude }

            val defaultAssetFilesToInclude = listOf(
                "init.js", "roboto_medium.ttf",
            )

            val defaultAssetDirsToExclude = listOf(
                "doc", "docs", "editor", "indices", "js-beautify", "sample", "stored-locales",
            ) + Libs.entries.flatMap { it.assetDirsToExclude }

        }

    }

}