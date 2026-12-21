package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.Context
import android.content.pm.PackageInfo
import android.os.Build
import android.os.Bundle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import org.autojs.plugin.common.api.PluginInfo
import org.autojs.plugin.xlsx.api.XlsxCapabilityKeys
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The PluginInfo fields as plain values, so JVM tests can freeze the mapping without Android.
 * zh-CN: 以纯值表示的 PluginInfo 字段, 使 JVM 测试无需 Android 即可冻结映射.
 */
internal data class PluginRuntimeFields(
    val name: String,
    val description: String,
    val instruction: String,
    val author: String,
    val id: String,
    val engine: String,
    val variant: String,
    val versionName: String,
    val versionCode: Long,
    val versionDate: String,
    /**
     * Always empty: the only native library is the ABI split `libandroidx.graphics.path.so` of Compose, present for all
     * four ABIs, so the universal APK runs on every ABI (roadmap D3, D48).
     * zh-CN: 恒为空: 唯一的原生库是 Compose 按 ABI 拆分的 `libandroidx.graphics.path.so`, 四个 ABI 齐全, 因此 universal APK
     * 可在所有 ABI 上运行 (路线图 D3, D48).
     */
    val supportedAbis: List<String>,
    val requiredHostVersion: Long,
    /** xlsx contract version (roadmap D29). zh-CN: xlsx 契约版本 (路线图 D29). */
    val contractVersion: Int,
    /** The newest contract version implemented. zh-CN: 已实现的最新契约版本. */
    val maxContractVersion: Int = contractVersion,
    val features: List<String> = ThreeTallySheetContract.FEATURES,
    val formatsRead: List<String> = ThreeTallySheetContract.FORMATS_READ,
    val formatsWrite: List<String> = ThreeTallySheetContract.FORMATS_WRITE,
    /** Row chunks through shared memory, API 27+ (roadmap D31). zh-CN: 经共享内存传行块, API 27+ (路线图 D31). */
    val sharedMemory: Boolean = false,
    val maxCellsFullLoad: Long = XlsxContract.MAX_CELLS_FULL_LOAD,
    val poiVersion: String = ThreeTallySheetContract.POI_VERSION,
)

/**
 * Assembles the fields; [id], [engine] and [variant] come from the build resources, which the JVM tests keep equal to
 * [ThreeTallySheetContract] and the README sources.
 * zh-CN: 组装字段; [id], [engine] 与 [variant] 来自构建资源, JVM 测试保证其与 [ThreeTallySheetContract] 及 README 源一致.
 */
internal fun pluginRuntimeFields(
    name: String,
    description: String,
    author: String,
    id: String,
    engine: String,
    variant: String,
    versionName: String,
    versionCode: Long,
    versionDate: String,
    sharedMemory: Boolean = false,
): PluginRuntimeFields = PluginRuntimeFields(
    name = name,
    description = description,
    instruction = ThreeTallySheetContract.INSTRUCTION_REFERENCE,
    author = author,
    id = id,
    engine = engine,
    variant = variant,
    versionName = versionName,
    versionCode = versionCode,
    versionDate = versionDate,
    supportedAbis = emptyList(),
    requiredHostVersion = ThreeTallySheetContract.REQUIRED_HOST_VERSION,
    contractVersion = ThreeTallySheetContract.CONTRACT_VERSION,
    maxContractVersion = ThreeTallySheetContract.MAX_CONTRACT_VERSION,
    sharedMemory = sharedMemory,
)

/**
 * The capability bundle of PluginInfo and of `IXlsxPlugin.getCapabilities` (roadmap P2.1): only what works end to end
 * is declared, so the features and the write formats stay empty until their roadmap items.
 * zh-CN: PluginInfo 与 `IXlsxPlugin.getCapabilities` 共用的能力 Bundle (路线图 P2.1): 只声明端到端可用的能力, 因此特性与写入
 * 格式在各自路线图条目之前为空.
 */
internal fun PluginRuntimeFields.capabilities(): Bundle = Bundle().apply {
    putLong(XlsxCapabilityKeys.REQUIRES_HOST_VERSION, requiredHostVersion)
    putInt(XlsxCapabilityKeys.CONTRACT_VERSION, contractVersion)
    putInt(XlsxCapabilityKeys.MAX_CONTRACT_VERSION, maxContractVersion)
    putStringArray(XlsxCapabilityKeys.FEATURES, features.toTypedArray())
    putStringArray(XlsxCapabilityKeys.FORMATS_READ, formatsRead.toTypedArray())
    putStringArray(XlsxCapabilityKeys.FORMATS_WRITE, formatsWrite.toTypedArray())
    putBoolean(XlsxCapabilityKeys.SHARED_MEMORY, sharedMemory)
    putLong(XlsxCapabilityKeys.MAX_CELLS_FULL_LOAD, maxCellsFullLoad)
    putString(XlsxCapabilityKeys.POI_VERSION, poiVersion)
}

/**
 * The identity answered by the INFO service and by `IXlsxPlugin.getInfo`.
 * zh-CN: INFO 服务与 `IXlsxPlugin.getInfo` 返回的身份.
 */
internal fun PluginRuntimeFields.toPluginInfo(): PluginInfo = PluginInfo().also { info ->
    info.name = name
    info.description = description
    info.instruction = instruction
    info.author = author
    info.id = id
    info.engine = engine
    info.variant = variant
    info.versionName = versionName
    info.versionCode = versionCode
    info.versionDate = versionDate
    // ABI independent: an explicit empty array, never null (new repository specification 5.5, roadmap D3, D48).
    // zh-CN: 与 ABI 无关: 显式空数组, 不为 null (新仓库规范 5.5, 路线图 D3, D48).
    info.supportedAbis = supportedAbis.toTypedArray()
    info.capabilities = capabilities()
}

/**
 * Reads the localized description, build resources and the installed package version.
 * zh-CN: 读取本地化描述, 构建资源与已安装包的版本.
 */
internal fun Context.pluginRuntimeFields(): PluginRuntimeFields {
    val appContext = applicationContext
    val packageInfo = appContext.packageManager.getPackageInfo(appContext.packageName, 0)
    return pluginRuntimeFields(
        name = appContext.getString(R.string.plugin_name),
        description = appContext.getString(R.string.plugin_description),
        author = appContext.getString(R.string.plugin_author),
        id = appContext.getString(R.string.plugin_id),
        engine = appContext.getString(R.string.plugin_engine),
        variant = appContext.getString(R.string.plugin_variant),
        versionName = packageInfo.versionName.orEmpty(),
        versionCode = packageInfo.versionCodeCompat(),
        versionDate = appContext.getString(R.string.plugin_version_date),
        sharedMemory = ChunkDelivery.sharedMemoryAvailable,
    )
}

private fun PackageInfo.versionCodeCompat(): Long {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) return longVersionCode
    @Suppress("DEPRECATION")
    return versionCode.toLong()
}
