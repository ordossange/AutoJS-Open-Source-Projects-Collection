.class public abstract Lasg_com/android/apksig/util/DataSources;
.super Ljava/lang/Object;
.source "DataSources.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static asDataSource(Ljava/io/RandomAccessFile;)Lasg_com/android/apksig/util/DataSource;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "file"
        }
    .end annotation

    .line 48
    invoke-virtual {p0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/nio/channels/FileChannel;)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    return-object p0
.end method

.method public static asDataSource(Ljava/io/RandomAccessFile;JJ)Lasg_com/android/apksig/util/DataSource;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "file",
            "offset",
            "size"
        }
    .end annotation

    .line 56
    invoke-virtual {p0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object p0

    invoke-static {p0, p1, p2, p3, p4}, Lasg_com/android/apksig/util/DataSources;->asDataSource(Ljava/nio/channels/FileChannel;JJ)Lasg_com/android/apksig/util/DataSource;

    move-result-object p0

    return-object p0
.end method

.method public static asDataSource(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/util/DataSource;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "buffer"
        }
    .end annotation

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    new-instance v0, Lasg_com/android/apksig/internal/util/ByteBufferDataSource;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/util/ByteBufferDataSource;-><init>(Ljava/nio/ByteBuffer;)V

    return-object v0
.end method

.method public static asDataSource(Ljava/nio/channels/FileChannel;)Lasg_com/android/apksig/util/DataSource;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "channel"
        }
    .end annotation

    .line 65
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    new-instance v0, Lasg_com/android/apksig/internal/util/FileChannelDataSource;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/util/FileChannelDataSource;-><init>(Ljava/nio/channels/FileChannel;)V

    return-object v0
.end method

.method public static asDataSource(Ljava/nio/channels/FileChannel;JJ)Lasg_com/android/apksig/util/DataSource;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "channel",
            "offset",
            "size"
        }
    .end annotation

    .line 76
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    new-instance v6, Lasg_com/android/apksig/internal/util/FileChannelDataSource;

    move-object v0, v6

    move-object v1, p0

    move-wide v2, p1

    move-wide v4, p3

    invoke-direct/range {v0 .. v5}, Lasg_com/android/apksig/internal/util/FileChannelDataSource;-><init>(Ljava/nio/channels/FileChannel;JJ)V

    return-object v6
.end method
