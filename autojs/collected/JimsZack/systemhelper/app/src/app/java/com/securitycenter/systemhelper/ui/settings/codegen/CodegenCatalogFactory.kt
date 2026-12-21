package com.securitycenter.systemhelper.ui.settings.codegen

import android.content.Context
import androidx.annotation.RawRes
import okhttp3.OkHttpClient
import com.securitycenter.systemhelper.core.accessibility.codegen.store.ModelCatalogConfiguration
import com.securitycenter.systemhelper.core.accessibility.codegen.store.ModelCatalogRepository
import com.securitycenter.systemhelper.ui.edit.editor.ace.font.OkHttpFontCatalogFetcher
import com.securitycenter.systemhelper.BuildConfig
import com.securitycenter.systemhelper.R

/** Android resource/path adapter; the repository and its trust policy remain JVM-testable.
 * zh-CN: 仅适配 Android 资源与目录; 仓库与信任校验保留为可在 JVM 测试的纯 Kotlin. */
object CodegenCatalogFactory {
    fun create(context: Context, client: OkHttpClient = OkHttpClient()): ModelCatalogRepository {
        val app = context.applicationContext
        val selected = CodegenCatalogBuildConfiguration.resources()
        if (!BuildConfig.DEBUG) selected.configuration.requireProduction()
        return selected.configuration.createRepository(
            noBackupDirectory = app.noBackupFilesDir,
            hostVersionCode = BuildConfig.VERSION_CODE,
            publicKeyBytes = app.resources.openRawResource(selected.publicKeyResource).use { it.readBytes() },
            bootstrapEnvelopeBytes = app.resources.openRawResource(selected.bootstrapResource).use { it.readBytes() },
            fetcher = OkHttpFontCatalogFetcher(client),
        )
    }
}

internal data class CodegenCatalogResources(
    val configuration: ModelCatalogConfiguration,
    @param:RawRes val publicKeyResource: Int,
    @param:RawRes val bootstrapResource: Int,
) {
    companion object {
        val PRODUCTION = CodegenCatalogResources(
            ModelCatalogConfiguration.PRODUCTION,
            R.raw.codegen_model_catalog_public_key_v1,
            R.raw.codegen_model_catalog_v1,
        )
    }
}
