.class public Lasg_com/android/apksig/ApkSigner$Builder;
.super Ljava/lang/Object;
.source "ApkSigner.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkSigner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private mAlignFileSize:Z

.field private mAlignmentPreserved:Z

.field private mCreatedBy:Ljava/lang/String;

.field private mDebuggableApkPermitted:Z

.field private mForceSourceStampOverwrite:Z

.field private mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

.field private mInputApkFile:Ljava/io/File;

.field private mLibraryPageAlignmentBytes:I

.field private mMinSdkVersion:Ljava/lang/Integer;

.field private mOtherSignersSignaturesPreserved:Z

.field private mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

.field private mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

.field private mOutputApkFile:Ljava/io/File;

.field private mOutputV4File:Ljava/io/File;

.field private mRotationMinSdkVersion:I

.field private mRotationTargetsDevRelease:Z

.field private final mSignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkSigner$SignerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private final mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

.field private mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

.field private mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private mSourceStampTimestampEnabled:Z

.field private mV1SigningEnabled:Z

.field private mV2SigningEnabled:Z

.field private mV3SigningEnabled:Z

.field private mV3SigningExplicitlyDisabled:Z

.field private mV3SigningExplicitlyEnabled:Z

.field private mV4ErrorReportingEnabled:Z

.field private mV4SigningEnabled:Z

