.class LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_5

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v2, 0x6

    if-ne v0, v2, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->phoneCode:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object v2

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->setCodes([C)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_3

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v3, "DDe9l"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

    move-result-object v0

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;->resetPinVerify(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, p1, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->codeVerify(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->codeVerify(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->errorTip:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->phoneCode:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->setCodes2([C)V

    :cond_5
    :goto_1
    return-void
.end method
