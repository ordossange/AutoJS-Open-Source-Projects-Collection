.class public LvUK9P3/rjO3K1/czfy12;
.super Ljava/lang/Object;


# instance fields
.field private final x:F

.field private final y:F


# direct methods
.method public constructor <init>(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    iput p2, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    return-void
.end method

.method private static crossProductZ(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p1, LvUK9P3/rjO3K1/czfy12;->x:F

    iget p1, p1, LvUK9P3/rjO3K1/czfy12;->y:F

    iget v1, p2, LvUK9P3/rjO3K1/czfy12;->x:F

    sub-float/2addr v1, v0

    iget v2, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    sub-float/2addr v2, p1

    mul-float/2addr v1, v2

    iget p2, p2, LvUK9P3/rjO3K1/czfy12;->y:F

    sub-float/2addr p2, p1

    iget p0, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    sub-float/2addr p0, v0

    mul-float/2addr p2, p0

    sub-float/2addr v1, p2

    return v1
.end method

.method public static distance(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    iget p0, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    iget v1, p1, LvUK9P3/rjO3K1/czfy12;->x:F

    iget p1, p1, LvUK9P3/rjO3K1/czfy12;->y:F

    invoke-static {v0, p0, v1, p1}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->distance(FFFF)F

    move-result p0

    return p0
.end method

.method public static orderBestPatterns([LvUK9P3/rjO3K1/czfy12;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    aget-object v1, p0, v0

    const/4 v2, 0x1

    aget-object v3, p0, v2

    invoke-static {v1, v3}, LvUK9P3/rjO3K1/czfy12;->distance(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result v1

    aget-object v3, p0, v2

    const/4 v4, 0x2

    aget-object v5, p0, v4

    invoke-static {v3, v5}, LvUK9P3/rjO3K1/czfy12;->distance(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result v3

    aget-object v5, p0, v0

    aget-object v6, p0, v4

    invoke-static {v5, v6}, LvUK9P3/rjO3K1/czfy12;->distance(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result v5

    cmpl-float v6, v3, v1

    if-ltz v6, :cond_1

    cmpl-float v6, v3, v5

    if-ltz v6, :cond_1

    aget-object v1, p0, v0

    aget-object v3, p0, v2

    aget-object v5, p0, v4

    goto :goto_1

    :cond_1
    cmpl-float v3, v5, v3

    if-ltz v3, :cond_2

    cmpl-float v1, v5, v1

    if-ltz v1, :cond_2

    aget-object v1, p0, v2

    aget-object v3, p0, v0

    aget-object v5, p0, v4

    goto :goto_1

    :cond_2
    aget-object v1, p0, v4

    aget-object v3, p0, v0

    aget-object v5, p0, v2

    :goto_1
    invoke-static {v3, v1, v5}, LvUK9P3/rjO3K1/czfy12;->crossProductZ(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result v6

    const/4 v7, 0x0

    cmpg-float v6, v6, v7

    if-gez v6, :cond_3

    move-object v8, v5

    move-object v5, v3

    move-object v3, v8

    :cond_3
    aput-object v3, p0, v0

    aput-object v1, p0, v2

    aput-object v5, p0, v4

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p1, LvUK9P3/rjO3K1/czfy12;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p1, LvUK9P3/rjO3K1/czfy12;

    iget v0, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    iget v2, p1, LvUK9P3/rjO3K1/czfy12;->x:F

    cmpl-float v0, v0, v2

    if-nez v0, :cond_1

    iget v0, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    iget p1, p1, LvUK9P3/rjO3K1/czfy12;->y:F

    cmpl-float p1, v0, p1

    if-nez p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public final getX()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    return v0
.end method

.method public final getY()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    return v0
.end method

.method public final hashCode()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "nB2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LvUK9P3/rjO3K1/czfy12;->x:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, LvUK9P3/rjO3K1/czfy12;->y:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v0

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
