.class public LvUK9P3/zOFa35/vx6kA6/v8lCG9;
.super Landroid/view/View;

# interfaces
.implements LvUK9P3/zOFa35/vx6kA6/sPlkJ5;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;
    }
.end annotation


# static fields
.field private static final INVALID_POINTER:I = -0x1


# instance fields
.field private mActivePointerId:I

.field private mCentered:Z

.field private mCurrentPage:I

.field private mIsDragging:Z

.field private mLastMotionX:F

.field private mListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

.field private mOrientation:I

.field private mPageOffset:F

.field private final mPaintFill:Landroid/graphics/Paint;

.field private final mPaintPageFill:Landroid/graphics/Paint;

.field private final mPaintStroke:Landroid/graphics/Paint;

.field private mRadius:F

.field private mScrollState:I

.field private mSnap:Z

.field private mSnapPage:I

.field private mTouchSlop:I

.field private mViewPager:Landroidx/viewpager/widget/ViewPager;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/zOFa35/vx6kA6/R$attr;->vpiCirclePageIndicatorStyle:I

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 17

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    invoke-direct/range {p0 .. p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintPageFill:Landroid/graphics/Paint;

    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v3, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v4, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintFill:Landroid/graphics/Paint;

    const/high16 v2, -0x40800000    # -1.0f

    iput v2, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mLastMotionX:F

    const/4 v2, -0x1

    iput v2, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    invoke-virtual/range {p0 .. p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->isInEditMode()Z

    move-result v2

    if-eqz v2, :cond_1

    return-void

    :cond_1
    invoke-virtual/range {p0 .. p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v5, LvUK9P3/zOFa35/vx6kA6/R$color;->default_circle_indicator_page_color:I

    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getColor(I)I

    move-result v5

    sget v6, LvUK9P3/zOFa35/vx6kA6/R$color;->default_circle_indicator_fill_color:I

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    move-result v6

    sget v7, LvUK9P3/zOFa35/vx6kA6/R$integer;->default_circle_indicator_orientation:I

    invoke-virtual {v2, v7}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v7

    sget v8, LvUK9P3/zOFa35/vx6kA6/R$color;->default_circle_indicator_stroke_color:I

    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getColor(I)I

    move-result v8

    sget v9, LvUK9P3/zOFa35/vx6kA6/R$dimen;->default_circle_indicator_stroke_width:I

    invoke-virtual {v2, v9}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v9

    sget v10, LvUK9P3/zOFa35/vx6kA6/R$dimen;->default_circle_indicator_radius:I

    invoke-virtual {v2, v10}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v10

    sget v11, LvUK9P3/zOFa35/vx6kA6/R$bool;->default_circle_indicator_centered:I

    invoke-virtual {v2, v11}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v11

    sget v12, LvUK9P3/zOFa35/vx6kA6/R$bool;->default_circle_indicator_snap:I

    invoke-virtual {v2, v12}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v2

    sget-object v12, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator:[I

    const/4 v13, 0x0

    move-object/from16 v14, p1

    move-object/from16 v15, p2

    move/from16 v16, v2

    move/from16 v2, p3

    invoke-virtual {v14, v15, v12, v2, v13}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    sget v12, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_centered:I

    invoke-virtual {v2, v12, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v11

    iput-boolean v11, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCentered:Z

    sget v11, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_android_orientation:I

    invoke-virtual {v2, v11, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    iput v7, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    sget v7, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_pageColor:I

    invoke-virtual {v2, v7, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_strokeColor:I

    invoke-virtual {v2, v1, v8}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setColor(I)V

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_strokeWidth:I

    invoke-virtual {v2, v1, v9}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v1

    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_fillColor:I

    invoke-virtual {v2, v1, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setColor(I)V

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_radius:I

    invoke-virtual {v2, v1, v10}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v1

    iput v1, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_snap:I

    move/from16 v3, v16

    invoke-virtual {v2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnap:Z

    sget v1, LvUK9P3/zOFa35/vx6kA6/R$styleable;->CirclePageIndicator_android_background:I

    invoke-virtual {v2, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-static/range {p1 .. p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v1

    invoke-static {v1}, Landroidx/core/view/ViewConfigurationCompat;->getScaledPagingTouchSlop(Landroid/view/ViewConfiguration;)I

    move-result v1

    iput v1, v0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mTouchSlop:I

    return-void
.end method

.method private bEAMQ7(I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    const/high16 v1, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/high16 v1, 0x40000000    # 2.0f

    iget v2, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    mul-float/2addr v2, v1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingTop()I

    move-result v1

    int-to-float v1, v1

    add-float/2addr v2, v1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingBottom()I

    move-result v1

    int-to-float v1, v1

    add-float/2addr v2, v1

    const/high16 v1, 0x3f800000    # 1.0f

    add-float/2addr v2, v1

    float-to-int v1, v2

    const/high16 v2, -0x80000000

    if-ne v0, v2, :cond_2

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_1

    :cond_2
    move p1, v1

    :goto_1
    return p1
.end method

.method private po5w37(I)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    const/high16 v1, 0x40000000    # 2.0f

    if-eq v0, v1, :cond_3

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingLeft()I

    move-result v2

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingRight()I

    move-result v3

    add-int/2addr v2, v3

    int-to-float v2, v2

    mul-int/lit8 v3, v1, 0x2

    int-to-float v3, v3

    iget v4, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    mul-float/2addr v3, v4

    add-float/2addr v2, v3

    add-int/lit8 v1, v1, -0x1

    int-to-float v1, v1

    mul-float/2addr v1, v4

    add-float/2addr v2, v1

    const/high16 v1, 0x3f800000    # 1.0f

    add-float/2addr v2, v1

    float-to-int v1, v2

    const/high16 v2, -0x80000000

    if-ne v0, v2, :cond_2

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_1

    :cond_2
    move p1, v1

    :cond_3
    :goto_1
    return p1
.end method


# virtual methods
.method public getFillColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintFill:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    move-result v0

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
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintPageFill:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    move-result v0

    return v0
.end method

.method public getRadius()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v0

    return v0
.end method

.method public isCentered()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCentered:Z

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
    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnap:Z

    return v0
.end method

.method public notifyDataSetChanged()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v0

    if-nez v0, :cond_2

    return-void

    :cond_2
    iget v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    if-lt v1, v0, :cond_3

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setCurrentItem(I)V

    return-void

    :cond_3
    iget v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

    if-nez v1, :cond_4

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getWidth()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingLeft()I

    move-result v2

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingRight()I

    move-result v3

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingTop()I

    move-result v4

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getHeight()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingTop()I

    move-result v2

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingBottom()I

    move-result v3

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getPaddingLeft()I

    move-result v4

    :goto_1
    iget v5, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    const/high16 v6, 0x40400000    # 3.0f

    mul-float/2addr v6, v5

    int-to-float v4, v4

    add-float/2addr v4, v5

    int-to-float v7, v2

    add-float/2addr v7, v5

    iget-boolean v8, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCentered:Z

    const/high16 v9, 0x40000000    # 2.0f

    if-eqz v8, :cond_5

    sub-int/2addr v1, v2

    sub-int/2addr v1, v3

    int-to-float v1, v1

    div-float/2addr v1, v9

    int-to-float v2, v0

    mul-float/2addr v2, v6

    div-float/2addr v2, v9

    sub-float/2addr v1, v2

    add-float/2addr v7, v1

    :cond_5
    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v1

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_6

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v1

    div-float/2addr v1, v9

    sub-float/2addr v5, v1

    :cond_6
    const/4 v1, 0x0

    :goto_2
    if-ge v1, v0, :cond_a

    int-to-float v2, v1

    mul-float/2addr v2, v6

    add-float/2addr v2, v7

    iget v3, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

    if-nez v3, :cond_7

    move v3, v4

    goto :goto_3

    :cond_7
    move v3, v2

    move v2, v4

    :goto_3
    iget-object v8, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintPageFill:Landroid/graphics/Paint;

    invoke-virtual {v8}, Landroid/graphics/Paint;->getAlpha()I

    move-result v8

    if-lez v8, :cond_8

    iget-object v8, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintPageFill:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v3, v5, v8}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    :cond_8
    iget v8, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    cmpl-float v9, v5, v8

    if-eqz v9, :cond_9

    iget-object v9, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v3, v8, v9}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    :cond_9
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_a
    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnap:Z

    if-eqz v0, :cond_b

    iget v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnapPage:I

    goto :goto_4

    :cond_b
    iget v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    :goto_4
    int-to-float v1, v1

    mul-float/2addr v1, v6

    if-nez v0, :cond_c

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPageOffset:F

    mul-float/2addr v0, v6

    add-float/2addr v1, v0

    :cond_c
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

    if-nez v0, :cond_d

    add-float/2addr v7, v1

    move v10, v7

    move v7, v4

    move v4, v10

    goto :goto_5

    :cond_d
    add-float/2addr v7, v1

    :goto_5
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintFill:Landroid/graphics/Paint;

    invoke-virtual {p1, v4, v7, v0, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

    if-nez v0, :cond_1

    invoke-direct {p0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->po5w37(I)I

    move-result p1

    invoke-direct {p0, p2}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->bEAMQ7(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setMeasuredDimension(II)V

    goto :goto_1

    :cond_1
    invoke-direct {p0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->bEAMQ7(I)I

    move-result p1

    invoke-direct {p0, p2}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->po5w37(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setMeasuredDimension(II)V

    :goto_1
    return-void
.end method

.method public onPageScrollStateChanged(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mScrollState:I

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;->onPageScrollStateChanged(I)V

    :cond_1
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    iput p2, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPageOffset:F

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;->onPageScrolled(IFI)V

    :cond_1
    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnap:Z

    if-nez v0, :cond_1

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mScrollState:I

    if-nez v0, :cond_2

    :cond_1
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnapPage:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    :cond_2
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

    if-eqz v0, :cond_3

    invoke-interface {v0, p1}, Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;->onPageSelected(I)V

    :cond_3
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;

    invoke-virtual {p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget v0, p1, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;->currentPage:I

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    iget p1, p1, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;->currentPage:I

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnapPage:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->requestLayout()V

    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;

    invoke-direct {v1, v0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;-><init>(Landroid/os/Parcelable;)V

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    iput v0, v1, LvUK9P3/zOFa35/vx6kA6/v8lCG9$m6qjx1;->currentPage:I

    return-object v1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    const/4 v2, 0x0

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_2

    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    and-int/lit16 v0, v0, 0xff

    if-eqz v0, :cond_f

    const/4 v3, 0x3

    if-eq v0, v1, :cond_a

    const/4 v4, 0x2

    if-eq v0, v4, :cond_7

    if-eq v0, v3, :cond_a

    const/4 v3, 0x5

    if-eq v0, v3, :cond_6

    const/4 v3, 0x6

    if-eq v0, v3, :cond_3

    goto/16 :goto_1

    :cond_3
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getActionIndex(Landroid/view/MotionEvent;)I

    move-result v0

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v3

    iget v4, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    if-ne v3, v4, :cond_5

    if-nez v0, :cond_4

    move v2, v1

    :cond_4
    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    :cond_5
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->findPointerIndex(Landroid/view/MotionEvent;I)I

    move-result v0

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result p1

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mLastMotionX:F

    goto/16 :goto_1

    :cond_6
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getActionIndex(Landroid/view/MotionEvent;)I

    move-result v0

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v2

    iput v2, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mLastMotionX:F

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result p1

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    goto/16 :goto_1

    :cond_7
    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->findPointerIndex(Landroid/view/MotionEvent;I)I

    move-result v0

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result p1

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mLastMotionX:F

    sub-float v0, p1, v0

    iget-boolean v2, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mIsDragging:Z

    if-nez v2, :cond_8

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v2

    iget v3, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mTouchSlop:I

    int-to-float v3, v3

    cmpl-float v2, v2, v3

    if-lez v2, :cond_8

    iput-boolean v1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mIsDragging:Z

    :cond_8
    iget-boolean v2, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mIsDragging:Z

    if-eqz v2, :cond_10

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mLastMotionX:F

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->isFakeDragging()Z

    move-result p1

    if-nez p1, :cond_9

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->beginFakeDrag()Z

    move-result p1

    if-eqz p1, :cond_10

    :cond_9
    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->fakeDragBy(F)V

    goto :goto_1

    :cond_a
    iget-boolean v4, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mIsDragging:Z

    if-nez v4, :cond_e

    iget-object v4, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v4}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v4

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->getWidth()I

    move-result v5

    int-to-float v5, v5

    const/high16 v6, 0x40000000    # 2.0f

    div-float v6, v5, v6

    const/high16 v7, 0x40c00000    # 6.0f

    div-float/2addr v5, v7

    iget v7, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    if-lez v7, :cond_c

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v7

    sub-float v8, v6, v5

    cmpg-float v7, v7, v8

    if-gez v7, :cond_c

    if-eq v0, v3, :cond_b

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    sub-int/2addr v0, v1

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    :cond_b
    return v1

    :cond_c
    iget v7, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    sub-int/2addr v4, v1

    if-ge v7, v4, :cond_e

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    add-float/2addr v6, v5

    cmpl-float p1, p1, v6

    if-lez p1, :cond_e

    if-eq v0, v3, :cond_d

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    iget v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    add-int/2addr v0, v1

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    :cond_d
    return v1

    :cond_e
    iput-boolean v2, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mIsDragging:Z

    const/4 p1, -0x1

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->isFakeDragging()Z

    move-result p1

    if-eqz p1, :cond_10

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->endFakeDrag()V

    goto :goto_1

    :cond_f
    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mActivePointerId:I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mLastMotionX:F

    :cond_10
    :goto_1
    return v1

    :cond_11
    :goto_2
    return v2
.end method

.method public setCentered(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCentered:Z

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mCurrentPage:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "DnOI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setFillColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintFill:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    return-void
.end method

.method public setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mListener:Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;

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
    if-eqz p1, :cond_2

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DnO0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_1
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mOrientation:I

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->requestLayout()V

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintPageFill:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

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
    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mRadius:F

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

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
    iput-boolean p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mSnap:Z

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mPaintStroke:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    return-void
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    if-ne v0, p1, :cond_1

    return-void

    :cond_1
    if-eqz v0, :cond_2

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    :cond_2
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    if-eqz v0, :cond_3

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->invalidate()V

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "DnOL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    invoke-virtual {p0, p2}, LvUK9P3/zOFa35/vx6kA6/v8lCG9;->setCurrentItem(I)V

    return-void
.end method
