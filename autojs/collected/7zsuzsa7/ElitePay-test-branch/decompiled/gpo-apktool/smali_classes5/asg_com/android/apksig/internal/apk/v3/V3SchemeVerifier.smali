.class public Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;
.super Ljava/lang/Object;
.source "V3SchemeVerifier.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    }
.end annotation


# instance fields
.field private final mApk:Lasg_com/android/apksig/util/DataSource;

.field private mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

.field private final mBlockId:I

.field private final mContentDigestsToVerify:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            ">;"
        }
    .end annotation
.end field

.field private final mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

.field private final mFullVerification:Z

.field private final mMaxSdkVersion:I

.field private final mMinSdkVersion:I

.field private final mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

.field private final mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

.field private final mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;


# direct methods
.method private constructor <init>(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;IIILjava/util/OptionalInt;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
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
            "executor",
            "apk",
            "zipSections",
            "contentDigestsToVerify",
            "result",
            "minSdkVersion",
            "maxSdkVersion",
            "blockId",
            "optionalRotationMinSdkVersion",
            "fullVerification"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/RunnablesExecutor;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/apk/ApkUtils$ZipSections;",
            "Ljava/util/Set<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            ">;",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;",
            "III",
            "Ljava/util/OptionalInt;",
            "Z)V"
        }
    .end annotation

    .line 96
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 97
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    .line 98
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApk:Lasg_com/android/apksig/util/DataSource;

    .line 99
    iput-object p3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    .line 100
    iput-object p4, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mContentDigestsToVerify:Ljava/util/Set;

    .line 101
    iput-object p5, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    .line 102
    iput p6, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mMinSdkVersion:I

    .line 103
    iput p7, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mMaxSdkVersion:I

    .line 104
    iput p8, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mBlockId:I

    .line 105
    iput-object p9, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    .line 106
    iput-boolean p10, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mFullVerification:Z

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;IIILjava/util/OptionalInt;ZLasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$1;)V
    .locals 0

    .line 72
    invoke-direct/range {p0 .. p10}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;-><init>(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;IIILjava/util/OptionalInt;Z)V

    return-void
.end method

