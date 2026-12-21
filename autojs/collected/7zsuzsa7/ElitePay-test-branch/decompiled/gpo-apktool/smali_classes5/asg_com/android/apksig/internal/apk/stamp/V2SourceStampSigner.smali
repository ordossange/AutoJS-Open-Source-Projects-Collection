.class public Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;
.super Ljava/lang/Object;
.source "V2SourceStampSigner.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;,
        Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;
    }
.end annotation


# static fields
.field public static final V2_SOURCE_STAMP_BLOCK_ID:I = 0x6dff800d


# instance fields
.field private final mSignatureSchemeDigestInfos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;"
        }
    .end annotation
.end field

.field private final mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

.field private final mSourceStampTimestampEnabled:Z


# direct methods
.method private constructor <init>(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "builder"
        }
    .end annotation

    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->access$000(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    .line 69
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->access$100(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSignatureSchemeDigestInfos:Ljava/util/Map;

    .line 70
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->access$200(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)Z

    move-result p1

    iput-boolean p1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampTimestampEnabled:Z

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$1;)V
    .locals 0

    .line 58
    invoke-direct {p0, p1}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;-><init>(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)V

    return-void
.end method

.method private static encodeStampAttributes(Ljava/util/Map;)[B
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "stampAttributes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;)[B"
        }
    .end annotation

    .line 196
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    .line 198
    array-length v2, v2

    add-int/lit8 v2, v2, 0x8

    add-int/2addr v1, v2

    goto :goto_0

    :cond_0
    add-int/lit8 v0, v1, 0x4

    .line 205
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 206
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 207
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 208
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 210
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    array-length v2, v2

    add-int/lit8 v2, v2, 0x4

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 211
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 212
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    goto :goto_1

    .line 214
    :cond_1
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p0

    return-object p0
.end method

.method public static generateSourceStampBlock(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/Map;)Lasg_com/android/apksig/internal/util/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "sourceStampSignerConfig",
            "signatureSchemeDigestInfos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;)",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "[B",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 77
    new-instance v0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;

    invoke-direct {v0, p0, p1}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/Map;)V

    .line 78
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->build()Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;

    move-result-object p0

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->generateSourceStampBlock()Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    return-object p0
.end method

.method private generateStampAttributes(Lasg_com/android/apksig/SigningCertificateLineage;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "lineage"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/SigningCertificateLineage;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation

    .line 218
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 220
    iget-boolean v1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampTimestampEnabled:Z

    if-eqz v1, :cond_1

    .line 222
    invoke-static {}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m()Ljava/time/Instant;

    move-result-object v1

    invoke-static {v1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/time/Instant;)J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_0

    const/16 v3, 0x8

    .line 224
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 225
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 226
    invoke-virtual {v3, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    const v1, -0x1bc3a6ba

    .line 227
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 228
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    .line 227
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 233
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Received an invalid value from Instant#getTimestamp: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    const v1, -0x629cfc09

    .line 239
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 240
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage;->encodeSigningCertificateLineage()[B

    move-result-object p1

    .line 239
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v0
.end method

.method private static getSignedDigestsFor(ILjava/util/Map;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "signatureSchemeVersion",
            "mSignatureSchemeDigestInfos",
            "mSourceStampSignerConfig",
            "signatureSchemeDigests"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/Integer;",
            "[B>;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 156
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 161
    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    .line 162
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 163
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 164
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->getId()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 166
    :cond_1
    new-instance p1, Lasg_com/android/apksig/internal/apk/stamp/V1SourceStampSigner$$ExternalSyntheticLambda1;

    invoke-direct {p1}, Lasg_com/android/apksig/internal/apk/stamp/V1SourceStampSigner$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/function/Function;)Ljava/util/Comparator;

    move-result-object p1

    invoke-static {v0, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 173
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(Ljava/util/List;)[B

    move-result-object p1

    .line 180
    invoke-static {p2, p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateSignaturesOverData(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;[B)Ljava/util/List;

    move-result-object p1

    .line 189
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    .line 190
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(Ljava/util/List;)[B

    move-result-object p1

    .line 188
    invoke-static {p0, p1}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    .line 187
    invoke-interface {p3, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public generateSourceStampBlock()Lasg_com/android/apksig/internal/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "[B",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 83
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 88
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 89
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSignatureSchemeDigestInfos:Ljava/util/Map;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    const/4 v3, 0x3

    invoke-static {v3, v1, v2, v0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->getSignedDigestsFor(ILjava/util/Map;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/List;)V

    .line 94
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSignatureSchemeDigestInfos:Ljava/util/Map;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    const/4 v4, 0x2

    invoke-static {v4, v1, v2, v0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->getSignedDigestsFor(ILjava/util/Map;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/List;)V

    .line 99
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSignatureSchemeDigestInfos:Ljava/util/Map;

    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    const/4 v5, 0x1

    invoke-static {v5, v1, v2, v0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->getSignedDigestsFor(ILjava/util/Map;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/List;)V

    .line 104
    new-instance v1, Lasg_com/android/apksig/internal/apk/stamp/V1SourceStampSigner$$ExternalSyntheticLambda1;

    invoke-direct {v1}, Lasg_com/android/apksig/internal/apk/stamp/V1SourceStampSigner$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {v1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/function/Function;)Ljava/util/Comparator;

    move-result-object v1

    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 106
    new-instance v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;-><init>(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$1;)V

    .line 109
    :try_start_0
    iget-object v2, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    iget-object v2, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    const/4 v6, 0x0

    .line 110
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v2}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v2

    iput-object v2, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->stampCertificate:[B
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    iput-object v0, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->signedDigests:Ljava/util/List;

    .line 118
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 119
    invoke-direct {p0, v0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->generateStampAttributes(Lasg_com/android/apksig/SigningCertificateLineage;)Ljava/util/Map;

    move-result-object v0

    .line 118
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->encodeStampAttributes(Ljava/util/Map;)[B

    move-result-object v0

    iput-object v0, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->stampAttributes:[B

    .line 120
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    iget-object v2, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->stampAttributes:[B

    .line 121
    invoke-static {v0, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateSignaturesOverData(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;[B)Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->signedStampAttributes:Ljava/util/List;

    .line 133
    iget-object v0, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->stampCertificate:[B

    iget-object v2, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->signedDigests:Ljava/util/List;

    .line 137
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(Ljava/util/List;)[B

    move-result-object v2

    iget-object v7, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->stampAttributes:[B

    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$SourceStampBlock;->signedStampAttributes:Ljava/util/List;

    .line 140
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(Ljava/util/List;)[B

    move-result-object v1

    const/4 v8, 0x4

    new-array v8, v8, [[B

    aput-object v0, v8, v6

    aput-object v2, v8, v5

    aput-object v7, v8, v4

    aput-object v1, v8, v3

    .line 134
    invoke-static {v8}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsSequenceOfLengthPrefixedElements([[B)[B

    move-result-object v0

    .line 146
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->encodeAsLengthPrefixedElement([B)[B

    move-result-object v0

    const v1, 0x6dff800d

    .line 147
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 146
    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v0

    return-object v0

    :catch_0
    move-exception v0

    .line 112
    new-instance v1, Ljava/security/SignatureException;

    const-string v2, "Retrieving the encoded form of the stamp certificate failed"

    invoke-direct {v1, v2, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 84
    :cond_0
    new-instance v0, Ljava/security/SignatureException;

    const-string v1, "No certificates configured for signer"

    invoke-direct {v0, v1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
