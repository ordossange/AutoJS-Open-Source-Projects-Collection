.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;
.super Landroid/animation/AnimatorListenerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v0, 0x0

    iput-object v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-eq p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableAutoLoadMore:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v0, 0x0

    iput-boolean v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableAutoLoadMore:Z

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->overSpinner()V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v0, 0x1

    iput-boolean v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableAutoLoadMore:Z

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->overSpinner()V

    :goto_1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->getMeasuredWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    int-to-float v0, v0

    iput v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mLastTouchX:F

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    return-void
.end method
