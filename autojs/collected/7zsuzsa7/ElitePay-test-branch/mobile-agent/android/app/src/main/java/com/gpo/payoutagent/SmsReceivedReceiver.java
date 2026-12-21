package com.gpo.payoutagent;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;

/**
 * 实时接收收到的短信(android.provider.Telephony.SMS_RECEIVED)。
 * 不依赖默认短信应用是否写库 —— 只要短信一到，直接从广播里拿到并上报后端。
 * 解决 maochi 默认短信壳"收到只打日志不写库"导致 content://sms 轮询漏消息的问题。
 */
public class SmsReceivedReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !Telephony.Sms.Intents.SMS_RECEIVED_ACTION.equals(intent.getAction())) return;
        SmsMessage[] msgs;
        try { msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent); }
        catch (Throwable t) { return; }
        if (msgs == null || msgs.length == 0) return;

        String from = msgs[0].getDisplayOriginatingAddress();
        long ts = msgs[0].getTimestampMillis();
        StringBuilder sb = new StringBuilder();
        for (SmsMessage m : msgs) if (m != null && m.getMessageBody() != null) sb.append(m.getMessageBody()); // 多段拼接
        final String body = sb.toString();
        final Context app = context.getApplicationContext();
        // onReceive 在主线程，okhttp 要放后台线程
        new Thread(() -> SmsRelay.reportIncoming(app, from, body, ts)).start();
    }
}
