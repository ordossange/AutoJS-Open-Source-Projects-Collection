.class public Lasg_com/android/apksig/ApkVerifier$Result;
.super Ljava/lang/Object;
.source "ApkVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkVerifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Result"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;,
        Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;,
        Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;,
        Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;,
        Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;
    }
.end annotation


# instance fields
.field private final mErrors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field

.field private final mSignerCerts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation
.end field

.field private mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

.field private mSourceStampVerified:Z

.field private final mV1SchemeIgnoredSigners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final mV1SchemeSigners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final mV2SchemeSigners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final mV31SchemeSigners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final mV3SchemeSigners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final mV4SchemeSigners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mVerified:Z

.field private mVerifiedUsingV1Scheme:Z

.field private mVerifiedUsingV2Scheme:Z

.field private mVerifiedUsingV31Scheme:Z

.field private mVerifiedUsingV3Scheme:Z

.field private mVerifiedUsingV4Scheme:Z

.field private final mWarnings:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field

.field private mWarningsAsErrors:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1267
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1268
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    .line 1269
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    .line 1270
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSignerCerts:Ljava/util/List;

    .line 1271
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    .line 1272
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeIgnoredSigners:Ljava/util/List;

    .line 1273
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    .line 1274
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    .line 1275
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    .line 1276
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV4SchemeSigners:Ljava/util/List;

    return-void
.end method

