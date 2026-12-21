.class public LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field private language:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    return-void
.end method

.method private wnrsY8(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;->ivChooseEng:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;->ivChooseTag:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method


# virtual methods
.method public changeLanguage(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    const-string v1, "DDelC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Landroid/content/Intent;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v2, 0x10008000

    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->getIntent()Landroid/content/Intent;

    move-result-object v2

    const-string v3, "DDel3"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method protected disableTitleBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c009e

    return v0
.end method

.method public onBackPressed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->finish()V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    const v1, 0x7f0905c0

    const/16 v2, 0x8

    const/4 v3, 0x0

    if-ne v0, v1, :cond_1

    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->ENGLISH:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->changeLanguage(Ljava/lang/String;)V

    invoke-direct {p0, v3, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->wnrsY8(II)V

    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->ENGLISH:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->language:Ljava/lang/String;

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    const v1, 0x7f090644

    if-ne v0, v1, :cond_2

    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->FILIPINO:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->changeLanguage(Ljava/lang/String;)V

    invoke-direct {p0, v2, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->wnrsY8(II)V

    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->FILIPINO:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->language:Ljava/lang/String;

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-ne p1, v0, :cond_3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->finish()V

    :cond_3
    :goto_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDelQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->language:Ljava/lang/String;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->ENGLISH:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->language:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/16 v0, 0x8

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-direct {p0, v1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->wnrsY8(II)V

    goto :goto_1

    :cond_1
    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->FILIPINO:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->language:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-direct {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->wnrsY8(II)V

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;->tvTaglish:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;->tvEnglish:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/oJBRY8;->back:Landroid/widget/ImageView;

    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
