.class public LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "hdU0B8"
.end annotation


# instance fields
.field mDamping:F

.field mFrame:I

.field mFrameDelay:I

.field mLastTime:J

.field mOffset:I

.field mVelocity:F

.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;F)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrame:I

    const/16 v0, 0xa

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrameDelay:I

    const v0, 0x3f733333    # 0.95f

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mDamping:F

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mLastTime:J

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mVelocity:F

    iget p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mOffset:I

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animationRunnable:Ljava/lang/Runnable;

    if-ne v0, p0, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    if-nez v0, :cond_3

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mVelocity:F

    float-to-double v0, v0

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mDamping:F

    float-to-double v2, v2

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrame:I

    add-int/lit8 v4, v4, 0x1

    iput v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrame:I

    int-to-double v4, v4

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    mul-double/2addr v0, v2

    double-to-float v0, v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mVelocity:F

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mLastTime:J

    sub-long v2, v0, v2

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mVelocity:F

    long-to-float v2, v2

    const/high16 v3, 0x3f800000    # 1.0f

    mul-float/2addr v2, v3

    const/high16 v5, 0x447a0000    # 1000.0f

    div-float/2addr v2, v5

    mul-float/2addr v4, v2

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpl-float v2, v2, v3

    const/4 v3, 0x0

    if-lez v2, :cond_2

    iput-wide v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mLastTime:J

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mOffset:I

    int-to-float v0, v0

    add-float/2addr v0, v4

    float-to-int v0, v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mOffset:I

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mOffset:I

    mul-int/2addr v0, v1

    const/4 v2, 0x0

    if-lez v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->moveSpinner(IZ)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrameDelay:I

    int-to-long v1, v1

    invoke-virtual {v0, p0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-object v3, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animationRunnable:Ljava/lang/Runnable;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, v2, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->moveSpinner(IZ)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mVelocity:F

    neg-float v1, v1

    float-to-int v1, v1

    invoke-interface {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;->fling(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterLocked:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    cmpl-float v0, v4, v0

    if-lez v0, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean v2, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterLocked:Z

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-object v3, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animationRunnable:Ljava/lang/Runnable;

    :cond_3
    :goto_1
    return-void
.end method

.method public start()Ljava/lang/Runnable;
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    return-object v1

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-eqz v0, :cond_9

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterNoMoreData:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableLoadMore()Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Loading:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-eq v0, v2, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterNoMoreData:Z

    if-eqz v0, :cond_4

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-eqz v0, :cond_4

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableLoadMore()Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeight:I

    neg-int v2, v2

    if-lt v0, v2, :cond_5

    :cond_4
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne v0, v2, :cond_9

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeight:I

    if-le v0, v2, :cond_9

    :cond_5
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mVelocity:F

    const/4 v4, 0x0

    :goto_1
    mul-int v5, v2, v0

    if-lez v5, :cond_9

    float-to-double v5, v3

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mDamping:F

    float-to-double v7, v3

    add-int/lit8 v4, v4, 0x1

    int-to-double v9, v4

    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v7

    mul-double/2addr v5, v7

    double-to-float v3, v5

    iget v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrameDelay:I

    int-to-float v5, v5

    const/high16 v6, 0x3f800000    # 1.0f

    mul-float/2addr v5, v6

    const/high16 v7, 0x447a0000    # 1000.0f

    div-float/2addr v5, v7

    mul-float/2addr v5, v3

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v7

    cmpg-float v6, v7, v6

    if-gez v6, :cond_8

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-eqz v2, :cond_7

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v3, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne v2, v3, :cond_6

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeight:I

    if-gt v0, v2, :cond_7

    :cond_6
    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v3, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-eq v2, v3, :cond_9

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeight:I

    neg-int v2, v2

    if-ge v0, v2, :cond_9

    :cond_7
    return-object v1

    :cond_8
    int-to-float v0, v0

    add-float/2addr v0, v5

    float-to-int v0, v0

    goto :goto_1

    :cond_9
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$hdU0B8;->mFrameDelay:I

    int-to-long v1, v1

    invoke-virtual {v0, p0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->postDelayed(Ljava/lang/Runnable;J)Z

    return-object p0
.end method
