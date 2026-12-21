.class LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->showDialog()V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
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

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_2

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$302(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;Z)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    move-result-object p1

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setFinger(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    move-result-object v1

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->update(Ljava/lang/Object;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    const v1, 0x7f1102de

    invoke-static {p1, v1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;IZ)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)Z

    move-result v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_1
    return-void
.end method
