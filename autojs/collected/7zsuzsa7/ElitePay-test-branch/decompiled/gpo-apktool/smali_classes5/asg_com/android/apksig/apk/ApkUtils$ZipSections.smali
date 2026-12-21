.class public Lasg_com/android/apksig/apk/ApkUtils$ZipSections;
.super Lasg_com/android/apksig/zip/ZipSections;
.source "ApkUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/apk/ApkUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ZipSections"
.end annotation


# direct methods
.method public constructor <init>(JJIJLjava/nio/ByteBuffer;)V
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
            "centralDirectoryOffset",
            "centralDirectorySizeBytes",
            "centralDirectoryRecordCount",
            "eocdOffset",
            "eocd"
        }
    .end annotation

    .line 79
    invoke-direct/range {p0 .. p8}, Lasg_com/android/apksig/zip/ZipSections;-><init>(JJIJLjava/nio/ByteBuffer;)V

    return-void
.end method
