.class public abstract Lasg_com/android/apksig/apk/ApkUtils;
.super Ljava/lang/Object;
.source "ApkUtils.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/apk/ApkUtils$ZipSections;,
        Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;,
        Lasg_com/android/apksig/apk/ApkUtils$CodenamesLazyInitializer;
    }
.end annotation


# static fields
.field public static final ANDROID_MANIFEST_ZIP_ENTRY_NAME:Ljava/lang/String; = "AndroidManifest.xml"

.field private static final DEBUGGABLE_ATTR_ID:I = 0x101000f

.field private static final MANIFEST_ELEMENT_TAG:Ljava/lang/String; = "manifest"

.field private static final MIN_SDK_VERSION_ATTR_ID:I = 0x101020c

.field public static final SOURCE_STAMP_CERTIFICATE_HASH_ZIP_ENTRY_NAME:Ljava/lang/String; = "stamp-cert-sha256"

.field private static final TARGET_SANDBOX_VERSION_ATTR_ID:I = 0x101054c

.field private static final TARGET_SDK_VERSION_ATTR_ID:I = 0x1010270

.field private static final USES_SDK_ELEMENT_TAG:Ljava/lang/String; = "uses-sdk"

.field private static final VERSION_CODE_ATTR_ID:I = 0x101021b

