.class public LvUK9P3/vj/teUXU7/tmvF38/waBnv4;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;
    }
.end annotation


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, LvUK9P3/vj/teUXU7/zQOAa7/tXSsb5;->wODkq2()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->newInstance()LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    move-result-object v0

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$100(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Landroid/app/Activity;

    move-result-object v1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$000(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v2

    invoke-interface {v0, v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/tyHnB7;->canAuthenticate(Landroid/content/Context;LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)Z

    move-result v1

    if-nez v1, :cond_1

    return-void

    :cond_1
    new-instance v1, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;-><init>()V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$200(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)I

    move-result v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setCancelTextColor(I)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$300(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)I

    move-result v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setUsepwdTextColor(I)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$400(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)I

    move-result v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setFingerprintColor(I)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$500(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Z

    move-result v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setUsepwdVisible(Z)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$600(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setTitle(Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$700(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setSubTitle(Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$800(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setDescription(Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$900(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;->setCancelBtnText(Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$100(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)Landroid/app/Activity;

    move-result-object v2

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$000(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object p1

    invoke-interface {v0, v2, v1, p1}, LvUK9P3/vj/teUXU7/tmvF38/tyHnB7;->authenticate(Landroid/app/Activity;LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)V

    return-void

    :cond_2
    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->access$000(LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onHwUnavailable()V

    return-void
.end method
