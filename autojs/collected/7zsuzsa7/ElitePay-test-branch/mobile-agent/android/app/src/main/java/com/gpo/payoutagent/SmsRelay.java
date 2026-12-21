package com.gpo.payoutagent;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.telephony.SmsManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * GCash 短信中继 + 卡多宝(STK)切卡。
 *
 *  relayTick():① 读 content://sms/inbox 新短信(带当前活动卡 ICCID+号码)→ POST /devices/sms
 *              ② 拉 /devices/sms-outbox 待发回复 → SmsManager 发 → 回报 result
 *  switchTick():拉 /devices/sim-switch 切卡命令 → 无障碍驱动卡多宝(多号切换→CARD-N)→ 回报 ICCID
 *
 *  号码读不到时用 ICCID 认卡(后端按 ICCID 归属 GCash 账号)。
 */
public class SmsRelay {
    private static final String PREF_LAST_SMS_ID = "sms_last_id";

    private final Context ctx;
    private final GatewayClient client;
    private final String deviceCode;
    private final SharedPreferences prefs;

    SmsRelay(Context ctx, GatewayClient client, String deviceCode) {
        this.ctx = ctx;
        this.client = client;
        this.deviceCode = deviceCode;
        this.prefs = ctx.getSharedPreferences(AgentService.PREF_FILE, Context.MODE_PRIVATE);
    }

    // ── 卡标识 ───────────────────────────────────────────────────────────────
    String readIccid() {
        try {
            TelephonyManager tm = (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
            String s = tm.getSimSerialNumber();
            if (s != null && !s.trim().isEmpty()) return s.trim();
        } catch (Throwable ignore) {}
        return null;
    }

    /** 当前活动卡号码(卡多宝"号码编辑"写进系统的 MSISDN)。切卡后会变，实时读。 */
    String readNumber() { return currentNumber(ctx); }

    /** 读当前激活卡号码(静态，供切卡后诊断复用)。 */
    static String currentNumber(Context ctx) {
        try {
            TelephonyManager tm = (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
            String n = tm.getLine1Number();
            if (n != null && !n.trim().isEmpty()) return n.trim();
        } catch (Throwable ignore) {}
        try {
            SubscriptionManager sm = (SubscriptionManager) ctx.getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE);
            List<SubscriptionInfo> list = sm.getActiveSubscriptionInfoList();
            if (list != null) for (SubscriptionInfo si : list) {
                // Android 13+ 首选 getPhoneNumber(subId)(比已废弃的 getNumber 更可靠)
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    try {
                        String pn = sm.getPhoneNumber(si.getSubscriptionId());
                        if (pn != null && !pn.trim().isEmpty()) return pn.trim();
                    } catch (Throwable ignore) {}
                }
                String num = si.getNumber();
                if (num != null && !num.trim().isEmpty()) return num.trim();
            }
        } catch (Throwable ignore) {}
        return null;
    }

    // ── 短信中继 ─────────────────────────────────────────────────────────────
    void relayTick() {
        // 1) 上报当前活动卡(iccid+号码)——切卡后自动登记，无需短信。
        //    收信改由实时 SMS_RECEIVED 接收器负责(见 SmsReceivedReceiver)，
        //    这里不再轮询 content://sms(会与接收器重复)。
        reportSimInfo();

        // 2) 拉待发回复并发送
        try {
            JSONObject data = client.get("/devices/sms-outbox?device_code="
                    + URLEncoder.encode(deviceCode, "UTF-8"));
            JSONArray replies = data == null ? null : data.optJSONArray("replies");
            if (replies != null) for (int i = 0; i < replies.length(); i++) {
                JSONObject r = replies.getJSONObject(i);
                long id = r.getLong("id");
                boolean ok = true; String msg = "sent";
                try { sendSms(r.getString("to_number"), r.getString("content")); }
                catch (Exception e) { ok = false; msg = String.valueOf(e.getMessage()); }
                try {
                    client.post("/devices/sms-outbox/" + id + "/result",
                            new JSONObject().put("success", ok).put("message", msg));
                } catch (Exception ignore) {}
                AgentService.addLog("↩ reply #" + id + " " + (ok ? "sent" : "FAIL " + msg));
            }
        } catch (Exception e) { AgentService.addLog("✗ outbox poll: " + e.getMessage()); }
    }

