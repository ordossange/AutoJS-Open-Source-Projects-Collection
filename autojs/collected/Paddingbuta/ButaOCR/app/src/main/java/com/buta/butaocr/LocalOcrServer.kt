package com.buta.butaocr

import fi.iki.elonen.NanoHTTPD
import org.json.JSONObject

class LocalOcrServer(
    private val engine: MiniOcrEngine,
    port: Int = 17171
) : NanoHTTPD("127.0.0.1", port) {

    override fun serve(session: IHTTPSession): Response {
        return try {
            when {
                session.method == Method.GET && session.uri == "/ping" -> {
                    jsonResponse(
                        JSONObject().apply {
                            put("code", 0)
                            put("msg", "pong")
                        }.toString()
                    )
                }

                session.method == Method.POST && session.uri == "/ocr" -> {
                    val files = HashMap<String, String>()
                    session.parseBody(files)

                    val body = files["postData"] ?: ""
                    val json = JSONObject(body)

                    val imageBase64 = json.optString("imageBase64", "")

                    if (imageBase64.isBlank()) {
                        return jsonResponse(
                            JSONObject().apply {
                                put("code", -1)
                                put("msg", "imageBase64 不能为空")
                            }.toString(),
                            Response.Status.BAD_REQUEST
                        )
                    }

                    val text = engine.recognizeBase64PngReal(imageBase64)

                    jsonResponse(
                        JSONObject().apply {
                            put("code", 0)
                            put("msg", "ok")
                            put("text", text)
                        }.toString()
                    )
                }

                else -> {
                    jsonResponse(
                        JSONObject().apply {
                            put("code", 404)
                            put("msg", "not found")
                        }.toString(),
                        Response.Status.NOT_FOUND
                    )
                }
            }
        } catch (e: Exception) {
            jsonResponse(
                JSONObject().apply {
                    put("code", -500)
                    put("msg", e.javaClass.simpleName + ": " + (e.message ?: "unknown error"))
                }.toString(),
                Response.Status.INTERNAL_ERROR
            )
        }
    }

    private fun jsonResponse(
        body: String,
        status: Response.Status = Response.Status.OK
    ): Response {
        return newFixedLengthResponse(status, "application/json; charset=utf-8", body)
    }
}