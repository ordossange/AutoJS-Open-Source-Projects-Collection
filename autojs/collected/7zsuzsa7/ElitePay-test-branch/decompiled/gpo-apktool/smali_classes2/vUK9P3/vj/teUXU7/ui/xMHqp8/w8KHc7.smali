.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8$k6yeW1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8$k6yeW1;"
    }
.end annotation


# instance fields
.field private getProfileModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;

.field private key:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private refreshHomePageName:Z

.field private type:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;-><init>()V

    return-void
.end method

.method private awHJu2(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->cbl8B1()V

    const-string v0, "DDmZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "DDmz"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    sget-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v0, p1}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/tabs/TabLayout$Tab;->select()V

    :cond_2
    const-string v0, "DDmh"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v0, p1}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->select()V

    :cond_3
    return-void
.end method

.method private cbl8B1()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/wTp169;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/wTp169;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method private fnvjM1()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDmK"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    const-string v1, "DDmJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "DDm4"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->bottom2:Landroid/widget/TextView;

    const-string v1, "DDmw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->bottom3:Landroid/widget/TextView;

    const-string v1, "DDm1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->phoneNum:Landroid/widget/TextView;

    const-string v1, "DDmR"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    const-string v0, "DDmW"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->bottom2:Landroid/widget/TextView;

    const-string v1, "DDmU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->bottom3:Landroid/widget/TextView;

    const-string v1, "DDmf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->phoneNum:Landroid/widget/TextView;

    const-string v1, "DDmG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    return-void
.end method

.method private getProfile()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->getProfileModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;->getProfile()V

    return-void
.end method

.method private lNRRb5()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->ivMore:Landroid/widget/ImageView;

    const v1, 0x7f0701b3

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->tvMore:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050073

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->more:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->home:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->suki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->kita:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->ivEdit:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->getProfileModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;->setGetProfileListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8$k6yeW1;)V

    return-void
.end method

.method private pBhdS9(LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getPhotoFormat()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->key:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getPhoto()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->url:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "DDmp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getName()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->name:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getMobile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getEmail()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mContext:Landroid/content/Context;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->url:Ljava/lang/String;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v5, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v5, v5, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->header:Landroid/widget/ImageView;

    const v6, 0x7f070206

    invoke-static {v3, v4, v5, v6}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->url:Ljava/lang/String;

    const-string v5, "DDmy"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->url:Ljava/lang/String;

    invoke-virtual {v3, v5, v4}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->name:Landroid/widget/TextView;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->name:Ljava/lang/String;

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->name:Ljava/lang/String;

    const-string v5, "DDml"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->name:Ljava/lang/String;

    invoke-virtual {v3, v5, v4}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->refreshHomePageName:Z

    if-eqz v3, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v3

    new-instance v4, LvUK9P3/vj/teUXU7/jb6uj2/lUTnR3;

    invoke-direct {v4}, LvUK9P3/vj/teUXU7/jb6uj2/lUTnR3;-><init>()V

    invoke-virtual {v3, v4}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_4

    const-string v3, "DDmq"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->retailerId:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "DDmV"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->rlAccessLevel:Landroid/widget/RelativeLayout;

    const/16 v4, 0x8

    invoke-virtual {v3, v4}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_1
    const-string v3, "DDmv"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->retailerId:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "DDmM"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    const-string v3, "DDmk"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->type:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->retailerId:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "DDmg"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->mobileNum:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->tvEmailAddress:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getAccessLevel()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zKVd21;->tvAccessLevel:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;->getAccessLevel()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_7
    return-void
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
    const v0, 0x7f0c00fa

    return v0
.end method

.method public getProfileSuccrss(LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->pBhdS9(LvUK9P3/vj/teUXU7/uGmoy8/d1xL95;)V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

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
    const/4 p1, 0x1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->awHJu2(I)V

    goto :goto_1

    :sswitch_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/sFZwA3;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/sFZwA3;-><init>()V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    goto :goto_1

    :sswitch_2
    const/4 p1, 0x2

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->awHJu2(I)V

    goto :goto_1

    :sswitch_3
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/jrWDz6;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDmd"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->name:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDma"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->url:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDmS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->key:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_4
    const/4 p1, 0x0

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->awHJu2(I)V

    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f090193 -> :sswitch_4
        0x7f0901f6 -> :sswitch_3
        0x7f090268 -> :sswitch_2
        0x7f090352 -> :sswitch_1
        0x7f0904ec -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onCreate(Landroid/os/Bundle;)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onDestroyView()V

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

    const/16 v1, 0x271e

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->getProfileModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jZzBa8;->getProfile()V

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/sJW915;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/sJW915;->isRefreshHomePageName()Z

    move-result p1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->refreshHomePageName:Z

    :cond_1
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->fnvjM1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->getProfile()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;->lNRRb5()V

    return-void
.end method
