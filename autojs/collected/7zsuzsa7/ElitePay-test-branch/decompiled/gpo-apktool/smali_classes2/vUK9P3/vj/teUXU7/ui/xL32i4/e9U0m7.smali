.class public LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;",
        ">;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    return-object p0
.end method


# virtual methods
.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0076

    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    const-string v0, "DDex9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance p1, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->list:Ljava/util/List;

    invoke-direct {p1, p0, v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;-><init>(Landroid/content/Context;Ljava/util/List;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->setHasStableIds(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->add:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->setDeletePhoneListener(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$biv4H5;)V

    return-void
.end method
