.class public Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;
.super Ljava/lang/Object;
.source "ApkVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkVerifier$Result;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SourceStampInfo"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;
    }
.end annotation


# instance fields
.field private final mCertificateLineage:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation
.end field

.field private final mCertificates:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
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

.field private final mInfoMessages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field

.field private final mSourceStampVerificationStatus:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

.field private final mTimestamp:J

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
.method constructor <init>(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sourceStampVerificationStatus"
        }
    .end annotation

    .line 2044
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2045
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificates:Ljava/util/List;

    .line 2046
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificateLineage:Ljava/util/List;

    .line 2047
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mErrors:Ljava/util/List;

    .line 2048
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mWarnings:Ljava/util/List;

    .line 2049
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mInfoMessages:Ljava/util/List;

    .line 2050
    iput-object p1, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mSourceStampVerificationStatus:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    const-wide/16 v0, 0x0

    .line 2051
    iput-wide v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mTimestamp:J

    return-void
.end method

.method private constructor <init>(Lasg_com/android/apksig/internal/apk/ApkSignerInfo;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "result"
        }
    .end annotation

    .line 2026
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2027
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;->certs:Ljava/util/List;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificates:Ljava/util/List;

    .line 2028
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;->certificateLineage:Ljava/util/List;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificateLineage:Ljava/util/List;

    .line 2030
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;->getErrors()Ljava/util/List;

    move-result-object v0

    .line 2029
    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$ApkVerificationIssueAdapter;->getIssuesFromVerificationIssues(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mErrors:Ljava/util/List;

    .line 2032
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;->getWarnings()Ljava/util/List;

    move-result-object v1

    .line 2031
    invoke-static {v1}, Lasg_com/android/apksig/ApkVerifier$ApkVerificationIssueAdapter;->getIssuesFromVerificationIssues(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mWarnings:Ljava/util/List;

    .line 2034
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;->getInfoMessages()Ljava/util/List;

    move-result-object v2

    .line 2033
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$ApkVerificationIssueAdapter;->getIssuesFromVerificationIssues(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mInfoMessages:Ljava/util/List;

    .line 2035
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2036
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->STAMP_VERIFIED:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mSourceStampVerificationStatus:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    goto :goto_0

    .line 2038
    :cond_0
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->STAMP_VERIFICATION_FAILED:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    iput-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mSourceStampVerificationStatus:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    .line 2041
    :goto_0
    iget-wide v0, p1, Lasg_com/android/apksig/internal/apk/ApkSignerInfo;->timestamp:J

    iput-wide v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mTimestamp:J

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/internal/apk/ApkSignerInfo;Lasg_com/android/apksig/ApkVerifier$1;)V
    .locals 0

    .line 1999
    invoke-direct {p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;-><init>(Lasg_com/android/apksig/internal/apk/ApkSignerInfo;)V

    return-void
.end method


# virtual methods
.method public containsErrors()Z
    .locals 1

    .line 2073
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mErrors:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public containsInfoMessages()Z
    .locals 1

    .line 2081
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mInfoMessages:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public getCertificate()Ljava/security/cert/X509Certificate;
    .locals 2

    .line 2062
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificates:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificates:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    :goto_0
    return-object v0
.end method

.method public getCertificatesInLineage()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation

    .line 2069
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mCertificateLineage:Ljava/util/List;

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

    .line 2085
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mErrors:Ljava/util/List;

    return-object v0
.end method

.method public getInfoMessages()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 2097
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mInfoMessages:Ljava/util/List;

    return-object v0
.end method

.method public getSourceStampVerificationStatus()Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;
    .locals 1

    .line 2105
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mSourceStampVerificationStatus:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    return-object v0
.end method

.method public getTimestampEpochSeconds()J
    .locals 2

    .line 2113
    iget-wide v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mTimestamp:J

    return-wide v0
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

    .line 2089
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;->mWarnings:Ljava/util/List;

    return-object v0
.end method