    private long lastSimReport = 0;
    private String lastActiveNumber = null;
    /** 上报当前活动卡(号码为主，iccid 普通app读不到→后端按号码合成键)→ /devices/sim-info。节流~13s。 */
    void reportSimInfo() {
        long now = System.currentTimeMillis();
        if (now - lastSimReport < 13_000) return;
        try {
            String iccid = readIccid();
            String number = readNumber();
            // iccid(普通app多为null)与号码都读不到才跳过；否则号码在就上报
            if ((iccid == null || iccid.isEmpty()) && (number == null || number.isEmpty())) return;
            JSONObject body = new JSONObject();
            body.put("device_code", deviceCode);
            body.put("device_name", android.os.Build.BRAND + " " + android.os.Build.MODEL);
            body.put("iccid", iccid);
            body.put("sim_number", number);
            client.post("/devices/sim-info", body);
            lastSimReport = now;
            if (number != null && !number.equals(lastActiveNumber)) {
                AgentService.addLog("📶 当前在线卡 " + number);
                lastActiveNumber = number;
            }
        } catch (Exception e) { /* 静默 */ }
    }

    private void sendSms(String to, String content) {
        SmsManager sm;
        try { sm = ctx.getSystemService(SmsManager.class); } catch (Throwable t) { sm = null; }
        if (sm == null) sm = SmsManager.getDefault();
        ArrayList<String> parts = sm.divideMessage(content);
        sm.sendMultipartTextMessage(to, null, parts, null, null);
    }

    // ── 卡多宝切卡 ───────────────────────────────────────────────────────────
    void switchTick() {
        try {
            JSONObject data = client.get("/devices/sim-switch?device_code="
                    + URLEncoder.encode(deviceCode, "UTF-8"));
            JSONObject cmd = data == null ? null : data.optJSONObject("command");
            if (cmd == null) return;
            long id = cmd.getLong("id");
            int slot = cmd.getInt("slot");
            boolean ok = true; String msg = "ok"; String iccid = null; String number = null; boolean changed = false;
            try {
                String prevI = readIccid(); String prevN = readNumber();
                switchCard(slot); // 失败会抛出含真实菜单文字的异常
                // 普通 app 读不到 ICCID：用号码变化判断切卡是否生效(ICCID 能读到时也一并用)
                for (int i = 0; i < 12; i++) {
                    Thread.sleep(2500);
                    iccid = readIccid(); number = readNumber();
                    boolean iChg = iccid != null && !iccid.equals(prevI);
                    boolean nChg = number != null && !number.equals(prevN);
                    if (iChg || nChg) { changed = true; break; }
                }
                if (iccid == null) iccid = readIccid();
                if (number == null) number = readNumber();
                msg = changed ? ("switched " + (number != null ? number : iccid))
                              : "selected (卡未变: 空槽或同卡)";
            } catch (Exception e) { ok = false; msg = String.valueOf(e.getMessage()); }
            try {
                client.post("/devices/sim-switch/" + id + "/result",
                        new JSONObject().put("success", ok).put("message", msg)
                                .put("slot", slot).put("iccid", iccid).put("sim_number", number).put("changed", changed));
            } catch (Exception ignore) {}
            AgentService.addLog("⇄ switch slot " + slot + " " + (ok ? msg : "FAIL " + msg));
        } catch (Exception e) { AgentService.addLog("✗ switch poll: " + e.getMessage()); }
    }

    // STK 菜单是特殊系统窗口，无障碍/uiautomator 都读不到其节点(clickText 必失败)，
    // 只能用坐标点击。实测卡多宝 STK ListView 布局：首项中心≈0.148×屏高，行高≈0.070×屏高。
    // 路径：卡多宝(多号切换/号码编辑/设置) → 多号切换 → *CARD-1 … CARD-16。
    private static final double STK_FIRST_FY = 0.148, STK_ROW_FH = 0.070;

    private void switchCard(int slot) throws InterruptedException { stkSwitchTo(ctx, slot); }

