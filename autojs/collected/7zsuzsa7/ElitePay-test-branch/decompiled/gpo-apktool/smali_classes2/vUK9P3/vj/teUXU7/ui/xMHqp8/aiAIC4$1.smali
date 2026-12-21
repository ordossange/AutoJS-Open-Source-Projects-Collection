.class LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;
.super Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->startListening(Ljavax/crypto/Cipher;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;

    invoke-direct {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public onAuthenticationError(ILjava/lang/CharSequence;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->access$100(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x7

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Landroid/content/Context;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->dismiss()V

    :cond_1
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
    return-void
.end method

.method public onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Landroid/content/Context;

    move-result-object p1

    const-string v0, "DDm7G"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method
