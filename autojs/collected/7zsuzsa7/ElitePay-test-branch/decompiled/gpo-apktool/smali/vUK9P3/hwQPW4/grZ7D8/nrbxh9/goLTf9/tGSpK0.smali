.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "TT;TK;>;"
    }
.end annotation


# static fields
.field private static final ERROR_NOT_SAME_ITEMTOUCHHELPER:Ljava/lang/String;

.field private static final NO_TOGGLE_VIEW:I


# instance fields
.field protected itemDragEnabled:Z

.field protected itemSwipeEnabled:Z

.field protected mDragOnLongPress:Z

.field protected mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

.field protected mOnItemDragListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;

.field protected mOnItemSwipeListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;

.field protected mOnToggleViewLongClickListener:Landroid/view/View$OnLongClickListener;

.field protected mOnToggleViewTouchListener:Landroid/view/View$OnTouchListener;

.field protected mToggleViewId:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "n9n"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->ERROR_NOT_SAME_ITEMTOUCHHELPER:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mToggleViewId:I

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mDragOnLongPress:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(Ljava/util/List;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mToggleViewId:I

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mDragOnLongPress:Z

    return-void
.end method

.method private qVp8s1(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method


# virtual methods
.method public disableDragItem()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    return-void
.end method

.method public disableSwipeItem()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    return-void
.end method

.method public enableDragItem(Landroidx/recyclerview/widget/ItemTouchHelper;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->enableDragItem(Landroidx/recyclerview/widget/ItemTouchHelper;IZ)V

    return-void
.end method

.method public enableDragItem(Landroidx/recyclerview/widget/ItemTouchHelper;IZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    invoke-virtual {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->setToggleViewId(I)V

    invoke-virtual {p0, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->setToggleDragOnLongPress(Z)V

    return-void
.end method

.method public enableSwipeItem()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    return-void
.end method

.method public getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getAdapterPosition()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p1, v0

    return p1
.end method

.method public isItemDraggable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    return v0
.end method

.method public isItemSwipeEnable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    return v0
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V

    return-void
.end method

.method public onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getItemViewType()I

    move-result p2

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mItemTouchHelper:Landroidx/recyclerview/widget/ItemTouchHelper;

    if-eqz v0, :cond_3

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    if-eqz v0, :cond_3

    const/16 v0, 0x222

    if-eq p2, v0, :cond_3

    const/16 v0, 0x111

    if-eq p2, v0, :cond_3

    const/16 v0, 0x555

    if-eq p2, v0, :cond_3

    const/16 v0, 0x333

    if-eq p2, v0, :cond_3

    iget p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mToggleViewId:I

    if-eqz p2, :cond_2

    invoke-virtual {p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p2

    if-eqz p2, :cond_3

    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$id;->BaseQuickAdapter_viewholder_support:I

    invoke-virtual {p2, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iget-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mDragOnLongPress:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewLongClickListener:Landroid/view/View$OnLongClickListener;

    invoke-virtual {p2, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewTouchListener:Landroid/view/View$OnTouchListener;

    invoke-virtual {p2, p1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    goto :goto_1

    :cond_2
    iget-object p2, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemView:Landroid/view/View;

    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$id;->BaseQuickAdapter_viewholder_support:I

    invoke-virtual {p2, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iget-object p1, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemView:Landroid/view/View;

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewLongClickListener:Landroid/view/View$OnLongClickListener;

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public onItemDragEnd(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemDragListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v1

    invoke-interface {v0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;->onItemDragEnd(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V

    :cond_1
    return-void
.end method

.method public onItemDragMoving(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v0

    invoke-virtual {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v1

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->qVp8s1(I)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-direct {p0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->qVp8s1(I)Z

    move-result v2

    if-eqz v2, :cond_3

    if-ge v0, v1, :cond_1

    move v2, v0

    :goto_1
    if-ge v2, v1, :cond_2

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mData:Ljava/util/List;

    add-int/lit8 v4, v2, 0x1

    invoke-static {v3, v2, v4}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    move v2, v4

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_2
    if-le v2, v1, :cond_2

    iget-object v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mData:Ljava/util/List;

    add-int/lit8 v4, v2, -0x1

    invoke-static {v3, v2, v4}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    add-int/lit8 v2, v2, -0x1

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getAdapterPosition()I

    move-result v2

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getAdapterPosition()I

    move-result v3

    invoke-virtual {p0, v2, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->notifyItemMoved(II)V

    :cond_3
    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemDragListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;

    if-eqz v2, :cond_4

    iget-boolean v3, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    if-eqz v3, :cond_4

    invoke-interface {v2, p1, v0, p2, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;->onItemDragMoving(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V

    :cond_4
    return-void
.end method

.method public onItemDragStart(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemDragListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemDragEnabled:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v1

    invoke-interface {v0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;->onItemDragStart(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V

    :cond_1
    return-void
.end method

.method public onItemSwipeClear(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemSwipeListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v1

    invoke-interface {v0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;->clearView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V

    :cond_1
    return-void
.end method

.method public onItemSwipeStart(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemSwipeListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v1

    invoke-interface {v0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;->onItemSwipeStart(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V

    :cond_1
    return-void
.end method

.method public onItemSwiped(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemSwipeListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v1

    invoke-interface {v0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;->onItemSwiped(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V

    :cond_1
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->getViewHolderPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I

    move-result v0

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->qVp8s1(I)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mData:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getAdapterPosition()I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->notifyItemRemoved(I)V

    :cond_2
    return-void
.end method

.method public onItemSwiping(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFZ)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemSwipeListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->itemSwipeEnabled:Z

    if-eqz v1, :cond_1

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-interface/range {v0 .. v5}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;->onItemSwipeMoving(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFZ)V

    :cond_1
    return-void
.end method

.method public setOnItemDragListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemDragListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/oQiRb4;

    return-void
.end method

.method public setOnItemSwipeListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnItemSwipeListener:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/lRGIu3;

    return-void
.end method

.method public setToggleDragOnLongPress(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mDragOnLongPress:Z

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewTouchListener:Landroid/view/View$OnTouchListener;

    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;

    invoke-direct {p1, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$1;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;)V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewLongClickListener:Landroid/view/View$OnLongClickListener;

    goto :goto_1

    :cond_1
    new-instance p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;

    invoke-direct {p1, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0$2;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;)V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewTouchListener:Landroid/view/View$OnTouchListener;

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mOnToggleViewLongClickListener:Landroid/view/View$OnLongClickListener;

    :goto_1
    return-void
.end method

.method public setToggleViewId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tGSpK0;->mToggleViewId:I

    return-void
.end method
