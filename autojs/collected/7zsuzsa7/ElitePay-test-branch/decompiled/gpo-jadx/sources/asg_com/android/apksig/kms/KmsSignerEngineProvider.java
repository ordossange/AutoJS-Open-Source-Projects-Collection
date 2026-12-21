package asg_com.android.apksig.kms;

import asg_com.android.apksig.KeyConfig;
import asg_com.android.apksig.SignerEngine;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public interface KmsSignerEngineProvider {
    SignerEngine getInstance(KeyConfig.Kms kmsConfig, String jcaSignatureAlgorithm, AlgorithmParameterSpec algorithmParameterSpec);

    String getKmsType();
}
