.class public Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;
.super Ljava/lang/Object;
.source "V3SchemeSigner.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;,
        Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock;
    }
.end annotation


# static fields
.field public static final APK_SIGNATURE_SCHEME_V3_BLOCK_ID:I = -0xfac9740

.field public static final PROOF_OF_ROTATION_ATTR_ID:I = 0x3ba06f8c


# instance fields
.field private final mBeforeCentralDir:Lasg_com/android/apksig/util/DataSource;

.field private final mBlockId:I

.field private final mCentralDir:Lasg_com/android/apksig/util/DataSource;

.field private final mEocd:Lasg_com/android/apksig/util/DataSource;

.field private final mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

.field private final mOptionalV31MinSdkVersion:Ljava/util/OptionalInt;

.field private final mRotationTargetsDevRelease:Z

.field private final mSignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;Lasg_com/android/apksig/util/RunnablesExecutor;ILjava/util/OptionalInt;Z)V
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
            0x0
        }
        names = {
            "beforeCentralDir",
            "centralDir",
            "eocd",
            "signerConfigs",
            "executor",
            "blockId",
            "optionalV31MinSdkVersion",
            "rotationTargetsDevRelease"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;",
            "Lasg_com/android/apksig/util/RunnablesExecutor;",
            "I",
            "Ljava/util/OptionalInt;",
            "Z)V"
        }
    .end annotation

    .line 83
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 84
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mBeforeCentralDir:Lasg_com/android/apksig/util/DataSource;

    .line 85
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mCentralDir:Lasg_com/android/apksig/util/DataSource;

    .line 86
    iput-object p3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mEocd:Lasg_com/android/apksig/util/DataSource;

    .line 87
    iput-object p4, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mSignerConfigs:Ljava/util/List;

    .line 88
    iput-object p5, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    .line 89
    iput p6, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mBlockId:I

    .line 90
    iput-object p7, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mOptionalV31MinSdkVersion:Ljava/util/OptionalInt;

    .line 91
    iput-boolean p8, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mRotationTargetsDevRelease:Z

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;Lasg_com/android/apksig/util/RunnablesExecutor;ILjava/util/OptionalInt;ZLasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$1;)V
    .locals 0

    .line 62
    invoke-direct/range {p0 .. p8}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;Lasg_com/android/apksig/util/RunnablesExecutor;ILjava/util/OptionalInt;Z)V

    return-void
.end method

