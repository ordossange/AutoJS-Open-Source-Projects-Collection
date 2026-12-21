.class public Lasg_com/android/apksig/DefaultApkSignerEngine;
.super Ljava/lang/Object;
.source "DefaultApkSignerEngine.java"

# interfaces
.implements Lasg_com/android/apksig/ApkSignerEngine;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;,
        Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;,
        Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;,
        Lasg_com/android/apksig/DefaultApkSignerEngine$CompoundInspectJarEntryRequest;,
        Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;,
        Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;,
        Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    }
.end annotation


# static fields
.field private static final DISCARDED_SIGNATURE_BLOCK_IDS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

.field private mAddV1SignatureRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;

.field private mClosed:Z

.field private final mCreatedBy:Ljava/lang/String;

.field private mDebuggable:Ljava/lang/Boolean;

.field private final mDebuggableApkPermitted:Z

.field private final mEmittedSignatureJarEntryData:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation
.end field

.field private mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

.field private mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

.field private final mMinSdkVersion:I

.field private final mOtherSignersSignaturesPreserved:Z

.field private mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

.field private final mOutputJarEntryDigestRequests:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;",
            ">;"
        }
    .end annotation
.end field

.field private final mOutputJarEntryDigests:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation
.end field

.field private final mOutputSignatureJarEntryDataRequests:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;",
            ">;"
        }
    .end annotation
.end field

.field private mPreservedSignatureBlocks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "[B",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private mPreservedV2Signers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field private mSignatureExpectedOutputJarEntryNames:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mSignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private final mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private final mSourceStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

.field private final mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private final mSourceStampTimestampEnabled:Z

.field private final mTargetedSignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

.field private mV1SignaturePending:Z

.field private mV1SignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private final mV1SigningEnabled:Z

.field private mV2SignaturePending:Z

.field private final mV2SigningEnabled:Z

.field private mV3SignaturePending:Z

.field private final mV3SigningEnabled:Z

