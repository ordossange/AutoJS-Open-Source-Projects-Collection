.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnTouchListener;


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
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p2}, Landroidx/core/view/MotionEventCompat;->getActionMasked(Landroid/view/MotionEvent;)I

    move-result p2

    if-nez p2, :cond_2

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-boolean p2, p2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mDragOnLongPress:Z

    if-nez p2, :cond_2

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-object p2, p2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    if-eqz p2, :cond_1

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-boolean p2, p2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    if-eqz p2, :cond_1

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;

    iget-object p2, p2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$id;->BaseQuickAdapter_viewholder_support:I

    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/ItemTouchHelper;->startDrag(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method
