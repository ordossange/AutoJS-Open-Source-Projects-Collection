.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/GestureDetector$OnGestureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "x7H612"
.end annotation


# instance fields
.field private recyclerView:Landroidx/recyclerview/widget/RecyclerView;

.field final synthetic this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;


# direct methods
.method constructor <init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method

.method private vClWp4(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612$1;

    invoke-direct {v0, p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612$1;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;Landroid/view/View;)V

    const-wide/16 v1, 0x32

    invoke-virtual {p1, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$002(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$102(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/View;)Landroid/view/View;

    return-void
.end method


# virtual methods
.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    const/4 v1, 0x1

    invoke-static {v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$002(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-virtual {v1, v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    move-result-object p1

    invoke-static {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$102(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/View;)Landroid/view/View;

    const/4 p1, 0x0

    return p1
.end method

.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_7

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->performHapticFeedback(I)Z

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;

    move-result-object v0

    check-cast v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v3

    invoke-static {v2, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$300(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;I)Z

    move-result v2

    if-nez v2, :cond_7

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getItemChildLongClickViewIds()Ljava/util/HashSet;

    move-result-object v2

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getNestViews()Ljava/util/Set;

    move-result-object v3

    const/4 v4, 0x1

    if-eqz v2, :cond_4

    invoke-interface {v2}, Ljava/util/Set;->size()I

    move-result v5

    if-lez v5, :cond_4

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    iget-object v7, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v7}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v8

    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    iget-object v8, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-virtual {v8, v7, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->inRangeOfView(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-virtual {v7}, Landroid/view/View;->isEnabled()Z

    move-result v8

    if-eqz v8, :cond_2

    if-eqz v3, :cond_3

    invoke-interface {v3, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto/16 :goto_2

    :cond_3
    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v1, p1, v7}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/MotionEvent;Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v1, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v0

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v2, v2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {p1, v1, v7, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->onItemChildLongClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V

    invoke-virtual {v7, v4}, Landroid/view/View;->setPressed(Z)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$202(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z

    goto :goto_2

    :cond_4
    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v5, v3, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iget-object v6, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v6}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v0

    iget-object v7, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v7, v7, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v7}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v7

    sub-int/2addr v0, v7

    invoke-virtual {v3, v5, v6, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->onItemLongClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v3

    invoke-static {v0, p1, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/MotionEvent;Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/view/View;->setPressed(Z)V

    if-eqz v2, :cond_6

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0, v1}, Landroid/view/View;->setPressed(Z)V

    goto :goto_1

    :cond_6
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$202(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z

    :cond_7
    :goto_2
    return-void
.end method

.method public onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public onShowPress(Landroid/view/MotionEvent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    const/4 v0, 0x1

    invoke-static {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$202(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z

    :cond_1
    return-void
.end method

.method public onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_c

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_c

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    return v2

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;

    move-result-object v3

    check-cast v3, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    iget-object v4, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v5

    invoke-static {v4, v5}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$300(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;I)Z

    move-result v4

    if-eqz v4, :cond_2

    return v2

    :cond_2
    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getChildClickViewIds()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getNestViews()Ljava/util/Set;

    move-result-object v5

    if-eqz v4, :cond_9

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result v6

    if-lez v6, :cond_9

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_3
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v8

    invoke-virtual {v0, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    if-eqz v8, :cond_3

    iget-object v9, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-virtual {v9, v8, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->inRangeOfView(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-virtual {v8}, Landroid/view/View;->isEnabled()Z

    move-result v9

    if-eqz v9, :cond_5

    if-eqz v5, :cond_4

    invoke-interface {v5, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v0, p1, v8}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/MotionEvent;Landroid/view/View;)V

    invoke-virtual {v8, v1}, Landroid/view/View;->setPressed(Z)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v0, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v2

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v3, v3, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-virtual {p1, v0, v8, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->onItemChildClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V

    invoke-direct {p0, v8}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->vClWp4(Landroid/view/View;)V

    return v1

    :cond_5
    invoke-virtual {v8, v2}, Landroid/view/View;->setPressed(Z)V

    goto :goto_1

    :cond_6
    iget-object v5, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v5, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/MotionEvent;Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {v4, v2}, Landroid/view/View;->setPressed(Z)V

    goto :goto_2

    :cond_8
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v2, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v3

    iget-object v4, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v4, v4, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-virtual {p1, v2, v0, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V

    goto :goto_4

    :cond_9
    iget-object v5, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {v5, p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/MotionEvent;Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    invoke-static {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    if-eqz v4, :cond_b

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result p1

    if-lez p1, :cond_b

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_a
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_a

    invoke-virtual {v4, v2}, Landroid/view/View;->setPressed(Z)V

    goto :goto_3

    :cond_b
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v2, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v3

    iget-object v4, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;

    iget-object v4, v4, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-virtual {p1, v2, v0, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V

    :goto_4
    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;->vClWp4(Landroid/view/View;)V

    :cond_c
    return v1
.end method
