.class public LvUK9P3/vj/teUXU7/daLbx7/evWeA8;
.super Landroid/widget/RelativeLayout;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68$wmh2u8;


# instance fields
.field private collectModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;

.field private context:Landroid/content/Context;

.field private flag:Z

.field private img:Ljava/lang/String;

.field private iv_heart:Landroid/widget/ImageView;

.field private iv_marchant:Landroid/widget/ImageView;

.field private name:Ljava/lang/String;

.field private serviceId:Ljava/lang/String;

.field private tv_marchant_name:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->context:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->context:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->init()V

    return-void
.end method

.method private init()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->context:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c018f

    invoke-virtual {v0, v1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f090224

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_marchant:Landroid/widget/ImageView;

    const v1, 0x7f0905e9

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->tv_marchant_name:Landroid/widget/TextView;

    const v1, 0x7f090205

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_heart:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->context:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->collectModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->lNRRb5()V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_heart:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->collectModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;->setCollectListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68$wmh2u8;)V

    return-void
.end method


# virtual methods
.method public collectSuccess()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->flag:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setFlag(Z)V

    return-void
.end method

.method public getImg()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->img:Ljava/lang/String;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->name:Ljava/lang/String;

    return-object v0
.end method

.method public hideHeart()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_heart:Landroid/widget/ImageView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method

.method public isFlag()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->flag:Z

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->collectModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->flag:Z

    xor-int/lit8 v0, v0, 0x1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->serviceId:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d1ZD68;->collect(ZLjava/lang/String;)V

    return-void
.end method

.method public setFlag(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->flag:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_heart:Landroid/widget/ImageView;

    const v0, 0x7f07018c

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_heart:Landroid/widget/ImageView;

    const v0, 0x7f07018b

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :goto_1
    return-void
.end method

.method public setMarchantImg(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->img:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->context:Landroid/content/Context;

    const/high16 v1, 0x40800000    # 4.0f

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/aOLNT6;->z8qBx0(F)I

    move-result v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->iv_marchant:Landroid/widget/ImageView;

    invoke-static {v0, p1, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->vsr0J9(Landroid/content/Context;Ljava/lang/String;ILandroid/widget/ImageView;)V

    return-void
.end method

.method public setMarchantName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->name:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->tv_marchant_name:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setServiceId(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->serviceId:Ljava/lang/String;

    return-void
.end method
