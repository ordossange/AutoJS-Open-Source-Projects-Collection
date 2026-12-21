.class public LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3$oIIQy2;


# instance fields
.field private activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

.field private amount:Landroid/widget/TextView;

.field private desc:Landroid/widget/TextView;

.field private desc_header:Landroid/widget/ImageView;

.field private markCreditPaidModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;

.field private name:Landroid/widget/TextView;

.field private tv_id:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;-><init>()V

    return-void
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->title:Landroid/widget/TextView;

    const-string v1, "DDeA4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f110090

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f0900f6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->desc_header:Landroid/widget/ImageView;

    const v0, 0x7f0900f5

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->desc:Landroid/widget/TextView;

    const v0, 0x7f09036e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->name:Landroid/widget/TextView;

    const v0, 0x7f09006c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->amount:Landroid/widget/TextView;

    const v0, 0x7f0905cf

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->tv_id:Landroid/widget/TextView;

    return-void
.end method

.method private pBhdS9()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->tv_id:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeAw"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->amount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeA1"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getMoney()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->name:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->desc:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getStoreName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerPhoto()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->desc_header:Landroid/widget/ImageView;

    const v2, 0x7f070206

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_1
    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->markCreditPaidModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeAR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getMoney()D

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;->markCreditPaid(Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V

    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public markCreditPaidSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeAW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->finish()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeAU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->markCreditPaidModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3;->setMarkCreditPaidListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jtHCg3$oIIQy2;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;->pBhdS9()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c007f

    return v0
.end method
