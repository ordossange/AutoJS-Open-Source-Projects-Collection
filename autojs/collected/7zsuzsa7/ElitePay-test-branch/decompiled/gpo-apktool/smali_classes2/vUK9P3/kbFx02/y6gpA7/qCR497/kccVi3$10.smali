.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore(IZZ)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

.field final synthetic val$noMoreData:Z

.field final synthetic val$success:Z


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;ZZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$success:Z

    iput-boolean p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$noMoreData:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Loading:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    const/4 v2, 0x1

    if-ne v0, v1, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshFooter:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshFooter:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$success:Z

    invoke-interface {v0, v1, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;->onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I

    move-result v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v3, v3, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshFooter:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;

    iget-boolean v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$success:Z

    invoke-interface {v1, v3, v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;->onFooterFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;Z)V

    :cond_1
    const v1, 0x7fffffff

    if-ge v0, v1, :cond_7

    iget-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$noMoreData:Z

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-gez v1, :cond_2

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    invoke-interface {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;->g1SXb2()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    move v2, v3

    :goto_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-eqz v2, :cond_3

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeight:I

    neg-int v4, v4

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    goto :goto_2

    :cond_3
    move v2, v3

    :goto_2
    sub-int/2addr v1, v2

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mIsBeingDragged:Z

    if-eqz v2, :cond_4

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    sub-int/2addr v4, v1

    iput v4, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchSpinner:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchY:F

    iput v4, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchY:F

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean v3, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mIsBeingDragged:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-object v12, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v9, v12, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchX:F

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchY:F

    int-to-float v13, v1

    add-float/2addr v4, v13

    iget-object v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v5, v5, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchSlop:I

    mul-int/lit8 v5, v5, 0x2

    int-to-float v5, v5

    add-float v10, v4, v5

    const/4 v11, 0x0

    const/4 v8, 0x0

    move-wide v4, v2

    move-wide v6, v2

    invoke-static/range {v4 .. v11}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v4

    invoke-static {v12, v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->access$201(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;Landroid/view/MotionEvent;)Z

    iget-object v12, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v9, v12, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchX:F

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mTouchY:F

    add-float v10, v4, v13

    const/4 v8, 0x2

    move-wide v4, v2

    invoke-static/range {v4 .. v11}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v2

    invoke-static {v12, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->uMgWR6$301(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;Landroid/view/MotionEvent;)Z

    :cond_4
    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    new-instance v3, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    invoke-direct {v3, p0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;I)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-gez v1, :cond_5

    int-to-long v0, v0

    goto :goto_3

    :cond_5
    const-wide/16 v0, 0x0

    :goto_3
    invoke-virtual {v2, v3, v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_4

    :cond_6
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$noMoreData:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setNoMoreData(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    :cond_7
    :goto_4
    return-void
.end method
