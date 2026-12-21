.class public LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73$k8t1T9;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73$k8t1T9;"
    }
.end annotation


# instance fields
.field private ADDSUKI:Ljava/lang/String;

.field private EDITSUKI:Ljava/lang/String;

.field private SAVE:Ljava/lang/String;

.field private addASukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;

.field private addphoneAdapter:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

.field private email:Ljava/lang/String;

.field private from:Ljava/lang/String;

.field private imgUrl:Ljava/lang/String;

.field private isSaveProfile:Z

.field private key:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private ll_add_phone:Landroid/widget/RelativeLayout;

.field private ll_delete_photo:Landroid/widget/LinearLayout;

.field private ll_replace_photo:Landroid/widget/LinearLayout;

.field private name:Ljava/lang/String;

.field private phoneKey:Ljava/lang/String;

.field private phoneList:Landroidx/recyclerview/widget/RecyclerView;

.field private phoneNum:Ljava/lang/String;

.field private phoneStr:Ljava/lang/String;

.field private phones:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

.field private pos:I

.field private sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

.field private suki_name:Landroid/widget/EditText;

.field private suki_photo:Landroid/widget/ImageView;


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

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->pos:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    const-string v0, "DDefJ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->imgUrl:Ljava/lang/String;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phones:Ljava/util/List;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;Ljava/util/List;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->rafaE0(Ljava/util/List;I)V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$102(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;Ljava/util/List;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    return-object p1
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addphoneAdapter:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    return-object p0
.end method

.method static synthetic access$402(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneKey:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_photo:Landroid/widget/ImageView;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method private bhUeZ1()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x4

    if-le v0, v1, :cond_1

    const-string v0, "DDef4"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Ljp/wasabeef/recyclerview/animators/FadeInDownAnimator;

    invoke-direct {v1}, Ljp/wasabeef/recyclerview/animators/FadeInDownAnimator;-><init>()V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;

    move-result-object v0

    const-wide/16 v1, 0x258

    invoke-virtual {v0, v1, v2}, Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;->setAddDuration(J)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    const-string v1, "DDefw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addphoneAdapter:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->notifyItemInserted(I)V

    return-void
.end method

.method private dycRq3()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneNum:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/k8ByR1;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v1, p0, v2, v3}, LvUK9P3/vj/teUXU7/daLbx7/k8ByR1;-><init>(Landroid/content/Context;IZ)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    invoke-direct {v0, p0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;-><init>(Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addphoneAdapter:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addphoneAdapter:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->setRemovePhoneListener(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;)V

    return-void
.end method

.method private dzBDh8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0902f1

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ll_replace_photo:Landroid/widget/LinearLayout;

    const v0, 0x7f0902cf

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ll_delete_photo:Landroid/widget/LinearLayout;

    const v0, 0x7f0902b8

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ll_add_phone:Landroid/widget/RelativeLayout;

    const v0, 0x7f0904f0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_photo:Landroid/widget/ImageView;

    const v0, 0x7f0903c0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    const v0, 0x7f0904ef

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_name:Landroid/widget/EditText;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->dycRq3()V

    return-void
.end method

.method private f6i562()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->hGZ0k1(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0, p0, p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->nhFsY4(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->TAG:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->show(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private hIR1H9()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2$3;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)V

    const/4 v2, 0x7

    const-string v3, "DDefV"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, p0, v2, v3, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method private initIntent()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDefG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->key:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDefZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->isSaveProfile:Z

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDefz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDefh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneNum:Ljava/lang/String;

    return-void
.end method

.method private initModel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addASukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;

    return-void
.end method

.method private lNRRb5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ll_replace_photo:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ll_delete_photo:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ll_add_phone:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->setPicturerUpLoadListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addASukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;->setAddSukiListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73$k8t1T9;)V

    return-void
.end method

.method private qixov3()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_name:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->name:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->sukiEmail:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->email:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    const-string v1, "DDef1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/apache/commons/lang3/StringUtils;->join(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneStr:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->name:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "DDefR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneStr:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "DDefW"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_4

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v2, 0xb

    if-eq v1, v2, :cond_3

    const-string v0, "DDefU"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->SAVE:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addASukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->name:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneStr:Ljava/lang/String;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->email:Ljava/lang/String;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneKey:Ljava/lang/String;

    iget-boolean v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->isSaveProfile:Z

    const-string v2, "DDeff"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {v1 .. v7}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bF5o73;->qixov3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    :cond_5
    return-void
.end method

.method private rafaE0(Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->list:Ljava/util/List;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Ljp/wasabeef/recyclerview/animators/FadeInAnimator;

    invoke-direct {v0}, Ljp/wasabeef/recyclerview/animators/FadeInAnimator;-><init>()V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;

    move-result-object p1

    const-wide/16 v0, 0x1f4

    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;->setRemoveDuration(J)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->addphoneAdapter:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->notifyItemRemoved(I)V

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance p2, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2$2;

    invoke-direct {p2, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;)V

    const-wide/16 v0, 0x320

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private u8ZlV7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDefp"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->EDITSUKI:Ljava/lang/String;

    const v0, 0x7f110261

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->SAVE:Ljava/lang/String;

    const-string v0, "DDefy"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ADDSUKI:Ljava/lang/String;

    const-string v0, "DDefl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->key:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->title:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->EDITSUKI:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->btnNext:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->SAVE:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->sukiName:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    const-string v0, "DDefq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->key:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->title:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->ADDSUKI:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->btnNext:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->SAVE:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method public addSukiSuccessful()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_name:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;->setName(Ljava/lang/String;)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v1

    invoke-virtual {v1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/dcAR62;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->finish()V

    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0022

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    sparse-switch p1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->f6i562()V

    goto :goto_1

    :sswitch_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const v0, 0x7f070206

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_photo:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->hIR1H9()V

    goto :goto_1

    :sswitch_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->bhUeZ1()V

    goto :goto_1

    :sswitch_3
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->qixov3()V

    goto :goto_1

    :sswitch_4
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->finish()V

    :cond_1
    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f09007e -> :sswitch_4
        0x7f09009d -> :sswitch_3
        0x7f0902b8 -> :sswitch_2
        0x7f0902cf -> :sswitch_1
        0x7f0902f1 -> :sswitch_0
    .end sparse-switch
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->u8ZlV7()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->lNRRb5()V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const p1, 0x7f11018a

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method

.method public varargs onEasyPermissionGranted(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->f6i562()V

    return-void
.end method

.method public onEvent(LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result v0

    const/16 v1, 0x2717

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->ndIJB2(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->picturerUpLoad(Ljava/lang/String;)V

    return-void

    :cond_2
    const p1, 0x7f1102dd

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method protected onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStart()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public picturerUpLoadFail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f110305

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public picturerUpLoadSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->phoneKey:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->imgUrl:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;->suki_photo:Landroid/widget/ImageView;

    const v1, 0x7f070206

    invoke-static {p0, p1, v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    return-void
.end method
