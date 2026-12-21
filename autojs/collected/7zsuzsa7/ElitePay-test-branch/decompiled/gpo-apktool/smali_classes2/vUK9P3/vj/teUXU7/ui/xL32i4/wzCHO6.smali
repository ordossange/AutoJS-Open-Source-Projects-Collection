.class public LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5$cZPjc4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1$xaAWO6;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5$cZPjc4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1$xaAWO6;"
    }
.end annotation


# instance fields
.field private barangayFlag:Z

.field private birFlag:Z

.field private businessFlag:Z

.field private canlendar:I

.field private compressedImg:Ljava/lang/String;

.field private endDate:Ljava/util/Calendar;

.field private forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

.field private forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

.field private getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

.field private id:Ljava/lang/String;

.field private imgUrl1:Ljava/lang/String;

.field private imgUrl2:Ljava/lang/String;

.field private imgUrl3:Ljava/lang/String;

.field private imgUrl4:Ljava/lang/String;

.field private isPermitRenewalOnly:Z

.field isPermitUpdated:Z

.field private isTaxTypeVAT:Z

.field lastFlag:I

.field private map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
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

.field private mapRenew:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private oldPhoneKey1:Ljava/lang/String;

.field private oldPhoneKey2:Ljava/lang/String;

.field private oldPhoneKey3:Ljava/lang/String;

.field private oldPhoneKey4:Ljava/lang/String;

.field private oldTime1:Ljava/lang/String;

.field private oldTime2:Ljava/lang/String;

.field private oldTime3:Ljava/lang/String;

.field private oldTime4:Ljava/lang/String;

.field private phoneKey1:Ljava/lang/String;

.field private phoneKey2:Ljava/lang/String;

.field private phoneKey3:Ljava/lang/String;

.field private phoneKey4:Ljava/lang/String;

.field private picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

.field private pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

.field private selectPhotoFlag:I

.field private selectedDate:Ljava/util/Calendar;

.field private startDate:Ljava/util/Calendar;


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

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    return-void
.end method

