.class LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;
.super Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;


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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-direct {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public onAuthenticationError(ILjava/lang/CharSequence;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;->onAuthenticationError(ILjava/lang/CharSequence;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DD7n"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "DD7D"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object p2

    invoke-interface {p2, p1}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onError(I)V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$200()LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->dismiss()V

    return-void
.end method

.method public onAuthenticationFailed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;->onAuthenticationFailed()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onFailed()V

    return-void
.end method

.method public onAuthenticationHelp(ILjava/lang/CharSequence;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;->onAuthenticationHelp(ILjava/lang/CharSequence;)V

    return-void
.end method

.method public onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;->onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V

    :try_start_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->access$200()LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->dismiss()V

    return-void

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method
