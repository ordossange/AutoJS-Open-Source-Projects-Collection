.class public LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;",
        ">;"
    }
.end annotation


# instance fields
.field private beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private ivStatus:Landroid/widget/ImageView;

.field private llDetails:Landroid/widget/LinearLayout;

.field private ll_root:Landroid/widget/LinearLayout;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private rl_root:Landroid/widget/RelativeLayout;

.field private senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

.field private transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

.field private transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

.field private tvAccountID:Landroid/widget/TextView;

.field private tvAccountNumber:Landroid/widget/TextView;

.field private tvAmount:Landroid/widget/TextView;

.field private tvBeneficiaryName:Landroid/widget/TextView;

.field private tvClose:Landroid/widget/TextView;

.field private tvConvenienceFee:Landroid/widget/TextView;

.field private tvDate:Landroid/widget/TextView;

.field private tvIdentifier:Landroid/widget/TextView;

.field private tvPrint:Landroid/widget/TextView;

.field private tvReferenceNumber:Landroid/widget/TextView;

.field private tvSave:Landroid/widget/TextView;

.field private tvSenderName:Landroid/widget/TextView;

.field private tvService:Landroid/widget/TextView;

.field private tvServiceReference:Landroid/widget/TextView;

.field private tvStatus:Landroid/widget/TextView;

.field private tvTotalAmount:Landroid/widget/TextView;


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

    return-void
.end method

.method private checkPermission()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe5b"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_2

    const/4 v1, 0x4

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    const/4 v0, 0x1

    const-string v2, "DDe5N"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v0

    const-string v0, "DDe9s"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x2

    aput-object v0, v1, v2

    const/4 v0, 0x3

    const-string v3, "DDe9n"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v0

    invoke-static {p0, v1, v2}, Landroidx/core/app/ActivityCompat;->requestPermissions(Landroid/app/Activity;[Ljava/lang/String;I)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->ll_root:Landroid/widget/LinearLayout;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    :cond_2
    return-void
.end method

.method private close()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    const-string v1, "DDe9D"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    const-string v1, "DDe97"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    const-string v1, "DDe98"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->startActivity(Landroid/content/Intent;)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/e9KMf8;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/e9KMf8;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe9e"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe9m"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDe9I"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDe90"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    :cond_2
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDe9L"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    :cond_3
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe9t"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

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
    return-void
.end method

.method private oaP6E7(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe9E"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->llDetails:Landroid/widget/LinearLayout;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvSave:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvPrint:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const v0, 0x7f110250

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    const v0, 0x7f05007a

    const v1, 0x7f070211

    const v2, 0x7f0700aa

    invoke-direct {p0, p1, v2, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->setStatus(Ljava/lang/String;III)V

    goto :goto_1

    :cond_1
    const v0, 0x7f050077

    const v1, 0x7f07020d

    const v2, 0x7f0700b8

    invoke-direct {p0, p1, v2, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->setStatus(Ljava/lang/String;III)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->llDetails:Landroid/widget/LinearLayout;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvSave:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvPrint:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method private setStatus(Ljava/lang/String;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvStatus:Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvStatus:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->ivStatus:Landroid/widget/ImageView;

    invoke-virtual {p1, p4}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method private vU1t54()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f09048a

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvSave:Landroid/widget/TextView;

    const v0, 0x7f0903d7

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvPrint:Landroid/widget/TextView;

    const v0, 0x7f0900c8

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvClose:Landroid/widget/TextView;

    const v0, 0x7f0905af

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvDate:Landroid/widget/TextView;

    const v0, 0x7f090623

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvReferenceNumber:Landroid/widget/TextView;

    const v0, 0x7f090635

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvServiceReference:Landroid/widget/TextView;

    const v0, 0x7f090632

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvService:Landroid/widget/TextView;

    const v0, 0x7f090567

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvAccountNumber:Landroid/widget/TextView;

    const v0, 0x7f090631

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvSenderName:Landroid/widget/TextView;

    const v0, 0x7f0905d6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvIdentifier:Landroid/widget/TextView;

    const v0, 0x7f090588

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvBeneficiaryName:Landroid/widget/TextView;

    const v0, 0x7f090571

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvAmount:Landroid/widget/TextView;

    const v0, 0x7f0905ac

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvConvenienceFee:Landroid/widget/TextView;

    const v0, 0x7f090651

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvTotalAmount:Landroid/widget/TextView;

    const v0, 0x7f090256

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->ivStatus:Landroid/widget/ImageView;

    const v0, 0x7f09063d

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvStatus:Landroid/widget/TextView;

    const v0, 0x7f0902d1

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->llDetails:Landroid/widget/LinearLayout;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->oaP6E7(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe9x"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getData()LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;->getTransactionDateTime()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe92"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvDate:Landroid/widget/TextView;

    const/4 v2, 0x0

    aget-object v0, v0, v2

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvReferenceNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getData()LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;->getTraceNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvServiceReference:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getData()LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;->getServiceReference()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvService:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getData()LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;->getServiceName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getData()LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;->getAccountNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvSenderName:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderLastName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDe9T"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderFirstName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "DDe9Y"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderMiddleName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvIdentifier:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionResponse:LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;->getData()LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5$oH02F5;->getIdentifier()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvBeneficiaryName:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryLastName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryFirstName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMiddleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvAmount:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getAmount()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvConvenienceFee:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getConvenienceFee()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvTotalAmount:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getTotalAmount()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    const v0, 0x7f0902fa

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->ll_root:Landroid/widget/LinearLayout;

    const v0, 0x7f090472

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->rl_root:Landroid/widget/RelativeLayout;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvClose:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvSave:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->tvPrint:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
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
    const v0, 0x7f0c00aa

    return v0
.end method

.method synthetic lambda$refreshUI$0$com-vj-gcashperaoutlet-ui-activity-SmartPadalaTransactionResponseActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->close()V

    return-void
.end method

.method synthetic lambda$refreshUI$1$com-vj-gcashperaoutlet-ui-activity-SmartPadalaTransactionResponseActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->rl_root:Landroid/widget/RelativeLayout;

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->cBZrl1(Landroid/app/Activity;Landroid/view/View;)V

    const-string p1, "DDe9A"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$refreshUI$2$com-vj-gcashperaoutlet-ui-activity-SmartPadalaTransactionResponseActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1f

    if-lt p1, v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->checkPermission()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->ll_root:Landroid/widget/LinearLayout;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    :goto_1
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->close()V

    return-void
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->vU1t54()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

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
    const p1, 0x7f110056

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->sF5qg6(Ljava/lang/String;)V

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->mContext:Landroid/content/Context;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;->ll_root:Landroid/widget/LinearLayout;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onPointerCaptureChanged(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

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
