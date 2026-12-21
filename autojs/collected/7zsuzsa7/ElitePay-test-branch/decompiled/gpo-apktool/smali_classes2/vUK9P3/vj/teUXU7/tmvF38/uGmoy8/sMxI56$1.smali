.class LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancle()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onCancel()V

    :cond_1
    return-void
.end method

.method public onDismiss()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$100(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)Landroid/os/CancellationSignal;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$100(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)Landroid/os/CancellationSignal;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->isCanceled()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$100(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)Landroid/os/CancellationSignal;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    :cond_1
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onUsepwd()V

    :cond_1
    return-void
.end method