    /** STK 坐标切卡(供 switchTick 与调试广播复用)。 */
    static void stkSwitchTo(Context ctx, int slot) throws InterruptedException {
        GpoAccessibilityService svc = GpoAccessibilityService.getInstance();
        if (svc == null) throw new RuntimeException("无障碍服务未开启，无法切卡");
        if (slot < 1 || slot > 16) throw new RuntimeException("槽位越界: " + slot);
        // 打开卡多宝(STK) —— 用 launcher intent(等同点桌面图标)
        Intent it = ctx.getPackageManager().getLaunchIntentForPackage("com.android.stk");
        if (it == null) {
            it = new Intent(Intent.ACTION_MAIN);
            it.addCategory(Intent.CATEGORY_LAUNCHER);
            it.setClassName("com.android.stk", "com.android.stk.StkLauncherActivity");
        }
        it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        ctx.startActivity(it);
        Thread.sleep(2500);

        int[] wh = svc.screenSize();
        int W = wh[0], H = wh[1], cx = W / 2;
        // 1) 点"多号切换"(卡多宝菜单首项)
        svc.tap(cx, (int) (STK_FIRST_FY * H));
        Thread.sleep(2200);
        // 2) 点 CARD-N。首屏可见约 (1-0.148)/0.070 ≈ 12 项。
        int visibleMax = (int) ((1.0 - STK_FIRST_FY) / STK_ROW_FH);
        if (slot <= visibleMax) {
            svc.tap(cx, (int) ((STK_FIRST_FY + (slot - 1) * STK_ROW_FH) * H));
        } else {
            // 超出首屏：滑到底，按共 16 卡从底部反推(CARD-16 底部≈0.92H)
            svc.swipe(cx, (int) (0.80 * H), cx, (int) (0.18 * H), 400); Thread.sleep(1200);
            svc.swipe(cx, (int) (0.80 * H), cx, (int) (0.18 * H), 400); Thread.sleep(1200);
            svc.tap(cx, (int) ((0.92 - (16 - slot) * STK_ROW_FH) * H));
        }
        Thread.sleep(1800);
        // 选卡后 STK 返回卡多宝菜单即视为已下发；换卡是否生效、号码由 switchTick 读并上报(reportSwitchResult 登记 槽↔号码)。
        svc.pressHome();
    }

    private static String fmtDate(long ms) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(ms));
    }

    /**
     * 供 SMS_RECEIVED 广播实时上报一条收到的短信(不依赖默认短信应用写库/content://sms 轮询)。
     * 在后台线程调用(onReceive 是主线程，okhttp 不能在主线程跑)。
     */
    static void reportIncoming(Context ctx, String from, String body, long tsMs) {
        try {
            SharedPreferences p = ctx.getSharedPreferences(AgentService.PREF_FILE, Context.MODE_PRIVATE);
            String baseUrl = p.getString(AgentService.PREF_URL, AgentService.DEFAULT_URL);
            String deviceCode = p.getString(AgentService.PREF_DEVICE_CODE, "");
            if (deviceCode == null || deviceCode.isEmpty()) { AgentService.addLog("✗ RX: device_code 未配置"); return; }
            GatewayClient client = new GatewayClient(baseUrl);
            SmsRelay r = new SmsRelay(ctx, client, deviceCode);
            String iccid = r.readIccid();
            String number = r.readNumber();
            JSONObject m = new JSONObject();
            m.put("iccid", iccid); m.put("sim_number", number);
            m.put("from", from); m.put("content", body);
            // 收到时刻 = 广播到达本机的时刻(=手机短信app显示的时间),而不是 getTimestampMillis()
            // 返回的短信中心(SMSC)发出时刻——Globe 投递有几分钟延迟,用 SMSC 时刻会比手机早几分钟。
            m.put("received_at", fmtDate(System.currentTimeMillis()));
            m.put("sms_id", "rx:" + tsMs + ":" + from);   // 稳定 id(用 SMSC 时间戳),后端按此去重
            JSONArray arr = new JSONArray(); arr.put(m);
            JSONObject payload = new JSONObject();
            payload.put("device_code", deviceCode);
            payload.put("iccid", iccid); payload.put("sim_number", number);
            payload.put("messages", arr);
            client.post("/devices/sms", payload);
            AgentService.addLog("✉ RX " + from + " → reported (iccid=…" + tail(iccid) + ")");
        } catch (Exception e) { AgentService.addLog("✗ RX report: " + e.getMessage()); }
    }

    private static String tail(String s) { return s == null ? "?" : (s.length() <= 6 ? s : s.substring(s.length() - 6)); }
}
