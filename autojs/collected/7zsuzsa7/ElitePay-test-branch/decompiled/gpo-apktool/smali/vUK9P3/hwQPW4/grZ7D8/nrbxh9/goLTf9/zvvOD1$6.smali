.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->ogqIp5(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

.field final synthetic val$baseViewHolder:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;


# direct methods
.method constructor <init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iput-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;->val$baseViewHolder:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getOnItemLongClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;->val$baseViewHolder:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v2

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$6;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-interface {v0, v1, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$gerGm1;->onItemLongClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)Z

    move-result p1

    return p1
.end method
