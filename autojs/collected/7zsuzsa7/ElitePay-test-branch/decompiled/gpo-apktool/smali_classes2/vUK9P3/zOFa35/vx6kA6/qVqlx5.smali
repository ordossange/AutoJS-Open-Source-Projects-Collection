.class public LvUK9P3/zOFa35/vx6kA6/qVqlx5;
.super Landroid/widget/FrameLayout;


# annotations
.annotation runtime Landroid/widget/RemoteViews$RemoteView;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;,
        LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;
    }
.end annotation


# static fields
.field public static final DEFAULT_INDICATOR_VISIBILITY:I = 0x0

.field private static final DEFAULT_SLIDE_INTERVAL:I = 0xdac

.field private static final DEFAULT_SLIDE_VELOCITY:I = 0x190


# instance fields
.field private final DEFAULT_GRAVITY:I

.field private animateOnBoundary:Z

.field private autoPlay:Z

.field carouselOnPageChangeListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

.field private containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

.field private disableAutoPlayOnUserInteraction:Z

.field private imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

.field private indicatorMarginHorizontal:I

.field private indicatorMarginVertical:I

.field private indicatorVisibility:I

.field private mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

.field private mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

.field private mIndicatorGravity:I

.field private mPageCount:I

.field private mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

.field private pageTransformInterval:I

.field private pageTransformer:Landroidx/viewpager/widget/ViewPager$PageTransformer;

.field private previousState:I

.field private slideInterval:I

.field private swipeTask:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

