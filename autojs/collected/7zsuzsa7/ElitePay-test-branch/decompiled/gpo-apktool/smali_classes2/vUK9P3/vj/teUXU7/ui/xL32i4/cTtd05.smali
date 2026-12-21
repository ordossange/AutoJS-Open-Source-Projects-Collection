.class public LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# static fields
.field public static homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;


# instance fields
.field private fragmentManager:Landroidx/fragment/app/FragmentManager;

.field private fragments:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;",
            ">;"
        }
    .end annotation
.end field

.field public homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

.field public isMoreItemSelected:Z

.field private iv_kita:Landroid/widget/ImageView;

.field private mainViewPagerAdapter:LvUK9P3/vj/teUXU7/nrbxh9/pfRxb9;

.field private moreFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

.field private msgType:Landroid/view/View;

.field private tabIv1:Landroid/widget/ImageView;

.field private tabIv2:Landroid/widget/ImageView;

.field public tabLayout:Lcom/google/android/material/tabs/TabLayout;

.field private tabTv1:Landroid/widget/TextView;

.field private tabTv2:Landroid/widget/TextView;

.field private transaction:Landroidx/fragment/app/FragmentTransaction;

.field private tv_kita:Landroid/widget/TextView;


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragments:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->wKp325(I)V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabTv1:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabIv1:Landroid/widget/ImageView;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabTv2:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabIv2:Landroid/widget/ImageView;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tv_kita:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->iv_kita:Landroid/widget/ImageView;

    return-object p0
.end method

.method private gNJYS4(Lcom/google/android/material/tabs/TabLayout;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->moreFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->TAG:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->more:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)V

    invoke-virtual {v0, v1}, Lcom/google/android/material/tabs/TabLayout;->addOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;)V

    return-void
.end method

