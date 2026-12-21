.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

.field final synthetic val$offset:I


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->val$offset:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableScrollContentWhenLoaded:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->val$offset:I

    if-gez v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    invoke-interface {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;->scrollContentWhenFinished(I)Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    const/4 v2, 0x0

    if-eqz v0, :cond_2

    filled-new-array {v2, v2}, [I

    move-result-object v3

    invoke-static {v3}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object v3

    invoke-interface {v0, v3}, Landroid/animation/ValueAnimator$AnimatorUpdateListener;->onAnimationUpdate(Landroid/animation/ValueAnimator;)V

    :cond_2
    new-instance v3, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;

    invoke-direct {v3, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;)V

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v4, v4, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-lez v4, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(I)Landroid/animation/ValueAnimator;

    move-result-object v0

    goto/16 :goto_4

    :cond_3
    if-nez v0, :cond_7

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$noMoreData:Z

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeight:I

    neg-int v2, v2

    if-lt v0, v2, :cond_5

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_3

    :cond_5
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeight:I

    neg-int v2, v2

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(I)Landroid/animation/ValueAnimator;

    move-result-object v0

    goto :goto_4

    :cond_6
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(I)Landroid/animation/ValueAnimator;

    move-result-object v0

    goto :goto_4

    :cond_7
    :goto_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_8

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    :cond_8
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v4, 0x1

    invoke-virtual {v0, v2, v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->moveSpinner(IZ)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->resetStatus()V

    :goto_3
    move-object v0, v1

    :goto_4
    if-eqz v0, :cond_9

    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    goto :goto_5

    :cond_9
    invoke-virtual {v3, v1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    :goto_5
    return-void
.end method
