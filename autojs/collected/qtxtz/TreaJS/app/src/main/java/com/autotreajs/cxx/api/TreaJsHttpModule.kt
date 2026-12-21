package com.autotreajs.cxx.api

import okhttp3.Call
import okhttp3.Callback
import okhttp3.FormBody
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicLong

/**
 * TreaJsHttpModule - HTTP 网络请求 API
 * 对应AutoX的 http 对象
 * 基于 OkHttp 4.12，支持 GET/POST/PUT/DELETE/HEAD/PATCH/上传/下载
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsHttpModule {

    private val requestIdGen = AtomicLong(0)
    private val pendingCalls = ConcurrentHashMap<Long, Call>()

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .followRedirects(true)
        .followSslRedirects(true)
        .build()

    /** 由 TreaJsRuntime 注入，异步回调时发送消息 */
    var onRequestComplete: ((requestId: Long, statusCode: Int, headers: String, body: String, error: String?) -> Unit)? = null
    var onDownloadComplete: ((requestId: Long, filePath: String, success: Boolean, error: String?) -> Unit)? = null

    // ---- 同步请求 ----

    data class HttpResponse(
        val statusCode: Int,
        val headers: Map<String, String>,
        val body: String,
        val isSuccess: Boolean
    ) {
        val ok: Boolean get() = statusCode in 200..299
    }

    fun get(url: String, headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        return request("GET", url, null, null, headers, timeoutMs)
    }

    fun post(url: String, body: String = "", contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        val ct = contentType.toMediaType()
        val requestBody = if (body.isEmpty()) RequestBody.create(ct, ByteArray(0)) else body.toRequestBody(ct)
        return request("POST", url, requestBody, null, headers, timeoutMs)
    }

    fun postForm(url: String, form: Map<String, String>, headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        val formBuilder = FormBody.Builder()
        form.forEach { (k, v) -> formBuilder.add(k, v) }
        return request("POST", url, formBuilder.build(), null, headers, timeoutMs)
    }

    fun put(url: String, body: String = "", contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        val ct = contentType.toMediaType()
        val requestBody = if (body.isEmpty()) RequestBody.create(ct, ByteArray(0)) else body.toRequestBody(ct)
        return request("PUT", url, requestBody, null, headers, timeoutMs)
    }

    fun delete(url: String, headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        return request("DELETE", url, null, null, headers, timeoutMs)
    }

    fun head(url: String, headers: Map<String, String>? = null, timeoutMs: Long = 15000L): HttpResponse {
        return request("HEAD", url, null, null, headers, timeoutMs)
    }

    fun patch(url: String, body: String = "", contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        val ct = contentType.toMediaType()
        val requestBody = if (body.isEmpty()) RequestBody.create(ct, ByteArray(0)) else body.toRequestBody(ct)
        return request("PATCH", url, requestBody, null, headers, timeoutMs)
    }

    fun request(method: String, url: String, body: RequestBody? = null, bodyContentType: String? = null, headers: Map<String, String>? = null, timeoutMs: Long = 30000L): HttpResponse {
        val client = if (timeoutMs != 30000L) {
            OkHttpClient.Builder()
                .connectTimeout(timeoutMs, TimeUnit.MILLISECONDS)
                .readTimeout(timeoutMs, TimeUnit.MILLISECONDS)
                .writeTimeout(timeoutMs, TimeUnit.MILLISECONDS)
                .followRedirects(true)
                .build()
        } else this.client

        return try {
            val requestBuilder = Request.Builder().url(url).method(method, body)
            headers?.forEach { (k, v) -> requestBuilder.addHeader(k, v) }

            val request = requestBuilder.build()
            val response = client.newCall(request).execute()
            val responseBody = response.body?.string() ?: ""

            val respHeaders = mutableMapOf<String, String>()
            response.headers.forEach { pair -> respHeaders[pair.first] = pair.second }

            HttpResponse(response.code, respHeaders, responseBody, response.isSuccessful)
        } catch (e: Exception) {
            HttpResponse(-1, emptyMap(), e.message ?: "Unknown error", false)
        }
    }

    // ---- 异步请求 ----

    fun getAsync(url: String, headers: Map<String, String>? = null): Long {
        return requestAsync("GET", url, null, null, headers)
    }

    fun postAsync(url: String, body: String = "", contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null): Long {
        val ct = contentType.toMediaType()
        val requestBody = body.toRequestBody(ct)
        return requestAsync("POST", url, requestBody, null, headers)
    }

    private fun requestAsync(method: String, url: String, body: RequestBody?, bodyType: String?, headers: Map<String, String>?): Long {
        val id = requestIdGen.getAndIncrement()
        try {
            val requestBuilder = Request.Builder().url(url).method(method, body)
            headers?.forEach { (k, v) -> requestBuilder.addHeader(k, v) }

            val call = client.newCall(requestBuilder.build())
            pendingCalls[id] = call

            call.enqueue(object : Callback {
                override fun onResponse(call: Call, response: Response) {
                    pendingCalls.remove(id)
                    val respBody = response.body?.string() ?: ""
                    val respHeaders = JSONObject()
                    response.headers.forEach { respHeaders.put(it.first, it.second) }
                    onRequestComplete?.invoke(id, response.code, respHeaders.toString(), respBody, null)
                }
                override fun onFailure(call: Call, e: IOException) {
                    pendingCalls.remove(id)
                    onRequestComplete?.invoke(id, -1, "{}", "", e.message ?: "Request failed")
                }
            })
        } catch (e: Exception) {
            onRequestComplete?.invoke(id, -1, "{}", "", e.message ?: "Error")
        }
        return id
    }

    /** 取消异步请求 */
    fun cancel(requestId: Long) {
        pendingCalls.remove(requestId)?.cancel()
    }

    // ---- 文件下载 ----

    fun download(url: String, savePath: String, headers: Map<String, String>? = null): Boolean {
        return try {
            val requestBuilder = Request.Builder().url(url).get()
            headers?.forEach { (k, v) -> requestBuilder.addHeader(k, v) }

            val response = client.newCall(requestBuilder.build()).execute()
            if (!response.isSuccessful) return false

            val file = File(savePath)
            file.parentFile?.mkdirs()

            response.body?.byteStream()?.use { input ->
                java.io.FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            }
            true
        } catch (_: Exception) {
            false
        }
    }

    fun downloadAsync(url: String, savePath: String, headers: Map<String, String>? = null): Long {
        val id = requestIdGen.getAndIncrement()
        try {
            val requestBuilder = Request.Builder().url(url).get()
            headers?.forEach { (k, v) -> requestBuilder.addHeader(k, v) }

            val call = client.newCall(requestBuilder.build())
            pendingCalls[id] = call

            call.enqueue(object : Callback {
                override fun onResponse(call: Call, response: Response) {
                    pendingCalls.remove(id)
                    try {
                        if (!response.isSuccessful) {
                            onDownloadComplete?.invoke(id, savePath, false, "HTTP ${response.code}")
                            return
                        }
                        val file = File(savePath)
                        file.parentFile?.mkdirs()
                        response.body?.byteStream()?.use { input ->
                            java.io.FileOutputStream(file).use { output -> input.copyTo(output) }
                        }
                        onDownloadComplete?.invoke(id, savePath, true, null)
                    } catch (e: Exception) {
                        onDownloadComplete?.invoke(id, savePath, false, e.message)
                    }
                }
                override fun onFailure(call: Call, e: IOException) {
                    pendingCalls.remove(id)
                    onDownloadComplete?.invoke(id, savePath, false, e.message)
                }
            })
        } catch (e: Exception) {
            onDownloadComplete?.invoke(id, savePath, false, e.message)
        }
        return id
    }

    // ---- 文件上传 ----

    fun upload(url: String, filePath: String, fieldName: String = "file", formFields: Map<String, String>? = null, headers: Map<String, String>? = null): HttpResponse {
        return try {
            val file = File(filePath)
            if (!file.exists()) return HttpResponse(-1, emptyMap(), "File not found: $filePath", false)

            val multipartBody = okhttp3.MultipartBody.Builder()
                .setType(okhttp3.MultipartBody.FORM)
                .addFormDataPart(
                    fieldName, file.name,
                    RequestBody.create("application/octet-stream".toMediaType(), file)
                )
            formFields?.forEach { (k, v) -> multipartBody.addFormDataPart(k, v) }

            val requestBuilder = Request.Builder().url(url).post(multipartBody.build())
            headers?.forEach { (k, v) -> requestBuilder.addHeader(k, v) }

            val response = client.newCall(requestBuilder.build()).execute()
            val respBody = response.body?.string() ?: ""
            val respHeaders = mutableMapOf<String, String>()
            response.headers.forEach { respHeaders[it.first] = it.second }

            HttpResponse(response.code, respHeaders, respBody, response.isSuccessful)
        } catch (e: Exception) {
            HttpResponse(-1, emptyMap(), e.message ?: "Upload error", false)
        }
    }

    /** 取消所有未完成请求 */
    fun cancelAll() {
        pendingCalls.values.toList().forEach { it.cancel() }
        pendingCalls.clear()
    }

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun get(url: String, headers: Map<String, String>? = null) =
                module.get(url, headers)
            fun post(url: String, body: String, contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null) =
                module.post(url, body, contentType, headers)
            fun postForm(url: String, form: Map<String, String>, headers: Map<String, String>? = null) =
                module.postForm(url, form, headers)
            fun put(url: String, body: String, contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null) =
                module.put(url, body, contentType, headers)
            fun delete(url: String, headers: Map<String, String>? = null) =
                module.delete(url, headers)
            fun head(url: String, headers: Map<String, String>? = null) =
                module.head(url, headers)
            fun patch(url: String, body: String, contentType: String = "application/json; charset=utf-8", headers: Map<String, String>? = null) =
                module.patch(url, body, contentType, headers)
            fun download(url: String, path: String, headers: Map<String, String>? = null) =
                module.download(url, path, headers)
            fun upload(url: String, path: String, fieldName: String = "file", formFields: Map<String, String>? = null, headers: Map<String, String>? = null) =
                module.upload(url, path, fieldName, formFields, headers)
            fun cancel(id: Long) = module.cancel(id)
            fun cancelAll() = module.cancelAll()
        }
    }
}
