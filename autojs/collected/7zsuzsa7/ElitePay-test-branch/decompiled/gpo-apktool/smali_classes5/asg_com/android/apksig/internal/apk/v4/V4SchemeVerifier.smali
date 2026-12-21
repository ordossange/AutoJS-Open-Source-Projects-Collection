.class public abstract Lasg_com/android/apksig/internal/apk/v4/V4SchemeVerifier;
.super Ljava/lang/Object;
.source "V4SchemeVerifier.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static parseAndVerifySignatureBlock(Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;[B)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x10
        }
        names = {
            "signingInfo",
            "signedData"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 141
    new-instance v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    invoke-direct {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;-><init>()V

    const/4 v1, 0x0

    .line 143
    iput v1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->index:I

    .line 145
    iget v2, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signatureAlgorithmId:I

    .line 146
    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signature:[B

    .line 147
    iget-object v4, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->signatures:Ljava/util/List;

    new-instance v5, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$Signature;

    invoke-direct {v5, v2, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$Signature;-><init>(I[B)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v4

    const/4 v5, 0x1

    if-nez v4, :cond_0

    .line 152
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_UNKNOWN_SIG_ALGORITHM:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-array v2, v5, [Ljava/lang/Object;

    aput-object p1, v2, v1

    invoke-virtual {v0, p0, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    .line 157
    :cond_0
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getJcaSignatureAlgorithmAndParams()Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v2

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 159
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getJcaSignatureAlgorithmAndParams()Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v6

    invoke-virtual {v6}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/security/spec/AlgorithmParameterSpec;

    .line 161
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getJcaKeyAlgorithm()Ljava/lang/String;

    move-result-object v7

    .line 163
    iget-object v8, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->publicKey:[B

    .line 166
    :try_start_0
    invoke-static {v7}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v7

    new-instance v9, Ljava/security/spec/X509EncodedKeySpec;

    invoke-direct {v9, v8}, Ljava/security/spec/X509EncodedKeySpec;-><init>([B)V

    invoke-virtual {v7, v9}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_5

    const/4 v9, 0x2

    .line 174
    :try_start_1
    invoke-static {v2}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    move-result-object v2

    .line 175
    invoke-virtual {v2, v7}, Ljava/security/Signature;->initVerify(Ljava/security/PublicKey;)V

    if-eqz v6, :cond_1

    .line 177
    invoke-virtual {v2, v6}, Ljava/security/Signature;->setParameter(Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 179
    :cond_1
    invoke-virtual {v2, p1}, Ljava/security/Signature;->update([B)V

    .line 180
    invoke-virtual {v2, v3}, Ljava/security/Signature;->verify([B)Z

    move-result p1

    if-nez p1, :cond_2

    .line 181
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_DID_NOT_VERIFY:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array p1, v5, [Ljava/lang/Object;

    aput-object v4, p1, v1

    invoke-virtual {v0, p0, p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    .line 184
    :cond_2
    iget-object p1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->verifiedSignatures:Ljava/util/Map;

    invoke-interface {p1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/security/InvalidKeyException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/security/SignatureException; {:try_start_1 .. :try_end_1} :catch_2

    .line 191
    iget-object p1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->certificate:[B

    if-nez p1, :cond_3

    .line 192
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_NO_CERTIFICATE:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array p1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, p0, p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    .line 202
    :cond_3
    :try_start_2
    new-instance p1, Lasg_com/android/apksig/internal/util/GuaranteedEncodedFormX509Certificate;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->certificate:[B

    .line 203
    invoke-static {v2}, Lasg_com/android/apksig/internal/util/X509CertificateUtils;->generateCertificate([B)Ljava/security/cert/X509Certificate;

    move-result-object v2

    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->certificate:[B

    invoke-direct {p1, v2, v3}, Lasg_com/android/apksig/internal/util/GuaranteedEncodedFormX509Certificate;-><init>(Ljava/security/cert/X509Certificate;[B)V
    :try_end_2
    .catch Ljava/security/cert/CertificateException; {:try_start_2 .. :try_end_2} :catch_1

    .line 209
    iget-object v2, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->certs:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 214
    :try_start_3
    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v2

    .line 213
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodePublicKey(Ljava/security/PublicKey;)[B

    move-result-object p1
    :try_end_3
    .catch Ljava/security/InvalidKeyException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    .line 216
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "Caught an exception encoding the public key: "

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 217
    invoke-virtual {v2}, Ljava/security/InvalidKeyException;->printStackTrace()V

    .line 218
    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object p1

    invoke-interface {p1}, Ljava/security/PublicKey;->getEncoded()[B

    move-result-object p1

    .line 220
    :goto_0
    invoke-static {v8, p1}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v2

    if-nez v2, :cond_4

    .line 221
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 223
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p1

    .line 224
    invoke-static {v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object v2

    new-array v3, v9, [Ljava/lang/Object;

    aput-object p1, v3, v1

    aput-object v2, v3, v5

    .line 221
    invoke-virtual {v0, p0, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    .line 229
    :cond_4
    new-instance p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;

    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->apkDigest:[B

    invoke-direct {p1, v1, p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo$ContentDigest;-><init>(I[B)V

    .line 232
    iget-object p0, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->contentDigests:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0

    :catch_1
    move-exception p0

    .line 206
    sget-object p1, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_MALFORMED_CERTIFICATE:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v5, [Ljava/lang/Object;

    aput-object p0, v2, v1

    invoke-virtual {v0, p1, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    :catch_2
    move-exception p0

    goto :goto_1

    :catch_3
    move-exception p0

    goto :goto_1

    :catch_4
    move-exception p0

    .line 187
    :goto_1
    sget-object p1, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_VERIFY_EXCEPTION:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v9, [Ljava/lang/Object;

    aput-object v4, v2, v1

    aput-object p0, v2, v5

    invoke-virtual {v0, p1, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    :catch_5
    move-exception p0

    .line 169
    sget-object p1, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_MALFORMED_PUBLIC_KEY:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array v2, v5, [Ljava/lang/Object;

    aput-object p0, v2, v1

    invoke-virtual {v0, p1, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0
.end method

.method public static verify(Lasg_com/android/apksig/util/DataSource;Ljava/io/File;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apk",
            "v4SignatureFile"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 72
    new-instance v0, Ljava/io/FileInputStream;

    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 73
    :try_start_0
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readFrom(Ljava/io/InputStream;)Lasg_com/android/apksig/internal/apk/v4/V4Signature;

    move-result-object p1

    .line 74
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/io/InputStream;)[B

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 77
    new-instance v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    const/4 v2, 0x4

    invoke-direct {v0, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez p1, :cond_0

    .line 81
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_NO_SIGNATURES:Lasg_com/android/apksig/ApkVerifier$Issue;

    new-array p1, v3, [Ljava/lang/Object;

    const-string v1, "Signature file does not contain a v4 signature."

    aput-object v1, p1, v2

    invoke-virtual {v0, p0, p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-object v0

    .line 86
    :cond_0
    iget v4, p1, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->version:I

    const/4 v5, 0x2

    if-eq v4, v5, :cond_1

    .line 87
    sget-object v4, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_VERSION_NOT_CURRENT:Lasg_com/android/apksig/ApkVerifier$Issue;

    iget v6, p1, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->version:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    .line 88
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-array v5, v5, [Ljava/lang/Object;

    aput-object v6, v5, v2

    aput-object v7, v5, v3

    .line 87
    invoke-virtual {v0, v4, v5}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    .line 91
    :cond_1
    iget-object v4, p1, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->hashingInfo:[B

    invoke-static {v4}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;->fromByteArray([B)Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;

    move-result-object v4

    .line 94
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->signingInfos:[B

    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;->fromByteArray([B)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;

    move-result-object p1

    .line 101
    iget-object v5, p1, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;->signingInfo:Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    .line 102
    invoke-interface {p0}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v6

    invoke-static {v6, v7, v4, v5}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->getSignedData(JLasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;)[B

    move-result-object v6

    .line 104
    invoke-static {v5, v6}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeVerifier;->parseAndVerifySignatureBlock(Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;[B)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    move-result-object v5

    .line 105
    iget-object v6, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v6

    if-eqz v6, :cond_2

    return-object v0

    .line 112
    :cond_2
    iget-object p1, p1, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfos;->signingInfoBlocks:[Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;

    array-length v6, p1

    :goto_0
    if-ge v2, v6, :cond_4

    aget-object v7, p1, v2

    .line 113
    iget-object v7, v7, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;->signingInfo:[B

    invoke-static {v7}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->fromByteArray([B)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    move-result-object v7

    .line 115
    invoke-interface {p0}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v8

    invoke-static {v8, v9, v4, v7}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->getSignedData(JLasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;)[B

    move-result-object v8

    .line 117
    iget-object v9, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-static {v7, v8}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeVerifier;->parseAndVerifySignatureBlock(Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;[B)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    move-result-object v7

    invoke-interface {v9, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 118
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result v7

    if-eqz v7, :cond_3

    return-object v0

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 124
    :cond_4
    iget-object p1, v4, Lasg_com/android/apksig/internal/apk/v4/V4Signature$HashingInfo;->rawRootHash:[B

    invoke-static {p0, v5, p1, v1}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeVerifier;->verifyRootHashAndTree(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;[B[B)V

    .line 125
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->containsErrors()Z

    move-result p0

    if-nez p0, :cond_5

    .line 126
    iput-boolean v3, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->verified:Z

    :cond_5
    return-object v0

    :catchall_0
    move-exception p0

    .line 72
    :try_start_1
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw p0
.end method

.method private static verifyRootHashAndTree(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;[B[B)V
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkContent",
            "signerInfo",
            "expectedDigest",
            "expectedTree"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 241
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->computeChunkVerityTreeAndDigest(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;

    move-result-object p0

    .line 243
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;->contentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 244
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;->rootHash:[B

    .line 245
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$VerityTreeAndDigest;->tree:[B

    .line 247
    invoke-static {p2, v1}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v2

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x3

    if-nez v2, :cond_0

    .line 248
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_APK_ROOT_DID_NOT_VERIFY:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 251
    invoke-static {p2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p2

    .line 252
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p3

    new-array v1, v6, [Ljava/lang/Object;

    aput-object v0, v1, v5

    aput-object p2, v1, v4

    aput-object p3, v1, v3

    .line 248
    invoke-virtual {p1, p0, v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    :cond_0
    if-eqz p3, :cond_1

    .line 256
    invoke-static {p3, p0}, Ljava/util/Arrays;->equals([B[B)Z

    move-result p0

    if-nez p0, :cond_1

    .line 257
    sget-object p0, Lasg_com/android/apksig/ApkVerifier$Issue;->V4_SIG_APK_TREE_DID_NOT_VERIFY:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 260
    invoke-static {p2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p2

    .line 261
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->toHex([B)Ljava/lang/String;

    move-result-object p3

    new-array v1, v6, [Ljava/lang/Object;

    aput-object v0, v1, v5

    aput-object p2, v1, v4

    aput-object p3, v1, v3

    .line 257
    invoke-virtual {p1, p0, v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    return-void

    .line 265
    :cond_1
    iget-object p0, p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->verifiedContentDigests:Ljava/util/Map;

    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
