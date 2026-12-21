.class public Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;
.super Ljava/lang/Object;
.source "AlgorithmIdentifier.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public algorithm:Ljava/lang/String;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x0
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OBJECT_IDENTIFIER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public parameters:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        optional = true
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "algorithmOid",
            "parameters"
        }
    .end annotation

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    iput-object p1, p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;->algorithm:Ljava/lang/String;

    .line 58
    iput-object p2, p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;->parameters:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    return-void
.end method

.method public static getJcaDigestAlgorithm(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "oid"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 167
    sget-object v0, Lasg_com/android/apksig/internal/oid/OidConstants;->OID_TO_JCA_DIGEST_ALG:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    .line 169
    :cond_0
    new-instance v0, Ljava/security/SignatureException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported digest algorithm: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static getJcaSignatureAlgorithm(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "digestAlgorithmOid",
            "signatureAlgorithmOid"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 136
    sget-object v0, Lasg_com/android/apksig/internal/oid/OidConstants;->OID_TO_JCA_SIGNATURE_ALG:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    .line 144
    :cond_0
    const-string v0, "1.2.840.113549.1.1.1"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 145
    const-string p1, "RSA"

    goto :goto_0

    .line 146
    :cond_1
    const-string v0, "1.2.840.10040.4.1"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 147
    const-string p1, "DSA"

    goto :goto_0

    .line 148
    :cond_2
    const-string v0, "1.2.840.10045.2.1"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 149
    const-string p1, "ECDSA"

    .line 156
    :goto_0
    invoke-static {p0}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;->getJcaDigestAlgorithm(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 159
    const-string v0, "SHA-"

    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 160
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SHA"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x4

    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 162
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "with"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 151
    :cond_4
    new-instance v0, Ljava/security/SignatureException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported JCA Signature algorithm . Digest algorithm: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ", signature algorithm: "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static getSignerInfoDigestAlgorithmOid(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;)Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "digestAlgorithm"
        }
    .end annotation

    .line 67
    sget-object v0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier$1;->$SwitchMap$asg_com$android$apksig$internal$apk$v1$DigestAlgorithm:[I

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    .line 71
    new-instance p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;

    const-string v0, "2.16.840.1.101.3.4.2.1"

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->ASN1_DER_NULL:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    invoke-direct {p0, v0, v1}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V

    return-object p0

    .line 73
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported digest algorithm: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 69
    :cond_1
    new-instance p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;

    const-string v0, "1.3.14.3.2.26"

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->ASN1_DER_NULL:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    invoke-direct {p0, v0, v1}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V

    return-object p0
.end method

.method public static getSignerInfoSignatureAlgorithm(Ljava/security/PublicKey;Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;Z)Lasg_com/android/apksig/internal/util/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "publicKey",
            "digestAlgorithm",
            "deterministicDsaSigning"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/PublicKey;",
            "Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;",
            "Z)",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 83
    invoke-interface {p0}, Ljava/security/PublicKey;->getAlgorithm()Ljava/lang/String;

    move-result-object p0

    .line 85
    sget-object v0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier$1;->$SwitchMap$asg_com$android$apksig$internal$apk$v1$DigestAlgorithm:[I

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const-string v1, "Unexpected digest algorithm: "

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v0, v3, :cond_1

    if-ne v0, v2, :cond_0

    .line 91
    const-string v0, "SHA256"

    goto :goto_0

    .line 93
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 88
    :cond_1
    const-string v0, "SHA1"

    .line 96
    :goto_0
    const-string v4, "RSA"

    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const-string v5, "1.2.840.113549.1.1.1"

    if-nez v4, :cond_8

    invoke-virtual {v5, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    goto/16 :goto_3

    .line 100
    :cond_2
    const-string v4, "DSA"

    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_6

    .line 102
    sget-object p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier$1;->$SwitchMap$asg_com$android$apksig$internal$apk$v1$DigestAlgorithm:[I

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;->ordinal()I

    move-result v4

    aget p0, p0, v4

    if-eq p0, v3, :cond_4

    if-ne p0, v2, :cond_3

    .line 113
    new-instance p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;

    const-string p1, "2.16.840.1.101.3.4.3.2"

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->ASN1_DER_NULL:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    invoke-direct {p0, p1, v1}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V

    goto :goto_1

    .line 117
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 104
    :cond_4
    new-instance p0, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;

    const-string p1, "1.2.840.10040.4.1"

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->ASN1_DER_NULL:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    invoke-direct {p0, p1, v1}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V

    :goto_1
    if-eqz p2, :cond_5

    .line 121
    const-string p1, "withDetDSA"

    goto :goto_2

    :cond_5
    const-string p1, "withDSA"

    :goto_2
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 122
    invoke-static {p1, p0}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    return-object p0

    .line 123
    :cond_6
    const-string p1, "EC"

    invoke-virtual {p1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_7

    .line 124
    const-string p0, "withECDSA"

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;

    const-string p2, "1.2.840.10045.2.1"

    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->ASN1_DER_NULL:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    invoke-direct {p1, p2, v0}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V

    invoke-static {p0, p1}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    return-object p0

    .line 128
    :cond_7
    new-instance p1, Ljava/security/InvalidKeyException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Unsupported key algorithm: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 97
    :cond_8
    :goto_3
    const-string p0, "withRSA"

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;

    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->ASN1_DER_NULL:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    invoke-direct {p1, v5, p2}, Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;-><init>(Ljava/lang/String;Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;)V

    invoke-static {p0, p1}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    return-object p0
.end method
