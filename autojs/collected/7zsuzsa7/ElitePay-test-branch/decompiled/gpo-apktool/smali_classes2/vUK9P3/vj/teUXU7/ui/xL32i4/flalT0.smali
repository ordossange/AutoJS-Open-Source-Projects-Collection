.class public LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# static fields
.field private static final TAB_NUM:I = 0x4


# instance fields
.field private accountNum:Ljava/lang/String;

.field private back:Landroid/widget/ImageView;

.field private btnNext:Landroid/widget/TextView;

.field private customId:Ljava/lang/String;

.field private customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private ivCustomPhoto:Landroid/widget/ImageView;

.field public keyFrom:Ljava/lang/String;

.field private mAmount:Ljava/lang/String;

.field private mFragmentList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;",
            ">;"
        }
    .end annotation
.end field

.field private mPageTitleList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mPhone:Ljava/lang/String;

.field private mPhoto:Ljava/lang/String;

.field private mStrs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mTab:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

.field private mTitlesArrays:[Ljava/lang/String;

.field private mVp:Landroidx/viewpager/widget/ViewPager;

.field private phone:Landroid/widget/TextView;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field protected regularFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;

.field private rlKeyboardListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7;

.field private title:Landroid/widget/TextView;

.field private tv_call:Landroid/widget/TextView;

.field private tv_fee_fineprint:Landroid/widget/TextView;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;-><init>()V

    const/4 v0, 0x4

    new-array v1, v0, [Ljava/lang/String;

    const/4 v2, 0x0

    const-string v3, "DDeYN"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v4, 0x1

    const-string v5, "DDeEs"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v1, v4

    const/4 v6, 0x2

    const-string v7, "DDeEn"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    aput-object v7, v1, v6

    const/4 v8, 0x3

    const-string v9, "DDeED"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    aput-object v9, v1, v8

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mStrs:Ljava/util/List;

    new-array v0, v0, [Ljava/lang/String;

    aput-object v3, v0, v2

    aput-object v5, v0, v4

    aput-object v7, v0, v6

    aput-object v9, v0, v8

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mTitlesArrays:[Ljava/lang/String;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->btnNext:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->tv_fee_fineprint:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mAmount:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$202(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mAmount:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->gotoNext()V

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
    const v0, 0x7f0901ed

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->ivCustomPhoto:Landroid/widget/ImageView;

    const v0, 0x7f0905c4

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->tv_fee_fineprint:Landroid/widget/TextView;

    const v0, 0x7f09007e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->back:Landroid/widget/ImageView;

    const v0, 0x7f090450

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->rlKeyboardListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7;

    const v0, 0x7f09009d

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->btnNext:Landroid/widget/TextView;

    const v0, 0x7f09052f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->title:Landroid/widget/TextView;

    const v0, 0x7f0904f6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mTab:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    const v0, 0x7f090680

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mVp:Landroidx/viewpager/widget/ViewPager;

    const v0, 0x7f0903bf

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->phone:Landroid/widget/TextView;

    const v0, 0x7f090599

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->tv_call:Landroid/widget/TextView;

    const-string v1, "DDeEE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/sJjEG5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mFragmentList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/sJjEG5;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mVp:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    const-string v0, "DDeEA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const v1, 0x7f070206

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->title:Landroid/widget/TextView;

    const v2, 0x7f110066

    invoke-virtual {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "DDeE6"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->type:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPhone:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->phone:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPhoto:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPhoto:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->ivCustomPhoto:Landroid/widget/ImageView;

    invoke-static {p0, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_2
    return-void

    :cond_3
    const-string v0, "DDeE5"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->title:Landroid/widget/TextView;

    const v2, 0x7f1101d6

    invoke-virtual {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "DDeE9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->type:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    if-eqz v0, :cond_4

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->phone:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerImg()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->ivCustomPhoto:Landroid/widget/ImageView;

    invoke-static {p0, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_4
    return-void

    :cond_5
    const-string v0, "DDeEr"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->title:Landroid/widget/TextView;

    const v1, 0x7f110181

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "DDeEX"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->type:Ljava/lang/String;

    :cond_6
    return-void
.end method

.method private gotoNext()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeE7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "DDeE8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeEe"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v3, LvUK9P3/vj/teUXU7/ui/xL32i4/atSEX9;

    invoke-direct {v0, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mAmount:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPhone:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPhoto:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customId:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeEm"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->accountNum:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeEI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_1
    const-string v0, "DDeE0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Landroid/content/Intent;

    const-class v3, LvUK9P3/vj/teUXU7/ui/xL32i4/atSEX9;

    invoke-direct {v0, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mAmount:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerImg()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerId()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_2
    const-string v0, "DDeEL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    const-string v0, "DDeEt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeEx"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->accountNum:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeE2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    :cond_1
    const-string v0, "DDeET"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeEY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->customers:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    :cond_2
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->rlKeyboardListener:LvUK9P3/vj/teUXU7/daLbx7/atYZf7;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/atYZf7;->setOnKeyboardStateChangedListener(LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->btnNext:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private rbUkN9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mFragmentList:Ljava/util/List;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->regularFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mFragmentList:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPageTitleList:Ljava/util/List;

    const/4 v0, 0x0

    :goto_1
    const/4 v1, 0x4

    if-ge v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mPageTitleList:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->mStrs:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method private tJpHL4()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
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
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDeEH"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->keyFrom:Ljava/lang/String;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c004b

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->setContentView(I)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->rbUkN9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->tJpHL4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->lNRRb5()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
