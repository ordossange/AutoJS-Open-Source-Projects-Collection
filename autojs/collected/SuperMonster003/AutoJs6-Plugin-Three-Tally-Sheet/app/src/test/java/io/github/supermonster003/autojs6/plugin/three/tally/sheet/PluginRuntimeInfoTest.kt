package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.pluginRuntimeFields
import org.autojs.plugin.explorer.api.ExplorerActionProtocol
import org.autojs.plugin.xlsx.api.XlsxActions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxIds
import org.autojs.plugin.xlsx.api.XlsxOps
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The pure PluginInfo field mapping and the identity published by the build, the Manifest and the README sources
 * (roadmap 5.5, D3, D45, D48). The Android-backed `toPluginInfo()` / `capabilities()` mapping is exercised by the
 * device contract test.
 * zh-CN: 纯数据的 PluginInfo 字段映射, 以及构建, Manifest 与 README 源发布的身份 (路线图 5.5 节, D3, D45, D48). 依赖 Android
 * 的 `toPluginInfo()` / `capabilities()` 映射由设备契约测试覆盖.
 */
class PluginRuntimeInfoTest {

    @Test
    fun `runtime fields keep the identity, the package version and no ABI`() {
        val fields = pluginRuntimeFields(
            name = "3-Tally Sheet",
            description = "Spreadsheet",
            author = "SuperMonster003",
            id = "three-tally-sheet",
            engine = "xlsx",
            variant = "default",
            versionName = "1.0.0",
            versionCode = 3L,
            versionDate = "Nov 12, 2026",
        )
        assertEquals("3-Tally Sheet", fields.name)
        assertEquals("Spreadsheet", fields.description)
        assertEquals("@raw/plugin_instruction", fields.instruction)
        assertEquals(ThreeTallySheetContract.INSTRUCTION_REFERENCE, fields.instruction)
        assertEquals("SuperMonster003", fields.author)
        assertEquals("three-tally-sheet", fields.id)
        assertEquals("xlsx", fields.engine)
        assertEquals("default", fields.variant)
        assertEquals("1.0.0", fields.versionName)
        assertEquals(3L, fields.versionCode)
        assertEquals("Nov 12, 2026", fields.versionDate)
        // Roadmap D3 / D48: the Compose library exists for all four ABIs, so the universal APK reports an empty list.
        assertEquals(emptyList<String>(), fields.supportedAbis)
        // Roadmap D466: the first local build of host 6.8.1 with xlsx contract version 2 (D234).
        assertEquals(6642L, fields.requiredHostVersion)
        assertEquals(ThreeTallySheetContract.REQUIRED_HOST_VERSION, fields.requiredHostVersion)
        assertEquals(1, fields.contractVersion)
        // Roadmap P2.1: only what works end to end; shared memory is decided by the device API level.
        // zh-CN: 路线图 P2.1: 只声明端到端可用的能力; 是否使用共享内存由设备 API 级别决定.
        // Roadmap D266: contract 2 is the maximum (its AIDL is implemented), the baseline stays 1.
        // zh-CN: 路线图 D266: 契约 2 是最大版本 (其 AIDL 已实现), 基线仍为 1.
        assertEquals(2, fields.maxContractVersion)
        // Roadmap P2.7: xlsx agile and xls RC4 encryption; P2.4: formula evaluation; P2.5: conditional formats and
        // validations; P2.3: images and the streaming writer; P3.4: the script viewer session; D114: the viewer takeover;
        // P7.3: encrypted ods; P8.1: the chart methods of a workbook; P8.3: charts of the streaming writer; P9.4: template filling;
        // P10.2: rendering to images.
        // zh-CN: 路线图 P2.7: xlsx agile 与 xls RC4 加密; P2.4: 公式计算; P2.5: 条件格式与数据有效性; P2.3: 图片与流式写入器; P3.4: 脚本查看器会话; D114: 查看器接管;
        // P7.3: 加密 ods; P8.1: 工作簿的图表方法; P8.3: 流式写入器的图表; P9.4: 模板填充; P10.2: 转图片.
        assertEquals(
            listOf(
                "encryptionAgile", "encryptionRc4", "formulaEvaluation", "conditionalFormats", "validations", "images", "streamWrite", "viewer", "viewerReplace",
                "odsEncryption", "charts", "writerCharts", "fill", "renderImage",
            ),
            fields.features,
        )
        assertEquals(listOf("xlsx", "xlsm", "xls", "csv", "tsv", "ods"), fields.formatsRead)
        assertTrue(XlsxContract.FORMATS.containsAll(fields.formatsRead))
        assertEquals(listOf("xlsx", "xlsm", "xls", "csv", "tsv", "ods"), fields.formatsWrite)
        assertEquals(false, fields.sharedMemory)
        assertEquals(XlsxContract.MAX_CELLS_FULL_LOAD, fields.maxCellsFullLoad)
        assertEquals("5.5.1", fields.poiVersion)
    }

