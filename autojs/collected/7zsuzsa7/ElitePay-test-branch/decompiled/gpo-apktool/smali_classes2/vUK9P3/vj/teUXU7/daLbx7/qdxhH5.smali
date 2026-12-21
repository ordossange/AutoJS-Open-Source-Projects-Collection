.class public LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;
.super Landroid/widget/LinearLayout;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;
    }
.end annotation


# instance fields
.field private INVALIDATE_DURATION:I

.field private mCenterX:F

.field private mCenterY:F

.field private mDispatchUpTouchEventRunnable:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

.field private mIsPressed:Z

.field private mLocationInScreen:[I

.field private mMaxBetweenWidthAndHeight:I

.field private mMaxRevealRadius:I

.field private mMinBetweenWidthAndHeight:I

.field private mPaint:Landroid/graphics/Paint;

.field private mRevealRadius:I

.field private mRevealRadiusGap:I

.field private mShouldDoAnimation:Z

.field private mTargetHeight:I

.field private mTargetWidth:I

.field private mTouchTarget:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mPaint:Landroid/graphics/Paint;

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    const/4 v0, 0x2

    new-array v0, v0, [I

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mShouldDoAnimation:Z

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    const/16 p1, 0x32

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    new-instance p1, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;-><init>(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$1;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mDispatchUpTouchEventRunnable:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->init()V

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
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mPaint:Landroid/graphics/Paint;

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    const/4 p2, 0x2

    new-array p2, p2, [I

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mShouldDoAnimation:Z

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    const/16 p1, 0x32

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    new-instance p1, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;-><init>(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$1;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mDispatchUpTouchEventRunnable:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mPaint:Landroid/graphics/Paint;

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    const/4 p2, 0x2

    new-array p2, p2, [I

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mShouldDoAnimation:Z

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    const/16 p1, 0x32

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    new-instance p1, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;-><init>(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$1;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mDispatchUpTouchEventRunnable:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->init()V

    return-void
.end method

.method private aUZf97(Landroid/view/View;II)Landroid/view/View;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getTouchables()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-direct {p0, v0, p2, p3}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->al0pT1(Landroid/view/View;II)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    return-object v0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTouchTarget:Landroid/view/View;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;Landroid/view/View;II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->al0pT1(Landroid/view/View;II)Z

    move-result p0

    return p0
.end method

.method private al0pT1(Landroid/view/View;II)Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    new-array v0, v0, [I

    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v1, 0x0

    aget v2, v0, v1

    const/4 v3, 0x1

    aget v0, v0, v3

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v4

    add-int/2addr v4, v2

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v5

    add-int/2addr v5, v0

    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    move-result p1

    if-eqz p1, :cond_1

    if-lt p3, v0, :cond_1

    if-gt p3, v5, :cond_1

    if-lt p2, v2, :cond_1

    if-gt p2, v4, :cond_1

    return v3

    :cond_1
    return v1
.end method

.method private bN2JY4(Landroid/view/MotionEvent;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mCenterX:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mCenterY:F

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetWidth:I

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetHeight:I

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetWidth:I

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mMinBetweenWidthAndHeight:I

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetWidth:I

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetHeight:I

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mMaxBetweenWidthAndHeight:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mShouldDoAnimation:Z

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mMinBetweenWidthAndHeight:I

    div-int/lit8 v0, v0, 0x8

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadiusGap:I

    const/4 v0, 0x2

    new-array v0, v0, [I

    invoke-virtual {p2, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    aget p2, v0, p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    aget p1, v0, p1

    sub-int/2addr p2, p1

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mCenterX:F

    float-to-int p1, p1

    sub-int/2addr p1, p2

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetWidth:I

    sub-int/2addr p2, p1

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mMaxRevealRadius:I

    return-void
.end method

.method private init()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->setWillNotDraw(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0502e2

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method


# virtual methods
.method protected dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 12

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mShouldDoAnimation:Z

    if-eqz v0, :cond_4

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTargetWidth:I

    if-lez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTouchTarget:Landroid/view/View;

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mMinBetweenWidthAndHeight:I

    const/4 v2, 0x2

    div-int/2addr v1, v2

    if-le v0, v1, :cond_2

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadiusGap:I

    mul-int/lit8 v1, v1, 0x4

    add-int/2addr v0, v1

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    goto :goto_1

    :cond_2
    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadiusGap:I

    add-int/2addr v0, v1

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->getLocationOnScreen([I)V

    new-array v0, v2, [I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTouchTarget:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v1, 0x0

    aget v2, v0, v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    aget v4, v3, v1

    sub-int v8, v2, v4

    const/4 v2, 0x1

    aget v0, v0, v2

    aget v2, v3, v2

    sub-int v9, v0, v2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTouchTarget:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    add-int v10, v8, v0

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTouchTarget:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    add-int v11, v9, v0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p1, v8, v9, v10, v11}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mCenterX:F

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mCenterY:F

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    int-to-float v3, v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mRevealRadius:I

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mMaxRevealRadius:I

    if-gt p1, v0, :cond_3

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    int-to-long v6, p1

    move-object v5, p0

    invoke-virtual/range {v5 .. v11}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postInvalidateDelayed(JIIII)V

    goto :goto_2

    :cond_3
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    if-nez p1, :cond_4

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mShouldDoAnimation:Z

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    int-to-long v6, p1

    move-object v5, p0

    invoke-virtual/range {v5 .. v11}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postInvalidateDelayed(JIIII)V

    :cond_4
    :goto_2
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    if-nez v2, :cond_1

    invoke-direct {p0, p0, v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->aUZf97(Landroid/view/View;II)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->isClickable()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    move-result v1

    if-eqz v1, :cond_3

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mTouchTarget:Landroid/view/View;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->bN2JY4(Landroid/view/MotionEvent;Landroid/view/View;)V

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postInvalidateDelayed(J)V

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne v2, v1, :cond_2

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    int-to-long v2, v0

    invoke-virtual {p0, v2, v3}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postInvalidateDelayed(J)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mDispatchUpTouchEventRunnable:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    iput-object p1, v0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->event:Landroid/view/MotionEvent;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mDispatchUpTouchEventRunnable:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;

    const-wide/16 v2, 0x28

    invoke-virtual {p0, p1, v2, v3}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postDelayed(Ljava/lang/Runnable;J)Z

    return v1

    :cond_2
    const/4 v1, 0x3

    if-ne v2, v1, :cond_3

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mIsPressed:Z

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->INVALIDATE_DURATION:I

    int-to-long v0, v0

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postInvalidateDelayed(J)V

    :cond_3
    :goto_1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method protected onLayout(ZIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super/range {p0 .. p5}, Landroid/widget/LinearLayout;->onLayout(ZIIII)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->mLocationInScreen:[I

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->getLocationOnScreen([I)V

    return-void
.end method

.method public performClick()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide/16 v0, 0x190

    invoke-virtual {p0, p0, v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->postDelayed(Ljava/lang/Runnable;J)Z

    const/4 v0, 0x1

    return v0
.end method

.method public run()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/widget/LinearLayout;->performClick()Z

    return-void
.end method
