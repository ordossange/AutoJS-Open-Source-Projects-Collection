.class public LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5$cZPjc4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5$cZPjc4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;"
    }
.end annotation


# instance fields
.field private barangayFlag:Z

.field private birFlag:Z

.field private businessFlag:Z

.field private canlendar:I

.field private changInfoMapAll:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private endDate:Ljava/util/Calendar;

.field private getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

.field private id:Ljava/lang/String;

.field private imgUrl1:Ljava/lang/String;

.field private imgUrl2:Ljava/lang/String;

.field private imgUrl3:Ljava/lang/String;

.field private map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mapAll:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private phoneKey1:Ljava/lang/String;

.field private phoneKey2:Ljava/lang/String;

.field private phoneKey3:Ljava/lang/String;

.field private picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

.field private pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

.field private selectPhotoFlag:I

.field private selectedDate:Ljava/util/Calendar;

.field private startDate:Ljava/util/Calendar;

.field private updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;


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

    return-void
.end method

.method private aZxk90()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const v1, 0x7f070207

    const/4 v2, 0x0

    const/16 v3, 0x8

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBarangayPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBarangayPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBusinessPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBusinessPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddDtiPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadDtiPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivDtiPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_3
    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;Ljava/util/Date;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->setDate(Ljava/util/Date;)V

    return-void
.end method