.method private a06Td3(IIZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivNo:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivChooseTag:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    iput-boolean p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const v1, 0x7f070207

    const/4 v2, 0x0

    const/16 v3, 0x8

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBarangayPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBarangayPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBusinessPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBusinessPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddDtiPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadDtiPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivDtiPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBirPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBirPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBirPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_4
    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;Ljava/util/Date;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->setDate(Ljava/util/Date;)V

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectedDate:Ljava/util/Calendar;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->startDate:Ljava/util/Calendar;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->endDate:Ljava/util/Calendar;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->startDate:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectedDate:Ljava/util/Calendar;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/util/Calendar;->set(III)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->endDate:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectedDate:Ljava/util/Calendar;

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/lit8 v1, v1, 0xa

    const/16 v2, 0xb

    const/16 v3, 0x1f

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Calendar;->set(III)V

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-direct {v0, p0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;-><init>(Landroid/content/Context;LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;)V

    const-string v1, "DDeJF"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setCancelText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    const-string v1, "DDeJP"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setSubmitText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v2

    const-string v7, "DDeJB"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "DDeJj"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v3, "DDeJb"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDeJN"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDe4s"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDe4n"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {v2 .. v8}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setLabel(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectedDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setDate(Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050031

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setTextColorCenter(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f05008b

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setTextColorOut(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->startDate:Ljava/util/Calendar;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->endDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->y49f28(Ljava/util/Calendar;Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->build()LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    return-void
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

.method private dQTWn4()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->showView(Landroid/view/View;)V

    const/4 v0, 0x2

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->hideView(Landroid/view/View;)V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oymXc7()V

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

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    const-string v2, "DDewL"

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

    const-string v1, "DDeJV"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    :goto_1
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJv"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    goto :goto_2

    :cond_2
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    :goto_2
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    goto :goto_3

    :cond_3
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    :goto_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeJk"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeJg"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeJd"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeJa"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDeJS"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJu"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJc"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJo"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJi"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJ3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeJQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->ruSdj1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->dQTWn4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lzSa13()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->aZxk90()V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mContext:Landroid/content/Context;

    const v1, 0x7f01001f

    invoke-static {v0, v1}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    check-cast v0, Landroid/view/animation/AnimationSet;

    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method private huEEC7(LvUK9P3/vj/teUXU7/uGmoy8/was9A4;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_b

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getBusinessRequirements()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_a

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v5

    const/4 v6, 0x1

    const/4 v7, -0x1

    sparse-switch v5, :sswitch_data_0

    goto :goto_2

    :sswitch_0
    const-string v5, "DDew7"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    const/4 v7, 0x3

    goto :goto_2

    :sswitch_1
    const-string v5, "DDew8"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    :cond_2
    const/4 v7, 0x2

    goto :goto_2

    :sswitch_2
    const-string v5, "DDewe"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_2

    :cond_3
    move v7, v6

    goto :goto_2

    :sswitch_3
    const-string v5, "DDewm"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_2

    :cond_4
    move v7, v1

    :goto_2
    packed-switch v7, :pswitch_data_0

    goto/16 :goto_3

    :pswitch_0
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_5

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    goto/16 :goto_3

    :cond_5
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    goto/16 :goto_3

    :pswitch_1
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_7

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->etTax:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getTaxType()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getTaxType()Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDewI"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/16 v4, 0x8

    if-eqz v3, :cond_6

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

    invoke-direct {p0, v4, v1, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->a06Td3(IIZ)V

    goto/16 :goto_3

    :cond_6
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

    invoke-direct {p0, v1, v4, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->a06Td3(IIZ)V

    goto/16 :goto_3

    :cond_7
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    goto/16 :goto_3

    :pswitch_2
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_8

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_8

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime1:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey1:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    goto :goto_3

    :cond_8
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    goto :goto_3

    :pswitch_3
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_9

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDew0"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eq v4, v5, :cond_9

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    :cond_9
    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_1

    :cond_a
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->ruSdj1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->dQTWn4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lzSa13()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->aZxk90()V

    goto :goto_4

    :cond_b
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getState()V

    :goto_4
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x51226134 -> :sswitch_3
        -0x2e57786 -> :sswitch_2
        0x2488136f -> :sswitch_1
        0x36152c1b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private initIntent()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe4D"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->id:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe47"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->map:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mapRenew:Ljava/util/Map;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe48"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe4e"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mapAll:Ljava/util/Map;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe4m"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;->getForReviewDetails()V

    :cond_1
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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const-string v1, "DDe4I"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgressText(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const/16 v1, 0x32

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgress(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const-string v1, "DDe40"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgressText(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const/16 v1, 0x50

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgress(I)V

    :goto_1
    return-void
.end method

.method private kvYwL9()V
    .locals 21

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    iget-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    const/4 v2, 0x0

    if-nez v1, :cond_1

    iget-boolean v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    if-nez v3, :cond_1

    iget-boolean v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    if-nez v3, :cond_1

    const-string v1, "DDewt"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_1
    iget v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    const-string v4, "DDewx"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDew2"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDewT"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDewY"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x1

    const-string v9, "DDewE"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eq v3, v8, :cond_3e

    const/4 v10, 0x2

    const-string v11, "DDewA"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "DDew6"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDew5"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const-string v14, "DDew9"

    invoke-static/range {v14 .. v14}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    if-eq v3, v10, :cond_38

    const-string v15, "DDewr"

    invoke-static/range {v15 .. v15}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const-string v8, "DDewX"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v2, "DDewH"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v10, "DDewK"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v16, v15

    const-string v15, "DDewJ"

    invoke-static/range {v15 .. v15}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v17, v8

    const-string v8, "DDew4"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    move-object/from16 v18, v2

    const-string v2, "DDeww"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v19, v10

    const-string v10, "DDew1"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v20, v15

    const/4 v15, 0x3

    if-eq v3, v15, :cond_20

    if-eqz v1, :cond_6

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0, v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_2
    const/4 v1, 0x0

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_3
    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey1:Ljava/lang/String;

    if-eqz v3, :cond_4

    iget-object v6, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    invoke-virtual {v3, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_4
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime1:Ljava/lang/String;

    if-eqz v1, :cond_6

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {v0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_5
    const/4 v1, 0x0

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_6
    const/4 v1, 0x0

    :cond_7
    iget-boolean v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    if-eqz v3, :cond_e

    if-nez v3, :cond_8

    invoke-direct/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mIx765()V

    const-string v2, "DDewR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_8
    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {v0, v14}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_9
    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-virtual {v0, v13}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_a
    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz v3, :cond_b

    iget-object v4, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-virtual {v0, v12}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_b
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz v1, :cond_d

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-virtual {v0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_c
    const/4 v1, 0x0

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_d
    const/4 v1, 0x0

    :cond_e
    iget-boolean v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    if-eqz v3, :cond_1f

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-virtual {v0, v10}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_f
    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_10
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-virtual {v0, v14}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_11
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_12

    invoke-virtual {v0, v8}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_12
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_13

    move-object/from16 v3, v20

    invoke-virtual {v0, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_13
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_14

    invoke-virtual {v0, v13}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_14
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    if-eqz v2, :cond_15

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_15

    move-object/from16 v4, v19

    invoke-virtual {v0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_15
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    if-eqz v1, :cond_17

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_16

    move-object/from16 v1, v18

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_16
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_17
    const/4 v1, 0x0

    :cond_18
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    if-eqz v2, :cond_19

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_19

    move-object/from16 v5, v17

    invoke-virtual {v0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_19
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz v1, :cond_1b

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1a

    move-object/from16 v6, v16

    invoke-virtual {v0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_1a
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_1b
    const/4 v1, 0x0

    :cond_1c
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz v2, :cond_1d

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-virtual {v0, v12}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_1d
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz v1, :cond_1f

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-virtual {v0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_1e
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1f

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_1f
    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_20
    move-object/from16 v6, v16

    move-object/from16 v5, v17

    move-object/from16 v1, v18

    move-object/from16 v4, v19

    move-object/from16 v3, v20

    iget-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    if-eqz v7, :cond_31

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_21

    invoke-virtual {v0, v10}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v7, 0x0

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_21
    const/4 v7, 0x0

    iget-object v10, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_22

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_22
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_23

    invoke-virtual {v0, v14}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_23
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_24

    invoke-virtual {v0, v8}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_24
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_25

    invoke-virtual {v0, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_25
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_26

    invoke-virtual {v0, v13}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_26
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    if-eqz v2, :cond_27

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_27

    invoke-virtual {v0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_27
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    if-eqz v2, :cond_29

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_28

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_28
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2a

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_29
    const/4 v1, 0x0

    :cond_2a
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    if-eqz v2, :cond_2b

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2b

    invoke-virtual {v0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_2b
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz v1, :cond_2d

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2c

    invoke-virtual {v0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_2c
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2e

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_2d
    const/4 v1, 0x0

    :cond_2e
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz v2, :cond_2f

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2f

    invoke-virtual {v0, v12}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_2f
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz v1, :cond_31

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_30

    invoke-virtual {v0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_30
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_32

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_31
    const/4 v1, 0x0

    :cond_32
    iget-boolean v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    if-eqz v2, :cond_37

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_33

    invoke-virtual {v0, v14}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_33
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_34

    invoke-virtual {v0, v13}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_34
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz v2, :cond_35

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_35

    invoke-virtual {v0, v12}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_35
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz v1, :cond_37

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_36

    invoke-virtual {v0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_36
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_37

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_37
    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_38
    iget-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    if-eqz v1, :cond_3d

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_39

    invoke-virtual {v0, v14}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_39
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3a

    invoke-virtual {v0, v13}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_3a
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz v2, :cond_3b

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3b

    invoke-virtual {v0, v12}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_3b
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz v1, :cond_3d

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3c

    invoke-virtual {v0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_3c
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3d

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_3d
    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_3e
    if-eqz v1, :cond_43

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_3f

    invoke-virtual {v0, v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_3f
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_40

    invoke-virtual {v0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_40
    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey1:Ljava/lang/String;

    if-eqz v2, :cond_41

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_41

    invoke-virtual {v0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_41
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime1:Ljava/lang/String;

    if-eqz v1, :cond_43

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_42

    invoke-virtual {v0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_42
    const/4 v1, 0x0

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_43

    invoke-virtual {v0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    return-void

    :cond_43
    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    :goto_1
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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPermit:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit1:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit1:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->showView(Landroid/view/View;)V

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPermit:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit1:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->hideView(Landroid/view/View;)V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->dQTWn4()V

    return-void
.end method

.method private next()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iget-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v4, :cond_2

    iget-boolean v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    if-nez v4, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->kvYwL9()V

    return-void

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->kvYwL9()V

    :cond_2
    new-instance v4, Landroid/content/Intent;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mContext:Landroid/content/Context;

    const-class v6, LvUK9P3/vj/teUXU7/ui/xL32i4/wDLpQ9;

    invoke-direct {v4, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v5, "DDe4L"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    invoke-virtual {v4, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    iget-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    if-eqz v6, :cond_3

    const-string v6, "DDe4t"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v6, "DDe4x"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    if-eqz v0, :cond_4

    const-string v0, "DDe42"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-interface {v5, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDe4T"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    if-eqz v0, :cond_6

    const-string v0, "DDe4Y"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

    if-eqz v0, :cond_5

    const-string v0, "DDe4E"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_5
    const-string v0, "DDe4A"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_1
    const-string v1, "DDe46"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v5, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDe45"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDe49"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "DDe4r"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    const-string v1, "DDe4X"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v0, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mapAll:Ljava/util/Map;

    invoke-interface {v0, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mapAll:Ljava/util/Map;

    if-eqz v0, :cond_8

    const-string v1, "DDe4H"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    check-cast v0, Ljava/io/Serializable;

    invoke-virtual {v4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    goto :goto_2

    :cond_7
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mapRenew:Ljava/util/Map;

    invoke-interface {v0, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mapRenew:Ljava/util/Map;

    if-eqz v0, :cond_8

    const-string v1, "DDe4K"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    check-cast v0, Ljava/io/Serializable;

    invoke-virtual {v4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    :cond_8
    :goto_2
    new-instance v0, Lcom/google/gson/Gson;

    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe4J"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->startActivity(Landroid/content/Intent;)V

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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v2, 0x8

    if-ne v0, v2, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->showView(Landroid/view/View;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->showView(Landroid/view/View;)V

    :cond_2
    const/4 v0, 0x3

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPermit:Landroid/widget/ImageView;

    const v2, 0x7f070152

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llPermit2:Landroid/widget/LinearLayout;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->hideView(Landroid/view/View;)V

    :cond_4
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->hideView(Landroid/view/View;)V

    :cond_5
    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lzSa13()V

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
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    const v1, 0x7f0701fb

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->showView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBir:Landroid/widget/ImageView;

    const v1, 0x7f070152

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getVisibility()I

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llInputBir:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->hideView(Landroid/view/View;)V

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

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDe44"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDe4w"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDe41"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4R"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4W"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4U"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4f"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4G"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4Z"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4z"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe4h"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe4p"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe4y"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe4l"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

    const-string v1, "DDe4q"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v2, "DDe4V"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v2, "DDe4v"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDe4M"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe4k"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private setDate(Ljava/util/Date;)V
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    const-string v0, "DDe4g"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->getTime(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->canlendar:I

    const-string v1, "DDe4d"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    if-ne v0, v2, :cond_4

    iput v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v0, :cond_20

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime1:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "DDe4a"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey1:Ljava/lang/String;

    if-eqz p1, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    const-string p1, "DDe4S"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    if-eqz p1, :cond_20

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_4
    const/4 v3, 0x2

    const-string v4, "DDe4u"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDe4c"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-ne v0, v3, :cond_8

    iput v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v0, :cond_20

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_7
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_20

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_8
    const-string v3, "DDe4O"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "DDe4o"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDe4i"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "DDe4C"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "DDe43"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "DDe4Q"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x3

    if-ne v0, v11, :cond_14

    iput v11, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v0, :cond_20

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz v0, :cond_9

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_9
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_a

    invoke-virtual {p0, v10}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_a
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    if-eqz p1, :cond_b

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-virtual {p0, v8}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_b
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-virtual {p0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_c
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    if-eqz p1, :cond_d

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_d

    invoke-virtual {p0, v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_d
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_e

    const-string p1, "DDe4F"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_e
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    if-eqz p1, :cond_f

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_f

    const-string p1, "DDe4P"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_f
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_10

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_10
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_11

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_11

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_11
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_12

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_12
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz p1, :cond_13

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_13

    invoke-virtual {p0, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_13
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_20

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    if-eqz p1, :cond_20

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    if-eqz p1, :cond_20

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_14
    const/4 v12, 0x4

    if-ne v0, v12, :cond_20

    iput v11, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz v0, :cond_20

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    if-eqz v0, :cond_15

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->dCv187(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_15

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_15
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_16

    invoke-virtual {p0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_16
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    if-eqz p1, :cond_17

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_17

    invoke-virtual {p0, v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_17
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_18

    invoke-virtual {p0, v10}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_18
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    if-eqz p1, :cond_19

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_19

    invoke-virtual {p0, v8}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_19
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1a

    const-string p1, "DDe4B"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1a
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz p1, :cond_1b

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1b

    const-string p1, "DDe4j"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1b
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1c

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1c
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_1d

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1d

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1d
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1e

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1e
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz p1, :cond_1f

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1f

    invoke-virtual {p0, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1f
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_20

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    if-eqz p1, :cond_20

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    if-eqz p1, :cond_20

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    :cond_20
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;->setGetTaxListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5$cZPjc4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->setPicturerUpLoadListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;->setForReviewDetailsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1$xaAWO6;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->next:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llBarangayPermit:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llBusinessPermit:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tYqgC5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llSelectBir:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$pIt3w2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$pIt3w2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$ju9SJ6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$ju9SJ6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivTax:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tJrIS4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tJrIS4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlYes:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$vuFSu9;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$vuFSu9;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlNo:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tqA3z4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tqA3z4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivCalendarBarangay:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$aYqmP0;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$aYqmP0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivCalendarBusiness:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tVOGm2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$tVOGm2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivCalendarDti:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$iOUY06;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$iOUY06;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivCalendarBir:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$s2qMy0;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$s2qMy0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddDtiPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$nYjq09;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$nYjq09;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadDtiPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$oCG0I3;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$oCG0I3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBusinessPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$jgDfR1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$jgDfR1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBusinessPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$oPeMG0;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$oPeMG0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBarangayPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$kmAU85;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$kmAU85;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBarangayPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$lxd3P9;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$lxd3P9;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBirPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$lMIIy8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$lMIIy8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBirPic:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private v8GIl3()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getBusinessRequirements()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_a

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_a

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v5

    const/4 v6, 0x1

    const/4 v7, -0x1

    sparse-switch v5, :sswitch_data_0

    goto :goto_2

    :sswitch_0
    const-string v5, "DDe4b"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    const/4 v7, 0x3

    goto :goto_2

    :sswitch_1
    const-string v5, "DDe4N"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    :cond_2
    const/4 v7, 0x2

    goto :goto_2

    :sswitch_2
    const-string v5, "DDews"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_2

    :cond_3
    move v7, v6

    goto :goto_2

    :sswitch_3
    const-string v5, "DDewn"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_2

    :cond_4
    move v7, v1

    :goto_2
    packed-switch v7, :pswitch_data_0

    goto/16 :goto_3

    :pswitch_0
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_5

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    goto/16 :goto_3

    :cond_5
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->businessFlag:Z

    goto/16 :goto_3

    :pswitch_1
    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_7

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getTaxType()Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDewD"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/16 v4, 0x8

    if-eqz v3, :cond_6

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

    invoke-direct {p0, v4, v1, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->a06Td3(IIZ)V

    goto/16 :goto_3

    :cond_6
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isTaxTypeVAT:Z

    invoke-direct {p0, v1, v4, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->a06Td3(IIZ)V

    goto/16 :goto_3

    :cond_7
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->birFlag:Z

    goto/16 :goto_3

    :pswitch_2
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_8

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_8

    iput-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime1:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey1:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    goto :goto_3

    :cond_8
    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->barangayFlag:Z

    goto :goto_3

    :pswitch_3
    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_9

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_9

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$pN2wh8;->getValidityDate()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->vqJTc3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    :cond_9
    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_1

    :cond_a
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->ruSdj1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->dQTWn4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lzSa13()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->aZxk90()V

    goto :goto_4

    :cond_b
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getState()V

    :goto_4
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x51226134 -> :sswitch_3
        -0x2e57786 -> :sswitch_2
        0x2488136f -> :sswitch_1
        0x36152c1b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public getForReviewDetailsResponse(LvUK9P3/vj/teUXU7/uGmoy8/was9A4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->huEEC7(LvUK9P3/vj/teUXU7/uGmoy8/was9A4;)V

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
    const-string p1, "DDewW"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;-><init>()V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setArguments(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const-string v1, "DDewU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$initlistener$0$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->next()V

    return-void
.end method

.method synthetic lambda$initlistener$1$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->qKuwx7()V

    return-void
.end method

.method synthetic lambda$initlistener$10$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x3

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->canlendar:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

    return-void
.end method

.method synthetic lambda$initlistener$11$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x4

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->canlendar:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

    return-void
.end method

.method synthetic lambda$initlistener$12$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x3

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$13$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x3

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$14$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$15$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$16$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$17$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$18$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x4

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$19$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x4

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->f6i562()V

    return-void
.end method

.method synthetic lambda$initlistener$2$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mIx765()V

    return-void
.end method

.method synthetic lambda$initlistener$3$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->eRRij8()V

    return-void
.end method

.method synthetic lambda$initlistener$4$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->finish()V

    return-void
.end method

.method synthetic lambda$initlistener$5$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getTaxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iFLvu5;->getTax()V

    return-void
.end method

.method synthetic lambda$initlistener$6$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    const/4 v0, 0x1

    const/16 v1, 0x8

    invoke-direct {p0, v1, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->a06Td3(IIZ)V

    return-void
.end method

.method synthetic lambda$initlistener$7$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    const/16 v0, 0x8

    invoke-direct {p0, p1, v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->a06Td3(IIZ)V

    return-void
.end method

.method synthetic lambda$initlistener$8$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->canlendar:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

    return-void
.end method

.method synthetic lambda$initlistener$9$com-vj-gcashperaoutlet-ui-activity-ApplicationBussinessActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->canlendar:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->initProgress()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->v8GIl3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->bjtds4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->uPpBQ1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->checkPermission()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->saveState()V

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

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;Z)V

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

    if-eq v0, v1, :cond_2

    const/16 v1, 0x2731

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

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

    const-string v1, "DDewf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getImg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getCompressedImg()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->compressedImg:Ljava/lang/String;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->ndIJB2(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->picturerUpLoad(Ljava/lang/String;)V

    return-void

    :cond_3
    const p1, 0x7f1102dd

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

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

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public picturerUpLoadSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;)V
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->selectPhotoFlag:I

    const/16 v2, 0x8

    const/4 v3, 0x1

    if-ne v1, v3, :cond_3

    iput v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl1:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey1:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBarangayPic:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBarangayPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    invoke-static {p0}, Lcom/bumptech/glide/Glide;->with(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/RequestManager;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/bumptech/glide/RequestManager;->load(Ljava/lang/String;)Lcom/bumptech/glide/RequestBuilder;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBaranggayPic:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Lcom/bumptech/glide/RequestBuilder;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/ViewTarget;

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "DDewG"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime1:Ljava/lang/String;

    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "DDewZ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_3
    const/4 v4, 0x2

    const-string v5, "DDewz"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDewh"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-ne v1, v4, :cond_6

    iput v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBusinessPic:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBusinessPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    invoke-static {p0}, Lcom/bumptech/glide/Glide;->with(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/RequestManager;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/bumptech/glide/RequestManager;->load(Ljava/lang/String;)Lcom/bumptech/glide/RequestBuilder;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBusinessPic:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Lcom/bumptech/glide/RequestBuilder;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/ViewTarget;

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz p1, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_6
    const-string v4, "DDewp"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v7, "DDewy"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "DDewl"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "DDewq"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "DDewV"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v11, "DDewv"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x3

    if-ne v1, v12, :cond_12

    iput v12, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddDtiPic:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadDtiPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    invoke-static {p0}, Lcom/bumptech/glide/Glide;->with(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/RequestManager;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/bumptech/glide/RequestManager;->load(Ljava/lang/String;)Lcom/bumptech/glide/RequestBuilder;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivDtiPic:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Lcom/bumptech/glide/RequestBuilder;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/ViewTarget;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {p0, v10}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_7
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz p1, :cond_11

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-virtual {p0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_8
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz p1, :cond_9

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-virtual {p0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_9
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_a

    const-string p1, "DDewM"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_a
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey4:Ljava/lang/String;

    if-eqz p1, :cond_b

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_b

    const-string p1, "DDewk"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_b
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-virtual {p0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_c
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    if-eqz p1, :cond_d

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_d

    invoke-virtual {p0, v8}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_d
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_e

    invoke-virtual {p0, v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_e
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_f

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_f

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_f
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_10

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_10
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz p1, :cond_11

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_11

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_11
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    goto/16 :goto_1

    :cond_12
    const/4 v13, 0x4

    if-ne v1, v13, :cond_1d

    iput v12, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->lastFlag:I

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl4:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey4:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->llAddBirPic:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->rlReuploadBirPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    invoke-static {p0}, Lcom/bumptech/glide/Glide;->with(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/RequestManager;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/bumptech/glide/RequestManager;->load(Ljava/lang/String;)Lcom/bumptech/glide/RequestBuilder;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->ivBirPic:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Lcom/bumptech/glide/RequestBuilder;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/ViewTarget;

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitRenewalOnly:Z

    if-eqz p1, :cond_1c

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_13

    invoke-virtual {p0, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_13
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime4:Ljava/lang/String;

    if-eqz p1, :cond_14

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar4:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_14

    invoke-virtual {p0, v8}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_14
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl3:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_15

    const-string p1, "DDewg"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_15
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey3:Ljava/lang/String;

    if-eqz p1, :cond_16

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey3:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_16

    const-string p1, "DDewd"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_16
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_17

    invoke-virtual {p0, v10}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_17
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime3:Ljava/lang/String;

    if-eqz p1, :cond_18

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_18

    invoke-virtual {p0, v11}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_18
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->imgUrl2:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_19

    invoke-virtual {p0, v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_19
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldPhoneKey2:Ljava/lang/String;

    if-eqz p1, :cond_1a

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->phoneKey2:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1a

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1a
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1b

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1b
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->oldTime2:Ljava/lang/String;

    if-eqz p1, :cond_1c

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1c

    invoke-virtual {p0, v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1c
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar1:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar2:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ntyaP4;->tvCalendar3:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1d

    iput-boolean v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;->isPermitUpdated:Z

    :cond_1d
    :goto_1
    return-void
.end method
