.class public LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;
.super LvUK9P3/vj/teUXU7/goLTf9/tJlY52;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80$mzpcu5;


# instance fields
.field private pin:Ljava/lang/String;

.field private pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

.field private verifyCurrentPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;-><init>()V

    return-void
.end method

.method private clean()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe63"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->pin:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->cleanPin()V

    return-void
.end method

.method private dhqHm6()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDe6Q"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe6F"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe6P"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->pin:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f1102c8

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->setPinTitle(Ljava/lang/String;)V

    const p1, 0x7f11028a

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->setPinTip(Ljava/lang/String;)V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->verifyCurrentPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->setOnInputListener(LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->verifyCurrentPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;->setChangeMPINVerificationListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80$mzpcu5;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onDestroy()V

    return-void
.end method

.method public onInput()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onPause()V

    return-void
.end method

.method protected onRestart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onRestart()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->clean()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onResume()V

    return-void
.end method

.method public onSucess(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->pin:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->verifyCurrentPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xrRO80;->changeMPINVerification(Ljava/lang/String;)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public verifyCurrentPinFail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->clean()V

    return-void
.end method

.method public verifyCurrentPinSuccrss()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;->dhqHm6()V

    return-void
.end method
