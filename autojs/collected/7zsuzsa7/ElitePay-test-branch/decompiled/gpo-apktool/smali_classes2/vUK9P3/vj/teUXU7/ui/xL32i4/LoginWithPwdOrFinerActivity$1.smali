.class LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/tmvF38/zspRb4;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->dismissDialog()Z

    return-void
.end method

.method public onError(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x7

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    const v0, 0x7f110307

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->sF5qg6(Ljava/lang/String;ZZ)V

    :cond_1
    return-void
.end method

.method public onFailed()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    const v1, 0x7f110051

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public onHwUnavailable()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    const v1, 0x7f110050

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method

.method public onNoneEnrolled()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    const v4, 0x7f11004b

    invoke-virtual {v3, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v3

    new-instance v4, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;

    invoke-direct {v4, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;)V

    const/4 v5, 0x7

    invoke-direct {v1, v2, v5, v3, v4}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$402(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$800(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public onSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 3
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
    :try_start_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    const-class v0, Landroid/hardware/fingerprint/FingerprintManager;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/fingerprint/FingerprintManager;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hKqbT6;->fHQ9k1(Landroid/hardware/fingerprint/FingerprintManager;)Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/ClassNotFoundException;->printStackTrace()V

    goto :goto_1

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/IllegalAccessException;->printStackTrace()V

    goto :goto_1

    :catch_2
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/reflect/InvocationTargetException;->printStackTrace()V

    goto :goto_1

    :catch_3
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/NoSuchMethodException;->printStackTrace()V

    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->getPin()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->vE91v1(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;Ljava/lang/String;)Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;->loginByPwd(Ljava/lang/String;Ljava/lang/String;I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    const v0, 0x7f110053

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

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
    return-void
.end method
