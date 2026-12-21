.class public abstract Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;
.super Ljava/lang/Object;
.source "V4SchemeSigner.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 74
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static convertToV4HashingInfo(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;)Lasg_com/android/apksig/internal/util/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "algorithm"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            ")",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Byte;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 431
    sget-object v0, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$1;->$SwitchMap$asg_com$android$apksig$internal$apk$ContentDigestAlgorithm:[I

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x2

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    .line 433
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/16 v0, 0xc

    .line 434
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    .line 433
    invoke-static {p0, v0}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    return-object p0

    .line 436
    :cond_0
    new-instance p0, Ljava/security/NoSuchAlgorithmException;

    const-string v0, "Invalid hash algorithm, only SHA2-256 over 4 KB chunks supported."

    invoke-direct {p0, v0}, Ljava/security/NoSuchAlgorithmException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static digestAlgorithmSortingOrder(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "contentDigestAlgorithm"
        }
    .end annotation

    .line 403
    sget-object v0, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$1;->$SwitchMap$asg_com$android$apksig$internal$apk$ContentDigestAlgorithm:[I

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    return v1

    :cond_1
    return v0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method private static generateSignature(Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;Ljava/util/Map;[BJ)Lasg_com/android/apksig/internal/apk/v4/V4Signature;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerConfig",
            "hashingInfo",
            "apkDigests",
            "additionalData",
            "fileSize"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;",
            "Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;[BJ)",
            "Lasg_com/android/apksig/internal/apk/v4/V4Signature;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/security/cert/CertificateEncodingException;
        }
    .end annotation

    const/4 v0, 0x3

    .line 220
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x2

    if-eqz v1, :cond_0

    .line 221
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    goto :goto_0

    .line 222
    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    :goto_0
    move-object v5, v0

    .line 223
    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;->v4Config:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-object v4, p1

    move-object v6, p3

    move-wide v7, p4

    invoke-static/range {v3 .. v8}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->generateSigningInfo(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;[B[BJ)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    move-result-object v0

    .line 227
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;->v41Config:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    if-eqz v1, :cond_2

    const/16 v1, 0x1f

    .line 228
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {p2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 232
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    move-object v5, p2

    check-cast v5, [B

    .line 233
    new-instance p2, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;

    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;->v41Config:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-object v4, p1

    move-object v6, p3

    move-wide v7, p4

    .line 235
    invoke-static/range {v3 .. v8}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->generateSigningInfo(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;[B[BJ)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    move-result-object p0

    .line 236
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->toByteArray()[B

    move-result-object p0

    const p3, 0x1b93ad61

    invoke-direct {p2, p3, p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;-><init>(I[B)V

    .line 237
    new-instance p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;

    const/4 p3, 0x1

    new-array p3, p3, [Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;

    const/4 p4, 0x0

    aput-object p2, p3, p4

    invoke-direct {p0, v0, p3}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;-><init>(Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;[Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;)V

    goto :goto_1

    .line 229
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "V4.1 cannot be signed without a V3.1 content digest"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 239
    :cond_2
    new-instance p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;

    invoke-direct {p0, v0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;-><init>(Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;)V

    .line 242
    :goto_1
    new-instance p2, Lasg_com/android/apksig/internal/apk/v4/V4Signature;

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;->toByteArray()[B

    move-result-object p1

    .line 243
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;->toByteArray()[B

    move-result-object p0

    invoke-direct {p2, v2, p1, p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;-><init>(I[B[B)V

    return-object p2
.end method

.method private static generateSigningInfo(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;[B[BJ)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerConfig",
            "hashingInfo",
            "apkDigest",
            "additionalData",
            "fileSize"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/security/cert/CertificateEncodingException;
        }
    .end annotation

    move-object v0, p0

    .line 180
    iget-object v1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    .line 183
    iget-object v1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    .line 188
    iget-object v1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    const/4 v3, 0x0

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/security/cert/X509Certificate;

    invoke-virtual {v1}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v1

    .line 190
    iget-object v4, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-static {v4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeCertificates(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    .line 191
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [B

    .line 193
    new-instance v12, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    .line 194
    invoke-interface {v1}, Ljava/security/PublicKey;->getEncoded()[B

    move-result-object v9

    const/4 v10, -0x1

    const/4 v11, 0x0

    move-object v5, v12

    move-object v6, p2

    move-object v7, v4

    move-object/from16 v8, p3

    invoke-direct/range {v5 .. v11}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;-><init>([B[B[B[BI[B)V

    move-object v5, p1

    move-wide/from16 v6, p4

    .line 196
    invoke-static {v6, v7, p1, v12}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->getSignedData(JLasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;)[B

    move-result-object v5

    .line 201
    invoke-static {p0, v5}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateSignaturesOverData(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;[B)Ljava/util/List;

    move-result-object v0

    .line 202
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    if-ne v5, v2, :cond_0

    .line 206
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/util/Pair;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v10

    .line 207
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/util/Pair;

    invoke-virtual {v0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, [B

    .line 209
    new-instance v0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    .line 210
    invoke-interface {v1}, Ljava/security/PublicKey;->getEncoded()[B

    move-result-object v9

    move-object v5, v0

    move-object v6, p2

    move-object v7, v4

    move-object/from16 v8, p3

    invoke-direct/range {v5 .. v11}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;-><init>([B[B[B[BI[B)V

    return-object v0

    .line 203
    :cond_0
    new-instance v0, Ljava/security/SignatureException;

    const-string v1, "Should only be one signature generated"

    invoke-direct {v0, v1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 184
    :cond_1
    new-instance v0, Ljava/security/cert/CertificateEncodingException;

    const-string v1, "Should only have one certificate"

    invoke-direct {v0, v1}, Ljava/security/cert/CertificateEncodingException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 181
    :cond_2
    new-instance v0, Ljava/security/SignatureException;

    const-string v1, "No certificates configured for signer"

    invoke-direct {v0, v1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static generateV4Signature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;)Lasg_com/android/apksig/internal/util/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apkContent",
            "signerConfig"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/DataSource;",
            "Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;",
            ")",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Lasg_com/android/apksig/internal/apk/v4/V4Signature;",
            "[B>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 141
    invoke-interface {p0}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v4

    .line 145
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->getApkDigests(Lasg_com/android/apksig/util/DataSource;)Ljava/util/Map;

    move-result-object v2

    .line 149
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->computeChunkVerityTreeAndDigest(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;

    move-result-object p0

    .line 151
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;->contentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 153
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;->rootHash:[B

    .line 154
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;->tree:[B

    .line 156
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->convertToV4HashingInfo(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v0

    .line 158
    new-instance v3, Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;

    .line 159
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {v0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Byte;

    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B

    move-result v0

    const/4 v7, 0x0

    invoke-direct {v3, v6, v0, v7, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;-><init>(IB[B[B)V

    const/4 v6, 0x0

    move-object v0, p1

    move-object v1, v3

    move-object v3, v6

    .line 165
    :try_start_0
    invoke-static/range {v0 .. v5}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->generateSignature(Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;Ljava/util/Map;[BJ)Lasg_com/android/apksig/internal/apk/v4/V4Signature;

    move-result-object p1
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/security/SignatureException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 171
    invoke-static {p1, p0}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_0

    :catch_2
    move-exception p0

    .line 168
    :goto_0
    new-instance p1, Ljava/security/InvalidKeyException;

    const-string v0, "Signer failed"

    invoke-direct {p1, v0, p0}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static generateV4Signature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkContent",
            "signerConfig",
            "outputFile"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 121
    invoke-static {p0, p1}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->generateV4Signature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    .line 122
    :try_start_0
    new-instance p1, Ljava/io/FileOutputStream;

    invoke-direct {p1, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    :try_start_1
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/v4/V4Signature;

    invoke-virtual {v0, p1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeTo(Ljava/io/OutputStream;)V

    .line 124
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [B

    invoke-static {p1, p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/io/OutputStream;[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    :try_start_2
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    :catchall_0
    move-exception p0

    .line 122
    :try_start_3
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    :try_start_4
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p0

    .line 126
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 127
    throw p0
.end method

.method private static getApkDigests(Lasg_com/android/apksig/util/DataSource;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apk"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/util/DataSource;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 258
    :try_start_0
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_3

    .line 263
    new-instance v1, Ljava/util/HashMap;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    const/16 v2, 0x1f

    .line 265
    :try_start_1
    invoke-static {p0, v0, v2}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->getBestV3Digest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;I)[B

    move-result-object v3

    .line 266
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/security/SignatureException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    const/4 v2, 0x3

    const/4 v3, 0x0

    .line 274
    :try_start_2
    invoke-static {p0, v0, v2}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->getBestV3Digest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;I)[B

    move-result-object v4

    .line 275
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/security/SignatureException; {:try_start_2 .. :try_end_2} :catch_1

    move-object v2, v3

    goto :goto_0

    :catch_1
    move-exception v2

    .line 282
    :goto_0
    :try_start_3
    invoke-static {p0, v0}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->getBestV2Digest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)[B

    move-result-object p0

    const/4 v0, 0x2

    .line 283
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/security/SignatureException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_1

    :catch_2
    move-exception p0

    move-object v3, p0

    .line 288
    :goto_1
    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result p0

    if-lez p0, :cond_0

    return-object v1

    .line 292
    :cond_0
    new-instance p0, Ljava/io/IOException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Failed to obtain v2/v3 digest, v3 exception: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", v2 exception: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_3
    move-exception p0

    .line 260
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Malformed APK: not a ZIP archive"

    invoke-direct {v0, v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static getBestV2Digest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)[B
    .locals 9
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
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 340
    new-instance v1, Ljava/util/HashSet;

    const/4 v7, 0x1

    invoke-direct {v1, v7}, Ljava/util/HashSet;-><init>(I)V

    .line 341
    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3, v7}, Ljava/util/HashSet;-><init>(I)V

    .line 342
    new-instance v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    const/4 v0, 0x2

    invoke-direct {v8, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    const v0, 0x7109871a

    .line 346
    :try_start_0
    invoke-static {p0, p1, v0, v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object p0

    .line 348
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    .line 352
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v2

    const v4, 0x7fffffff

    const v5, 0x7fffffff

    move-object v6, v8

    .line 349
    invoke-static/range {v0 .. v6}, Lasg_com/android/apksig/internal/apk/v2/V2SchemeVerifier;->parseSigners(Ljava/nio/ByteBuffer;Ljava/util/Set;Ljava/util/Map;Ljava/util/Set;IILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 361
    iget-object p0, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    if-ne p0, v7, :cond_1

    .line 365
    iget-object p0, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    const/4 p1, 0x0

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 366
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->containsErrors()Z

    move-result p1

    if-nez p1, :cond_0

    .line 370
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    .line 372
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->pickBestDigest(Ljava/util/List;)[B

    move-result-object p0

    return-object p0

    .line 367
    :cond_0
    new-instance p1, Ljava/security/SignatureException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Parsing failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->getErrors()Ljava/util/List;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 362
    :cond_1
    new-instance p0, Ljava/security/SignatureException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Should only have one signer, errors: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->getErrors()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_0
    move-exception p0

    .line 358
    new-instance p1, Ljava/security/SignatureException;

    const-string v0, "Failed to extract and parse v2 block"

    invoke-direct {p1, v0, p0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method private static getBestV3Digest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;I)[B
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections",
            "v3SchemeVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 299
    new-instance v0, Ljava/util/HashSet;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 300
    new-instance v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-direct {v2, p2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    const/4 v3, 0x3

    if-eq p2, v3, :cond_1

    const/16 v3, 0x1f

    if-ne p2, v3, :cond_0

    const p2, 0x1b93ad61

    goto :goto_0

    .line 311
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Invalid V3 scheme provided: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    const p2, -0xfac9740

    .line 316
    :goto_0
    :try_start_0
    invoke-static {p0, p1, p2, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object p0

    .line 317
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    .line 318
    invoke-static {p0, v0, v2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->parseSigners(Ljava/nio/ByteBuffer;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 324
    iget-object p0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    if-ne p0, v1, :cond_3

    .line 328
    iget-object p0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    const/4 p1, 0x0

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 329
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->containsErrors()Z

    move-result p2

    if-nez p2, :cond_2

    .line 333
    iget-object p0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    .line 334
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    .line 335
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->pickBestDigest(Ljava/util/List;)[B

    move-result-object p0

    return-object p0

    .line 330
    :cond_2
    new-instance p1, Ljava/security/SignatureException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Parsing failed: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->getErrors()Ljava/util/List;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 325
    :cond_3
    new-instance p0, Ljava/security/SignatureException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Should only have one signer, errors: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->getErrors()Ljava/util/List;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_0
    move-exception p0

    .line 321
    new-instance p1, Ljava/security/SignatureException;

    const-string p2, "Failed to extract and parse v3 block"

    invoke-direct {p1, p2, p0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;
    .locals 0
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
            "apkSigningBlockPaddingSupported",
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

    .line 101
    invoke-static {p0, p1, p2, p3}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;

    move-result-object p0

    .line 105
    invoke-interface {p0}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    .line 106
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 107
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object p2

    const/4 p3, 0x0

    invoke-static {p2, p3}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->isSupported(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Z)Z

    move-result p2

    if-nez p2, :cond_0

    .line 108
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method private static isSupported(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x0
        }
        names = {
            "contentDigestAlgorithm",
            "forV3Digest"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    .line 420
    :cond_0
    sget-object v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    if-eq p0, v1, :cond_2

    sget-object v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA512:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    if-eq p0, v1, :cond_2

    if-eqz p1, :cond_1

    sget-object p1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->VERITY_CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    if-ne p0, p1, :cond_1

    goto :goto_0

    :cond_1
    return v0

    :cond_2
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method private static pickBestDigest(Ljava/util/List;)[B
    .locals 5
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

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    if-eqz p0, :cond_4

    .line 376
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    .line 382
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, -0x1

    const/4 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    .line 384
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getSignatureAlgorithmId()I

    move-result v3

    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v3

    .line 386
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v3

    const/4 v4, 0x1

    .line 387
    invoke-static {v3, v4}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->isSupported(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Z)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 390
    :cond_1
    invoke-static {v3}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->digestAlgorithmSortingOrder(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;)I

    move-result v3

    if-ge v0, v3, :cond_0

    .line 393
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;->getValue()[B

    move-result-object v0

    move-object v1, v0

    move v0, v3

    goto :goto_0

    :cond_2
    if-eqz v1, :cond_3

    return-object v1

    .line 397
    :cond_3
    new-instance p0, Ljava/security/SignatureException;

    const-string v0, "Failed to find a supported digest in the source APK"

    invoke-direct {p0, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 377
    :cond_4
    new-instance p0, Ljava/security/SignatureException;

    const-string v0, "Should have at least one digest"

    invoke-direct {p0, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
