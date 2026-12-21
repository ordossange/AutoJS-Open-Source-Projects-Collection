.class public LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;


# instance fields
.field private amount:Landroid/widget/TextView;

.field private checkApplicationStatus:LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

.field private dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

.field private due_data:Landroid/widget/TextView;

.field private rl_credit:Landroid/widget/RelativeLayout;

.field private tip_loan:Landroid/widget/TextView;

.field private tip_reason:Landroid/widget/TextView;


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
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090434

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->rl_credit:Landroid/widget/RelativeLayout;

    const v0, 0x7f09006c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->amount:Landroid/widget/TextView;

    const v0, 0x7f09011c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->due_data:Landroid/widget/TextView;

    const v0, 0x7f090529

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_loan:Landroid/widget/TextView;

    const v0, 0x7f09052b

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_reason:Landroid/widget/TextView;

    return-void
.end method

.method private initTitle()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f110077

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->title:Landroid/widget/TextView;

    const-string v1, "DDeVJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    if-eqz v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/goLTf9/ounnG8;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeAllActivity()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/goLTf9/ounnG8;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeAllActivity()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeV4"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->startActivity(Landroid/content/Intent;)V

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

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 6

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeVw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->checkApplicationStatus:LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeV1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->initTitle()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dzBDh8()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->checkApplicationStatus:LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

    const-string v0, "DDeVR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;->getReason()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->checkApplicationStatus:LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;->getReason()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_reason:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_reason:Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->checkApplicationStatus:LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;->getReason()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->checkApplicationStatus:LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5;->getCreditDetails()LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5$cfdYF4;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->rl_credit:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->amount:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5$cfdYF4;->getAmount()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v4

    invoke-static {v4, v5}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->due_data:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/qCPxN5$cfdYF4;->wbdZZ4()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->rl_credit:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_loan:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_3
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getReason()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getReason()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_reason:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_reason:Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getReason()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->dspCreateRetailer:LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getCreditDetailsData()LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0$bAQna1;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->rl_credit:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->amount:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0$bAQna1;->getAmount()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->due_data:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0$bAQna1;->wbdZZ4()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->rl_credit:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;->tip_loan:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_6
    :goto_2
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
    const v0, 0x7f0c0036

    return v0
.end method
