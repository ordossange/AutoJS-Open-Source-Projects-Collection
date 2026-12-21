.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;
.super Landroid/animation/AnimatorListenerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setStateRefreshing()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastRefreshingTime:J

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;->onRefresh(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshHeader:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshHeader:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeight:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderExtendHeight:I

    invoke-interface {p1, v0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;->onStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;->onRefresh(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mOnMultiPurposeListener:LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshHeader:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeight:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$6;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderExtendHeight:I

    invoke-interface {p1, v0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/ddwTi2;->onHeaderStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;II)V

    :cond_3
    return-void
.end method