.field private final mVerityEnabled:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 181
    new-instance v0, Ljava/util/HashSet;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    sput-object v0, Lasg_com/android/apksig/DefaultApkSignerEngine;->DISCARDED_SIGNATURE_BLOCK_IDS:Ljava/util/Set;

    const v1, 0x42726577

    .line 184
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const v1, 0x2b09189e

    .line 187
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    const v1, 0x6dff800d

    .line 188
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private constructor <init>(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZIZZZZZZLjava/lang/String;Lasg_com/android/apksig/SigningCertificateLineage;)V
    .locals 1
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
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerConfigs",
            "targetedSignerConfigs",
            "sourceStampSignerConfig",
            "sourceStampSigningCertificateLineage",
            "sourceStampTimestampEnabled",
            "minSdkVersion",
            "v1SigningEnabled",
            "v2SigningEnabled",
            "v3SigningEnabled",
            "verityEnabled",
            "debuggableApkPermitted",
            "otherSignersSignaturesPreserved",
            "createdBy",
            "signingCertificateLineage"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            "Lasg_com/android/apksig/SigningCertificateLineage;",
            "ZIZZZZZZ",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/SigningCertificateLineage;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 206
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 117
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedV2Signers:Ljava/util/List;

    .line 118
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedSignatureBlocks:Ljava/util/List;

    .line 120
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignerConfigs:Ljava/util/List;

    .line 128
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignatureExpectedOutputJarEntryNames:Ljava/util/Set;

    .line 131
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigestRequests:Ljava/util/Map;

    .line 135
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    .line 138
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    .line 141
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    .line 174
    sget-object v0, Lasg_com/android/apksig/util/RunnablesExecutor;->MULTI_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    .line 207
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 208
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "At least one signer config must be provided"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 211
    :cond_1
    :goto_0
    iput-boolean p7, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SigningEnabled:Z

    .line 212
    iput-boolean p8, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    .line 213
    iput-boolean p9, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    .line 214
    iput-boolean p10, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mVerityEnabled:Z

    .line 215
    iput-boolean p7, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignaturePending:Z

    .line 216
    iput-boolean p8, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SignaturePending:Z

    .line 217
    iput-boolean p9, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SignaturePending:Z

    .line 218
    iput-boolean p11, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggableApkPermitted:Z

    .line 219
    iput-boolean p12, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOtherSignersSignaturesPreserved:Z

    .line 220
    iput-object p13, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mCreatedBy:Ljava/lang/String;

    .line 221
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    .line 222
    iput-object p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mTargetedSignerConfigs:Ljava/util/List;

    .line 223
    iput-object p3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 224
    iput-object p4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 225
    iput-boolean p5, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampTimestampEnabled:Z

    .line 226
    iput p6, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    .line 227
    iput-object p14, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz p7, :cond_6

    if-eqz p9, :cond_5

    .line 234
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p3

    const/4 p4, 0x0

    if-nez p3, :cond_2

    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    goto :goto_1

    .line 235
    :cond_2
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    :goto_1
    if-eqz p14, :cond_4

    .line 242
    invoke-static {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->access$000(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/security/cert/X509Certificate;

    .line 241
    invoke-virtual {p14, p2}, Lasg_com/android/apksig/SigningCertificateLineage;->getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object p2

    .line 243
    invoke-virtual {p2}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result p2

    const/4 p3, 0x1

    if-ne p2, p3, :cond_3

    goto :goto_2

    .line 244
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "v1 signing enabled but the oldest signer in the SigningCertificateLineage is missing.  Please provide the oldest signer to enable v1 signing"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 250
    :cond_4
    :goto_2
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1, p6}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createV1SignerConfigs(Ljava/util/List;I)V

    goto :goto_3

    .line 252
    :cond_5
    invoke-direct {p0, p1, p6}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createV1SignerConfigs(Ljava/util/List;I)V

    :cond_6
    :goto_3
    return-void
.end method

.method synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZIZZZZZZLjava/lang/String;Lasg_com/android/apksig/SigningCertificateLineage;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 85
    invoke-direct/range {p0 .. p14}, Lasg_com/android/apksig/DefaultApkSignerEngine;-><init>(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZIZZZZZZLjava/lang/String;Lasg_com/android/apksig/SigningCertificateLineage;)V

    return-void
.end method

.method private checkNotClosed()V
    .locals 2

    .line 1267
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mClosed:Z

    if-nez v0, :cond_0

    return-void

    .line 1268
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Engine closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private checkOutputApkNotDebuggableIfDebuggableMustBeRejected()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 1330
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggableApkPermitted:Z

    if-eqz v0, :cond_0

    return-void

    .line 1335
    :cond_0
    :try_start_0
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isOutputApkDebuggable()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    .line 1336
    :cond_1
    new-instance v0, Ljava/security/SignatureException;

    const-string v1, "APK is debuggable (see android:debuggable attribute) and this engine is configured to refuse to sign debuggable APKs"

    invoke-direct {v0, v1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v0

    .line 1341
    new-instance v1, Ljava/security/SignatureException;

    const-string v2, "Failed to determine whether the APK is debuggable"

    invoke-direct {v1, v2, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method private checkSigningBlockDoneIfEnabled()V
    .locals 2

    .line 1312
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SignaturePending:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SignaturePending:Z

    if-nez v0, :cond_0

    return-void

    .line 1315
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    if-eqz v0, :cond_2

    .line 1319
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;->access$1100(Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    .line 1324
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    const/4 v0, 0x0

    .line 1325
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SignaturePending:Z

    .line 1326
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SignaturePending:Z

    return-void

    .line 1320
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "APK Signing Block addition of signature(s) requested by outputZipSections() hasn\'t been fulfilled yet"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1316
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Signed APK Signing BLock not yet generated. Skipped outputZipSections()?"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private checkV1SigningDoneIfEnabled()V
    .locals 5

    .line 1273
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignaturePending:Z

    if-nez v0, :cond_0

    return-void

    .line 1277
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddV1SignatureRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;

    if-eqz v0, :cond_6

    .line 1281
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;->access$800(Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 1287
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 1288
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 1289
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    .line 1290
    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    .line 1291
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    if-eqz v3, :cond_3

    .line 1298
    invoke-static {v3}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$400(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 1302
    invoke-static {v3}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$700(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)[B

    move-result-object v3

    .line 1303
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    .line 1304
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Output APK entry "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " data differs from what was requested"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1299
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Still waiting to inspect output APK\'s "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1293
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "APK entry "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " not yet output despite this having been requested"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    const/4 v0, 0x0

    .line 1308
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignaturePending:Z

    return-void

    .line 1282
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "v1 signature (JAR signature) addition requested by outputJarEntries() hasn\'t been fulfilled"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1278
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "v1 signature (JAR signature) not yet generated. Skipped outputJarEntries()?"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private createSigningBlockSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;ZI)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerConfig",
            "apkSigningBlockPaddingSupported",
            "schemeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 532
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    .line 533
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v2}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v2

    .line 535
    new-instance v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    invoke-direct {v3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;-><init>()V

    .line 536
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getKeyConfig()Lasg_com/android/apksig/KeyConfig;

    move-result-object v4

    iput-object v4, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->keyConfig:Lasg_com/android/apksig/KeyConfig;

    .line 537
    iput-object v0, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    .line 538
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result v0

    iput v0, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    .line 539
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getSignerTargetsDevRelease()Z

    move-result v0

    iput-boolean v0, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signerTargetsDevRelease:Z

    .line 540
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v0

    iput-object v0, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz p3, :cond_5

    const/4 v0, 0x2

    const/4 v4, 0x1

    if-eq p3, v0, :cond_3

    const/4 v0, 0x3

    const/4 v5, 0x0

    if-eq p3, v0, :cond_1

    const/4 v0, 0x4

    if-ne p3, v0, :cond_0

    .line 570
    :try_start_0
    iget p3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    .line 573
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getDeterministicDsaSigning()Z

    move-result p1

    .line 571
    invoke-static {v2, p3, p2, p1}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;

    move-result-object p1

    iput-object p1, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 576
    :catch_0
    iput-object v5, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    goto :goto_0

    .line 585
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Unknown APK Signature Scheme ID requested"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 553
    :cond_1
    :try_start_1
    iget p3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    if-eqz p2, :cond_2

    iget-boolean p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mVerityEnabled:Z

    if-eqz p2, :cond_2

    const/4 v1, 0x1

    .line 558
    :cond_2
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getDeterministicDsaSigning()Z

    move-result p1

    .line 554
    invoke-static {v2, p3, v1, p1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;

    move-result-object p1

    iput-object p1, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;
    :try_end_1
    .catch Ljava/security/InvalidKeyException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    .line 565
    :catch_1
    iput-object v5, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    goto :goto_0

    .line 544
    :cond_3
    iget p3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    if-eqz p2, :cond_4

    iget-boolean p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mVerityEnabled:Z

    if-eqz p2, :cond_4

    const/4 v1, 0x1

    .line 549
    :cond_4
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getDeterministicDsaSigning()Z

    move-result p1

    .line 545
    invoke-static {v2, p3, v1, p1}, Lasg_com/android/apksig/internal/apk/v2/V2SchemeSigner;->getSuggestedSignatureAlgorithms(Ljava/security/PublicKey;IZZ)Ljava/util/List;

    move-result-object p1

    iput-object p1, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    goto :goto_0

    .line 580
    :cond_5
    sget-object p1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 581
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, v3, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    :goto_0
    return-object v3
.end method

.method private createSigningBlockSignerConfigs(ZI)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apkSigningBlockPaddingSupported",
            "schemeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZI)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 510
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    .line 511
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    add-int/2addr v1, v2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 512
    :goto_0
    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_0

    .line 513
    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 515
    invoke-direct {p0, v3, p1, p2}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;ZI)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-result-object v3

    .line 514
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x3

    if-lt p2, v2, :cond_1

    .line 519
    :goto_1
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 520
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 522
    invoke-direct {p0, v2, p1, p2}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;ZI)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-result-object v2

    .line 521
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method private createSourceStampSignerConfig()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 481
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;ZI)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-result-object v0

    .line 485
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v2, :cond_0

    .line 486
    iget-object v3, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    .line 487
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 486
    invoke-virtual {v2, v1}, Lasg_com/android/apksig/SigningCertificateLineage;->getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v1

    iput-object v1, v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    :cond_0
    return-object v0
.end method

.method private createV1SignerConfigs(Ljava/util/List;I)V
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "signerConfigs",
            "minSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;I)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 259
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignerConfigs:Ljava/util/List;

    .line 260
    new-instance v0, Ljava/util/HashMap;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 262
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_3

    .line 263
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 264
    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v5

    .line 265
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/security/cert/X509Certificate;

    invoke-virtual {v6}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v6

    .line 267
    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->getSafeSignerName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 269
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v0, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    if-nez v8, :cond_2

    .line 282
    invoke-static {v6, p2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->getSuggestedSignatureDigestAlgorithm(Ljava/security/PublicKey;I)Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    move-result-object v6

    .line 283
    new-instance v8, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;

    invoke-direct {v8}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;-><init>()V

    .line 284
    iput-object v7, v8, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;->name:Ljava/lang/String;

    .line 285
    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getKeyConfig()Lasg_com/android/apksig/KeyConfig;

    move-result-object v7

    iput-object v7, v8, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;->keyConfig:Lasg_com/android/apksig/KeyConfig;

    .line 286
    iput-object v5, v8, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;->certificates:Ljava/util/List;

    .line 287
    iput-object v6, v8, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;->signatureDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    .line 288
    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getDeterministicDsaSigning()Z

    move-result v4

    iput-boolean v4, v8, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$SignerConfig;->deterministicDsaSigning:Z

    if-nez v1, :cond_0

    goto :goto_1

    .line 297
    :cond_0
    sget-object v4, Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;->BY_STRENGTH_COMPARATOR:Ljava/util/Comparator;

    invoke-interface {v4, v6, v1}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v4

    if-lez v4, :cond_1

    :goto_1
    move-object v1, v6

    .line 303
    :cond_1
    iget-object v4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignerConfigs:Ljava/util/List;

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 271
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Signers #"

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 273
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " and #"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " have the same name: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". v1 signer names must be unique"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 305
    :cond_3
    iput-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    .line 306
    iget-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignerConfigs:Ljava/util/List;

    .line 307
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->getOutputEntryNames(Ljava/util/List;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignatureExpectedOutputJarEntryNames:Ljava/util/Set;

    return-void
.end method

.method private createV2SignerConfigs(Z)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkSigningBlockPaddingSupported"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 312
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    const/4 v1, 0x2

    if-eqz v0, :cond_3

    .line 316
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 318
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    goto :goto_0

    .line 319
    :cond_0
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 323
    :goto_0
    iget-object v4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v4, :cond_2

    .line 325
    invoke-static {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->access$000(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/security/cert/X509Certificate;

    invoke-virtual {v4, v3}, Lasg_com/android/apksig/SigningCertificateLineage;->getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v3

    .line 326
    invoke-virtual {v3}, Lasg_com/android/apksig/SigningCertificateLineage;->size()I

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_1

    goto :goto_1

    .line 327
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "v2 signing enabled but the oldest signer in the SigningCertificateLineage is missing.  Please provide the oldest signer to enable v2 signing."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 334
    :cond_2
    :goto_1
    invoke-direct {p0, v2, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;ZI)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-result-object p1

    .line 333
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0

    .line 340
    :cond_3
    invoke-direct {p0, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfigs(ZI)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method private createV3SignerConfigs(Z)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkSigningBlockPaddingSupported"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    const/4 v0, 0x3

    .line 432
    invoke-direct {p0, p1, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfigs(ZI)Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->processV3Configs(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method private createV4SignerConfig()Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    const/4 v0, 0x4

    const/4 v1, 0x1

    .line 469
    invoke-direct {p0, v1, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSigningBlockSignerConfigs(ZI)Ljava/util/List;

    move-result-object v0

    .line 471
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-eq v2, v1, :cond_0

    .line 473
    invoke-direct {p0, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->processV3Configs(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 475
    :cond_0
    invoke-direct {p0, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->processV31SignerConfigs(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    .line 476
    new-instance v2, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;

    invoke-direct {v2, v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;-><init>(Ljava/util/List;Ljava/util/List;)V

    return-object v2
.end method

.method private forgetOutputApkDebuggableStatus()V
    .locals 1

    const/4 v0, 0x0

    .line 1373
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggable:Ljava/lang/Boolean;

    return-void
.end method

.method private getInputJarEntryOutputPolicy(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .line 1378
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignatureExpectedOutputJarEntryNames:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 1379
    sget-object p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT_BY_ENGINE:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    return-object p1

    .line 1381
    :cond_0
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOtherSignersSignaturesPreserved:Z

    if-nez v0, :cond_2

    .line 1382
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->isJarEntryDigestNeededInManifest(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    .line 1385
    :cond_1
    sget-object p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->SKIP:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    return-object p1

    .line 1383
    :cond_2
    :goto_0
    sget-object p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    return-object p1
.end method

.method private getMinSdkFromV3SignatureAlgorithms(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "algorithms"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;",
            ">;)I"
        }
    .end annotation

    .line 494
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const v0, 0x7fffffff

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 495
    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getMinSdkVersion()I

    move-result v1

    if-ge v1, v0, :cond_0

    .line 497
    iget v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    if-le v1, v0, :cond_2

    const/16 v0, 0x1c

    if-gt v1, v0, :cond_1

    goto :goto_1

    :cond_1
    move v0, v1

    goto :goto_0

    :cond_2
    :goto_1
    return v1

    :cond_3
    return v0
.end method

.method private invalidateV1Signature()V
    .locals 1

    .line 1246
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SigningEnabled:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    .line 1247
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignaturePending:Z

    .line 1249
    :cond_0
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV2Signature()V

    return-void
.end method

.method private invalidateV2Signature()V
    .locals 1

    .line 1253
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    .line 1254
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SignaturePending:Z

    const/4 v0, 0x0

    .line 1255
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    :cond_0
    return-void
.end method

.method private invalidateV3Signature()V
    .locals 1

    .line 1260
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    .line 1261
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SignaturePending:Z

    const/4 v0, 0x0

    .line 1262
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    :cond_0
    return-void
.end method

.method private isConfiguredWithSigner(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerCerts"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;)Z"
        }
    .end annotation

    .line 733
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 734
    invoke-virtual {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method private isDebuggable(Ljava/lang/String;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .line 591
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggableApkPermitted:Z

    if-nez v0, :cond_1

    const-string v0, "AndroidManifest.xml"

    .line 592
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method private isOutputApkDebuggable()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 1350
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggable:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    .line 1351
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    .line 1354
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    if-eqz v0, :cond_2

    .line 1361
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$400(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 1366
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 1368
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$700(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)[B

    move-result-object v0

    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 1367
    invoke-static {v0}, Lasg_com/android/apksig/apk/ApkUtils;->getDebuggableFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggable:Ljava/lang/Boolean;

    .line 1369
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    .line 1362
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Still waiting to inspect output APK\'s "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 1364
    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->getEntryName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1355
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot determine debuggable status of output APK because AndroidManifest.xml entry contents have not yet been requested"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method static synthetic lambda$outputZipSectionsInternal$1(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;)I
    .locals 0

    .line 1104
    iget p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    return p0
.end method

.method static synthetic lambda$processV31SignerConfigs$0(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;)I
    .locals 0

    .line 447
    iget p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    return p0
.end method

.method private outputZipSectionsInternal(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Z)Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "zipEntries",
            "zipCentralDirectory",
            "zipEocd",
            "apkSigningBlockPaddingSupported"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 1037
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 1038
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkV1SigningDoneIfEnabled()V

    .line 1039
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isEligibleForSourceStamp()Z

    move-result v0

    if-nez v0, :cond_0

    return-object v1

    .line 1042
    :cond_0
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkOutputApkNotDebuggableIfDebuggableMustBeRejected()V

    .line 1046
    invoke-static {p1, p4}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateApkSigningBlockPadding(Lasg_com/android/apksig/util/DataSource;Z)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p1

    .line 1048
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/util/DataSource;

    .line 1049
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    .line 1050
    invoke-static {v0, p3}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->copyWithModifiedCDOffset(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/util/DataSource;

    move-result-object p3

    .line 1052
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1058
    iget-boolean v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOtherSignersSignaturesPreserved:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedSignatureBlocks:Ljava/util/List;

    if-eqz v2, :cond_1

    .line 1059
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 1060
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedSignatureBlocks:Ljava/util/List;

    invoke-interface {v9, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1064
    :cond_1
    iget-boolean v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    if-eqz v2, :cond_3

    .line 1065
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV2Signature()V

    .line 1067
    invoke-direct {p0, p4}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createV2SignerConfigs(Z)Ljava/util/List;

    move-result-object v6

    .line 1068
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    iget-boolean v7, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    .line 1076
    iget-boolean v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOtherSignersSignaturesPreserved:Z

    if-eqz v3, :cond_2

    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedV2Signers:Ljava/util/List;

    move-object v8, v3

    goto :goto_0

    :cond_2
    move-object v8, v1

    :goto_0
    move-object v3, v0

    move-object v4, p2

    move-object v5, p3

    .line 1069
    invoke-static/range {v2 .. v8}, Lasg_com/android/apksig/internal/apk/v2/V2SchemeSigner;->generateApkSignatureSchemeV2Block(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;ZLjava/util/List;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;

    move-result-object v2

    .line 1077
    iget-object v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;->signingSchemeBlock:Lasg_com/android/apksig/internal/util/Pair;

    invoke-interface {v9, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    move-object v2, v1

    .line 1079
    :goto_1
    iget-boolean v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-eqz v3, :cond_6

    .line 1080
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV3Signature()V

    .line 1082
    invoke-direct {p0, p4}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createV3SignerConfigs(Z)Ljava/util/List;

    move-result-object p4

    .line 1083
    invoke-direct {p0, p4}, Lasg_com/android/apksig/DefaultApkSignerEngine;->processV31SignerConfigs(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 1085
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-lez v4, :cond_4

    .line 1087
    new-instance v4, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    invoke-direct {v4, v0, p2, p3, v3}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;)V

    iget-object v5, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    .line 1090
    invoke-virtual {v4, v5}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    move-result-object v4

    const v5, 0x1b93ad61

    .line 1091
    invoke-virtual {v4, v5}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    move-result-object v4

    .line 1092
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;

    move-result-object v4

    .line 1093
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateApkSignatureSchemeV3BlockAndDigests()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;

    move-result-object v4

    .line 1094
    iget-object v4, v4, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;->signingSchemeBlock:Lasg_com/android/apksig/internal/util/Pair;

    invoke-interface {v9, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1096
    :cond_4
    new-instance v4, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    invoke-direct {v4, v0, p2, p3, p4}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;-><init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Ljava/util/List;)V

    iget-object p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    .line 1098
    invoke-virtual {v4, p2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    move-result-object p2

    const p3, -0xfac9740

    .line 1099
    invoke-virtual {p2, p3}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    move-result-object p2

    if-eqz v3, :cond_5

    .line 1100
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result p3

    if-nez p3, :cond_5

    .line 1103
    invoke-static {v3}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object p3

    new-instance p4, Lasg_com/android/apksig/DefaultApkSignerEngine$$ExternalSyntheticLambda1;

    invoke-direct {p4}, Lasg_com/android/apksig/DefaultApkSignerEngine$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {p3, p4}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;

    move-result-object p3

    .line 1104
    invoke-static {p3}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/IntStream;)Ljava/util/OptionalInt;

    move-result-object p3

    const/16 p4, 0x21

    invoke-static {p3, p4}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;I)I

    move-result p3

    .line 1105
    invoke-virtual {p2, p3}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->setMinSdkVersionForV31(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;

    .line 1108
    :cond_5
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner$Builder;->build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;

    move-result-object p2

    invoke-virtual {p2}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeSigner;->generateApkSignatureSchemeV3BlockAndDigests()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;

    move-result-object p2

    .line 1109
    iget-object p3, p2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;->signingSchemeBlock:Lasg_com/android/apksig/internal/util/Pair;

    invoke-interface {v9, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    move-object p2, v1

    .line 1111
    :goto_2
    invoke-virtual {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isEligibleForSourceStamp()Z

    move-result p3

    if-eqz p3, :cond_b

    .line 1113
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createSourceStampSignerConfig()Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    move-result-object p3

    .line 1114
    new-instance p4, Ljava/util/HashMap;

    invoke-direct {p4}, Ljava/util/HashMap;-><init>()V

    .line 1116
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-eqz v0, :cond_7

    const/4 v0, 0x3

    .line 1118
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object p2, p2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;->digestInfo:Ljava/util/Map;

    .line 1117
    invoke-interface {p4, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1120
    :cond_7
    iget-boolean p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    if-eqz p2, :cond_8

    const/4 p2, 0x2

    .line 1122
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SigningSchemeBlockAndDigests;->digestInfo:Ljava/util/Map;

    .line 1121
    invoke-interface {p4, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1124
    :cond_8
    iget-boolean p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SigningEnabled:Z

    if-eqz p2, :cond_a

    .line 1125
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 1131
    :try_start_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    if-eqz v0, :cond_9

    .line 1132
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$700(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)[B

    move-result-object v0

    goto :goto_3

    :cond_9
    move-object v0, v1

    .line 1134
    :goto_3
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    .line 1135
    invoke-static {v2, v3, v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->generateManifestFile(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;Ljava/util/Map;[B)Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;

    move-result-object v0

    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;->contents:[B

    .line 1142
    sget-object v2, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 1143
    invoke-static {v0}, Lasg_com/android/apksig/apk/ApkUtils;->computeSha256DigestBytes([B)[B

    move-result-object v0

    .line 1142
    invoke-interface {p2, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    .line 1148
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 1147
    invoke-interface {p4, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :catch_0
    move-exception p1

    .line 1145
    new-instance p2, Ljava/lang/RuntimeException;

    const-string p3, "Failed to generate manifest file"

    invoke-direct {p2, p3, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 1150
    :cond_a
    :goto_4
    new-instance p2, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;

    invoke-direct {p2, p3, p4}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;-><init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/Map;)V

    iget-boolean p3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampTimestampEnabled:Z

    .line 1153
    invoke-virtual {p2, p3}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->setSourceStampTimestampEnabled(Z)Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;

    move-result-object p2

    .line 1154
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->build()Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;

    move-result-object p2

    .line 1155
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;->generateSourceStampBlock()Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p2

    invoke-interface {v9, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1159
    :cond_b
    invoke-static {v9}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->generateApkSigningBlock(Ljava/util/List;)[B

    move-result-object p2

    .line 1161
    new-instance p3, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    invoke-direct {p3, p2, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;-><init>([BILasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    iput-object p3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    return-object p3
.end method

.method private processV31SignerConfigs(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "v3SignerConfigs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;"
        }
    .end annotation

    .line 440
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 446
    :cond_0
    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object v0

    new-instance v1, Lasg_com/android/apksig/DefaultApkSignerEngine$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$$ExternalSyntheticLambda0;-><init>()V

    invoke-static {v0, v1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/Stream;Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;

    move-result-object v0

    .line 447
    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/stream/IntStream;)Ljava/util/OptionalInt;

    move-result-object v0

    const/16 v1, 0x1c

    invoke-static {v0, v1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/OptionalInt;I)I

    move-result v0

    .line 448
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 449
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    .line 450
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 451
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    .line 457
    iget v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    const/16 v4, 0x21

    if-lt v3, v4, :cond_1

    iget v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    if-gt v3, v0, :cond_2

    iget v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    if-lt v3, v0, :cond_1

    iget-boolean v3, v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signerTargetsDevRelease:Z

    if-eqz v3, :cond_1

    .line 461
    :cond_2
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 462
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_3
    return-object v1
.end method

.method private processV3Configs(Ljava/util/List;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rawConfigs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;)",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 350
    iget v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    const/16 v1, 0x1c

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 351
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mTargetedSignerConfigs:Ljava/util/List;

    .line 352
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result v2

    if-gt v2, v0, :cond_0

    goto :goto_0

    .line 353
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "The provided targeted signer configs do not cover the SDK range for V3 support; either provide the original signer or ensure a signer targets SDK version "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 359
    :cond_1
    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 364
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    const v6, 0x7fffffff

    const v7, 0x7fffffff

    :goto_1
    if-ltz v4, :cond_a

    .line 365
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    .line 366
    iget-object v9, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    if-eqz v9, :cond_9

    .line 376
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v9

    sub-int/2addr v9, v5

    if-ne v4, v9, :cond_2

    .line 380
    iput v6, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->maxSdkVersion:I

    goto :goto_2

    .line 386
    :cond_2
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v9

    sub-int/2addr v9, v5

    .line 385
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    .line 387
    iget-boolean v10, v9, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signerTargetsDevRelease:Z

    if-eqz v10, :cond_3

    .line 388
    iget v7, v9, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    iput v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->maxSdkVersion:I

    goto :goto_2

    :cond_3
    add-int/lit8 v7, v7, -0x1

    .line 390
    iput v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->maxSdkVersion:I

    .line 393
    :goto_2
    iget v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    const/16 v9, 0x22

    if-ne v7, v9, :cond_4

    const/16 v7, 0x21

    .line 397
    iput v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    .line 398
    iput-boolean v5, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signerTargetsDevRelease:Z

    goto :goto_3

    .line 399
    :cond_4
    iget v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    if-nez v7, :cond_5

    .line 400
    iget-object v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signatureAlgorithms:Ljava/util/List;

    invoke-direct {p0, v7}, Lasg_com/android/apksig/DefaultApkSignerEngine;->getMinSdkFromV3SignatureAlgorithms(Ljava/util/List;)I

    move-result v7

    iput v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    .line 404
    :cond_5
    :goto_3
    iget-object v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/security/cert/X509Certificate;

    .line 405
    iget-object v9, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v9, :cond_6

    iget-object v9, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 406
    invoke-virtual {v9, v7}, Lasg_com/android/apksig/SigningCertificateLineage;->isCertificateLatestInLineage(Ljava/security/cert/X509Certificate;)Z

    move-result v9

    if-nez v9, :cond_6

    .line 407
    iget-object v9, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    invoke-virtual {v9, v7}, Lasg_com/android/apksig/SigningCertificateLineage;->getSubLineage(Ljava/security/cert/X509Certificate;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v7

    iput-object v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 412
    :cond_6
    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 413
    iget v7, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->minSdkVersion:I

    .line 414
    iget-boolean v8, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->signerTargetsDevRelease:Z

    if-eqz v8, :cond_7

    if-ge v7, v0, :cond_8

    goto :goto_4

    :cond_7
    if-gt v7, v0, :cond_8

    goto :goto_4

    :cond_8
    add-int/lit8 v4, v4, -0x1

    goto :goto_1

    .line 369
    :cond_9
    iget-object p1, v8, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;->certificates:Ljava/util/List;

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/security/cert/X509Certificate;

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object p1

    invoke-interface {p1}, Ljava/security/PublicKey;->getAlgorithm()Ljava/lang/String;

    move-result-object p1

    .line 370
    new-instance v0, Ljava/security/InvalidKeyException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported key algorithm "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " is not supported for APK Signature Scheme v3 signing"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    :goto_4
    if-le v7, v1, :cond_c

    .line 420
    iget p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    if-gt v7, p1, :cond_b

    goto :goto_5

    .line 422
    :cond_b
    new-instance p1, Ljava/security/InvalidKeyException;

    const-string v0, "Provided key algorithms not supported on all desired Android SDK versions"

    invoke-direct {p1, v0}, Ljava/security/InvalidKeyException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    :goto_5
    return-object v2
.end method


# virtual methods
.method public close()V
    .locals 2

    const/4 v0, 0x1

    .line 1231
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mClosed:Z

    const/4 v0, 0x0

    .line 1233
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddV1SignatureRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;

    .line 1234
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 1235
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 1236
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggable:Ljava/lang/Boolean;

    .line 1237
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigestRequests:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 1238
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 1239
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 1240
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 1242
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddSigningBlockRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    return-void
.end method

.method public generateSourceStampCertificateDigest()[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    .line 1218
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    invoke-virtual {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 1222
    :try_start_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 1223
    invoke-virtual {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getEncoded()[B

    move-result-object v0

    .line 1222
    invoke-static {v0}, Lasg_com/android/apksig/apk/ApkUtils;->computeSha256DigestBytes([B)[B

    move-result-object v0
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    .line 1225
    new-instance v1, Ljava/security/SignatureException;

    const-string v2, "Failed to encode source stamp certificate"

    invoke-direct {v1, v2, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 1219
    :cond_0
    new-instance v0, Ljava/security/SignatureException;

    const-string v1, "No certificates configured for stamp"

    invoke-direct {v0, v1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public initWith([BLjava/util/Set;)Ljava/util/Set;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "manifestBytes",
            "entryNames"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 612
    new-instance v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;

    invoke-direct {v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;-><init>()V

    .line 614
    invoke-static {p1, p2, v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->parseManifest([BLjava/util/Set;Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$Result;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p1

    .line 615
    iget-object p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    invoke-static {p2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->getJcaMessageDigestAlgorithm(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;)Ljava/lang/String;

    move-result-object p2

    .line 616
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 617
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 618
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->isJarEntryDigestNeededInManifest(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 619
    invoke-direct {p0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isDebuggable(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 624
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/jar/ManifestParser$Section;

    iget v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mMinSdkVersion:I

    const v3, 0x7fffffff

    .line 623
    const-string v4, "-Digest"

    invoke-static {v0, v4, v2, v3}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->getDigestsToVerify(Lasg_com/android/apksig/internal/jar/ManifestParser$Section;Ljava/lang/String;II)Ljava/util/Collection;

    move-result-object v0

    .line 625
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;

    .line 626
    iget-object v3, v2, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;->jcaDigestAlgorithm:Ljava/lang/String;

    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_0

    .line 632
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    iget-object v2, v2, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;->digest:[B

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 636
    :cond_3
    iget-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public inputApkSigningBlock(Lasg_com/android/apksig/util/DataSource;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkSigningBlock"
        }
    .end annotation

    .line 646
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    if-eqz p1, :cond_c

    .line 648
    invoke-interface {p1}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    goto/16 :goto_4

    .line 652
    :cond_0
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOtherSignersSignaturesPreserved:Z

    if-eqz v0, :cond_c

    .line 654
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedSignatureBlocks:Ljava/util/List;

    .line 657
    :try_start_0
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getApkSignatureBlocks(Lasg_com/android/apksig/util/DataSource;)Ljava/util/List;

    move-result-object p1

    .line 658
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/util/Pair;

    .line 659
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const v4, 0x7109871a

    const/4 v5, 0x1

    if-ne v3, v4, :cond_4

    .line 663
    iget-boolean v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    if-eqz v3, :cond_3

    .line 666
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    .line 665
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getApkSignatureBlockSigners([B)Ljava/util/List;

    move-result-object v2

    .line 667
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedV2Signers:Ljava/util/List;

    .line 668
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/util/Pair;

    .line 669
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-direct {p0, v4}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isConfiguredWithSigner(Ljava/util/List;)Z

    move-result v4

    if-nez v4, :cond_2

    .line 670
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedV2Signers:Ljava/util/List;

    invoke-virtual {v3}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x1

    goto :goto_1

    .line 677
    :cond_3
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedSignatureBlocks:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x1

    goto :goto_0

    .line 680
    :cond_4
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const v4, -0xfac9740

    if-ne v3, v4, :cond_8

    .line 686
    iget-boolean v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-eqz v3, :cond_7

    .line 692
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    .line 691
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->getApkSignatureBlockSigners([B)Ljava/util/List;

    move-result-object v2

    .line 693
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-gt v3, v5, :cond_6

    .line 701
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-ne v3, v5, :cond_1

    .line 702
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/util/Pair;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-direct {p0, v2}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isConfiguredWithSigner(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto/16 :goto_0

    .line 703
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "The V3 signature scheme only supports one signer; a request was made to preserve the existing V3 signature, but the engine is configured to sign with a different signer"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 694
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "The provided APK signing block contains "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 695
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " V3 signers; the V3 signature scheme only supports one signer"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 687
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Preserving an existing V3 signature is not supported"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 709
    :cond_8
    sget-object v3, Lasg_com/android/apksig/DefaultApkSignerEngine;->DISCARDED_SIGNATURE_BLOCK_IDS:Ljava/util/Set;

    .line 710
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v4

    .line 709
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 711
    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mPreservedSignatureBlocks:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    .line 719
    :cond_9
    iget-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-eqz p1, :cond_b

    if-nez v1, :cond_a

    goto :goto_2

    .line 720
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Signature scheme V3+ only supports a single signer and cannot be appended to the existing signature scheme blocks"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    :goto_2
    return-void

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_3

    :catch_2
    move-exception p1

    .line 715
    :goto_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unable to parse the provided signing block"

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_c
    :goto_4
    return-void
.end method

.method public inputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .line 743
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 746
    invoke-direct {p0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->getInputJarEntryOutputPolicy(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    move-result-object v0

    .line 747
    sget-object v1, Lasg_com/android/apksig/DefaultApkSignerEngine$1;->$SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy:[I

    invoke-virtual {v0}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_2

    const/4 v2, 0x3

    if-ne v1, v2, :cond_1

    .line 753
    const-string v0, "META-INF/MANIFEST.MF"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 756
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;-><init>(Ljava/lang/String;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 757
    new-instance p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;

    sget-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT_BY_ENGINE:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    invoke-direct {p1, v0, v1}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;-><init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;)V

    return-object p1

    .line 761
    :cond_0
    new-instance p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;

    sget-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT_BY_ENGINE:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    invoke-direct {p1, v0}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;-><init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;)V

    return-object p1

    .line 764
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported output policy: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 751
    :cond_2
    new-instance p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;

    sget-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->OUTPUT:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    invoke-direct {p1, v0}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;-><init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;)V

    return-object p1

    .line 749
    :cond_3
    new-instance p1, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;

    sget-object v0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->SKIP:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    invoke-direct {p1, v0}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;-><init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;)V

    return-object p1
.end method

.method public inputJarEntryRemoved(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .line 845
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 846
    invoke-direct {p0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->getInputJarEntryOutputPolicy(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    move-result-object p1

    return-object p1
.end method

.method public isEligibleForSourceStamp()Z
    .locals 1

    .line 1212
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSourceStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SigningEnabled:Z

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public outputDone()V
    .locals 0

    .line 1168
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 1169
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkV1SigningDoneIfEnabled()V

    .line 1170
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkSigningBlockDoneIfEnabled()V

    return-void
.end method

.method public outputJarEntries()Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 877
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 879
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignaturePending:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 883
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    if-eqz v0, :cond_2

    .line 884
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$400(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 885
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Still waiting to inspect input APK\'s "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 887
    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->getEntryName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 890
    :cond_2
    :goto_0
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigestRequests:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v3, "Still waiting to inspect output APK\'s "

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;

    .line 891
    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;->getEntryName()Ljava/lang/String;

    move-result-object v4

    .line 892
    invoke-static {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;->access$500(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;)Z

    move-result v5

    if-eqz v5, :cond_3

    .line 896
    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    invoke-static {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;->access$600(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;)[B

    move-result-object v2

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 893
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 898
    :cond_4
    invoke-virtual {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isEligibleForSourceStamp()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 899
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    .line 901
    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->getJcaMessageDigestAlgorithm(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;)Ljava/lang/String;

    move-result-object v0

    .line 900
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    .line 902
    invoke-virtual {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->generateSourceStampCertificateDigest()[B

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/security/MessageDigest;->update([B)V

    .line 903
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    const-string v4, "stamp-cert-sha256"

    .line 904
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v0

    .line 903
    invoke-interface {v2, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 906
    :cond_5
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigestRequests:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 908
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 909
    invoke-static {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$400(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_2

    .line 910
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 911
    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->getEntryName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 915
    :cond_7
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 916
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV2SigningEnabled:Z

    if-eqz v0, :cond_8

    const/4 v0, 0x2

    .line 917
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v5, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 919
    :cond_8
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV3SigningEnabled:Z

    if-eqz v0, :cond_9

    const/4 v0, 0x3

    .line 920
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v5, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 923
    :cond_9
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    if-eqz v0, :cond_a

    .line 924
    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$700(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)[B

    move-result-object v0

    goto :goto_3

    :cond_a
    move-object v0, v1

    .line 926
    :goto_3
    invoke-virtual {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isEligibleForSourceStamp()Z

    move-result v2

    if-eqz v2, :cond_b

    .line 927
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    .line 928
    invoke-static {v2, v3, v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->generateManifestFile(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;Ljava/util/Map;[B)Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;

    move-result-object v0

    iget-object v0, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;->contents:[B

    :cond_b
    move-object v6, v0

    .line 936
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkOutputApkNotDebuggableIfDebuggableMustBeRejected()V

    .line 938
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddV1SignatureRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;

    const-string v8, "Failed to generate v1 signature"

    if-eqz v0, :cond_11

    invoke-static {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;->access$800(Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;)Z

    move-result v0

    if-nez v0, :cond_c

    goto/16 :goto_5

    .line 952
    :cond_c
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    .line 953
    invoke-static {v0, v2, v6}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->generateManifestFile(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;Ljava/util/Map;[B)Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;

    move-result-object v0

    .line 955
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    const-string v3, "META-INF/MANIFEST.MF"

    .line 956
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    .line 957
    iget-object v3, v0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;->contents:[B

    invoke-static {v3, v2}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v2

    if-nez v2, :cond_d

    .line 960
    :try_start_0
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignerConfigs:Ljava/util/List;

    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    iget-object v4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mCreatedBy:Ljava/lang/String;

    .line 961
    invoke-static {v2, v3, v5, v4, v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->signManifest(Ljava/util/List;Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;Ljava/util/List;Ljava/lang/String;Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner$OutputManifestFile;)Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :catch_0
    move-exception v0

    .line 968
    new-instance v1, Ljava/security/SignatureException;

    invoke-direct {v1, v8, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 973
    :cond_d
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 975
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_e
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 976
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 977
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    .line 978
    iget-object v5, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    .line 979
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    if-nez v5, :cond_f

    .line 982
    invoke-static {v4, v3}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 985
    :cond_f
    invoke-static {v5}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;->access$700(Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;)[B

    move-result-object v5

    .line 986
    invoke-static {v3, v5}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v5

    if-nez v5, :cond_e

    .line 987
    invoke-static {v4, v3}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 990
    :cond_10
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_12

    return-object v1

    .line 940
    :cond_11
    :goto_5
    :try_start_1
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignerConfigs:Ljava/util/List;

    iget-object v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    iget-object v4, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    iget-object v7, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mCreatedBy:Ljava/lang/String;

    .line 941
    invoke-static/range {v2 .. v7}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->sign(Ljava/util/List;Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;Ljava/util/Map;Ljava/util/List;[BLjava/lang/String;)Ljava/util/List;

    move-result-object v0
    :try_end_1
    .catch Ljava/security/cert/CertificateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 998
    :cond_12
    :goto_6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_13

    const/4 v0, 0x0

    .line 1000
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SignaturePending:Z

    return-object v1

    .line 1004
    :cond_13
    new-instance v2, Ljava/util/ArrayList;

    .line 1005
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1006
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/util/Pair;

    .line 1007
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 1008
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    .line 1009
    new-instance v5, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest$JarEntry;

    invoke-direct {v5, v4, v3}, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest$JarEntry;-><init>(Ljava/lang/String;[B)V

    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1010
    iget-object v5, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    invoke-interface {v5, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    .line 1012
    :cond_14
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;

    invoke-direct {v0, v2, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;-><init>(Ljava/util/List;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mAddV1SignatureRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$OutputJarSignatureRequestImpl;

    return-object v0

    :catch_1
    move-exception v0

    .line 949
    new-instance v1, Ljava/security/SignatureException;

    invoke-direct {v1, v8, v0}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public outputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .line 770
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 771
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV2Signature()V

    .line 773
    invoke-direct {p0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isDebuggable(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 774
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->forgetOutputApkDebuggableStatus()V

    .line 777
    :cond_0
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SigningEnabled:Z

    const/4 v1, 0x0

    if-nez v0, :cond_2

    .line 779
    invoke-direct {p0, p1}, Lasg_com/android/apksig/DefaultApkSignerEngine;->isDebuggable(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 782
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    invoke-direct {v0, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;-><init>(Ljava/lang/String;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    return-object v0

    :cond_1
    return-object v1

    .line 789
    :cond_2
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->isJarEntryDigestNeededInManifest(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 796
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV1Signature()V

    .line 797
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1ContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;

    .line 800
    invoke-static {v2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->getJcaMessageDigestAlgorithm(Lasg_com/android/apksig/internal/apk/v1/DigestAlgorithm;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, p1, v2, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataDigestRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    .line 801
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigestRequests:Ljava/util/Map;

    invoke-interface {v2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 802
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 804
    iget-boolean v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mDebuggableApkPermitted:Z

    if-nez v2, :cond_3

    const-string v2, "AndroidManifest.xml"

    .line 805
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 808
    new-instance v2, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    invoke-direct {v2, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;-><init>(Ljava/lang/String;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    iput-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputAndroidManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    .line 809
    new-instance v3, Lasg_com/android/apksig/DefaultApkSignerEngine$CompoundInspectJarEntryRequest;

    const/4 v4, 0x2

    new-array v4, v4, [Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

    const/4 v5, 0x0

    aput-object v2, v4, v5

    const/4 v2, 0x1

    aput-object v0, v4, v2

    invoke-direct {v3, p1, v4, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$CompoundInspectJarEntryRequest;-><init>(Ljava/lang/String;[Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    return-object v3

    :cond_3
    return-object v0

    .line 816
    :cond_4
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignatureExpectedOutputJarEntryNames:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 819
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV1Signature()V

    .line 821
    const-string v0, "META-INF/MANIFEST.MF"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 822
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    invoke-direct {v0, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;-><init>(Ljava/lang/String;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    .line 823
    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mInputJarManifestEntryDataRequest:Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    goto :goto_0

    .line 828
    :cond_5
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mEmittedSignatureJarEntryData:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 829
    new-instance v0, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;

    invoke-direct {v0, p1, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$GetJarEntryDataRequest;-><init>(Ljava/lang/String;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    move-object v1, v0

    :cond_6
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_7

    .line 834
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    return-object v0

    :cond_8
    return-object v1
.end method

.method public outputJarEntryRemoved(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entryName"
        }
    .end annotation

    .line 851
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->checkNotClosed()V

    .line 852
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV2Signature()V

    .line 853
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mV1SigningEnabled:Z

    if-nez v0, :cond_0

    return-void

    .line 857
    :cond_0
    invoke-static {p1}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeSigner;->isJarEntryDigestNeededInManifest(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 859
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV1Signature()V

    .line 860
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigests:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 861
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputJarEntryDigestRequests:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 862
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mOutputSignatureJarEntryDataRequests:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 866
    :cond_1
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mSignatureExpectedOutputJarEntryNames:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 868
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->invalidateV1Signature()V

    :cond_2
    return-void
.end method

.method public outputZipSections(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "zipEntries",
            "zipCentralDirectory",
            "zipEocd"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 1021
    invoke-direct {p0, p1, p2, p3, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->outputZipSectionsInternal(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Z)Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    move-result-object p1

    return-object p1
.end method

.method public outputZipSections2(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "zipEntries",
            "zipCentralDirectory",
            "zipEocd"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1028
    invoke-direct {p0, p1, p2, p3, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->outputZipSectionsInternal(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Z)Lasg_com/android/apksig/DefaultApkSignerEngine$OutputApkSigningBlockRequestImpl;

    move-result-object p1

    return-object p1
.end method

.method public produceV4Signature(Lasg_com/android/apksig/util/DataSource;Ljava/io/OutputStream;)[B
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "dataSource",
            "sigOutput"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 1200
    :try_start_0
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createV4SignerConfig()Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;

    move-result-object v0

    .line 1202
    invoke-static {p1, v0}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->generateV4Signature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p1

    .line 1203
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/apk/v4/V4Signature;

    invoke-virtual {v0, p2}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeTo(Ljava/io/OutputStream;)V

    .line 1204
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_0

    :catch_2
    move-exception p1

    .line 1206
    :goto_0
    new-instance p2, Ljava/security/SignatureException;

    const-string v0, "V4 signing failed"

    invoke-direct {p2, v0, p1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 1197
    :cond_0
    new-instance p1, Ljava/security/SignatureException;

    const-string p2, "Missing V4 output streams."

    invoke-direct {p1, p2}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "executor"
        }
    .end annotation

    .line 641
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    return-void
.end method

.method public signV4(Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "dataSource",
            "outputFile",
            "ignoreFailures"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/SignatureException;
        }
    .end annotation

    if-nez p2, :cond_1

    if-eqz p3, :cond_0

    return-void

    .line 1180
    :cond_0
    new-instance p1, Ljava/security/SignatureException;

    const-string p2, "Missing V4 output file."

    invoke-direct {p1, p2}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 1183
    :cond_1
    :try_start_0
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine;->createV4SignerConfig()Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;

    move-result-object v0

    .line 1184
    invoke-static {p1, v0, p2}, Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner;->generateV4Signature(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/apk/v4/V4SchemeSigner$SignerConfig;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_0

    :catch_2
    move-exception p1

    :goto_0
    if-eqz p3, :cond_2

    return-void

    .line 1189
    :cond_2
    new-instance p2, Ljava/security/SignatureException;

    const-string p3, "V4 signing failed"

    invoke-direct {p2, p3, p1}, Ljava/security/SignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method
