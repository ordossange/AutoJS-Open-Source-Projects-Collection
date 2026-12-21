.class LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->isCheck()Z

    move-result v0

    invoke-static {p2, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$402(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;Z)Z

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p2, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->setCheck(Z)V

    invoke-virtual {p1, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->isCheck()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/HashMap;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/HashMap;

    move-result-object p1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {p3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getId()I

    move-result p3

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    return-void
.end method
