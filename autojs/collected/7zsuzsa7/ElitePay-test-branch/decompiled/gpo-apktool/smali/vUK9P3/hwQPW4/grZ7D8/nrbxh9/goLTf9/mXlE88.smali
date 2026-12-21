.class public LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;


# instance fields
.field private adapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

.field associatedObject:Ljava/lang/Object;

.field private final childClickViewIds:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public convertView:Landroid/view/View;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private final itemChildLongClickViewIds:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final nestViews:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final views:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->views:Landroid/util/SparseArray;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->childClickViewIds:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemChildLongClickViewIds:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->nestViews:Ljava/util/HashSet;

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->convertView:Landroid/view/View;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->adapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->d60LT6()I

    move-result p0

    return p0
.end method

.method private d60LT6()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->adapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v1

    if-lt v0, v1, :cond_1

    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getLayoutPosition()I

    move-result v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->adapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getHeaderLayoutCount()I

    move-result v1

    sub-int/2addr v0, v1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method


# virtual methods
.method public addOnClickListener(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->childClickViewIds:Ljava/util/LinkedHashSet;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    :cond_1
    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$1;

    invoke-direct {v0, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$1;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_2
    return-object p0
.end method

.method public addOnLongClickListener(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemChildLongClickViewIds:Ljava/util/LinkedHashSet;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->isLongClickable()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/view/View;->setLongClickable(Z)V

    :cond_1
    new-instance v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;

    invoke-direct {v0, p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_2
    return-object p0
.end method

.method public getAssociatedObject()Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->associatedObject:Ljava/lang/Object;

    return-object v0
.end method

.method public getChildClickViewIds()Ljava/util/HashSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->childClickViewIds:Ljava/util/LinkedHashSet;

    return-object v0
.end method

.method public getConvertView()Landroid/view/View;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->convertView:Landroid/view/View;

    return-object v0
.end method

.method public getItemChildLongClickViewIds()Ljava/util/HashSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemChildLongClickViewIds:Ljava/util/LinkedHashSet;

    return-object v0
.end method

.method public getNestViews()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->nestViews:Ljava/util/HashSet;

    return-object v0
.end method

.method public getView(I)Landroid/view/View;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(I)TT;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->views:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->itemView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->views:Landroid/util/SparseArray;

    invoke-virtual {v1, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_1
    return-object v0
.end method

.method public linkify(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    const/16 v0, 0xf

    invoke-static {p1, v0}, Landroid/text/util/Linkify;->addLinks(Landroid/widget/TextView;I)Z

    return-object p0
.end method

.method public setAdapter(ILandroid/widget/Adapter;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/AdapterView;

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setAdapter(Landroid/widget/Adapter;)V

    return-object p0
.end method

.method protected setAdapter(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->adapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    return-object p0
.end method

.method public setAlpha(IF)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    return-object p0
.end method

.method public setAssociatedObject(Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->associatedObject:Ljava/lang/Object;

    return-void
.end method

.method public setBackgroundColor(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundColor(I)V

    return-object p0
.end method

.method public setBackgroundRes(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    return-object p0
.end method

.method public setChecked(IZ)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    instance-of v0, p1, Landroid/widget/Checkable;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/widget/Checkable;

    invoke-interface {p1, p2}, Landroid/widget/Checkable;->setChecked(Z)V

    :cond_1
    return-object p0
.end method

.method public setGone(IZ)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    if-eqz p2, :cond_1

    const/4 p2, 0x0

    goto :goto_1

    :cond_1
    const/16 p2, 0x8

    :goto_1
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    return-object p0
.end method

.method public setImageBitmap(ILandroid/graphics/Bitmap;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-object p0
.end method

.method public setImageDrawable(ILandroid/graphics/drawable/Drawable;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-object p0
.end method

.method public setImageResource(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    return-object p0
.end method

.method public setMax(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ProgressBar;

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    return-object p0
.end method

.method public setNestView(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->addOnClickListener(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->addOnLongClickListener(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->nestViews:Ljava/util/HashSet;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public setOnCheckedChangeListener(ILandroid/widget/CompoundButton$OnCheckedChangeListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/CompoundButton;

    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-object p0
.end method

.method public setOnClickListener(ILandroid/view/View$OnClickListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p0
.end method

.method public setOnItemClickListener(ILandroid/widget/AdapterView$OnItemClickListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/AdapterView;

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-object p0
.end method

.method public setOnItemLongClickListener(ILandroid/widget/AdapterView$OnItemLongClickListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/AdapterView;

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    return-object p0
.end method

.method public setOnItemSelectedClickListener(ILandroid/widget/AdapterView$OnItemSelectedListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/AdapterView;

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    return-object p0
.end method

.method public setOnLongClickListener(ILandroid/view/View$OnLongClickListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    return-object p0
.end method

.method public setOnTouchListener(ILandroid/view/View$OnTouchListener;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    return-object p0
.end method

.method public setProgress(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ProgressBar;

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    return-object p0
.end method

.method public setProgress(III)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ProgressBar;

    invoke-virtual {p1, p3}, Landroid/widget/ProgressBar;->setMax(I)V

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    return-object p0
.end method

.method public setRating(IF)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RatingBar;

    invoke-virtual {p1, p2}, Landroid/widget/RatingBar;->setRating(F)V

    return-object p0
.end method

.method public setRating(IFI)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RatingBar;

    invoke-virtual {p1, p3}, Landroid/widget/RatingBar;->setMax(I)V

    invoke-virtual {p1, p2}, Landroid/widget/RatingBar;->setRating(F)V

    return-object p0
.end method

.method public setTag(IILjava/lang/Object;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    return-object p0
.end method

.method public setTag(ILjava/lang/Object;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    return-object p0
.end method

.method public setText(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    return-object p0
.end method

.method public setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-object p0
.end method

.method public setTextColor(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    return-object p0
.end method

.method public setTypeface(ILandroid/graphics/Typeface;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    invoke-virtual {p1}, Landroid/widget/TextView;->getPaintFlags()I

    move-result p2

    or-int/lit16 p2, p2, 0x80

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setPaintFlags(I)V

    return-object p0
.end method

.method public varargs setTypeface(Landroid/graphics/Typeface;[I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p2

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_1

    aget v2, p2, v1

    invoke-virtual {p0, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    invoke-virtual {v2}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v3

    or-int/lit16 v3, v3, 0x80

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setPaintFlags(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-object p0
.end method

.method public setVisible(IZ)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    if-eqz p2, :cond_1

    const/4 p2, 0x0

    goto :goto_1

    :cond_1
    const/4 p2, 0x4

    :goto_1
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    return-object p0
.end method