.method private ql56Q8()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;-><init>(Lcom/google/android/material/tabs/TabLayout;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->moreFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;-><init>()V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;-><init>()V

    new-instance v2, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;

    invoke-direct {v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragments:Ljava/util/List;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragments:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragments:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/pfRxb9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragments:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/pfRxb9;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mainViewPagerAdapter:LvUK9P3/vj/teUXU7/nrbxh9/pfRxb9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->vp:LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mainViewPagerAdapter:LvUK9P3/vj/teUXU7/nrbxh9/pfRxb9;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->vp:LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;->setOffscreenPageLimit(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->vp:LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;

    invoke-virtual {v0, v1}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v0}, Lcom/google/android/material/tabs/TabLayout;->removeAllTabs()V

    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragments:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-ge v1, v2, :cond_2

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v2}, Lcom/google/android/material/tabs/TabLayout;->newTab()Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object v2

    sget-object v4, LvUK9P3/vj/teUXU7/qkEr22/r5sZ24$jotxk3;->PAGE_TAB_VIEWS:[I

    aget v4, v4, v1

    invoke-virtual {v2, v4}, Lcom/google/android/material/tabs/TabLayout$Tab;->setCustomView(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    move v3, v0

    :goto_2
    invoke-virtual {v4, v2, v1, v3}, Lcom/google/android/material/tabs/TabLayout;->addTab(Lcom/google/android/material/tabs/TabLayout$Tab;IZ)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v1, v0}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v1, v3}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    const/4 v3, 0x2

    invoke-virtual {v2, v3}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object v2

    invoke-virtual {v0}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v3

    const v4, 0x7f0905cd

    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabTv1:Landroid/widget/TextView;

    invoke-virtual {v0}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v0

    const v3, 0x7f090207

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabIv1:Landroid/widget/ImageView;

    invoke-virtual {v1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v0

    const v3, 0x7f0905ce

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabTv2:Landroid/widget/TextView;

    invoke-virtual {v1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f090208

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabIv2:Landroid/widget/ImageView;

    invoke-virtual {v2}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0905dc

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tv_kita:Landroid/widget/TextView;

    invoke-virtual {v2}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f09020a

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->iv_kita:Landroid/widget/ImageView;

    invoke-virtual {v2}, Lcom/google/android/material/tabs/TabLayout$Tab;->getCustomView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f090354

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->msgType:Landroid/view/View;

    return-void
.end method

.method private showFragment(LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->fragmentManager:Landroidx/fragment/app/FragmentManager;

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->beginTransaction()Landroidx/fragment/app/FragmentTransaction;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->transaction:Landroidx/fragment/app/FragmentTransaction;

    const v1, 0x7f090179

    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/FragmentTransaction;->replace(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->transaction:Landroidx/fragment/app/FragmentTransaction;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/FragmentTransaction;->addToBackStack(Ljava/lang/String;)Landroidx/fragment/app/FragmentTransaction;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->transaction:Landroidx/fragment/app/FragmentTransaction;

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentTransaction;->commit()I

    return-void
.end method

.method private uuJFH6()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->ivMore:Landroid/widget/ImageView;

    const v1, 0x7f0701b5

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tvMore:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f05003a

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabTv1:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f05008b

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabIv1:Landroid/widget/ImageView;

    const v1, 0x7f070193

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabTv2:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabIv2:Landroid/widget/ImageView;

    const v1, 0x7f0701ff

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tv_kita:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->iv_kita:Landroid/widget/ImageView;

    const v1, 0x7f070199

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method private wKp325(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->onDestroyView()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->onAttach(Landroid/app/Activity;)V

    :goto_1
    return-void
.end method


# virtual methods
.method protected disableTitleBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    return v0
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
    const v0, 0x7f0c0072

    return v0
.end method

.method public homeLogout()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->logoutLogCarouselTimespent()V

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

    invoke-static {}, LvUK9P3/vj/teUXU7/goLTf9/ounnG8;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->exitApp()V

    return-void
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

    const v0, 0x7f090352

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->gNJYS4(Lcom/google/android/material/tabs/TabLayout;)V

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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->bZWZm8(Landroid/app/Activity;ZZ)V

    invoke-static {v0, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->lNRRb5()V

    sput-object p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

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
    .locals 5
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

    const/16 v1, 0x2715

    if-eq v0, v1, :cond_4

    const/16 v1, 0x2720

    const/16 v2, 0x8

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v0, v1, :cond_2

    const/16 v1, 0x2730

    if-eq v0, v1, :cond_1

    const/4 p1, 0x3

    packed-switch v0, :pswitch_data_0

    packed-switch v0, :pswitch_data_1

    goto/16 :goto_1

    :pswitch_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->wKp325(I)V

    iput-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    invoke-static {v4, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->frContainer:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v3}, Landroid/widget/FrameLayout;->setVisibility(I)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/dhsKo6;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/dhsKo6;-><init>()V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->showFragment(LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;)V

    goto/16 :goto_1

    :pswitch_1
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->wKp325(I)V

    iput-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    invoke-static {v3, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->frContainer:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v3}, Landroid/widget/FrameLayout;->setVisibility(I)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w8KHc7;-><init>()V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->showFragment(LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;)V

    goto/16 :goto_1

    :pswitch_2
    invoke-static {v4, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->frContainer:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v2}, Landroid/widget/FrameLayout;->setVisibility(I)V

    goto/16 :goto_1

    :pswitch_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->gNJYS4(Lcom/google/android/material/tabs/TabLayout;)V

    goto/16 :goto_1

    :pswitch_4
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->wKp325(I)V

    iput-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    invoke-static {v4, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->frContainer:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v3}, Landroid/widget/FrameLayout;->setVisibility(I)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/ssg7U4;-><init>()V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->showFragment(LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;)V

    goto :goto_1

    :cond_1
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/yUi0X5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/yUi0X5;->getType()I

    move-result p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDevO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "DDevo"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;-><init>()V

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v2, v1, p1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->setArguments(Landroid/os/Bundle;)V

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;

    invoke-direct {v1, p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;)V

    const-wide/16 v2, 0x64

    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :cond_2
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/o0DZ45;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/o0DZ45;->getFlag()I

    move-result v0

    if-nez v0, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->msgType:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/o0DZ45;->getFlag()I

    move-result p1

    if-ne p1, v4, :cond_5

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->msgType:Landroid/view/View;

    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->moreFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->dismiss()V

    :cond_5
    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2710
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x2718
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/goLTf9/ounnG8;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->exitApp()V

    :cond_1
    invoke-super {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onNewIntent(Landroid/content/Intent;)V

    const-string v0, "DDevi"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, -0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->vp:LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0}, LvUK9P3/vj/teUXU7/daLbx7/zJSEl0;->setCurrentItem(IZ)V

    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method protected onResume()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tbMainPages:Lcom/google/android/material/tabs/TabLayout;

    invoke-virtual {v0}, Lcom/google/android/material/tabs/TabLayout;->getSelectedTabPosition()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->onStart()V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->onResume()V

    :cond_2
    :goto_1
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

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
