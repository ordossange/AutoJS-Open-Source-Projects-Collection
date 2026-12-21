.class public abstract Lasg_com/android/apksig/util/DataSinks;
.super Ljava/lang/Object;
.source "DataSinks.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static asDataSink(Ljava/io/OutputStream;)Lasg_com/android/apksig/util/DataSink;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "out"
        }
    .end annotation

    .line 38
    new-instance v0, Lasg_com/android/apksig/internal/util/OutputStreamDataSink;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/util/OutputStreamDataSink;-><init>(Ljava/io/OutputStream;)V

    return-object v0
.end method

.method public static asDataSink(Ljava/io/RandomAccessFile;)Lasg_com/android/apksig/util/DataSink;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "file"
        }
    .end annotation

    .line 46
    new-instance v0, Lasg_com/android/apksig/internal/util/RandomAccessFileDataSink;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/util/RandomAccessFileDataSink;-><init>(Ljava/io/RandomAccessFile;)V

    return-object v0
.end method

.method public static varargs asDataSink([Ljava/security/MessageDigest;)Lasg_com/android/apksig/util/DataSink;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "digests"
        }
    .end annotation

    .line 55
    new-instance v0, Lasg_com/android/apksig/internal/util/MessageDigestSink;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/util/MessageDigestSink;-><init>([Ljava/security/MessageDigest;)V

    return-object v0
.end method

.method public static newInMemoryDataSink()Lasg_com/android/apksig/util/ReadableDataSink;
    .locals 1

    .line 63
    new-instance v0, Lasg_com/android/apksig/internal/util/ByteArrayDataSink;

    invoke-direct {v0}, Lasg_com/android/apksig/internal/util/ByteArrayDataSink;-><init>()V

    return-object v0
.end method

.method public static newInMemoryDataSink(I)Lasg_com/android/apksig/util/ReadableDataSink;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "initialCapacity"
        }
    .end annotation

    .line 73
    new-instance v0, Lasg_com/android/apksig/internal/util/ByteArrayDataSink;

    invoke-direct {v0, p0}, Lasg_com/android/apksig/internal/util/ByteArrayDataSink;-><init>(I)V

    return-object v0
.end method
