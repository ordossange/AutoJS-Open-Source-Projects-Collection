.class LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;
.super Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-direct {p0}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;-><init>()V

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
    invoke-super {p0, p1, p2}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;->onAuthenticationError(ILjava/lang/CharSequence;)V

    const/4 v0, 0x5

    if-eq p1, v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$200()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object p1

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const v0, 0x7f05002f

    invoke-virtual {p1, p2, v0}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->cI9ST1(Ljava/lang/String;I)V

    :cond_1
    return-void
.end method

.method public onAuthenticationFailed()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;->onAuthenticationFailed()V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$200()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$300(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)Landroid/app/Activity;

    move-result-object v1

    const v2, 0x7f110051

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f05002f

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->cI9ST1(Ljava/lang/String;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$000(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;->onFailed()V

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
    invoke-super {p0, p1, p2}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;->onAuthenticationHelp(ILjava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$200()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object p1

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const v0, 0x7f05002f

    invoke-virtual {p1, p2, v0}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->cI9ST1(Ljava/lang/String;I)V

    return-void
.end method

.method public onAuthenticationSucceeded(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationResult;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;->onAuthenticationSucceeded(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationResult;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$200()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$300(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)Landroid/app/Activity;

    move-result-object v1

    const v2, 0x7f110053

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f05002e

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->cI9ST1(Ljava/lang/String;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;->this$0:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$000(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;->onSucceeded(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationResult;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->access$200()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->dismiss()V

    return-void
.end method