.field private static final VERSION_CODE_MAJOR_ATTR_ID:I = 0x1010576


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 50
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static computeSha256DigestBytes([B)[B
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "data"
        }
    .end annotation

    .line 668
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtilsLite;->computeSha256DigestBytes([B)[B

    move-result-object p0

    return-object p0
.end method

.method public static findApkSigningBlock(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;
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
            Lasg_com/android/apksig/apk/ApkFormatException;,
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkSigningBlockNotFoundException;
        }
    .end annotation

    .line 124
    :try_start_0
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 128
    invoke-static {p0, v0}, Lasg_com/android/apksig/apk/ApkUtils;->findApkSigningBlock(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;

    move-result-object p0

    return-object p0

    :catch_0
    move-exception p0

    .line 126
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v1, "Malformed APK: not a ZIP archive"

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static findApkSigningBlock(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;
    .locals 2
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
            Ljava/io/IOException;,
            Lasg_com/android/apksig/apk/ApkSigningBlockNotFoundException;
        }
    .end annotation

    .line 142
    invoke-static {p0, p1}, Lasg_com/android/apksig/apk/ApkUtilsLite;->findApkSigningBlock(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/zip/ZipSections;)Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;

    move-result-object p0

    .line 144
    new-instance p1, Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;

    invoke-virtual {p0}, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;->getStartOffset()J

    move-result-wide v0

    invoke-virtual {p0}, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;->getContents()Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    invoke-direct {p1, v0, v1, p0}, Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;-><init>(JLasg_com/android/apksig/util/DataSource;)V

    return-object p1
.end method

.method public static findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;
    .locals 10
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
            Lasg_com/android/apksig/zip/ZipFormatException;
        }
    .end annotation

    .line 60
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtilsLite;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/zip/ZipSections;

    move-result-object p0

    .line 61
    new-instance v9, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    .line 62
    invoke-virtual {p0}, Lasg_com/android/apksig/zip/ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v1

    .line 63
    invoke-virtual {p0}, Lasg_com/android/apksig/zip/ZipSections;->getZipCentralDirectorySizeBytes()J

    move-result-wide v3

    .line 64
    invoke-virtual {p0}, Lasg_com/android/apksig/zip/ZipSections;->getZipCentralDirectoryRecordCount()I

    move-result v5

    .line 65
    invoke-virtual {p0}, Lasg_com/android/apksig/zip/ZipSections;->getZipEndOfCentralDirectoryOffset()J

    move-result-wide v6

    .line 66
    invoke-virtual {p0}, Lasg_com/android/apksig/zip/ZipSections;->getZipEndOfCentralDirectory()Ljava/nio/ByteBuffer;

    move-result-object v8

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;-><init>(JJIJLjava/nio/ByteBuffer;)V

    return-object v9
.end method

.method public static getAndroidManifest(Lasg_com/android/apksig/util/DataSource;)Ljava/nio/ByteBuffer;
    .locals 5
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

    .line 173
    :try_start_0
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->findZipSections(Lasg_com/android/apksig/util/DataSource;)Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    move-result-object v0
    :try_end_0
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_0 .. :try_end_0} :catch_1

    .line 178
    invoke-static {p0, v0}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;->parseZipCentralDirectory(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;)Ljava/util/List;

    move-result-object v1

    .line 180
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;

    .line 181
    const-string v3, "AndroidManifest.xml"

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    const-wide/16 v3, 0x0

    .line 189
    invoke-virtual {v0}, Lasg_com/android/apksig/apk/ApkUtils$ZipSections;->getZipCentralDirectoryOffset()J

    move-result-wide v0

    invoke-interface {p0, v3, v4, v0, v1}, Lasg_com/android/apksig/util/DataSource;->slice(JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    .line 194
    :try_start_1
    invoke-interface {p0}, Lasg_com/android/apksig/util/DataSource;->size()J

    move-result-wide v0

    .line 193
    invoke-static {p0, v2, v0, v1}, Lasg_com/android/apksig/internal/zip/LocalFileRecord;->getUncompressedData(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/internal/zip/CentralDirectoryRecord;J)[B

    move-result-object p0

    .line 192
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p0
    :try_end_1
    .catch Lasg_com/android/apksig/zip/ZipFormatException; {:try_start_1 .. :try_end_1} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 196
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v1, "Failed to read AndroidManifest.xml"

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 187
    :cond_2
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v0, "Missing AndroidManifest.xml"

    invoke-direct {p0, v0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_1
    move-exception p0

    .line 175
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v1, "Not a valid ZIP archive"

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static getAttributeValueFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "androidManifestContents",
            "elementName",
            "attributeId"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 628
    const-string v0, " under element "

    const-string v1, "0x%08X"

    if-eqz p1, :cond_5

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 632
    :try_start_0
    new-instance v4, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;

    invoke-direct {v4, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;-><init>(Ljava/nio/ByteBuffer;)V

    .line 633
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getEventType()I

    move-result p0

    :goto_0
    const/4 v5, 0x2

    if-eq p0, v5, :cond_4

    const/4 v6, 0x3

    if-ne p0, v6, :cond_3

    .line 636
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    const/4 p0, 0x0

    .line 637
    :goto_1
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeCount()I

    move-result v6

    if-ge p0, v6, :cond_3

    .line 638
    invoke-virtual {v4, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeNameResourceId(I)I

    move-result v6

    if-ne v6, p2, :cond_2

    .line 639
    invoke-virtual {v4, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeValueType(I)I

    move-result v6

    if-eq v6, v3, :cond_1

    if-ne v6, v5, :cond_0

    goto :goto_2

    .line 645
    :cond_0
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Unsupported value type, "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, ", for attribute "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 648
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v3, [Ljava/lang/Object;

    aput-object v5, v6, v2

    .line 647
    invoke-static {v1, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 643
    :cond_1
    :goto_2
    invoke-virtual {v4, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeIntValue(I)I

    move-result p0

    return p0

    :cond_2
    add-int/lit8 p0, p0, 0x1

    goto :goto_1

    .line 654
    :cond_3
    invoke-virtual {v4}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->next()I

    move-result p0

    goto :goto_0

    .line 656
    :cond_4
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Failed to determine APK\'s "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " attribute "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 658
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v3, [Ljava/lang/Object;

    aput-object v5, v6, v2

    invoke-static {v1, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " value"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_0
    .catch Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser$XmlParserException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p0

    .line 660
    new-instance v4, Lasg_com/android/apksig/apk/ApkFormatException;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Unable to determine value for attribute "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 662
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    new-array v3, v3, [Ljava/lang/Object;

    aput-object p2, v3, v2

    .line 661
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "; malformed binary resource: AndroidManifest.xml"

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v4, p1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4

    .line 629
    :cond_5
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "elementName cannot be null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static getDebuggableFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)Z
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 414
    :try_start_0
    new-instance v0, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;-><init>(Ljava/nio/ByteBuffer;)V

    .line 415
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getEventType()I

    move-result p0

    :goto_0
    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eq p0, v1, :cond_8

    const/4 v3, 0x3

    if-ne p0, v3, :cond_7

    .line 418
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getDepth()I

    move-result p0

    if-ne p0, v1, :cond_7

    const-string p0, "application"

    .line 419
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_7

    .line 420
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getNamespace()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_7

    const/4 p0, 0x0

    .line 421
    :goto_1
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeCount()I

    move-result v4

    if-ge p0, v4, :cond_6

    .line 422
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeNameResourceId(I)I

    move-result v4

    const v5, 0x101000f

    if-ne v4, v5, :cond_5

    .line 423
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeValueType(I)I

    move-result v4

    const/4 v5, 0x1

    if-eq v4, v5, :cond_2

    if-eq v4, v1, :cond_2

    if-eq v4, v3, :cond_1

    const/4 v1, 0x4

    if-ne v4, v1, :cond_0

    goto :goto_2

    .line 447
    :cond_0
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v0, "Unable to determine whether APK is debuggable: AndroidManifest.xml\'s android:debuggable attribute uses unsupported value type. Only boolean, string and int values are supported."

    invoke-direct {p0, v0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 439
    :cond_1
    new-instance p0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v0, "Unable to determine whether APK is debuggable: AndroidManifest.xml\'s android:debuggable attribute references a resource. References are not supported for security reasons. Only constant boolean, string and int values are supported."

    invoke-direct {p0, v0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 428
    :cond_2
    :goto_2
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeStringValue(I)Ljava/lang/String;

    move-result-object p0

    .line 429
    const-string v0, "true"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "TRUE"

    .line 430
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "1"

    .line 431
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_4

    :cond_3
    const/4 v2, 0x1

    :cond_4
    return v2

    :cond_5
    add-int/lit8 p0, p0, 0x1

    goto :goto_1

    :cond_6
    return v2

    .line 459
    :cond_7
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->next()I

    move-result p0
    :try_end_0
    .catch Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser$XmlParserException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_8
    return v2

    :catch_0
    move-exception p0

    .line 465
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v1, "Unable to determine whether APK is debuggable: malformed binary resource: AndroidManifest.xml"

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static getLongVersionCodeFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)J
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 604
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->getVersionCodeFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I

    move-result v0

    .line 607
    :try_start_0
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 608
    const-string v1, "manifest"

    const v2, 0x1010576

    invoke-static {p0, v1, v2}, Lasg_com/android/apksig/apk/ApkUtils;->getAttributeValueFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I

    move-result p0
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    int-to-long v1, p0

    goto :goto_0

    :catch_0
    const-wide/16 v1, 0x0

    :goto_0
    const/16 p0, 0x20

    shl-long/2addr v1, p0

    int-to-long v3, v0

    or-long v0, v1, v3

    return-wide v0
.end method

.method static getMinSdkVersionForCodename(Ljava/lang/String;)I
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "codename"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/CodenameMinSdkVersionException;
        }
    .end annotation

    .line 356
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x20

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    :goto_0
    const/16 v1, 0x41

    if-lt v0, v1, :cond_3

    const/16 v1, 0x5a

    if-gt v0, v1, :cond_3

    .line 361
    invoke-static {}, Lasg_com/android/apksig/apk/ApkUtils$CodenamesLazyInitializer;->access$100()[Lasg_com/android/apksig/internal/util/Pair;

    move-result-object p0

    .line 365
    invoke-static {v0}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v1

    .line 366
    invoke-static {}, Lasg_com/android/apksig/apk/ApkUtils$CodenamesLazyInitializer;->access$200()Ljava/util/Comparator;

    move-result-object v2

    .line 363
    invoke-static {p0, v1, v2}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)I

    move-result v1

    if-ltz v1, :cond_1

    .line 369
    aget-object p0, p0, v1

    invoke-virtual {p0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    :cond_1
    rsub-int/lit8 v2, v1, -0x1

    if-nez v2, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    rsub-int/lit8 v1, v1, -0x2

    .line 381
    aget-object p0, p0, v1

    .line 383
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Character;

    invoke-virtual {v1}, Ljava/lang/Character;->charValue()C

    move-result v1

    .line 384
    invoke-virtual {p0}, Lasg_com/android/apksig/internal/util/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    sub-int/2addr v0, v1

    add-int/2addr p0, v0

    return p0

    .line 389
    :cond_3
    new-instance v0, Lasg_com/android/apksig/apk/CodenameMinSdkVersionException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unable to determine APK\'s minimum supported Android platform version : Unsupported codename in AndroidManifest.xml\'s minSdkVersion: \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/CodenameMinSdkVersionException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw v0
.end method

.method public static getMinSdkVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/MinSdkVersionException;
        }
    .end annotation

    .line 258
    :try_start_0
    new-instance v0, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;-><init>(Ljava/nio/ByteBuffer;)V

    .line 259
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getEventType()I

    move-result p0

    const/4 v1, 0x1

    const/4 v2, 0x1

    :goto_0
    const/4 v3, 0x2

    if-eq p0, v3, :cond_5

    const/4 v4, 0x3

    if-ne p0, v4, :cond_4

    .line 262
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getDepth()I

    move-result p0

    if-ne p0, v3, :cond_4

    const-string p0, "uses-sdk"

    .line 263
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_4

    .line 264
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getNamespace()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_4

    const/4 p0, 0x0

    .line 267
    :goto_1
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeCount()I

    move-result v4

    if-ge p0, v4, :cond_3

    .line 268
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeNameResourceId(I)I

    move-result v4

    const v5, 0x101020c

    if-ne v4, v5, :cond_2

    .line 269
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeValueType(I)I

    move-result v4

    if-eq v4, v1, :cond_1

    if-ne v4, v3, :cond_0

    .line 272
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeIntValue(I)I

    move-result p0

    goto :goto_2

    .line 280
    :cond_0
    new-instance p0, Lasg_com/android/apksig/apk/MinSdkVersionException;

    const-string v0, "Unable to determine APK\'s minimum supported Android: unsupported value type in AndroidManifest.xml\'s minSdkVersion. Only integer values supported."

    invoke-direct {p0, v0}, Lasg_com/android/apksig/apk/MinSdkVersionException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 277
    :cond_1
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeStringValue(I)Ljava/lang/String;

    move-result-object p0

    .line 276
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->getMinSdkVersionForCodename(Ljava/lang/String;)I

    move-result p0

    goto :goto_2

    :cond_2
    add-int/lit8 p0, p0, 0x1

    goto :goto_1

    :cond_3
    const/4 p0, 0x1

    .line 290
    :goto_2
    invoke-static {v2, p0}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 292
    :cond_4
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->next()I

    move-result p0
    :try_end_0
    .catch Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser$XmlParserException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_5
    return v2

    :catch_0
    move-exception p0

    .line 297
    new-instance v0, Lasg_com/android/apksig/apk/MinSdkVersionException;

    const-string v1, "Unable to determine APK\'s minimum supported Android platform version: malformed binary resource: AndroidManifest.xml"

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/MinSdkVersionException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static getPackageNameFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 489
    :try_start_0
    new-instance v0, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;-><init>(Ljava/nio/ByteBuffer;)V

    .line 490
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getEventType()I

    move-result p0

    :goto_0
    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eq p0, v1, :cond_3

    const/4 v1, 0x3

    if-ne p0, v1, :cond_2

    .line 493
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getDepth()I

    move-result p0

    const/4 v1, 0x1

    if-ne p0, v1, :cond_2

    const-string p0, "manifest"

    .line 494
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    .line 495
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getNamespace()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_2

    const/4 p0, 0x0

    .line 496
    :goto_1
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeCount()I

    move-result v1

    if-ge p0, v1, :cond_1

    .line 497
    const-string v1, "package"

    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeName(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 498
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getNamespace()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 499
    invoke-virtual {v0, p0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->getAttributeStringValue(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    add-int/lit8 p0, p0, 0x1

    goto :goto_1

    :cond_1
    return-object v2

    .line 505
    :cond_2
    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser;->next()I

    move-result p0
    :try_end_0
    .catch Lasg_com/android/apksig/internal/apk/AndroidBinXmlParser$XmlParserException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_3
    return-object v2

    :catch_0
    move-exception p0

    .line 511
    new-instance v0, Lasg_com/android/apksig/apk/ApkFormatException;

    const-string v1, "Unable to determine APK package name: malformed binary resource: AndroidManifest.xml"

    invoke-direct {v0, v1, p0}, Lasg_com/android/apksig/apk/ApkFormatException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static getTargetSandboxVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .line 531
    :try_start_0
    const-string v0, "manifest"

    const v1, 0x101054c

    invoke-static {p0, v0, v1}, Lasg_com/android/apksig/apk/ApkUtils;->getAttributeValueFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I

    move-result p0
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    const/4 p0, 0x1

    return p0
.end method

.method public static getTargetSdkVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .line 555
    :try_start_0
    const-string v0, "uses-sdk"

    const v1, 0x1010270

    invoke-static {p0, v0, v1}, Lasg_com/android/apksig/apk/ApkUtils;->getAttributeValueFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I

    move-result p0
    :try_end_0
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    .line 561
    :catch_0
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 563
    :try_start_1
    invoke-static {p0}, Lasg_com/android/apksig/apk/ApkUtils;->getMinSdkVersionFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I

    move-result p0
    :try_end_1
    .catch Lasg_com/android/apksig/apk/ApkFormatException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    const/4 p0, 0x1

    :goto_0
    return p0
.end method

.method public static getVersionCodeFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "androidManifestContents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/apk/ApkFormatException;
        }
    .end annotation

    .line 584
    const-string v0, "manifest"

    const v1, 0x101021b

    invoke-static {p0, v0, v1}, Lasg_com/android/apksig/apk/ApkUtils;->getAttributeValueFromBinaryAndroidManifest(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method public static setZipEocdCentralDirectoryOffset(Ljava/nio/ByteBuffer;J)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "zipEndOfCentralDirectory",
            "offset"
        }
    .end annotation

    .line 94
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 95
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 96
    invoke-static {p0, p1, p2}, Lasg_com/android/apksig/internal/zip/ZipUtils;->setZipEocdCentralDirectoryOffset(Ljava/nio/ByteBuffer;J)V

    return-void
.end method

.method public static updateZipEocdCommentLen(Ljava/nio/ByteBuffer;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "zipEndOfCentralDirectory"
        }
    .end annotation

    .line 105
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object p0

    .line 106
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 107
    invoke-static {p0}, Lasg_com/android/apksig/internal/zip/ZipUtils;->updateZipEocdCommentLen(Ljava/nio/ByteBuffer;)V

    return-void
.end method
