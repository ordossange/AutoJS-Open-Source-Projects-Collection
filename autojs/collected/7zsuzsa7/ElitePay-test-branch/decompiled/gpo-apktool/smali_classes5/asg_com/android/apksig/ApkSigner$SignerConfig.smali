.class public Lasg_com/android/apksig/ApkSigner$SignerConfig;
.super Ljava/lang/Object;
.source "ApkSigner.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkSigner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SignerConfig"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;
    }
.end annotation


# instance fields
.field private final mCertificates:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation
.end field

.field private final mDeterministicDsaSigning:Z

.field private final mKeyConfig:Lasg_com/android/apksig/KeyConfig;

.field private final mMinSdkVersion:I

.field private final mName:Ljava/lang/String;

.field private final mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;


# direct methods
.method private constructor <init>(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "builder"
        }
    .end annotation

    .line 1038
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1039
    invoke-static {p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;->access$000(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mName:Ljava/lang/String;

    .line 1040
    invoke-static {p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;->access$100(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)Lasg_com/android/apksig/KeyConfig;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mKeyConfig:Lasg_com/android/apksig/KeyConfig;

    .line 1041
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;->access$200(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mCertificates:Ljava/util/List;

    .line 1042
    invoke-static {p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;->access$300(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)Z

    move-result v0

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mDeterministicDsaSigning:Z

    .line 1043
    invoke-static {p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;->access$400(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)I

    move-result v0

    iput v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mMinSdkVersion:I

    .line 1044
    invoke-static {p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;->access$500(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;Lasg_com/android/apksig/ApkSigner$1;)V
    .locals 0

    .line 1030
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkSigner$SignerConfig;-><init>(Lasg_com/android/apksig/ApkSigner$SignerConfig$Builder;)V

    return-void
.end method

.method static synthetic lambda$getPrivateKey$0(Lasg_com/android/apksig/KeyConfig$Jca;)Ljava/security/PrivateKey;
    .locals 0

    .line 1061
    iget-object p0, p0, Lasg_com/android/apksig/KeyConfig$Jca;->privateKey:Ljava/security/PrivateKey;

    return-object p0
.end method

.method static synthetic lambda$getPrivateKey$1(Lasg_com/android/apksig/KeyConfig$Kms;)Ljava/security/PrivateKey;
    .locals 0

    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public getCertificates()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation

    .line 1073
    iget-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mCertificates:Ljava/util/List;

    return-object v0
.end method

.method public getDeterministicDsaSigning()Z
    .locals 1

    .line 1080
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mDeterministicDsaSigning:Z

    return v0
.end method

.method public getKeyConfig()Lasg_com/android/apksig/KeyConfig;
    .locals 1

    .line 1065
    iget-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mKeyConfig:Lasg_com/android/apksig/KeyConfig;

    return-object v0
.end method

.method public getMinSdkVersion()I
    .locals 1

    .line 1085
    iget v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mMinSdkVersion:I

    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1049
    iget-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mName:Ljava/lang/String;

    return-object v0
.end method

.method public getPrivateKey()Ljava/security/PrivateKey;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1061
    iget-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mKeyConfig:Lasg_com/android/apksig/KeyConfig;

    new-instance v1, Lasg_com/android/apksig/ApkSigner$SignerConfig$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Lasg_com/android/apksig/ApkSigner$SignerConfig$$ExternalSyntheticLambda0;-><init>()V

    new-instance v2, Lasg_com/android/apksig/ApkSigner$SignerConfig$$ExternalSyntheticLambda1;

    invoke-direct {v2}, Lasg_com/android/apksig/ApkSigner$SignerConfig$$ExternalSyntheticLambda1;-><init>()V

    invoke-virtual {v0, v1, v2}, Lasg_com/android/apksig/KeyConfig;->match(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/PrivateKey;

    return-object v0
.end method

.method public getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 1

    .line 1090
    iget-object v0, p0, Lasg_com/android/apksig/ApkSigner$SignerConfig;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object v0
.end method
