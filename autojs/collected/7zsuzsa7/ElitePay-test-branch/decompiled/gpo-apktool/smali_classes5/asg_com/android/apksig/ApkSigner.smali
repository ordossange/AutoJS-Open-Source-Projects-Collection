.class public Lasg_com/android/apksig/ApkSigner;
.super Ljava/lang/Object;
.source "ApkSigner.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkSigner$SignerConfig;,
        Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;,
        Lasg_com/android/apksig/ApkSigner$Builder;
    }
.end annotation


# static fields
.field private static final ALIGNMENT_ZIP_EXTRA_DATA_FIELD_HEADER_ID:S = -0x26cbs

.field private static final ALIGNMENT_ZIP_EXTRA_DATA_FIELD_MIN_SIZE_BYTES:S = 0x6s

.field private static final ANDROID_FILE_ALIGNMENT_BYTES:S = 0x1000s

.field private static final ANDROID_MANIFEST_ZIP_ENTRY_NAME:Ljava/lang/String; = "AndroidManifest.xml"


# instance fields
.field private final mAlignFileSize:Z

.field private final mAlignmentPreserved:Z

.field private final mCreatedBy:Ljava/lang/String;

.field private final mDebuggableApkPermitted:Z

.field private final mForceSourceStampOverwrite:Z

.field private final mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

.field private final mInputApkFile:Ljava/io/File;

.field private final mLibraryPageAlignmentBytes:I

.field private final mMinSdkVersion:Ljava/lang/Integer;

.field private final mOtherSignersSignaturesPreserved:Z

.field private final mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

.field private final mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

.field private final mOutputApkFile:Ljava/io/File;

.field private final mOutputV4File:Ljava/io/File;

.field private final mRotationMinSdkVersion:I

.field private final mRotationTargetsDevRelease:Z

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

.field private final mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private final mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

.field private final mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private final mSourceStampTimestampEnabled:Z

.field private final mV1SigningEnabled:Z

.field private final mV2SigningEnabled:Z

.field private final mV3SigningEnabled:Z

.field private final mV4ErrorReportingEnabled:Z

.field private final mV4SigningEnabled:Z

.field private final mVerityEnabled:Z


# direct methods
.method private constructor <init>(Ljava/util/List;Lasg_com/android/apksig/ApkSigner$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZZLjava/lang/Integer;IZZZZZZZZZZZILjava/lang/String;Lasg_com/android/apksig/ApkSignerEngine;Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/SigningCertificateLineage;)V
    .locals 2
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
            0x0,
            0x0
        }
        names = {
            "signerConfigs",
            "sourceStampSignerConfig",
            "sourceStampSigningCertificateLineage",
            "forceSourceStampOverwrite",
            "sourceStampTimestampEnabled",
            "minSdkVersion",
            "rotationMinSdkVersion",
            "rotationTargetsDevRelease",
            "v1SigningEnabled",
            "v2SigningEnabled",
            "v3SigningEnabled",
            "v4SigningEnabled",
            "alignFileSize",
            "verityEnabled",
            "v4ErrorReportingEnabled",
            "debuggableApkPermitted",
            "otherSignersSignaturesPreserved",
            "alignmentPreserved",
            "libraryPageAlignmentBytes",
            "createdBy",
            "signerEngine",
            "inputApkFile",
            "inputApkDataSource",
            "outputApkFile",
            "outputApkDataSink",
            "outputApkDataSource",
            "outputV4File",
            "signingCertificateLineage"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkSigner$SignerConfig;",
            ">;",
            "Lasg_com/android/apksig/ApkSigner$SignerConfig;",
            "Lasg_com/android/apksig/SigningCertificateLineage;",
            "ZZ",
            "Ljava/lang/Integer;",
            "IZZZZZZZZZZZI",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/ApkSignerEngine;",
            "Ljava/io/File;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Ljava/io/File;",
            "Lasg_com/android/apksig/util/DataSink;",
            "Lasg_com/android/apksig/util/DataSource;",
            "Ljava/io/File;",
            "Lasg_com/android/apksig/SigningCertificateLineage;",
            ")V"
        }
    .end annotation

    move-object v0, p0

    .line 154
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    .line 156
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mSignerConfigs:Ljava/util/List;

    move-object v1, p2

    .line 157
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    move-object v1, p3

    .line 158
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    move v1, p4

    .line 159
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mForceSourceStampOverwrite:Z

    move v1, p5

    .line 160
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mSourceStampTimestampEnabled:Z

    move-object v1, p6

    .line 161
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mMinSdkVersion:Ljava/lang/Integer;

    move v1, p7

    .line 162
    iput v1, v0, Lasg_com/android/apksig/ApkSigner;->mRotationMinSdkVersion:I

    move v1, p8

    .line 163
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mRotationTargetsDevRelease:Z

    move v1, p9

    .line 164
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mV1SigningEnabled:Z

    move v1, p10

    .line 165
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mV2SigningEnabled:Z

    move v1, p11

    .line 166
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mV3SigningEnabled:Z

    move v1, p12

    .line 167
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mV4SigningEnabled:Z

    move v1, p13

    .line 168
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mAlignFileSize:Z

    move/from16 v1, p14

    .line 169
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mVerityEnabled:Z

    move/from16 v1, p15

    .line 170
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mV4ErrorReportingEnabled:Z

    move/from16 v1, p16

    .line 171
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mDebuggableApkPermitted:Z

    move/from16 v1, p17

    .line 172
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mOtherSignersSignaturesPreserved:Z

    move/from16 v1, p18

    .line 173
    iput-boolean v1, v0, Lasg_com/android/apksig/ApkSigner;->mAlignmentPreserved:Z

    move/from16 v1, p19

    .line 174
    iput v1, v0, Lasg_com/android/apksig/ApkSigner;->mLibraryPageAlignmentBytes:I

    move-object/from16 v1, p20

    .line 175
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mCreatedBy:Ljava/lang/String;

    move-object/from16 v1, p21

    .line 177
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

    move-object/from16 v1, p22

    .line 179
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mInputApkFile:Ljava/io/File;

    move-object/from16 v1, p23

    .line 180
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    move-object/from16 v1, p24

    .line 182
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mOutputApkFile:Ljava/io/File;

    move-object/from16 v1, p25

    .line 183
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

    move-object/from16 v1, p26

    .line 184
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    move-object/from16 v1, p27

    .line 186
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mOutputV4File:Ljava/io/File;

    move-object/from16 v1, p28

    .line 188
    iput-object v1, v0, Lasg_com/android/apksig/ApkSigner;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-void
.end method

