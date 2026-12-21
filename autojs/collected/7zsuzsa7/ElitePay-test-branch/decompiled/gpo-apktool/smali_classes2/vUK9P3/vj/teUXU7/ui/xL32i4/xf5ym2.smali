.class public LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7$cSfUU8;


# instance fields
.field private dspreqOwnerRetailer:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private duplicateRetailerId:Ljava/lang/String;

.field private duplicateUserProfileId:Ljava/lang/String;

.field private mergeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;

.field private ownerStore:Z

.field private reqOwnerRetailerMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private tv_name_retailer:Landroid/widget/TextView;

.field private tv_store_name:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;-><init>()V

    return-void
.end method

.method private dzBDh8()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0905f7

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->tv_name_retailer:Landroid/widget/TextView;

    const v0, 0x7f09063f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->tv_store_name:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    const-string v1, "DDeHv"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeHM"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeHk"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDeHg"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDeHd"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->tv_name_retailer:Landroid/widget/TextView;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    invoke-interface {v7, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    invoke-interface {v7, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->tv_store_name:Landroid/widget/TextView;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    invoke-interface {v6, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->tv_name_retailer:Landroid/widget/TextView;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    invoke-interface {v6, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->tv_store_name:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeHh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->ownerStore:Z

    const-string v1, "DDeHp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->duplicateUserProfileId:Ljava/lang/String;

    const-string v1, "DDeHy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->duplicateRetailerId:Ljava/lang/String;

    const-string v1, "DDeHl"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    const-string v1, "DDeHq"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    return-void
.end method

.method private initTitle()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f110132

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->title:Landroid/widget/TextView;

    const-string v1, "DDeHV"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    if-eqz v0, :cond_1

    const-string v1, "DDeHa"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->duplicateRetailerId:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    const-string v1, "DDeHS"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->duplicateUserProfileId:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->mergeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;->merge(Ljava/util/Map;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dspreqOwnerRetailer:Ljava/util/Map;

    if-eqz v0, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->mergeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;->mergeDsp(Ljava/util/Map;)V

    :cond_2
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public mergeSuccessful()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->ownerStore:Z

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/zOKZu3;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/y0ELV7;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->reqOwnerRetailerMap:Ljava/util/Map;

    check-cast v1, Ljava/io/Serializable;

    const-string v2, "DDeHu"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->startActivity(Landroid/content/Intent;)V

    :goto_1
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->initTitle()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->dzBDh8()V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xf5ym2;->mergeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7;->setMergeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oK7JE7$cSfUU8;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0035

    return v0
.end method
