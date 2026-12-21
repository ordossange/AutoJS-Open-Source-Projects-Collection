.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/g9PM44;",
        "K:",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "TT;TK;>;"
    }
.end annotation


# static fields
.field protected static final SECTION_HEADER_VIEW:I = 0x444


# instance fields
.field protected mSectionHeadResId:I


# direct methods
.method public constructor <init>(IILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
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
    invoke-direct {p0, p1, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    iput p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->mSectionHeadResId:I

    return-void
.end method


# virtual methods
.method protected abstract convertHead(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/g9PM44;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TT;)V"
        }
    .end annotation
.end method

.method protected getDefItemViewType(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/g9PM44;

    iget-boolean p1, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/g9PM44;->isHeader:Z

    if-eqz p1, :cond_1

    const/16 p1, 0x444

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method protected isFixedViewType(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->isFixedViewType(I)Z

    move-result v0

    if-nez v0, :cond_2

    const/16 v0, 0x444

    if-ne p1, v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, 0x1

    :goto_2
    return p1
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

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V

    return-void
.end method

.method public onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V
    .locals 2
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
    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getItemViewType()I

    move-result v0

    const/16 v1, 0x444

    if-eq v0, v1, :cond_1

    invoke-super {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onBindViewHolder(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->setFullSpan(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->getHeaderLayoutCount()I

    move-result v0

    sub-int/2addr p2, v0

    invoke-virtual {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->getItem(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/g9PM44;

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->convertHead(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/g9PM44;)V

    :goto_1
    return-void
.end method

.method protected onCreateDefViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "I)TK;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x444

    if-ne p2, v0, :cond_1

    iget p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->mSectionHeadResId:I

    invoke-virtual {p0, p2, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->getItemView(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/a5dGq4;->createBaseViewHolder(Landroid/view/View;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-super {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->onCreateDefViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    return-object p1
.end method
