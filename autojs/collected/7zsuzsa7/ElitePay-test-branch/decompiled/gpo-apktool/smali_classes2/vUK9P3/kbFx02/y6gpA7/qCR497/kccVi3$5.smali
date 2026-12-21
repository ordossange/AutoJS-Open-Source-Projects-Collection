.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$5;
.super Landroid/animation/AnimatorListenerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setStateLoading()V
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
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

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
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$5;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setStateDirectLoading()V

    return-void
.end method
