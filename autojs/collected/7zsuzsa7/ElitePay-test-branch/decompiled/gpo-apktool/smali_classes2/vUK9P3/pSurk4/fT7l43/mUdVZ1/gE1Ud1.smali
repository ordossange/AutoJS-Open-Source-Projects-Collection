.class public LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;
.super Landroid/view/View;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;,
        LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private barColor:I

.field private barExtraLength:F

.field private barGrowingFromFront:Z

.field private final barLength:I

.field private final barMaxLength:I

.field private barPaint:Landroid/graphics/Paint;

.field private barSpinCycleTime:D

.field private barWidth:I

.field private callback:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;

.field private circleBounds:Landroid/graphics/RectF;

.field private circleRadius:I

.field private fillRadius:Z

.field private isSpinning:Z

.field private lastTimeAnimated:J

.field private linearProgress:Z

.field private mProgress:F

.field private mTargetProgress:F

.field private final pauseGrowingTime:J

.field private pausedTimeWithoutGrowing:J

.field private rimColor:I

.field private rimPaint:Landroid/graphics/Paint;

.field private rimWidth:I

.field private shouldAnimate:Z

.field private spinSpeed:F

.field private timeStartGrowing:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DnZn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/16 p1, 0x10

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barLength:I

    const/16 p1, 0x10e

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barMaxLength:I

    const-wide/16 v0, 0xc8

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pauseGrowingTime:J

    const/16 p1, 0x1c

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    const/4 p1, 0x4

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->fillRadius:Z

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->timeStartGrowing:D

    const-wide v0, 0x407cc00000000000L    # 460.0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barSpinCycleTime:D

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barExtraLength:F

    const/4 v1, 0x1

    iput-boolean v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barGrowingFromFront:Z

    const-wide/16 v1, 0x0

    iput-wide v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pausedTimeWithoutGrowing:J

    const/high16 v3, -0x56000000

    iput v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    const v3, 0xffffff

    iput v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    iput-object v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    iput-object v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    new-instance v3, Landroid/graphics/RectF;

    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    iput-object v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    const/high16 v3, 0x43660000    # 230.0f

    iput v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    iput-wide v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    iput-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->tMcyw1()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/16 v0, 0x10

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barLength:I

    const/16 v0, 0x10e

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barMaxLength:I

    const-wide/16 v0, 0xc8

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pauseGrowingTime:J

    const/16 v0, 0x1c

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    const/4 v0, 0x4

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->fillRadius:Z

    const-wide/16 v1, 0x0

    iput-wide v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->timeStartGrowing:D

    const-wide v1, 0x407cc00000000000L    # 460.0

    iput-wide v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barSpinCycleTime:D

    const/4 v1, 0x0

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barExtraLength:F

    const/4 v2, 0x1

    iput-boolean v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barGrowingFromFront:Z

    const-wide/16 v2, 0x0

    iput-wide v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pausedTimeWithoutGrowing:J

    const/high16 v4, -0x56000000

    iput v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    const v4, 0xffffff

    iput v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    iput-object v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    iput-object v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    const/high16 v4, 0x43660000    # 230.0f

    iput v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    iput-wide v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    sget-object v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->parseAttributes(Landroid/content/res/TypedArray;)V

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->tMcyw1()V

    return-void
.end method

.method private eP80T7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void
.end method

