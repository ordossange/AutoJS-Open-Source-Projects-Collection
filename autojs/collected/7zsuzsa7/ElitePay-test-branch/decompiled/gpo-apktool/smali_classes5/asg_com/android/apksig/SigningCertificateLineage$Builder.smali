.class public Lasg_com/android/apksig/SigningCertificateLineage$Builder;
.super Ljava/lang/Object;
.source "SigningCertificateLineage.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/SigningCertificateLineage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private mMinSdkVersion:I

.field private mNewCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

.field private final mNewSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

.field private mOriginalCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

.field private final mOriginalSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "originalSignerConfig"
        }
    .end annotation

    .line 1264
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 1269
    iput-object p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    const/4 p1, 0x0

    .line 1270
    iput-object p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    return-void

    .line 1266
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "Can\'t pass null SignerConfigs when constructing a new SigningCertificateLineage"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "originalSignerConfig",
            "newSignerConfig"
        }
    .end annotation

    .line 1249
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 1254
    iput-object p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    .line 1255
    iput-object p2, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    return-void

    .line 1251
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Can\'t pass null SignerConfigs when constructing a new SigningCertificateLineage"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/cert/CertificateEncodingException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 1320
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mMinSdkVersion:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_0

    .line 1321
    iput v1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mMinSdkVersion:I

    .line 1324
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    if-nez v0, :cond_1

    .line 1325
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;

    invoke-direct {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;-><init>()V

    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    .line 1328
    :cond_1
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    if-nez v0, :cond_2

    .line 1329
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mMinSdkVersion:I

    iget-object v1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/SigningCertificateLineage;->access$600(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v0

    return-object v0

    .line 1333
    :cond_2
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    if-nez v0, :cond_3

    .line 1334
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;

    invoke-direct {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;-><init>()V

    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    .line 1337
    :cond_3
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mMinSdkVersion:I

    iget-object v1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    iget-object v3, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewSignerConfig:Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    iget-object v4, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    invoke-static {v0, v1, v2, v3, v4}, Lasg_com/android/apksig/SigningCertificateLineage;->access$700(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v0

    return-object v0
.end method

.method public setMinSdkVersion(I)Lasg_com/android/apksig/SigningCertificateLineage$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "minSdkVersion"
        }
    .end annotation

    .line 1284
    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mMinSdkVersion:I

    return-object p0
.end method

.method public setNewCapabilities(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerCapabilities"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1313
    iput-object p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mNewCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    return-object p0

    .line 1311
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "signerCapabilities == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setOriginalCapabilities(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerCapabilities"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1297
    iput-object p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->mOriginalCapabilities:Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    return-object p0

    .line 1295
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "signerCapabilities == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
