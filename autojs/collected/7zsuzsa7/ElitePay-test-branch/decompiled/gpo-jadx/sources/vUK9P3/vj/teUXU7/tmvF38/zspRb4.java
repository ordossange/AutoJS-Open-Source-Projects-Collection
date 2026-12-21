package vUK9P3.vj.teUXU7.tmvF38;

import android.hardware.fingerprint.FingerprintManager;

/* JADX INFO: loaded from: classes2.dex */
public interface zspRb4 {
    void onCancel();

    void onError(int i);

    void onFailed();

    void onHwUnavailable();

    void onNoneEnrolled();

    void onSucceeded(FingerprintManager.AuthenticationResult authenticationResult) throws Exception;

    void onUsepwd();
}
