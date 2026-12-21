.class public LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;
.super Landroidx/appcompat/app/AppCompatActivity;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;
    }
.end annotation


# instance fields
.field private mDecorView:Landroid/view/View;

.field private mFragments:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private mFragments2:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

.field private mTitles:[Ljava/lang/String;

.field private mTitles_2:[Ljava/lang/String;

.field private mTitles_3:[Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mFragments:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mFragments2:Ljava/util/ArrayList;

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/String;

    const/4 v2, 0x0

    const-string v3, "DDeTa"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v4, 0x1

    const-string v5, "DDeTS"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v1, v4

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles:[Ljava/lang/String;

    const/4 v1, 0x3

    new-array v6, v1, [Ljava/lang/String;

    aput-object v3, v6, v2

    aput-object v5, v6, v4

    const-string v7, "DDeTu"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    aput-object v7, v6, v0

    iput-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_2:[Ljava/lang/String;

    const/4 v6, 0x4

    new-array v6, v6, [Ljava/lang/String;

    aput-object v3, v6, v2

    aput-object v5, v6, v4

    aput-object v7, v6, v0

    const-string v0, "DDeTc"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v6, v1

    iput-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_3:[Ljava/lang/String;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)LvUK9P3/tRH2F4/cqs4C8/lzTRU6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)Ljava/util/ArrayList;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mFragments:Ljava/util/ArrayList;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_3:[Ljava/lang/String;

    return-object p0
.end method

.method private iLKWp9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mDecorView:Landroid/view/View;

    const v1, 0x7f090681

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/x2cPT2;->find(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v2

    invoke-direct {v1, p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;Landroidx/fragment/app/FragmentManager;)V

    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_3:[Ljava/lang/String;

    invoke-virtual {v1, v2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setTabData([Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    new-instance v2, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$1;

    invoke-direct {v2, p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;Landroidx/viewpager/widget/ViewPager;)V

    invoke-virtual {v1, v2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setOnTabSelectListener(LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;)V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)V

    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 7

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c009d

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->setContentView(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_3:[Ljava/lang/String;

    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, v0, :cond_1

    aget-object v3, p1, v2

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mFragments:Ljava/util/ArrayList;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "DDeTO"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uIvJB6;->getInstance(Ljava/lang/String;)LvUK9P3/vj/teUXU7/ui/xMHqp8/uIvJB6;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_2:[Ljava/lang/String;

    array-length v0, p1

    :goto_2
    if-ge v1, v0, :cond_2

    aget-object v2, p1, v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mFragments2:Ljava/util/ArrayList;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "DDeTo"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uIvJB6;->getInstance(Ljava/lang/String;)LvUK9P3/vj/teUXU7/ui/xMHqp8/uIvJB6;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mDecorView:Landroid/view/View;

    const v0, 0x7f090534

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/x2cPT2;->find(Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mDecorView:Landroid/view/View;

    const v1, 0x7f090535

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/x2cPT2;->find(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mDecorView:Landroid/view/View;

    const v2, 0x7f090536

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/x2cPT2;->find(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mDecorView:Landroid/view/View;

    const v2, 0x7f090537

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/x2cPT2;->find(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mDecorView:Landroid/view/View;

    const v3, 0x7f090538

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/x2cPT2;->find(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles:[Ljava/lang/String;

    invoke-virtual {p1, v3}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setTabData([Ljava/lang/String;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_2:[Ljava/lang/String;

    invoke-virtual {v0, v3}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setTabData([Ljava/lang/String;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->iLKWp9()V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_2:[Ljava/lang/String;

    const v4, 0x7f090172

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mFragments2:Ljava/util/ArrayList;

    invoke-virtual {v1, v3, p0, v4, v5}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setTabData([Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;ILjava/util/ArrayList;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTitles_3:[Ljava/lang/String;

    invoke-virtual {v2, v3}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setTabData([Ljava/lang/String;)V

    const/4 v2, 0x2

    invoke-virtual {p1, v2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->showDot(I)V

    invoke-virtual {v0, v2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->showDot(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->showDot(I)V

    invoke-virtual {v1, v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->showDot(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-virtual {p1, v2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->showDot(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->mTabLayout_3:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-virtual {p1, v2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->getMsgView(I)LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    move-result-object p1

    if-eqz p1, :cond_3

    const-string v0, "DDeTi"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBackgroundColor(I)V

    :cond_3
    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
