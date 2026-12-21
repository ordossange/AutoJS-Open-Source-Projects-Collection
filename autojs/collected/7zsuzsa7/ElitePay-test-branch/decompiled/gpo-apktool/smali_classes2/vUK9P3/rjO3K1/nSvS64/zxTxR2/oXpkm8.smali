.class public final LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;
.super LvUK9P3/rjO3K1/czfy12;


# instance fields
.field private final estimatedModuleSize:F


# direct methods
.method constructor <init>(FFF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    iput p3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->estimatedModuleSize:F

    return-void
.end method


# virtual methods
.method aboutEquals(FFF)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->getY()F

    move-result v0

    sub-float/2addr p2, v0

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    cmpg-float p2, p2, p1

    const/4 v0, 0x0

    if-gtz p2, :cond_2

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->getX()F

    move-result p2

    sub-float/2addr p3, p2

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result p2

    cmpg-float p2, p2, p1

    if-gtz p2, :cond_2

    iget p2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->estimatedModuleSize:F

    sub-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    const/high16 p2, 0x3f800000    # 1.0f

    cmpg-float p2, p1, p2

    if-lez p2, :cond_1

    iget p2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->estimatedModuleSize:F

    cmpg-float p1, p1, p2

    if-lez p1, :cond_1

    return v0

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    return v0
.end method

.method combineEstimate(FFF)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->getX()F

    move-result v0

    add-float/2addr v0, p2

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr v0, p2

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->getY()F

    move-result v1

    add-float/2addr v1, p1

    div-float/2addr v1, p2

    iget p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->estimatedModuleSize:F

    add-float/2addr p1, p3

    div-float/2addr p1, p2

    new-instance p2, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    invoke-direct {p2, v0, v1, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;-><init>(FFF)V

    return-object p2
.end method
