.class LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;
.super Ljava/util/TimerTask;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->gotoLogin()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;->getPhone()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeVX"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    new-instance v1, Landroid/content/Intent;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    const-class v3, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginActivity;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->startActivity(Landroid/content/Intent;)V

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->finish()V

    return-void
.end method
