.class LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;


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

.field final synthetic val$layoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Ljava/util/List;Landroidx/recyclerview/widget/LinearLayoutManager;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->val$items:Ljava/util/List;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->val$layoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onChildViewAttachedToWindow(Landroid/view/View;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-wide v2, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->sliderStartTime:J

    sub-long/2addr v0, v2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->val$items:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->val$layoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    move-result v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->val$layoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    move-result v3

    invoke-interface {p1, v2, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    move-result-object v4

    const-string v6, "Slider Tile"

    const-string v7, "view_promotion"

    move-wide v8, v0

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$9;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->sliderStartTime:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDmny"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDmnl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/lGjyC5;->e(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    return-void
.end method

.method public onChildViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
