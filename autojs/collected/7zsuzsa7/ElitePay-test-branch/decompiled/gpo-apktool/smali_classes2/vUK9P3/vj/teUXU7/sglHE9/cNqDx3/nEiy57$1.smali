.class LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$1;
.super LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->changePin(Ljava/lang/String;Ljava/lang/String;)V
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
.field final synthetic this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;-><init>()V

    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onError(Ljava/lang/Throwable;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;->changePinFail()V

    :cond_1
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;->changePinSuccrss(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
