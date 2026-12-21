package com.gpo.payoutagent;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;

/**
 * 远程看屏 / 点控。轮询后端命令 → 无障碍执行(截屏 takeScreenshot / 点击滑动 dispatchGesture)。
 * 全靠无障碍原生能力，无需 MediaProjection 授权。
 */
public class RemoteControl {
    private final Context ctx;
    private final GatewayClient client;
    private final String deviceCode;

    RemoteControl(Context ctx, GatewayClient client, String deviceCode) {
        this.ctx = ctx; this.client = client; this.deviceCode = deviceCode;
    }

    void tick() {
        try {
            JSONObject data = client.get("/devices/remote-commands?device_code=" + URLEncoder.encode(deviceCode, "UTF-8"));
            JSONArray cmds = data == null ? null : data.optJSONArray("commands");
            if (cmds == null || cmds.length() == 0) return;
            GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
            for (int i = 0; i < cmds.length(); i++) {
                JSONObject c = cmds.getJSONObject(i);
                long id = c.getLong("id");
                String type = c.optString("type");
                JSONObject p = c.optJSONObject("payload");
                if (svc == null) { report(id, false, "无障碍未开启"); continue; }
                try {
                    switch (type) {
                        case "screenshot":
                            svc.takeScreenshotJpeg((jpeg, w, h) -> new Thread(() -> {
                                try {
                                    if (jpeg == null) { report(id, false, "截屏失败"); return; }
                                    client.uploadScreen(deviceCode, jpeg, w, h);
                                    report(id, true, "shot " + w + "x" + h);
                                } catch (Exception e) { report(id, false, e.getMessage()); }
                            }).start());
                            break;
                        case "tap":    report(id, svc.tap(p.optInt("x"), p.optInt("y")), "tap"); break;
                        case "swipe":  report(id, svc.swipe(p.optInt("x1"), p.optInt("y1"), p.optInt("x2"), p.optInt("y2"), p.optInt("ms", 300)), "swipe"); break;
                        case "back":   svc.pressBack(); report(id, true, "back"); break;
                        case "home":   svc.pressHome(); report(id, true, "home"); break;
                        default:       report(id, false, "unknown type " + type);
                    }
                } catch (Throwable t) { report(id, false, String.valueOf(t.getMessage())); }
            }
        } catch (Exception e) { AgentService.addLog("✗ remote poll: " + e.getMessage()); }
    }

    private void report(long id, boolean ok, String msg) {
        try { client.post("/devices/remote-commands/" + id + "/result",
                new JSONObject().put("success", ok).put("message", msg)); } catch (Exception ignore) {}
    }
}