.field private mVerityEnabled:Z


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/ApkSignerEngine;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signerEngine"
        }
    .end annotation

    .line 1338
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 1268
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mForceSourceStampOverwrite:Z

    const/4 v1, 0x1

    .line 1269
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampTimestampEnabled:Z

    .line 1270
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV1SigningEnabled:Z

    .line 1271
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV2SigningEnabled:Z

    .line 1272
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    .line 1273
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4SigningEnabled:Z

    .line 1274
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignFileSize:Z

    .line 1275
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mVerityEnabled:Z

    .line 1276
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4ErrorReportingEnabled:Z

    .line 1277
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mDebuggableApkPermitted:Z

    .line 1279
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignmentPreserved:Z

    const/16 v1, 0x4000

    .line 1280
    iput v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mLibraryPageAlignmentBytes:I

    const/16 v1, 0x21

    .line 1283
    iput v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationMinSdkVersion:I

    .line 1284
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationTargetsDevRelease:Z

    .line 1305
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyDisabled:Z

    .line 1306
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyEnabled:Z

    if-eqz p1, :cond_0

    .line 1342
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

    const/4 p1, 0x0

    .line 1343
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerConfigs:Ljava/util/List;

    return-void

    .line 1340
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "signerEngine == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 3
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
            "Lasg_com/android/apksig/ApkSigner$SignerConfig;",
            ">;)V"
        }
    .end annotation

    .line 1318
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 1268
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mForceSourceStampOverwrite:Z

    const/4 v1, 0x1

    .line 1269
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampTimestampEnabled:Z

    .line 1270
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV1SigningEnabled:Z

    .line 1271
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV2SigningEnabled:Z

    .line 1272
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    .line 1273
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4SigningEnabled:Z

    .line 1274
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignFileSize:Z

    .line 1275
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mVerityEnabled:Z

    .line 1276
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4ErrorReportingEnabled:Z

    .line 1277
    iput-boolean v1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mDebuggableApkPermitted:Z

    .line 1279
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignmentPreserved:Z

    const/16 v2, 0x4000

    .line 1280
    iput v2, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mLibraryPageAlignmentBytes:I

    const/16 v2, 0x21

    .line 1283
    iput v2, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationMinSdkVersion:I

    .line 1284
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationTargetsDevRelease:Z

    .line 1305
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyDisabled:Z

    .line 1306
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyEnabled:Z

    .line 1319
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 1322
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, v1, :cond_0

    .line 1326
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    .line 1328
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerConfigs:Ljava/util/List;

    const/4 p1, 0x0

    .line 1329
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

    return-void

    .line 1320
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "At least one signer config must be provided"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private checkInitializedWithoutEngine()V
    .locals 2

    .line 1747
    iget-object v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

    if-nez v0, :cond_0

    return-void

    .line 1748
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Operation is not available when builder initialized with an engine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/ApkSigner;
    .locals 33

    move-object/from16 v0, p0

    .line 1792
    iget-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyDisabled:Z

    if-eqz v1, :cond_1

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyEnabled:Z

    if-nez v2, :cond_0

    goto :goto_0

    .line 1793
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Builder configured to both enable and disable APK Signature Scheme v3 signing"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    const/4 v2, 0x0

    if-eqz v1, :cond_2

    .line 1799
    iput-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    .line 1802
    :cond_2
    iget-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyEnabled:Z

    if-eqz v1, :cond_3

    const/4 v1, 0x1

    .line 1803
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    .line 1808
    :cond_3
    iget-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4SigningEnabled:Z

    if-eqz v1, :cond_5

    iget-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV2SigningEnabled:Z

    if-nez v1, :cond_5

    iget-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    if-nez v1, :cond_5

    .line 1809
    iget-boolean v1, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4ErrorReportingEnabled:Z

    if-nez v1, :cond_4

    .line 1810
    iput-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4SigningEnabled:Z

    goto :goto_1

    .line 1812
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "APK Signature Scheme v4 signing requires at least v2 or v3 signing to be enabled"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 1820
    :cond_5
    :goto_1
    new-instance v1, Lasg_com/android/apksig/ApkSigner;

    move-object v3, v1

    iget-object v4, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerConfigs:Ljava/util/List;

    iget-object v5, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    iget-object v6, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iget-boolean v7, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mForceSourceStampOverwrite:Z

    iget-boolean v8, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampTimestampEnabled:Z

    iget-object v9, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mMinSdkVersion:Ljava/lang/Integer;

    iget v10, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationMinSdkVersion:I

    iget-boolean v11, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationTargetsDevRelease:Z

    iget-boolean v12, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV1SigningEnabled:Z

    iget-boolean v13, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV2SigningEnabled:Z

    iget-boolean v14, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    iget-boolean v15, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4SigningEnabled:Z

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignFileSize:Z

    move/from16 v16, v2

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mVerityEnabled:Z

    move/from16 v17, v2

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4ErrorReportingEnabled:Z

    move/from16 v18, v2

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mDebuggableApkPermitted:Z

    move/from16 v19, v2

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mOtherSignersSignaturesPreserved:Z

    move/from16 v20, v2

    iget-boolean v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignmentPreserved:Z

    move/from16 v21, v2

    iget v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mLibraryPageAlignmentBytes:I

    move/from16 v22, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mCreatedBy:Ljava/lang/String;

    move-object/from16 v23, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

    move-object/from16 v24, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mInputApkFile:Ljava/io/File;

    move-object/from16 v25, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    move-object/from16 v26, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkFile:Ljava/io/File;

    move-object/from16 v27, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

    move-object/from16 v28, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    move-object/from16 v29, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputV4File:Ljava/io/File;

    move-object/from16 v30, v2

    iget-object v2, v0, Lasg_com/android/apksig/ApkSigner$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    move-object/from16 v31, v2

    const/16 v32, 0x0

    invoke-direct/range {v3 .. v32}, Lasg_com/android/apksig/ApkSigner;-><init>(Ljava/util/List;Lasg_com/android/apksig/ApkSigner$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZZLjava/lang/Integer;IZZZZZZZZZZZILjava/lang/String;Lasg_com/android/apksig/ApkSignerEngine;Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/SigningCertificateLineage;Lasg_com/android/apksig/ApkSigner$1;)V

    return-object v1
.end method

.method public setAlignFileSize(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "alignFileSize"
        }
    .end annotation

    .line 1674
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1675
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignFileSize:Z

    return-object p0
.end method

.method public setAlignmentPreserved(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "alignmentPreserved"
        }
    .end annotation

    .line 1774
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mAlignmentPreserved:Z

    return-object p0
.end method

.method public setCreatedBy(Ljava/lang/String;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "createdBy"
        }
    .end annotation

    .line 1738
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1740
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1742
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mCreatedBy:Ljava/lang/String;

    return-object p0
.end method

.method public setDebuggableApkPermitted(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "permitted"
        }
    .end annotation

    .line 1705
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1706
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mDebuggableApkPermitted:Z

    return-object p0
.end method

.method public setForceSourceStampOverwrite(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "force"
        }
    .end annotation

    .line 1368
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mForceSourceStampOverwrite:Z

    return-object p0
.end method

