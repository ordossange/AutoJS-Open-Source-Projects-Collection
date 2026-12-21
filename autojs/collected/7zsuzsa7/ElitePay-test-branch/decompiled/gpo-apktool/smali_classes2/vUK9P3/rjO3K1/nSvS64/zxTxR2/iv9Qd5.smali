.class public final LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;
.super Ljava/lang/Object;


# instance fields
.field private final bottomLeft:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

.field private final topLeft:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

.field private final topRight:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;


# direct methods
.method public constructor <init>([LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->bottomLeft:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    const/4 v0, 0x1

    aget-object v0, p1, v0

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->topLeft:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    const/4 v0, 0x2

    aget-object p1, p1, v0

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->topRight:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    return-void
.end method


# virtual methods
.method public getBottomLeft()LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->bottomLeft:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    return-object v0
.end method

.method public getTopLeft()LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->topLeft:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    return-object v0
.end method

.method public getTopRight()LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->topRight:LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    return-object v0
.end method
