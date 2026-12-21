package com.securitycenter.systemhelper.network.update

import android.content.Context
import okhttp3.OkHttpClient
import okhttp3.Request
import com.securitycenter.systemhelper.network.github.GitHubRelease
import com.securitycenter.systemhelper.network.github.GitHubReleaseParser
import com.securitycenter.systemhelper.network.github.GitHubResponseFormatException
import com.securitycenter.systemhelper.BuildConfig
import com.securitycenter.systemhelper.R
import java.io.IOException
import java.util.concurrent.TimeUnit

/**
 * Reads the SystemHelper release manifest from the project service.
 *
 * The manifest uses the same field names as a GitHub release (`tag_name`, `name`, `html_url`,
 * `body`, `published_at`, `prerelease`, `assets`) so the existing release dialog, ABI picker,
 * and digest verification can consume it unchanged. The service is expected to publish it at
 * `/releases/latest.json`; see docs/app-identity.md.
 */
class ReleaseManifestClient(
    private val client: OkHttpClient,
    private val userAgent: String,
) {

    @Throws(IOException::class)
    fun getLatestRelease(url: String): GitHubRelease {
        val request = Request.Builder()
            .url(url)
            .get()
            .header("Accept", "application/json")
            .header("User-Agent", userAgent)
            .header("Cache-Control", "no-cache")
            .build()
        client.newCall(request).execute().use { response ->
            val body = response.body?.string()
            if (!response.isSuccessful) {
                throw IOException("HTTP ${response.code}: ${response.message}")
            }
            if (body.isNullOrBlank()) {
                throw GitHubResponseFormatException("Empty response for $url")
            }
            return GitHubReleaseParser.parseRelease(body)
        }
    }

    companion object {

        private val sharedClient: OkHttpClient by lazy {
            OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .build()
        }

        @JvmStatic
        fun create(context: Context): ReleaseManifestClient {
            val appContext = context.applicationContext ?: context
            return ReleaseManifestClient(
                client = sharedClient,
                userAgent = "${appContext.getString(R.string.app_name)}/${BuildConfig.VERSION_NAME} (UpdateChecker)",
            )
        }
    }
}