.method public setInputApk(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inputApk"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1404
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    const/4 p1, 0x0

    .line 1405
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mInputApkFile:Ljava/io/File;

    return-object p0

    .line 1402
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "inputApk == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setInputApk(Ljava/io/File;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inputApk"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1390
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mInputApkFile:Ljava/io/File;

    const/4 p1, 0x0

    .line 1391
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    return-object p0

    .line 1388
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "inputApk == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setLibraryPageAlignmentBytes(I)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "libraryPageAlignmentBytes"
        }
    .end annotation

    .line 1783
    iput p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mLibraryPageAlignmentBytes:I

    return-object p0
.end method

.method public setMinSdkVersion(I)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "minSdkVersion"
        }
    .end annotation

    .line 1496
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1497
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mMinSdkVersion:Ljava/lang/Integer;

    return-object p0
.end method

.method public setMinSdkVersionForRotation(I)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "minSdkVersion"
        }
    .end annotation

    .line 1518
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    const/16 v0, 0x21

    if-ge p1, v0, :cond_0

    const/16 p1, 0x1c

    .line 1522
    iput p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationMinSdkVersion:I

    goto :goto_0

    .line 1524
    :cond_0
    iput p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationMinSdkVersion:I

    :goto_0
    return-object p0
.end method

.method public setOtherSignersSignaturesPreserved(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "preserved"
        }
    .end annotation

    .line 1723
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1724
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOtherSignersSignaturesPreserved:Z

    return-object p0
.end method

.method public setOutputApk(Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "outputApkOut",
            "outputApkIn"
        }
    .end annotation

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    const/4 v0, 0x0

    .line 1462
    iput-object v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkFile:Ljava/io/File;

    .line 1463
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

    .line 1464
    iput-object p2, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    return-object p0

    .line 1460
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "outputApkIn == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 1457
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "outputApkOut == null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setOutputApk(Lasg_com/android/apksig/util/ReadableDataSink;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputApk"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1442
    invoke-virtual {p0, p1, p1}, Lasg_com/android/apksig/ApkSigner$Builder;->setOutputApk(Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSigner$Builder;

    move-result-object p1

    return-object p1

    .line 1440
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "outputApk == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setOutputApk(Ljava/io/File;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputApk"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1420
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkFile:Ljava/io/File;

    const/4 p1, 0x0

    .line 1421
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

    .line 1422
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    return-object p0

    .line 1418
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "outputApk == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setRotationTargetsDevRelease(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1548
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1549
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mRotationTargetsDevRelease:Z

    return-object p0
.end method

.method public setSigningCertificateLineage(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signingCertificateLineage"
        }
    .end annotation

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    .line 1761
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    .line 1762
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    :cond_0
    return-object p0
.end method

.method public setSourceStampSignerConfig(Lasg_com/android/apksig/ApkSigner$SignerConfig;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sourceStampSignerConfig"
        }
    .end annotation

    .line 1348
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    return-object p0
.end method

.method public setSourceStampSigningCertificateLineage(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sourceStampSigningCertificateLineage"
        }
    .end annotation

    .line 1358
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object p0
.end method

.method public setSourceStampTimestampEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .line 1377
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mSourceStampTimestampEnabled:Z

    return-object p0
.end method

.method public setV1SigningEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1573
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1574
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV1SigningEnabled:Z

    return-object p0
.end method

.method public setV2SigningEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1597
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1598
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV2SigningEnabled:Z

    return-object p0
.end method

.method public setV3SigningEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1622
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1623
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningEnabled:Z

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    .line 1625
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyEnabled:Z

    goto :goto_0

    .line 1627
    :cond_0
    iput-boolean v0, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV3SigningExplicitlyDisabled:Z

    :goto_0
    return-object p0
.end method

.method public setV4ErrorReportingEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1659
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1660
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4ErrorReportingEnabled:Z

    return-object p0
.end method

.method public setV4SignatureOutputFile(Ljava/io/File;)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "v4SignatureOutputFile"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1476
    iput-object p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mOutputV4File:Ljava/io/File;

    return-object p0

    .line 1474
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "v4HashRootOutputFile == null"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setV4SigningEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1641
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1642
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4SigningEnabled:Z

    .line 1643
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mV4ErrorReportingEnabled:Z

    return-object p0
.end method

.method public setVerityEnabled(Z)Lasg_com/android/apksig/ApkSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1687
    invoke-direct {p0}, Lasg_com/android/apksig/ApkSigner$Builder;->checkInitializedWithoutEngine()V

    .line 1688
    iput-boolean p1, p0, Lasg_com/android/apksig/ApkSigner$Builder;->mVerityEnabled:Z

    return-object p0
.end method
