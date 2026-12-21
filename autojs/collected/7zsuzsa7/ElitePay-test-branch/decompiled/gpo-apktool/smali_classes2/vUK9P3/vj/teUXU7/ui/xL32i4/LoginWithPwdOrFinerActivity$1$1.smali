.class LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->onNoneEnrolled()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_2

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    new-instance v0, Landroid/content/Intent;

    const-string v1, "DDevW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_1
    return-void
.end method