.method private encodeSignedData(Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;)[B
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signedData"
        }
    .end annotation

    .line 345
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->digests:Ljava/util/List;

    .line 347
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(Ljava/util/List;)[B

    move-result-object v0

    .line 346
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v0

    .line 349
    iget-object v1, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->certificates:Ljava/util/List;

    .line 351
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedElements(Ljava/util/List;)[B

    move-result-object v1

    .line 350
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v1

    .line 352
    iget-object v2, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->additionalAttributes:[B

    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v2

    .line 367
    array-length v3, v0

    array-length v4, v1

    add-int/2addr v3, v4

    add-int/lit8 v3, v3, 0x8

    array-length v4, v2

    add-int/2addr v3, v4

    .line 369
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 370
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 371
    invoke-virtual {v3, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 372
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 373
    iget v0, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->minSdkVersion:I

    invoke-virtual {v3, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 374
    iget p1, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->maxSdkVersion:I

    invoke-virtual {v3, p1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 375
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 377
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p1

    return-object p1
.end method

.method private encodeSigner(Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;)[B
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signer"
        }
    .end annotation

    .line 316
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->signedData:[B

    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v0

    .line 317
    iget-object v1, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->signatures:Ljava/util/List;

    .line 319
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(Ljava/util/List;)[B

    move-result-object v1

    .line 318
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v1

    .line 321
    iget-object v2, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->publicKey:[B

    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v2

    .line 331
    array-length v3, v0

    add-int/lit8 v3, v3, 0x8

    array-length v4, v1

    add-int/2addr v3, v4

    array-length v4, v2

    add-int/2addr v3, v4

    .line 333
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 334
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 335
    invoke-virtual {v3, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 336
    iget v0, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->minSdkVersion:I

    invoke-virtual {v3, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 337
    iget p1, p1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->maxSdkVersion:I

    invoke-virtual {v3, p1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 338
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 339
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 341
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p1

    return-object p1
.end method

.method private generateAdditionalAttributes(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;)[B
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerConfig"
        }
    .end annotation

    .line 381
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 382
    iget-object v1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v1, :cond_0

    .line 383
    iget-object v1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateV3SignerAttribute(Lasg_com/android/apksig/SigningCertificateLineage;)[B

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 385
    :cond_0
    iget-boolean v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mRotationTargetsDevRelease:Z

    if-nez v1, :cond_1

    iget-boolean p1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signerTargetsDevRelease:Z

    if-eqz p1, :cond_2

    :cond_1
    iget p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mBlockId:I

    const v1, 0x1b93ad61

    if-ne p1, v1, :cond_2

    .line 387
    invoke-static {}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateV31RotationTargetsDevReleaseAttribute()[B

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 389
    :cond_2
    iget-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mOptionalV31MinSdkVersion:Ljava/util/OptionalInt;

    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mBlockId:I

    const v1, -0xfac9740

    if-ne p1, v1, :cond_3

    .line 391
    iget-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mOptionalV31MinSdkVersion:Ljava/util/OptionalInt;

    .line 392
    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;)I

    move-result p1

    .line 391
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateV3RotationMinSdkVersionStrippingProtectionAttribute(I)[B

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 394
    :cond_3
    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object p1

    new-instance v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$$ExternalSyntheticLambda3;

    invoke-direct {v1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$$ExternalSyntheticLambda3;-><init>()V

    invoke-static {p1, v1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;

    move-result-object p1

    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/IntStream;)I

    move-result p1

    .line 395
    new-array v1, p1, [B

    const/4 v2, 0x0

    if-nez p1, :cond_4

    .line 397
    new-array p1, v2, [B

    return-object p1

    .line 400
    :cond_4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    .line 401
    array-length v4, v3

    invoke-static {v3, v2, v1, v0, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 402
    array-length v3, v3

    add-int/2addr v0, v3

    goto :goto_0

    :cond_5
    return-object v1
.end method

.method public static generateApkSignatureSchemeV3Block(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;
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
            "beforeCentralDir",
            "centralDir",
            "eocd",
            "signerConfigs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/RunnablesExecutor;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;)",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 166
    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    invoke-direct {v0, p1, p2, p3, p4}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;)V

    .line 167
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    move-result-object p0

    const p1, -0xfac9740

    .line 168
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    move-result-object p0

    .line 169
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;

    move-result-object p0

    .line 170
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateApkSignatureSchemeV3BlockAndDigests()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;

    move-result-object p0

    return-object p0
.end method

.method private generateApkSignatureSchemeV3Block(Ljava/util/Map;)Lasg_com/android/apksig/internal/util/Pair;
    .locals 8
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
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;)",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "[B",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 242
    const-string v0, " failed"

    const-string v1, "Signer #"

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 244
    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/4 v7, 0x1

    if-eqz v6, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    add-int/2addr v5, v7

    .line 248
    :try_start_0
    invoke-direct {p0, v6, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateSignerBlock(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/Map;)[B

    move-result-object v6
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/SignatureException; {:try_start_0 .. :try_end_0} :catch_0

    .line 254
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catch_0
    move-exception p1

    .line 252
    new-instance v2, Ljava/security/SignatureException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, p1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :catch_1
    move-exception p1

    .line 250
    new-instance v2, Ljava/security/InvalidKeyException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, p1}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 260
    :cond_0
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedElements(Ljava/util/List;)[B

    move-result-object p1

    new-array v0, v7, [[B

    aput-object p1, v0, v4

    .line 258
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedElements([[B)[B

    move-result-object p1

    iget v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mBlockId:I

    .line 262
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 257
    invoke-static {p1, v0}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method private generateSignerBlock(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/Map;)[B
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "signerConfig",
            "contentDigests"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;)[B"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 268
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    .line 271
    iget-object v0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v0

    .line 273
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodePublicKey(Ljava/security/PublicKey;)[B

    move-result-object v0

    .line 275
    new-instance v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;-><init>(Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$1;)V

    .line 277
    :try_start_0
    iget-object v3, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeCertificates(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    iput-object v3, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->certificates:Ljava/util/List;
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 282
    new-instance v3, Ljava/util/ArrayList;

    iget-object v4, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    .line 283
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 284
    iget-object v4, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 286
    invoke-virtual {v5}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v6

    .line 287
    invoke-interface {p2, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [B

    if-eqz v7, :cond_0

    .line 295
    invoke-virtual {v5}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getId()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v7}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 289
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " content digest for "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " not computed"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 297
    :cond_1
    iput-object v3, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->digests:Ljava/util/List;

    .line 298
    iget p2, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    iput p2, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->minSdkVersion:I

    .line 299
    iget p2, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->maxSdkVersion:I

    iput p2, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->maxSdkVersion:I

    .line 300
    invoke-direct {p0, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateAdditionalAttributes(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;)[B

    move-result-object p2

    iput-object p2, v1, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;->additionalAttributes:[B

    .line 302
    new-instance p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;

    invoke-direct {p2, v2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;-><init>(Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$1;)V

    .line 304
    invoke-direct {p0, v1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->encodeSignedData(Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$SignedData;)[B

    move-result-object v1

    iput-object v1, p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->signedData:[B

    .line 306
    iget v1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    iput v1, p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->minSdkVersion:I

    .line 307
    iget v1, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->maxSdkVersion:I

    iput v1, p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->maxSdkVersion:I

    .line 308
    iput-object v0, p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->publicKey:[B

    .line 309
    iget-object v0, p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->signedData:[B

    .line 310
    invoke-static {p1, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateSignaturesOverData(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;[B)Ljava/util/List;

    move-result-object p1

    iput-object p1, p2, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;->signatures:Ljava/util/List;

    .line 312
    invoke-direct {p0, p2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->encodeSigner(Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$V3SignatureSchemeBlock$Signer;)[B

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    .line 279
    new-instance p2, Ljava/security/SignatureException;

    const-string v0, "Failed to encode certificates"

    invoke-direct {p2, v0, p1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 269
    :cond_2
    new-instance p1, Ljava/security/SignatureException;

    const-string p2, "No certificates configured for signer"

    invoke-direct {p1, p2}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private static generateV31RotationTargetsDevReleaseAttribute()[B
    .locals 2

    const/16 v0, 0x8

    .line 210
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 211
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const/4 v1, 0x4

    .line 212
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    const v1, -0x3d594c46

    .line 213
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 214
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    return-object v0
.end method

.method private static generateV3RotationMinSdkVersionStrippingProtectionAttribute(I)[B
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rotationMinSdkVersion"
        }
    .end annotation

    const/16 v0, 0xc

    .line 196
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 197
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const/16 v1, 0x8

    .line 198
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    const v1, 0x559f8b02

    .line 199
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 200
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 201
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p0

    return-object p0
.end method

.method public static generateV3SignerAttribute(Lasg_com/android/apksig/SigningCertificateLineage;)[B
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signingCertificateLineage"
        }
    .end annotation

    .line 179
    invoke-virtual {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->encodeSigningCertificateLineage()[B

    move-result-object p0

    .line 180
    array-length v0, p0

    add-int/lit8 v0, v0, 0x8

    .line 181
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 182
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 183
    array-length v1, p0

    add-int/lit8 v1, v1, 0x4

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    const v1, 0x3ba06f8c

    .line 184
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 185
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 186
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p0

    return-object p0
.end method

.method public static getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "signingKey",
            "minSdkVersion",
            "verityEnabled",
            "deterministicDsaSigning"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/PublicKey;",
            "IZZ)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 106
    invoke-interface {p0}, Ljava/security/PublicKey;->getAlgorithm()Ljava/lang/String;

    move-result-object p1

    .line 107
    const-string v0, "RSA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 113
    check-cast p0, Ljava/security/interfaces/RSAKey;

    invoke-interface {p0}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    move-result-object p0

    invoke-virtual {p0}, Ljava/math/BigInteger;->bitLength()I

    move-result p0

    const/16 p1, 0xc00

    if-gt p0, p1, :cond_1

    .line 116
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 117
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eqz p2, :cond_0

    .line 119
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    return-object p0

    .line 125
    :cond_1
    sget-object p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 127
    :cond_2
    const-string v0, "DSA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 129
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p3, :cond_3

    .line 132
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->DETDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    goto :goto_0

    .line 133
    :cond_3
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 130
    :goto_0
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eqz p2, :cond_4

    .line 135
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    return-object p0

    .line 138
    :cond_5
    const-string p3, "EC"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_8

    .line 140
    check-cast p0, Ljava/security/interfaces/ECKey;

    invoke-interface {p0}, Ljava/security/interfaces/ECKey;->getParams()Ljava/security/spec/ECParameterSpec;

    move-result-object p0

    invoke-virtual {p0}, Ljava/security/spec/ECParameterSpec;->getOrder()Ljava/math/BigInteger;

    move-result-object p0

    invoke-virtual {p0}, Ljava/math/BigInteger;->bitLength()I

    move-result p0

    const/16 p1, 0x100

    if-gt p0, p1, :cond_7

    .line 143
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 144
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eqz p2, :cond_6

    .line 146
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    return-object p0

    .line 152
    :cond_7
    sget-object p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->ECDSA_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 155
    :cond_8
    new-instance p0, Ljava/security/InvalidKeyException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Unsupported key algorithm: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static synthetic lambda$generateAdditionalAttributes$0([B)I
    .locals 0

    .line 394
    array-length p0, p0

    return p0
.end method


# virtual methods
.method public generateApkSignatureSchemeV3BlockAndDigests()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 230
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mBeforeCentralDir:Lasg_com/android/apksig/util/DataSource;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mCentralDir:Lasg_com/android/apksig/util/DataSource;

    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mEocd:Lasg_com/android/apksig/util/DataSource;

    iget-object v4, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->mSignerConfigs:Ljava/util/List;

    .line 231
    invoke-static {v0, v1, v2, v3, v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->computeContentDigests(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v0

    .line 233
    new-instance v1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;

    .line 234
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    invoke-direct {p0, v2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateApkSignatureSchemeV3Block(Ljava/util/Map;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v2

    invoke-virtual {v0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-direct {v1, v2, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;-><init>(Lasg_com/android/apksig/internal/util/Pair;Ljava/util/Map;)V

    return-object v1
.end method
