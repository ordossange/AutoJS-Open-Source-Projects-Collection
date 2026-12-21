.class public final LvUK9P3/tDV4l9/dYbz07/ukEOb0;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\t\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u0086\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u0010\u0010\u0010\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0010\u0010\u0008J$\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0008J\u0010\u0010\u0019\u001a\u00020\u0018H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001b\u001a\u0004\u0008\u001d\u0010\u0008\u00a8\u0006\u001e"
    }
    d2 = {
        "LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "",
        "",
        "width",
        "height",
        "<init>",
        "(II)V",
        "area",
        "()I",
        "",
        "aspectRatio",
        "()F",
        "other",
        "compareTo",
        "(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)I",
        "component1",
        "component2",
        "copy",
        "(II)LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "",
        "toString",
        "()Ljava/lang/String;",
        "I",
        "getHeight",
        "getWidth",
        "camerakit_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# instance fields
.field private final height:I

.field private final width:I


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

    iput p1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    iput p2, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    return-void
.end method

.method public static synthetic copy$default(LvUK9P3/tDV4l9/dYbz07/ukEOb0;IIILjava/lang/Object;)LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_1

    iget p1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    :cond_1
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_2

    iget p2, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    :cond_2
    invoke-virtual {p0, p1, p2}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->copy(II)LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final area()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    iget v1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    mul-int/2addr v0, v1

    return v0
.end method

.method public final aspectRatio()F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    if-eqz v0, :cond_2

    iget v1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    int-to-float v0, v0

    int-to-float v1, v1

    div-float/2addr v0, v1

    return v0

    :cond_2
    :goto_1
    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-virtual {p0, p1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->compareTo(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)I

    move-result p1

    return p1
.end method

.method public compareTo(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nAn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    iget v1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    mul-int/2addr v0, v1

    iget v1, p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    iget p1, p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    mul-int/2addr v1, p1

    sub-int/2addr v0, v1

    if-lez v0, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    if-gez v0, :cond_2

    const/4 p1, -0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final component1()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    return v0
.end method

.method public final component2()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    return v0
.end method

.method public final copy(II)LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-direct {v0, p1, p2}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;-><init>(II)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eq p0, p1, :cond_2

    instance-of v0, p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    if-eqz v0, :cond_1

    check-cast p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    iget v1, p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    if-ne v0, v1, :cond_1

    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    iget p1, p1, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    if-ne v0, p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    return v0
.end method

.method public final getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    return v0
.end method

.method public hashCode()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    add-int/2addr v0, v1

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

    const-string v1, "nAD"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->width:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "nA7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->height:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "nA8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
