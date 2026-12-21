.class public Lasg_com/android/apksig/SigningCertificateLineage;
.super Ljava/lang/Object;
.source "SigningCertificateLineage.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;,
        Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;,
        Lasg_com/android/apksig/SigningCertificateLineage$Builder;
    }
.end annotation


# static fields
.field private static final CURRENT_VERSION:I = 0x1

.field private static final FIRST_VERSION:I = 0x1

.field public static final MAGIC:I = 0x3eff39d1

.field private static final PAST_CERT_AUTH:I = 0x10

.field private static final PAST_CERT_INSTALLED_DATA:I = 0x1

.field private static final PAST_CERT_PERMISSION:I = 0x4

.field private static final PAST_CERT_ROLLBACK:I = 0x8

.field private static final PAST_CERT_SHARED_USER_ID:I = 0x2


# instance fields
.field private final mMinSdkVersion:I

.field private final mSigningLineage:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "minSdkVersion",
            "list"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;",
            ">;)V"
        }
    .end annotation

    .line 110
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 111
    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    .line 112
    iput-object p2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    return-void
.end method

.method static synthetic access$100()I
    .locals 1

    .line 72
    invoke-static {}, Lasg_com/android/apksig/SigningCertificateLineage;->calculateDefaultFlags()I

    move-result v0

    return v0
.end method

