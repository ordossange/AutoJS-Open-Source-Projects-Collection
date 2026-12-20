package com.adskipper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * 开机自启接收器。
 * 说明:无障碍服务一旦被用户在系统里开启,系统会在重启后自动重新绑定该服务,
 * 因此"开机自启"主要由系统保障。本接收器仅在"用户尚未开启无障碍"时,
 * 于开机后引导其进入 App 去开启(无障碍服务无法由代码自动开启)。
 *
 * 重要:只有在无障碍【未开启】时才拉起界面。无障碍已开启时绝不自动弹出,
 * 避免影响用户正常使用其它 App(此前因检测格式写错,导致已开启时也每开机必弹)。
 */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())) {
            // 仅在无障碍尚未开启时,才引导用户进入 App 开启
            if (!Prefs.isServiceEnabled(c)) {
                Intent it = new Intent(c, MainActivity.class);
                it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                c.startActivity(it);
            }
        }
    }
}

