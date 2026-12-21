.class LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->q0oDv8()V

    invoke-static {}, LvUK9P3/vj/teUXU7/goLTf9/ounnG8;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeAllActivity()V

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeXS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v0

    const-string v2, "DDeXu"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;->startActivity(Landroid/content/Intent;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;

    const v0, 0x7f1102d9

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method
