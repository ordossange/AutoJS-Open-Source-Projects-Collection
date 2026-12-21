.class public LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;


# instance fields
.field private mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

.field mWrapperView:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public getSpinnerStyle()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->getSpinnerStyle()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    move-result-object v0

    return-object v0

    :cond_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    if-eqz v1, :cond_2

    return-object v1

    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;

    if-eqz v1, :cond_3

    move-object v1, v0

    check-cast v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    if-eqz v1, :cond_3

    return-object v1

    :cond_3
    if-eqz v0, :cond_5

    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-eqz v1, :cond_4

    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_5

    :cond_4
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Scale:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object v0

    :cond_5
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    return-object v0
.end method

.method public isSupportHorizontalDrag()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->isSupportHorizontalDrag()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public onHorizontalDrag(FII)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onHorizontalDrag(FII)V

    :cond_1
    return-void
.end method

.method public onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V

    :cond_1
    return-void
.end method

.method public onPulling(FIII)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3, p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onPulling(FIII)V

    :cond_1
    return-void
.end method

.method public onReleased(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onReleased(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V

    :cond_1
    return-void
.end method

.method public onReleasing(FIII)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3, p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onReleasing(FIII)V

    :cond_1
    return-void
.end method

.method public onStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V

    :cond_1
    return-void
.end method

.method public onStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    :cond_1
    return-void
.end method

.method public varargs setPrimaryColors([I)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;->mWrapperView:Landroid/view/View;

    instance-of v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v1, :cond_1

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->setPrimaryColors([I)V

    :cond_1
    return-void
.end method
