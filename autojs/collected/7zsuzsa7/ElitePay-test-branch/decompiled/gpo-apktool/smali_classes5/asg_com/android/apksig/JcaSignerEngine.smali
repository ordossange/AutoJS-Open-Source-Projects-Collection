.class public Lasg_com/android/apksig/JcaSignerEngine;
.super Ljava/lang/Object;
.source "JcaSignerEngine.java"

# interfaces
.implements Lasg_com/android/apksig/SignerEngine;


# instance fields
.field private final mAlgorithmParameterSpec:Ljava/security/spec/AlgorithmParameterSpec;

.field private final mPrivateKey:Ljava/security/PrivateKey;

.field private final mSignatureAlgorithm:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/security/PrivateKey;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "privateKey",
            "signatureAlgorithm",
            "algorithmParameterSpec"
        }
    .end annotation

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    .line 43
    iput-object p1, p0, Lasg_com/android/apksig/JcaSignerEngine;->mPrivateKey:Ljava/security/PrivateKey;

    .line 44
    iput-object p2, p0, Lasg_com/android/apksig/JcaSignerEngine;->mSignatureAlgorithm:Ljava/lang/String;

    .line 45
    iput-object p3, p0, Lasg_com/android/apksig/JcaSignerEngine;->mAlgorithmParameterSpec:Ljava/security/spec/AlgorithmParameterSpec;

    return-void

    .line 41
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "signatureAlgorithm cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "privateKey cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public sign([B)[B
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidAlgorithmParameterException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 52
    iget-object v0, p0, Lasg_com/android/apksig/JcaSignerEngine;->mSignatureAlgorithm:Ljava/lang/String;

    invoke-static {v0}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    move-result-object v0

    .line 53
    iget-object v1, p0, Lasg_com/android/apksig/JcaSignerEngine;->mPrivateKey:Ljava/security/PrivateKey;

    invoke-virtual {v0, v1}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 54
    iget-object v1, p0, Lasg_com/android/apksig/JcaSignerEngine;->mAlgorithmParameterSpec:Ljava/security/spec/AlgorithmParameterSpec;

    if-eqz v1, :cond_0

    .line 55
    invoke-virtual {v0, v1}, Ljava/security/Signature;->setParameter(Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 57
    :cond_0
    invoke-virtual {v0, p1}, Ljava/security/Signature;->update([B)V

    .line 58
    invoke-virtual {v0}, Ljava/security/Signature;->sign()[B

    move-result-object p1

    return-object p1
.end method
