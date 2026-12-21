.class LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;
.super Landroid/animation/AnimatorListenerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->onReleased(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

.field final synthetic val$layout:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;->val$layout:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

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
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->access$100(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;

    move-result-object p1

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/z57wQ4;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->access$200(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->access$200(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;->val$layout:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;->getLayout()Landroid/view/ViewGroup;

    move-result-object p1

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2$1;

    invoke-direct {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$2;)V

    const-wide/16 v1, 0xc8

    invoke-virtual {p1, v0, v1, v2}, Landroid/view/ViewGroup;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
