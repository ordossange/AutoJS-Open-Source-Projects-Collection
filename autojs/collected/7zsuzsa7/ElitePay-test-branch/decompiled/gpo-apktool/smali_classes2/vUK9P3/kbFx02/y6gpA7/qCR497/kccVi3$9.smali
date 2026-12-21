.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh(IZ)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

.field final synthetic val$success:Z


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->val$success:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne v0, v1, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshHeader:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshHeader:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->val$success:Z

    invoke-interface {v0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;->onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I

    move-result v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshHeader:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;

    iget-boolean v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->val$success:Z

    invoke-interface {v1, v2, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;->onHeaderFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;Z)V

    :cond_1
    const v1, 0x7fffffff

    if-ge v0, v1, :cond_6

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mIsBeingDragged:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput v2, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchSpinner:I

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v3, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchY:F

    iput v3, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchY:F

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean v2, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mIsBeingDragged:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v8, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchX:F

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchY:F

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    int-to-float v4, v4

    add-float/2addr v3, v4

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchSlop:I

    mul-int/lit8 v4, v4, 0x2

    int-to-float v4, v4

    sub-float v9, v3, v4

    const/4 v10, 0x0

    const/4 v7, 0x0

    move-wide v3, v11

    move-wide v5, v11

    invoke-static/range {v3 .. v10}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v3

    invoke-static {v1, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->access$001(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;Landroid/view/MotionEvent;)Z

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v8, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchX:F

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchY:F

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    int-to-float v4, v4

    add-float v9, v3, v4

    const/4 v7, 0x2

    move-wide v3, v11

    invoke-static/range {v3 .. v10}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v3

    invoke-static {v1, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->access$101(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;Landroid/view/MotionEvent;)Z

    :cond_2
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-lez v1, :cond_4

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v3, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mReboundInterpolator:Landroid/view/animation/Interpolator;

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mReboundDuration:I

    invoke-virtual {v1, v2, v0, v3, v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(IILandroid/view/animation/Interpolator;I)Landroid/animation/ValueAnimator;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableScrollContentWhenRefreshed:Z

    if-eqz v1, :cond_3

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    invoke-interface {v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;->scrollContentWhenFinished(I)Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    move-result-object v1

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    if-eqz v0, :cond_6

    if-eqz v1, :cond_6

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    goto :goto_2

    :cond_4
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-gez v1, :cond_5

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v3, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mReboundInterpolator:Landroid/view/animation/Interpolator;

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mReboundDuration:I

    invoke-virtual {v1, v2, v0, v3, v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(IILandroid/view/animation/Interpolator;I)Landroid/animation/ValueAnimator;

    goto :goto_2

    :cond_5
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x1

    invoke-virtual {v0, v2, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->moveSpinner(IZ)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$9;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->resetStatus()V

    :cond_6
    :goto_2
    return-void
.end method
