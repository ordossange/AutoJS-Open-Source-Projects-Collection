.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;
.super Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

.field final synthetic val$gridManager:Landroidx/recyclerview/widget/GridLayoutManager;


# direct methods
.method constructor <init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroidx/recyclerview/widget/GridLayoutManager;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iput-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->val$gridManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;-><init>()V

    return-void
.end method


# virtual methods
.method public getSpanSize(I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemViewType(I)I

    move-result v0

    const/16 v1, 0x111

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isHeaderViewAsFlow()Z

    move-result v1

    if-eqz v1, :cond_1

    return v2

    :cond_1
    const/16 v1, 0x333

    if-ne v0, v1, :cond_2

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isFooterViewAsFlow()Z

    move-result v1

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-static {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->access$300(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;

    move-result-object v1

    if-nez v1, :cond_4

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isFixedViewType(I)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->val$gridManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/GridLayoutManager;->getSpanCount()I

    move-result v2

    :cond_3
    return v2

    :cond_4
    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isFixedViewType(I)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->val$gridManager:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/GridLayoutManager;->getSpanCount()I

    move-result p1

    goto :goto_1

    :cond_5
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->access$300(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->val$gridManager:Landroidx/recyclerview/widget/GridLayoutManager;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$4;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v2

    sub-int/2addr p1, v2

    invoke-interface {v0, v1, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uhZfx0;->getSpanSize(Landroidx/recyclerview/widget/GridLayoutManager;I)I

    move-result p1

    :goto_1
    return p1
.end method
