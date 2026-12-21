.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2$1;
.super Landroid/animation/AnimatorListenerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->startTwoLevel(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;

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
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2$1;->this$1:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    return-void
.end method
