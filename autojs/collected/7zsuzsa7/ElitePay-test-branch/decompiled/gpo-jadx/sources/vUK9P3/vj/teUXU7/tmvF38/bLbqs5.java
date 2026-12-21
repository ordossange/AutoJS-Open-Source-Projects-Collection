package vUK9P3.vj.teUXU7.tmvF38;

import androidx.core.hardware.fingerprint.FingerprintManagerCompat;

/* JADX INFO: loaded from: classes2.dex */
public interface bLbqs5 {
    void onCancel();

    void onFailed();

    void onHwUnavailable();

    void onNoneEnrolled();

    void onSucceeded(FingerprintManagerCompat.AuthenticationResult authenticationResult);

    void onUsepwd();
}
