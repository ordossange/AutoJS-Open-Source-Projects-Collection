.class public LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private isRestoreItem:Z

.field private linkage:Z

.field private mOptions1Items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field

.field private mOptions2Items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field private mOptions3Items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;>;"
        }
    .end annotation
.end field

.field private optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

.field private view:Landroid/view/View;

.field private wheelListener_option1:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

.field private wheelListener_option2:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

.field private wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;


# direct methods
.method public constructor <init>(Landroid/view/View;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->linkage:Z

    iput-boolean p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->isRestoreItem:Z

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->view:Landroid/view/View;

    sget p2, LvUK9P3/v6Lhm3/qp12q6/R$id;->options1:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    sget p2, LvUK9P3/v6Lhm3/qp12q6/R$id;->options2:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    sget p2, LvUK9P3/v6Lhm3/qp12q6/R$id;->options3:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->isRestoreItem:Z

    return p0
.end method

.method static synthetic access$400(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)LvUK9P3/ybNBA8/tesxu8/pfqPd3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wheelListener_option2:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    return-object p0
.end method

.method static synthetic access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-object p0
.end method

.method private c2JXv1(III)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions1Items:Ljava/util/List;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-direct {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-direct {v1, p1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_3
    return-void
.end method

.method private setLineSpacingMultiplier()V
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
.method public getCurrentItems()[I
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x3

    new-array v0, v0, [I

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    const/4 v2, 0x0

    aput v1, v0, v2

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_2

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    aget v5, v0, v2

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    sub-int/2addr v4, v3

    if-le v1, v4, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    :goto_1
    aput v1, v0, v3

    goto :goto_2

    :cond_2
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    aput v1, v0, v3

    :goto_2
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    const/4 v4, 0x2

    if-eqz v1, :cond_4

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_4

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget-object v5, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    aget v6, v0, v2

    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    aget v6, v0, v3

    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    sub-int/2addr v5, v3

    if-le v1, v5, :cond_3

    goto :goto_3

    :cond_3
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    :goto_3
    aput v2, v0, v4

    goto :goto_4

    :cond_4
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    aput v1, v0, v4

    :goto_4
    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->view:Landroid/view/View;

    return-object v0
.end method

.method public isCenterLabel(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    return-void
.end method

.method public setAlphaGradient(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    return-void
.end method

.method public setCurrentItems(III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->linkage:Z

    if-eqz v0, :cond_1

    invoke-direct {p0, p1, p2, p3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->c2JXv1(III)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :goto_1
    return-void
.end method

.method public setCyclic(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    return-void
.end method

.method public setCyclic(ZZZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    return-void
.end method

.method public setDividerColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    return-void
.end method

.method public setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    return-void
.end method

.method public setItemsVisible(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    return-void
.end method

.method public setLabels(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :cond_1
    if-eqz p2, :cond_2

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :cond_2
    if-eqz p3, :cond_3

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public setLineSpacingMultiplier(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    return-void
.end method

.method public setLinkage(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->linkage:Z

    return-void
.end method

.method public setNPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    invoke-direct {v1, p1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    invoke-direct {v1, p2}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :cond_1
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    if-eqz p3, :cond_2

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    invoke-direct {v1, p3}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :cond_2
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setIsOptions(Z)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setIsOptions(Z)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setIsOptions(Z)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$4;

    invoke-direct {v1, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$4;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)V

    invoke-virtual {p1, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_3
    const/16 p1, 0x8

    if-nez p2, :cond_4

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p2, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    goto :goto_1

    :cond_4
    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p2, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    if-eqz p2, :cond_5

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$5;

    invoke-direct {v1, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$5;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)V

    invoke-virtual {p2, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_5
    :goto_1
    if-nez p3, :cond_6

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p2, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    goto :goto_2

    :cond_6
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    if-eqz p1, :cond_7

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$6;

    invoke-direct {p2, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$6;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_7
    :goto_2
    return-void
.end method

.method public setOptionsSelectChangeListener(LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    return-void
.end method

.method public setPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions1Items:Ljava/util/List;

    iput-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    iput-object p3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions1Items:Ljava/util/List;

    invoke-direct {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    iget-object v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-direct {v2, v3}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    iget-object v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-direct {v2, v3}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :cond_2
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setIsOptions(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setIsOptions(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setIsOptions(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions2Items:Ljava/util/List;

    const/16 v2, 0x8

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    goto :goto_1

    :cond_3
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    :goto_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->mOptions3Items:Ljava/util/List;

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    goto :goto_2

    :cond_4
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    :goto_2
    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$1;

    invoke-direct {v0, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$1;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wheelListener_option1:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$2;

    invoke-direct {v0, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$2;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wheelListener_option2:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    if-eqz p1, :cond_5

    iget-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->linkage:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wheelListener_option1:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_5
    if-eqz p2, :cond_6

    iget-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->linkage:Z

    if-eqz p1, :cond_6

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wheelListener_option2:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_6
    if-eqz p3, :cond_7

    iget-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->linkage:Z

    if-eqz p1, :cond_7

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    if-eqz p1, :cond_7

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$3;

    invoke-direct {p2, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8$3;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_7
    return-void
.end method

.method public setTextColorCenter(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    return-void
.end method

.method public setTextColorOut(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    return-void
.end method

.method public setTextContentSize(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    int-to-float p1, p1

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    return-void
.end method

.method public setTextXOffset(III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    return-void
.end method

.method public setTypeface(Landroid/graphics/Typeface;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option1:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTypeface(Landroid/graphics/Typeface;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option2:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTypeface(Landroid/graphics/Typeface;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->wv_option3:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTypeface(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public setView(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->view:Landroid/view/View;

    return-void
.end method
