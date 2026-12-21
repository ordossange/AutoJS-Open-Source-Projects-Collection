.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->setToggleDragOnLongPress(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;


# direct methods
.method constructor <init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-object v0, v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-boolean v0, v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-object v0, v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    sget v1, LvUK9P3/hwQPW4/grZ7D8/R$id;->BaseQuickAdapter_viewholder_support:I

    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/ItemTouchHelper;->startDrag(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V

    :cond_1
    const/4 p1, 0x1

    return p1
.end method
