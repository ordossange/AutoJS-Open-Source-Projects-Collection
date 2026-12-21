.class LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;
.super Landroid/content/BroadcastReceiver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "xzEqQ4"
.end annotation


# instance fields
.field progressDialog:Landroid/app/ProgressDialog;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance p1, Landroid/app/ProgressDialog;

    invoke-direct {p1, p2}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->progressDialog:Landroid/app/ProgressDialog;

    const-string p2, "DDeLX"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/app/ProgressDialog;->setTitle(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->progressDialog:Landroid/app/ProgressDialog;

    const-string p2, "DDeLH"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->progressDialog:Landroid/app/ProgressDialog;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/app/ProgressDialog;->setCanceledOnTouchOutside(Z)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDeLK"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0xc

    if-eqz v0, :cond_2

    const-string v0, "DDeLJ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getBondState()I

    move-result v0

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {v0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;Landroid/bluetooth/BluetoothDevice;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {v0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;Landroid/bluetooth/BluetoothDevice;)V

    goto :goto_1

    :cond_2
    const-string p2, "DDeL4"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->progressDialog:Landroid/app/ProgressDialog;

    invoke-virtual {p2}, Landroid/app/ProgressDialog;->show()V

    goto :goto_1

    :cond_3
    const-string p2, "DDeLw"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    const-string p2, "DDeL1"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "DDeLR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->progressDialog:Landroid/app/ProgressDialog;

    invoke-virtual {p2}, Landroid/app/ProgressDialog;->dismiss()V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    :cond_4
    :goto_1
    const-string p2, "DDeLW"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$800(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/bluetooth/BluetoothAdapter;

    move-result-object p1

    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getState()I

    move-result p1

    if-ne p1, v1, :cond_5

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvBluetoothStatus:Landroid/widget/TextView;

    const-string p2, "DDeLU"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->ivSearch:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setClickable(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$900(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/widget/ListView;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setEnabled(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$1000(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/widget/ListView;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setEnabled(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvSearch:Landroid/widget/TextView;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f050025

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_2

    :cond_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$800(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/bluetooth/BluetoothAdapter;

    move-result-object p1

    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getState()I

    move-result p1

    const/16 p2, 0xa

    if-ne p1, p2, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvBluetoothStatus:Landroid/widget/TextView;

    const-string p2, "DDeLf"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->ivSearch:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setClickable(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$900(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/widget/ListView;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setEnabled(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$1000(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Landroid/widget/ListView;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setEnabled(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ejY8u8;->tvSearch:Landroid/widget/TextView;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$xzEqQ4;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f0500d7

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_6
    :goto_2
    return-void
.end method
