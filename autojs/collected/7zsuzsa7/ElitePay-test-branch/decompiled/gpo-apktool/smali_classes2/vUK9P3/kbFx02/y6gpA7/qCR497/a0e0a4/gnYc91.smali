.class public LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;
.super Landroid/widget/FrameLayout;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;


# instance fields
.field private mAccentColor:Ljava/lang/Integer;

.field private mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

.field private mEnableHorizontalDrag:Z

.field private mIsRunning:Z

.field private mPrimaryColor:Ljava/lang/Integer;

.field private mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

.field private mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

.field private mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;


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

    invoke-direct {p0, p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mEnableHorizontalDrag:Z

    invoke-direct {p0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    return-object p0
.end method

.method private dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 p3, 0x42c80000    # 100.0f

    invoke-static {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p3

    invoke-virtual {p0, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setMinimumHeight(I)V

    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->isInEditMode()Z

    move-result p3

    const/4 v0, -0x1

    if-eqz p3, :cond_1

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->addView(Landroid/view/View;II)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->addView(Landroid/view/View;II)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    const/16 v0, 0x3e8

    invoke-virtual {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setHeadHeight(I)V

    goto :goto_1

    :cond_1
    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->addView(Landroid/view/View;II)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->addView(Landroid/view/View;II)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->addView(Landroid/view/View;II)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->addView(Landroid/view/View;II)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    const/4 v0, 0x0

    invoke-virtual {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setScaleX(F)V

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setScaleY(F)V

    :goto_1
    sget-object p3, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BezierRadarHeader:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BezierRadarHeader_srlEnableHorizontalDrag:I

    iget-boolean p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mEnableHorizontalDrag:Z

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mEnableHorizontalDrag:Z

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BezierRadarHeader_srlPrimaryColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    const/4 p3, 0x0

    if-eqz p2, :cond_2

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BezierRadarHeader_srlPrimaryColor:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    :cond_2
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BezierRadarHeader_srlAccentColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_3

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BezierRadarHeader_srlAccentColor:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    :cond_3
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public getSpinnerStyle()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Scale:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-object p0
.end method

.method public isSupportHorizontalDrag()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mEnableHorizontalDrag:Z

    return v0
.end method

.method public onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->stopAnim()V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->startReveal()V

    const/16 p1, 0x190

    return p1
.end method

.method public onHorizontalDrag(FII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setWaveOffsetX(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->invalidate()V

    return-void
.end method

.method public onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPulling(FIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {p4, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setHeadHeight(I)V

    iget-object p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    const/4 v0, 0x0

    sub-int/2addr p2, p3

    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    int-to-float p2, p2

    const p3, 0x3ff33333    # 1.9f

    mul-float/2addr p2, p3

    float-to-int p2, p2

    invoke-virtual {p4, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setWaveHeight(I)V

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    invoke-virtual {p2, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;->setFraction(F)V

    iget-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mIsRunning:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->invalidate()V

    :cond_1
    return-void
.end method

.method public onReleased(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p3, 0x1

    iput-boolean p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mIsRunning:Z

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p3, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setHeadHeight(I)V

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->getWaveHeight()I

    move-result v0

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->getWaveHeight()I

    move-result p2

    int-to-double p2, p2

    const-wide v1, 0x3fe999999999999aL    # 0.8

    mul-double/2addr p2, v1

    double-to-int p2, p2

    neg-int v2, p2

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->getWaveHeight()I

    move-result p2

    int-to-float p2, p2

    const p3, 0x3ecccccd    # 0.4f

    mul-float/2addr p2, p3

    float-to-int p2, p2

    neg-int v4, p2

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    filled-new-array/range {v0 .. v5}, [I

    move-result-object p2

    invoke-static {p2}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object p2

    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$1;

    invoke-direct {p3, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)V

    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-instance p3, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {p3}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    const-wide/16 v0, 0x320

    invoke-virtual {p2, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->start()V

    const/4 p2, 0x2

    new-array p2, p2, [F

    fill-array-data p2, :array_0

    invoke-static {p2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p2

    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;

    invoke-direct {p3, p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V

    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {p1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {p2, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    const-wide/16 v0, 0x12c

    invoke-virtual {p2, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance p1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$3;

    invoke-direct {p1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$3;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)V

    invoke-virtual {p2, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->start()V

    return-void

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public onReleasing(FIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->onPulling(FIII)V

    return-void
.end method

.method public onStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object p1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$4;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    invoke-virtual {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/4 p2, 0x1

    if-eq p1, p2, :cond_2

    const/4 p2, 0x2

    if-eq p1, p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setScaleX(F)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setScaleY(F)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;->setAlpha(F)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method public setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mAccentColor:Ljava/lang/Integer;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mDotView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;->setDotColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mRippleView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->setFrontColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setFrontColor(I)V

    return-object p0
.end method

.method public setAccentColorId(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    return-object p0
.end method

.method public setEnableHorizontalDrag(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mEnableHorizontalDrag:Z

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setWaveOffsetX(I)V

    :cond_1
    return-object p0
.end method

.method public setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mPrimaryColor:Ljava/lang/Integer;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mWaveView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setWaveColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mProgressView:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setBackColor(I)V

    return-object p0
.end method

.method public setPrimaryColorId(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    return-object p0
.end method

.method public varargs setPrimaryColors([I)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p1

    const/4 v1, 0x0

    if-lez v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mPrimaryColor:Ljava/lang/Integer;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    aget v0, p1, v0

    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mPrimaryColor:Ljava/lang/Integer;

    :cond_1
    array-length v0, p1

    const/4 v2, 0x1

    if-le v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mAccentColor:Ljava/lang/Integer;

    if-nez v0, :cond_2

    aget p1, p1, v2

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->mAccentColor:Ljava/lang/Integer;

    :cond_2
    return-void
.end method
