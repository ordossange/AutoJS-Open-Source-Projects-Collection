.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;
.super Landroid/app/DialogFragment;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private recyclerview:Landroidx/recyclerview/widget/RecyclerView;

.field private tag:Ljava/lang/String;

.field private title:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    return-void
.end method

.method private dzBDh8(Landroid/app/Dialog;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f09052f

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->title:Landroid/widget/TextView;

    const v0, 0x7f09040c

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method

.method private setTitle(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->title:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private x3MzR2(Landroid/os/Bundle;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDmnb"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->list:Ljava/util/List;

    const-string v0, "DDmnN"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setTitle(Ljava/lang/String;)V

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->list:Ljava/util/List;

    if-eqz p1, :cond_2

    new-instance p1, LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;

    const v0, 0x7f0c0122

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->list:Ljava/util/List;

    invoke-direct {p1, v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;-><init>(ILjava/util/List;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->getActivity()Landroid/app/Activity;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/nrbxh9/du8oV2;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    return-void
.end method


# virtual methods
.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->getActivity()Landroid/app/Activity;

    move-result-object v0

    const v1, 0x7f120113

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v1, 0x7f0c00fd

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setContentView(I)V

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    const v1, 0x7f120003

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    const/4 v2, -0x1

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    const/high16 v2, 0x43a50000    # 330.0f

    invoke-static {v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/aOLNT6;->z8qBx0(F)I

    move-result v2

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    const/16 v2, 0x50

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->dzBDh8(Landroid/app/Dialog;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->getTag()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->x3MzR2(Landroid/os/Bundle;)V

    return-object p1
.end method

.method public onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-direct {p1, p2}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setPosition(I)V

    const-string p2, "DDmDs"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_1
    const-string p2, "DDmDn"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    const/4 p2, 0x2

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_2
    const-string p2, "DDmDD"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    const/4 p2, 0x3

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_3
    const-string p2, "DDmD7"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/4 p3, 0x4

    if-eqz p2, :cond_4

    invoke-virtual {p1, p3}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_4
    const-string p2, "DDmD8"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-virtual {p1, p3}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_5
    const-string p2, "DDmDe"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    const/4 p2, 0x5

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_6
    const-string p2, "DDmDm"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->tag:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_7

    const/4 p2, 0x6

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->setLocation(I)V

    :cond_7
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p2

    invoke-virtual {p2, p1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->dismiss()V

    return-void
.end method