.method static synthetic access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V
    .locals 0

    .line 1267
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result;->mergeFrom(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    return-void
.end method

.method static synthetic access$100(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V
    .locals 0

    .line 1267
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result;->mergeFrom(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V

    return-void
.end method

.method static synthetic access$1000(Lasg_com/android/apksig/ApkVerifier$Result;)V
    .locals 0

    .line 1267
    invoke-direct {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->setVerified()V

    return-void
.end method

.method static synthetic access$1100(Lasg_com/android/apksig/ApkVerifier$Result;Ljava/security/cert/X509Certificate;)V
    .locals 0

    .line 1267
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result;->addSignerCertificate(Ljava/security/cert/X509Certificate;)V

    return-void
.end method

.method static synthetic access$1202(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;)Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;
    .locals 0

    .line 1267
    iput-object p1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    return-object p1
.end method

.method static synthetic access$200(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigResult;)V
    .locals 0

    .line 1267
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result;->mergeFrom(Lasg_com/android/apksig/internal/apk/ApkSigResult;)V

    return-void
.end method

.method private addSignerCertificate(Ljava/security/cert/X509Certificate;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "cert"
        }
    .end annotation

    .line 1350
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSignerCerts:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private mergeFrom(Lasg_com/android/apksig/internal/apk/ApkSigResult;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "source"
        }
    .end annotation

    .line 1478
    iget v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigResult;->signatureSchemeVersion:I

    if-nez v0, :cond_1

    .line 1480
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigResult;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampVerified:Z

    .line 1481
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigResult;->mSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 1482
    new-instance v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigResult;->mSigners:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    :cond_0
    return-void

    .line 1486
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown ApkSigResult Signing Block Scheme Id "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigResult;->signatureSchemeVersion:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private mergeFrom(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "source"
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    .line 1496
    :cond_0
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 1497
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->getErrors()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1499
    :cond_1
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsWarnings()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 1500
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->getWarnings()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1502
    :cond_2
    iget v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signatureSchemeVersion:I

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    const/16 v2, 0x1f

    if-eq v0, v2, :cond_7

    const/4 v2, 0x2

    if-eq v0, v2, :cond_6

    const/4 v2, 0x3

    if-eq v0, v2, :cond_4

    const/4 v2, 0x4

    if-ne v0, v2, :cond_3

    .line 1527
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV4Scheme:Z

    .line 1528
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1529
    iget-object v2, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV4SchemeSigners:Ljava/util/List;

    new-instance v3, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;

    invoke-direct {v3, v0, v1}, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 1539
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unknown Signing Block Scheme Id"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 1510
    :cond_4
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV3Scheme:Z

    .line 1511
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1512
    iget-object v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    new-instance v4, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-direct {v4, v2, v1}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 1515
    :cond_5
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-nez v0, :cond_a

    .line 1516
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iput-object p1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    goto :goto_4

    .line 1504
    :cond_6
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV2Scheme:Z

    .line 1505
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1506
    iget-object v2, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    new-instance v3, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    invoke-direct {v3, v0, v1}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 1520
    :cond_7
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV31Scheme:Z

    .line 1521
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1522
    iget-object v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    new-instance v4, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-direct {v4, v2, v1}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 1524
    :cond_8
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iput-object p1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    goto :goto_4

    .line 1533
    :cond_9
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampVerified:Z

    .line 1534
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_a

    .line 1535
    new-instance v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    const/4 v2, 0x0

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;

    invoke-direct {v0, p1, v1}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    :cond_a
    :goto_4
    return-void
.end method

.method private mergeFrom(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "source"
        }
    .end annotation

    .line 1466
    iget-boolean v0, p1, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->verified:Z

    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV1Scheme:Z

    .line 1467
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->getErrors()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1468
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->getWarnings()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1469
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    .line 1470
    iget-object v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    new-instance v4, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    invoke-direct {v4, v1, v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 1472
    :cond_0
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;->ignoredSigners:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;

    .line 1473
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeIgnoredSigners:Ljava/util/List;

    new-instance v3, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    invoke-direct {v3, v0, v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-void
.end method

.method private setVerified()V
    .locals 1

    const/4 v0, 0x1

    .line 1297
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerified:Z

    return-void
.end method


# virtual methods
.method varargs addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "msg",
            "parameters"
        }
    .end annotation

    .line 1430
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    new-instance v1, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;

    invoke-direct {v1, p1, p2}, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;-><init>(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method varargs addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "msg",
            "parameters"
        }
    .end annotation

    .line 1434
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    new-instance v1, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;

    invoke-direct {v1, p1, p2}, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;-><init>(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public containsErrors()Z
    .locals 4

    .line 1548
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 1551
    :cond_0
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    return v1

    .line 1554
    :cond_1
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    .line 1555
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    .line 1556
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->containsErrors()Z

    move-result v3

    if-eqz v3, :cond_3

    return v1

    .line 1559
    :cond_3
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    return v1

    .line 1564
    :cond_4
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    .line 1565
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    .line 1566
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->containsErrors()Z

    move-result v3

    if-eqz v3, :cond_6

    return v1

    .line 1569
    :cond_6
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_5

    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_5

    return v1

    .line 1574
    :cond_7
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_a

    .line 1575
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 1576
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->containsErrors()Z

    move-result v3

    if-eqz v3, :cond_9

    return v1

    .line 1579
    :cond_9
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_8

    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_8

    return v1

    .line 1584
    :cond_a
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    .line 1585
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 1586
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->containsErrors()Z

    move-result v3

    if-eqz v3, :cond_c

    return v1

    .line 1589
    :cond_c
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_b

    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    return v1

    .line 1594
    :cond_d
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    if-eqz v0, :cond_f

    .line 1595
    invoke-virtual {v0}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->containsErrors()Z

    move-result v0

    if-eqz v0, :cond_e

    return v1

    .line 1598
    :cond_e
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v0, :cond_f

    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    invoke-virtual {v0}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->getWarnings()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    return v1

    :cond_f
    const/4 v0, 0x0

    return v0
.end method

.method public getAllErrors()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 1611
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1612
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1613
    iget-boolean v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v1, :cond_0

    .line 1614
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1616
    :cond_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    .line 1617
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    .line 1618
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->access$1900(Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1619
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_1

    .line 1620
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    .line 1624
    :cond_2
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    .line 1625
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    .line 1626
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->access$2000(Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1627
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_3

    .line 1628
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    .line 1632
    :cond_4
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    .line 1633
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_5
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 1634
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->access$2100(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1635
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_5

    .line 1636
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_2

    .line 1640
    :cond_6
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_8

    .line 1641
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 1642
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->access$2100(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1643
    iget-boolean v3, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v3, :cond_7

    .line 1644
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_3

    .line 1648
    :cond_8
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    if-eqz v1, :cond_9

    .line 1649
    invoke-virtual {v1}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->getErrors()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1650
    iget-boolean v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-eqz v1, :cond_9

    .line 1651
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    invoke-virtual {v1}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->getWarnings()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    return-object v0
.end method

.method public getErrors()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 1448
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    if-nez v0, :cond_0

    .line 1449
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    return-object v0

    .line 1451
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1452
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mErrors:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1453
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

.method public getSignerCertificates()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation

    .line 1346
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSignerCerts:Ljava/util/List;

    return-object v0
.end method

.method public getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 1

    .line 1426
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object v0
.end method

.method public getSourceStampInfo()Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;
    .locals 1

    .line 1418
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampInfo:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    return-object v0
.end method

.method public getV1SchemeIgnoredSigners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;",
            ">;"
        }
    .end annotation

    .line 1371
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeIgnoredSigners:Ljava/util/List;

    return-object v0
.end method

.method public getV1SchemeSigners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;",
            ">;"
        }
    .end annotation

    .line 1360
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV1SchemeSigners:Ljava/util/List;

    return-object v0
.end method

.method public getV2SchemeSigners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;",
            ">;"
        }
    .end annotation

    .line 1379
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV2SchemeSigners:Ljava/util/List;

    return-object v0
.end method

.method public getV31SchemeSigners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;",
            ">;"
        }
    .end annotation

    .line 1403
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV31SchemeSigners:Ljava/util/List;

    return-object v0
.end method

.method public getV3SchemeSigners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;",
            ">;"
        }
    .end annotation

    .line 1391
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV3SchemeSigners:Ljava/util/List;

    return-object v0
.end method

.method public getV4SchemeSigners()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;",
            ">;"
        }
    .end annotation

    .line 1411
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mV4SchemeSigners:Ljava/util/List;

    return-object v0
.end method

.method public getWarnings()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 1462
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarnings:Ljava/util/List;

    return-object v0
.end method

.method public isSourceStampVerified()Z
    .locals 1

    .line 1339
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mSourceStampVerified:Z

    return v0
.end method

.method public isVerified()Z
    .locals 1

    .line 1293
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerified:Z

    return v0
.end method

.method public isVerifiedUsingV1Scheme()Z
    .locals 1

    .line 1304
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV1Scheme:Z

    return v0
.end method

.method public isVerifiedUsingV2Scheme()Z
    .locals 1

    .line 1311
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV2Scheme:Z

    return v0
.end method

.method public isVerifiedUsingV31Scheme()Z
    .locals 1

    .line 1325
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV31Scheme:Z

    return v0
.end method

.method public isVerifiedUsingV3Scheme()Z
    .locals 1

    .line 1318
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV3Scheme:Z

    return v0
.end method

.method public isVerifiedUsingV4Scheme()Z
    .locals 1

    .line 1332
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mVerifiedUsingV4Scheme:Z

    return v0
.end method

.method setWarningsAsErrors(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .line 1441
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkVerifier$Result;->mWarningsAsErrors:Z

    return-void
.end method
