.class public LvUK9P3/zOFa35/vx6kA6/yt0ce6;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$PageTransformer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/zOFa35/vx6kA6/CarouselViewPagerTransformer$Transformer;
    }
.end annotation


# static fields
.field public static final DEFAULT:I = -0x1

.field public static final DEPTH:I = 0x2

.field public static final FLOW:I = 0x0

.field private static final MIN_ALPHA_SLIDE:F = 0.35f

.field private static final MIN_ALPHA_ZOOM:F = 0.5f

.field private static final MIN_SCALE_DEPTH:F = 0.75f

.field private static final MIN_SCALE_ZOOM:F = 0.85f

.field private static final SCALE_FACTOR_SLIDE:F = 0.85f

.field public static final SLIDE_OVER:I = 0x1

.field public static final ZOOM:I = 0x3


# instance fields
.field private final mTransformType:I


# direct methods
.method constructor <init>(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/yt0ce6;->mTransformType:I

    return-void
.end method


# virtual methods
.method public transformPage(Landroid/view/View;F)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/yt0ce6;->mTransformType:I

    if-eqz v0, :cond_7

    const/4 v1, 0x1

    const v2, 0x3e199998    # 0.14999998f

    const/high16 v3, -0x40800000    # -1.0f

    const v4, 0x3f59999a    # 0.85f

    const/4 v5, 0x0

    const/high16 v6, 0x3f800000    # 1.0f

    if-eq v0, v1, :cond_4

    const/4 v1, 0x2

    if-eq v0, v1, :cond_3

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    return-void

    :cond_1
    cmpl-float v0, p2, v3

    if-ltz v0, :cond_5

    cmpg-float v0, p2, v6

    if-gtz v0, :cond_5

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v0

    sub-float v0, v6, v0

    invoke-static {v4, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    sub-float v1, v0, v4

    div-float/2addr v1, v2

    const/high16 v2, 0x3f000000    # 0.5f

    mul-float/2addr v1, v2

    add-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr v6, v0

    mul-float/2addr v2, v6

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v6

    div-float/2addr v4, v3

    cmpg-float p2, p2, v5

    if-gez p2, :cond_2

    div-float/2addr v2, v3

    sub-float/2addr v4, v2

    move v5, v4

    goto :goto_1

    :cond_2
    neg-float p2, v4

    div-float/2addr v2, v3

    add-float/2addr p2, v2

    move v5, p2

    :goto_1
    move v6, v1

    goto :goto_2

    :cond_3
    cmpl-float v0, p2, v5

    if-lez v0, :cond_5

    cmpg-float v0, p2, v6

    if-gez v0, :cond_5

    sub-float v0, v6, p2

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v1

    sub-float/2addr v6, v1

    const/high16 v1, 0x3e800000    # 0.25f

    mul-float/2addr v6, v1

    const/high16 v1, 0x3f400000    # 0.75f

    add-float/2addr v6, v1

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    neg-float p2, p2

    mul-float v5, v1, p2

    move v7, v6

    move v6, v0

    move v0, v7

    goto :goto_2

    :cond_4
    cmpg-float v0, p2, v5

    if-gez v0, :cond_5

    cmpl-float v0, p2, v3

    if-lez v0, :cond_5

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v0

    sub-float/2addr v0, v6

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    mul-float/2addr v0, v2

    add-float/2addr v0, v4

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v1

    sub-float/2addr v6, v1

    const v1, 0x3eb33333    # 0.35f

    invoke-static {v1, v6}, Ljava/lang/Math;->max(FF)F

    move-result v6

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    neg-int v1, v1

    int-to-float v1, v1

    mul-float/2addr p2, v1

    cmpl-float v1, p2, v1

    if-lez v1, :cond_6

    move v5, p2

    goto :goto_2

    :cond_5
    move v0, v6

    :cond_6
    :goto_2
    invoke-virtual {p1, v6}, Landroid/view/View;->setAlpha(F)V

    invoke-virtual {p1, v5}, Landroid/view/View;->setTranslationX(F)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    return-void

    :cond_7
    const/high16 v0, -0x3e100000    # -30.0f

    mul-float/2addr p2, v0

    invoke-virtual {p1, p2}, Landroid/view/View;->setRotationY(F)V

    return-void
.end method
