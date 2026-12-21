.class LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;->this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;->this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->access$000(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;->this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->access$000(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;->onBack()Z

    move-result p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_2

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;->this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->getContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/app/Activity;->onBackPressed()V

    :cond_3
    return-void
.end method

.method public onOtherClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onRightClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;->this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->access$100(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;

    move-result-object p1

    if-eqz p1, :cond_1

    sget p1, LvUK9P3/cpB543/pWL1t3/R$id;->tvRight:I

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1(I)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;->this$0:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->access$100(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;->onClick()V

    const-string p1, "nln"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "nlD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void
.end method
