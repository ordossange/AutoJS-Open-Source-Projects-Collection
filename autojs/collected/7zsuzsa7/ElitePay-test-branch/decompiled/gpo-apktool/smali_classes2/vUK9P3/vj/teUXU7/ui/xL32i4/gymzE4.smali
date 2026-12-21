.class public LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;"
    }
.end annotation


# instance fields
.field private adSettingsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

.field adsEvent:LvUK9P3/vj/teUXU7/jb6uj2/m9oL75;

.field item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

.field startTime:J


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

.method private dzBDh8()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->startTime:J

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getContentImageFile()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->ivAd:Landroid/widget/ImageView;

    const v3, 0x7f070124

    invoke-static {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->tvTitle:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->wvDescription:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->wvDescription:Landroid/webkit/WebView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getContentDescription()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeMR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeMW"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Landroid/webkit/WebView;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->wvDescription:Landroid/webkit/WebView;

    new-instance v1, Landroid/webkit/WebViewClient;

    invoke-direct {v1}, Landroid/webkit/WebViewClient;-><init>()V

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getWithExternalLink()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->llExternalLink:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->tvExternalLink:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getExternalLinkName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "DDeM1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    return-void
.end method

.method private initModel()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->adSettingsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    return-void
.end method

.method private lNRRb5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yoEmO4;->tvExternalLink:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->adSettingsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->setGetAdSettingsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;)V

    return-void
.end method


# virtual methods
.method public adAnalyticResponse(Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p1, "DDeMU"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p3}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getExternalLink()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p2

    const-string p3, "DDeMf"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p1, p3, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->startActivity(Landroid/content/Intent;)V

    :cond_1
    return-void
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

.method public getAdPerTypeResponse(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/pYysf5;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public getAdSettingsResponse(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/cwOSf8;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0023

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->startTime:J

    sub-long/2addr v0, v2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v2, 0x7f09007e

    if-eq p1, v2, :cond_2

    const v2, 0x7f0905c2

    if-eq p1, v2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->adSettingsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDeMG"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDeMZ"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-wide v8, v0

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->adSettingsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDeMz"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDeMh"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_1

    :cond_2
    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->adSettingsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->item:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDeMp"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDeMy"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-wide v8, v0

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->finish()V

    :goto_1
    return-void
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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gymzE4;->lNRRb5()V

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
