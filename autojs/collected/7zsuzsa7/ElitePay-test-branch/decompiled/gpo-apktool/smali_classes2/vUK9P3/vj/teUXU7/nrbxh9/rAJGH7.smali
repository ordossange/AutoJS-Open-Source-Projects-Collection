.class public LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;,
        LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$Adapter<",
        "LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private removePhoneListener:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->context:Landroid/content/Context;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->list:Ljava/util/List;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->list:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->removePhoneListener:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->list:Ljava/util/List;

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
    check-cast p1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;I)V

    return-void
.end method

.method public onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->delete:Landroid/widget/ImageView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->delete:Landroid/widget/ImageView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_1
    iget-object v0, p1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->et_phone:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->list:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->et_phone:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;

    invoke-direct {v1, p0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object p1, p1, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->delete:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;

    invoke-direct {v0, p0, p2}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;I)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->onCreateViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->context:Landroid/content/Context;

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0c018d

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;

    invoke-direct {p2, p0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;Landroid/view/View;)V

    return-object p2
.end method

.method public setRemovePhoneListener(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->removePhoneListener:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;

    return-void
.end method