.method private pUkbq6()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->callback:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;

    if-eqz v0, :cond_1

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    const/high16 v1, 0x42c80000    # 100.0f

    mul-float/2addr v0, v1

    const/high16 v2, 0x43b40000    # 360.0f

    div-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    int-to-float v0, v0

    div-float/2addr v0, v1

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->callback:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;

    invoke-interface {v1, v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;->onProgressUpdate(F)V

    :cond_1
    return-void
.end method

.method private pUkbq6(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->callback:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;->onProgressUpdate(F)V

    :cond_1
    return-void
.end method

.method private parseAttributes(Landroid/content/res/TypedArray;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    int-to-float v1, v1

    const/4 v2, 0x1

    invoke-static {v2, v1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    int-to-float v1, v1

    invoke-static {v2, v1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    int-to-float v1, v1

    invoke-static {v2, v1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    float-to-int v0, v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_circleRadius:I

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    int-to-float v1, v1

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    float-to-int v0, v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_fillRadius:I

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->fillRadius:Z

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_barWidth:I

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    int-to-float v2, v2

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    float-to-int v0, v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_rimWidth:I

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    int-to-float v2, v2

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    float-to-int v0, v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_spinSpeed:I

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    const/high16 v3, 0x43b40000    # 360.0f

    div-float/2addr v2, v3

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    mul-float/2addr v0, v3

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_barSpinCycleTime:I

    iget-wide v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barSpinCycleTime:D

    double-to-int v2, v2

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    int-to-double v2, v0

    iput-wide v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barSpinCycleTime:D

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_barColor:I

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_rimColor:I

    iget v2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_linearProgress:I

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->linearProgress:Z

    sget v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel_mn_progressIndeterminate:I

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spin()V

    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private qLXVV5(J)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pausedTimeWithoutGrowing:J

    const-wide/16 v2, 0xc8

    cmp-long v2, v0, v2

    if-ltz v2, :cond_3

    iget-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->timeStartGrowing:D

    long-to-double p1, p1

    add-double/2addr v0, p1

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->timeStartGrowing:D

    iget-wide p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barSpinCycleTime:D

    cmpl-double v2, v0, p1

    if-lez v2, :cond_1

    sub-double/2addr v0, p1

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->timeStartGrowing:D

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pausedTimeWithoutGrowing:J

    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barGrowingFromFront:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barGrowingFromFront:Z

    :cond_1
    iget-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->timeStartGrowing:D

    div-double/2addr v0, p1

    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    add-double/2addr v0, p1

    const-wide p1, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide p1

    double-to-float p1, p1

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr p1, p2

    const/high16 p2, 0x3f000000    # 0.5f

    add-float/2addr p1, p2

    iget-boolean p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barGrowingFromFront:Z

    const/high16 v0, 0x437e0000    # 254.0f

    if-eqz p2, :cond_2

    mul-float/2addr p1, v0

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barExtraLength:F

    goto :goto_1

    :cond_2
    const/high16 p2, 0x3f800000    # 1.0f

    sub-float/2addr p2, p1

    mul-float/2addr p2, v0

    iget p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barExtraLength:F

    sub-float/2addr v0, p2

    add-float/2addr p1, v0

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iput p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barExtraLength:F

    goto :goto_1

    :cond_3
    add-long/2addr v0, p1

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pausedTimeWithoutGrowing:J

    :goto_1
    return-void
.end method

.method private tMcyw1()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v1, "DnZD"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->shouldAnimate:Z

    return-void
.end method

.method private wGRf39(II)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingTop()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingBottom()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingLeft()I

    move-result v2

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingRight()I

    move-result v3

    iget-boolean v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->fillRadius:Z

    if-nez v4, :cond_1

    sub-int/2addr p1, v2

    sub-int/2addr p1, v3

    sub-int v3, p2, v1

    sub-int/2addr v3, v0

    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    mul-int/lit8 v4, v4, 0x2

    iget v5, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    mul-int/lit8 v5, v5, 0x2

    sub-int/2addr v4, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v3

    sub-int/2addr p1, v3

    div-int/lit8 p1, p1, 0x2

    add-int/2addr p1, v2

    sub-int/2addr p2, v0

    sub-int/2addr p2, v1

    sub-int/2addr p2, v3

    div-int/lit8 p2, p2, 0x2

    add-int/2addr p2, v0

    new-instance v0, Landroid/graphics/RectF;

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    add-int v2, p1, v1

    int-to-float v2, v2

    add-int v4, p2, v1

    int-to-float v4, v4

    add-int/2addr p1, v3

    sub-int/2addr p1, v1

    int-to-float p1, p1

    add-int/2addr p2, v3

    sub-int/2addr p2, v1

    int-to-float p2, p2

    invoke-direct {v0, v2, v4, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    goto :goto_1

    :cond_1
    new-instance v4, Landroid/graphics/RectF;

    iget v5, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    add-int/2addr v2, v5

    int-to-float v2, v2

    add-int/2addr v0, v5

    int-to-float v0, v0

    sub-int/2addr p1, v3

    sub-int/2addr p1, v5

    int-to-float p1, p1

    sub-int/2addr p2, v1

    sub-int/2addr p2, v5

    int-to-float p2, p2

    invoke-direct {v4, v2, v0, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    iput-object v4, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    :goto_1
    return-void
.end method


# virtual methods
.method public getBarColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    return v0
.end method

.method public getBarWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    return v0
.end method

.method public getCircleRadius()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    return v0
.end method

.method public getProgress()F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-eqz v0, :cond_1

    const/high16 v0, -0x40800000    # -1.0f

    goto :goto_1

    :cond_1
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    const/high16 v1, 0x43b40000    # 360.0f

    div-float/2addr v0, v1

    :goto_1
    return v0
.end method

.method public getRimColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    return v0
.end method

.method public getRimWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    return v0
.end method

.method public getSpinSpeed()F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    const/high16 v1, 0x43b40000    # 360.0f

    div-float/2addr v0, v1

    return v0
.end method

.method public isSpinning()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    return v0
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    const/4 v4, 0x0

    iget-object v5, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimPaint:Landroid/graphics/Paint;

    const/high16 v2, 0x43b40000    # 360.0f

    const/high16 v3, 0x43b40000    # 360.0f

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->shouldAnimate:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    const/4 v1, 0x0

    const/high16 v2, 0x42b40000    # 90.0f

    const/high16 v3, 0x447a0000    # 1000.0f

    const/4 v4, 0x1

    const/high16 v5, 0x43b40000    # 360.0f

    if-eqz v0, :cond_4

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    sub-long/2addr v6, v8

    long-to-float v0, v6

    iget v8, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    mul-float/2addr v0, v8

    div-float/2addr v0, v3

    invoke-direct {p0, v6, v7}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->qLXVV5(J)V

    iget v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    add-float/2addr v3, v0

    iput v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    cmpl-float v0, v3, v5

    if-lez v0, :cond_2

    sub-float/2addr v3, v5

    iput v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    const/high16 v0, -0x40800000    # -1.0f

    invoke-direct {p0, v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pUkbq6(F)V

    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v5

    iput-wide v5, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    sub-float/2addr v0, v2

    const/high16 v2, 0x41800000    # 16.0f

    iget v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barExtraLength:F

    add-float/2addr v3, v2

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isInEditMode()Z

    move-result v2

    if-eqz v2, :cond_3

    const/high16 v3, 0x43070000    # 135.0f

    move v7, v1

    goto :goto_1

    :cond_3
    move v7, v0

    :goto_1
    move v8, v3

    iget-object v6, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    const/4 v9, 0x0

    iget-object v10, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    move-object v5, p1

    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    goto/16 :goto_4

    :cond_4
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iget v6, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    cmpl-float v6, v0, v6

    if-eqz v6, :cond_5

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    iget-wide v8, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    sub-long/2addr v6, v8

    long-to-float v6, v6

    div-float/2addr v6, v3

    iget v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    mul-float/2addr v6, v3

    iget v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    add-float/2addr v3, v6

    iget v6, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    invoke-static {v3, v6}, Ljava/lang/Math;->min(FF)F

    move-result v3

    iput v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    iput-wide v6, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    goto :goto_2

    :cond_5
    const/4 v3, 0x0

    move v4, v3

    :goto_2
    iget v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    cmpl-float v0, v0, v3

    if-eqz v0, :cond_6

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pUkbq6()V

    :cond_6
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iget-boolean v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->linearProgress:Z

    if-nez v3, :cond_7

    div-float/2addr v0, v5

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float v0, v1, v0

    float-to-double v6, v0

    const/high16 v0, 0x40800000    # 4.0f

    float-to-double v8, v0

    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v6

    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    sub-double v6, v8, v6

    double-to-float v0, v6

    mul-float/2addr v0, v5

    iget v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    div-float/2addr v3, v5

    sub-float/2addr v1, v3

    float-to-double v6, v1

    const/high16 v1, 0x40000000    # 2.0f

    float-to-double v10, v1

    invoke-static {v6, v7, v10, v11}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v6

    sub-double/2addr v8, v6

    double-to-float v1, v8

    mul-float/2addr v1, v5

    move v12, v1

    move v1, v0

    move v0, v12

    :cond_7
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isInEditMode()Z

    move-result v3

    if-eqz v3, :cond_8

    move v9, v5

    goto :goto_3

    :cond_8
    move v9, v0

    :goto_3
    iget-object v7, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleBounds:Landroid/graphics/RectF;

    sub-float v8, v1, v2

    const/4 v10, 0x0

    iget-object v11, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barPaint:Landroid/graphics/Paint;

    move-object v6, p1

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    :goto_4
    if-eqz v4, :cond_9

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_9
    return-void
.end method

.method protected onMeasure(II)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingLeft()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingRight()I

    move-result v1

    add-int/2addr v0, v1

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingTop()I

    move-result v2

    add-int/2addr v1, v2

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getPaddingBottom()I

    move-result v2

    add-int/2addr v1, v2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v3

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    const/high16 v4, -0x80000000

    const/high16 v5, 0x40000000    # 2.0f

    if-ne v2, v5, :cond_1

    move v0, p1

    goto :goto_1

    :cond_1
    if-ne v2, v4, :cond_2

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result v0

    :cond_2
    :goto_1
    if-eq v3, v5, :cond_4

    if-ne v2, v5, :cond_3

    goto :goto_2

    :cond_3
    if-ne v3, v4, :cond_5

    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    move-result v1

    goto :goto_3

    :cond_4
    :goto_2
    move v1, p2

    :cond_5
    :goto_3
    invoke-virtual {p0, v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->setMeasuredDimension(II)V

    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;

    if-nez v0, :cond_1

    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_1
    check-cast p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;

    invoke-virtual {p1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mProgress:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mTargetProgress:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    iget-boolean v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->isSpinning:Z

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->spinSpeed:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barWidth:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barColor:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimWidth:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimColor:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    iget v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->circleRadius:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    iget-boolean v0, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->linearProgress:Z

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->linearProgress:Z

    iget-boolean p1, p1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->fillRadius:Z

    iput-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->fillRadius:Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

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

    new-instance v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;

    invoke-direct {v1, v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;-><init>(Landroid/os/Parcelable;)V

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mProgress:F

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->mTargetProgress:F

    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    iput-boolean v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->isSpinning:Z

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->spinSpeed:F

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barWidth:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->barColor:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimWidth:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->rimColor:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    iput v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->circleRadius:I

    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->linearProgress:Z

    iput-boolean v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->linearProgress:Z

    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->fillRadius:Z

    iput-boolean v0, v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$oqXXK3;->fillRadius:Z

    return-object v1
.end method

.method protected onSizeChanged(IIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    invoke-direct {p0, p1, p2}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->wGRf39(II)V

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->eP80T7()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    return-void
.end method

.method protected onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    if-nez p2, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    :cond_1
    return-void
.end method

.method public resetCount()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    return-void
.end method

.method public setBarColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barColor:I

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->eP80T7()V

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_1
    return-void
.end method

.method public setBarWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->barWidth:I

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_1
    return-void
.end method

.method public setCallback(LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->callback:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1$mVQcu4;

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pUkbq6()V

    :cond_1
    return-void
.end method

.method public setCircleRadius(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->circleRadius:I

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_1
    return-void
.end method

.method public setInstantProgress(F)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v2, p1, v0

    if-lez v2, :cond_2

    sub-float/2addr p1, v0

    goto :goto_1

    :cond_2
    cmpg-float v0, p1, v1

    if-gez v0, :cond_3

    move p1, v1

    :cond_3
    :goto_1
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    cmpl-float v0, p1, v0

    if-nez v0, :cond_4

    return-void

    :cond_4
    const/high16 v0, 0x43b40000    # 360.0f

    mul-float/2addr p1, v0

    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    return-void
.end method

.method public setLinearProgress(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->linearProgress:Z

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_1
    return-void
.end method

.method public setProgress(F)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->pUkbq6()V

    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v2, p1, v0

    if-lez v2, :cond_2

    sub-float/2addr p1, v0

    goto :goto_1

    :cond_2
    cmpg-float v0, p1, v1

    if-gez v0, :cond_3

    move p1, v1

    :cond_3
    :goto_1
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    cmpl-float v1, p1, v0

    if-nez v1, :cond_4

    return-void

    :cond_4
    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    cmpl-float v0, v1, v0

    if-nez v0, :cond_5

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    :cond_5
    const/high16 v0, 0x43b40000    # 360.0f

    mul-float/2addr p1, v0

    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    return-void
.end method

.method public setRimColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimColor:I

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->eP80T7()V

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_1
    return-void
.end method

.method public setRimWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->rimWidth:I

    iget-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    :cond_1
    return-void
.end method

.method public setSpinSpeed(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x43b40000    # 360.0f

    mul-float/2addr p1, v0

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spinSpeed:F

    return-void
.end method

.method public spin()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->lastTimeAnimated:J

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    return-void
.end method

.method public stopSpinning()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->isSpinning:Z

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mProgress:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->mTargetProgress:F

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->invalidate()V

    return-void
.end method
