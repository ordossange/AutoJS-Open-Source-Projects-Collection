.class public Lasg_com/android/apksig/ApkVerifier;
.super Ljava/lang/Object;
.source "ApkVerifier.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkVerifier$Result;,
        Lasg_com/android/apksig/ApkVerifier$Issue;,
        Lasg_com/android/apksig/ApkVerifier$ByteArray;,
        Lasg_com/android/apksig/ApkVerifier$IssueWithParams;,
        Lasg_com/android/apksig/ApkVerifier$ApkVerificationIssueAdapter;,
        Lasg_com/android/apksig/ApkVerifier$Builder;
    }
.end annotation


# static fields
.field private static final LINEAGE_RELATED_ISSUES:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lasg_com/android/apksig/ApkVerifier$Issue;",
            ">;"
        }
    .end annotation
.end field

.field private static final SUPPORTED_APK_SIG_SCHEME_NAMES:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final mApkDataSource:Lasg_com/android/apksig/util/DataSource;

.field private final mApkFile:Ljava/io/File;

.field private final mMaxSdkVersion:I

.field private final mMinSdkVersion:Ljava/lang/Integer;

.field private final mV4SignatureFile:Ljava/io/File;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 98
    new-instance v0, Ljava/util/HashSet;

    const/4 v1, 0x4

    new-array v1, v1, [Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v2, 0x0

    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_LINEAGE:Lasg_com/android/apksig/ApkVerifier$Issue;

    aput-object v3, v1, v2

    const/4 v2, 0x1

    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_INCONSISTENT_LINEAGES:Lasg_com/android/apksig/ApkVerifier$Issue;

    aput-object v3, v1, v2

    const/4 v2, 0x2

    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_POR_DID_NOT_VERIFY:Lasg_com/android/apksig/ApkVerifier$Issue;

    aput-object v3, v1, v2

    const/4 v2, 0x3

    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_POR_CERT_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    aput-object v3, v1, v2

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    sput-object v0, Lasg_com/android/apksig/ApkVerifier;->LINEAGE_RELATED_ISSUES:Ljava/util/Set;

    .line 103
    invoke-static {}, Lasg_com/android/apksig/ApkVerifier;->loadSupportedApkSigSchemeNames()Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lasg_com/android/apksig/ApkVerifier;->SUPPORTED_APK_SIG_SCHEME_NAMES:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>(Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Ljava/lang/Integer;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkFile",
            "apkDataSource",
            "v4SignatureFile",
            "minSdkVersion",
            "maxSdkVersion"
        }
    .end annotation

    .line 126
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 127
    iput-object p1, p0, Lasg_com/android/apksig/ApkVerifier;->mApkFile:Ljava/io/File;

    .line 128
    iput-object p2, p0, Lasg_com/android/apksig/ApkVerifier;->mApkDataSource:Lasg_com/android/apksig/util/DataSource;

    .line 129
    iput-object p3, p0, Lasg_com/android/apksig/ApkVerifier;->mV4SignatureFile:Ljava/io/File;

    .line 130
    iput-object p4, p0, Lasg_com/android/apksig/ApkVerifier;->mMinSdkVersion:Ljava/lang/Integer;

    .line 131
    iput p5, p0, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    return-void
.end method

.method synthetic constructor <init>(Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Ljava/lang/Integer;ILasg_com/android/apksig/ApkVerifier$1;)V
    .locals 0

    .line 96
    invoke-direct/range {p0 .. p5}, Lasg_com/android/apksig/ApkVerifier;-><init>(Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Ljava/lang/Integer;I)V

    return-void
.end method

.method private static checkV4Certificate(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/ApkVerifier$Result;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "v4Certs",
            "v2v3Certs",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;",
            "Lasg_com/android/apksig/ApkVerifier$Result;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1168
    :try_start_0
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/security/cert/X509Certificate;

    invoke-virtual {p0}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object p0

    .line 1169
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/security/cert/X509Certificate;

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object p1

    .line 1170
    invoke-static {p1, p0}, Ljava/util/Arrays;->equals([B[B)Z

    move-result p0

    if-nez p0, :cond_0

    .line 1171
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_V2_V3_SIGNERS_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array p1, v0, [Ljava/lang/Object;

    invoke-virtual {p2, p0, p1}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-void

    :catch_0
    move-exception p0

    .line 1174
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Failed to encode APK signer cert"

    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method private static checkV4Signer(Ljava/util/List;Ljava/util/List;[BLasg_com/android/apksig/ApkVerifier$Result;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "v3Signers",
            "v4Certs",
            "digestFromV4",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;",
            ">;",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;[B",
            "Lasg_com/android/apksig/ApkVerifier$Result;",
            ")V"
        }
    .end annotation

    .line 1150
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_0

    .line 1151
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_MULTIPLE_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {p3, v0, v3}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 1155
    :cond_0
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->access$800(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, v0, p3}, Lasg_com/android/apksig/ApkVerifier;->checkV4Certificate(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/ApkVerifier$Result;)V

    .line 1158
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/ApkVerifier;->pickBestDigestForV4(Ljava/util/List;)[B

    move-result-object p0

    .line 1159
    invoke-static {p2, p0}, Ljava/util/Arrays;->equals([B[B)Z

    move-result p1

    if-nez p1, :cond_1

    .line 1160
    sget-object p1, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_V2_V3_DIGESTS_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v0, 0x3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p0

    .line 1161
    invoke-static {p2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p2

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v3, v0, v1

    aput-object p0, v0, v2

    const/4 p0, 0x2

    aput-object p2, v0, p0

    .line 1160
    invoke-virtual {p3, p1, v0}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method private static collectApkContentDigests(Ljava/util/List;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "contentDigests",
            "apkContentDigests"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;",
            ">;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;)V"
        }
    .end annotation

    .line 1229
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    .line 1231
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getSignatureAlgorithmId()I

    move-result v1

    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 1236
    :cond_0
    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v1

    .line 1237
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getValue()[B

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static compareDigests(Ljava/util/Map;Ljava/util/Map;)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "firstDigests",
            "secondDigests"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 753
    new-instance v0, Ljava/util/HashSet;

    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 754
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 755
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    return v2

    .line 759
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 760
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    .line 761
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    .line 760
    invoke-static {v3, v1}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-nez v1, :cond_1

    return v2

    :cond_2
    const/4 p0, 0x1

    return p0
.end method

.method public static containsLineageErrors(Lasg_com/android/apksig/ApkVerifier$Result;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "result"
        }
    .end annotation

    .line 1006
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return p0

    .line 1010
    :cond_0
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->getAllErrors()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object p0

    new-instance v0, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda7;

    invoke-direct {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda7;-><init>()V

    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/Function;)Ljava/util/stream/Stream;

    move-result-object p0

    new-instance v0, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda8;

    invoke-direct {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda8;-><init>()V

    .line 1011
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/Predicate;)Z

    move-result p0

    return p0
.end method

.method private static varargs createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "verificationStatus",
            "issue",
            "params"
        }
    .end annotation

    .line 918
    new-instance v0, Lasg_com/android/apksig/ApkVerifier$Result;

    invoke-direct {v0}, Lasg_com/android/apksig/ApkVerifier$Result;-><init>()V

    .line 919
    invoke-virtual {v0, p1, p2}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 920
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkVerifier;->mergeSourceStampResult(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Result;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object p0

    return-object p0
.end method

.method private static getAndroidManifestFromApk(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/nio/ByteBuffer;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 1246
    invoke-static {p0, p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->parseZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/List;

    move-result-object v0

    .line 1250
    :try_start_0
    invoke-virtual {p1}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    invoke-interface {p0, v3, v4, v1, v2}, Lasg_com/android/apksig/util/DataSource;->slice(JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    .line 1248
    invoke-static {v0, p0}, Lasg_com/android/apksig/ApkSigner;->getAndroidManifestFromApk(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)Ljava/nio/ByteBuffer;

    move-result-object p0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 1252
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v0, "Failed to read AndroidManifest.xml"

    invoke-direct {p1, v0, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method private static getApkContentDigestFromV1SigningScheme(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "cdRecords",
            "apk",
            "zipSections"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/apk/ApkUtils$ZipSections;",
            ")",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 1200
    new-instance v0, Ljava/util/EnumMap;

    const-class v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 1202
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 1203
    const-string v2, "META-INF/MANIFEST.MF"

    invoke-virtual {v1}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_2

    return-object v0

    .line 1217
    :cond_2
    :try_start_0
    invoke-virtual {p2}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v2

    .line 1216
    invoke-static {p1, v1, v2, v3}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object p0

    .line 1218
    sget-object p1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 1219
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->computeSha256DigestBytes([B)[B

    move-result-object p0

    .line 1218
    invoke-interface {v0, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p0

    .line 1222
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string p2, "Failed to read APK"

    invoke-direct {p1, p2, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method private getApkContentDigests(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;II)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections",
            "foundApkSigSchemeIds",
            "supportedSchemeNames",
            "sigSchemeApkContentDigests",
            "apkSigSchemeVersion",
            "minSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/apk/ApkUtils$ZipSections;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;II)",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 1072
    iget v7, p0, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move v5, p6

    move v6, p7

    invoke-static/range {v0 .. v7}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigests(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;III)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object p1

    return-object p1
.end method

.method private static getApkContentDigests(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;III)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections",
            "foundApkSigSchemeIds",
            "supportedSchemeNames",
            "sigSchemeApkContentDigests",
            "apkSigSchemeVersion",
            "minSdkVersion",
            "maxSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/apk/ApkUtils$ZipSections;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;III)",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    move/from16 v0, p5

    const/4 v1, 0x0

    const/16 v2, 0x1f

    const/4 v3, 0x3

    const/4 v4, 0x2

    if-eq v0, v4, :cond_0

    if-eq v0, v3, :cond_0

    if-eq v0, v2, :cond_0

    return-object v1

    .line 1099
    :cond_0
    new-instance v12, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-direct {v12, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    if-eq v0, v3, :cond_2

    if-eq v0, v2, :cond_1

    const v2, 0x7109871a

    goto :goto_0

    :cond_1
    const v2, 0x1b93ad61

    goto :goto_0

    :cond_2
    const v2, -0xfac9740

    :goto_0
    move-object v3, p0

    move-object v5, p1

    .line 1114
    :try_start_0
    invoke-static {p0, p1, v2, v12}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v1
    :try_end_0
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1119
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move-object v3, p2

    invoke-interface {p2, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1121
    new-instance v6, Ljava/util/HashSet;

    const/4 v2, 0x1

    invoke-direct {v6, v2}, Ljava/util/HashSet;-><init>(I)V

    if-ne v0, v4, :cond_3

    .line 1123
    iget-object v5, v1, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    move-object/from16 v7, p3

    move-object v8, p2

    move/from16 v9, p6

    move/from16 v10, p7

    move-object v11, v12

    invoke-static/range {v5 .. v11}, Lasg_com/android/apksig/internal/apk/v2/V2SchemeVerifier;->parseSigners(Ljava/nio/ByteBuffer;Ljava/util/Set;Ljava/util/Map;Ljava/util/Set;IILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    goto :goto_1

    .line 1127
    :cond_3
    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    invoke-static {v1, v6, v12}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->parseSigners(Ljava/nio/ByteBuffer;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 1130
    :goto_1
    new-instance v1, Ljava/util/EnumMap;

    const-class v2, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-direct {v1, v2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 1132
    iget-object v2, v12, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1134
    iget-object v3, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    .line 1136
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getSignatureAlgorithmId()I

    move-result v5

    .line 1135
    invoke-static {v5}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v5

    if-nez v5, :cond_5

    goto :goto_2

    .line 1140
    :cond_5
    invoke-virtual {v5}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v5

    .line 1141
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getValue()[B

    move-result-object v4

    .line 1140
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 1144
    :cond_6
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, p4

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v12

    :catch_0
    return-object v1
.end method

.method private static getApkContentDigestsFromSigningSchemeResult(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkSigningSchemeResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;",
            ")",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;"
        }
    .end annotation

    .line 1187
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1188
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1189
    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    invoke-static {v1, v0}, Lasg_com/android/apksig/ApkVerifier;->collectApkContentDigests(Ljava/util/List;Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private static getContentDigests(Ljava/util/List;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "digests",
            "contentDigestsMap"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;",
            ">;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;)V"
        }
    .end annotation

    .line 989
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    .line 991
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getSignatureAlgorithmId()I

    move-result v1

    .line 990
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 995
    :cond_0
    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v1

    .line 996
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getValue()[B

    move-result-object v0

    .line 995
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static getContentDigestsFromResult(Lasg_com/android/apksig/ApkVerifier$Result;I)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "result",
            "schemeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/ApkVerifier$Result;",
            "I)",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;"
        }
    .end annotation

    .line 960
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const/16 v1, 0x1f

    const/4 v2, 0x3

    const/4 v3, 0x2

    if-eq p1, v3, :cond_0

    if-eq p1, v2, :cond_0

    if-eq p1, v1, :cond_0

    return-object v0

    :cond_0
    if-eq p1, v3, :cond_3

    if-eq p1, v2, :cond_2

    if-eq p1, v1, :cond_1

    goto :goto_3

    .line 978
    :cond_1
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->getV31SchemeSigners()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 979
    invoke-virtual {p1}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v0}, Lasg_com/android/apksig/ApkVerifier;->getContentDigests(Ljava/util/List;Ljava/util/Map;)V

    goto :goto_0

    .line 973
    :cond_2
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->getV3SchemeSigners()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 974
    invoke-virtual {p1}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v0}, Lasg_com/android/apksig/ApkVerifier;->getContentDigests(Ljava/util/List;Ljava/util/Map;)V

    goto :goto_1

    .line 968
    :cond_3
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->getV2SchemeSigners()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    .line 969
    invoke-virtual {p1}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v0}, Lasg_com/android/apksig/ApkVerifier;->getContentDigests(Ljava/util/List;Ljava/util/Map;)V

    goto :goto_2

    :cond_4
    :goto_3
    return-object v0
.end method

.method public static getLineageFromResult(Lasg_com/android/apksig/ApkVerifier$Result;II)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "result",
            "sdkVersion",
            "schemeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/cert/CertificateEncodingException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    const/4 p1, 0x0

    const/4 v0, 0x3

    if-eq p2, v0, :cond_0

    const/16 v1, 0x1f

    if-ne p2, v1, :cond_1

    .line 1028
    :cond_0
    invoke-static {p0}, Lasg_com/android/apksig/ApkVerifier;->containsLineageErrors(Lasg_com/android/apksig/ApkVerifier$Result;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    return-object p1

    :cond_2
    if-ne p2, v0, :cond_3

    .line 1033
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->getV3SchemeSigners()Ljava/util/List;

    move-result-object p0

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result;->getV31SchemeSigners()Ljava/util/List;

    move-result-object p0

    .line 1034
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_4

    return-object p1

    :cond_4
    const/4 p2, 0x0

    .line 1037
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    .line 1038
    invoke-static {p0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->access$1300(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p2

    if-nez p2, :cond_5

    .line 1039
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 1041
    :try_start_0
    new-instance p2, Lasg_com/android/apksig/SigningCertificateLineage$Builder;

    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig$Builder;

    move-object v1, p1

    check-cast v1, Lasg_com/android/apksig/KeyConfig;

    .line 1045
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object p0

    invoke-direct {v0, p1, p0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig$Builder;-><init>(Lasg_com/android/apksig/KeyConfig;Ljava/security/cert/X509Certificate;)V

    .line 1046
    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    move-result-object p0

    invoke-direct {p2, p0}, Lasg_com/android/apksig/SigningCertificateLineage$Builder;-><init>(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)V

    .line 1047
    invoke-virtual {p2}, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    return-object p1

    :cond_5
    :goto_1
    return-object p2
.end method

.method private static getMinimumSignatureSchemeVersionForTargetSdk(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "targetSdkVersion"
        }
    .end annotation

    const/16 v0, 0x1e

    if-lt p0, v0, :cond_0

    const/4 p0, 0x2

    return p0

    :cond_0
    const/4 p0, 0x1

    return p0
.end method

.method public static getSigningBlockResult(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;II)Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections",
            "sdkVersion",
            "schemeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 942
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 944
    invoke-static {p2}, Lasg_com/android/apksig/ApkVerifier;->getSupportedSchemeNames(I)Ljava/util/Map;

    move-result-object v3

    .line 945
    new-instance v2, Ljava/util/HashSet;

    const/4 v0, 0x2

    invoke-direct {v2, v0}, Ljava/util/HashSet;-><init>(I)V

    .line 947
    new-instance v8, Lasg_com/android/apksig/ApkVerifier$Result;

    invoke-direct {v8}, Lasg_com/android/apksig/ApkVerifier$Result;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move v5, p3

    move v6, p2

    move v7, p2

    .line 948
    invoke-static/range {v0 .. v7}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigests(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;III)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object p0

    invoke-static {v8, p0}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    return-object v8
.end method

.method private static getSupportedSchemeNames(I)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "maxSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/16 v0, 0x1c

    if-lt p0, v0, :cond_0

    .line 678
    sget-object p0, Lasg_com/android/apksig/ApkVerifier;->SUPPORTED_APK_SIG_SCHEME_NAMES:Ljava/util/Map;

    goto :goto_0

    :cond_0
    const/16 v0, 0x18

    if-lt p0, v0, :cond_1

    .line 680
    new-instance p0, Ljava/util/HashMap;

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Ljava/util/HashMap;-><init>(I)V

    const/4 v0, 0x2

    .line 681
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, Lasg_com/android/apksig/ApkVerifier;->SUPPORTED_APK_SIG_SCHEME_NAMES:Ljava/util/Map;

    .line 683
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 682
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 681
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 685
    :cond_1
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method static synthetic lambda$containsLineageErrors$1(Lasg_com/android/apksig/ApkVerifier$IssueWithParams;)Lasg_com/android/apksig/ApkVerifier$Issue;
    .locals 0

    .line 1010
    invoke-virtual {p0}, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->getIssue()Lasg_com/android/apksig/ApkVerifier$Issue;

    move-result-object p0

    return-object p0
.end method

.method static synthetic lambda$containsLineageErrors$2(Lasg_com/android/apksig/ApkVerifier$Issue;)Z
    .locals 1

    .line 1011
    sget-object v0, Lasg_com/android/apksig/ApkVerifier;->LINEAGE_RELATED_ISSUES:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method static synthetic lambda$verify$0(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)I
    .locals 0

    .line 237
    iget p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->minSdkVersion:I

    return p0
.end method

.method private static loadSupportedApkSigSchemeNames()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 106
    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 108
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "APK Signature Scheme v2"

    .line 107
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x3

    .line 110
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "APK Signature Scheme v3"

    .line 109
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method private static mergeSourceStampResult(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Result;)Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "verificationStatus",
            "result"
        }
    .end annotation

    .line 930
    new-instance v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;-><init>(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;)V

    invoke-static {p1, v0}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1202(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;)Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo;

    return-object p1
.end method

.method private static pickBestDigestForV4(Ljava/util/List;)[B
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "contentDigests"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;",
            ">;)[B"
        }
    .end annotation

    .line 1180
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1181
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkVerifier;->collectApkContentDigests(Ljava/util/List;Ljava/util/Map;)V

    .line 1182
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->pickBestDigestForV4(Ljava/util/Map;)[B

    move-result-object p0

    return-object p0
.end method

.method private verify(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 19
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apk"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    .line 188
    iget v9, v1, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    .line 192
    :try_start_0
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v10
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_c

    .line 199
    invoke-direct {v1, v0, v10}, Lasg_com/android/apksig/ApkVerifier;->verifyAndGetMinSdkVersion(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)I

    move-result v11

    .line 201
    new-instance v12, Lasg_com/android/apksig/ApkVerifier$Result;

    invoke-direct {v12}, Lasg_com/android/apksig/ApkVerifier$Result;-><init>()V

    .line 202
    new-instance v13, Ljava/util/HashMap;

    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 214
    invoke-static {v9}, Lasg_com/android/apksig/ApkVerifier;->getSupportedSchemeNames(I)Ljava/util/Map;

    move-result-object v14

    .line 219
    new-instance v15, Ljava/util/HashSet;

    const/4 v8, 0x2

    invoke-direct {v15, v8}, Ljava/util/HashSet;-><init>(I)V

    const/16 v7, 0x18

    const/4 v6, 0x3

    const/4 v5, 0x0

    if-lt v9, v7, :cond_8

    .line 221
    sget-object v2, Lasg_com/android/apksig/util/RunnablesExecutor;->SINGLE_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    const/16 v3, 0x21

    const/16 v4, 0x1f

    if-lt v9, v3, :cond_0

    .line 228
    :try_start_1
    new-instance v8, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    .line 229
    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-direct {v8, v0, v10, v3, v9}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;II)V

    .line 231
    invoke-virtual {v8, v2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object v3

    const v8, 0x1b93ad61

    .line 232
    invoke-virtual {v3, v8}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object v3

    .line 233
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;

    move-result-object v3

    .line 234
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->verify()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object v3

    .line 235
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v15, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 236
    iget-object v8, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-static {v8}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object v8

    new-instance v7, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda6;

    invoke-direct {v7}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda6;-><init>()V

    invoke-static {v8, v7}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;

    move-result-object v7

    .line 237
    invoke-static {v7}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/IntStream;)Ljava/util/OptionalInt;

    move-result-object v7

    invoke-static {v7, v5}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;I)I

    move-result v7
    :try_end_1
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 238
    :try_start_2
    invoke-static {v12, v3}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 240
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    .line 241
    invoke-static {v3}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigestsFromSigningSchemeResult(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Ljava/util/Map;

    move-result-object v3

    .line 239
    invoke-interface {v13, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_0

    :catch_0
    nop

    goto :goto_0

    :catch_1
    nop

    const/4 v7, 0x0

    .line 245
    :goto_0
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v3

    if-eqz v3, :cond_1

    return-object v12

    :cond_0
    const/4 v7, 0x0

    :cond_1
    const/16 v3, 0x1c

    if-lt v9, v3, :cond_4

    .line 254
    :try_start_3
    new-instance v8, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    .line 255
    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-direct {v8, v0, v10, v5, v9}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;II)V

    .line 257
    invoke-virtual {v8, v2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object v5

    const v8, -0xfac9740

    .line 258
    invoke-virtual {v5, v8}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object v5

    if-lez v7, :cond_2

    .line 260
    invoke-virtual {v5, v7}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setRotationMinSdkVersion(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    .line 262
    :cond_2
    invoke-virtual {v5}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;

    move-result-object v5

    invoke-virtual {v5}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->verify()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object v5

    .line 263
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v15, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 264
    invoke-static {v12, v5}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 266
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    .line 267
    invoke-static {v5}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigestsFromSigningSchemeResult(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Ljava/util/Map;

    move-result-object v5

    .line 265
    invoke-interface {v13, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_1

    :catch_2
    nop

    .line 273
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 272
    invoke-interface {v15, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    .line 274
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V31_BLOCK_FOUND_WITHOUT_V3_BLOCK:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v5, 0x0

    new-array v7, v5, [Ljava/lang/Object;

    invoke-virtual {v12, v4, v7}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    :goto_1
    const/4 v5, 0x0

    .line 277
    :goto_2
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v4

    if-eqz v4, :cond_4

    return-object v12

    :cond_4
    if-lt v11, v3, :cond_6

    .line 286
    invoke-interface {v15}, Ljava/util/Set;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_3

    :cond_5
    move/from16 v17, v11

    const/4 v11, 0x0

    const/16 v18, 0x2

    goto :goto_5

    :cond_6
    :goto_3
    const/16 v7, 0x18

    .line 295
    :try_start_4
    invoke-static {v11, v7}, Ljava/lang/Math;->max(II)I

    move-result v8
    :try_end_4
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_4 .. :try_end_4} :catch_3

    move-object/from16 v3, p1

    move-object v4, v10

    move/from16 v17, v11

    const/4 v11, 0x0

    move-object v5, v14

    move-object v6, v15

    move v7, v8

    const/16 v18, 0x2

    move v8, v9

    .line 289
    :try_start_5
    invoke-static/range {v2 .. v8}, Lasg_com/android/apksig/internal/apk/v2/V2SchemeVerifier;->verify(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Map;Ljava/util/Set;II)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object v2

    .line 297
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v15, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 298
    invoke-static {v12, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 300
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 301
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigestsFromSigningSchemeResult(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Ljava/util/Map;

    move-result-object v2

    .line 299
    invoke-interface {v13, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_4

    :catch_3
    move/from16 v17, v11

    const/4 v11, 0x0

    const/16 v18, 0x2

    :catch_4
    nop

    .line 305
    :goto_4
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_7

    return-object v12

    .line 311
    :cond_7
    :goto_5
    iget-object v2, v1, Lasg_com/android/apksig/ApkVerifier;->mV4SignatureFile:Ljava/io/File;

    if-eqz v2, :cond_9

    .line 313
    invoke-static {v0, v2}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeVerifier;->verify(Lasg_com/android/apksig/util/DataSource;Ljava/io/File;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object v2

    const/4 v3, 0x4

    .line 315
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 314
    invoke-interface {v15, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 316
    invoke-static {v12, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 317
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_9

    return-object v12

    :cond_8
    move/from16 v17, v11

    const/4 v11, 0x0

    const/16 v18, 0x2

    :cond_9
    const/16 v2, 0x1a

    const/4 v8, 0x0

    const/4 v7, 0x1

    if-lt v9, v2, :cond_b

    .line 327
    invoke-static {v0, v10}, Lasg_com/android/apksig/ApkVerifier;->getAndroidManifestFromApk(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/nio/ByteBuffer;

    move-result-object v2

    .line 330
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v3

    invoke-static {v3}, Lasg_com/android/apksig/apk/ApkUtils;->getTargetSandboxVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I

    move-result v3

    if-le v3, v7, :cond_a

    .line 332
    invoke-interface {v15}, Ljava/util/Set;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_a

    .line 333
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->NO_SIG_FOR_TARGET_SANDBOX_VERSION:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 335
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v5, v7, [Ljava/lang/Object;

    aput-object v3, v5, v11

    .line 333
    invoke-virtual {v12, v4, v5}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    :cond_a
    move-object/from16 v16, v2

    goto :goto_6

    :cond_b
    move-object/from16 v16, v8

    .line 341
    :goto_6
    invoke-static {v0, v10}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->parseZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/List;

    move-result-object v6

    move/from16 v5, v17

    const/16 v2, 0x18

    if-lt v5, v2, :cond_d

    .line 347
    invoke-interface {v15}, Ljava/util/Set;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_c

    goto :goto_7

    :cond_c
    move v14, v5

    move-object v15, v6

    const/16 v17, 0x1

    goto :goto_8

    :cond_d
    :goto_7
    move-object/from16 v2, p1

    move-object v3, v10

    move-object v4, v14

    move v14, v5

    move-object v5, v15

    move-object v15, v6

    move v6, v14

    const/16 v17, 0x1

    move v7, v9

    .line 349
    invoke-static/range {v2 .. v7}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->verify(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Map;Ljava/util/Set;II)Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;

    move-result-object v2

    .line 356
    invoke-static {v12, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->access$100(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)V

    .line 358
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 359
    invoke-static {v15, v0, v10}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigestFromV1SigningScheme(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/Map;

    move-result-object v3

    .line 357
    invoke-interface {v13, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    :goto_8
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_e

    return-object v12

    .line 368
    :cond_e
    :try_start_6
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 369
    const-string v4, "stamp-cert-sha256"

    .line 370
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v5

    .line 369
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    goto :goto_9

    :cond_10
    move-object v3, v8

    :goto_9
    if-eqz v3, :cond_11

    .line 382
    invoke-virtual {v10}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v4

    .line 379
    invoke-static {v0, v3, v4, v5}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object v4

    const/16 v2, 0x1e

    .line 389
    invoke-static {v14, v2}, Ljava/lang/Math;->max(II)I

    move-result v6

    move-object/from16 v2, p1

    move-object v3, v10

    move-object v5, v13

    move v7, v9

    .line 384
    invoke-static/range {v2 .. v7}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampVerifier;->verify(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;[BLjava/util/Map;II)Lasg_com/android/apksig/internal/apk/ApkSigResult;

    move-result-object v2

    .line 391
    invoke-static {v12, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->access$200(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigResult;)V
    :try_end_6
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_6 .. :try_end_6} :catch_6
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_a

    :catch_5
    move-exception v0

    .line 396
    new-instance v2, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v3, "Failed to read APK"

    invoke-direct {v2, v3, v0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 394
    :catch_6
    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->SOURCE_STAMP_SIG_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v2, v3}, Lasg_com/android/apksig/ApkVerifier$Result;->addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 398
    :cond_11
    :goto_a
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_12

    return-object v12

    .line 404
    :cond_12
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV1Scheme()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV2Scheme()Z

    move-result v2

    if-eqz v2, :cond_18

    .line 405
    new-instance v2, Ljava/util/ArrayList;

    .line 406
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV1SchemeSigners()Ljava/util/List;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 407
    new-instance v3, Ljava/util/ArrayList;

    .line 408
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV2SchemeSigners()Ljava/util/List;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 409
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 410
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 411
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_13

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    .line 413
    :try_start_7
    new-instance v13, Lasg_com/android/apksig/ApkVerifier$ByteArray;

    invoke-virtual {v7}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v14

    invoke-virtual {v14}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v14

    invoke-direct {v13, v14, v8}, Lasg_com/android/apksig/ApkVerifier$ByteArray;-><init>([BLasg_com/android/apksig/ApkVerifier$1;)V

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_7 .. :try_end_7} :catch_7

    goto :goto_b

    :catch_7
    move-exception v0

    .line 415
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to encode JAR signer "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 416
    invoke-virtual {v7}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " certs"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 419
    :cond_13
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_14

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    .line 421
    :try_start_8
    new-instance v13, Lasg_com/android/apksig/ApkVerifier$ByteArray;

    invoke-virtual {v7}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v14

    invoke-virtual {v14}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v14

    invoke-direct {v13, v14, v8}, Lasg_com/android/apksig/ApkVerifier$ByteArray;-><init>([BLasg_com/android/apksig/ApkVerifier$1;)V

    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_8
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_8 .. :try_end_8} :catch_8

    goto :goto_c

    :catch_8
    move-exception v0

    .line 423
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to encode APK Signature Scheme v2 signer (index: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 425
    invoke-virtual {v7}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getIndex()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ") certs"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :cond_14
    const/4 v6, 0x0

    .line 430
    :goto_d
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ge v6, v7, :cond_16

    .line 431
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lasg_com/android/apksig/ApkVerifier$ByteArray;

    .line 432
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_15

    .line 433
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    .line 434
    sget-object v6, Lasg_com/android/apksig/ApkVerifier$Issue;->V2_SIG_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v7, v11, [Ljava/lang/Object;

    invoke-static {v2, v6, v7}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->access$400(Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_e

    :cond_15
    add-int/lit8 v6, v6, 0x1

    goto :goto_d

    :cond_16
    :goto_e
    const/4 v2, 0x0

    .line 438
    :goto_f
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v2, v6, :cond_18

    .line 439
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lasg_com/android/apksig/ApkVerifier$ByteArray;

    .line 440
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_17

    .line 441
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    .line 442
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->JAR_SIG_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v4, v11, [Ljava/lang/Object;

    invoke-static {v2, v3, v4}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->access$500(Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_10

    :cond_17
    add-int/lit8 v2, v2, 0x1

    goto :goto_f

    .line 451
    :cond_18
    :goto_10
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV3Scheme()Z

    move-result v2

    if-eqz v2, :cond_1f

    .line 452
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV1Scheme()Z

    move-result v2

    if-nez v2, :cond_19

    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV2Scheme()Z

    move-result v2

    if-eqz v2, :cond_1f

    .line 453
    :cond_19
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v2

    .line 455
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV1Scheme()Z

    move-result v3

    if-eqz v3, :cond_1b

    .line 456
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV1SchemeSigners()Ljava/util/List;

    move-result-object v3

    .line 457
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x1

    if-eq v4, v5, :cond_1a

    .line 460
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MULTIPLE_PAST_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v6, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v4, v6}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 462
    :cond_1a
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    invoke-static {v3}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->access$600(Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/security/cert/X509Certificate;

    goto :goto_11

    :cond_1b
    const/4 v5, 0x1

    .line 464
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV2SchemeSigners()Ljava/util/List;

    move-result-object v3

    .line 465
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-eq v4, v5, :cond_1c

    .line 468
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MULTIPLE_PAST_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v6, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v4, v6}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 470
    :cond_1c
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    invoke-static {v3}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->access$700(Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/security/cert/X509Certificate;

    :goto_11
    if-nez v2, :cond_1e

    .line 475
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV3SchemeSigners()Ljava/util/List;

    move-result-object v2

    .line 476
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    if-eq v4, v5, :cond_1d

    .line 479
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MULTIPLE_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v6, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v4, v6}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 482
    :cond_1d
    :try_start_9
    invoke-virtual {v3}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v3

    .line 483
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->access$800(Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v2}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v2

    .line 482
    invoke-static {v3, v2}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v2

    if-nez v2, :cond_20

    .line 484
    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_PAST_SIGNERS_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v2, v3}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    :try_end_9
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_9 .. :try_end_9} :catch_9

    goto :goto_12

    :catch_9
    move-exception v0

    .line 488
    new-instance v2, Ljava/lang/RuntimeException;

    const-string v3, "Failed to encode APK Signature Scheme v3 signer cert"

    invoke-direct {v2, v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 495
    :cond_1e
    :try_start_a
    invoke-virtual {v2, v3}, Lasg_com/android/apksig/SigningCertificateLineage;->getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v2

    .line 496
    invoke-virtual {v2}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v2

    if-eq v2, v5, :cond_20

    .line 498
    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_PAST_SIGNERS_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v2, v3}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    :try_end_a
    .catch Ljava/lang/IllegalArgumentException; {:try_start_a .. :try_end_a} :catch_a

    goto :goto_12

    .line 502
    :catch_a
    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_PAST_SIGNERS_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v2, v3}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_12

    :cond_1f
    const/4 v5, 0x1

    .line 510
    :cond_20
    :goto_12
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV4Scheme()Z

    move-result v2

    if-eqz v2, :cond_2a

    .line 511
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV4SchemeSigners()Ljava/util/List;

    move-result-object v2

    .line 514
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;

    invoke-virtual {v3}, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object v3

    .line 515
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-eq v4, v5, :cond_21

    .line 516
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_UNEXPECTED_DIGESTS:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-array v7, v5, [Ljava/lang/Object;

    aput-object v6, v7, v11

    invoke-virtual {v12, v4, v7}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 517
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_21

    return-object v12

    .line 521
    :cond_21
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getValue()[B

    move-result-object v3

    .line 523
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV3Scheme()Z

    move-result v4

    if-eqz v4, :cond_26

    .line 524
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV31Scheme()Z

    move-result v4

    if-eqz v4, :cond_22

    const/4 v8, 0x2

    goto :goto_13

    :cond_22
    const/4 v8, 0x1

    .line 526
    :goto_13
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    if-eq v6, v8, :cond_24

    if-eqz v4, :cond_23

    .line 527
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V41_SIG_NEEDS_TWO_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    goto :goto_14

    .line 528
    :cond_23
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_MULTIPLE_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    :goto_14
    new-array v2, v11, [Ljava/lang/Object;

    .line 527
    invoke-virtual {v12, v0, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v12

    .line 532
    :cond_24
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV3SchemeSigners()Ljava/util/List;

    move-result-object v6

    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;

    invoke-static {v7}, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;->access$900(Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;)Ljava/util/List;

    move-result-object v7

    invoke-static {v6, v7, v3, v12}, Lasg_com/android/apksig/ApkVerifier;->checkV4Signer(Ljava/util/List;Ljava/util/List;[BLasg_com/android/apksig/ApkVerifier$Result;)V

    if-eqz v4, :cond_2a

    .line 536
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;

    invoke-virtual {v3}, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object v3

    .line 537
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-eq v4, v5, :cond_25

    .line 538
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_UNEXPECTED_DIGESTS:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-array v7, v5, [Ljava/lang/Object;

    aput-object v6, v7, v11

    invoke-virtual {v12, v4, v7}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 539
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_25

    return-object v12

    .line 543
    :cond_25
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getValue()[B

    move-result-object v3

    .line 544
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV31SchemeSigners()Ljava/util/List;

    move-result-object v4

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;

    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;->access$900(Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;)Ljava/util/List;

    move-result-object v2

    invoke-static {v4, v2, v3, v12}, Lasg_com/android/apksig/ApkVerifier;->checkV4Signer(Ljava/util/List;Ljava/util/List;[BLasg_com/android/apksig/ApkVerifier$Result;)V

    goto :goto_15

    .line 547
    :cond_26
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV2Scheme()Z

    move-result v4

    if-eqz v4, :cond_29

    .line 548
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    if-eq v4, v5, :cond_27

    .line 549
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_MULTIPLE_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v6, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v4, v6}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 552
    :cond_27
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV2SchemeSigners()Ljava/util/List;

    move-result-object v4

    .line 553
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    if-eq v6, v5, :cond_28

    .line 554
    sget-object v6, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_MULTIPLE_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v7, v11, [Ljava/lang/Object;

    invoke-virtual {v12, v6, v7}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 558
    :cond_28
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;

    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;->access$900(Lasg_com/android/apksig/ApkVerifier$Result$V4SchemeSignerInfo;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    invoke-static {v6}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->access$700(Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;)Ljava/util/List;

    move-result-object v6

    invoke-static {v2, v6, v12}, Lasg_com/android/apksig/ApkVerifier;->checkV4Certificate(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/ApkVerifier$Result;)V

    .line 562
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getContentDigests()Ljava/util/List;

    move-result-object v2

    .line 561
    invoke-static {v2}, Lasg_com/android/apksig/ApkVerifier;->pickBestDigestForV4(Ljava/util/List;)[B

    move-result-object v2

    .line 563
    invoke-static {v3, v2}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v4

    if-nez v4, :cond_2a

    .line 564
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_V2_V3_DIGESTS_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object v2

    .line 565
    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x3

    new-array v8, v7, [Ljava/lang/Object;

    aput-object v6, v8, v11

    aput-object v2, v8, v5

    const/4 v2, 0x2

    aput-object v3, v8, v2

    .line 564
    invoke-virtual {v12, v4, v8}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_16

    .line 568
    :cond_29
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "V4 signature must be also verified with V2/V3"

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2a
    :goto_15
    const/4 v2, 0x2

    const/4 v7, 0x3

    :goto_16
    if-nez v16, :cond_2b

    .line 576
    :try_start_b
    invoke-static {v0, v10}, Lasg_com/android/apksig/ApkVerifier;->getAndroidManifestFromApk(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/nio/ByteBuffer;

    move-result-object v16
    :try_end_b
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_b .. :try_end_b} :catch_b

    goto :goto_17

    :catch_b
    nop

    :cond_2b
    :goto_17
    if-eqz v16, :cond_2f

    .line 584
    invoke-virtual/range {v16 .. v16}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 583
    invoke-static {v0}, Lasg_com/android/apksig/apk/ApkUtils;->getTargetSdkVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I

    move-result v0

    .line 585
    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier;->getMinimumSignatureSchemeVersionForTargetSdk(I)I

    move-result v3

    if-le v3, v5, :cond_2f

    if-lt v9, v0, :cond_2f

    if-eq v3, v2, :cond_2c

    if-eq v3, v7, :cond_2d

    goto :goto_18

    .line 593
    :cond_2c
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV2Scheme()Z

    move-result v4

    if-eqz v4, :cond_2d

    goto :goto_18

    .line 599
    :cond_2d
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV3Scheme()Z

    move-result v4

    if-nez v4, :cond_2f

    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV31Scheme()Z

    move-result v4

    if-eqz v4, :cond_2e

    goto :goto_18

    .line 602
    :cond_2e
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->MIN_SIG_SCHEME_FOR_TARGET_SDK_NOT_MET:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 603
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 604
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v0, v2, v11

    aput-object v3, v2, v5

    .line 602
    invoke-virtual {v12, v4, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 609
    :cond_2f
    :goto_18
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->containsErrors()Z

    move-result v0

    if-eqz v0, :cond_30

    return-object v12

    .line 614
    :cond_30
    invoke-static {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1000(Lasg_com/android/apksig/ApkVerifier$Result;)V

    .line 615
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV31Scheme()Z

    move-result v0

    if-eqz v0, :cond_31

    .line 616
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV31SchemeSigners()Ljava/util/List;

    move-result-object v0

    .line 617
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    sub-int/2addr v2, v5

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-virtual {v0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v0

    invoke-static {v12, v0}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1100(Lasg_com/android/apksig/ApkVerifier$Result;Ljava/security/cert/X509Certificate;)V

    goto :goto_1b

    .line 618
    :cond_31
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV3Scheme()Z

    move-result v0

    if-eqz v0, :cond_32

    .line 619
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV3SchemeSigners()Ljava/util/List;

    move-result-object v0

    .line 620
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    sub-int/2addr v2, v5

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;

    invoke-virtual {v0}, Lasg_com/android/apksig/ApkVerifier$Result$V3SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v0

    invoke-static {v12, v0}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1100(Lasg_com/android/apksig/ApkVerifier$Result;Ljava/security/cert/X509Certificate;)V

    goto :goto_1b

    .line 621
    :cond_32
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV2Scheme()Z

    move-result v0

    if-eqz v0, :cond_33

    .line 622
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV2SchemeSigners()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_34

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;

    .line 623
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V2SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v2

    invoke-static {v12, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1100(Lasg_com/android/apksig/ApkVerifier$Result;Ljava/security/cert/X509Certificate;)V

    goto :goto_19

    .line 625
    :cond_33
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->isVerifiedUsingV1Scheme()Z

    move-result v0

    if-eqz v0, :cond_35

    .line 626
    invoke-virtual {v12}, Lasg_com/android/apksig/ApkVerifier$Result;->getV1SchemeSigners()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_34

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;

    .line 627
    invoke-virtual {v2}, Lasg_com/android/apksig/ApkVerifier$Result$V1SchemeSignerInfo;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v2

    invoke-static {v12, v2}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1100(Lasg_com/android/apksig/ApkVerifier$Result;Ljava/security/cert/X509Certificate;)V

    goto :goto_1a

    :cond_34
    :goto_1b
    return-object v12

    .line 630
    :cond_35
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "APK verified, but has not verified using any of v1, v2 or v3 schemes"

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_c
    move-exception v0

    move-object v2, v0

    .line 194
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v3, "Malformed APK: not a ZIP archive"

    invoke-direct {v0, v3, v2}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method private verifyAndGetMinSdkVersion(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)I
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 643
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier;->mMinSdkVersion:Ljava/lang/Integer;

    const-string v1, ")"

    const-string v2, ") > maxSdkVersion ("

    if-eqz v0, :cond_3

    .line 644
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-ltz p1, :cond_2

    .line 648
    iget-object p1, p0, Lasg_com/android/apksig/ApkVerifier;->mMinSdkVersion:Ljava/lang/Integer;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget p2, p0, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    if-gt p1, p2, :cond_0

    goto :goto_0

    .line 649
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "minSdkVersion ("

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier;->mMinSdkVersion:Ljava/lang/Integer;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 653
    :cond_1
    :goto_0
    iget-object p1, p0, Lasg_com/android/apksig/ApkVerifier;->mMinSdkVersion:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    .line 645
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "minSdkVersion must not be negative: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier;->mMinSdkVersion:Ljava/lang/Integer;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 659
    :cond_3
    invoke-static {p1, p2}, Lasg_com/android/apksig/ApkVerifier;->getAndroidManifestFromApk(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/nio/ByteBuffer;

    move-result-object p1

    .line 662
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object p1

    invoke-static {p1}, Lasg_com/android/apksig/apk/ApkUtils;->getMinSdkVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I

    move-result p1

    .line 663
    iget p2, p0, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    if-gt p1, p2, :cond_4

    return p1

    .line 664
    :cond_4
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "minSdkVersion from APK ("

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p0, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method private verifySourceStamp(Lasg_com/android/apksig/util/DataSource;Ljava/lang/String;)Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 20
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apk",
            "expectedCertDigest"
        }
    .end annotation

    move-object/from16 v9, p0

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const/4 v10, 0x1

    const/4 v11, 0x0

    .line 778
    :try_start_0
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v12

    .line 779
    invoke-direct {v9, v0, v12}, Lasg_com/android/apksig/ApkVerifier;->verifyAndGetMinSdkVersion(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)I

    move-result v13

    .line 783
    invoke-static {v0, v12}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->parseZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/List;

    move-result-object v14

    .line 785
    invoke-interface {v14}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 786
    const-string v4, "stamp-cert-sha256"

    invoke-virtual {v3}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-nez v3, :cond_2

    .line 798
    :try_start_1
    new-instance v1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-direct {v1, v11}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    const v2, 0x6dff800d

    .line 800
    invoke-static {v0, v12, v2, v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;
    :try_end_1
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 807
    :try_start_2
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->STAMP_NOT_VERIFIED:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->SOURCE_STAMP_SIGNATURE_BLOCK_WITHOUT_CERT_DIGEST:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v11, [Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    .line 811
    :catch_0
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->STAMP_MISSING:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->SOURCE_STAMP_CERT_DIGEST_AND_SIG_BLOCK_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v11, [Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    .line 823
    :cond_2
    invoke-virtual {v12}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v4

    .line 820
    invoke-static {v0, v3, v4, v5}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object v15

    const/4 v2, 0x2

    if-eqz v1, :cond_3

    .line 825
    invoke-static {v15}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object v3

    .line 826
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    .line 827
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->CERT_DIGEST_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->SOURCE_STAMP_EXPECTED_DIGEST_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v3, v2, v11

    aput-object v1, v2, v10

    invoke-static {v0, v4, v2}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    .line 835
    :cond_3
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 837
    iget v1, v9, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    invoke-static {v1}, Lasg_com/android/apksig/ApkVerifier;->getSupportedSchemeNames(I)Ljava/util/Map;

    move-result-object v16

    .line 838
    new-instance v7, Ljava/util/HashSet;

    invoke-direct {v7, v2}, Ljava/util/HashSet;-><init>(I)V

    .line 840
    new-instance v6, Lasg_com/android/apksig/ApkVerifier$Result;

    invoke-direct {v6}, Lasg_com/android/apksig/ApkVerifier$Result;-><init>()V

    .line 842
    iget v1, v9, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    const/16 v5, 0x1c

    if-lt v1, v5, :cond_4

    .line 846
    invoke-static {v13, v5}, Ljava/lang/Math;->max(II)I

    move-result v17

    const/16 v18, 0x3

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object v3, v12

    move-object v4, v7

    const/16 v11, 0x1c

    move-object/from16 v5, v16

    move-object v10, v6

    move-object v6, v8

    move-object/from16 v19, v7

    move/from16 v7, v18

    move-object/from16 p2, v8

    move/from16 v8, v17

    .line 843
    invoke-direct/range {v1 .. v8}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigests(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;II)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 847
    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_5

    .line 848
    invoke-static {v10, v1}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 849
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->VERIFICATION_ERROR:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    invoke-static {v0, v10}, Lasg_com/android/apksig/ApkVerifier;->mergeSourceStampResult(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Result;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    :cond_4
    move-object v10, v6

    move-object/from16 v19, v7

    move-object/from16 p2, v8

    const/16 v11, 0x1c

    .line 856
    :cond_5
    iget v1, v9, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    const/16 v8, 0x18

    if-lt v1, v8, :cond_7

    if-lt v13, v11, :cond_6

    .line 857
    invoke-interface/range {v19 .. v19}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_7

    .line 861
    :cond_6
    invoke-static {v13, v8}, Ljava/lang/Math;->max(II)I

    move-result v11

    const/4 v7, 0x2

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object v3, v12

    move-object/from16 v4, v19

    move-object/from16 v5, v16

    move-object/from16 v6, p2

    move-object/from16 v16, v15

    const/16 v15, 0x18

    move v8, v11

    .line 858
    invoke-direct/range {v1 .. v8}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigests(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;II)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object v1

    if-eqz v1, :cond_8

    .line 862
    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_8

    .line 863
    invoke-static {v10, v1}, Lasg_com/android/apksig/ApkVerifier$Result;->access$000(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 864
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->VERIFICATION_ERROR:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    invoke-static {v0, v10}, Lasg_com/android/apksig/ApkVerifier;->mergeSourceStampResult(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Result;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    :cond_7
    move-object/from16 v16, v15

    const/16 v15, 0x18

    :cond_8
    if-lt v13, v15, :cond_a

    .line 870
    invoke-interface/range {v19 .. v19}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    goto :goto_1

    :cond_9
    move-object/from16 v4, p2

    goto :goto_2

    :cond_a
    :goto_1
    const/4 v1, 0x1

    .line 871
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 872
    invoke-static {v14, v0, v12}, Lasg_com/android/apksig/ApkVerifier;->getApkContentDigestFromV1SigningScheme(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/Map;

    move-result-object v1

    move-object/from16 v4, p2

    .line 871
    invoke-interface {v4, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 875
    :goto_2
    iget v6, v9, Lasg_com/android/apksig/ApkVerifier;->mMaxSdkVersion:I

    move-object/from16 v1, p1

    move-object v2, v12

    move-object/from16 v3, v16

    move v5, v13

    .line 876
    invoke-static/range {v1 .. v6}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampVerifier;->verify(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;[BLjava/util/Map;II)Lasg_com/android/apksig/internal/apk/ApkSigResult;

    move-result-object v0

    .line 883
    invoke-static {v10, v0}, Lasg_com/android/apksig/ApkVerifier$Result;->access$200(Lasg_com/android/apksig/ApkVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigResult;)V

    .line 886
    iget-boolean v0, v0, Lasg_com/android/apksig/internal/apk/ApkSigResult;->verified:Z

    if-eqz v0, :cond_b

    .line 887
    invoke-static {v10}, Lasg_com/android/apksig/ApkVerifier$Result;->access$1000(Lasg_com/android/apksig/ApkVerifier$Result;)V

    goto :goto_3

    :cond_b
    const/4 v1, 0x1

    .line 892
    invoke-virtual {v10, v1}, Lasg_com/android/apksig/ApkVerifier$Result;->setWarningsAsErrors(Z)V
    :try_end_2
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_2 .. :try_end_2} :catch_1

    :goto_3
    return-object v10

    .line 904
    :catch_1
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->STAMP_NOT_VERIFIED:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->SOURCE_STAMP_SIG_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    :catch_2
    move-exception v0

    const/4 v2, 0x0

    .line 900
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->VERIFICATION_ERROR:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->UNEXPECTED_EXCEPTION:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    aput-object v0, v4, v2

    invoke-static {v1, v3, v4}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0

    :catch_3
    move-exception v0

    goto :goto_4

    :catch_4
    move-exception v0

    goto :goto_4

    :catch_5
    move-exception v0

    .line 896
    :goto_4
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->VERIFICATION_ERROR:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->MALFORMED_APK:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    invoke-static {v1, v2, v3}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public verify()Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 158
    :try_start_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier;->mApkDataSource:Lasg_com/android/apksig/util/DataSource;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 160
    :cond_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier;->mApkFile:Ljava/io/File;

    if-eqz v1, :cond_2

    .line 161
    new-instance v1, Ljava/io/RandomAccessFile;

    iget-object v2, p0, Lasg_com/android/apksig/ApkVerifier;->mApkFile:Ljava/io/File;

    const-string v3, "r"

    invoke-direct {v1, v2, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 163
    :try_start_1
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->length()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    invoke-static {v1, v4, v5, v2, v3}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/io/RandomAccessFile;JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v6, v1

    move-object v1, v0

    move-object v0, v6

    .line 167
    :goto_0
    :try_start_2
    invoke-direct {p0, v1}, Lasg_com/android/apksig/ApkVerifier;->verify(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v0, :cond_1

    .line 170
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    :cond_1
    return-object v1

    :catchall_0
    move-exception v0

    move-object v6, v1

    move-object v1, v0

    move-object v0, v6

    goto :goto_1

    .line 165
    :cond_2
    :try_start_3
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "APK not provided"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v1

    :goto_1
    if-eqz v0, :cond_3

    .line 170
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 172
    :cond_3
    throw v1
.end method

.method public verifySourceStamp()Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 1

    const/4 v0, 0x0

    .line 701
    invoke-virtual {p0, v0}, Lasg_com/android/apksig/ApkVerifier;->verifySourceStamp(Ljava/lang/String;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object v0

    return-object v0
.end method

.method public verifySourceStamp(Ljava/lang/String;)Lasg_com/android/apksig/ApkVerifier$Result;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "expectedCertDigest"
        }
    .end annotation

    const/4 v0, 0x0

    .line 720
    :try_start_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier;->mApkDataSource:Lasg_com/android/apksig/util/DataSource;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 722
    :cond_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier;->mApkFile:Ljava/io/File;

    if-eqz v1, :cond_2

    .line 723
    new-instance v1, Ljava/io/RandomAccessFile;

    iget-object v2, p0, Lasg_com/android/apksig/ApkVerifier;->mApkFile:Ljava/io/File;

    const-string v3, "r"

    invoke-direct {v1, v2, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 725
    :try_start_1
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->length()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    invoke-static {v1, v4, v5, v2, v3}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/io/RandomAccessFile;JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v6, v1

    move-object v1, v0

    move-object v0, v6

    .line 729
    :goto_0
    :try_start_2
    invoke-direct {p0, v1, p1}, Lasg_com/android/apksig/ApkVerifier;->verifySourceStamp(Lasg_com/android/apksig/util/DataSource;Ljava/lang/String;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object p1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v0, :cond_1

    .line 737
    :try_start_3
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    :catch_0
    :cond_1
    return-object p1

    :catchall_0
    move-exception p1

    move-object v0, v1

    goto :goto_2

    :catch_1
    move-exception p1

    move-object v0, v1

    goto :goto_1

    .line 727
    :cond_2
    :try_start_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v1, "APK not provided"

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :catch_2
    move-exception p1

    .line 731
    :goto_1
    :try_start_5
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;->VERIFICATION_ERROR:Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;

    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->UNEXPECTED_EXCEPTION:Lasg_com/android/apksig/ApkVerifier$Issue;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object p1, v3, v4

    invoke-static {v1, v2, v3}, Lasg_com/android/apksig/ApkVerifier;->createSourceStampResultWithError(Lasg_com/android/apksig/ApkVerifier$Result$SourceStampInfo$SourceStampVerificationStatus;Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)Lasg_com/android/apksig/ApkVerifier$Result;

    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-eqz v0, :cond_3

    .line 737
    :try_start_6
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    :catch_3
    :cond_3
    return-object p1

    :goto_2
    if-eqz v0, :cond_4

    :try_start_7
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 741
    :catch_4
    :cond_4
    throw p1
.end method
