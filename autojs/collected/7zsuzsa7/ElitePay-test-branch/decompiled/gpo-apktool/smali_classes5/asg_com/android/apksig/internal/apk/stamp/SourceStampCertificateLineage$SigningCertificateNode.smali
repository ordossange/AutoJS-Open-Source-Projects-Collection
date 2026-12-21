.class public Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;
.super Ljava/lang/Object;
.source "SourceStampCertificateLineage.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SigningCertificateNode"
.end annotation


# instance fields
.field public flags:I

.field public final parentSigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public final signature:[B

.field public final signingCert:Ljava/security/cert/X509Certificate;


# direct methods
.method public constructor <init>(Ljava/security/cert/X509Certificate;Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;[BI)V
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
            "signingCert",
            "parentSigAlgorithm",
            "sigAlgorithm",
            "signature",
            "flags"
        }
    .end annotation

    .line 169
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 170
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    .line 171
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->parentSigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 172
    iput-object p3, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 173
    iput-object p4, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signature:[B

    .line 174
    iput p5, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->flags:I

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "o"
        }
    .end annotation

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    .line 180
    :cond_0
    instance-of v1, p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    .line 182
    :cond_1
    check-cast p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;

    .line 183
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    iget-object v3, p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v1, v3}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    .line 184
    :cond_2
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->parentSigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    iget-object v3, p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->parentSigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    if-eq v1, v3, :cond_3

    return v2

    .line 185
    :cond_3
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    iget-object v3, p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    if-eq v1, v3, :cond_4

    return v2

    .line 186
    :cond_4
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signature:[B

    iget-object v3, p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signature:[B

    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    .line 187
    :cond_5
    iget v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->flags:I

    iget p1, p1, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->flags:I

    if-eq v1, p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public hashCode()I
    .locals 4

    .line 197
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->hashCode()I

    move-result v0

    :goto_0
    const/16 v2, 0x1f

    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    .line 199
    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->parentSigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    if-nez v3, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    mul-int/lit8 v0, v0, 0x1f

    .line 200
    iget-object v3, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    .line 201
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->signature:[B

    invoke-static {v1}, Ljava/util/Arrays;->hashCode([B)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    .line 202
    iget v1, p0, Lasg_com/android/apksig/internal/apk/stamp/SourceStampCertificateLineage$SigningCertificateNode;->flags:I

    add-int/2addr v0, v1

    return v0
.end method
