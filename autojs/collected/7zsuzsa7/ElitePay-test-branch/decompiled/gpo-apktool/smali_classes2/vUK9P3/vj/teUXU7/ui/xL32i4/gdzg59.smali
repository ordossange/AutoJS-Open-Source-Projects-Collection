.class public LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1$zYxX34;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;",
        ">;",
        "Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1$zYxX34;"
    }
.end annotation


# instance fields
.field private adapter:Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

.field private addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

.field private getQRModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4;

.field private item:Ljava/lang/String;

.field private qrUrl:Ljava/lang/String;

.field private remotePDFViewPager:Les/voghdev/pdfviewpager/library/RemotePDFViewPager;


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

.method private b3u4d5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->qrUrl:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->setDownloadListener()V

    :cond_1
    return-void
.end method

.method private checkPermission()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->pwUE07(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0, p0, p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->s7Ks40(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->b3u4d5()V

    :goto_1
    return-void
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;->setAddGlobeRewardsItemListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1$zYxX34;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->getQRModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4;->setGetQrCodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4$npGZf4;)V

    return-void
.end method

.method private xbOUo7()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;->rlRoot:Landroid/widget/RelativeLayout;

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->removeAllViewsInLayout()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;->rlRoot:Landroid/widget/RelativeLayout;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->remotePDFViewPager:Les/voghdev/pdfviewpager/library/RemotePDFViewPager;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-virtual {v0, v1, v2, v3}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;II)V

    return-void
.end method


# virtual methods
.method public addGlobeRewardsItemSuccessful()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->startActivity(Landroid/content/Intent;)V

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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c006e

    return v0
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-GoPayQRActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->finish()V

    return-void
.end method

.method synthetic lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-GoPayQRActivity(LvUK9P3/vj/teUXU7/uGmoy8/o08AB8;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/o08AB8;->getQRcode()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->qrUrl:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const-string v0, "DDeVU"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->qrUrl:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->setDownloadListener()V

    :cond_1
    return-void
.end method

.method synthetic lambda$onEasyPermissionDenied$0$com-vj-gcashperaoutlet-ui-activity-GoPayQRActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->finish()V

    :goto_1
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeVf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->item:Ljava/lang/String;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const-string p1, "DDeVG"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->qrUrl:Ljava/lang/String;

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->getQRModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d9uyu4;

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->checkPermission()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->lNRRb5()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const p1, 0x7f11018a

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->getString(I)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x1

    invoke-virtual {p0, p2, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->sF5qg6(Ljava/lang/String;Z)V

    new-instance p2, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->getString(I)Ljava/lang/String;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59$$w5EQ72;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;)V

    const/16 v1, 0x8

    invoke-direct {p2, p0, v1, p1, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public varargs onEasyPermissionGranted(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->b3u4d5()V

    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;->pbBar:Landroid/widget/ProgressBar;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    const-string p1, "DDeVZ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onProgressUpdate(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/vhTtC0;->pbBar:Landroid/widget/ProgressBar;

    const/16 v0, 0x8

    invoke-virtual {p2, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    new-instance p2, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    invoke-static {p1}, Les/voghdev/pdfviewpager/library/util/FileUtil;->extractFileNameFromURL(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p0, p1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->adapter:Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->remotePDFViewPager:Les/voghdev/pdfviewpager/library/RemotePDFViewPager;

    invoke-virtual {p1, p2}, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->xbOUo7()V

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

.method protected setDownloadListener()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->qrUrl:Ljava/lang/String;

    invoke-direct {v0, p0, v1, p0}, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;-><init>(Landroid/content/Context;Ljava/lang/String;Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gdzg59;->remotePDFViewPager:Les/voghdev/pdfviewpager/library/RemotePDFViewPager;

    const v1, 0x7f0903b9

    invoke-virtual {v0, v1}, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->setId(I)V

    return-void
.end method