.method static synthetic access$600(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 0

    .line 72
    invoke-static {p0, p1, p2}, Lasg_com/android/apksig/SigningCertificateLineage;->createSigningLineage(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$700(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/cert/CertificateEncodingException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 72
    invoke-static {p0, p1, p2, p3, p4}, Lasg_com/android/apksig/SigningCertificateLineage;->createSigningLineage(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method private static calculateDefaultFlags()I
    .locals 1

    const/16 v0, 0x17

    return v0
.end method

.method private static calculateMinSdkVersion(Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "nodes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;",
            ">;)I"
        }
    .end annotation

    if-eqz p0, :cond_2

    .line 546
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/16 v0, 0x1c

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 547
    iget-object v2, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    if-eqz v2, :cond_0

    .line 548
    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getMinSdkVersion()I

    move-result v1

    if-le v1, v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_1
    return v0

    .line 543
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Can\'t calculate minimum SDK version of null nodes"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static checkLineagesCompatibility(Lasg_com/android/apksig/SigningCertificateLineage;Lasg_com/android/apksig/SigningCertificateLineage;)Z
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "oldLineage",
            "newLineage"
        }
    .end annotation

    if-nez p0, :cond_0

    .line 862
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    goto :goto_0

    .line 863
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->getCertificatesInLineage()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    :goto_0
    if-nez p1, :cond_1

    .line 865
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    goto :goto_1

    .line 866
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage;->getCertificatesInLineage()Ljava/util/List;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object p1, v1

    .line 868
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    return v2

    .line 871
    :cond_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    return v3

    .line 878
    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-lt v1, v4, :cond_4

    .line 879
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {p1, v3, v1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    return v2

    .line 883
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 884
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 887
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    sub-int/2addr v5, v2

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    .line 886
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->lastIndexOf(Ljava/lang/Object;)I

    move-result v5

    if-ltz v5, :cond_5

    add-int/lit8 p0, v5, 0x1

    .line 905
    invoke-virtual {v1, v3, p0}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object p0

    .line 907
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v2

    sub-int/2addr p1, v5

    .line 908
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v0

    .line 906
    invoke-virtual {v4, p1, v0}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object p1

    .line 905
    invoke-interface {p0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0

    .line 923
    :cond_5
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {v0, v3, v1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 925
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v2

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/security/cert/X509Certificate;

    .line 924
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/SigningCertificateLineage;->getSignerCapabilities(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object p0

    .line 925
    invoke-virtual {p0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->hasRollback()Z

    move-result p0

    if-eqz p0, :cond_6

    goto :goto_2

    :cond_6
    const/4 v2, 0x0

    :goto_2
    return v2
.end method

.method public static consolidateLineages(Ljava/util/List;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "lineages"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/SigningCertificateLineage;",
            ">;)",
            "Lasg_com/android/apksig/SigningCertificateLineage;"
        }
    .end annotation

    if-eqz p0, :cond_2

    .line 777
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    .line 780
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/SigningCertificateLineage;

    const/4 v1, 0x1

    .line 781
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 782
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-virtual {v0, v2}, Lasg_com/android/apksig/SigningCertificateLineage;->mergeLineageWith(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-object v0

    :cond_2
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private static createSigningLineage(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "minSdkVersion",
            "signer",
            "capabilities"
        }
    .end annotation

    .line 120
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-direct {v0, p0, v1}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    .line 122
    invoke-direct {v0, p1, p2}, Lasg_com/android/apksig/SigningCertificateLineage;->spawnFirstDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method private static createSigningLineage(ILasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "minSdkVersion",
            "parent",
            "parentCapabilities",
            "child",
            "childCapabilities"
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

    .line 130
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-direct {v0, p0, v1}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    .line 133
    invoke-direct {v0, p1, p2}, Lasg_com/android/apksig/SigningCertificateLineage;->spawnFirstDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    .line 134
    invoke-virtual {p0, p1, p3, p4}, Lasg_com/android/apksig/SigningCertificateLineage;->spawnDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method private getSignatureAlgorithm(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parent"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 476
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object p1

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object p1

    .line 479
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;

    move-result-object p1

    .line 482
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    return-object p1
.end method

.method private static read(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inputByteBuffer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 507
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->checkByteOrderLittleEndian(Ljava/nio/ByteBuffer;)V

    .line 508
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    const/16 v1, 0x8

    if-lt v0, v1, :cond_1

    .line 513
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v0

    const v1, 0x3eff39d1

    if-ne v0, v1, :cond_0

    .line 517
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v0

    invoke-static {p0, v0}, Lasg_com/android/apksig/SigningCertificateLineage;->read(Ljava/nio/ByteBuffer;I)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0

    .line 514
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Improper SigningCertificateLineage format: MAGIC header mismatch."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 509
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Improper SigningCertificateLineage format: insufficient data for header."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static read(Ljava/nio/ByteBuffer;I)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "inputByteBuffer",
            "version"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    .line 527
    :try_start_0
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 526
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage;->readSigningCertificateLineage(Ljava/nio/ByteBuffer;)Ljava/util/List;

    move-result-object p0

    .line 528
    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->calculateMinSdkVersion(Ljava/util/List;)I

    move-result p1

    .line 529
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-direct {v0, p1, p0}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p0

    .line 532
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Unable to read list of signing certificate nodes in SigningCertificateLineage"

    invoke-direct {p1, v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 536
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Improper SigningCertificateLineage format: unrecognized version."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static readFromApkDataSource(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 1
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
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 205
    invoke-static {p0, v0, v0}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromApkDataSource(Lasg_com/android/apksig/util/DataSource;ZZ)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method private static readFromApkDataSource(Lasg_com/android/apksig/util/DataSource;ZZ)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "readV31Lineage",
            "readV3Lineage"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 229
    :try_start_0
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_3

    .line 234
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    if-eqz p1, :cond_0

    .line 237
    :try_start_1
    new-instance v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    const/16 v3, 0x1f

    invoke-direct {v2, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    const v3, 0x1b93ad61

    .line 240
    invoke-static {p0, v0, v3, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object v2

    .line 239
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    nop

    :cond_0
    :goto_0
    if-eqz p2, :cond_1

    .line 248
    :try_start_2
    new-instance v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    const/4 v3, 0x3

    invoke-direct {v2, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    const v3, -0xfac9740

    .line 251
    invoke-static {p0, v0, v3, v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->findSignature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/SignatureInfo;

    move-result-object p0

    .line 250
    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignatureNotFoundException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    nop

    .line 258
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_6

    if-eqz p1, :cond_3

    if-nez p2, :cond_2

    goto :goto_2

    .line 261
    :cond_2
    const-string p0, "The provided APK does not contain a valid V3 nor V3.1 signature block."

    goto :goto_3

    :cond_3
    :goto_2
    if-nez p1, :cond_5

    if-eqz p2, :cond_4

    .line 265
    const-string p0, "The provided APK does not contain a valid V3 signature block."

    goto :goto_3

    .line 267
    :cond_4
    const-string p0, "No signature blocks were requested."

    goto :goto_3

    .line 263
    :cond_5
    const-string p0, "The provided APK does not contain a valid V3.1 signature block."

    .line 269
    :goto_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 272
    :cond_6
    new-instance p0, Ljava/util/ArrayList;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 273
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;

    .line 281
    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/SignatureInfo;->signatureBlock:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 282
    :goto_4
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v1

    if-eqz v1, :cond_7

    .line 283
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 284
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 286
    :try_start_3
    invoke-static {v1}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromSignedData(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v1

    .line 287
    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_4

    :catch_2
    nop

    goto :goto_4

    .line 296
    :cond_8
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_a

    .line 299
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p2

    if-le p2, p1, :cond_9

    .line 300
    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->consolidateLineages(Ljava/util/List;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    goto :goto_5

    :cond_9
    const/4 p1, 0x0

    .line 302
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/SigningCertificateLineage;

    :goto_5
    return-object p0

    .line 297
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "The provided APK does not contain a valid lineage."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_3
    move-exception p0

    .line 231
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    invoke-virtual {p0}, Lasg_com/android/apksig/zip/ZipFormatException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static readFromApkFile(Ljava/io/File;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkFile"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 189
    new-instance v0, Ljava/io/RandomAccessFile;

    const-string v1, "r"

    invoke-direct {v0, p0, v1}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 190
    :try_start_0
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->length()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    invoke-static {v0, v3, v4, v1, v2}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/io/RandomAccessFile;JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    .line 191
    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromApkDataSource(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 192
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    return-object p0

    :catchall_0
    move-exception p0

    .line 189
    :try_start_1
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p0
.end method

.method public static readFromBytes([B)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "lineageBytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 139
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromDataSource(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method public static readFromDataSource(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "dataSource"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p0, :cond_0

    .line 156
    invoke-interface {p0}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v0

    long-to-int v1, v0

    const-wide/16 v2, 0x0

    invoke-interface {p0, v2, v3, v1}, Lasg_com/android/apksig/util/DataSource;->getByteBuffer(JI)Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 157
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 158
    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->read(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0

    .line 154
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string v0, "dataSource == null"

    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static readFromFile(Ljava/io/File;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "file"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p0, :cond_0

    .line 147
    new-instance v0, Ljava/io/RandomAccessFile;

    const-string v1, "r"

    invoke-direct {v0, p0, v1}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 148
    invoke-static {v0}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/io/RandomAccessFile;)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromDataSource(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0

    .line 145
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string v0, "file == null"

    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static readFromSignedData(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signedData"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 328
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 329
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 330
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 331
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 333
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 334
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 335
    :cond_0
    :goto_0
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 336
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getLengthPrefixedSlice(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v2

    .line 337
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v3

    const v4, 0x3ba06f8c

    if-ne v3, v4, :cond_0

    .line 339
    invoke-static {v2}, Lasg_com/android/apksig/internal/util/ByteBufferUtils;->toByteArray(Ljava/nio/ByteBuffer;)[B

    move-result-object v2

    .line 340
    invoke-static {v2}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromV3AttributeValue([B)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v2

    .line 341
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 347
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_3

    .line 349
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p0

    if-le p0, v1, :cond_2

    .line 350
    invoke-static {v0}, Lasg_com/android/apksig/SigningCertificateLineage;->consolidateLineages(Ljava/util/List;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    goto :goto_1

    :cond_2
    const/4 p0, 0x0

    .line 352
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/SigningCertificateLineage;

    :goto_1
    return-object p0

    .line 348
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "The signed data does not contain a valid lineage."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static readFromV3AttributeValue([B)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "attrValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 174
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p0

    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 175
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 174
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage;->readSigningCertificateLineage(Ljava/nio/ByteBuffer;)Ljava/util/List;

    move-result-object p0

    .line 176
    invoke-static {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->calculateMinSdkVersion(Ljava/util/List;)I

    move-result v0

    .line 177
    new-instance v1, Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-direct {v1, v0, p0}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    return-object v1
.end method

.method public static readV31FromApkDataSource(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 2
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
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 218
    invoke-static {p0, v0, v1}, Lasg_com/android/apksig/SigningCertificateLineage;->readFromApkDataSource(Lasg_com/android/apksig/util/DataSource;ZZ)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p0

    return-object p0
.end method

.method private spawnFirstDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "parent",
            "signerCapabilities"
        }
    .end annotation

    .line 487
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 493
    :try_start_0
    invoke-direct {p0, p1}, Lasg_com/android/apksig/SigningCertificateLineage;->getSignatureAlgorithm(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 500
    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 501
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v2

    const/4 p1, 0x0

    new-array v5, p1, [B

    invoke-static {p2}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->access$000(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I

    move-result v6

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;-><init>(Ljava/security/cert/X509Certificate;Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;[BI)V

    .line 502
    new-instance p1, Lasg_com/android/apksig/SigningCertificateLineage;

    iget p2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    return-object p1

    :catch_0
    move-exception p1

    .line 495
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v0, "Algorithm associated with first signing certificate invalid on desired platform versions"

    invoke-direct {p2, v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 488
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "SigningCertificateLineage already has its first node"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private write()Ljava/nio/ByteBuffer;
    .locals 3

    .line 558
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    .line 559
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage;->encodeSigningCertificateLineage(Ljava/util/List;)[B

    move-result-object v0

    .line 560
    array-length v1, v0

    add-int/lit8 v1, v1, 0xc

    .line 561
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 562
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const v2, 0x3eff39d1

    .line 563
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    const/4 v2, 0x1

    .line 564
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 565
    array-length v2, v0

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 566
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 567
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    return-object v1
.end method


# virtual methods
.method public encodeSigningCertificateLineage()[B
    .locals 1

    .line 572
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage;->encodeSigningCertificateLineage(Ljava/util/List;)[B

    move-result-object v0

    return-object v0
.end method

.method public getBytes()[B
    .locals 1

    .line 358
    invoke-direct {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->write()Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    return-object v0
.end method

.method public getCertificatesInLineage()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation

    .line 680
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    .line 681
    :goto_0
    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 682
    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    iget-object v2, v2, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    .line 683
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public getSignerCapabilities(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "config"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 611
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object p1

    .line 612
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/SigningCertificateLineage;->getSignerCapabilities(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object p1

    return-object p1

    .line 608
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "config == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public getSignerCapabilities(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "cert"
        }
    .end annotation

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    .line 624
    :goto_0
    iget-object v1, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 625
    iget-object v1, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 626
    iget-object v2, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v2, p1}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 627
    iget p1, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->flags:I

    .line 628
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;

    invoke-direct {v0, p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;-><init>(I)V

    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object p1

    return-object p1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 633
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Certificate ("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ") not found in the SigningCertificateLineage"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 621
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "cert == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "x509Certificate"
        }
    .end annotation

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 752
    :goto_0
    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 753
    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    iget-object v2, v2, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v2, p1}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 754
    new-instance p1, Lasg_com/android/apksig/SigningCertificateLineage;

    iget v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    new-instance v3, Ljava/util/ArrayList;

    iget-object v4, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    add-int/lit8 v1, v1, 0x1

    .line 755
    invoke-interface {v4, v0, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {p1, v2, v3}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    return-object p1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 760
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Certificate not found in SigningCertificateLineage"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 750
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "x509Certificate == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public isCertificateInLineage(Ljava/security/cert/X509Certificate;)Z
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "cert"
        }
    .end annotation

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 708
    :goto_0
    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 709
    iget-object v2, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    iget-object v2, v2, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v2, p1}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0

    .line 705
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "cert == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public isCertificateLatestInLineage(Ljava/security/cert/X509Certificate;)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "cert"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 728
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v0, p1}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    .line 725
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "cert == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public isSignerInLineage(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "config"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 696
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object p1

    .line 697
    invoke-virtual {p0, p1}, Lasg_com/android/apksig/SigningCertificateLineage;->isCertificateInLineage(Ljava/security/cert/X509Certificate;)Z

    move-result p1

    return p1

    .line 693
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "config == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public mergeLineageWith(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "otherLineage"
        }
    .end annotation

    .line 798
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    .line 799
    invoke-virtual {p1, v0}, Lasg_com/android/apksig/SigningCertificateLineage;->isCertificateInLineage(Ljava/security/cert/X509Certificate;)Z

    move-result v0

    if-eqz v0, :cond_0

    move-object v0, p0

    move-object v2, p1

    goto :goto_0

    :cond_0
    move-object v2, p0

    move-object v0, p1

    .line 810
    :goto_0
    iget-object v3, v0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 812
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 815
    :goto_1
    invoke-virtual {v2}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v5

    if-ge v1, v5, :cond_2

    .line 816
    iget-object v5, v2, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    add-int/lit8 v6, v1, 0x1

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 817
    iget-object v5, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    iget-object v7, v3, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v5, v7}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    move v1, v6

    goto :goto_2

    .line 820
    :cond_1
    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v1, v6

    goto :goto_1

    .line 824
    :cond_2
    :goto_2
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    if-eq v1, v5, :cond_7

    .line 830
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v3, 0x1

    .line 831
    :goto_3
    invoke-virtual {v2}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v5

    if-ge v1, v5, :cond_4

    .line 832
    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v5

    if-ge v3, v5, :cond_4

    .line 833
    iget-object v5, v2, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    add-int/lit8 v6, v1, 0x1

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 834
    iget-object v5, v0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    add-int/lit8 v7, v3, 0x1

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 835
    iget-object v1, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    iget-object v5, v3, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v1, v5}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 839
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v1, v6

    move v3, v7

    goto :goto_3

    .line 836
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The provided lineage diverges from this lineage"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 844
    :cond_4
    :goto_4
    invoke-virtual {v2}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v5

    if-ge v1, v5, :cond_5

    .line 845
    iget-object v5, v2, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    add-int/lit8 v6, v1, 0x1

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v1, v6

    goto :goto_4

    .line 847
    :cond_5
    :goto_5
    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v1

    if-ge v3, v1, :cond_6

    .line 848
    iget-object v1, v0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    add-int/lit8 v2, v3, 0x1

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v3, v2

    goto :goto_5

    .line 850
    :cond_6
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage;

    iget v1, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    iget p1, p1, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-direct {v0, p1, v4}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    return-object v0

    .line 825
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The provided lineage is not a descendant or an ancestor of this lineage"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public size()I
    .locals 1

    .line 471
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public sortSignerConfigs(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerConfigs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;"
        }
    .end annotation

    if-eqz p1, :cond_4

    .line 584
    new-instance v0, Ljava/util/ArrayList;

    .line 585
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 586
    :goto_0
    iget-object v3, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_2

    const/4 v3, 0x0

    .line 587
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_1

    .line 588
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 589
    iget-object v5, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    iget-object v5, v5, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 590
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 595
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-ne v1, p1, :cond_3

    return-object v0

    .line 596
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "SignerConfigs supplied which are not present in the SigningCertificateLineage"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 578
    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "signerConfigs == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public spawnDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "parent",
            "child"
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

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 390
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;

    invoke-direct {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;-><init>()V

    invoke-virtual {v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object v0

    .line 391
    invoke-virtual {p0, p1, p2, v0}, Lasg_com/android/apksig/SigningCertificateLineage;->spawnDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p1

    return-object p1

    .line 388
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "can\'t add new descendant to lineage with null inputs"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public spawnDescendant(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "parent",
            "child",
            "childCapabilities"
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

    if-eqz p1, :cond_4

    if-eqz p2, :cond_3

    if-eqz p3, :cond_2

    .line 415
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    .line 421
    iget-object v0, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 422
    iget-object v1, v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v1}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v1

    .line 423
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v3

    invoke-virtual {v3}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v3

    .line 422
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 430
    invoke-direct {p0, p1}, Lasg_com/android/apksig/SigningCertificateLineage;->getSignatureAlgorithm(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v1

    .line 433
    invoke-virtual {p2}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v3

    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getId()I

    move-result v4

    .line 432
    invoke-static {v3, v4}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage;->encodeSignedData(Ljava/security/cert/X509Certificate;I)[B

    move-result-object v3

    .line 431
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v3

    const/4 v4, 0x4

    .line 434
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 435
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v4

    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v4

    .line 436
    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 437
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v3

    .line 440
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 441
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v2

    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 442
    new-instance v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    invoke-direct {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;-><init>()V

    .line 444
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getKeyConfig()Lasg_com/android/apksig/KeyConfig;

    move-result-object p1

    iput-object p1, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->keyConfig:Lasg_com/android/apksig/KeyConfig;

    .line 445
    iput-object v4, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    .line 446
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    .line 450
    invoke-static {v2, v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateSignaturesOverData(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;[B)Ljava/util/List;

    move-result-object p1

    const/4 v1, 0x0

    .line 453
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/util/Pair;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v5

    .line 454
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/internal/util/Pair;

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p1

    move-object v7, p1

    check-cast v7, [B

    .line 455
    iput-object v5, v0, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->sigAlgorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 456
    new-instance p1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 458
    invoke-virtual {p2}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object v4

    const/4 v6, 0x0

    .line 459
    invoke-static {p3}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->access$000(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I

    move-result v8

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;-><init>(Ljava/security/cert/X509Certificate;Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;[BI)V

    .line 460
    new-instance p2, Ljava/util/ArrayList;

    iget-object p3, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 461
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 462
    new-instance p1, Lasg_com/android/apksig/SigningCertificateLineage;

    iget p3, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mMinSdkVersion:I

    invoke-direct {p1, p3, p2}, Lasg_com/android/apksig/SigningCertificateLineage;-><init>(ILjava/util/List;)V

    return-object p1

    .line 424
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "SignerConfig Certificate containing private key to sign the new SigningCertificateLineage record does not match the existing most recent record"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 416
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot spawn descendant signing certificate on an empty SigningCertificateLineage: no parent node"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 413
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "childCapabilities == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 410
    :cond_3
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "child == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 407
    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "parent == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public updateSignerCapabilities(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "config",
            "capabilities"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 646
    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;->getCertificate()Ljava/security/cert/X509Certificate;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lasg_com/android/apksig/SigningCertificateLineage;->updateSignerCapabilities(Ljava/security/cert/X509Certificate;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)V

    return-void

    .line 644
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "config == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public updateSignerCapabilities(Ljava/security/cert/X509Certificate;Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "certificate",
            "capabilities"
        }
    .end annotation

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    .line 660
    :goto_0
    iget-object v1, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 661
    iget-object v1, p0, Lasg_com/android/apksig/SigningCertificateLineage;->mSigningLineage:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;

    .line 662
    iget-object v2, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->signingCert:Ljava/security/cert/X509Certificate;

    invoke-virtual {v2, p1}, Ljava/security/cert/X509Certificate;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 663
    iget p1, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->flags:I

    .line 664
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;

    invoke-direct {v0, p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;-><init>(I)V

    .line 665
    invoke-virtual {v0, p2}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->setCallerConfiguredCapabilities(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    move-result-object p1

    .line 666
    invoke-static {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->access$000(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I

    move-result p1

    iput p1, v1, Lasg_com/android/apksig/internal/apk/v3/V3SigningCertificateLineage$SigningCertificateNode;->flags:I

    return-void

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 672
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Certificate ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ") not found in the SigningCertificateLineage"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 657
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "config == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public writeToDataSink(Lasg_com/android/apksig/util/DataSink;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "dataSink"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 373
    invoke-direct {p0}, Lasg_com/android/apksig/SigningCertificateLineage;->write()Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-interface {p1, v0}, Lasg_com/android/apksig/util/DataSink;->consume(Ljava/nio/ByteBuffer;)V

    return-void

    .line 371
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "dataSink == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public writeToFile(Ljava/io/File;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "file"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 365
    new-instance v0, Ljava/io/RandomAccessFile;

    const-string v1, "rw"

    invoke-direct {v0, p1, v1}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 366
    new-instance p1, Lasg_com/android/apksig/internal/util/RandomAccessFileDataSink;

    invoke-direct {p1, v0}, Lasg_com/android/apksig/internal/util/RandomAccessFileDataSink;-><init>(Ljava/io/RandomAccessFile;)V

    invoke-virtual {p0, p1}, Lasg_com/android/apksig/SigningCertificateLineage;->writeToDataSink(Lasg_com/android/apksig/util/DataSink;)V

    return-void

    .line 363
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "file == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
