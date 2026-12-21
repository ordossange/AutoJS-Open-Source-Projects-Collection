.class public LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7$oo74l4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61$nvBf41;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7$oo74l4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61$nvBf41;"
    }
.end annotation


# instance fields
.field private addFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;

.field private compressedImg:Ljava/lang/String;

.field private editFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;

.field private email:Ljava/lang/String;

.field private frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

.field private imgKey:Ljava/lang/String;

.field private imgUrl:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private phoneNum:Ljava/lang/String;

.field private picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;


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

    const-string v0, "DDeMl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgUrl:Ljava/lang/String;

    return-void
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgKey:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method private checkPermission()V
    .locals 1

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

    :cond_1
    return-void
.end method

.method private dzBDh8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getPhotoFormat()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgKey:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiName:Landroid/widget/EditText;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->loseFocus(Landroid/widget/EditText;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->etPhone:Landroid/widget/EditText;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->loseFocus(Landroid/widget/EditText;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiName:Landroid/widget/EditText;

    const/high16 v1, 0x3f000000    # 0.5f

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setAlpha(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->etPhone:Landroid/widget/EditText;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setAlpha(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->title:Landroid/widget/TextView;

    const-string v1, "DDeMk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->btnNext:Landroid/widget/TextView;

    const-string v1, "DDeMg"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiName:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->etPhone:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getContactNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiEmail:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getEmailAddress()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getProfileImage()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiPhoto:Landroid/widget/ImageView;

    const v2, 0x7f070206

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_1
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

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->TAG:Ljava/lang/String;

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

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;)V

    const/4 v2, 0x7

    const-string v3, "DDeMd"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, p0, v2, v3, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeMM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->addFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->editFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->llDeletePhoto:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->llReplacePhoto:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->setPicturerUpLoadListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->addFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;->setAddFrontLinerListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7$oo74l4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->editFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;->setEditFrontlinersListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61$nvBf41;)V

    return-void
.end method

.method private umKrf5()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->name:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiEmail:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->email:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->etPhone:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->phoneNum:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->name:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "DDeMq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->phoneNum:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "DDeMV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->phoneNum:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0xb

    if-eq v0, v1, :cond_3

    const-string v0, "DDeMv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->addFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->phoneNum:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->email:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->name:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgKey:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oeh2b7;->umKrf5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private ySfLv5(Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/uM6pM2;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/uM6pM2;-><init>()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v1

    invoke-virtual {v1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->finish()V

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public addFrontLinerSuccessful()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeMa"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->ySfLv5(Ljava/lang/String;)V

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

.method public editFrontlinerssuccessful()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeMS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->ySfLv5(Ljava/lang/String;)V

    return-void
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0021

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    sparse-switch p1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->f6i562()V

    goto/16 :goto_1

    :sswitch_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const v0, 0x7f070206

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiPhoto:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->hIR1H9()V

    goto :goto_1

    :sswitch_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    if-eqz p1, :cond_1

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->editFrontLinerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiName:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgKey:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->etPhone:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiEmail:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->frontLiner:LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getFrontlinerProfileId()I

    move-result v5

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v5, "DDeMu"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {v0 .. v5}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vG7v61;->editFrontLiner(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1()Z

    move-result p1

    if-nez p1, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->umKrf5()V

    goto :goto_1

    :sswitch_3
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->finish()V

    :cond_2
    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f09007e -> :sswitch_3
        0x7f09009d -> :sswitch_2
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->lNRRb5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->checkPermission()V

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

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;Z)V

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

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->picturerUpLoad(Ljava/lang/String;)V

    return-void

    :cond_2
    const p1, 0x7f1102dd

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;)V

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

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->sF5qg6(Ljava/lang/String;)V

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgKey:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->imgUrl:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiPhoto:Landroid/widget/ImageView;

    const v1, 0x7f070206

    invoke-static {p0, p1, v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    return-void
.end method
