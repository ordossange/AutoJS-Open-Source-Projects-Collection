.class public LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;


# instance fields
.field protected boundary:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;

.field protected mActionEvent:Landroid/view/MotionEvent;

.field protected mEnableLoadMoreWhenContentNotFull:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b0hnV8(Landroid/view/View;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->boundary:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;->b0hnV8(Landroid/view/View;)Z

    move-result p1

    return p1

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->mActionEvent:Landroid/view/MotionEvent;

    invoke-static {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/g0cq95;->b0hnV8(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public g1SXb2(Landroid/view/View;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->boundary:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;->g1SXb2(Landroid/view/View;)Z

    move-result p1

    return p1

    :cond_1
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->mEnableLoadMoreWhenContentNotFull:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->mActionEvent:Landroid/view/MotionEvent;

    invoke-static {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/g0cq95;->iTzUj4(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1

    :cond_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->mActionEvent:Landroid/view/MotionEvent;

    invoke-static {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/g0cq95;->g1SXb2(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method setActionEvent(Landroid/view/MotionEvent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->mActionEvent:Landroid/view/MotionEvent;

    return-void
.end method

.method public setEnableLoadMoreWhenContentNotFull(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->mEnableLoadMoreWhenContentNotFull:Z

    return-void
.end method

.method setScrollBoundaryDecider(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->boundary:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;

    return-void
.end method