.field private swipeTimer:Ljava/util/Timer;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/16 p1, 0x51

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->DEFAULT_GRAVITY:I

    const/16 v0, 0xdac

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    const/16 p1, 0x190

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformInterval:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorVisibility:I

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->animateOnBoundary:Z

    new-instance p1, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;

    invoke-direct {p1, p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->carouselOnPageChangeListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/16 v0, 0x51

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->DEFAULT_GRAVITY:I

    const/16 v1, 0xdac

    iput v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    const/16 v0, 0x190

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformInterval:I

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorVisibility:I

    const/4 v1, 0x0

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    const/4 v1, 0x1

    iput-boolean v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->animateOnBoundary:Z

    new-instance v1, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;

    invoke-direct {v1, p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->carouselOnPageChangeListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    invoke-direct {p0, p1, p2, v0, v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 v0, 0x51

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->DEFAULT_GRAVITY:I

    const/16 v1, 0xdac

    iput v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    const/16 v0, 0x190

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformInterval:I

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorVisibility:I

    const/4 v1, 0x0

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    const/4 v1, 0x1

    iput-boolean v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->animateOnBoundary:Z

    new-instance v1, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;

    invoke-direct {v1, p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V

    iput-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->carouselOnPageChangeListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    invoke-direct {p0, p1, p2, p3, v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/16 v0, 0x51

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->DEFAULT_GRAVITY:I

    const/16 v1, 0xdac

    iput v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    const/16 v0, 0x190

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformInterval:I

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorVisibility:I

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->animateOnBoundary:Z

    new-instance v0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;

    invoke-direct {v0, p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->carouselOnPageChangeListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    invoke-direct {p0, p1, p2, p3, p4}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/bbaDz2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/pUyff1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->previousState:I

    return p0
.end method

.method static synthetic access$302(LvUK9P3/zOFa35/vx6kA6/qVqlx5;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->previousState:I

    return p1
.end method

.method static synthetic access$400(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->disableAutoPlayOnUserInteraction:Z

    return p0
.end method

.method static synthetic access$500(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/xn6Lf2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->animateOnBoundary:Z

    return p0
.end method

.method private dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->isInEditMode()Z

    move-result p4

    if-eqz p4, :cond_1

    return-void

    :cond_1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p4

    sget v0, LvUK9P3/zOFa35/vx6kA6/R$layout;->view_carousel:I

    const/4 v1, 0x1

    invoke-virtual {p4, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p4

    sget v0, LvUK9P3/zOFa35/vx6kA6/R$id;->containerViewPager:I

    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    sget v0, LvUK9P3/zOFa35/vx6kA6/R$id;->indicator:I

    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    iput-object p4, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    iget-object p4, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->carouselOnPageChangeListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    invoke-virtual {p4, v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    sget-object p4, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView:[I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, p4, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    :try_start_0
    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_indicatorMarginVertical:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget p4, LvUK9P3/zOFa35/vx6kA6/R$dimen;->default_indicator_margin_vertical:I

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginVertical:I

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_indicatorMarginHorizontal:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget p4, LvUK9P3/zOFa35/vx6kA6/R$dimen;->default_indicator_margin_horizontal:I

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginHorizontal:I

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_pageTransformInterval:I

    const/16 p3, 0x190

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setPageTransformInterval(I)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_slideInterval:I

    const/16 p3, 0xdac

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setSlideInterval(I)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_indicatorOrientation:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setOrientation(I)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_indicatorGravity:I

    const/16 p3, 0x51

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setIndicatorGravity(I)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_autoPlay:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-direct {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->kIcH05(Z)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_disableAutoPlayOnUserInteraction:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-direct {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->xfmdY1(Z)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_animateOnBoundary:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setAnimateOnBoundary(Z)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_pageTransformer:I

    const/4 p3, -0x1

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setPageTransformer(I)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_indicatorVisibility:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorVisibility:I

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setIndicatorVisibility(I)V

    iget p2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorVisibility:I

    if-nez p2, :cond_6

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_fillColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setFillColor(I)V

    :cond_2
    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_pageColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setPageColor(I)V

    :cond_3
    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_radius:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    int-to-float p2, p2

    const/4 p3, 0x0

    cmpl-float p4, p2, p3

    if-eqz p4, :cond_4

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setRadius(F)V

    :cond_4
    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_snap:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$bool;->default_circle_indicator_snap:I

    invoke-virtual {p4, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p4

    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setSnap(Z)V

    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_strokeColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    if-eqz p2, :cond_5

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setStrokeColor(I)V

    :cond_5
    sget p2, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CarouselView_strokeWidth:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    int-to-float p2, p2

    cmpl-float p3, p2, p3

    if-eqz p3, :cond_6

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setStrokeWidth(F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :catchall_0
    move-exception p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    throw p2
.end method

.method private gQo0p6()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->swipeTimer:Ljava/util/Timer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    :cond_1
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->swipeTask:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->cancel()Z

    :cond_2
    return-void
.end method

.method private kIcH05(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->autoPlay:Z

    return-void
.end method

.method private setData()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, p0, v1}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v1, v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getPageCount()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0, v1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->requestLayout()V

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getPageCount()I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setOffscreenPageLimit(I)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->playCarousel()V

    :cond_1
    return-void
.end method

.method private wZeF54()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->gQo0p6()V

    new-instance v0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;)V

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->swipeTask:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    iput-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->swipeTimer:Ljava/util/Timer;

    return-void
.end method

.method private xfmdY1(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->disableAutoPlayOnUserInteraction:Z

    return-void
.end method


# virtual methods
.method public addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    return-void
.end method

.method public clearOnPageChangeListeners()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->clearOnPageChangeListeners()V

    return-void
.end method

.method public getContainerViewPager()LvUK9P3/zOFa35/vx6kA6/xn6Lf2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    return-object v0
.end method

.method public getCurrentItem()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->getCurrentItem()I

    move-result v0

    return v0
.end method

.method public getFillColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getFillColor()I

    move-result v0

    return v0
.end method

.method public getIndicatorBackground()Landroid/graphics/drawable/Drawable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public getIndicatorGravity()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    return v0
.end method

.method public getIndicatorMarginHorizontal()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginHorizontal:I

    return v0
.end method

.method public getIndicatorMarginVertical()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginVertical:I

    return v0
.end method

.method public getOrientation()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getOrientation()I

    move-result v0

    return v0
.end method

.method public getPageColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPageColor()I

    move-result v0

    return v0
.end method

.method public getPageCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mPageCount:I

    return v0
.end method

.method public getPageTransformer()Landroidx/viewpager/widget/ViewPager$PageTransformer;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformer:Landroidx/viewpager/widget/ViewPager$PageTransformer;

    return-object v0
.end method

.method public getRadius()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getRadius()F

    move-result v0

    return v0
.end method

.method public getSlideInterval()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    return v0
.end method

.method public getStrokeColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getStrokeColor()I

    move-result v0

    return v0
.end method

.method public getStrokeWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getStrokeWidth()F

    move-result v0

    return v0
.end method

.method public isAutoPlay()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->autoPlay:Z

    return v0
.end method

.method public isDisableAutoPlayOnUserInteraction()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->disableAutoPlayOnUserInteraction:Z

    return v0
.end method

.method public isSnap()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->isSnap()Z

    move-result v0

    return v0
.end method

.method protected onAttachedToWindow()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->playCarousel()V

    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->wZeF54()V

    return-void
.end method

.method public pauseCarousel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->wZeF54()V

    return-void
.end method

.method public playCarousel()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->wZeF54()V

    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->autoPlay:Z

    if-eqz v0, :cond_1

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    if-lez v0, :cond_1

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_1

    iget-object v2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->swipeTimer:Ljava/util/Timer;

    iget-object v3, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->swipeTask:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    int-to-long v4, v0

    int-to-long v6, v0

    invoke-virtual/range {v2 .. v7}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;JJ)V

    :cond_1
    return-void
.end method

.method public reSetSlideInterval(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setSlideInterval(I)V

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->playCarousel()V

    :cond_1
    return-void
.end method

.method public setAnimateOnBoundary(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->animateOnBoundary:Z

    return-void
.end method

.method public setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setCurrentItem(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setCurrentItem(I)V

    return-void
.end method

.method public setCurrentItem(IZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0, p1, p2}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setCurrentItem(IZ)V

    return-void
.end method

.method public setFillColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setFillColor(I)V

    return-void
.end method

.method public setImageClickListener(LvUK9P3/zOFa35/vx6kA6/giFTz6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setImageClickListener(LvUK9P3/zOFa35/vx6kA6/giFTz6;)V

    return-void
.end method

.method public setImageListener(LvUK9P3/zOFa35/vx6kA6/bbaDz2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mImageListener:LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    return-void
.end method

.method public setIndicatorGravity(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v0, -0x2

    invoke-direct {p1, v0, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicatorGravity:I

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginHorizontal:I

    iget v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginVertical:I

    invoke-virtual {p1, v0, v1, v0, v1}, Landroid/widget/FrameLayout$LayoutParams;->setMargins(IIII)V

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setIndicatorMarginHorizontal(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginHorizontal:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginHorizontal:I

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginHorizontal:I

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    return-void
.end method

.method public setIndicatorMarginVertical(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginVertical:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginVertical:I

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->indicatorMarginVertical:I

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    return-void
.end method

.method public setIndicatorVisibility(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setVisibility(I)V

    return-void
.end method

.method public setOrientation(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setOrientation(I)V

    return-void
.end method

.method public setPageColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setPageColor(I)V

    return-void
.end method

.method public setPageCount(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mPageCount:I

    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setData()V

    return-void
.end method

.method public setPageTransformInterval(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformInterval:I

    goto :goto_1

    :cond_1
    const/16 v0, 0x190

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformInterval:I

    :goto_1
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setTransitionVelocity(I)V

    return-void
.end method

.method public setPageTransformer(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/zOFa35/vx6kA6/yt0ce6;

    invoke-direct {v0, p1}, LvUK9P3/zOFa35/vx6kA6/yt0ce6;-><init>(I)V

    invoke-virtual {p0, v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setPageTransformer(Landroidx/viewpager/widget/ViewPager$PageTransformer;)V

    return-void
.end method

.method public setPageTransformer(Landroidx/viewpager/widget/ViewPager$PageTransformer;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pageTransformer:Landroidx/viewpager/widget/ViewPager$PageTransformer;

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setPageTransformer(ZLandroidx/viewpager/widget/ViewPager$PageTransformer;)V

    return-void
.end method

.method public setRadius(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setRadius(F)V

    return-void
.end method

.method public setSlideInterval(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->slideInterval:I

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->containerViewPager:LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->playCarousel()V

    :cond_1
    return-void
.end method

.method public setSnap(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setSnap(Z)V

    return-void
.end method

.method public setStrokeColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setStrokeColor(I)V

    return-void
.end method

.method public setStrokeWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setStrokeWidth(F)V

    float-to-int p1, p1

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mIndicator:LvUK9P3/zOFa35/vx6kA6/v8lCG9;

    invoke-virtual {v0, p1, p1, p1, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setPadding(IIII)V

    return-void
.end method

.method public setViewListener(LvUK9P3/zOFa35/vx6kA6/pUyff1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->mViewListener:LvUK9P3/zOFa35/vx6kA6/pUyff1;

    return-void
.end method

.method public stopCarousel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->autoPlay:Z

    return-void
.end method
