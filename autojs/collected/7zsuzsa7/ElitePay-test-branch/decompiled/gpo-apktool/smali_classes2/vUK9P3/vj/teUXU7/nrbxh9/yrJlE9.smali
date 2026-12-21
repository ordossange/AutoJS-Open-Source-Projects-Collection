.class public LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$h6Xwi8;,
        LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$Adapter<",
        "LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;",
            ">;"
        }
    .end annotation
.end field

.field private mListener:LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$h6Xwi8;


# direct methods
.method public constructor <init>(Ljava/util/List;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->list:Ljava/util/List;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->context:Landroid/content/Context;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;)LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$h6Xwi8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->mListener:LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$h6Xwi8;

    return-object p0
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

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
    check-cast p1, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;I)V

    return-void
.end method

.method public onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->context:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->list:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getDashboardImageFile()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p1, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->img_ad:Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    iget-object v0, p1, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->tv_title:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->list:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->img_ad:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$1;

    invoke-direct {v1, p0, p2}, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$1;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;I)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p1, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->tv_more_info:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$2;

    invoke-direct {v0, p0, p2}, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$2;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;I)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->onCreateViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->context:Landroid/content/Context;

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0c012b

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;

    invoke-direct {p2, p0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;Landroid/view/View;)V

    return-object p2
.end method

.method public setSelectPhoneListener(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$h6Xwi8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;->mListener:LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$h6Xwi8;

    return-void
.end method
