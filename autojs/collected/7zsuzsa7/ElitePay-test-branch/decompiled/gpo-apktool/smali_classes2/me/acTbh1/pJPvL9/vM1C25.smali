.class public final Lme/acTbh1/pJPvL9/vM1C25;
.super Ljava/lang/Object;


# static fields
.field private static final MODE_DEVICE_SIZE:I = -0x80000000

.field private static final MODE_MASK:I = -0x40000000

.field private static final MODE_ON_WIDTH:I = 0x40000000

.field private static final MODE_SHIFT:I = 0x1e

.field private static mCache:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lme/acTbh1/pJPvL9/t4ck60;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    sput-object v0, Lme/acTbh1/pJPvL9/vM1C25;->mCache:Landroid/util/SparseArray;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Dn80"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static c2pa58(Landroid/app/Activity;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkMainThread()V

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getInitXdpi()F

    move-result v0

    sget-object v1, Lme/acTbh1/pJPvL9/vM1C25$1;->$SwitchMap$me$jessyan$autosize$unit$Subunits:[I

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->getSupportSubunits()Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    const/4 v2, 0x2

    if-eq v1, v2, :cond_1

    goto :goto_2

    :cond_1
    const v1, 0x41cb3333    # 25.4f

    goto :goto_1

    :cond_2
    const/high16 v1, 0x42900000    # 72.0f

    :goto_1
    div-float/2addr v0, v1

    :goto_2
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v1

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/yGavH8;->getInitDensity()F

    move-result v1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/yGavH8;->getInitDensityDpi()I

    move-result v2

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v3

    invoke-virtual {v3}, Lme/acTbh1/pJPvL9/yGavH8;->getInitScaledDensity()F

    move-result v3

    invoke-static {p0, v1, v2, v3, v0}, Lme/acTbh1/pJPvL9/vM1C25;->setDensity(Landroid/app/Activity;FIFF)V

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getInitScreenWidthDp()I

    move-result v0

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v1

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/yGavH8;->getInitScreenHeightDp()I

    move-result v1

    invoke-static {p0, v0, v1}, Lme/acTbh1/pJPvL9/vM1C25;->zxTVw8(Landroid/app/Activity;II)V

    return-void
.end method

.method public static cWf493(Landroid/app/Activity;Lme/acTbh1/pJPvL9/meqNT7/cInNs6;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dn8E"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, Lme/acTbh1/pJPvL9/meqNT7/cInNs6;->getSizeInDp()F

    move-result v0

    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_2

    invoke-interface {p1}, Lme/acTbh1/pJPvL9/meqNT7/cInNs6;->isBaseOnWidth()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getDesignWidthInDp()I

    move-result v0

    goto :goto_1

    :cond_1
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getDesignHeightInDp()I

    move-result v0

    :goto_1
    int-to-float v0, v0

    :cond_2
    invoke-interface {p1}, Lme/acTbh1/pJPvL9/meqNT7/cInNs6;->isBaseOnWidth()Z

    move-result p1

    invoke-static {p0, v0, p1}, Lme/acTbh1/pJPvL9/vM1C25;->pcGCF8(Landroid/app/Activity;FZ)V

    return-void
.end method

.method public static dyAyq7(Landroid/content/Context;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Dn86"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v1, "Dn85"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    return-void
.end method

.method public static hS7ay1(Landroid/app/Activity;Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dn8A"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;->getSizeInDp()F

    move-result v0

    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_2

    invoke-virtual {p1}, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;->isBaseOnWidth()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getDesignWidthInDp()I

    move-result v0

    goto :goto_1

    :cond_1
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getDesignHeightInDp()I

    move-result v0

    :goto_1
    int-to-float v0, v0

    :cond_2
    invoke-virtual {p1}, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;->isBaseOnWidth()Z

    move-result p1

    invoke-static {p0, v0, p1}, Lme/acTbh1/pJPvL9/vM1C25;->pcGCF8(Landroid/app/Activity;FZ)V

    return-void
.end method

.method public static klRuo3(Landroid/app/Activity;F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Lme/acTbh1/pJPvL9/vM1C25;->pcGCF8(Landroid/app/Activity;FZ)V

    return-void
.end method

.method public static pcGCF8(Landroid/app/Activity;FZ)V
    .locals 29

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    const-string v1, "Dn8L"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkMainThread()V

    if-eqz p2, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v1

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v1

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->getDesignWidth()F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v1

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v1

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->getDesignHeight()F

    move-result v1

    :goto_1
    const/4 v2, 0x0

    cmpl-float v3, v1, v2

    if-lez v3, :cond_2

    goto :goto_2

    :cond_2
    move/from16 v1, p1

    :goto_2
    if-eqz p2, :cond_3

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v3

    invoke-virtual {v3}, Lme/acTbh1/pJPvL9/yGavH8;->iahCJ9()I

    move-result v3

    goto :goto_3

    :cond_3
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v3

    invoke-virtual {v3}, Lme/acTbh1/pJPvL9/yGavH8;->getScreenHeight()I

    move-result v3

    :goto_3
    add-float v4, p1, v1

    int-to-float v3, v3

    add-float/2addr v4, v3

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v3

    invoke-virtual {v3}, Lme/acTbh1/pJPvL9/yGavH8;->getInitScaledDensity()F

    move-result v3

    mul-float/2addr v4, v3

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v3

    const v4, 0x3fffffff    # 1.9999999f

    and-int v5, v3, v4

    if-eqz p2, :cond_4

    const/high16 v3, 0x40000000    # 2.0f

    or-int/2addr v3, v5

    goto :goto_4

    :cond_4
    and-int/2addr v3, v4

    :goto_4
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v4

    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/yGavH8;->isUseDeviceSize()Z

    move-result v4

    if-eqz v4, :cond_5

    const/high16 v4, -0x80000000

    or-int/2addr v3, v4

    goto :goto_5

    :cond_5
    const v4, 0x7fffffff

    and-int/2addr v3, v4

    :goto_5
    sget-object v4, Lme/acTbh1/pJPvL9/vM1C25;->mCache:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lme/acTbh1/pJPvL9/t4ck60;

    if-nez v4, :cond_a

    const/high16 v4, 0x3f800000    # 1.0f

    if-eqz p2, :cond_6

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v5

    invoke-virtual {v5}, Lme/acTbh1/pJPvL9/yGavH8;->iahCJ9()I

    move-result v5

    goto :goto_6

    :cond_6
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v5

    invoke-virtual {v5}, Lme/acTbh1/pJPvL9/yGavH8;->getScreenHeight()I

    move-result v5

    :goto_6
    int-to-float v5, v5

    mul-float/2addr v5, v4

    div-float v5, v5, p1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v6

    invoke-virtual {v6}, Lme/acTbh1/pJPvL9/yGavH8;->getPrivateFontScale()F

    move-result v6

    cmpl-float v2, v6, v2

    if-lez v2, :cond_7

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/yGavH8;->getPrivateFontScale()F

    move-result v2

    :goto_7
    mul-float/2addr v2, v5

    goto :goto_8

    :cond_7
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/yGavH8;->isExcludeFontScale()Z

    move-result v2

    if-eqz v2, :cond_8

    move v2, v4

    goto :goto_7

    :cond_8
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v2

    invoke-virtual {v2}, Lme/acTbh1/pJPvL9/yGavH8;->getInitScaledDensity()F

    move-result v2

    mul-float/2addr v2, v4

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v6

    invoke-virtual {v6}, Lme/acTbh1/pJPvL9/yGavH8;->getInitDensity()F

    move-result v6

    div-float/2addr v2, v6

    goto :goto_7

    :goto_8
    const/high16 v6, 0x43200000    # 160.0f

    mul-float/2addr v6, v5

    float-to-int v13, v6

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v6

    invoke-virtual {v6}, Lme/acTbh1/pJPvL9/yGavH8;->iahCJ9()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v6, v5

    float-to-int v14, v6

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v6

    invoke-virtual {v6}, Lme/acTbh1/pJPvL9/yGavH8;->getScreenHeight()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v6, v5

    float-to-int v15, v6

    if-eqz p2, :cond_9

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v6

    invoke-virtual {v6}, Lme/acTbh1/pJPvL9/yGavH8;->iahCJ9()I

    move-result v6

    goto :goto_9

    :cond_9
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v6

    invoke-virtual {v6}, Lme/acTbh1/pJPvL9/yGavH8;->getScreenHeight()I

    move-result v6

    :goto_9
    int-to-float v6, v6

    mul-float/2addr v6, v4

    div-float/2addr v6, v1

    move v4, v6

    sget-object v12, Lme/acTbh1/pJPvL9/vM1C25;->mCache:Landroid/util/SparseArray;

    new-instance v11, Lme/acTbh1/pJPvL9/t4ck60;

    move-object v6, v11

    move v7, v5

    move v8, v13

    move v9, v2

    move v10, v4

    move/from16 v16, v2

    move-object v2, v11

    move v11, v14

    move/from16 v17, v4

    move-object v4, v12

    move v12, v15

    invoke-direct/range {v6 .. v12}, Lme/acTbh1/pJPvL9/t4ck60;-><init>(FIFFII)V

    invoke-virtual {v4, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move/from16 v2, v16

    move/from16 v4, v17

    goto :goto_a

    :cond_a
    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/t4ck60;->getDensity()F

    move-result v5

    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/t4ck60;->getDensityDpi()I

    move-result v13

    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/t4ck60;->getScaledDensity()F

    move-result v2

    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/t4ck60;->getXdpi()F

    move-result v3

    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/t4ck60;->getScreenWidthDp()I

    move-result v14

    invoke-virtual {v4}, Lme/acTbh1/pJPvL9/t4ck60;->getScreenHeightDp()I

    move-result v15

    move v4, v3

    :goto_a
    invoke-static {v0, v5, v13, v2, v4}, Lme/acTbh1/pJPvL9/vM1C25;->setDensity(Landroid/app/Activity;FIFF)V

    invoke-static {v0, v14, v15}, Lme/acTbh1/pJPvL9/vM1C25;->zxTVw8(Landroid/app/Activity;II)V

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v16

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v17

    invoke-static/range {p2 .. p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v18

    if-eqz p2, :cond_b

    const-string v0, "Dn8t"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_b

    :cond_b
    const-string v0, "Dn8x"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_b
    move-object/from16 v19, v0

    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v20

    if-eqz p2, :cond_c

    const-string v0, "Dn82"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_c
    const-string v0, "Dn8T"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_c
    move-object/from16 v21, v0

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v22

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v23

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v24

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v25

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v26

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v27

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v28

    filled-new-array/range {v16 .. v28}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Dn8Y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    return-void
.end method

.method public static sEZCA0(Landroid/app/Application;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/vM1C25;->tPL5D4()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lme/acTbh1/pJPvL9/yGavH8;->setLog(Z)Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0, p0}, Lme/acTbh1/pJPvL9/yGavH8;->init(Landroid/app/Application;)Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lme/acTbh1/pJPvL9/yGavH8;->setUseDeviceSize(Z)Lme/acTbh1/pJPvL9/yGavH8;

    :cond_1
    return-void
.end method

.method private static setDensity(Landroid/app/Activity;FIFF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    invoke-static {v0, p1, p2, p3, p4}, Lme/acTbh1/pJPvL9/vM1C25;->setDensity(Landroid/util/DisplayMetrics;FIFF)V

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    invoke-static {v0, p1, p2, p3, p4}, Lme/acTbh1/pJPvL9/vM1C25;->setDensity(Landroid/util/DisplayMetrics;FIFF)V

    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-static {p0}, Lme/acTbh1/pJPvL9/vM1C25;->u5JtI3(Landroid/content/res/Resources;)Landroid/util/DisplayMetrics;

    move-result-object p0

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0}, Lme/acTbh1/pJPvL9/vM1C25;->u5JtI3(Landroid/content/res/Resources;)Landroid/util/DisplayMetrics;

    move-result-object v0

    if-eqz p0, :cond_1

    invoke-static {p0, p1, p2, p3, p4}, Lme/acTbh1/pJPvL9/vM1C25;->setDensity(Landroid/util/DisplayMetrics;FIFF)V

    :cond_1
    if-eqz v0, :cond_2

    invoke-static {v0, p1, p2, p3, p4}, Lme/acTbh1/pJPvL9/vM1C25;->setDensity(Landroid/util/DisplayMetrics;FIFF)V

    :cond_2
    return-void
.end method

.method private static setDensity(Landroid/util/DisplayMetrics;FIFF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportDP()Z

    move-result v0

    if-eqz v0, :cond_1

    iput p1, p0, Landroid/util/DisplayMetrics;->density:F

    iput p2, p0, Landroid/util/DisplayMetrics;->densityDpi:I

    :cond_1
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p1

    invoke-virtual {p1}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object p1

    invoke-virtual {p1}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportSP()Z

    move-result p1

    if-eqz p1, :cond_2

    iput p3, p0, Landroid/util/DisplayMetrics;->scaledDensity:F

    :cond_2
    sget-object p1, Lme/acTbh1/pJPvL9/vM1C25$1;->$SwitchMap$me$jessyan$autosize$unit$Subunits:[I

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p2

    invoke-virtual {p2}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object p2

    invoke-virtual {p2}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->getSupportSubunits()Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    move-result-object p2

    invoke-virtual {p2}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/4 p2, 0x1

    if-eq p1, p2, :cond_5

    const/4 p2, 0x2

    if-eq p1, p2, :cond_4

    const/4 p2, 0x4

    if-eq p1, p2, :cond_3

    goto :goto_1

    :cond_3
    iput p4, p0, Landroid/util/DisplayMetrics;->xdpi:F

    goto :goto_1

    :cond_4
    const p1, 0x41cb3333    # 25.4f

    mul-float/2addr p4, p1

    iput p4, p0, Landroid/util/DisplayMetrics;->xdpi:F

    goto :goto_1

    :cond_5
    const/high16 p1, 0x42900000    # 72.0f

    mul-float/2addr p4, p1

    iput p4, p0, Landroid/util/DisplayMetrics;->xdpi:F

    :goto_1
    return-void
.end method

.method public static tPL5D4()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getInitDensity()F

    move-result v0

    const/high16 v1, -0x40800000    # -1.0f

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method private static u5JtI3(Landroid/content/res/Resources;)Landroid/util/DisplayMetrics;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->isMiui()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getTmpMetricsField()Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_1

    :try_start_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getTmpMetricsField()Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/util/DisplayMetrics;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    :cond_1
    return-object v1
.end method

.method public static wx8ms4(Landroid/app/Activity;F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, Lme/acTbh1/pJPvL9/vM1C25;->pcGCF8(Landroid/app/Activity;FZ)V

    return-void
.end method

.method public static xEvvK8(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->isBaseOnWidth()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getDesignWidthInDp()I

    move-result v0

    int-to-float v0, v0

    invoke-static {p0, v0}, Lme/acTbh1/pJPvL9/vM1C25;->wx8ms4(Landroid/app/Activity;F)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getDesignHeightInDp()I

    move-result v0

    int-to-float v0, v0

    invoke-static {p0, v0}, Lme/acTbh1/pJPvL9/vM1C25;->klRuo3(Landroid/app/Activity;F)V

    :goto_1
    return-void
.end method

.method private static zxTVw8(Landroid/app/Activity;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportDP()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getUnitsManager()Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportScreenSizeDP()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lme/acTbh1/pJPvL9/vM1C25;->zxTVw8(Landroid/content/res/Configuration;II)V

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p0

    invoke-virtual {p0}, Lme/acTbh1/pJPvL9/yGavH8;->getApplication()Landroid/app/Application;

    move-result-object p0

    invoke-virtual {p0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lme/acTbh1/pJPvL9/vM1C25;->zxTVw8(Landroid/content/res/Configuration;II)V

    :cond_1
    return-void
.end method

.method private static zxTVw8(Landroid/content/res/Configuration;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, Landroid/content/res/Configuration;->screenWidthDp:I

    iput p2, p0, Landroid/content/res/Configuration;->screenHeightDp:I

    return-void
.end method
