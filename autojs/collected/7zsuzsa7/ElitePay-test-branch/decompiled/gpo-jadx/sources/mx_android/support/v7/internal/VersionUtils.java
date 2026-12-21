package mx_android.support.v7.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class VersionUtils {
    private VersionUtils() {
    }

    public static boolean isAtLeastL() {
        return Build.VERSION.SDK_INT >= 21;
    }
}