    @Test
    fun `identity constants follow roadmap 5_5 and the host contract`() {
        assertEquals("three-tally-sheet", ThreeTallySheetContract.PLUGIN_ID)
        assertEquals("xlsx", ThreeTallySheetContract.ENGINE)
        assertEquals("default", ThreeTallySheetContract.VARIANT)
        assertEquals("org.autojs.plugin.INFO", ThreeTallySheetContract.INFO_ACTION)
        assertEquals(ThreeTallySheetContract.PLUGIN_ID, ThreeTallySheetContract.INFO_CATEGORY)
        assertEquals("org.autojs.plugin.XLSX", ThreeTallySheetContract.SERVICE_ACTION)
        assertEquals(XlsxActions.SERVICE_ACTION, ThreeTallySheetContract.SERVICE_ACTION)
        assertEquals("xlsx", ThreeTallySheetContract.SERVICE_CATEGORY)
        assertEquals("org.autojs.permission.PLUGIN", ThreeTallySheetContract.PLUGIN_PERMISSION)
        assertEquals("org.autojs.plugin.XLSX_VIEWER_OPEN", ThreeTallySheetContract.VIEWER_ACTION)
        assertEquals("org.autojs.plugin.EXPLORER_ACTION", ThreeTallySheetContract.EXPLORER_ACTION)
        assertEquals(ExplorerActionProtocol.VERSION, ThreeTallySheetContract.EXPLORER_PROTOCOL_VERSION)
        assertEquals(1, ThreeTallySheetContract.CONTRACT_VERSION)
        assertEquals(XlsxContract.MIN_CONTRACT_VERSION, ThreeTallySheetContract.CONTRACT_VERSION)
        assertEquals(2, ThreeTallySheetContract.MAX_CONTRACT_VERSION)
        assertEquals(XlsxContract.MAX_CONTRACT_VERSION, ThreeTallySheetContract.MAX_CONTRACT_VERSION)
        assertTrue(XlsxContract.supportsContractVersion(ThreeTallySheetContract.CONTRACT_VERSION))
        assertTrue(XlsxContract.supportsContractVersion(ThreeTallySheetContract.MAX_CONTRACT_VERSION))
        assertTrue(XlsxOps.ALL.containsAll(ThreeTallySheetContract.IMPLEMENTED_OPS))
        // Roadmap P2.1 / P2.2 / P2.6 / P2.7: open, the reads, sniff, csvRecode, encrypt and decrypt; P2.3: create, the cell
        // writes, styles, sheet props, images, sheet and row / column operations, save and the streaming writer; P2.5: the rules;
        // P2.8: the tools (convert, merge, dedupe, planSplit and split); P2.4: recalc; P3.4: openViewer; P9.4: fill;
        // P10.2 / P10.3: planRenderImage and renderImage.
        // zh-CN: 路线图 P2.1 / P2.2 / P2.6 / P2.7: 打开, 各读取操作, sniff, csvRecode, encrypt 与 decrypt; P2.3: 新建, 单元格写入,
        // 样式, 工作表属性, 图片, 工作表与行列操作, 保存以及流式写入器; P2.5: 规则; P2.8: 工具 (convert, merge, dedupe, planSplit
        // 与 split); P2.4: recalc; P3.4: openViewer; P9.4: fill; P10.2 / P10.3: planRenderImage 与 renderImage.
        assertEquals(
            listOf(
                "open", "info", "sheetInfo", "readRows", "streamRows", "getCell", "find", "sniff", "csvRecode",
                "create", "writeRows", "setCells", "setStyles", "setSheetProps", "addImage", "sheetOps", "rowColumnOps", "save",
                "createWriter", "encrypt", "decrypt", "addRule", "getRules", "clearRules",
                "convert", "merge", "dedupe", "planSplit", "split", "recalc", "openViewer", "fill", "planRenderImage", "renderImage",
            ),
            ThreeTallySheetContract.IMPLEMENTED_OPS,
        )
        assertEquals(ThreeTallySheetContract.IMPLEMENTED_OPS.distinct(), ThreeTallySheetContract.IMPLEMENTED_OPS)
        assertTrue(XlsxOps.RUN.containsAll(listOf(XlsxOps.SNIFF, XlsxOps.CSV_RECODE)))
        assertEquals(XlsxIds.PLUGIN_ID, ThreeTallySheetContract.PLUGIN_ID)
        assertEquals(XlsxIds.ENGINE, ThreeTallySheetContract.ENGINE)
        assertEquals(XlsxIds.DEFAULT_PACKAGE_NAME, PACKAGE_NAME)
        assertTrue(
            "the host refuses a plugin that requires less than its own floor",
            ThreeTallySheetContract.REQUIRED_HOST_VERSION >= XlsxIds.REQUIRED_HOST_VERSION_CODE,
        )
        assertEquals("NOT_IMPLEMENTED", ThreeTallySheetContract.NOT_IMPLEMENTED)
        // Roadmap 5.5 / D10 / P7.5: csv, tsv, xls, xlsx, xlsm and ods reach the viewer by MIME type and by file name.
        assertEquals(listOf("csv", "tsv", "xls", "xlsx", "xlsm", "ods"), ThreeTallySheetContract.VIEWER_EXTENSIONS)
        assertEquals(ThreeTallySheetContract.VIEWER_MIME_TYPES.distinct(), ThreeTallySheetContract.VIEWER_MIME_TYPES)
    }

