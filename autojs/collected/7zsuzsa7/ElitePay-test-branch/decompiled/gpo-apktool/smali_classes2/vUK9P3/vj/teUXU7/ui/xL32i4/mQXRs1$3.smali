.class LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic lambda$onNoneEnrolled$1(Landroid/content/DialogInterface;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p0}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method


# virtual methods
.method synthetic lambda$onNoneEnrolled$0$com-vj-gcashperaoutlet-ui-activity-EnrollFingerPrintActiivity$3(Landroid/content/DialogInterface;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    new-instance p2, Landroid/content/Intent;

    const-string v0, "DDeKH"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public onCancel()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v1, 0x7f1100cb

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v1, 0x7f110051

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v1, 0x7f110050

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public onNoneEnrolled()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroidx/appcompat/app/AlertDialog$Builder;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    invoke-direct {v0, v1}, Landroidx/appcompat/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v2, 0x7f11004f

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v2, 0x7f11004b

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AlertDialog$Builder;->setCancelable(Z)Landroidx/appcompat/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v2, 0x7f11004c

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3$$w5EQ72;

    invoke-direct {v2, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;)V

    invoke-virtual {v0, v1, v2}, Landroidx/appcompat/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v2, 0x7f11004a

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3$$iBdHN6;

    invoke-direct {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3$$iBdHN6;-><init>()V

    invoke-virtual {v0, v1, v2}, Landroidx/appcompat/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/app/AlertDialog$Builder;->create()Landroidx/appcompat/app/AlertDialog;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/app/AlertDialog;->show()V

    return-void
.end method

.method public onSucceeded(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationResult;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const v0, 0x7f110053

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/r13t88;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;->startActivity(Landroid/content/Intent;)V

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
