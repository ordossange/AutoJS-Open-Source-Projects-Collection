.class LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;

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
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;

    iget-wide v2, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;->startTime:J

    sub-long/2addr v0, v2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;->sliderItems:Ljava/util/List;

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

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    move-result-object v4

    const-string v6, "DDeZZ"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDeZz"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-wide v8, v0

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/w83D47;->startTime:J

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
