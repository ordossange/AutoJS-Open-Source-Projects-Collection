.class public LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# instance fields
.field private mFragmentList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;",
            ">;"
        }
    .end annotation
.end field

.field private mVp:Landroidx/viewpager/widget/ViewPager;

.field protected regularFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c017f

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->setContentView(I)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->mFragmentList:Ljava/util/List;

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->regularFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->mFragmentList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const p1, 0x7f090680

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->mVp:Landroidx/viewpager/widget/ViewPager;

    const p1, 0x7f090301

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    new-instance p1, LvUK9P3/vj/teUXU7/nrbxh9/sJjEG5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->mFragmentList:Ljava/util/List;

    invoke-direct {p1, v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/sJjEG5;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->mVp:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    const p1, 0x7f09009d

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    const v0, 0x7f090450

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9$1;

    invoke-direct {v1, p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/pBkyF9;Landroid/widget/TextView;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->setOnKeyboardStateChangedListener(LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;)V

    return-void
.end method