.method private bjtds4()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectedDate:Ljava/util/Calendar;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->startDate:Ljava/util/Calendar;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->endDate:Ljava/util/Calendar;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->startDate:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectedDate:Ljava/util/Calendar;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/util/Calendar;->set(III)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->endDate:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectedDate:Ljava/util/Calendar;

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/lit8 v1, v1, 0xa

    const/16 v2, 0xb

    const/16 v3, 0x1f

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Calendar;->set(III)V

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-direct {v0, p0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;-><init>(Landroid/content/Context;LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;)V

    const-string v1, "DDeev"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setCancelText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    const-string v1, "DDeeM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setSubmitText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v2

    const-string v7, "DDeek"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "DDeeg"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v3, "DDeed"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDeea"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDeeS"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDeeu"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {v2 .. v8}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setLabel(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectedDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setDate(Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->startDate:Ljava/util/Calendar;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->endDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->y49f28(Ljava/util/Calendar;Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->build()LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    return-void
.end method

.method private dQTWn4()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->showView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->hideView(Landroid/view/View;)V

    :cond_2
    :goto_1
    return-void
.end method

.method private eRRij8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->oymXc7()V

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

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    const-string v2, "DDemz"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->show(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private getState()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeew"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    :goto_1
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDee1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    goto :goto_2

    :cond_2
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDeeR"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeeW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeeU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    goto :goto_3

    :cond_3
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    :goto_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->storeNum:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeef"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeeG"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeeZ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeez"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeeh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey1:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeep"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey2:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeey"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey3:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeel"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeeq"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeeV"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->ruSdj1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->dQTWn4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->lzSa13()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->aZxk90()V

    return-void
.end method

.method private hideView(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mContext:Landroid/content/Context;

    const v1, 0x7f01001f

    invoke-static {v0, v1}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    check-cast v0, Landroid/view/animation/AnimationSet;

    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getIntent()Landroid/content/Intent;

    move-result-object v1

    const-string v2, "DDeec"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->id:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getIntent()Landroid/content/Intent;

    move-result-object v1

    const-string v2, "DDeeO"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mapAll:Ljava/util/Map;

    const-string v1, "DDeeo"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    const-string v1, "DDeei"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->changInfoMapAll:Ljava/util/Map;

    const-string v1, "DDeeC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    return-void
.end method

.method private initProgress()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const-string v1, "DDee3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgressText(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const/16 v1, 0x3c

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgress(I)V

    return-void
.end method

.method private lzSa13()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPermit:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit1:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit1:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->showView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPermit:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit1:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->hideView(Landroid/view/View;)V

    :cond_2
    :goto_1
    return-void
.end method

.method private mIx765()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->dQTWn4()V

    return-void
.end method

.method private next()V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->storeNum:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iget-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    if-nez v4, :cond_1

    iget-boolean v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    if-nez v5, :cond_1

    iget-boolean v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    if-nez v5, :cond_1

    const-string v0, "DDeeQ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    if-eqz v4, :cond_3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v0, "DDeeF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_3

    const-string v0, "DDeeP"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_3
    iget-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    const-string v5, "DDeeB"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDeej"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v4, :cond_5

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_4
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_5
    iget-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    if-eqz v4, :cond_a

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_6

    const-string v0, "DDeeb"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_6
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_7

    const-string v0, "DDeeN"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_7
    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_8

    const-string v0, "DDems"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_8
    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_9
    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_a
    new-instance v4, Landroid/content/Intent;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mContext:Landroid/content/Context;

    const-class v6, LvUK9P3/vj/teUXU7/ui/xL32i4/gYb1M8;

    invoke-direct {v4, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    const-string v6, "DDemn"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDemD"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v5, :cond_b

    const-string v8, "DDem7"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey1:Ljava/lang/String;

    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    invoke-interface {v5, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    const-string v8, "DDem8"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey2:Ljava/lang/String;

    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    invoke-interface {v5, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    const-string v8, "DDeme"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v5, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    const-string v8, "DDemm"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v5, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    const-string v8, "DDemI"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey3:Ljava/lang/String;

    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->map:Ljava/util/Map;

    check-cast v5, Ljava/io/Serializable;

    const-string v8, "DDem0"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mapAll:Ljava/util/Map;

    if-eqz v5, :cond_d

    const-string v8, "DDemL"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v5, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    if-eqz v5, :cond_c

    const-string v9, "DDemt"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v10, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey1:Ljava/lang/String;

    invoke-interface {v5, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v5, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDemx"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDem2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDemT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey2:Ljava/lang/String;

    invoke-interface {v5, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v5, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDemY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey3:Ljava/lang/String;

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mapAll:Ljava/util/Map;

    invoke-interface {v0, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    const-string v0, "DDemE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->id:Ljava/lang/String;

    invoke-virtual {v4, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mapAll:Ljava/util/Map;

    check-cast v0, Ljava/io/Serializable;

    const-string v1, "DDemA"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    :cond_d
    const-string v0, "DDem6"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    invoke-virtual {v4, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private oymXc7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v2, 0x8

    if-ne v0, v2, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->showView(Landroid/view/View;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-ne v0, v2, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->showView(Landroid/view/View;)V

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->hideView(Landroid/view/View;)V

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->hideView(Landroid/view/View;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private qKuwx7()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->lzSa13()V

    return-void
.end method

.method private ruSdj1()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->showView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->hideView(Landroid/view/View;)V

    :cond_2
    :goto_1
    return-void
.end method

.method private saveState()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDem5"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDem9"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDemr"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDemX"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDemH"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey1:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDemK"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDemJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDem4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDemw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey3:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDem1"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDemR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDemW"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->storeNum:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDemU"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDemf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDemG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private setDate(Ljava/util/Date;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->canlendar:I

    const/4 v1, 0x1

    const-string v2, "DDemZ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-static {p1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->getTime(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-static {p1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->getTime(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    return-void
.end method

.method private showView(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mContext:Landroid/content/Context;

    const v1, 0x7f01002b

    invoke-static {v0, v1}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    check-cast v0, Landroid/view/animation/AnimationSet;

    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method private uPpBQ1()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;->setGetTaxListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5$cZPjc4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->setPicturerUpLoadListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->next:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llBarangayPermit:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$aYqmP0;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$aYqmP0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llBusinessPermit:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tVOGm2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tVOGm2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llSelectBir:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$iOUY06;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$iOUY06;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$s2qMy0;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$s2qMy0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivTax:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$nYjq09;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$nYjq09;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivCalendarBusiness:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivCalendarBarangay:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddDtiPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tYqgC5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadDtiPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$pIt3w2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$pIt3w2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBusinessPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$ju9SJ6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$ju9SJ6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBusinessPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tJrIS4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tJrIS4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBarangayPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$vuFSu9;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$vuFSu9;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBarangayPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tqA3z4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1$$tqA3z4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private v8GIl3()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;->getBusinessData()LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitValidityDate()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->barangayFlag:Z

    :cond_2
    :goto_1
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitValidityDate()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_3

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_3
    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->businessFlag:Z

    :cond_4
    :goto_2
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBirtinNumber()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBirtaxType()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->storeNum:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBirtinNumber()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBirtaxType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_5
    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->birFlag:Z

    :cond_6
    :goto_3
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitURL()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitURL()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey1:Ljava/lang/String;

    :cond_7
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitURL()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_8

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitURL()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey2:Ljava/lang/String;

    :cond_8
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getDtipermitURL()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_9

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getDtipermitURL()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey3:Ljava/lang/String;

    :cond_9
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_a

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBarangayPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    :cond_a
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_b

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getBusinessPermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    :cond_b
    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getDtipermitURLFormat()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$yZeHf6;->getDtipermitURLFormat()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    :cond_c
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->ruSdj1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->dQTWn4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->lzSa13()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->aZxk90()V

    goto :goto_4

    :cond_d
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getState()V

    :goto_4
    return-void
.end method


# virtual methods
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
    const v0, 0x7f0c0038

    return v0
.end method

.method public getTaxSuccrss(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    const-string p1, "DDemh"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;-><init>()V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setArguments(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const-string v1, "DDemp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$initlistener$0$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->next()V

    return-void
.end method

.method synthetic lambda$initlistener$1$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->qKuwx7()V

    return-void
.end method

.method synthetic lambda$initlistener$10$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$11$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$12$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$13$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$2$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mIx765()V

    return-void
.end method

.method synthetic lambda$initlistener$3$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->eRRij8()V

    return-void
.end method

.method synthetic lambda$initlistener$4$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->finish()V

    return-void
.end method

.method synthetic lambda$initlistener$5$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;->getTax()V

    return-void
.end method

.method synthetic lambda$initlistener$6$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->canlendar:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

    return-void
.end method

.method synthetic lambda$initlistener$7$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->canlendar:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

    return-void
.end method

.method synthetic lambda$initlistener$8$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x3

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$9$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x3

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->initProgress()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->v8GIl3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->bjtds4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->uPpBQ1()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->saveState()V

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

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;Z)V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->f6i562()V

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

    if-eq v0, v1, :cond_2

    const/16 v1, 0x2731

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getTag()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDemy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->ndIJB2(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->picturerUpLoad(Ljava/lang/String;)V

    return-void

    :cond_3
    const p1, 0x7f1102dd

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    :cond_5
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

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public picturerUpLoadSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->selectPhotoFlag:I

    const/4 v1, 0x3

    const v2, 0x7f070207

    const/4 v3, 0x0

    const/16 v4, 0x8

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey3:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddDtiPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadDtiPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v3}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl3:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivDtiPic:Landroid/widget/ImageView;

    invoke-static {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey2:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBusinessPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBusinessPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v3}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl2:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPic:Landroid/widget/ImageView;

    invoke-static {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    goto :goto_1

    :cond_2
    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->phoneKey1:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBarangayPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBarangayPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v3}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->imgUrl1:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sdnyl1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPic:Landroid/widget/ImageView;

    invoke-static {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_3
    :goto_1
    return-void
.end method
