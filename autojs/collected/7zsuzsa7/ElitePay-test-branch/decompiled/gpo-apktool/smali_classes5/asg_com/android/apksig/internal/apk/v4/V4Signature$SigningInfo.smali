.class public Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;
.super Ljava/lang/Object;
.source "V4Signature.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/v4/V4Signature;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SigningInfo"
.end annotation


# instance fields
.field public final additionalData:[B

.field public final apkDigest:[B

.field public final certificate:[B

.field public final publicKey:[B

.field public final signature:[B

.field public final signatureAlgorithmId:I


# direct methods
.method constructor <init>([B[B[B[BI[B)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apkDigest",
            "certificate",
            "additionalData",
            "publicKey",
            "signatureAlgorithmId",
            "signature"
        }
    .end annotation

    .line 79
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 80
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->apkDigest:[B

    .line 81
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->certificate:[B

    .line 82
    iput-object p3, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->additionalData:[B

    .line 83
    iput-object p4, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->publicKey:[B

    .line 84
    iput p5, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signatureAlgorithmId:I

    .line 85
    iput-object p6, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signature:[B

    return-void
.end method

.method static fromByteArray([B)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "bytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 89
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p0

    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object p0

    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->fromByteBuffer(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    move-result-object p0

    return-object p0
.end method

.method static fromByteBuffer(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "buffer"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 93
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object v1

    .line 94
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object v2

    .line 95
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object v3

    .line 96
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object v4

    .line 97
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v5

    .line 98
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object v6

    .line 99
    new-instance p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;-><init>([B[B[B[BI[B)V

    return-object p0
.end method


# virtual methods
.method toByteArray()[B
    .locals 2

    .line 104
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->apkDigest:[B

    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->bytesSize([B)I

    move-result v0

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->certificate:[B

    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->bytesSize([B)I

    move-result v1

    add-int/2addr v0, v1

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->additionalData:[B

    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->bytesSize([B)I

    move-result v1

    add-int/2addr v0, v1

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->publicKey:[B

    .line 105
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->bytesSize([B)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v0, v0, 0x4

    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signature:[B

    .line 106
    invoke-static {v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->bytesSize([B)I

    move-result v1

    add-int/2addr v0, v1

    .line 107
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 108
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->apkDigest:[B

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/nio/ByteBuffer;[B)V

    .line 109
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->certificate:[B

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/nio/ByteBuffer;[B)V

    .line 110
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->additionalData:[B

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/nio/ByteBuffer;[B)V

    .line 111
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->publicKey:[B

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/nio/ByteBuffer;[B)V

    .line 112
    iget v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signatureAlgorithmId:I

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 113
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfo;->signature:[B

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/nio/ByteBuffer;[B)V

    .line 114
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    return-object v0
.end method