.method static synthetic access$102(Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;
    .locals 0

    .line 72
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    return-object p1
.end method

.method static synthetic lambda$signerTargetsDevRelease$0(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute;)I
    .locals 0

    .line 620
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute;->getId()I

    move-result p0

    return p0
.end method

.method static synthetic lambda$signerTargetsDevRelease$1(I)Z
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

.method private parseSigner(Ljava/nio/ByteBuffer;Ljava/security/cert/CertificateFactory;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)V
    .locals 16
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerBlock",
            "certFactory",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    .line 347
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 348
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v3

    new-array v3, v3, [B

    .line 349
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 350
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 351
    iput-object v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signedData:[B

    .line 353
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v3

    .line 354
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v4

    .line 355
    iput v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->minSdkVersion:I

    .line 356
    iput v4, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->maxSdkVersion:I

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-ltz v3, :cond_0

    if-le v3, v4, :cond_1

    .line 358
    :cond_0
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_INVALID_SDK_VERSIONS:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 359
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    new-array v11, v5, [Ljava/lang/Object;

    aput-object v9, v11, v7

    aput-object v10, v11, v6

    .line 358
    invoke-virtual {v2, v8, v11}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 361
    :cond_1
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v8

    .line 362
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->readLengthPrefixedByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object v9

    .line 366
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10, v6}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v11, 0x0

    .line 367
    :goto_0
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v12

    if-eqz v12, :cond_3

    add-int/2addr v11, v6

    .line 370
    :try_start_0
    invoke-static {v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v12

    .line 371
    invoke-virtual {v12}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v13

    .line 372
    invoke-static {v12}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->readLengthPrefixedByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object v12

    .line 373
    iget-object v14, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signatures:Ljava/util/List;

    new-instance v15, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$Signature;

    invoke-direct {v15, v13, v12}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$Signature;-><init>(I[B)V

    invoke-interface {v14, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 376
    invoke-static {v13}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v14

    if-nez v14, :cond_2

    .line 378
    sget-object v12, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_UNKNOWN_SIG_ALGORITHM:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    new-array v14, v6, [Ljava/lang/Object;

    aput-object v13, v14, v7

    invoke-virtual {v2, v12, v14}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_0

    .line 383
    :cond_2
    new-instance v13, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SupportedSignature;

    invoke-direct {v13, v14, v12}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SupportedSignature;-><init>(Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;[B)V

    invoke-interface {v10, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 386
    :catch_0
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_SIGNATURE:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v4, v6, [Ljava/lang/Object;

    aput-object v3, v4, v7

    invoke-virtual {v2, v0, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 390
    :cond_3
    iget-object v8, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signatures:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_4

    .line 391
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_NO_SIGNATURES:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 398
    :cond_4
    :try_start_1
    iget v8, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->minSdkVersion:I

    iget v11, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->maxSdkVersion:I

    .line 399
    invoke-static {v10, v8, v11}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getSignaturesToVerify(Ljava/util/List;II)Ljava/util/List;

    move-result-object v8
    :try_end_1
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$NoSupportedSignaturesException; {:try_start_1 .. :try_end_1} :catch_c

    .line 405
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_7

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SupportedSignature;

    .line 406
    iget-object v11, v10, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SupportedSignature;->algorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 408
    invoke-virtual {v11}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getJcaSignatureAlgorithmAndParams()Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v12

    invoke-virtual {v12}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    .line 410
    invoke-virtual {v11}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getJcaSignatureAlgorithmAndParams()Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v13

    invoke-virtual {v13}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/security/spec/AlgorithmParameterSpec;

    .line 411
    invoke-virtual {v11}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getJcaKeyAlgorithm()Ljava/lang/String;

    move-result-object v14

    .line 415
    :try_start_2
    invoke-static {v14}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v14

    new-instance v15, Ljava/security/spec/X509EncodedKeySpec;

    invoke-direct {v15, v9}, Ljava/security/spec/X509EncodedKeySpec;-><init>([B)V

    invoke-virtual {v14, v15}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    move-result-object v14
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 422
    :try_start_3
    invoke-static {v12}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    move-result-object v12

    .line 423
    invoke-virtual {v12, v14}, Ljava/security/Signature;->initVerify(Ljava/security/PublicKey;)V

    if-eqz v13, :cond_5

    .line 425
    invoke-virtual {v12, v13}, Ljava/security/Signature;->setParameter(Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 427
    :cond_5
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 428
    invoke-virtual {v12, v0}, Ljava/security/Signature;->update(Ljava/nio/ByteBuffer;)V

    .line 429
    iget-object v10, v10, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SupportedSignature;->signature:[B

    .line 430
    invoke-virtual {v12, v10}, Ljava/security/Signature;->verify([B)Z

    move-result v12

    if-nez v12, :cond_6

    .line 431
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_DID_NOT_VERIFY:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v6, [Ljava/lang/Object;

    aput-object v11, v3, v7

    invoke-virtual {v2, v0, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 434
    :cond_6
    iget-object v12, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->verifiedSignatures:Ljava/util/Map;

    invoke-interface {v12, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 435
    iget-object v10, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mContentDigestsToVerify:Ljava/util/Set;

    invoke-virtual {v11}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v12

    invoke-interface {v10, v12}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/security/InvalidKeyException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/security/SignatureException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_2

    :catch_2
    move-exception v0

    goto :goto_2

    :catch_3
    move-exception v0

    .line 438
    :goto_2
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_VERIFY_EXCEPTION:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v4, v5, [Ljava/lang/Object;

    aput-object v11, v4, v7

    aput-object v0, v4, v6

    invoke-virtual {v2, v3, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :catch_4
    move-exception v0

    .line 418
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_PUBLIC_KEY:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v4, v6, [Ljava/lang/Object;

    aput-object v0, v4, v7

    invoke-virtual {v2, v3, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 444
    :cond_7
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 445
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v8

    .line 446
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v10

    .line 448
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v11

    if-eq v11, v3, :cond_8

    .line 450
    sget-object v12, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_MIN_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 452
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 453
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    new-array v13, v5, [Ljava/lang/Object;

    aput-object v3, v13, v7

    aput-object v11, v13, v6

    .line 450
    invoke-virtual {v2, v12, v13}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 455
    :cond_8
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v3

    if-eq v3, v4, :cond_9

    .line 457
    sget-object v11, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_MAX_SDK_VERSION_MISMATCH_BETWEEN_SIGNER_AND_SIGNED_DATA_RECORD:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 459
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 460
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v12, v5, [Ljava/lang/Object;

    aput-object v4, v12, v7

    aput-object v3, v12, v6

    .line 457
    invoke-virtual {v2, v11, v12}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 462
    :cond_9
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v3

    const/4 v0, -0x1

    const/4 v4, -0x1

    .line 466
    :goto_3
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v0

    if-eqz v0, :cond_a

    add-int/lit8 v11, v4, 0x1

    .line 468
    invoke-static {v10}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->readLengthPrefixedByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object v0

    move-object/from16 v12, p2

    .line 471
    :try_start_4
    invoke-static {v0, v12}, Lasg_com/android/apksig/internal/util/X509CertificateUtils;->generateCertificate([BLjava/security/cert/CertificateFactory;)Ljava/security/cert/X509Certificate;

    move-result-object v4
    :try_end_4
    .catch Ljava/security/cert/CertificateException; {:try_start_4 .. :try_end_4} :catch_5

    .line 484
    new-instance v13, Lasg_com/android/apksig/internal/util/GuaranteedEncodedFormX509Certificate;

    invoke-direct {v13, v4, v0}, Lasg_com/android/apksig/internal/util/GuaranteedEncodedFormX509Certificate;-><init>(Ljava/security/cert/X509Certificate;[B)V

    .line 485
    iget-object v0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->certs:Ljava/util/List;

    invoke-interface {v0, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v4, v11

    goto :goto_3

    :catch_5
    move-exception v0

    move-object v3, v0

    .line 473
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_CERTIFICATE:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 475
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    add-int/2addr v4, v5

    .line 476
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v9, 0x3

    new-array v9, v9, [Ljava/lang/Object;

    aput-object v8, v9, v7

    aput-object v4, v9, v6

    aput-object v3, v9, v5

    .line 473
    invoke-virtual {v2, v0, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 488
    :cond_a
    iget-object v0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->certs:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 489
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_NO_CERTIFICATES:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 492
    :cond_b
    iget-object v0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->certs:Ljava/util/List;

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/security/cert/X509Certificate;

    .line 496
    :try_start_5
    invoke-virtual {v4}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v0

    .line 495
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodePublicKey(Ljava/security/PublicKey;)[B

    move-result-object v0
    :try_end_5
    .catch Ljava/security/InvalidKeyException; {:try_start_5 .. :try_end_5} :catch_6

    goto :goto_4

    :catch_6
    move-exception v0

    .line 498
    sget-object v10, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "Caught an exception encoding the public key: "

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 499
    invoke-virtual {v0}, Ljava/security/InvalidKeyException;->printStackTrace()V

    .line 500
    invoke-virtual {v4}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v0

    invoke-interface {v0}, Ljava/security/PublicKey;->getEncoded()[B

    move-result-object v0

    .line 502
    :goto_4
    invoke-static {v9, v0}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v4

    if-nez v4, :cond_c

    .line 503
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 505
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object v0

    .line 506
    invoke-static {v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object v4

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v0, v5, v7

    aput-object v4, v5, v6

    .line 503
    invoke-virtual {v2, v3, v5}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :cond_c
    const/4 v0, 0x0

    .line 512
    :goto_5
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v4

    if-eqz v4, :cond_d

    add-int/2addr v0, v6

    .line 515
    :try_start_6
    invoke-static {v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v4

    .line 516
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v9

    .line 517
    invoke-static {v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->readLengthPrefixedByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object v4

    .line 518
    iget-object v10, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    new-instance v11, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    invoke-direct {v11, v9, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;-><init>(I[B)V

    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_6 .. :try_end_6} :catch_7
    .catch Ljava/nio/BufferUnderflowException; {:try_start_6 .. :try_end_6} :catch_7

    goto :goto_5

    .line 522
    :catch_7
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_DIGEST:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-array v4, v6, [Ljava/lang/Object;

    aput-object v0, v4, v7

    invoke-virtual {v2, v3, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 527
    :cond_d
    new-instance v0, Ljava/util/ArrayList;

    iget-object v4, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signatures:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 528
    iget-object v4, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signatures:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$Signature;

    .line 529
    invoke-virtual {v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$Signature;->getAlgorithmId()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 531
    :cond_e
    new-instance v4, Ljava/util/ArrayList;

    iget-object v8, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {v4, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 532
    iget-object v8, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_7
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_f

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    .line 533
    invoke-virtual {v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getSignatureAlgorithmId()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v4, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_7

    .line 536
    :cond_f
    invoke-interface {v0, v4}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_10

    .line 537
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v0, v5, v7

    aput-object v4, v5, v6

    invoke-virtual {v2, v3, v5}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :cond_10
    const/4 v0, 0x0

    const/4 v4, 0x0

    .line 547
    :cond_11
    :goto_8
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v8

    if-eqz v8, :cond_17

    add-int/2addr v0, v6

    .line 551
    :try_start_7
    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v8

    .line 552
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v9

    .line 553
    invoke-static {v8}, Lasg_com/android/apksig/internal/util/ByteBufferUtils;->toByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object v8

    .line 554
    iget-object v10, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->additionalAttributes:Ljava/util/List;

    new-instance v11, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute;

    invoke-direct {v11, v9, v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute;-><init>(I[B)V

    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_7 .. :try_end_7} :catch_b
    .catch Ljava/nio/BufferUnderflowException; {:try_start_7 .. :try_end_7} :catch_b

    const v10, 0x3ba06f8c

    if-ne v9, v10, :cond_12

    .line 560
    :try_start_8
    invoke-static {v8}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromV3AttributeValue([B)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v8

    iput-object v8, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 562
    iget-object v8, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iget-object v9, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->certs:Ljava/util/List;

    .line 563
    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/security/cert/X509Certificate;

    invoke-virtual {v8, v9}, Lasg_com/android/apksig/SigningCertificateLineage;->getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v8

    .line 564
    iget-object v9, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-virtual {v9}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v9

    invoke-virtual {v8}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v8

    if-eq v9, v8, :cond_11

    .line 565
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_POR_CERT_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v9, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v8, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/SecurityException; {:try_start_8 .. :try_end_8} :catch_a
    .catch Ljava/lang/IllegalArgumentException; {:try_start_8 .. :try_end_8} :catch_9
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_8 .. :try_end_8} :catch_b
    .catch Ljava/nio/BufferUnderflowException; {:try_start_8 .. :try_end_8} :catch_b

    goto :goto_8

    .line 572
    :catch_8
    :try_start_9
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_LINEAGE:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v9, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v8, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_8

    .line 570
    :catch_9
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_POR_CERT_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v9, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v8, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_8

    .line 568
    :catch_a
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_POR_DID_NOT_VERIFY:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v9, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v8, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_8

    :cond_12
    const v10, 0x559f8b02

    if-ne v9, v10, :cond_15

    .line 578
    iget v4, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mMaxSdkVersion:I

    const/16 v9, 0x21

    if-lt v4, v9, :cond_14

    iget-boolean v4, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mFullVerification:Z

    if-eqz v4, :cond_14

    .line 580
    invoke-static {v8}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v4

    sget-object v8, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 581
    invoke-virtual {v4, v8}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v4

    .line 582
    iget-object v8, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    invoke-static {v8}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)Z

    move-result v8

    if-eqz v8, :cond_13

    .line 583
    iget-object v8, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    invoke-static {v8}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)I

    move-result v8

    if-eq v4, v8, :cond_14

    .line 585
    sget-object v9, Lasg_com/android/apksig/ApkVerifier$Issue;->V31_ROTATION_MIN_SDK_MISMATCH:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 586
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    new-array v10, v5, [Ljava/lang/Object;

    aput-object v4, v10, v7

    aput-object v8, v10, v6

    .line 585
    invoke-virtual {v2, v9, v10}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_9

    .line 589
    :cond_13
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V31_BLOCK_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v9, v6, [Ljava/lang/Object;

    aput-object v4, v9, v7

    invoke-virtual {v2, v8, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    :cond_14
    :goto_9
    const/4 v4, 0x1

    goto/16 :goto_8

    :cond_15
    const v8, -0x3d594c46

    if-ne v9, v8, :cond_16

    .line 596
    iget v8, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mBlockId:I

    const v9, 0x1b93ad61

    if-eq v8, v9, :cond_11

    .line 597
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V31_ROTATION_TARGETS_DEV_RELEASE_ATTR_ON_V3_SIGNER:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v9, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v8, v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto/16 :goto_8

    .line 600
    :cond_16
    sget-object v8, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    new-array v10, v6, [Ljava/lang/Object;

    aput-object v9, v10, v7

    invoke-virtual {v2, v8, v10}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    :try_end_9
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_9 .. :try_end_9} :catch_b
    .catch Ljava/nio/BufferUnderflowException; {:try_start_9 .. :try_end_9} :catch_b

    goto/16 :goto_8

    .line 603
    :catch_b
    sget-object v3, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 604
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-array v4, v6, [Ljava/lang/Object;

    aput-object v0, v4, v7

    .line 603
    invoke-virtual {v2, v3, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 608
    :cond_17
    iget-boolean v0, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mFullVerification:Z

    if-eqz v0, :cond_18

    iget-object v0, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)Z

    move-result v0

    if-eqz v0, :cond_18

    if-nez v4, :cond_18

    .line 609
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V31_ROTATION_MIN_SDK_ATTR_MISSING:Lasg_com/android/apksig/ApkVerifier$Issue;

    iget-object v3, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    .line 610
    invoke-static {v3}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v4, v6, [Ljava/lang/Object;

    aput-object v3, v4, v7

    .line 609
    invoke-virtual {v2, v0, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    :cond_18
    return-void

    .line 402
    :catch_c
    sget-object v0, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_NO_SUPPORTED_SIGNATURES:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v3, v7, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void
.end method

.method public static parseSigners(Ljava/nio/ByteBuffer;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkSignatureSchemeV3Block",
            "contentDigestsToVerify",
            "result"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "Ljava/util/Set<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            ">;",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 263
    :try_start_0
    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;-><init>(Ljava/nio/ByteBuffer;)V

    .line 264
    invoke-virtual {v0, p2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setResult(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object p0

    .line 265
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setContentDigestsToVerify(Ljava/util/Set;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object p0

    const/4 p1, 0x0

    .line 266
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setFullVerification(Z)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object p0

    .line 267
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;

    move-result-object p0

    .line 268
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->parseSigners()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    .line 271
    :goto_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "An exception was encountered when attempting to parse the signers from the provided APK Signature Scheme v3 block"

    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static signerTargetsDevRelease(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerInfo"
        }
    .end annotation

    .line 619
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->additionalAttributes:Ljava/util/List;

    invoke-static {p0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object p0

    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$$ExternalSyntheticLambda0;-><init>()V

    .line 620
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;

    move-result-object p0

    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$$ExternalSyntheticLambda1;

    invoke-direct {v0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$$ExternalSyntheticLambda1;-><init>()V

    .line 621
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/IntStream;Ljava/util/function/IntPredicate;)Z

    move-result p0

    return p0
.end method

.method public static verify(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;II)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "executor",
            "apk",
            "zipSections",
            "minSdkVersion",
            "maxSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;,
            Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException;
        }
    .end annotation

    .line 139
    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    invoke-direct {v0, p1, p2, p3, p4}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;II)V

    .line 140
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object p0

    const p1, -0xfac9740

    .line 141
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;

    move-result-object p0

    .line 142
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;

    move-result-object p0

    .line 143
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->verify()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public parseSigners()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;,
            Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 292
    :try_start_0
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    if-nez v1, :cond_0

    .line 293
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApk:Lasg_com/android/apksig/util/DataSource;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    iget v3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mBlockId:I

    iget-object v4, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    .line 294
    invoke-static {v1, v2, v3, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v1

    .line 295
    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    iput-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    .line 297
    :cond_0
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_2

    .line 302
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v2

    if-nez v2, :cond_1

    .line 303
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_NO_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 304
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object v0

    .line 309
    :cond_1
    :try_start_1
    const-string v2, "X.509"

    invoke-static {v2}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    move-result-object v2
    :try_end_1
    .catch Ljava/security/cert/CertificateException; {:try_start_1 .. :try_end_1} :catch_1

    const/4 v3, 0x0

    .line 314
    :goto_0
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v4

    if-eqz v4, :cond_2

    add-int/lit8 v4, v3, 0x1

    .line 317
    new-instance v5, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    invoke-direct {v5}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;-><init>()V

    .line 319
    iput v3, v5, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->index:I

    .line 320
    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    iget-object v3, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 322
    :try_start_2
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 323
    invoke-direct {p0, v3, v2, v5}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->parseSigner(Ljava/nio/ByteBuffer;Ljava/security/cert/CertificateFactory;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)V
    :try_end_2
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_2 .. :try_end_2} :catch_0

    move v3, v4

    goto :goto_0

    .line 325
    :catch_0
    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_SIGNER:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {v5, v1, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 326
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object v0

    .line 329
    :cond_2
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object v0

    :catch_1
    move-exception v0

    .line 311
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Failed to obtain X.509 CertificateFactory"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 299
    :catch_2
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    sget-object v2, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_SIG_MALFORMED_SIGNERS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 300
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object v0
.end method

.method public verify()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;,
            Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException;
        }
    .end annotation

    .line 157
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApk:Lasg_com/android/apksig/util/DataSource;

    if-eqz v0, :cond_c

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    if-eqz v1, :cond_c

    .line 162
    iget v2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mBlockId:I

    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    .line 163
    invoke-static {v0, v1, v2, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v0

    .line 164
    iget-object v1, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    iput-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    .line 166
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApk:Lasg_com/android/apksig/util/DataSource;

    const-wide/16 v2, 0x0

    iget-wide v4, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->apkSigningBlockOffset:J

    invoke-interface {v1, v2, v3, v4, v5}, Lasg_com/android/apksig/util/DataSource;->slice(JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object v7

    .line 167
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mApk:Lasg_com/android/apksig/util/DataSource;

    iget-wide v2, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->centralDirOffset:J

    iget-wide v4, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->eocdOffset:J

    iget-wide v8, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->centralDirOffset:J

    sub-long/2addr v4, v8

    .line 168
    invoke-interface {v1, v2, v3, v4, v5}, Lasg_com/android/apksig/util/DataSource;->slice(JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object v8

    .line 171
    iget-object v9, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->eocd:Ljava/nio/ByteBuffer;

    .line 173
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->parseSigners()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    .line 175
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 176
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object v0

    .line 178
    :cond_0
    iget-object v6, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    iget-object v10, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mContentDigestsToVerify:Ljava/util/Set;

    iget-object v11, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-static/range {v6 .. v11}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->verifyIntegrity(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/nio/ByteBuffer;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V

    .line 184
    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 185
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 186
    iget v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->maxSdkVersion:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/SortedMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 195
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    iget-object v2, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 197
    invoke-interface {v0}, Ljava/util/SortedMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 198
    iget v7, v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->minSdkVersion:I

    .line 199
    iget v8, v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->maxSdkVersion:I

    if-nez v3, :cond_2

    move v3, v7

    goto :goto_2

    :cond_2
    add-int/lit8 v9, v4, 0x1

    if-eq v7, v9, :cond_4

    if-ne v7, v4, :cond_3

    .line 207
    invoke-static {v6}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->signerTargetsDevRelease(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)Z

    move-result v7

    if-nez v7, :cond_4

    .line 208
    :cond_3
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    sget-object v5, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_INCONSISTENT_SDK_VERSIONS:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v6, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v5, v6}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    goto :goto_3

    .line 215
    :cond_4
    :goto_2
    iget-object v4, v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v4, :cond_6

    .line 216
    iget-object v4, v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-virtual {v4}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v4

    if-ge v4, v5, :cond_5

    .line 218
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_INCONSISTENT_LINEAGES:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v4, v5}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    move v4, v8

    goto :goto_3

    .line 222
    :cond_5
    iget-object v5, v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v5, v4

    :cond_6
    move v4, v8

    goto :goto_1

    .line 228
    :cond_7
    :goto_3
    iget v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mMinSdkVersion:I

    const/4 v5, 0x1

    if-gt v3, v0, :cond_9

    .line 229
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 230
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)I

    move-result v0

    sub-int/2addr v0, v5

    goto :goto_4

    :cond_8
    iget v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mMaxSdkVersion:I

    :goto_4
    if-ge v4, v0, :cond_a

    .line 231
    :cond_9
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    sget-object v6, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_MISSING_SDK_VERSIONS:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Object;

    aput-object v3, v7, v2

    aput-object v4, v7, v5

    invoke-virtual {v0, v6, v7}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 235
    :cond_a
    :try_start_0
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    .line 236
    invoke-static {v1}, Lasg_com/android/apksig/SigningCertificateLineage;->consolidateLineages(Ljava/util/List;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v1

    iput-object v1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    .line 238
    :catch_0
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    sget-object v1, Lasg_com/android/apksig/ApkVerifier$Issue;->V3_INCONSISTENT_LINEAGES:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 240
    :goto_5
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v0

    if-nez v0, :cond_b

    .line 241
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    iput-boolean v5, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    .line 243
    :cond_b
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object v0

    .line 158
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "A non-null apk and zip sections must be specified to verify an APK\'s v3 signatures"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
