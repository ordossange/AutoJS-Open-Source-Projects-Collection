.class public LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;
.super Landroid/view/View;


# instance fields
.field private bounds:Landroid/graphics/Rect;

.field private mBackPaint:Landroid/graphics/Paint;

.field private mColorArray:[I

.field private mProgPaint:Landroid/graphics/Paint;

.field private mProgress:I

.field private mProgressAll:I

.field private mRectF:Landroid/graphics/RectF;

.field private mTextPaint:Landroid/graphics/Paint;

.field private progressText:Ljava/lang/String;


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

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    sget-object p3, LvUK9P3/vj/teUXU7/R$styleable;->CircularProgressView:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    new-instance p2, Landroid/graphics/Rect;

    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->bounds:Landroid/graphics/Rect;

    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    sget-object p3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    sget-object p3, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    const/4 p3, 0x1

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setDither(Z)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    const/high16 v0, 0x40a00000    # 5.0f

    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    const v0, -0x333334

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setDither(Z)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    const/4 p3, 0x5

    const/high16 v0, 0x41200000    # 10.0f

    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p3

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    const/4 p3, 0x2

    const v0, -0xffff01

    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p3

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getContext()Landroid/content/Context;

    move-result-object p3

    const/high16 v0, 0x41600000    # 14.0f

    invoke-static {p3, v0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->z8qBx0(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mTextPaint:Landroid/graphics/Paint;

    const/high16 p3, -0x1000000

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const/high16 v0, 0x7f080000

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getFont(I)Landroid/graphics/Typeface;

    move-result-object p3

    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    const/4 p2, 0x4

    const/4 p3, -0x1

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    const/4 v0, 0x3

    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    if-eq p2, p3, :cond_1

    if-eq v0, p3, :cond_1

    filled-new-array {p2, v0}, [I

    move-result-object p2

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    goto :goto_1

    :cond_1
    const/4 p2, 0x0

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    :goto_1
    const/4 p2, 0x6

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgress:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgress:I

    return p1
.end method

.method private j1NRh9(Landroid/graphics/Canvas;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mTextPaint:Landroid/graphics/Paint;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->progressText:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->bounds:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v4, v2, v3}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredHeight()I

    move-result v1

    iget v2, v0, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    sub-int/2addr v1, v2

    iget v2, v0, Landroid/graphics/Paint$FontMetricsInt;->top:I

    add-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->top:I

    sub-int/2addr v1, v0

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->progressText:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredWidth()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->bounds:Landroid/graphics/Rect;

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    sub-int/2addr v2, v3

    int-to-float v2, v2

    int-to-float v1, v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2, v1, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void
.end method


# virtual methods
.method public getProgress()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgress:I

    return v0
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mRectF:Landroid/graphics/RectF;

    const/4 v4, 0x0

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    const/4 v2, 0x0

    const/high16 v3, 0x43b40000    # 360.0f

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    iget-object v7, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mRectF:Landroid/graphics/RectF;

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgress:I

    mul-int/lit16 v0, v0, 0x168

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgressAll:I

    div-int/2addr v0, v1

    int-to-float v9, v0

    const/4 v10, 0x0

    iget-object v11, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    const v8, 0x43898000    # 275.0f

    move-object v6, p1

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->j1NRh9(Landroid/graphics/Canvas;)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredWidth()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getPaddingLeft()I

    move-result p2

    sub-int/2addr p1, p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getPaddingRight()I

    move-result p2

    sub-int/2addr p1, p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredHeight()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getPaddingTop()I

    move-result v0

    sub-int/2addr p2, v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getPaddingBottom()I

    move-result v0

    sub-int/2addr p2, v0

    if-le p1, p2, :cond_1

    move v0, p2

    goto :goto_1

    :cond_1
    move v0, p1

    :goto_1
    int-to-float v0, v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    invoke-virtual {v2}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v2

    cmpl-float v1, v1, v2

    if-lez v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    goto :goto_2

    :cond_2
    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    :goto_2
    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v1

    sub-float/2addr v0, v1

    float-to-int v0, v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getPaddingLeft()I

    move-result v1

    sub-int/2addr p1, v0

    div-int/lit8 p1, p1, 0x2

    add-int/2addr v1, p1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getPaddingTop()I

    move-result p1

    sub-int/2addr p2, v0

    div-int/lit8 p2, p2, 0x2

    add-int/2addr p1, p2

    new-instance p2, Landroid/graphics/RectF;

    int-to-float v2, v1

    int-to-float v3, p1

    add-int/2addr v1, v0

    int-to-float v1, v1

    add-int/2addr p1, v0

    int-to-float p1, p1

    invoke-direct {p2, v2, v3, v1, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mRectF:Landroid/graphics/RectF;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    if-eqz p1, :cond_3

    array-length p1, p1

    const/4 p2, 0x1

    if-le p1, p2, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    new-instance p2, Landroid/graphics/LinearGradient;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredWidth()I

    move-result v0

    int-to-float v4, v0

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    const/4 v6, 0x0

    sget-object v7, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p2

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_3
    return-void
.end method

.method public setBackColor(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    return-void
.end method

.method public setBackWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mBackPaint:Landroid/graphics/Paint;

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    return-void
.end method

.method public setProgColor(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    return-void
.end method

.method public setProgColor(II)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p2}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p2

    filled-new-array {p1, p2}, [I

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    new-instance p2, Landroid/graphics/LinearGradient;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredWidth()I

    move-result v0

    int-to-float v4, v0

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    const/4 v6, 0x0

    sget-object v7, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p2

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    return-void
.end method

.method public setProgColor([I)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_3

    array-length v0, p1

    const/4 v1, 0x2

    if-ge v0, v1, :cond_1

    goto :goto_2

    :cond_1
    array-length v0, p1

    new-array v0, v0, [I

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    const/4 v0, 0x0

    :goto_1
    array-length v1, p1

    if-ge v0, v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getContext()Landroid/content/Context;

    move-result-object v2

    aget v3, p1, v0

    invoke-static {v2, v3}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result v2

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    new-instance v8, Landroid/graphics/LinearGradient;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->getMeasuredWidth()I

    move-result v0

    int-to-float v4, v0

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mColorArray:[I

    const/4 v6, 0x0

    sget-object v7, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {p1, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    :cond_3
    :goto_2
    return-void
.end method

.method public setProgWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgPaint:Landroid/graphics/Paint;

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    return-void
.end method

.method public setProgress(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgress:I

    const/16 p1, 0x5a

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgressAll(I)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->invalidate()V

    return-void
.end method

.method public setProgress(IJ)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-gtz v0, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgress(I)V

    goto :goto_1

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgress:I

    filled-new-array {v0, p1}, [I

    move-result-object p1

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1$1;-><init>(LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;)V

    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    invoke-direct {v0}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    invoke-virtual {p1, p2, p3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    :goto_1
    return-void
.end method

.method public setProgressAll(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->mProgressAll:I

    return-void
.end method

.method public setProgressText(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->progressText:Ljava/lang/String;

    return-void
.end method
