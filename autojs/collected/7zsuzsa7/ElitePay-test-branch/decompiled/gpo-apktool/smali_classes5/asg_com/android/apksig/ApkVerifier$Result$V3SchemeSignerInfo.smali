.class public Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;
.super Ljava/lang/Object;
.source "ApkVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkVerifier$Result;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "V3SchemeSignerInfo"
.end annotation


# instance fields
.field private final mCerts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation
.end field

.field private final mContentDigests:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;",
            ">;"
        }
    .end annotation
.end field

.field private final mErrors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field

.field private final mIndex:I

.field private final mMaxSdkVersion:I

.field private final mMinSdkVersion:I

.field private final mRotationTargetsDevRelease:Z

.field private final mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private final mWarnings:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "result"
        }
    .end annotation

    .line 1834
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1835
    iget v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->index:I

    iput v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mIndex:I

    .line 1836
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->certs:Ljava/util/List;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mCerts:Ljava/util/List;

    .line 1837
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->getErrors()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mErrors:Ljava/util/List;

    .line 1838
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mWarnings:Ljava/util/List;

    .line 1839
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mContentDigests:Ljava/util/List;

    .line 1840
    iget v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->minSdkVersion:I

    iput v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mMinSdkVersion:I

    .line 1841
    iget v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->maxSdkVersion:I

    iput v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mMaxSdkVersion:I

    .line 1842
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 1843
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->additionalAttributes:Ljava/util/List;

    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object p1

    new-instance v0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda1;

    invoke-direct {v0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {p1, v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;

    move-result-object p1

    new-instance v0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda2;

    invoke-direct {v0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo$$ExternalSyntheticLambda2;-><init>()V

    .line 1844
    invoke-static {p1, v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/IntStream;Ljava/util/function/IntPredicate;)Z

    move-result p1

    iput-boolean p1, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mRotationTargetsDevRelease:Z

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V
    .locals 0

    .line 1821
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)V

    return-void
.end method

.method static synthetic access$1300(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 0

    .line 1821
    iget-object p0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object p0
.end method

.method static synthetic access$2100(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Ljava/util/List;
    .locals 0

    .line 1821
    iget-object p0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mErrors:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$800(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Ljava/util/List;
    .locals 0

    .line 1821
    iget-object p0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mCerts:Ljava/util/List;

    return-object p0
.end method

.method static synthetic lambda$new$0(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute;)I
    .locals 0

    .line 1844
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute;->getId()I

    move-result p0

    return p0
.end method

.method static synthetic lambda$new$1(I)Z
    .locals 1

    const v0, -0x3d594c46

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method public containsErrors()Z
    .locals 1

    .line 1877
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mErrors:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public getCertificate()Ljava/security/cert/X509Certificate;
    .locals 2

    .line 1864
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mCerts:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mCerts:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    :goto_0
    return-object v0
.end method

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

    .line 1873
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mCerts:Ljava/util/List;

    return-object v0
.end method

.method public getContentDigests()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;",
            ">;"
        }
    .end annotation

    .line 1889
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mContentDigests:Ljava/util/List;

    return-object v0
.end method

.method public getErrors()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 1881
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mErrors:Ljava/util/List;

    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .line 1853
    iget v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mIndex:I

    return v0
.end method

.method public getMaxSdkVersion()I
    .locals 1

    .line 1903
    iget v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mMaxSdkVersion:I

    return v0
.end method

.method public getMinSdkVersion()I
    .locals 1

    .line 1896
    iget v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mMinSdkVersion:I

    return v0
.end method

.method public getRotationTargetsDevRelease()Z
    .locals 1

    .line 1916
    iget-boolean v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mRotationTargetsDevRelease:Z

    return v0
.end method

.method public getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 1

    .line 1926
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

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

    .line 1885
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->mWarnings:Ljava/util/List;

    return-object v0
.end method