.method synthetic constructor <init>(Ljava/util/List;Lasg_com/android/apksig/ApkSigner$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZZLjava/lang/Integer;IZZZZZZZZZZZILjava/lang/String;Lasg_com/android/apksig/ApkSignerEngine;Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/SigningCertificateLineage;Lasg_com/android/apksig/ApkSigner$1;)V
    .locals 0

    .line 72
    invoke-direct/range {p0 .. p28}, Lasg_com/android/apksig/ApkSigner;-><init>(Ljava/util/List;Lasg_com/android/apksig/ApkSigner$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZZLjava/lang/Integer;IZZZZZZZZZZZILjava/lang/String;Lasg_com/android/apksig/ApkSignerEngine;Ljava/io/File;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Lasg_com/android/apksig/SigningCertificateLineage;)V

    return-void
.end method

.method private static createExtraFieldToAlignData(Ljava/nio/ByteBuffer;JI)Ljava/nio/ByteBuffer;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "original",
            "extraStartOffset",
            "dataAlignmentMultiple"
        }
    .end annotation

    const/4 v0, 0x1

    if-gt p3, v0, :cond_0

    return-object p0

    .line 851
    :cond_0
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    add-int/lit8 v0, v0, 0x5

    add-int/2addr v0, p3

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 852
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 859
    :goto_0
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    const/16 v2, -0x26cb

    const/4 v3, 0x4

    if-lt v1, v3, :cond_5

    .line 860
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    .line 861
    invoke-static {p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v4

    .line 862
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v5

    if-le v4, v5, :cond_1

    goto :goto_1

    :cond_1
    if-nez v1, :cond_2

    if-eqz v4, :cond_3

    :cond_2
    if-ne v1, v2, :cond_4

    .line 870
    :cond_3
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->position()I

    move-result v1

    add-int/2addr v1, v4

    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    goto :goto_0

    .line 874
    :cond_4
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->position()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 875
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->limit()I

    move-result v1

    .line 876
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->position()I

    move-result v2

    add-int/2addr v2, v3

    add-int/2addr v2, v4

    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 877
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 878
    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    goto :goto_0

    .line 891
    :cond_5
    :goto_1
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->position()I

    move-result p0

    int-to-long v3, p0

    add-long/2addr p1, v3

    const-wide/16 v3, 0x6

    add-long/2addr p1, v3

    int-to-long v3, p3

    .line 893
    rem-long/2addr p1, v3

    long-to-int p0, p1

    sub-int p0, p3, p0

    rem-int/2addr p0, p3

    .line 896
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    add-int/lit8 p1, p0, 0x2

    .line 897
    invoke-static {v0, p1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    .line 898
    invoke-static {v0, p3}, Lasg_com/android/apksig/internal/zip/ZipUtils;->putUnsignedInt16(Ljava/nio/ByteBuffer;I)V

    .line 899
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->position()I

    move-result p1

    add-int/2addr p1, p0

    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 900
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    return-object v0
.end method

.method private static extractPinPatterns(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "cdRecords",
            "lhfSection"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Lasg_com/android/apksig/util/DataSource;",
            ")",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/Hints$PatternWithRange;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 990
    const-string v0, "assets/com.android.hints.pins.txt"

    .line 991
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkSigner;->findCdRecord(Ljava/util/List;Ljava/lang/String;)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 994
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 999
    :try_start_0
    invoke-interface {p1}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v0

    .line 998
    invoke-static {p1, p0, v0, v1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object p0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1003
    invoke-static {p0}, Lasg_com/android/apksig/Hints;->parsePinPatterns([B)Ljava/util/ArrayList;

    move-result-object p0

    goto :goto_0

    .line 1001
    :catch_0
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Bad "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method private static findCdRecord(Ljava/util/List;Ljava/lang/String;)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "cdRecords",
            "name"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;"
        }
    .end annotation

    .line 957
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 958
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private static fulfillInspectInputJarEntryRequest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/LocalFileRecord;Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "lfhSection",
            "localFileRecord",
            "inspectEntryRequest"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 735
    :try_start_0
    invoke-interface {p2}, Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;->getDataSink()Lasg_com/android/apksig/util/DataSink;

    move-result-object v0

    invoke-virtual {p1, p0, v0}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->outputUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSink;)V
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 739
    invoke-interface {p2}, Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;->done()V

    return-void

    :catch_0
    move-exception p0

    .line 737
    new-instance p2, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Malformed ZIP entry: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method static getAndroidManifestFromApk(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)Ljava/nio/ByteBuffer;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "cdRecords",
            "lhfSection"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Lasg_com/android/apksig/util/DataSource;",
            ")",
            "Ljava/nio/ByteBuffer;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Lasg_com/android/apksig/zip/ZipFormatException;
        }
    .end annotation

    .line 972
    const-string v0, "AndroidManifest.xml"

    .line 973
    invoke-static {p0, v0}, Lasg_com/android/apksig/ApkSigner;->findCdRecord(Ljava/util/List;Ljava/lang/String;)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 980
    invoke-interface {p1}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v0

    .line 979
    invoke-static {p1, p0, v0, v1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object p0

    .line 978
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p0

    return-object p0

    .line 975
    :cond_0
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string p1, "Missing AndroidManifest.xml"

    invoke-direct {p0, p1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private getInputJarEntryDataAlignmentMultiple(Lasg_com/android/apksig/internal/zip/LocalFileRecord;)I
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entry"
        }
    .end annotation

    .line 802
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->isDataCompressed()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    .line 808
    :cond_0
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getExtra()Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 809
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result v1

    const/4 v2, 0x4

    if-eqz v1, :cond_4

    .line 810
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 815
    :goto_0
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    if-lt v1, v2, :cond_4

    .line 816
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    .line 817
    invoke-static {v0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result v3

    .line 818
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v4

    if-le v3, v4, :cond_1

    goto :goto_1

    :cond_1
    const/16 v4, -0x26cb

    if-eq v1, v4, :cond_2

    .line 824
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->position()I

    move-result v1

    add-int/2addr v1, v3

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    goto :goto_0

    :cond_2
    const/4 v1, 0x2

    if-ge v3, v1, :cond_3

    goto :goto_1

    .line 836
    :cond_3
    invoke-static {v0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->getUnsignedInt16(Ljava/nio/ByteBuffer;)I

    move-result p1

    return p1

    .line 841
    :cond_4
    :goto_1
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, ".so"

    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget v2, p0, Lasg_com/android/apksig/ApkSigner;->mLibraryPageAlignmentBytes:I

    :cond_5
    return v2
.end method

.method private static getMinSdkVersionFromApk(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "cdRecords",
            "lhfSection"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;",
            "Lasg_com/android/apksig/util/DataSource;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/MinSdkVersionException;
        }
    .end annotation

    .line 1017
    :try_start_0
    invoke-static {p0, p1}, Lasg_com/android/apksig/ApkSigner;->getAndroidManifestFromApk(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)Ljava/nio/ByteBuffer;

    move-result-object p0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1022
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->getMinSdkVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I

    move-result p0

    return p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    .line 1019
    :goto_0
    new-instance p1, Lasg_com/android/apksig/apk/MinSdkVersionException;

    const-string v0, "Failed to determine APK\'s minimum supported Android platform version"

    invoke-direct {p1, v0, p0}, Lasg_com/android/apksig/apk/MinSdkVersionException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method private static getZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/nio/ByteBuffer;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "apk",
            "apkSections"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 908
    invoke-virtual {p1}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectorySizeBytes()J

    move-result-wide v0

    const-wide/32 v2, 0x7fffffff

    cmp-long v4, v0, v2

    if-gtz v4, :cond_0

    .line 912
    invoke-virtual {p1}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v2

    long-to-int p1, v0

    .line 913
    invoke-interface {p0, v2, v3, p1}, Lasg_com/android/apksig/util/DataSource;->getByteBuffer(JI)Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 914
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    return-object p0

    .line 910
    :cond_0
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "ZIP Central Directory too large: "

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static outputDataToOutputApk(Ljava/lang/String;[BJLjava/util/List;IILasg_com/android/apksig/util/DataSink;)J
    .locals 23
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "entryName",
            "uncompressedData",
            "localFileHeaderOffset",
            "outputCdRecords",
            "lastModifiedTimeForNewEntries",
            "lastModifiedDateForNewEntries",
            "outputApkOut"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[BJ",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;II",
            "Lasg_com/android/apksig/util/DataSink;",
            ")J"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p1

    .line 705
    invoke-static/range {p1 .. p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-static {v1}, Lasg_com/android/apksig/internal/zip/ZipUtils;->deflate(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/internal/zip/ZipUtils$DeflateResult;

    move-result-object v1

    .line 706
    iget-object v11, v1, Lasg_com/android/apksig/internal/zip/ZipUtils$DeflateResult;->output:[B

    .line 707
    iget-wide v14, v1, Lasg_com/android/apksig/internal/zip/ZipUtils$DeflateResult;->inputCrc32:J

    .line 708
    array-length v1, v0

    int-to-long v8, v1

    move-object/from16 v2, p0

    move/from16 v3, p5

    move/from16 v4, p6

    move-object v5, v11

    move-wide v6, v14

    move-object/from16 v10, p7

    .line 709
    invoke-static/range {v2 .. v10}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->outputRecordWithDeflateCompressedData(Ljava/lang/String;II[BJJLasg_com/android/apksig/util/DataSink;)J

    move-result-wide v1

    .line 717
    array-length v3, v11

    int-to-long v3, v3

    array-length v0, v0

    int-to-long v5, v0

    move-object/from16 v12, p0

    move/from16 v13, p5

    move-wide v7, v14

    move/from16 v14, p6

    move-wide v15, v7

    move-wide/from16 v17, v3

    move-wide/from16 v19, v5

    move-wide/from16 v21, p2

    .line 718
    invoke-static/range {v12 .. v22}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->createWithDeflateCompressedData(Ljava/lang/String;IIJJJJ)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    move-result-object v0

    move-object/from16 v3, p4

    .line 717
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-wide v1
.end method

.method private outputInputJarEntryLfhRecord(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/LocalFileRecord;Lasg_com/android/apksig/util/DataSink;J)Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "inputLfhSection",
            "inputRecord",
            "outputLfhSection",
            "outputOffset"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 758
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getStartOffsetInArchive()J

    move-result-wide v0

    cmp-long v2, v0, p4

    if-nez v2, :cond_0

    .line 759
    iget-boolean v2, p0, Lasg_com/android/apksig/ApkSigner;->mAlignmentPreserved:Z

    if-eqz v2, :cond_0

    .line 761
    new-instance p4, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;

    .line 762
    invoke-virtual {p2, p1, p3}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->outputRecord(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSink;)J

    move-result-wide v0

    .line 763
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getDataStartOffsetInRecord()I

    move-result p1

    int-to-long p1, p1

    invoke-direct {p4, v0, v1, p1, p2}, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;-><init>(JJ)V

    return-object p4

    .line 765
    :cond_0
    invoke-direct {p0, p2}, Lasg_com/android/apksig/ApkSigner;->getInputJarEntryDataAlignmentMultiple(Lasg_com/android/apksig/internal/zip/LocalFileRecord;)I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_3

    int-to-long v3, v2

    .line 766
    rem-long v5, v0, v3

    rem-long v7, p4, v3

    cmp-long v9, v5, v7

    if-nez v9, :cond_1

    iget-boolean v5, p0, Lasg_com/android/apksig/ApkSigner;->mAlignmentPreserved:Z

    if-eqz v5, :cond_1

    goto :goto_0

    .line 775
    :cond_1
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getDataStartOffsetInRecord()I

    move-result v5

    int-to-long v5, v5

    add-long/2addr v0, v5

    .line 776
    rem-long/2addr v0, v3

    const-wide/16 v3, 0x0

    cmp-long v5, v0, v3

    if-eqz v5, :cond_2

    iget-boolean v0, p0, Lasg_com/android/apksig/ApkSigner;->mAlignmentPreserved:Z

    if-eqz v0, :cond_2

    .line 779
    new-instance p4, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;

    .line 780
    invoke-virtual {p2, p1, p3}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->outputRecord(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSink;)J

    move-result-wide v0

    .line 781
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getDataStartOffsetInRecord()I

    move-result p1

    int-to-long p1, p1

    invoke-direct {p4, v0, v1, p1, p2}, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;-><init>(JJ)V

    return-object p4

    .line 788
    :cond_2
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getExtra()Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 789
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getExtraFieldStartOffsetInsideRecord()I

    move-result v1

    int-to-long v3, v1

    add-long/2addr p4, v3

    .line 787
    invoke-static {v0, p4, p5, v2}, Lasg_com/android/apksig/ApkSigner;->createExtraFieldToAlignData(Ljava/nio/ByteBuffer;JI)Ljava/nio/ByteBuffer;

    move-result-object p4

    .line 792
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getDataStartOffsetInRecord()I

    move-result p5

    int-to-long v0, p5

    .line 793
    invoke-virtual {p4}, Ljava/nio/ByteBuffer;->remaining()I

    move-result p5

    int-to-long v2, p5

    add-long/2addr v0, v2

    .line 794
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getExtra()Ljava/nio/ByteBuffer;

    move-result-object p5

    invoke-virtual {p5}, Ljava/nio/ByteBuffer;->remaining()I

    move-result p5

    int-to-long v2, p5

    sub-long/2addr v0, v2

    .line 795
    new-instance p5, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;

    .line 796
    invoke-virtual {p2, p1, p4, p3}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->outputRecordWithModifiedExtra(Lasg_com/android/apksig/util/DataSource;Ljava/nio/ByteBuffer;Lasg_com/android/apksig/util/DataSink;)J

    move-result-wide p1

    invoke-direct {p5, p1, p2, v0, v1}, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;-><init>(JJ)V

    return-object p5

    .line 770
    :cond_3
    :goto_0
    new-instance p4, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;

    .line 771
    invoke-virtual {p2, p1, p3}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->outputRecord(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSink;)J

    move-result-wide v0

    .line 772
    invoke-virtual {p2}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getDataStartOffsetInRecord()I

    move-result p1

    int-to-long p1, p1

    invoke-direct {p4, v0, v1, p1, p2}, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;-><init>(JJ)V

    return-object p4
.end method

.method private static parseZipCentralDirectory(Ljava/nio/ByteBuffer;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "cd",
            "apkSections"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "Lasg_com/android/apksig/apk/ApkUtils$ZipSections;",
            ")",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 920
    invoke-virtual {p1}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v0

    .line 921
    invoke-virtual {p1}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryRecordCount()I

    move-result p1

    .line 922
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 923
    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3, p1}, Ljava/util/HashSet;-><init>(I)V

    const/4 v4, 0x0

    :goto_0
    if-ge v4, p1, :cond_1

    .line 926
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->position()I

    move-result v5

    .line 928
    :try_start_0
    invoke-static {p0}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getRecord(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    move-result-object v5
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 937
    invoke-virtual {v5}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v6

    .line 938
    invoke-interface {v3, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 942
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 939
    :cond_0
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Multiple ZIP entries with the same name: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_0
    move-exception p0

    .line 930
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Malformed ZIP Central Directory record #"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " at file offset "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    int-to-long v3, v5

    add-long/2addr v0, v3

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 944
    :cond_1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->hasRemaining()Z

    move-result p1

    if-nez p1, :cond_2

    return-object v2

    .line 945
    :cond_2
    new-instance p1, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unused space at the end of ZIP Central Directory: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 947
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " bytes starting at file offset "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 949
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->position()I

    move-result p0

    int-to-long v3, p0

    add-long/2addr v0, v3

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private static requestOutputEntryInspection(Lasg_com/android/apksig/ApkSignerEngine;Ljava/lang/String;[B)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "signerEngine",
            "entryName",
            "uncompressedData"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 688
    invoke-interface {p0, p1}, Lasg_com/android/apksig/ApkSignerEngine;->outputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 690
    invoke-interface {p0}, Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;->getDataSink()Lasg_com/android/apksig/util/DataSink;

    move-result-object p1

    const/4 v0, 0x0

    array-length v1, p2

    invoke-interface {p1, p2, v0, v1}, Lasg_com/android/apksig/util/DataSink;->consume([BII)V

    .line 692
    invoke-interface {p0}, Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;->done()V

    :cond_0
    return-void
.end method

.method private sign(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;)V
    .locals 31
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "inputApk",
            "outputApkOut",
            "outputApkIn"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v0, p1

    move-object/from16 v15, p2

    move-object/from16 v14, p3

    .line 256
    :try_start_0
    invoke-static/range {p1 .. p1}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v13
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_4

    const-wide/16 v1, -0x1

    .line 264
    :try_start_1
    invoke-static {v0, v13}, Lasg_com/android/apksig/apk/ApkUtils;->findApkSigningBlock(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;

    move-result-object v4

    .line 265
    invoke-virtual {v4}, Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;->getStartOffset()J

    move-result-wide v5
    :try_end_1
    .catch Lasg_com/android/apksig/apk/ApkSigningBlockNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 266
    :try_start_2
    invoke-virtual {v4}, Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;->getContents()Lasg_com/android/apksig/util/DataSource;

    move-result-object v4
    :try_end_2
    .catch Lasg_com/android/apksig/apk/ApkSigningBlockNotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :catch_0
    nop

    goto :goto_0

    :catch_1
    nop

    move-wide v5, v1

    :goto_0
    const/4 v4, 0x0

    :goto_1
    cmp-long v8, v5, v1

    if-eqz v8, :cond_0

    goto :goto_2

    .line 277
    :cond_0
    invoke-virtual {v13}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v5

    :goto_2
    const-wide/16 v10, 0x0

    .line 273
    invoke-interface {v0, v10, v11, v5, v6}, Lasg_com/android/apksig/util/DataSource;->slice(JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object v8

    .line 280
    invoke-static {v0, v13}, Lasg_com/android/apksig/ApkSigner;->getZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 282
    invoke-static {v0, v13}, Lasg_com/android/apksig/ApkSigner;->parseZipCentralDirectory(Ljava/nio/ByteBuffer;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/List;

    move-result-object v9

    .line 285
    invoke-static {v9, v8}, Lasg_com/android/apksig/ApkSigner;->extractPinPatterns(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)Ljava/util/List;

    move-result-object v12

    if-nez v12, :cond_1

    const/4 v6, 0x0

    goto :goto_3

    .line 286
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object v6, v0

    .line 290
    :goto_3
    iget-object v0, v7, Lasg_com/android/apksig/ApkSigner;->mSignerEngine:Lasg_com/android/apksig/ApkSignerEngine;

    if-eqz v0, :cond_2

    move-object v10, v0

    move-object/from16 v19, v6

    goto/16 :goto_6

    .line 296
    :cond_2
    iget-object v0, v7, Lasg_com/android/apksig/ApkSigner;->mMinSdkVersion:Ljava/lang/Integer;

    if-eqz v0, :cond_3

    .line 298
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_4

    .line 301
    :cond_3
    invoke-static {v9, v8}, Lasg_com/android/apksig/ApkSigner;->getMinSdkVersionFromApk(Ljava/util/List;Lasg_com/android/apksig/util/DataSource;)I

    move-result v0

    .line 303
    :goto_4
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, v7, Lasg_com/android/apksig/ApkSigner;->mSignerConfigs:Ljava/util/List;

    .line 304
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 305
    iget-object v2, v7, Lasg_com/android/apksig/ApkSigner;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lasg_com/android/apksig/ApkSigner$SignerConfig;

    .line 306
    new-instance v3, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    .line 308
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getName()Ljava/lang/String;

    move-result-object v10

    .line 309
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getKeyConfig()Lasg_com/android/apksig/KeyConfig;

    move-result-object v11

    move-object/from16 p1, v2

    .line 310
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v2

    move-object/from16 v19, v6

    .line 311
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getDeterministicDsaSigning()Z

    move-result v6

    invoke-direct {v3, v10, v11, v2, v6}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;-><init>(Ljava/lang/String;Lasg_com/android/apksig/KeyConfig;Ljava/util/List;Z)V

    .line 312
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getMinSdkVersion()I

    move-result v2

    .line 314
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v5

    if-lez v2, :cond_4

    .line 316
    invoke-virtual {v3, v5, v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->setLineageForMinSdkVersion(Lasg_com/android/apksig/SigningCertificateLineage;I)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    .line 319
    :cond_4
    invoke-virtual {v3}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->build()Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, p1

    move-object/from16 v6, v19

    const-wide/16 v10, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v19, v6

    .line 321
    new-instance v2, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    invoke-direct {v2, v1, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;-><init>(Ljava/util/List;I)V

    iget-boolean v0, v7, Lasg_com/android/apksig/ApkSigner;->mV1SigningEnabled:Z

    .line 323
    invoke-virtual {v2, v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setV1SigningEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mV2SigningEnabled:Z

    .line 324
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setV2SigningEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mV3SigningEnabled:Z

    .line 325
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setV3SigningEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mVerityEnabled:Z

    .line 326
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setVerityEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mDebuggableApkPermitted:Z

    .line 327
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setDebuggableApkPermitted(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mOtherSignersSignaturesPreserved:Z

    .line 328
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setOtherSignersSignaturesPreserved(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-object v1, v7, Lasg_com/android/apksig/ApkSigner;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 329
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setSigningCertificateLineage(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget v1, v7, Lasg_com/android/apksig/ApkSigner;->mRotationMinSdkVersion:I

    .line 330
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setMinSdkVersionForRotation(I)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mRotationTargetsDevRelease:Z

    .line 331
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setRotationTargetsDevRelease(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    move-result-object v0

    .line 332
    iget-object v1, v7, Lasg_com/android/apksig/ApkSigner;->mCreatedBy:Ljava/lang/String;

    if-eqz v1, :cond_6

    .line 333
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setCreatedBy(Ljava/lang/String;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    .line 335
    :cond_6
    iget-object v1, v7, Lasg_com/android/apksig/ApkSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    if-eqz v1, :cond_7

    .line 336
    new-instance v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    .line 338
    invoke-virtual {v1}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getName()Ljava/lang/String;

    move-result-object v1

    iget-object v3, v7, Lasg_com/android/apksig/ApkSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    .line 339
    invoke-virtual {v3}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getKeyConfig()Lasg_com/android/apksig/KeyConfig;

    move-result-object v3

    iget-object v5, v7, Lasg_com/android/apksig/ApkSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    .line 340
    invoke-virtual {v5}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v5

    iget-object v6, v7, Lasg_com/android/apksig/ApkSigner;->mSourceStampSignerConfig:Lasg_com/android/apksig/ApkSigner$SignerConfig;

    .line 341
    invoke-virtual {v6}, Lasg_com/android/apksig/ApkSigner$SignerConfig;->getDeterministicDsaSigning()Z

    move-result v6

    invoke-direct {v2, v1, v3, v5, v6}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;-><init>(Ljava/lang/String;Lasg_com/android/apksig/KeyConfig;Ljava/util/List;Z)V

    .line 342
    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->build()Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    move-result-object v1

    .line 336
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setStampSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    .line 343
    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mSourceStampTimestampEnabled:Z

    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setSourceStampTimestampEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    .line 345
    :cond_7
    iget-object v1, v7, Lasg_com/android/apksig/ApkSigner;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v1, :cond_8

    .line 346
    invoke-virtual {v0, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setSourceStampSigningCertificateLineage(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;

    .line 349
    :cond_8
    invoke-virtual {v0}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->build()Lasg_com/android/apksig/DefaultApkSignerEngine;

    move-result-object v0

    move-object v10, v0

    :goto_6
    if-eqz v4, :cond_9

    .line 354
    invoke-interface {v10, v4}, Lasg_com/android/apksig/ApkSignerEngine;->inputApkSigningBlock(Lasg_com/android/apksig/util/DataSource;)V

    .line 361
    :cond_9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 363
    sget-object v1, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR:Ljava/util/Comparator;

    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 371
    new-instance v11, Ljava/util/HashMap;

    .line 372
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v11, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 373
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v20

    const-wide/16 v1, 0x0

    const/4 v3, -0x1

    const/4 v4, -0x1

    const/4 v5, 0x0

    const-wide/16 v21, 0x0

    :goto_7
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const-string v6, "stamp-cert-sha256"

    if-eqz v0, :cond_19

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v15, v0

    check-cast v15, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 374
    invoke-virtual {v15}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v0

    move/from16 v23, v3

    .line 375
    const-string v3, "pinlist.meta"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    :goto_8
    move-object/from16 v15, p2

    move/from16 v3, v23

    goto :goto_7

    .line 378
    :cond_a
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    .line 382
    :try_start_3
    invoke-interface {v8}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v5

    .line 381
    invoke-static {v8, v15, v5, v6}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object v5
    :try_end_3
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_8

    .line 384
    :catch_2
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v1, "Bad source stamp entry"

    invoke-direct {v0, v1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 389
    :cond_b
    invoke-interface {v10, v0}, Lasg_com/android/apksig/ApkSignerEngine;->inputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;

    move-result-object v6

    .line 391
    sget-object v3, Lasg_com/android/apksig/ApkSigner$1;->$SwitchMap$asg_com$android$apksig$ApkSignerEngine$InputJarEntryInstructions$OutputPolicy:[I

    invoke-virtual {v6}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->getOutputPolicy()Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    move-result-object v24

    invoke-virtual/range {v24 .. v24}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;->ordinal()I

    move-result v24

    aget v3, v3, v24

    move-object/from16 v24, v0

    const/4 v0, 0x1

    if-eq v3, v0, :cond_e

    const/4 v0, 0x2

    if-eq v3, v0, :cond_d

    const/4 v0, 0x3

    if-ne v3, v0, :cond_c

    goto :goto_9

    .line 400
    :cond_c
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown output policy: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 401
    invoke-virtual {v6}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->getOutputPolicy()Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    :goto_9
    const/16 v25, 0x0

    goto :goto_a

    :cond_e
    const/16 v25, 0x1

    .line 404
    :goto_a
    invoke-virtual {v15}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getLocalFileHeaderOffset()J

    move-result-wide v26

    cmp-long v0, v26, v1

    if-lez v0, :cond_f

    sub-long v28, v26, v1

    move-object/from16 v3, v24

    move-object v0, v8

    move-object v7, v3

    move v14, v4

    move-object/from16 v24, v13

    move/from16 v13, v23

    move-wide/from16 v3, v28

    move-object/from16 v30, v5

    move-object/from16 v5, p2

    .line 410
    invoke-interface/range {v0 .. v5}, Lasg_com/android/apksig/util/DataSource;->feed(JJLasg_com/android/apksig/util/DataSink;)V

    add-long v21, v21, v28

    move-wide/from16 v1, v26

    goto :goto_b

    :cond_f
    move v14, v4

    move-object/from16 v30, v5

    move-object/from16 v7, v24

    move-object/from16 v24, v13

    move/from16 v13, v23

    .line 418
    :goto_b
    :try_start_4
    invoke-interface {v8}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v3

    .line 417
    invoke-static {v8, v15, v3, v4}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getRecord(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)Lasg_com/android/apksig/internal/zip/LocalFileRecord;

    move-result-object v0
    :try_end_4
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_4 .. :try_end_4} :catch_3

    .line 422
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getSize()J

    move-result-wide v3

    add-long v26, v1, v3

    .line 425
    invoke-virtual {v6}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->getInspectJarEntryRequest()Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

    move-result-object v1

    if-eqz v1, :cond_10

    .line 427
    invoke-static {v8, v0, v1}, Lasg_com/android/apksig/ApkSigner;->fulfillInspectInputJarEntryRequest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/LocalFileRecord;Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;)V

    :cond_10
    if-eqz v25, :cond_18

    .line 434
    invoke-virtual {v15}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getLastModificationDate()I

    move-result v3

    .line 435
    invoke-virtual {v15}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getLastModificationTime()I

    move-result v4

    const/4 v5, -0x1

    if-eq v13, v5, :cond_11

    if-gt v3, v13, :cond_11

    if-ne v3, v13, :cond_12

    if-le v4, v14, :cond_12

    :cond_11
    move v13, v3

    move v14, v4

    .line 444
    :cond_12
    invoke-interface {v10, v7}, Lasg_com/android/apksig/ApkSignerEngine;->outputJarEntry(Ljava/lang/String;)Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

    move-result-object v1

    if-eqz v1, :cond_13

    .line 446
    invoke-static {v8, v0, v1}, Lasg_com/android/apksig/ApkSigner;->fulfillInspectInputJarEntryRequest(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/LocalFileRecord;Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;)V

    :cond_13
    move-object/from16 v1, p0

    move-object v2, v8

    move-object v3, v0

    move-wide/from16 v28, v21

    move-object/from16 v4, p2

    move/from16 p1, v14

    move-object/from16 v14, v19

    move-object/from16 v19, v10

    const/4 v10, -0x1

    move-wide/from16 v5, v28

    .line 453
    invoke-direct/range {v1 .. v6}, Lasg_com/android/apksig/ApkSigner;->outputInputJarEntryLfhRecord(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/LocalFileRecord;Lasg_com/android/apksig/util/DataSink;J)Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;

    move-result-object v1

    .line 458
    iget-wide v2, v1, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;->outputBytes:J

    move-wide/from16 v4, v28

    add-long/2addr v2, v4

    move-object/from16 v23, v11

    .line 459
    iget-wide v10, v1, Lasg_com/android/apksig/ApkSigner$OutputSizeAndDataOffset;->dataOffsetBytes:J

    add-long/2addr v10, v4

    if-eqz v12, :cond_16

    .line 464
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/16 v16, 0x0

    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lasg_com/android/apksig/Hints$PatternWithRange;

    move-object/from16 v21, v1

    .line 465
    invoke-virtual {v15}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Lasg_com/android/apksig/Hints$PatternWithRange;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    move-result v1

    if-eqz v1, :cond_14

    .line 466
    new-instance v1, Lasg_com/android/apksig/Hints$ByteRange;

    invoke-direct {v1, v10, v11, v2, v3}, Lasg_com/android/apksig/Hints$ByteRange;-><init>(JJ)V

    .line 469
    invoke-virtual {v6, v1}, Lasg_com/android/apksig/Hints$PatternWithRange;->ClampToAbsoluteByteRange(Lasg_com/android/apksig/Hints$ByteRange;)Lasg_com/android/apksig/Hints$ByteRange;

    move-result-object v1

    if-eqz v1, :cond_14

    .line 472
    invoke-interface {v14, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/16 v16, 0x1

    :cond_14
    move-object/from16 v1, v21

    goto :goto_c

    :cond_15
    if-eqz v16, :cond_16

    .line 477
    new-instance v1, Lasg_com/android/apksig/Hints$ByteRange;

    invoke-direct {v1, v4, v5, v10, v11}, Lasg_com/android/apksig/Hints$ByteRange;-><init>(JJ)V

    invoke-interface {v14, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 484
    :cond_16
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getStartOffsetInArchive()J

    move-result-wide v0

    cmp-long v6, v4, v0

    if-nez v6, :cond_17

    goto :goto_d

    .line 488
    :cond_17
    invoke-virtual {v15, v4, v5}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->createWithModifiedLocalFileHeaderOffset(J)Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    move-result-object v15

    :goto_d
    move-object/from16 v10, v23

    .line 491
    invoke-interface {v10, v7, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move/from16 v4, p1

    move-wide/from16 v21, v2

    goto :goto_e

    :cond_18
    move v7, v14

    move-object/from16 v14, v19

    move-wide/from16 v4, v21

    move-object/from16 v19, v10

    move-object v10, v11

    move v4, v7

    :goto_e
    move v3, v13

    move-object/from16 v7, p0

    move-object/from16 v15, p2

    move-object v11, v10

    move-object/from16 v10, v19

    move-object/from16 v13, v24

    move-wide/from16 v1, v26

    move-object/from16 v5, v30

    move-object/from16 v19, v14

    move-object/from16 v14, p3

    goto/16 :goto_7

    :catch_3
    move-exception v0

    .line 420
    new-instance v1, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Malformed ZIP entry: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_19
    move v7, v4

    move-object/from16 v30, v5

    move-object/from16 v24, v13

    move-object/from16 v14, v19

    move v13, v3

    move-object/from16 v19, v10

    move-object v10, v11

    .line 494
    invoke-interface {v8}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v3

    cmp-long v0, v1, v3

    if-gez v0, :cond_1a

    sub-long v11, v3, v1

    move-object v0, v8

    move-wide v3, v11

    move-object/from16 v5, p2

    .line 500
    invoke-interface/range {v0 .. v5}, Lasg_com/android/apksig/util/DataSource;->feed(JJLasg_com/android/apksig/util/DataSink;)V

    add-long v21, v21, v11

    .line 507
    :cond_1a
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, 0xa

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 508
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1b
    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 509
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v2

    .line 510
    invoke-interface {v10, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    if-eqz v2, :cond_1b

    .line 512
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_1c
    const/4 v2, -0x1

    if-ne v13, v2, :cond_1d

    const/16 v3, 0x3a21

    const/4 v4, 0x0

    goto :goto_10

    :cond_1d
    move v4, v7

    move v3, v13

    .line 524
    :goto_10
    invoke-interface/range {v19 .. v19}, Lasg_com/android/apksig/ApkSignerEngine;->isEligibleForSourceStamp()Z

    move-result v1

    if-eqz v1, :cond_20

    .line 525
    invoke-interface/range {v19 .. v19}, Lasg_com/android/apksig/ApkSignerEngine;->generateSourceStampCertificateDigest()[B

    move-result-object v9

    move-object/from16 v7, p0

    .line 526
    iget-boolean v1, v7, Lasg_com/android/apksig/ApkSigner;->mForceSourceStampOverwrite:Z

    if-nez v1, :cond_1f

    move-object/from16 v5, v30

    if-eqz v5, :cond_1f

    .line 528
    invoke-static {v9, v5}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-eqz v1, :cond_1e

    goto :goto_11

    .line 539
    :cond_1e
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v6, v1, v2

    .line 540
    const-string v2, "Cannot generate SourceStamp. APK contains an existing entry with the name: %s, and it is different than the provided source stamp certificate"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1f
    :goto_11
    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 529
    const-string v8, "stamp-cert-sha256"

    move-object/from16 v15, v19

    const-wide/16 v5, 0x0

    move-wide/from16 v10, v21

    move-object v12, v0

    move-object/from16 v16, v24

    move v13, v4

    move-object/from16 v1, p3

    move-object v2, v14

    move v14, v3

    move-object v5, v15

    const/4 v6, 0x0

    const/16 v19, 0x1

    move-object/from16 v15, p2

    .line 530
    invoke-static/range {v8 .. v15}, Lasg_com/android/apksig/ApkSigner;->outputDataToOutputApk(Ljava/lang/String;[BJLjava/util/List;IILasg_com/android/apksig/util/DataSink;)J

    move-result-wide v8

    add-long v21, v21, v8

    goto :goto_12

    :cond_20
    move-object/from16 v7, p0

    move-object/from16 v1, p3

    move-object v2, v14

    move-object/from16 v5, v19

    move-object/from16 v16, v24

    const/4 v6, 0x0

    const/16 v19, 0x1

    :goto_12
    move-wide/from16 v14, v21

    if-eqz v2, :cond_21

    .line 554
    new-instance v8, Lasg_com/android/apksig/Hints$ByteRange;

    const-wide v9, 0x7fffffffffffffffL

    invoke-direct {v8, v14, v15, v9, v10}, Lasg_com/android/apksig/Hints$ByteRange;-><init>(JJ)V

    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 556
    invoke-static {v2}, Lasg_com/android/apksig/Hints;->encodeByteRangeList(Ljava/util/List;)[B

    move-result-object v9

    .line 558
    const-string v8, "pinlist.meta"

    invoke-static {v5, v8, v9}, Lasg_com/android/apksig/ApkSigner;->requestOutputEntryInspection(Lasg_com/android/apksig/ApkSignerEngine;Ljava/lang/String;[B)V

    move-wide v10, v14

    move-object v12, v0

    move v13, v4

    move-wide/from16 v21, v14

    move v14, v3

    move-object/from16 v15, p2

    .line 560
    invoke-static/range {v8 .. v15}, Lasg_com/android/apksig/ApkSigner;->outputDataToOutputApk(Ljava/lang/String;[BJLjava/util/List;IILasg_com/android/apksig/util/DataSink;)J

    move-result-wide v8

    add-long v14, v21, v8

    goto :goto_13

    :cond_21
    move-wide/from16 v21, v14

    .line 573
    :goto_13
    invoke-interface {v5}, Lasg_com/android/apksig/ApkSignerEngine;->outputJarEntries()Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest;

    move-result-object v2

    if-eqz v2, :cond_23

    .line 576
    invoke-interface {v2}, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest;->getAdditionalJarEntries()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v20

    move-wide/from16 v21, v14

    :goto_14
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_22

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest$JarEntry;

    .line 577
    invoke-virtual {v8}, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest$JarEntry;->getName()Ljava/lang/String;

    move-result-object v9

    .line 578
    invoke-virtual {v8}, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest$JarEntry;->getData()[B

    move-result-object v10

    .line 580
    invoke-static {v5, v9, v10}, Lasg_com/android/apksig/ApkSigner;->requestOutputEntryInspection(Lasg_com/android/apksig/ApkSignerEngine;Ljava/lang/String;[B)V

    move-object v8, v9

    move-object v9, v10

    move-wide/from16 v10, v21

    move-object v12, v0

    move v13, v4

    move v14, v3

    move-object/from16 v15, p2

    .line 582
    invoke-static/range {v8 .. v15}, Lasg_com/android/apksig/ApkSigner;->outputDataToOutputApk(Ljava/lang/String;[BJLjava/util/List;IILasg_com/android/apksig/util/DataSink;)J

    move-result-wide v8

    add-long v21, v21, v8

    goto :goto_14

    .line 591
    :cond_22
    invoke-interface {v2}, Lasg_com/android/apksig/ApkSignerEngine$OutputJarSignatureRequest;->done()V

    move-wide/from16 v14, v21

    .line 596
    :cond_23
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const-wide/16 v10, 0x0

    :goto_15
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_24

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 597
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getSize()I

    move-result v3

    int-to-long v3, v3

    add-long/2addr v10, v3

    goto :goto_15

    :cond_24
    const-wide/32 v2, 0x7fffffff

    cmp-long v4, v10, v2

    if-gtz v4, :cond_29

    long-to-int v2, v10

    .line 605
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    .line 606
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_25

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 607
    invoke-virtual {v4, v2}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->copyTo(Ljava/nio/ByteBuffer;)V

    goto :goto_16

    .line 609
    :cond_25
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 610
    new-instance v3, Lasg_com/android/apksig/internal/util/ByteBufferDataSource;

    invoke-direct {v3, v2}, Lasg_com/android/apksig/internal/util/ByteBufferDataSource;-><init>(Ljava/nio/ByteBuffer;)V

    .line 612
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v9

    .line 620
    invoke-virtual/range {v16 .. v16}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipEndOfCentralDirectory()Ljava/nio/ByteBuffer;

    move-result-object v8

    .line 622
    invoke-interface {v3}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v10

    move-wide v12, v14

    .line 619
    invoke-static/range {v8 .. v13}, Lasg_com/android/apksig/internal/zip/EocdRecord;->createWithModifiedCentralDirectoryInfo(Ljava/nio/ByteBuffer;IJJ)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 632
    invoke-static {v0}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/util/DataSource;

    move-result-object v4

    .line 629
    invoke-interface {v5, v1, v3, v4}, Lasg_com/android/apksig/ApkSignerEngine;->outputZipSections2(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;

    move-result-object v4

    if-eqz v4, :cond_27

    .line 635
    invoke-interface {v4}, Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;->getPaddingSizeBeforeApkSigningBlock()I

    move-result v8

    .line 636
    invoke-interface {v4}, Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;->getApkSigningBlock()[B

    move-result-object v9

    .line 637
    invoke-interface {v4}, Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;->done()V

    .line 641
    invoke-interface {v3}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v10

    add-long/2addr v10, v14

    int-to-long v12, v8

    add-long/2addr v10, v12

    array-length v4, v9

    int-to-long v6, v4

    add-long/2addr v10, v6

    .line 644
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v4

    int-to-long v6, v4

    add-long/2addr v10, v6

    move-object/from16 v6, p0

    .line 645
    iget-boolean v4, v6, Lasg_com/android/apksig/ApkSigner;->mAlignFileSize:Z

    if-eqz v4, :cond_26

    const-wide/16 v20, 0x1000

    rem-long v10, v10, v20

    const-wide/16 v17, 0x0

    cmp-long v4, v10, v17

    if-eqz v4, :cond_26

    sub-long v9, v20, v10

    long-to-int v4, v9

    .line 652
    invoke-static {v0, v4}, Lasg_com/android/apksig/internal/zip/EocdRecord;->createWithPaddedComment(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 655
    new-instance v4, Lasg_com/android/apksig/internal/util/ByteBufferDataSource;

    invoke-direct {v4, v2}, Lasg_com/android/apksig/internal/util/ByteBufferDataSource;-><init>(Ljava/nio/ByteBuffer;)V

    .line 659
    invoke-static {v0}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/util/DataSource;

    move-result-object v2

    .line 656
    invoke-interface {v5, v1, v4, v2}, Lasg_com/android/apksig/ApkSignerEngine;->outputZipSections2(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;

    move-result-object v2

    .line 660
    invoke-interface {v2}, Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;->getApkSigningBlock()[B

    move-result-object v9

    .line 661
    invoke-interface {v2}, Lasg_com/android/apksig/ApkSignerEngine$OutputApkSigningBlockRequest2;->done()V

    .line 664
    :cond_26
    invoke-static {v8}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    move-object/from16 v7, p2

    invoke-interface {v7, v2}, Lasg_com/android/apksig/util/DataSink;->consume(Ljava/nio/ByteBuffer;)V

    .line 665
    array-length v2, v9

    const/4 v4, 0x0

    invoke-interface {v7, v9, v4, v2}, Lasg_com/android/apksig/util/DataSink;->consume([BII)V

    add-long/2addr v14, v12

    .line 666
    array-length v2, v9

    int-to-long v8, v2

    add-long/2addr v14, v8

    invoke-static {v0, v14, v15}, Lasg_com/android/apksig/internal/zip/ZipUtils;->setZipEocdCentralDirectoryOffset(Ljava/nio/ByteBuffer;J)V

    goto :goto_17

    :cond_27
    move-object v6, v7

    move-object/from16 v7, p2

    :goto_17
    move-object v8, v0

    const-wide/16 v9, 0x0

    .line 672
    invoke-interface {v3}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v11

    move-object v0, v3

    move-object v13, v1

    move-wide v1, v9

    move-wide v3, v11

    move-object v9, v5

    move-object/from16 v5, p2

    invoke-interface/range {v0 .. v5}, Lasg_com/android/apksig/util/DataSource;->feed(JJLasg_com/android/apksig/util/DataSink;)V

    .line 673
    invoke-interface {v7, v8}, Lasg_com/android/apksig/util/DataSink;->consume(Ljava/nio/ByteBuffer;)V

    .line 674
    invoke-interface {v9}, Lasg_com/android/apksig/ApkSignerEngine;->outputDone()V

    .line 677
    iget-boolean v0, v6, Lasg_com/android/apksig/ApkSigner;->mV4SigningEnabled:Z

    if-eqz v0, :cond_28

    .line 678
    iget-object v0, v6, Lasg_com/android/apksig/ApkSigner;->mOutputV4File:Ljava/io/File;

    iget-boolean v1, v6, Lasg_com/android/apksig/ApkSigner;->mV4ErrorReportingEnabled:Z

    xor-int/lit8 v1, v1, 0x1

    invoke-interface {v9, v13, v0, v1}, Lasg_com/android/apksig/ApkSignerEngine;->signV4(Lasg_com/android/apksig/util/DataSource;Ljava/io/File;Z)V

    :cond_28
    return-void

    :cond_29
    move-object v6, v7

    .line 600
    new-instance v0, Ljava/io/IOException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Output ZIP Central Directory too large: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " bytes"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_4
    move-exception v0

    move-object v6, v7

    move-object v1, v0

    .line 258
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v2, "Malformed APK: not a ZIP archive"

    invoke-direct {v0, v2, v1}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method


# virtual methods
.method public sign()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/security/NoSuchAlgorithmException;,
            Ljava/security/InvalidKeyException;,
            Ljava/security/SignatureException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 210
    :try_start_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkSigner;->mInputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    if-eqz v1, :cond_0

    move-object v2, v1

    move-object v1, v0

    goto :goto_0

    .line 212
    :cond_0
    iget-object v1, p0, Lasg_com/android/apksig/ApkSigner;->mInputApkFile:Ljava/io/File;

    if-eqz v1, :cond_6

    .line 213
    new-instance v1, Ljava/io/RandomAccessFile;

    iget-object v2, p0, Lasg_com/android/apksig/ApkSigner;->mInputApkFile:Ljava/io/File;

    const-string v3, "r"

    invoke-direct {v1, v2, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 215
    :try_start_1
    invoke-static {v1}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/io/RandomAccessFile;)Lasg_com/android/apksig/util/DataSource;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 224
    :goto_0
    :try_start_2
    iget-object v3, p0, Lasg_com/android/apksig/ApkSigner;->mOutputApkDataSink:Lasg_com/android/apksig/util/DataSink;

    if-eqz v3, :cond_1

    .line 226
    iget-object v4, p0, Lasg_com/android/apksig/ApkSigner;->mOutputApkDataSource:Lasg_com/android/apksig/util/DataSource;

    goto :goto_1

    .line 227
    :cond_1
    iget-object v3, p0, Lasg_com/android/apksig/ApkSigner;->mOutputApkFile:Ljava/io/File;

    if-eqz v3, :cond_4

    .line 228
    new-instance v3, Ljava/io/RandomAccessFile;

    iget-object v4, p0, Lasg_com/android/apksig/ApkSigner;->mOutputApkFile:Ljava/io/File;

    const-string v5, "rw"

    invoke-direct {v3, v4, v5}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const-wide/16 v4, 0x0

    .line 230
    :try_start_3
    invoke-virtual {v3, v4, v5}, Ljava/io/RandomAccessFile;->setLength(J)V

    .line 231
    invoke-static {v3}, Lasg_com/android/apksig/util/DataSinks;->asDataSink(Ljava/io/RandomAccessFile;)Lasg_com/android/apksig/util/DataSink;

    move-result-object v0

    .line 232
    invoke-static {v3}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/io/RandomAccessFile;)Lasg_com/android/apksig/util/DataSource;

    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-object v6, v3

    move-object v3, v0

    move-object v0, v6

    .line 237
    :goto_1
    :try_start_4
    invoke-direct {p0, v2, v3, v4}, Lasg_com/android/apksig/ApkSigner;->sign(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/util/DataSink;Lasg_com/android/apksig/util/DataSource;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-eqz v0, :cond_2

    .line 240
    :try_start_5
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :cond_2
    if-eqz v1, :cond_3

    .line 245
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    :cond_3
    return-void

    :catchall_0
    move-exception v2

    move-object v0, v3

    goto :goto_2

    .line 234
    :cond_4
    :try_start_6
    new-instance v2, Ljava/lang/IllegalStateException;

    const-string v3, "Output APK not specified"

    invoke-direct {v2, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :catchall_1
    move-exception v2

    :goto_2
    if-eqz v0, :cond_5

    .line 240
    :try_start_7
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 242
    :cond_5
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :catchall_2
    move-exception v0

    goto :goto_3

    .line 217
    :cond_6
    :try_start_8
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Input APK not specified"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception v1

    move-object v6, v1

    move-object v1, v0

    move-object v0, v6

    :goto_3
    if-eqz v1, :cond_7

    .line 245
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 247
    :cond_7
    throw v0
.end method
