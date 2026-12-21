.class LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;
.super LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->df6jx7(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2<",
        "LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;-><init>()V

    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onError(Ljava/lang/Throwable;)V

    instance-of v0, p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    if-eqz v0, :cond_2

    check-cast p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getCode()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DnN2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;->maintenanceActivated()V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getCode()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;->sendVerifyCodeFail(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public onFinish()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onFinish()V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->onSuccess(LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;)V

    return-void
.end method

.method public onSuccess(LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;->sendVerifyCode(LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;)V

    :cond_1
    return-void
.end method
