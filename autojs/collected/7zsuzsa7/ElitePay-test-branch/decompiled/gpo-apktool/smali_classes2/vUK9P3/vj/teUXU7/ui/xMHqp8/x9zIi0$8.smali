.class LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$8;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->p6i1U8(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

.field final synthetic val$items:Ljava/util/List;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Ljava/util/List;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$8;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$8;->val$items:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(I)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$8;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-wide v2, v2, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselStartTime:J

    sub-long v8, v0, v2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$8;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    move-result-object v4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$8;->val$items:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDmDI"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDmD0"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method
