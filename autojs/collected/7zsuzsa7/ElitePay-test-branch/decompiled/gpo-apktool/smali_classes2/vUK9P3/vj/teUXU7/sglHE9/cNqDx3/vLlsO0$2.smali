.class LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;
.super LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;Ljava/lang/String;Ljava/lang/String;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

.field final synthetic val$displayScreen:Ljava/lang/String;

.field final synthetic val$eventName:Ljava/lang/String;

.field final synthetic val$item:LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$displayScreen:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$eventName:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$item:LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;-><init>()V

    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    const-string v0, "200"

    move-object v1, p1

    check-cast v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getCode()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "400"

    check-cast p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getCode()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$displayScreen:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$eventName:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$item:LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;

    invoke-interface {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;->msAnalyticResponse(Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$displayScreen:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$eventName:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$2;->val$item:LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;

    invoke-interface {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;->msAnalyticResponse(Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;)V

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

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
