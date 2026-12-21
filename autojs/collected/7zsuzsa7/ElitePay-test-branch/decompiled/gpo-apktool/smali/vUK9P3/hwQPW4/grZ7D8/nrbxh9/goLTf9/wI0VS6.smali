.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/jwqsP5;",
        "K:",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "TT;TK;>;"
    }
.end annotation


# static fields
.field private static final DEFAULT_VIEW_TYPE:I = -0xff

.field public static final TYPE_NOT_FOUND:I = -0x194


# instance fields
.field private layouts:Landroid/util/SparseIntArray;


# direct methods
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

    return-void
.end method

.method private getLayoutId(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->layouts:Landroid/util/SparseIntArray;

    const/16 v1, -0x194

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseIntArray;->get(II)I

    move-result p1

    return p1
.end method


# virtual methods
.method protected getDefItemViewType(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/jwqsP5;

    if-eqz v0, :cond_1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/jwqsP5;

    invoke-interface {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/hlK2y4/jwqsP5;->getItemType()I

    move-result p1

    return p1

    :cond_1
    const/16 p1, -0xff

    return p1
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
    invoke-direct {p0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->getLayoutId(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->createBaseViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object p1

    return-object p1
.end method

.method protected rmXv47(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->layouts:Landroid/util/SparseIntArray;

    if-nez v0, :cond_1

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->layouts:Landroid/util/SparseIntArray;

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->layouts:Landroid/util/SparseIntArray;

    invoke-virtual {v0, p1, p2}, Landroid/util/SparseIntArray;->put(II)V

    return-void
.end method

.method protected setDefaultViewTypeLayout(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, -0xff

    invoke-virtual {p0, v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/wI0VS6;->rmXv47(II)V

    return-void
.end method
