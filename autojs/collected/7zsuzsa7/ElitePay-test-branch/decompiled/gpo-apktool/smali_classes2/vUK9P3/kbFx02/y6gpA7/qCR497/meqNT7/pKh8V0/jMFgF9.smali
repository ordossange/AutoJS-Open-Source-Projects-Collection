.class LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;,
        LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;
    }
.end annotation


# static fields
.field private static final LOGTAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "Dnkn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->LOGTAG:Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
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

.method private static addNode(Ljava/util/ArrayList;C[F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;",
            ">;C[F)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;

    invoke-direct {v0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;-><init>(C[F)V

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static canMorph([LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;[LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_6

    if-nez p1, :cond_1

    goto :goto_3

    :cond_1
    array-length v1, p0

    array-length v2, p1

    if-eq v1, v2, :cond_2

    return v0

    :cond_2
    move v1, v0

    :goto_1
    array-length v2, p0

    if-ge v1, v2, :cond_5

    aget-object v2, p0, v1

    iget-char v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->type:C

    aget-object v3, p1, v1

    iget-char v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->type:C

    if-ne v2, v3, :cond_4

    aget-object v2, p0, v1

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->params:[F

    array-length v2, v2

    aget-object v3, p1, v1

    iget-object v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->params:[F

    array-length v3, v3

    if-eq v2, v3, :cond_3

    goto :goto_2

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    return v0

    :cond_5
    const/4 p0, 0x1

    return p0

    :cond_6
    :goto_3
    return v0
.end method

.method static copyOfRange([FII)[F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-gt p1, p2, :cond_2

    array-length v0, p0

    if-ltz p1, :cond_1

    if-gt p1, v0, :cond_1

    sub-int/2addr p2, p1

    sub-int/2addr v0, p1

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    new-array p2, p2, [F

    const/4 v1, 0x0

    invoke-static {p0, p1, p2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object p2

    :cond_1
    new-instance p0, Ljava/lang/ArrayIndexOutOfBoundsException;

    invoke-direct {p0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    throw p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static createNodesFromPathData(Ljava/lang/String;)[LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    const/4 p0, 0x0

    return-object p0

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x1

    const/4 v2, 0x0

    move v3, v1

    move v4, v2

    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v3, v5, :cond_3

    invoke-static {p0, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->nextStart(Ljava/lang/String;I)I

    move-result v3

    invoke-virtual {p0, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_2

    invoke-static {v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->getFloats(Ljava/lang/String;)[F

    move-result-object v5

    invoke-virtual {v4, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v0, v4, v5}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->addNode(Ljava/util/ArrayList;C[F)V

    :cond_2
    add-int/lit8 v4, v3, 0x1

    move v6, v4

    move v4, v3

    move v3, v6

    goto :goto_1

    :cond_3
    sub-int/2addr v3, v4

    if-ne v3, v1, :cond_4

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v4, v1, :cond_4

    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    move-result p0

    new-array v1, v2, [F

    invoke-static {v0, p0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->addNode(Ljava/util/ArrayList;C[F)V

    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p0

    new-array p0, p0, [LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;

    return-object p0
.end method

.method public static createPathFromPathData(Ljava/lang/String;)Landroid/graphics/Path;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    invoke-static {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->createNodesFromPathData(Ljava/lang/String;)[LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;

    move-result-object v1

    if-eqz v1, :cond_1

    :try_start_0
    invoke-static {v1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->nodesToPath([LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;Landroid/graphics/Path;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "DnkD"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static deepCopyNodes([LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;)[LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    const/4 p0, 0x0

    return-object p0

    :cond_1
    array-length v0, p0

    new-array v0, v0, [LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;

    const/4 v1, 0x0

    :goto_1
    array-length v2, p0

    if-ge v1, v2, :cond_2

    new-instance v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;

    aget-object v3, p0, v1

    invoke-direct {v2, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;)V

    aput-object v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    return-object v0
.end method

.method private static extract(Ljava/lang/String;ILvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;->mEndWithNegOrDot:Z

    move v1, p1

    move v2, v0

    move v3, v2

    move v4, v3

    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v1, v5, :cond_6

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x20

    const/4 v7, 0x1

    if-eq v5, v6, :cond_4

    const/16 v6, 0x45

    if-eq v5, v6, :cond_3

    const/16 v6, 0x65

    if-eq v5, v6, :cond_3

    packed-switch v5, :pswitch_data_0

    goto :goto_2

    :pswitch_0
    if-nez v3, :cond_1

    move v2, v0

    move v3, v7

    goto :goto_4

    :cond_1
    iput-boolean v7, p2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;->mEndWithNegOrDot:Z

    goto :goto_3

    :pswitch_1
    if-eq v1, p1, :cond_2

    if-nez v2, :cond_2

    iput-boolean v7, p2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;->mEndWithNegOrDot:Z

    goto :goto_3

    :cond_2
    :goto_2
    move v2, v0

    goto :goto_4

    :cond_3
    move v2, v7

    goto :goto_4

    :cond_4
    :goto_3
    :pswitch_2
    move v2, v0

    move v4, v7

    :goto_4
    if-eqz v4, :cond_5

    goto :goto_5

    :cond_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_6
    :goto_5
    iput v1, p2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;->mEndPosition:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2c
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static getFloats(Ljava/lang/String;)[F
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x7a

    const/4 v3, 0x1

    if-ne v1, v2, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x5a

    if-ne v2, v4, :cond_2

    move v2, v3

    goto :goto_2

    :cond_2
    move v2, v0

    :goto_2
    or-int/2addr v1, v2

    if-eqz v1, :cond_3

    new-array p0, v0, [F

    return-object p0

    :cond_3
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    new-array v1, v1, [F

    new-instance v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;

    invoke-direct {v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;-><init>()V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    move v5, v0

    :goto_3
    if-ge v3, v4, :cond_6

    invoke-static {p0, v3, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->extract(Ljava/lang/String;ILvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;)V

    iget v6, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;->mEndPosition:I

    if-ge v3, v6, :cond_4

    add-int/lit8 v7, v5, 0x1

    invoke-virtual {p0, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v3

    aput v3, v1, v5

    move v5, v7

    :cond_4
    iget-boolean v3, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$yOUgQ5;->mEndWithNegOrDot:Z

    if-eqz v3, :cond_5

    move v3, v6

    goto :goto_3

    :cond_5
    add-int/lit8 v3, v6, 0x1

    goto :goto_3

    :cond_6
    invoke-static {v1, v0, v5}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->copyOfRange([FII)[F

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Dnk7"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v2, "Dnk8"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method private static hFOAi4(FF[LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :goto_1
    array-length v1, p2

    if-ge v0, v1, :cond_1

    aget-object v1, p2, v0

    iget-char v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->type:C

    aget-object v2, p2, v0

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->params:[F

    invoke-static {p0, p1, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->x1SoH3(FFC[F)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public static lb6S03(FFLjava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "Ljava/util/List<",
            "Landroid/graphics/Path;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/graphics/Path;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p3, Landroid/graphics/Matrix;

    invoke-direct {p3}, Landroid/graphics/Matrix;-><init>()V

    invoke-virtual {p3, p0, p1}, Landroid/graphics/Matrix;->setScale(FF)V

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    invoke-virtual {p2, p3, v0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object p0
.end method

.method private static nextStart(Ljava/lang/String;I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-ge p1, v0, :cond_3

    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    add-int/lit8 v1, v0, -0x41

    add-int/lit8 v2, v0, -0x5a

    mul-int/2addr v1, v2

    if-lez v1, :cond_1

    add-int/lit8 v1, v0, -0x61

    add-int/lit8 v2, v0, -0x7a

    mul-int/2addr v1, v2

    if-gtz v1, :cond_2

    :cond_1
    const/16 v1, 0x65

    if-eq v0, v1, :cond_2

    const/16 v1, 0x45

    if-eq v0, v1, :cond_2

    return p1

    :cond_2
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_3
    return p1
.end method

.method public static updateNodes([LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;[LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    array-length v2, p1

    if-ge v1, v2, :cond_2

    aget-object v2, p0, v1

    aget-object v3, p1, v1

    iget-char v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->type:C

    iput-char v3, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->type:C

    move v2, v0

    :goto_2
    aget-object v3, p1, v1

    iget-object v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->params:[F

    array-length v3, v3

    if-ge v2, v3, :cond_1

    aget-object v3, p0, v1

    iget-object v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->params:[F

    aget-object v4, p1, v1

    iget-object v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9$mJHNn5;->params:[F

    aget v4, v4, v2

    aput v4, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    return-void
.end method

.method private static x1SoH3(FFC[F)V
    .locals 19

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move/from16 v0, p2

    move-object/from16 v1, p3

    const/16 v6, 0x54

    const/16 v7, 0x53

    const/16 v8, 0x4d

    const/16 v9, 0x4c

    const/16 v10, 0x76

    const/16 v11, 0x71

    const/16 v12, 0x68

    const/16 v13, 0x63

    const/16 v14, 0x61

    const/16 v15, 0x56

    const/16 v2, 0x51

    const/16 v3, 0x48

    const/16 v4, 0x43

    const/16 v5, 0x41

    if-eq v0, v5, :cond_4

    if-eq v0, v4, :cond_3

    if-eq v0, v3, :cond_2

    if-eq v0, v2, :cond_1

    if-eq v0, v15, :cond_2

    if-eq v0, v14, :cond_4

    if-eq v0, v13, :cond_3

    if-eq v0, v12, :cond_2

    if-eq v0, v11, :cond_1

    if-eq v0, v10, :cond_2

    const/16 v17, 0x2

    if-eq v0, v9, :cond_5

    if-eq v0, v8, :cond_5

    if-eq v0, v7, :cond_1

    if-eq v0, v6, :cond_5

    const/16 v6, 0x6c

    if-eq v0, v6, :cond_5

    const/16 v6, 0x6d

    if-eq v0, v6, :cond_5

    const/16 v6, 0x73

    if-eq v0, v6, :cond_1

    const/16 v6, 0x74

    goto :goto_1

    :cond_1
    const/16 v17, 0x4

    goto :goto_1

    :cond_2
    const/16 v17, 0x1

    goto :goto_1

    :cond_3
    const/16 v17, 0x6

    goto :goto_1

    :cond_4
    const/16 v17, 0x7

    :cond_5
    :goto_1
    const/4 v6, 0x0

    :goto_2
    array-length v7, v1

    if-ge v6, v7, :cond_f

    if-eq v0, v5, :cond_e

    if-eq v0, v4, :cond_d

    if-eq v0, v3, :cond_c

    if-eq v0, v2, :cond_b

    if-eq v0, v15, :cond_a

    if-eq v0, v14, :cond_e

    if-eq v0, v13, :cond_d

    if-eq v0, v12, :cond_c

    if-eq v0, v11, :cond_b

    if-eq v0, v10, :cond_a

    if-eq v0, v9, :cond_8

    if-eq v0, v8, :cond_8

    const/16 v7, 0x53

    if-eq v0, v7, :cond_6

    const/16 v2, 0x54

    if-eq v0, v2, :cond_7

    const/16 v2, 0x6c

    if-eq v0, v2, :cond_7

    const/16 v2, 0x6d

    if-eq v0, v2, :cond_7

    const/16 v2, 0x73

    if-eq v0, v2, :cond_6

    const/16 v2, 0x74

    if-eq v0, v2, :cond_9

    goto/16 :goto_9

    :cond_6
    const/16 v2, 0x74

    goto :goto_5

    :cond_7
    const/16 v2, 0x74

    goto :goto_3

    :cond_8
    const/16 v2, 0x74

    const/16 v7, 0x53

    :cond_9
    :goto_3
    aget v16, v1, v6

    mul-float v16, v16, p0

    aput v16, v1, v6

    add-int/lit8 v16, v6, 0x1

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    goto/16 :goto_9

    :cond_a
    const/16 v2, 0x74

    const/16 v7, 0x53

    goto :goto_4

    :cond_b
    const/16 v2, 0x74

    const/16 v7, 0x53

    goto :goto_5

    :cond_c
    const/16 v2, 0x74

    const/16 v7, 0x53

    goto :goto_6

    :cond_d
    const/16 v2, 0x74

    const/16 v7, 0x53

    goto :goto_7

    :cond_e
    const/16 v2, 0x74

    const/16 v7, 0x53

    goto :goto_8

    :goto_4
    aget v16, v1, v6

    mul-float v16, v16, p1

    aput v16, v1, v6

    goto :goto_9

    :goto_5
    aget v16, v1, v6

    mul-float v16, v16, p0

    aput v16, v1, v6

    add-int/lit8 v16, v6, 0x1

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x2

    aget v18, v1, v16

    mul-float v18, v18, p0

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x3

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    goto :goto_8

    :goto_6
    aget v16, v1, v6

    mul-float v16, v16, p0

    aput v16, v1, v6

    goto :goto_9

    :goto_7
    aget v16, v1, v6

    mul-float v16, v16, p0

    aput v16, v1, v6

    add-int/lit8 v16, v6, 0x1

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x2

    aget v18, v1, v16

    mul-float v18, v18, p0

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x3

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x4

    aget v18, v1, v16

    mul-float v18, v18, p0

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x5

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    goto :goto_9

    :goto_8
    aget v16, v1, v6

    mul-float v16, v16, p0

    aput v16, v1, v6

    add-int/lit8 v16, v6, 0x1

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x5

    aget v18, v1, v16

    mul-float v18, v18, p0

    aput v18, v1, v16

    add-int/lit8 v16, v6, 0x6

    aget v18, v1, v16

    mul-float v18, v18, p1

    aput v18, v1, v16

    :goto_9
    add-int v6, v6, v17

    const/16 v2, 0x51

    goto/16 :goto_2

    :cond_f
    return-void
.end method
