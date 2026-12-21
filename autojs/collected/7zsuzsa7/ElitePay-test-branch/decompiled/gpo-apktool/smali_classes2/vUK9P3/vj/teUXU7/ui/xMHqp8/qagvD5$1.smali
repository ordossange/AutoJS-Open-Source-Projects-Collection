.class LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_6

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const-string p1, "DDm76"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDm75"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    move-result-object p1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;->logout(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    goto :goto_2

    :cond_2
    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    if-eqz p1, :cond_5

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout;->getSelectedTabPosition()I

    move-result p1

    if-nez p1, :cond_4

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-boolean p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    if-eqz p1, :cond_3

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    const/4 v0, 0x0

    iput-boolean v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    move-result-object p1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;->logout(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeLogout()V

    :goto_1
    return-void

    :cond_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    move-result-object p1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;->logout(Ljava/lang/String;)V

    return-void

    :cond_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    move-result-object p1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;->logout(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    goto :goto_2

    :cond_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_2
    return-void
.end method
