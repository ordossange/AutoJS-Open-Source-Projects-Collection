.class public LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "dwP1R5"
.end annotation


# instance fields
.field mFrame:I

.field mFrameDelay:I

.field mLastTime:J

.field mOffset:F

.field mSmoothDistance:I

.field mVelocity:F

.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;FI)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    const/16 v0, 0xa

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrameDelay:I

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mOffset:F

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mSmoothDistance:I

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide p2

    iput-wide p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mLastTime:J

    iget p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrameDelay:I

    int-to-long p2, p2

    invoke-virtual {p1, p0, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animationRunnable:Ljava/lang/Runnable;

    if-ne v0, p0, :cond_4

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mSmoothDistance:I

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    if-lt v0, v1, :cond_2

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mSmoothDistance:I

    if-eqz v0, :cond_1

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    float-to-double v0, v0

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    int-to-double v2, v2

    const-wide v4, 0x3fdcccccc0000000L    # 0.44999998807907104

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    mul-double/2addr v0, v2

    double-to-float v0, v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    goto :goto_1

    :cond_1
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    float-to-double v0, v0

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    int-to-double v2, v2

    const-wide v4, 0x3feb333340000000L    # 0.8500000238418579

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    mul-double/2addr v0, v2

    double-to-float v0, v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    goto :goto_1

    :cond_2
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    float-to-double v0, v0

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrame:I

    int-to-double v2, v2

    const-wide v4, 0x3fee666660000000L    # 0.949999988079071

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    mul-double/2addr v0, v2

    double-to-float v0, v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    :goto_1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mLastTime:J

    sub-long v2, v0, v2

    long-to-float v2, v2

    const/high16 v3, 0x3f800000    # 1.0f

    mul-float/2addr v2, v3

    const/high16 v4, 0x447a0000    # 1000.0f

    div-float/2addr v2, v4

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mVelocity:F

    mul-float/2addr v4, v2

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_3

    iput-wide v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mLastTime:J

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mOffset:F

    add-float/2addr v0, v4

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mOffset:F

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->moveSpinnerInfinitely(F)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mFrameDelay:I

    int-to-long v1, v1

    invoke-virtual {v0, p0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_2

    :cond_3
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x0

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animationRunnable:Ljava/lang/Runnable;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mSmoothDistance:I

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    if-lt v0, v1, :cond_4

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mSmoothDistance:I

    sub-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->fJpO43(I)F

    move-result v0

    float-to-int v0, v0

    const/16 v1, 0x1e

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/16 v1, 0x64

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    mul-int/lit8 v0, v0, 0xa

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$dwP1R5;->mSmoothDistance:I

    const/4 v3, 0x0

    iget-object v4, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mReboundInterpolator:Landroid/view/animation/Interpolator;

    invoke-virtual {v1, v2, v3, v4, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(IILandroid/view/animation/Interpolator;I)Landroid/animation/ValueAnimator;

    :cond_4
    :goto_2
    return-void
.end method
