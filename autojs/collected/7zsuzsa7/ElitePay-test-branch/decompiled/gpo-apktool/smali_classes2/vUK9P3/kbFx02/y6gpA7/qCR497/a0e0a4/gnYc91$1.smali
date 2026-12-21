.class LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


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


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->access$000(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    move-result-object v0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    div-int/lit8 p1, p1, 0x2

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setWaveHeight(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;

    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;->access$000(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/gnYc91;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->invalidate()V

    return-void
.end method
