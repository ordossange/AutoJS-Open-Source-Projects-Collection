.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;
.super Landroid/animation/AnimatorListenerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;->this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;->this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v0, 0x0

    iput-boolean v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterLocked:Z

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;->this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->val$noMoreData:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;->this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setNoMoreData(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;->this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne p1, v0, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1$1;->this$2:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$10;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    :cond_2
    return-void
.end method
