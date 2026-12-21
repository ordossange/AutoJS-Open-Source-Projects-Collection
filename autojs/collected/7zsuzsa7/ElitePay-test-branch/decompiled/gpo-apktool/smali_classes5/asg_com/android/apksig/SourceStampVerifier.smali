.class public Lasg_com/android/apksig/SourceStampVerifier;
.super Ljava/lang/Object;
.source "SourceStampVerifier.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/SourceStampVerifier$Result;,
        Lasg_com/android/apksig/SourceStampVerifier$Builder;
    }
.end annotation


# instance fields
.field private final mApkDataSource:Lasg_com/android/apksig/util/DataSource;

.field private final mApkFile:Ljava/io/File;

.field private final mMaxSdkVersion:I

.field private final mMinSdkVersion:I


# direct methods
.method private constructor <init>(Ljava/io/File;Lasg_com/android/apksig/util/DataSource;II)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkFile",
            "apkDataSource",
            "minSdkVersion",
            "maxSdkVersion"
        }
    .end annotation

    .line 88
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 89
    iput-object p1, p0, Lasg_com/android/apksig/SourceStampVerifier;->mApkFile:Ljava/io/File;

    .line 90
    iput-object p2, p0, Lasg_com/android/apksig/SourceStampVerifier;->mApkDataSource:Lasg_com/android/apksig/util/DataSource;

    .line 91
    iput p3, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    .line 92
    iput p4, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    return-void
.end method

.method synthetic constructor <init>(Ljava/io/File;Lasg_com/android/apksig/util/DataSource;IILasg_com/android/apksig/SourceStampVerifier$1;)V
    .locals 0

    .line 77
    invoke-direct {p0, p1, p2, p3, p4}, Lasg_com/android/apksig/SourceStampVerifier;-><init>(Ljava/io/File;Lasg_com/android/apksig/util/DataSource;II)V

    return-void
.end method

