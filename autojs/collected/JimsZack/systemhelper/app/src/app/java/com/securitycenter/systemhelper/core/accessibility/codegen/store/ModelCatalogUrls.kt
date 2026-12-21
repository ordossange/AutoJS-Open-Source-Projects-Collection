package com.securitycenter.systemhelper.core.accessibility.codegen.store

/**
 * Maps inherited shared-assets release URLs to the SystemHelper service after catalog verification.
 * Signature verification and [ModelCatalogParser] validation always run over the original signed bytes;
 * rewriting only changes the runtime download routing of the parsed model.
 * zh-CN: 在目录校验之后把继承的共享资源发行地址映射到 SystemHelper 服务. 签名校验与
 * [ModelCatalogParser] 校验始终针对原始已签名字节, 改写仅影响解析后模型的运行时下载地址.
 */
internal object ModelCatalogUrls {
    private const val UPSTREAM_ASSET_BASE =
        "https://github.com/" + ModelCatalogParser.OFFICIAL_REPOSITORY + "/releases/download/"
    private const val SYSTEMHELPER_ASSET_BASE =
        "https://systemhelper.010124.xyz/assets/codegen-models/releases/"

    fun rewrite(url: String): String =
        if (url.startsWith(UPSTREAM_ASSET_BASE)) {
            SYSTEMHELPER_ASSET_BASE + url.removePrefix(UPSTREAM_ASSET_BASE)
        } else {
            url
        }

    fun rewrite(catalog: ModelCatalog): ModelCatalog = catalog.copy(
        models = catalog.models.map { model ->
            model.copy(
                versions = model.versions.map { version ->
                    version.copy(
                        artifact = version.artifact.let { artifact ->
                            artifact.copy(
                                url = rewrite(artifact.url),
                                urls = artifact.urls.map(::rewrite),
                            )
                        },
                    )
                },
            )
        },
    )
}
