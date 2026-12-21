.class LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/tmvF38/zspRb4;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->dismissDialog()Z

    return-void
.end method

.method public onError(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onFailed()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const v2, 0x7f110051

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public onHwUnavailable()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const v1, 0x7f110050

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method

.method public onNoneEnrolled()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$900(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const v4, 0x7f11004b

    invoke-virtual {v3, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getString(I)Ljava/lang/String;

    move-result-object v3

    new-instance v4, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4$1;

    invoke-direct {v4, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;)V

    const/4 v5, 0x7

    invoke-direct {v1, v2, v5, v3, v4}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$802(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$1200(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public onSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const/4 v0, 0x1

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$302(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;Z)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const v1, 0x7f1102e0

    invoke-static {p1, v1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;IZ)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const v0, 0x7f110053

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public onUsepwd()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
