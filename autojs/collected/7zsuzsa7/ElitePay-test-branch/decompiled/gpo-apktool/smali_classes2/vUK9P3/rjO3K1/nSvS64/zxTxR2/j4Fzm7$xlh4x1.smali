.class final LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/util/Comparator;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "xlh4x1"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# instance fields
.field private final average:F


# direct methods
.method private constructor <init>(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;->average:F

    return-void
.end method

.method synthetic constructor <init>(FLvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;-><init>(F)V

    return-void
.end method


# virtual methods
.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    check-cast p2, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {p0, p1, p2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;->compare(LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;)I

    move-result p1

    return p1
.end method

.method public compare(LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getCount()I

    move-result v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getCount()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Integer;->compare(II)I

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result p1

    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;->average:F

    sub-float/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-virtual {p2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result p2

    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;->average:F

    sub-float/2addr p2, v0

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    return p1

    :cond_1
    return v0
.end method
