.class public Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;
.super Ljava/lang/Object;
.source "DefaultApkSignerEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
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

.field private mMinSdkVersion:I

.field private final mName:Ljava/lang/String;

.field private mSignerTargetsDevRelease:Z

.field private mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lasg_com/android/apksig/KeyConfig;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "name",
            "keyConfig",
            "certificates"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/KeyConfig;",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1771
    invoke-direct {p0, p1, p2, p3, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;-><init>(Ljava/lang/String;Lasg_com/android/apksig/KeyConfig;Ljava/util/List;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lasg_com/android/apksig/KeyConfig;Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "name",
            "keyConfig",
            "certificates",
            "deterministicDsaSigning"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/KeyConfig;",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;Z)V"
        }
    .end annotation

    .line 1789
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1790
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 1793
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mName:Ljava/lang/String;

    .line 1794
    iput-object p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mKeyConfig:Lasg_com/android/apksig/KeyConfig;

    .line 1795
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mCertificates:Ljava/util/List;

    .line 1796
    iput-boolean p4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mDeterministicDsaSigning:Z

    return-void

    .line 1791
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Empty name"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/security/PrivateKey;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "name",
            "privateKey",
            "certificates"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/security/PrivateKey;",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 1731
    invoke-direct {p0, p1, p2, p3, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;-><init>(Ljava/lang/String;Ljava/security/PrivateKey;Ljava/util/List;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/security/PrivateKey;Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "name",
            "privateKey",
            "certificates",
            "deterministicDsaSigning"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/security/PrivateKey;",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;Z)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1751
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1752
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 1755
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mName:Ljava/lang/String;

    .line 1756
    new-instance p1, Lasg_com/android/apksig/KeyConfig$Jca;

    invoke-direct {p1, p2}, Lasg_com/android/apksig/KeyConfig$Jca;-><init>(Ljava/security/PrivateKey;)V

    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mKeyConfig:Lasg_com/android/apksig/KeyConfig;

    .line 1757
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mCertificates:Ljava/util/List;

    .line 1758
    iput-boolean p4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mDeterministicDsaSigning:Z

    return-void

    .line 1753
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Empty name"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic access$1200(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)Ljava/lang/String;
    .locals 0

    .line 1710
    iget-object p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mName:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$1300(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)Lasg_com/android/apksig/KeyConfig;
    .locals 0

    .line 1710
    iget-object p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mKeyConfig:Lasg_com/android/apksig/KeyConfig;

    return-object p0
.end method

.method static synthetic access$1400(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)Ljava/util/List;
    .locals 0

    .line 1710
    iget-object p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mCertificates:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$1500(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)Z
    .locals 0

    .line 1710
    iget-boolean p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mDeterministicDsaSigning:Z

    return p0
.end method

.method static synthetic access$1600(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)I
    .locals 0

    .line 1710
    iget p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mMinSdkVersion:I

    return p0
.end method

.method static synthetic access$1700(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)Z
    .locals 0

    .line 1710
    iget-boolean p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mSignerTargetsDevRelease:Z

    return p0
.end method

.method static synthetic access$1800(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 0

    .line 1710
    iget-object p0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object p0
.end method

.method static synthetic access$2000(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;Z)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;
    .locals 0

    .line 1710
    invoke-direct {p0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->setSignerTargetsDevRelease(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    move-result-object p0

    return-object p0
.end method

.method private setSignerTargetsDevRelease(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerTargetsDevRelease"
        }
    .end annotation

    if-eqz p1, :cond_1

    .line 1869
    iget v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mMinSdkVersion:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    goto :goto_0

    .line 1870
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Rotation can only target a development release for signers targeting 33 or later"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 1874
    :cond_1
    :goto_0
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mSignerTargetsDevRelease:Z

    return-object p0
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;
    .locals 2

    .line 1884
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;-><init>(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    return-object v0
.end method

.method public setLineageForMinSdkVersion(Lasg_com/android/apksig/SigningCertificateLineage;I)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "lineage",
            "minSdkVersion"
        }
    .end annotation

    const/16 v0, 0x1c

    if-lt p2, v0, :cond_3

    const/16 v1, 0x21

    if-ge p2, v1, :cond_0

    const/16 p2, 0x1c

    .line 1844
    :cond_0
    iput p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mMinSdkVersion:I

    if-eqz p1, :cond_2

    .line 1848
    iget-object p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mCertificates:Ljava/util/List;

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/security/cert/X509Certificate;

    invoke-virtual {p1, p2}, Lasg_com/android/apksig/SigningCertificateLineage;->isCertificateInLineage(Ljava/security/cert/X509Certificate;)Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_0

    .line 1849
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "The provided lineage does not contain the signing certificate, "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mCertificates:Ljava/util/List;

    .line 1851
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", for this SignerConfig"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 1854
    :cond_2
    :goto_0
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object p0

    .line 1836
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "SDK targeted signing config is only supported with the V3 signature scheme on Android P (SDK version 28) and later"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setMinSdkVersion(I)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "minSdkVersion"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1801
    invoke-virtual {p0, v0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->setLineageForMinSdkVersion(Lasg_com/android/apksig/SigningCertificateLineage;I)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    move-result-object p1

    return-object p1
.end method
