package com.gpo.payoutagent;

import org.json.JSONObject;

import java.io.File;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class GatewayClient {
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    private final OkHttpClient http;
    private final String baseUrl;

    public GatewayClient(String baseUrl) {
        this.baseUrl = baseUrl.replaceAll("/$", "");
        this.http = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .build();
    }

    /** 上传截图(multipart)到 /devices/screen。 */
    public void uploadScreen(String deviceCode, byte[] jpeg, int w, int h) throws Exception {
        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("device_code", deviceCode)
                .addFormDataPart("width", String.valueOf(w))
                .addFormDataPart("height", String.valueOf(h))
                .addFormDataPart("file", "screen.jpg", RequestBody.create(jpeg, MediaType.get("image/jpeg")))
                .build();
        Request req = new Request.Builder().url(baseUrl + "/devices/screen").post(body).build();
        try (Response res = http.newCall(req).execute()) {
            if (!res.isSuccessful()) throw new Exception("screen upload HTTP " + res.code());
        }
    }

    /** GET, unwrap {ok, data} envelope, return data (may be null). */
    public JSONObject get(String path) throws Exception {
        Request req = new Request.Builder()
                .url(baseUrl + path)
                .get()
                .build();
        try (Response res = http.newCall(req).execute()) {
            String text = res.body() != null ? res.body().string() : "";
            JSONObject json;
            try {
                json = new JSONObject(text);
            } catch (Exception e) {
                throw new Exception("Non-JSON: " + text.substring(0, Math.min(text.length(), 120)));
            }
            if (!json.optBoolean("ok", false)) {
                throw new Exception(json.optString("message", "API error at " + path));
            }
            return json.optJSONObject("data");
        }
    }

    /** POST JSON, unwrap {ok, data} envelope, return data (may be null). */
    public JSONObject post(String path, JSONObject body) throws Exception {
        Request req = new Request.Builder()
                .url(baseUrl + path)
                .post(RequestBody.create(body.toString(), JSON))
                .build();
        try (Response res = http.newCall(req).execute()) {
            String text = res.body() != null ? res.body().string() : "";
            JSONObject json;
            try {
                json = new JSONObject(text);
            } catch (Exception e) {
                throw new Exception("Non-JSON: " + text.substring(0, Math.min(text.length(), 120)));
            }
            if (!json.optBoolean("ok", false)) {
                throw new Exception(json.optString("message", "API error at " + path));
            }
            return json.optJSONObject("data");
        }
    }

    // ── Test connection ───────────────────────────────────────────────────────

    public static class TestResult {
        public final String requestUrl;
        public final int    httpStatus;
        public final String responseBody;
        public final String error;

        TestResult(String requestUrl, int httpStatus, String responseBody, String error) {
            this.requestUrl   = requestUrl;
            this.httpStatus   = httpStatus;
            this.responseBody = responseBody;
            this.error        = error;
        }
    }

    /**
     * Sends a heartbeat and returns raw HTTP details without throwing.
     * Used by MainActivity's "Test Connection" button.
     */
    public TestResult testHeartbeat(String deviceCode, String deviceName) {
        String requestUrl = baseUrl + "/devices/heartbeat";
        try {
            JSONObject body = new JSONObject()
                    .put("device_code", deviceCode.isEmpty() ? "test-device" : deviceCode)
                    .put("device_name", deviceName.isEmpty() ? "Test Device" : deviceName)
                    .put("agent_version", "0.1.0")
                    .put("battery_level", -1)
                    .put("status", "idle");
            Request req = new Request.Builder()
                    .url(requestUrl)
                    .post(RequestBody.create(body.toString(), JSON))
                    .build();
            try (Response res = http.newCall(req).execute()) {
                String resBody = res.body() != null ? res.body().string() : "(empty body)";
                return new TestResult(requestUrl, res.code(), resBody, null);
            }
        } catch (Exception e) {
            return new TestResult(requestUrl, 0, null, e.getMessage());
        }
    }

    // ── Screenshot upload ─────────────────────────────────────────────────────

    public void uploadScreenshot(File file, long taskId, String deviceCode, String stage) {
        try {
            RequestBody body = new MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart("file", file.getName(),
                            RequestBody.create(file, MediaType.get("image/png")))
                    .addFormDataPart("task_id", String.valueOf(taskId))
                    .addFormDataPart("device_code", deviceCode)
                    .addFormDataPart("stage", stage)
                    .build();
            Request req = new Request.Builder()
                    .url(baseUrl + "/screenshots")
                    .post(body)
                    .build();
            try (Response res = http.newCall(req).execute()) {
                if (!res.isSuccessful()) {
                    AgentService.addLog("✗ screenshot upload HTTP " + res.code());
                }
            }
        } catch (Exception e) {
            AgentService.addLog("✗ screenshot upload: " + e.getMessage());
        }
    }
}
