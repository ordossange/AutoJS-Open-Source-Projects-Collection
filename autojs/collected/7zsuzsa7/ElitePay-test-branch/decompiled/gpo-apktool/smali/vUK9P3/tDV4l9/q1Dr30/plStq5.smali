.class public final LvUK9P3/tDV4l9/q1Dr30/plStq5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCameraSizeCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraSizeCalculator.kt\ncom/camerakit/util/CameraSizeCalculator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,39:1\n10667#2,2:40\n10667#2,2:42\n*E\n*S KotlinDebug\n*F\n+ 1 CameraSizeCalculator.kt\ncom/camerakit/util/CameraSizeCalculator\n*L\n13#1,2:40\n29#1,2:42\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\u0008\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LvUK9P3/tDV4l9/q1Dr30/plStq5;",
        "",
        "",
        "LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "sizes",
        "<init>",
        "([LvUK9P3/tDV4l9/dYbz07/ukEOb0;)V",
        "target",
        "findClosestSizeContainingTarget",
        "(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "",
        "area",
        "findClosestSizeMatchingArea",
        "(I)LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "[LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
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
.field private final sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;


# direct methods
.method public constructor <init>([LvUK9P3/tDV4l9/dYbz07/ukEOb0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "n67"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-void
.end method


# virtual methods
.method public final findClosestSizeContainingTarget(LvUK9P3/tDV4l9/dYbz07/ukEOb0;)LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "n68"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    check-cast v0, [Ljava/lang/Comparable;

    if-eqz v0, :cond_3

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0}, Lkotlin/collections/ArraysKt;->sort([Ljava/lang/Object;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-static {v0}, Lkotlin/collections/ArraysKt;->last([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    iget-object v1, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    array-length v2, v1

    const v3, 0x7fffffff

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v2, :cond_2

    aget-object v5, v1, v4

    invoke-virtual {v5}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getWidth()I

    move-result v6

    invoke-virtual {p1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getWidth()I

    move-result v7

    if-lt v6, v7, :cond_1

    invoke-virtual {v5}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getHeight()I

    move-result v6

    invoke-virtual {p1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getHeight()I

    move-result v7

    if-lt v6, v7, :cond_1

    invoke-virtual {v5}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v6

    if-ge v6, v3, :cond_1

    invoke-virtual {v5}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v0

    move v3, v0

    move-object v0, v5

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_2
    return-object v0

    :cond_3
    new-instance p1, Lkotlin/TypeCastException;

    const-string v0, "n6e"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lkotlin/TypeCastException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final findClosestSizeMatchingArea(I)LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    check-cast v0, [Ljava/lang/Comparable;

    if-eqz v0, :cond_3

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0}, Lkotlin/collections/ArraysKt;->sort([Ljava/lang/Object;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-static {v0}, Lkotlin/collections/ArraysKt;->last([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    iget-object v1, p0, LvUK9P3/tDV4l9/q1Dr30/plStq5;->sizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_2

    aget-object v4, v1, v3

    invoke-virtual {v4}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v5

    sub-int v5, p1, v5

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v5

    invoke-virtual {v0}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v6

    sub-int v6, p1, v6

    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    move-result v6

    if-ge v5, v6, :cond_1

    move-object v0, v4

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    return-object v0

    :cond_3
    new-instance p1, Lkotlin/TypeCastException;

    const-string v0, "n6m"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lkotlin/TypeCastException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
