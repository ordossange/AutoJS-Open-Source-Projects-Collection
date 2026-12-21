.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1$eVoPJ8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1$eVoPJ8;"
    }
.end annotation


# instance fields
.field private bottom2:Landroid/widget/TextView;

.field private bottom3:Landroid/widget/TextView;

.field private home:Landroid/widget/LinearLayout;

.field private iv_more:Landroid/widget/ImageView;

.field private kita:Landroid/widget/LinearLayout;

.field private language:Ljava/lang/String;

.field private more:Landroid/widget/LinearLayout;

.field private suki:Landroid/widget/LinearLayout;

.field private tv_more:Landroid/widget/TextView;

.field private type:Ljava/lang/String;

.field private userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

.field private userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

.field private versionUpdataModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;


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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->ivDjp5()V

    const-string v0, "DDmDq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "DDmDV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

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
    const-string v0, "DDmDv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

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

.method private dzBDh8(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090193

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->home:Landroid/widget/LinearLayout;

    const v0, 0x7f0904ec

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->suki:Landroid/widget/LinearLayout;

    const v0, 0x7f090268

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->kita:Landroid/widget/LinearLayout;

    const v0, 0x7f090352

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->more:Landroid/widget/LinearLayout;

    const v0, 0x7f09008e

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->bottom3:Landroid/widget/TextView;

    const v0, 0x7f09008d

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->bottom2:Landroid/widget/TextView;

    const v0, 0x7f090225

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->iv_more:Landroid/widget/ImageView;

    const v0, 0x7f0905f4

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->tv_more:Landroid/widget/TextView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->iv_more:Landroid/widget/ImageView;

    const v0, 0x7f0701b3

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->tv_more:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f050073

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->tvVersion:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDmDp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/hDp6U6;->gOlba3()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    const-string v0, "DDmDy"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->tvIsUpdata:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_1
    const-string p1, "DDmDl"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->frontliners:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->frontliners:Landroid/widget/RelativeLayout;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_1
    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    check-cast v0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->versionUpdataModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;

    return-void
.end method

.method private ivDjp5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/m1OPS5;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/m1OPS5;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->more:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->home:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->suki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->kita:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->changePin:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->rlFingerprintOgin:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->rlLanguage:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->rlVersionUpdate:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->frontliners:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->versionUpdataModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;->setVersionUpdataListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1$eVoPJ8;)V

    return-void
.end method

.method private mAd6p7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->FILIPINO:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->language:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->tvLanguage:Landroid/widget/TextView;

    const v1, 0x7f1102c0

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->ENGLISH:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->language:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->tvLanguage:Landroid/widget/TextView;

    const v1, 0x7f110285

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    return-void
.end method

.method private msHQe2()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDmDz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mContext:Landroid/content/Context;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDmDh"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->language:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->ENGLISH:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->language:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mContext:Landroid/content/Context;

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->language:Ljava/lang/String;

    invoke-virtual {v1, v0, v2}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method private oYOMu7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getUserBbDao()LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    sget-object v1, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0$fHqvG2;->Phone:Lorg/greenrobot/greendao/Property;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/greenrobot/greendao/Property;->eq(Ljava/lang/Object;)Lorg/greenrobot/greendao/query/WhereCondition;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Lorg/greenrobot/greendao/query/WhereCondition;

    invoke-virtual {v0, v1, v2}, Lorg/greenrobot/greendao/query/QueryBuilder;->where(Lorg/greenrobot/greendao/query/WhereCondition;[Lorg/greenrobot/greendao/query/WhereCondition;)Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/QueryBuilder;->build()Lorg/greenrobot/greendao/query/Query;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/Query;->unique()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    const v1, 0x7f0502f2

    const v2, 0x7f11027d

    if-eqz v0, :cond_2

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->getFinger()Z

    move-result v0

    if-eqz v0, :cond_1

    const v0, 0x7f110284

    const v1, 0x7f05003a

    invoke-direct {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->wlV613(II)V

    goto :goto_1

    :cond_1
    invoke-direct {p0, v2, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->wlV613(II)V

    goto :goto_1

    :cond_2
    invoke-direct {p0, v2, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->wlV613(II)V

    :goto_1
    return-void
.end method

.method private vhvix3()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDmD1"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "DDmDR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->bottom2:Landroid/widget/TextView;

    const-string v1, "DDmDW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->bottom3:Landroid/widget/TextView;

    const-string v1, "DDmDU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    const-string v0, "DDmDf"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->bottom2:Landroid/widget/TextView;

    const-string v1, "DDmDG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->bottom3:Landroid/widget/TextView;

    const-string v1, "DDmDZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    return-void
.end method

.method private wlV613(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->fingerprintLoginFlag:Landroid/widget/TextView;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cvu066;->fingerprintLoginFlag:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    return-void
.end method


# virtual methods
.method protected addStatusBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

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
    const v0, 0x7f0c00fe

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const/4 v0, 0x1

    const/4 v1, 0x0

    sparse-switch p1, :sswitch_data_0

    goto/16 :goto_2

    :sswitch_0
    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->awHJu2(I)V

    goto/16 :goto_2

    :sswitch_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->versionUpdataModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/daGSV1;->versionUpdata()V

    goto/16 :goto_2

    :sswitch_2
    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/gafZS9;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->startActivity(Landroid/content/Intent;)V

    goto :goto_2

    :sswitch_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mContext:Landroid/content/Context;

    invoke-static {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->isHardwareDetected()Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;

    invoke-direct {p1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    const-string v2, "DDmDM"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->getFinger()Z

    move-result v0

    invoke-virtual {p1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    :goto_1
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->startActivity(Landroid/content/Intent;)V

    goto :goto_2

    :cond_2
    const p1, 0x7f110050

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->sF5qg6(Ljava/lang/String;Z)V

    goto :goto_2

    :sswitch_4
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/sFZwA3;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/sFZwA3;-><init>()V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    goto :goto_2

    :sswitch_5
    const/4 p1, 0x2

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->awHJu2(I)V

    goto :goto_2

    :sswitch_6
    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->awHJu2(I)V

    goto :goto_2

    :sswitch_7
    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->startActivity(Landroid/content/Intent;)V

    goto :goto_2

    :sswitch_8
    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->startActivity(Landroid/content/Intent;)V

    :goto_2
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f0900bc -> :sswitch_8
        0x7f09017c -> :sswitch_7
        0x7f090193 -> :sswitch_6
        0x7f090268 -> :sswitch_5
        0x7f090352 -> :sswitch_4
        0x7f09043c -> :sswitch_3
        0x7f090454 -> :sswitch_2
        0x7f090481 -> :sswitch_1
        0x7f0904ec -> :sswitch_0
    .end sparse-switch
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
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result p1

    const/16 v0, 0x2726

    if-ne p1, v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->oYOMu7()V

    :cond_1
    return-void
.end method

.method public onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onStart()V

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

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->msHQe2()V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->dzBDh8(Landroid/view/View;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->lNRRb5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->vhvix3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->oYOMu7()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->mAd6p7()V

    return-void
.end method

.method public versionUpdataSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/tVNKR2;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/tVNKR2;->isUpdate()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;-><init>()V

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "DDmDk"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/tVNKR2;->isForceUpdate()Z

    move-result p1

    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;->setArguments(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    const-string v1, "DDmDg"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const-string p1, "DDmDd"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;->sF5qg6(Ljava/lang/String;)V

    :cond_2
    :goto_1
    return-void
.end method
