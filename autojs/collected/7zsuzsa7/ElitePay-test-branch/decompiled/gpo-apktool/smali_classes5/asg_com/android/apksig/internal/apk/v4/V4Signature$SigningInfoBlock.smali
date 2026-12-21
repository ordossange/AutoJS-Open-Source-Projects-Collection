.class public Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;
.super Ljava/lang/Object;
.source "V4Signature.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/v4/V4Signature;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SigningInfoBlock"
.end annotation


# instance fields
.field public final blockId:I

.field public final signingInfo:[B


# direct methods
.method public constructor <init>(I[B)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "blockId",
            "signingInfo"
        }
    .end annotation

    .line 122
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 123
    iput p1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;->blockId:I

    .line 124
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;->signingInfo:[B

    return-void
.end method

.method static fromByteBuffer(Ljava/nio/ByteBuffer;)Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;
    .locals 2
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

    .line 128
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v0

    .line 129
    invoke-static {p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->readBytes(Ljava/nio/ByteBuffer;)[B

    move-result-object p0

    .line 130
    new-instance v1, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;

    invoke-direct {v1, v0, p0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;-><init>(I[B)V

    return-object v1
.end method


# virtual methods
.method toByteArray()[B
    .locals 2

    .line 134
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;->signingInfo:[B

    invoke-static {v0}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->bytesSize([B)I

    move-result v0

    add-int/lit8 v0, v0, 0x4

    .line 135
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 136
    iget v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;->blockId:I

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 137
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v4/V4Signature$SigningInfoBlock;->signingInfo:[B

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v4/V4Signature;->writeBytes(Ljava/nio/ByteBuffer;[B)V

    .line 138
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    return-object v0
.end method
