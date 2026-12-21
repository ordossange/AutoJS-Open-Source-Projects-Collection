.class public LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field amount:Ljava/lang/String;

.field dragonpayReference:LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;

.field email:Ljava/lang/String;

.field mobileNumber:Ljava/lang/String;

.field selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;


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

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mobileNumber:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getEmail()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->email:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeeL"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeet"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->amount:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeex"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->dragonpayReference:LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private loadData()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;->webPortal:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;->webPortal:Landroid/webkit/WebView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$1;)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;->webPortal:Landroid/webkit/WebView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->dragonpayReference:LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;->getDragonpayResponse()LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6$auuyH7;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6$auuyH7;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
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
    const v0, 0x7f0c005d

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_2

    const v0, 0x7f0900c8

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v0, 0x4000000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->finish()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->lNRRb5()V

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
