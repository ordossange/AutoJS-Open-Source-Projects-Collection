.class public LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;
.super Lcom/trello/rxlifecycle2/components/support/RxFragment;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;


# static fields
.field protected static final TAG:Ljava/lang/String;


# instance fields
.field public mContext:Landroid/content/Context;

.field private mPermissionCallBack:LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

.field private mPermissions:[Ljava/lang/String;

.field private mRequestCode:I

.field protected preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "nG5"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Lcom/trello/rxlifecycle2/components/support/RxFragment;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxFragment;->onActivityCreated(Landroid/os/Bundle;)V

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/trello/rxlifecycle2/components/support/RxFragment;->onActivityResult(IILandroid/content/Intent;)V

    const/16 p2, 0x3ebd

    if-ne p1, p2, :cond_2

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mContext:Landroid/content/Context;

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mPermissions:[Ljava/lang/String;

    invoke-static {p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mRequestCode:I

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mPermissions:[Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mRequestCode:I

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mPermissions:[Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->onEasyPermissionDenied(I[Ljava/lang/String;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxFragment;->onAttach(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mContext:Landroid/content/Context;

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxFragment;->onCreate(Landroid/os/Bundle;)V

    sget-object p1, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->TAG:Ljava/lang/String;

    const-string v0, "nG9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    return-void
.end method

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mPermissionCallBack:LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/trello/rxlifecycle2/components/support/RxFragment;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    invoke-static {p0, p1, p2, p3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->onRequestPermissionsResult(Ljava/lang/Object;I[Ljava/lang/String;[I)V

    return-void
.end method

.method protected requestPermission(I[Ljava/lang/String;Ljava/lang/String;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mRequestCode:I

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mPermissionCallBack:LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    iput-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mPermissions:[Ljava/lang/String;

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->with(Landroidx/fragment/app/Fragment;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p4

    invoke-virtual {p4, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p1

    invoke-virtual {p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p1

    invoke-virtual {p1, p3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->request()V

    return-void
.end method

.method public sF5qg6(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public sF5qg6(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/Toast;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/Toast;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/cpB543/pWL1t3/R$layout;->view_custom_toast:I

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    sget v2, LvUK9P3/cpB543/pWL1t3/R$id;->toast_text:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/widget/Toast;->setDuration(I)V

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public sF5qg6(Ljava/lang/String;Z)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/Toast;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/Toast;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/cpB543/pWL1t3/R$layout;->view_custom_toast:I

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    sget v2, LvUK9P3/cpB543/pWL1t3/R$id;->toast_text:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    if-eqz p2, :cond_1

    const/16 p2, 0x11

    invoke-virtual {v0, p2, p1, p1}, Landroid/widget/Toast;->setGravity(III)V

    :cond_1
    invoke-virtual {v0, p1}, Landroid/widget/Toast;->setDuration(I)V

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method