.method private static getApkContentDigestFromV1SigningScheme(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;Lasg_com/android/apksig/SourceStampVerifier$Result;)Ljava/util/Map;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "cdRecords",
            "apk",
            "zipSections",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/zip/ZipSections;",
            "Lasg_com/android/apksig/SourceStampVerifier$Result;",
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

    .line 489
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 490
    new-instance v2, Ljava/util/EnumMap;

    const-class v3, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-direct {v2, v3}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 492
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v3, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 493
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    if-nez v3, :cond_2

    .line 497
    const-string v6, "META-INF/MANIFEST.MF"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    move-object v3, v4

    goto :goto_0

    .line 501
    :cond_2
    const-string v6, "META-INF/"

    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_0

    const-string v6, ".RSA"

    .line 502
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, ".DSA"

    .line 503
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, ".EC"

    .line 504
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 505
    :cond_3
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    if-nez v3, :cond_5

    return-object v2

    .line 514
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    const-string v4, "Failed to read APK"

    const/4 v5, 0x0

    if-eqz p0, :cond_6

    const/16 p0, 0x24

    .line 515
    new-array v0, v5, [Ljava/lang/Object;

    invoke-virtual {p3, p0, v0}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationWarning(I[Ljava/lang/Object;)V

    goto :goto_2

    .line 517
    :cond_6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_7
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 519
    :try_start_0
    const-string v6, "X.509"

    invoke-static {v6}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    move-result-object v6

    .line 521
    invoke-virtual {p2}, Lasg_com/android/apksig/zip/ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v7

    .line 520
    invoke-static {p1, v0, v7, v8}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object v7

    .line 522
    new-instance v8, Ljava/io/ByteArrayInputStream;

    invoke-direct {v8, v7}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-virtual {v6, v8}, Ljava/security/cert/CertificateFactory;->generateCertificates(Ljava/io/InputStream;)Ljava/util/Collection;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/security/cert/Certificate;

    .line 526
    instance-of v8, v7, Ljava/security/cert/X509Certificate;

    if-eqz v8, :cond_8

    .line 527
    new-instance v6, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;

    invoke-direct {v6}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;-><init>()V

    .line 528
    check-cast v7, Ljava/security/cert/X509Certificate;

    invoke-virtual {v6, v7}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->setSigningCertificate(Ljava/security/cert/X509Certificate;)V

    .line 529
    invoke-static {p3, v6}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$400(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V
    :try_end_0
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    .line 540
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    invoke-direct {p1, v4, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :catch_1
    move-exception p0

    .line 537
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v0

    const/4 v6, 0x2

    new-array v6, v6, [Ljava/lang/Object;

    aput-object v0, v6, v5

    aput-object p0, v6, v1

    const/16 p0, 0x25

    .line 536
    invoke-virtual {p3, p0, v6}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationWarning(I[Ljava/lang/Object;)V

    .line 547
    :cond_9
    :goto_2
    :try_start_1
    invoke-virtual {p2}, Lasg_com/android/apksig/zip/ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide p2

    .line 546
    invoke-static {p1, v3, p2, p3}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object p0

    .line 548
    sget-object p1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 549
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtilsLite;->computeSha256DigestBytes([B)[B

    move-result-object p0

    .line 548
    invoke-interface {v2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_1 .. :try_end_1} :catch_2

    return-object v2

    :catch_2
    move-exception p0

    .line 552
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    invoke-direct {p1, v4, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method private parseSigner(Ljava/nio/ByteBuffer;ILjava/security/cert/CertificateFactory;Ljava/util/Map;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerBlock",
            "apkSigSchemeVersion",
            "certFactory",
            "apkContentDigests",
            "signerInfo"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "I",
            "Ljava/security/cert/CertificateFactory;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;",
            "Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    const/4 v0, 0x2

    const/4 v1, 0x0

    if-ne p2, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 406
    :goto_0
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object p1

    .line 407
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v2

    .line 408
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v3

    const/16 v4, 0x1f

    if-ne p2, v4, :cond_2

    .line 415
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p2

    .line 416
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p1

    .line 417
    invoke-virtual {p5, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->setMinSdkVersion(I)V

    .line 418
    invoke-virtual {p5, p1}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->setMaxSdkVersion(I)V

    .line 421
    iget p2, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    if-lt p1, p2, :cond_1

    invoke-virtual {p5}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMinSdkVersion()I

    move-result p1

    iget p2, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    if-le p1, p2, :cond_2

    :cond_1
    return-void

    .line 427
    :cond_2
    :goto_1
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result p1

    if-eqz p1, :cond_5

    .line 429
    :try_start_0
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object p1

    .line 430
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p2

    .line 431
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->readLengthPrefixedByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object p1

    .line 432
    invoke-static {p2}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object p2

    if-nez p2, :cond_3

    goto :goto_1

    .line 436
    :cond_3
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object p2

    invoke-interface {p4, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    nop

    if-eqz v0, :cond_4

    const/16 p1, 0x8

    goto :goto_2

    :cond_4
    const/16 p1, 0x10

    .line 440
    :goto_2
    new-array p2, v1, [Ljava/lang/Object;

    .line 438
    invoke-virtual {p5, p1, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->addVerificationWarning(I[Ljava/lang/Object;)V

    return-void

    .line 446
    :cond_5
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 447
    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->readLengthPrefixedByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object p1

    .line 450
    :try_start_1
    new-instance p2, Ljava/io/ByteArrayInputStream;

    invoke-direct {p2, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-virtual {p3, p2}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    move-result-object p2

    check-cast p2, Ljava/security/cert/X509Certificate;
    :try_end_1
    .catch Ljava/security/cert/CertificateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 462
    new-instance p3, Lasg_com/android/apksig/internal/util/GuaranteedEncodedFormX509Certificate;

    invoke-direct {p3, p2, p1}, Lasg_com/android/apksig/internal/util/GuaranteedEncodedFormX509Certificate;-><init>(Ljava/security/cert/X509Certificate;[B)V

    .line 463
    invoke-virtual {p5, p3}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->setSigningCertificate(Ljava/security/cert/X509Certificate;)V

    goto :goto_4

    :catch_1
    nop

    if-eqz v0, :cond_6

    const/4 p1, 0x6

    goto :goto_3

    :cond_6
    const/16 p1, 0xe

    .line 455
    :goto_3
    new-array p2, v1, [Ljava/lang/Object;

    .line 453
    invoke-virtual {p5, p1, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->addVerificationWarning(I[Ljava/lang/Object;)V

    return-void

    .line 466
    :cond_7
    :goto_4
    invoke-virtual {p5}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getSigningCertificate()Ljava/security/cert/X509Certificate;

    move-result-object p1

    if-nez p1, :cond_9

    if-eqz v0, :cond_8

    const/4 p1, 0x7

    goto :goto_5

    :cond_8
    const/16 p1, 0xf

    .line 469
    :goto_5
    new-array p2, v1, [Ljava/lang/Object;

    .line 467
    invoke-virtual {p5, p1, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->addVerificationWarning(I[Ljava/lang/Object;)V

    :cond_9
    return-void
.end method

.method private verifySourceStamp(Lasg_com/android/apksig/util/DataSource;Ljava/lang/String;)Lasg_com/android/apksig/SourceStampVerifier$Result;
    .locals 13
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

    .line 165
    new-instance v0, Lasg_com/android/apksig/SourceStampVerifier$Result;

    invoke-direct {v0}, Lasg_com/android/apksig/SourceStampVerifier$Result;-><init>()V

    const/16 v1, 0x1c

    const/4 v2, 0x1

    const/4 v3, 0x0

    .line 167
    :try_start_0
    invoke-static {p1}, Lasg_com/android/apksig/apk/ApkUtilsLite;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/zip/ZipSections;

    move-result-object v5

    .line 170
    invoke-static {p1, v5}, Lasg_com/android/apksig/internal/zip/ZipUtils;->parseZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;)Ljava/util/List;

    move-result-object v4

    .line 172
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_1

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 173
    const-string v9, "stamp-cert-sha256"

    invoke-virtual {v7}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_8
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_0 .. :try_end_0} :catch_4

    if-eqz v9, :cond_0

    goto :goto_0

    :cond_1
    move-object v7, v8

    :goto_0
    const/16 v6, 0x18

    if-nez v7, :cond_2

    const p2, 0x6dff800d

    .line 185
    :try_start_1
    invoke-static {p1, v5, p2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;I)Lasg_com/android/apksig/internal/apk/SignatureInfo;
    :try_end_1
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_1 .. :try_end_1} :catch_8
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_1 .. :try_end_1} :catch_5

    goto :goto_1

    :catch_0
    const/16 v6, 0x19

    .line 193
    :goto_1
    :try_start_2
    new-array p1, v3, [Ljava/lang/Object;

    .line 191
    invoke-virtual {v0, v6, p1}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationError(I[Ljava/lang/Object;)V

    return-object v0

    .line 203
    :cond_2
    invoke-virtual {v5}, Lasg_com/android/apksig/zip/ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v9

    .line 200
    invoke-static {p1, v7, v9, v10}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object v7

    const/4 v9, 0x2

    if-eqz p2, :cond_3

    .line 205
    invoke-static {v7}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->toHex([B)Ljava/lang/String;

    move-result-object v10

    .line 207
    invoke-virtual {p2, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_3

    .line 208
    new-array p1, v9, [Ljava/lang/Object;

    aput-object v10, p1, v3

    aput-object p2, p1, v2

    const/16 p2, 0x17

    invoke-virtual {v0, p2, p1}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationError(I[Ljava/lang/Object;)V

    return-object v0

    .line 215
    :cond_3
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 217
    iget v10, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I
    :try_end_2
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_2 .. :try_end_2} :catch_8
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_2 .. :try_end_2} :catch_4

    const/16 v11, 0x21

    if-lt v10, v11, :cond_4

    const v10, 0x1b93ad61

    .line 220
    :try_start_3
    invoke-static {p1, v5, v10}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;I)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v10
    :try_end_3
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_3 .. :try_end_3} :catch_8
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_3 .. :try_end_3} :catch_5

    goto :goto_2

    :catch_1
    nop

    move-object v10, v8

    :goto_2
    if-eqz v10, :cond_4

    .line 226
    :try_start_4
    new-instance v11, Ljava/util/EnumMap;

    const-class v12, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-direct {v11, v12}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 228
    iget-object v10, v10, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    const/16 v12, 0x1f

    invoke-virtual {p0, v10, v12, v11, v0}, Lasg_com/android/apksig/SourceStampVerifier;->parseSigners(Ljava/nio/ByteBuffer;ILjava/util/Map;Lasg_com/android/apksig/SourceStampVerifier$Result;)V

    .line 231
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    .line 230
    invoke-interface {p2, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    :cond_4
    iget v10, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I
    :try_end_4
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_4 .. :try_end_4} :catch_8
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_4 .. :try_end_4} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_4 .. :try_end_4} :catch_4

    if-lt v10, v1, :cond_5

    const v10, -0xfac9740

    .line 241
    :try_start_5
    invoke-static {p1, v5, v10}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;I)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v10
    :try_end_5
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_5 .. :try_end_5} :catch_8
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_5 .. :try_end_5} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_3

    :catch_2
    nop

    move-object v10, v8

    :goto_3
    if-eqz v10, :cond_5

    .line 247
    :try_start_6
    new-instance v11, Ljava/util/EnumMap;

    const-class v12, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-direct {v11, v12}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 249
    iget-object v10, v10, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    const/4 v12, 0x3

    invoke-virtual {p0, v10, v12, v11, v0}, Lasg_com/android/apksig/SourceStampVerifier;->parseSigners(Ljava/nio/ByteBuffer;ILjava/util/Map;Lasg_com/android/apksig/SourceStampVerifier$Result;)V

    .line 252
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    .line 251
    invoke-interface {p2, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    :cond_5
    iget v10, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    if-lt v10, v6, :cond_7

    iget v10, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    if-lt v10, v1, :cond_6

    .line 257
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v10
    :try_end_6
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_6 .. :try_end_6} :catch_8
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_6 .. :try_end_6} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_6 .. :try_end_6} :catch_4

    if-eqz v10, :cond_7

    :cond_6
    const v10, 0x7109871a

    .line 260
    :try_start_7
    invoke-static {p1, v5, v10}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;I)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v8
    :try_end_7
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_7 .. :try_end_7} :catch_8
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_7 .. :try_end_7} :catch_5

    goto :goto_4

    :catch_3
    nop

    :goto_4
    if-eqz v8, :cond_7

    .line 266
    :try_start_8
    new-instance v10, Ljava/util/EnumMap;

    const-class v11, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-direct {v10, v11}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 268
    iget-object v8, v8, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    invoke-virtual {p0, v8, v9, v10, v0}, Lasg_com/android/apksig/SourceStampVerifier;->parseSigners(Ljava/nio/ByteBuffer;ILjava/util/Map;Lasg_com/android/apksig/SourceStampVerifier$Result;)V

    .line 271
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    .line 270
    invoke-interface {p2, v8, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    :cond_7
    iget v8, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    if-lt v8, v6, :cond_8

    .line 276
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_9

    .line 278
    :cond_8
    invoke-static {v4, p1, v5, v0}, Lasg_com/android/apksig/SourceStampVerifier;->getApkContentDigestFromV1SigningScheme(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;Lasg_com/android/apksig/SourceStampVerifier$Result;)Ljava/util/Map;

    move-result-object v4

    .line 279
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {p2, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    :cond_9
    iget v8, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    iget v9, p0, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    move-object v4, p1

    move-object v6, v7

    move-object v7, p2

    .line 284
    invoke-static/range {v4 .. v9}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampVerifier;->verify(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;[BLjava/util/Map;II)Lasg_com/android/apksig/internal/apk/ApkSigResult;

    move-result-object p1

    .line 291
    invoke-static {v0, p1}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$000(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/internal/apk/ApkSigResult;)V
    :try_end_8
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_8 .. :try_end_8} :catch_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_7
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_8 .. :try_end_8} :catch_5
    .catch Lasg_com/android/apksig/internal/apk/SignatureNotFoundException; {:try_start_8 .. :try_end_8} :catch_4

    return-object v0

    :catch_4
    const/16 p1, 0x1e

    .line 298
    new-array p2, v3, [Ljava/lang/Object;

    invoke-virtual {v0, p1, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationError(I[Ljava/lang/Object;)V

    goto :goto_6

    :catch_5
    move-exception p1

    .line 296
    new-array p2, v2, [Ljava/lang/Object;

    aput-object p1, p2, v3

    const/16 p1, 0x1d

    invoke-virtual {v0, p1, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationError(I[Ljava/lang/Object;)V

    goto :goto_6

    :catch_6
    move-exception p1

    goto :goto_5

    :catch_7
    move-exception p1

    goto :goto_5

    :catch_8
    move-exception p1

    .line 294
    :goto_5
    new-array p2, v2, [Ljava/lang/Object;

    aput-object p1, p2, v3

    invoke-virtual {v0, v1, p2}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationError(I[Ljava/lang/Object;)V

    :goto_6
    return-object v0
.end method


# virtual methods
.method public parseSigners(Ljava/nio/ByteBuffer;ILjava/util/Map;Lasg_com/android/apksig/SourceStampVerifier$Result;)V
    .locals 16
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkSignatureSchemeBlock",
            "apkSigSchemeVersion",
            "apkContentDigests",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "I",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;",
            "Lasg_com/android/apksig/SourceStampVerifier$Result;",
            ")V"
        }
    .end annotation

    move-object/from16 v7, p0

    move/from16 v8, p2

    move-object/from16 v9, p4

    const/4 v0, 0x1

    const/4 v10, 0x0

    const/4 v11, 0x2

    if-ne v8, v11, :cond_0

    const/4 v12, 0x1

    goto :goto_0

    :cond_0
    const/4 v12, 0x0

    .line 321
    :goto_0
    :try_start_0
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v0
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_3

    .line 327
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v1

    if-nez v1, :cond_2

    if-eqz v12, :cond_1

    goto :goto_1

    :cond_1
    const/16 v11, 0xa

    .line 329
    :goto_1
    new-array v0, v10, [Ljava/lang/Object;

    .line 328
    invoke-virtual {v9, v11, v0}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationWarning(I[Ljava/lang/Object;)V

    return-void

    .line 335
    :cond_2
    :try_start_1
    const-string v1, "X.509"

    invoke-static {v1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    move-result-object v13
    :try_end_1
    .catch Ljava/security/cert/CertificateException; {:try_start_1 .. :try_end_1} :catch_2

    .line 339
    :goto_2
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v1

    if-eqz v1, :cond_f

    .line 340
    new-instance v14, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;

    invoke-direct {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;-><init>()V

    const/16 v15, 0x1f

    const/4 v6, 0x3

    .line 342
    :try_start_2
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v2
    :try_end_2
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object/from16 v1, p0

    move/from16 v3, p2

    move-object v4, v13

    move-object/from16 v5, p3

    const/4 v10, 0x3

    move-object v6, v14

    .line 343
    :try_start_3
    invoke-direct/range {v1 .. v6}, Lasg_com/android/apksig/SourceStampVerifier;->parseSigner(Ljava/nio/ByteBuffer;ILjava/security/cert/CertificateFactory;Ljava/util/Map;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V
    :try_end_3
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/nio/BufferUnderflowException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eq v8, v11, :cond_5

    if-eq v8, v10, :cond_4

    if-eq v8, v15, :cond_3

    goto :goto_3

    .line 369
    :cond_3
    invoke-virtual {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMaxSdkVersion()I

    move-result v1

    iget v2, v7, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    if-lt v1, v2, :cond_6

    .line 370
    invoke-virtual {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMinSdkVersion()I

    move-result v1

    iget v2, v7, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    if-gt v1, v2, :cond_6

    .line 371
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$300(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    goto :goto_3

    .line 364
    :cond_4
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$200(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    goto :goto_3

    .line 361
    :cond_5
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$100(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    :cond_6
    :goto_3
    const/4 v10, 0x0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_6

    :catchall_1
    move-exception v0

    const/4 v10, 0x3

    goto :goto_6

    :catch_0
    const/4 v10, 0x3

    :catch_1
    nop

    if-eqz v12, :cond_7

    const/4 v0, 0x0

    const/4 v6, 0x3

    goto :goto_4

    :cond_7
    const/16 v6, 0xb

    const/4 v0, 0x0

    .line 352
    :goto_4
    :try_start_4
    new-array v0, v0, [Ljava/lang/Object;

    .line 350
    invoke-virtual {v14, v6, v0}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->addVerificationWarning(I[Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eq v8, v11, :cond_a

    if-eq v8, v10, :cond_9

    if-eq v8, v15, :cond_8

    goto :goto_5

    .line 369
    :cond_8
    invoke-virtual {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMaxSdkVersion()I

    move-result v0

    iget v1, v7, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    if-lt v0, v1, :cond_b

    .line 370
    invoke-virtual {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMinSdkVersion()I

    move-result v0

    iget v1, v7, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    if-gt v0, v1, :cond_b

    .line 371
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$300(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    goto :goto_5

    .line 364
    :cond_9
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$200(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    goto :goto_5

    .line 361
    :cond_a
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$100(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    :cond_b
    :goto_5
    return-void

    :goto_6
    if-eq v8, v11, :cond_d

    if-eq v8, v10, :cond_c

    if-ne v8, v15, :cond_e

    .line 369
    invoke-virtual {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMaxSdkVersion()I

    move-result v1

    iget v2, v7, Lasg_com/android/apksig/SourceStampVerifier;->mMinSdkVersion:I

    if-lt v1, v2, :cond_e

    .line 370
    invoke-virtual {v14}, Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;->getMinSdkVersion()I

    move-result v1

    iget v2, v7, Lasg_com/android/apksig/SourceStampVerifier;->mMaxSdkVersion:I

    if-gt v1, v2, :cond_e

    .line 371
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$300(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    goto :goto_7

    .line 364
    :cond_c
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$200(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    goto :goto_7

    .line 361
    :cond_d
    invoke-static {v9, v14}, Lasg_com/android/apksig/SourceStampVerifier$Result;->access$100(Lasg_com/android/apksig/SourceStampVerifier$Result;Lasg_com/android/apksig/SourceStampVerifier$Result$SignerInfo;)V

    .line 375
    :cond_e
    :goto_7
    throw v0

    :cond_f
    return-void

    :catch_2
    move-exception v0

    .line 337
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Failed to obtain X.509 CertificateFactory"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :catch_3
    if-eqz v12, :cond_10

    goto :goto_8

    :cond_10
    const/16 v0, 0x9

    :goto_8
    const/4 v1, 0x0

    .line 324
    new-array v1, v1, [Ljava/lang/Object;

    .line 323
    invoke-virtual {v9, v0, v1}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationWarning(I[Ljava/lang/Object;)V

    return-void
.end method

.method public verifySourceStamp()Lasg_com/android/apksig/SourceStampVerifier$Result;
    .locals 1

    const/4 v0, 0x0

    .line 113
    invoke-virtual {p0, v0}, Lasg_com/android/apksig/SourceStampVerifier;->verifySourceStamp(Ljava/lang/String;)Lasg_com/android/apksig/SourceStampVerifier$Result;

    move-result-object v0

    return-object v0
.end method

.method public verifySourceStamp(Ljava/lang/String;)Lasg_com/android/apksig/SourceStampVerifier$Result;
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

    .line 132
    :try_start_0
    iget-object v1, p0, Lasg_com/android/apksig/SourceStampVerifier;->mApkDataSource:Lasg_com/android/apksig/util/DataSource;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 134
    :cond_0
    iget-object v1, p0, Lasg_com/android/apksig/SourceStampVerifier;->mApkFile:Ljava/io/File;

    if-eqz v1, :cond_2

    .line 135
    new-instance v1, Ljava/io/RandomAccessFile;

    iget-object v2, p0, Lasg_com/android/apksig/SourceStampVerifier;->mApkFile:Ljava/io/File;

    const-string v3, "r"

    invoke-direct {v1, v2, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 137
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

    .line 141
    :goto_0
    :try_start_2
    invoke-direct {p0, v1, p1}, Lasg_com/android/apksig/SourceStampVerifier;->verifySourceStamp(Lasg_com/android/apksig/util/DataSource;Ljava/lang/String;)Lasg_com/android/apksig/SourceStampVerifier$Result;

    move-result-object p1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v0, :cond_1

    .line 149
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

    .line 139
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

    .line 143
    :goto_1
    :try_start_5
    new-instance v1, Lasg_com/android/apksig/SourceStampVerifier$Result;

    invoke-direct {v1}, Lasg_com/android/apksig/SourceStampVerifier$Result;-><init>()V

    const/4 v2, 0x1

    .line 144
    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/16 p1, 0x1d

    invoke-virtual {v1, p1, v2}, Lasg_com/android/apksig/SourceStampVerifier$Result;->addVerificationError(I[Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-eqz v0, :cond_3

    .line 149
    :try_start_6
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    :catch_3
    :cond_3
    return-object v1

    :goto_2
    if-eqz v0, :cond_4

    :try_start_7
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 153
    :catch_4
    :cond_4
    throw p1
.end method
