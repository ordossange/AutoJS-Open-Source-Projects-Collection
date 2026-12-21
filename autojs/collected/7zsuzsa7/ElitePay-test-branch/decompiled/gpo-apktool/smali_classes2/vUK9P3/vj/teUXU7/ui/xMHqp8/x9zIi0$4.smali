.class LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->pDR1S1(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

.field final synthetic val$popUpItem:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->val$popUpItem:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-wide v2, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->adPopupstartTime:J

    sub-long/2addr v0, v2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    move-result-object v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->val$popUpItem:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDmni"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDmnC"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-wide v8, v0

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    move-result-object v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$4;->val$popUpItem:LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDmn3"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDmnQ"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method