    @Test
    fun `the build publishes the same identity as the constants and builds one universal APK`() {
        val build = RepositoryFiles.text("app/build.gradle.kts")
        assertTrue(build.contains("val globalApplicationId = \"$PACKAGE_NAME\""))
        assertTrue(build.contains("namespace = globalApplicationId"))
        assertTrue(build.contains("applicationId = globalApplicationId"))
        assertTrue(build.contains("resValue(\"string\", \"app_name\", \"3-Tally Sheet\")"))
        assertTrue(build.contains("resValue(\"string\", \"plugin_name\", \"3-Tally Sheet\")"))
        assertTrue(build.contains("resValue(\"string\", \"plugin_author\", \"SuperMonster003\")"))
        assertTrue(build.contains("resValue(\"string\", \"plugin_id\", \"${ThreeTallySheetContract.PLUGIN_ID}\")"))
        assertTrue(build.contains("resValue(\"string\", \"plugin_engine\", \"${ThreeTallySheetContract.ENGINE}\")"))
        assertTrue(build.contains("resValue(\"string\", \"plugin_variant\", \"${ThreeTallySheetContract.VARIANT}\")"))
        assertTrue(build.contains("resValue(\"string\", \"plugin_requires_host_version\", \"\$requiredHostVersion\")"))
        // The minimum host build is changed in the build script, the constant and the README sources together.
        assertTrue(build.contains("val requiredHostVersion = ${ThreeTallySheetContract.REQUIRED_HOST_VERSION}\n"))
        // Roadmap D48: one universal APK; the release task allows exactly the Compose library, stored uncompressed.
        assertFalse("no ABI splits (roadmap D48)", build.contains("splits {"))
        assertTrue(build.contains("abi.enableSplit = false"))
        assertTrue(build.contains("register(\"appendDigestToReleasedFiles\")"))
        assertTrue(
            build.contains(
                "val allowedNativeLibraries = listOf(\"arm64-v8a\", \"armeabi-v7a\", \"x86_64\", \"x86\").map { \"lib/\$it/libandroidx.graphics.path.so\" }",
            ),
        )
        assertTrue(build.contains("nativeAlignment { expectNoNativeLibraries.set(false) }"))
        assertTrue(build.contains("check(natives.all { it.method == ZipEntry.STORED })"))
        assertTrue(build.contains("ApkVerifier.Builder(apk).build().verify()"))
        // The runtime dependency lock gates `check` and release builds.
        assertTrue(build.contains("named(\"check\") { dependsOn(\"verifyRuntimeDependencyLock\") }"))
        assertTrue(build.contains("matching { it.name == \"preReleaseBuild\" }.configureEach { dependsOn(\"verifyRuntimeDependencyLock\") }"))
        // Roadmap D26 / D27 / P0.1: POI comes only from the checked-in shaded jar, verified against its digest.
        assertTrue(build.contains("implementation(files(poiShadedJar))"))
        assertTrue(build.contains("rootProject.file(\"libs/poi-shaded.sha256\")"))
        assertTrue(RepositoryFiles.text("gradle/libs.versions.toml").contains("poi = \"5.5.1\""))

        val settings = RepositoryFiles.text("settings.gradle.kts")
        assertTrue(settings.contains("rootProject.name = \"autojs6-plugin-three-tally-sheet\""))
    }

    @Test
    fun `the README sources publish the same identity as the constants`() {
        val common = RepositoryFiles.text(".readme/common.json")
        mapOf(
            "plugin_application_id" to PACKAGE_NAME,
            "plugin_id" to ThreeTallySheetContract.PLUGIN_ID,
            "plugin_engine" to ThreeTallySheetContract.ENGINE,
            "plugin_variant" to ThreeTallySheetContract.VARIANT,
            "info_action" to ThreeTallySheetContract.INFO_ACTION,
            "info_category" to ThreeTallySheetContract.INFO_CATEGORY,
            "discovery_action" to ThreeTallySheetContract.SERVICE_ACTION,
            "discovery_category" to ThreeTallySheetContract.SERVICE_CATEGORY,
            "viewer_action" to ThreeTallySheetContract.VIEWER_ACTION,
            "required_host_version_code" to ThreeTallySheetContract.REQUIRED_HOST_VERSION.toString(),
            "poi_version" to "5.5.1",
            "app_name" to "3-Tally Sheet",
        ).forEach { (key, value) ->
            assertTrue(".readme/common.json must publish $key = $value", common.contains("\"$key\": \"$value\""))
        }
    }

    @Test
    fun `the package of the Kotlin sources is the application id`() {
        assertEquals(PACKAGE_NAME, ThreeTallySheetContract::class.java.packageName)
    }

    private companion object {
        const val PACKAGE_NAME = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
    }

}
