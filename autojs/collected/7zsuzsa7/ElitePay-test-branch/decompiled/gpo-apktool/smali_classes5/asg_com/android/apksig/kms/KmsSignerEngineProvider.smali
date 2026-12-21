.class public interface abstract Lasg_com/android/apksig/kms/KmsSignerEngineProvider;
.super Ljava/lang/Object;
.source "KmsSignerEngineProvider.java"


# virtual methods
.method public abstract getInstance(Lasg_com/android/apksig/KeyConfig$Kms;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)Lasg_com/android/apksig/SignerEngine;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "kmsConfig",
            "jcaSignatureAlgorithm",
            "algorithmParameterSpec"
        }
    .end annotation
.end method

.method public abstract getKmsType()Ljava/lang/String;
.end method
