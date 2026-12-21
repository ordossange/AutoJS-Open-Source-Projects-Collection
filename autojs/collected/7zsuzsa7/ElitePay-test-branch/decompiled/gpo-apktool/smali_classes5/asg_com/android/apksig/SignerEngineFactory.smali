.class public Lasg_com/android/apksig/SignerEngineFactory;
.super Ljava/lang/Object;
.source "SignerEngineFactory.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getImplementation(Lasg_com/android/apksig/KeyConfig;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)Lasg_com/android/apksig/SignerEngine;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "keyConfig",
            "jcaSignatureAlgorithm",
            "algorithmParameterSpec"
        }
    .end annotation

    .line 43
    new-instance v0, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;

    invoke-direct {v0, p1, p2}, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;-><init>(Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)V

    new-instance v1, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda1;

    invoke-direct {v1, p1, p2}, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda1;-><init>(Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)V

    invoke-virtual {p0, v0, v1}, Lasg_com/android/apksig/KeyConfig;->match(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/SignerEngine;

    return-object p0
.end method

.method private static getKmsImplementation(Lasg_com/android/apksig/KeyConfig$Kms;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)Lasg_com/android/apksig/SignerEngine;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "keyConfig",
            "jcaSignatureAlgorithm",
            "algorithmParameterSpec"
        }
    .end annotation

    .line 54
    const-class v0, Lasg_com/android/apksig/kms/KmsSignerEngineProvider;

    .line 55
    invoke-static {v0}, Ljava/util/ServiceLoader;->load(Ljava/lang/Class;)Ljava/util/ServiceLoader;

    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/util/ServiceLoader;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/kms/KmsSignerEngineProvider;

    .line 57
    invoke-interface {v1}, Lasg_com/android/apksig/kms/KmsSignerEngineProvider;->getKmsType()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lasg_com/android/apksig/KeyConfig$Kms;->kmsType:Ljava/lang/String;

    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 58
    invoke-interface {v1, p0, p1, p2}, Lasg_com/android/apksig/kms/KmsSignerEngineProvider;->getInstance(Lasg_com/android/apksig/KeyConfig$Kms;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)Lasg_com/android/apksig/SignerEngine;

    move-result-object p0

    return-object p0

    .line 63
    :cond_1
    new-instance p1, Lasg_com/android/apksig/kms/KmsException;

    iget-object p0, p0, Lasg_com/android/apksig/KeyConfig$Kms;->kmsType:Ljava/lang/String;

    const-string p2, "No SignerEngine implementation found on the classpath"

    invoke-direct {p1, p0, p2}, Lasg_com/android/apksig/kms/KmsException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic lambda$getImplementation$0(Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;Lasg_com/android/apksig/KeyConfig$Jca;)Lasg_com/android/apksig/SignerEngine;
    .locals 1

    .line 45
    new-instance v0, Lasg_com/android/apksig/JcaSignerEngine;

    iget-object p2, p2, Lasg_com/android/apksig/KeyConfig$Jca;->privateKey:Ljava/security/PrivateKey;

    invoke-direct {v0, p2, p0, p1}, Lasg_com/android/apksig/JcaSignerEngine;-><init>(Ljava/security/PrivateKey;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)V

    return-object v0
.end method

.method static synthetic lambda$getImplementation$1(Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;Lasg_com/android/apksig/KeyConfig$Kms;)Lasg_com/android/apksig/SignerEngine;
    .locals 0

    .line 47
    invoke-static {p2, p0, p1}, Lasg_com/android/apksig/SignerEngineFactory;->getKmsImplementation(Lasg_com/android/apksig/KeyConfig$Kms;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)Lasg_com/android/apksig/SignerEngine;

    move-result-object p0

    return-object p0
.end method
