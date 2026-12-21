.class public LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4$nip5g0;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5$x0b2k9;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1$sR7WZ4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4$nip5g0;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5$x0b2k9;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1$sR7WZ4;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;

.field private customerId:Ljava/lang/String;

.field private deleteSukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;

.field private firstDaySmsReminder:Ljava/lang/String;

.field private mySukiListRefresh:Z

.field private phoneList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7$iu4Wz2;",
            ">;"
        }
    .end annotation
.end field

.field private secondDaySmsReminder:Ljava/lang/String;

.field private serviceTypeListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;

.field private serviceTypeResponseList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;",
            ">;"
        }
    .end annotation
.end field

.field private sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

.field private sukiDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;

.field private trialPeriodDays:Ljava/lang/String;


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->phoneList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->serviceTypeResponseList:Ljava/util/List;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->customerId:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->deleteSukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method private cTsej3()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->serviceTypeResponseList:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_5

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->serviceTypeResponseList:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getServiceType()Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDel4"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    const v4, 0x3e4ccccd    # 0.2f

    if-eqz v3, :cond_1

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getFinalStatus()Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->buyLoad:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v4}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->buyLoad:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v0}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    :cond_1
    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getServiceType()Ljava/lang/String;

    move-result-object v3

    const-string v5, "DDelw"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getFinalStatus()Z

    move-result v3

    if-nez v3, :cond_2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlPayBill:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v4}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlPayBill:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v0}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    :cond_2
    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getServiceType()Ljava/lang/String;

    move-result-object v3

    const-string v5, "DDel1"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getFinalStatus()Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlCashIn:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v4}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlCashIn:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v0}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    :cond_3
    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getServiceType()Ljava/lang/String;

    move-result-object v3

    const-string v5, "DDelR"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;->getFinalStatus()Z

    move-result v2

    if-nez v2, :cond_4

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlRemit:Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v4}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlRemit:Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v0}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_1

    :cond_5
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

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;)V

    const/4 v2, 0x7

    const-string v3, "DDelr"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, p0, v2, v3, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method private iT5Or9()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mySukiListRefresh:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->finish()V

    return-void
.end method

.method private initModel()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->customerId:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;->getSukiDetail(Ljava/lang/String;)V

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->deleteSukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->serviceTypeListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;->getServiceTypeList()V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->buyLoad:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->ivEdit:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlGoPay:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->tvAllTransaction:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->tvRecentTransaction:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlPayBill:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlCashIn:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlRemit:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;->setGetSukiDetailListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4$nip5g0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->delete:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->deleteSukiModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5;->setDeleteSukiListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uIkMs5$x0b2k9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->serviceTypeListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1;->setServiceTypeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jDUrA1$sR7WZ4;)V

    return-void
.end method

.method private ldS8a8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlCashIn:Landroid/widget/RelativeLayout;

    const v1, 0x3e4ccccd    # 0.2f

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlRemit:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlPayBill:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlGoPay:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setAlpha(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlCashIn:Landroid/widget/RelativeLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlRemit:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlPayBill:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->rlGoPay:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setClickable(Z)V

    return-void
.end method

.method private mqa0W2(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/bEosS9;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    const-string v2, "DDelE"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->taAiP1(Landroid/content/Intent;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private oROqf3()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;

    const v1, 0x7f0c0128

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->phoneList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5$1;

    invoke-direct {v0, p0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    return-void
.end method

.method private taAiP1(Landroid/content/Intent;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getEmail()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDelA"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getCmMobileVo()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7$iu4Wz2;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7$iu4Wz2;->getMobile()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDel6"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    return-void
.end method

.method private transaction(Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDelX"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDelH"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getId()I

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v1, "DDelK"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDelJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private v8GIl3(LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getPhoto()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "DDel5"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getEmail()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getRecentOrder()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getCreateTimeUs()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mContext:Landroid/content/Context;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v6, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v6, v6, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->photo:Landroid/widget/ImageView;

    const v7, 0x7f070206

    invoke-static {v5, v0, v6, v7}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->name:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->recentTransaction:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->tvEmailAddress:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->accountCreate:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->accountCreate:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/y2EjE3;->tvAllTransaction:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDel9"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method


# virtual methods
.method public deleteSuccessful()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/xyTrN3;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/xyTrN3;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->finish()V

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
    const v0, 0x7f0c00b4

    return v0
.end method

.method public getServiceTypeResponse(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/suLQA6;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->serviceTypeResponseList:Ljava/util/List;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->cTsej3()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->iT5Or9()V

    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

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
    const-string p1, "DDelW"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->transaction(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_1
    const-string p1, "DDelU"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->transaction(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_2
    const-string p1, "DDelf"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mqa0W2(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_3
    const-string p1, "DDelG"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mqa0W2(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_4
    const-string p1, "DDelZ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mqa0W2(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_5
    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/yVuNn6;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDelz"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_6
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->hIR1H9()V

    goto :goto_1

    :sswitch_7
    const-string p1, "DDelh"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mqa0W2(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_8
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->iT5Or9()V

    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f09007e -> :sswitch_8
        0x7f0900a4 -> :sswitch_7
        0x7f0900f0 -> :sswitch_6
        0x7f0901f6 -> :sswitch_5
        0x7f090432 -> :sswitch_4
        0x7f090461 -> :sswitch_3
        0x7f090468 -> :sswitch_2
        0x7f09056c -> :sswitch_1
        0x7f090622 -> :sswitch_0
    .end sparse-switch
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDelp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->customerId:Ljava/lang/String;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    const-string v0, "DDely"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->trialPeriodDays:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    const-string v0, "DDell"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->firstDaySmsReminder:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    const-string v0, "DDelq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->secondDaySmsReminder:Ljava/lang/String;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->oROqf3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->lNRRb5()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->trialPeriodDays:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->secondDaySmsReminder:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    if-le p1, v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->cTsej3()V

    :cond_1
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

    const/16 v0, 0x2724

    if-ne p1, v0, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->mySukiListRefresh:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->customerId:Ljava/lang/String;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wY7KQ4;->getSukiDetail(Ljava/lang/String;)V

    :cond_1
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

.method public successful(LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->sukiDetail:LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;->getCmMobileVo()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->phoneList:Ljava/util/List;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/lTaNL0;->setNewData(Ljava/util/List;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;->v8GIl3(LvUK9P3/vj/teUXU7/uGmoy8/vg1fX7;)V

    return-void
.end method
