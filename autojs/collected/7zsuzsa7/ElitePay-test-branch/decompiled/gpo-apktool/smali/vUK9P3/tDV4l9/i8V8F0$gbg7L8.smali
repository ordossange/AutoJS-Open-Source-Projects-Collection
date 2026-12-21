.class public LvUK9P3/tDV4l9/i8V8F0$gbg7L8;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/i8V8F0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "gbg7L8"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "LvUK9P3/tDV4l9/i8V8F0$gbg7L8;",
        ">;"
    }
.end annotation


# instance fields
.field private final mHeight:I

.field private final mWidth:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    return-void
.end method


# virtual methods
.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;

    invoke-virtual {p0, p1}, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->compareTo(LvUK9P3/tDV4l9/i8V8F0$gbg7L8;)I

    move-result p1

    return p1
.end method

.method public compareTo(LvUK9P3/tDV4l9/i8V8F0$gbg7L8;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    mul-int/2addr v0, v1

    iget v1, p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    iget p1, p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    mul-int/2addr v1, p1

    sub-int/2addr v0, v1

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return v0

    :cond_1
    const/4 v1, 0x1

    if-ne p0, p1, :cond_2

    return v1

    :cond_2
    instance-of v2, p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;

    if-eqz v2, :cond_3

    check-cast p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;

    iget v2, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    iget v3, p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    if-ne v2, v3, :cond_3

    iget v2, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    iget p1, p1, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    if-ne v2, p1, :cond_3

    move v0, v1

    :cond_3
    return v0
.end method

.method public getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    return v0
.end method

.method public getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    return v0
.end method

.method public hashCode()I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    shl-int/lit8 v2, v1, 0x10

    ushr-int/lit8 v1, v1, 0x10

    or-int/2addr v1, v2

    xor-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mWidth:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "nLH"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0$gbg7L8;->mHeight:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
