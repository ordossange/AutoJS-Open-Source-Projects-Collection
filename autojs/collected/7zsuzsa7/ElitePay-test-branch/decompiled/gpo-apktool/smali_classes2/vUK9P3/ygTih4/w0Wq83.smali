.class public LvUK9P3/ygTih4/w0Wq83;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LvUK9P3/ygTih4/w0Wq83;",
            ">;"
        }
    .end annotation
.end field

.field private static final sJniLock:Ljava/lang/Object;


# instance fields
.field private mHandle:Ljava/nio/ByteBuffer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    const-string v0, "ndm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    new-instance v0, LvUK9P3/ygTih4/w0Wq83$1;

    invoke-direct {v0}, LvUK9P3/ygTih4/w0Wq83$1;-><init>()V

    sput-object v0, LvUK9P3/ygTih4/w0Wq83;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, p1}, LvUK9P3/ygTih4/w0Wq83;->mount([B)V

    return-void
.end method

.method private native dUh6Z7(Ljava/nio/ByteBuffer;)J
.end method

.method private native hyRvv8([B)Ljava/nio/ByteBuffer;
.end method

.method private native iI7mM2(Ljava/nio/ByteBuffer;)V
.end method

.method private native jNAiy6(Ljava/nio/ByteBuffer;)I
.end method

.method private native lhwjr2(Ljava/nio/ByteBuffer;)[B
.end method

.method private native mMK6r4(Ljava/nio/ByteBuffer;)I
.end method

.method private native nBCDC9(Ljava/nio/ByteBuffer;)V
.end method

.method private native tYye29(Ljava/nio/ByteBuffer;)V
.end method

.method private native uOwkQ4(Ljava/nio/ByteBuffer;IIII)V
.end method

.method private native vtWo70(Ljava/nio/ByteBuffer;I)V
.end method


# virtual methods
.method public crop(Landroid/graphics/Rect;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    iget v3, p1, Landroid/graphics/Rect;->left:I

    iget v4, p1, Landroid/graphics/Rect;->top:I

    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    move-result v5

    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    move-result v6

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, LvUK9P3/ygTih4/w0Wq83;->uOwkQ4(Ljava/nio/ByteBuffer;IIII)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public describeContents()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public flipHorizontal()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->iI7mM2(Ljava/nio/ByteBuffer;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public flipVertical()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->tYye29(Ljava/nio/ByteBuffer;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getHeight()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->mMK6r4(Ljava/nio/ByteBuffer;)I

    move-result v1

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getJpegBytes()[B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->lhwjr2(Ljava/nio/ByteBuffer;)[B

    move-result-object v1

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getJpegSize()J
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->dUh6Z7(Ljava/nio/ByteBuffer;)J

    move-result-wide v1

    monitor-exit v0

    return-wide v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getWidth()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->jNAiy6(Ljava/nio/ByteBuffer;)I

    move-result v1

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method protected mount([B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1}, LvUK9P3/ygTih4/w0Wq83;->hyRvv8([B)Ljava/nio/ByteBuffer;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public release()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1}, LvUK9P3/ygTih4/w0Wq83;->nBCDC9(Ljava/nio/ByteBuffer;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public rotate(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/ygTih4/w0Wq83;->sJniLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/ygTih4/w0Wq83;->mHandle:Ljava/nio/ByteBuffer;

    invoke-direct {p0, v1, p1}, LvUK9P3/ygTih4/w0Wq83;->vtWo70(Ljava/nio/ByteBuffer;I)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/ygTih4/w0Wq83;->getJpegBytes()[B

    move-result-object p2

    array-length v0, p2

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByteArray([B)V

    return-void
.end method
