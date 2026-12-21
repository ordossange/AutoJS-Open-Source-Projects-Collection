.class public LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;
.super Ljava/lang/Object;


# static fields
.field private static final DEFAULT_END_DAY:I = 0x1f

.field private static final DEFAULT_END_MONTH:I = 0xc

.field private static final DEFAULT_END_YEAR:I = 0x834

.field private static final DEFAULT_START_DAY:I = 0x1

.field private static final DEFAULT_START_MONTH:I = 0x1

.field private static final DEFAULT_START_YEAR:I = 0x76c

.field public static dateFormat:Ljava/text/DateFormat;


# instance fields
.field private currentYear:I

.field private endDay:I

.field private endMonth:I

.field private endYear:I

.field private gravity:I

.field private isLunarCalendar:Z

.field private mSelectChangeCallback:LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

.field private startDay:I

.field private startMonth:I

.field private startYear:I

.field private textSize:I

.field private type:[Z

.field private view:Landroid/view/View;

.field private wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

.field private wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "n0n"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    sput-object v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->dateFormat:Ljava/text/DateFormat;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;[ZII)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x76c

    iput v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    const/16 v0, 0x834

    iput v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    const/16 v1, 0xc

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    iput v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    const/16 v0, 0x1f

    iput v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarCalendar:Z

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    iput-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    iput p3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    iput p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    return-void
.end method

.method private aImPk6()Ljava/lang/String;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    add-int/2addr v1, v2

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->rCTdX7(I)I

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v2, :cond_1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    :goto_1
    add-int/2addr v2, v3

    :goto_2
    move v5, v4

    goto :goto_3

    :cond_1
    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    add-int/2addr v2, v3

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->rCTdX7(I)I

    move-result v5

    sub-int/2addr v2, v5

    if-gtz v2, :cond_2

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    goto :goto_1

    :cond_2
    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    add-int/2addr v2, v3

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->rCTdX7(I)I

    move-result v5

    sub-int/2addr v2, v5

    if-ne v2, v3, :cond_3

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    move v5, v3

    goto :goto_3

    :cond_3
    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    goto :goto_2

    :goto_3
    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v6}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v6

    add-int/2addr v6, v3

    invoke-static {v1, v2, v6, v5}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/bE3Vm1;->hgo2g7(IIIZ)[I

    move-result-object v1

    aget v2, v1, v4

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, "n0D"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    aget v3, v1, v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const/4 v3, 0x2

    aget v1, v1, v3

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "n07"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "n08"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    return p0
.end method

.method static synthetic access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-object p0
.end method

.method static synthetic access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    return p0
.end method

.method static synthetic access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct/range {p0 .. p6}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->cNZb39(IIIILjava/util/List;Ljava/util/List;)V

    return-void
.end method

.method static synthetic access$200(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->mSelectChangeCallback:LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    return-object p0
.end method

.method static synthetic access$400(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->currentYear:I

    return p0
.end method

.method static synthetic access$502(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->currentYear:I

    return p1
.end method

.method static synthetic access$600(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    return p0
.end method

.method static synthetic access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    return p0
.end method

.method static synthetic access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    return p0
.end method

.method static synthetic access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    return p0
.end method

.method private cNZb39(IIIILjava/util/List;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v0

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p5, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_2

    const/16 p1, 0x1f

    if-le p4, p1, :cond_1

    move p4, p1

    :cond_1
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {p2, p3, p4}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_1

    :cond_2
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p6, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    const/16 p1, 0x1e

    if-le p4, p1, :cond_3

    move p4, p1

    :cond_3
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {p2, p3, p4}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_1

    :cond_4
    rem-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_5

    rem-int/lit8 p2, p1, 0x64

    if-nez p2, :cond_6

    :cond_5
    rem-int/lit16 p1, p1, 0x190

    if-nez p1, :cond_8

    :cond_6
    const/16 p1, 0x1d

    if-le p4, p1, :cond_7

    move p4, p1

    :cond_7
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {p2, p3, p4}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_1

    :cond_8
    const/16 p1, 0x1c

    if-le p4, p1, :cond_9

    move p4, p1

    :cond_9
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {p2, p3, p4}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :goto_1
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    if-le v0, p1, :cond_a

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p2, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_a
    return-void
.end method

.method private sgO3u0(IIIIII)V
    .locals 16

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    const/4 v3, 0x7

    new-array v3, v3, [Ljava/lang/String;

    const-string v4, "n0I"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const-string v4, "n00"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v6, 0x1

    aput-object v4, v3, v6

    const-string v4, "n0L"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v7, 0x2

    aput-object v4, v3, v7

    const-string v4, "n0t"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x3

    aput-object v4, v3, v8

    const-string v4, "n0x"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v9, 0x4

    aput-object v4, v3, v9

    const-string v4, "n02"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v10, 0x5

    aput-object v4, v3, v10

    const-string v4, "n0T"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v11, 0x6

    aput-object v4, v3, v11

    new-array v4, v9, [Ljava/lang/String;

    const-string v12, "n0Y"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v4, v5

    const-string v12, "n0E"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v4, v6

    const-string v12, "n0A"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v4, v7

    const-string v12, "n06"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v4, v8

    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    iput v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->currentYear:I

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v13, LvUK9P3/v6Lhm3/qp12q6/R$id;->year:I

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v12

    check-cast v12, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v13, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    iget v15, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    invoke-direct {v13, v14, v15}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v13, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    sub-int v13, v1, v13

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v13, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v13, LvUK9P3/v6Lhm3/qp12q6/R$id;->month:I

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v12

    check-cast v12, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v13, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    if-ne v13, v14, :cond_1

    new-instance v13, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    iget v15, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    invoke-direct {v13, v14, v15}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    add-int/lit8 v13, v2, 0x1

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    sub-int/2addr v13, v14

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto :goto_1

    :cond_1
    const/16 v15, 0xc

    if-ne v1, v13, :cond_2

    new-instance v13, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    invoke-direct {v13, v14, v15}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    add-int/lit8 v13, v2, 0x1

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    sub-int/2addr v13, v14

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto :goto_1

    :cond_2
    if-ne v1, v14, :cond_3

    new-instance v13, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    invoke-direct {v13, v6, v14}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v12, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto :goto_1

    :cond_3
    new-instance v13, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {v13, v6, v15}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v12, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :goto_1
    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v13, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {v12, v13}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v13, LvUK9P3/v6Lhm3/qp12q6/R$id;->day:I

    invoke-virtual {v12, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v12

    check-cast v12, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    rem-int/lit8 v12, v1, 0x4

    if-nez v12, :cond_4

    rem-int/lit8 v12, v1, 0x64

    if-nez v12, :cond_5

    :cond_4
    rem-int/lit16 v12, v1, 0x190

    if-nez v12, :cond_6

    :cond_5
    move v12, v6

    goto :goto_2

    :cond_6
    move v12, v5

    :goto_2
    iget v13, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    iget v14, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    const/16 v15, 0x1d

    const/16 v10, 0x1c

    const/16 v9, 0x1e

    const/16 v8, 0x1f

    if-ne v13, v14, :cond_e

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    iget v11, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    if-ne v7, v11, :cond_e

    add-int/lit8 v1, v2, 0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v8, :cond_7

    iput v8, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_7
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iget v8, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v7, v8}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_3

    :cond_8
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v9, :cond_9

    iput v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_9
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iget v8, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v7, v8}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_3

    :cond_a
    if-eqz v12, :cond_c

    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v15, :cond_b

    iput v15, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_b
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iget v8, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v7, v8}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_3

    :cond_c
    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v10, :cond_d

    iput v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_d
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iget v8, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v7, v8}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :goto_3
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    sub-int v2, p3, v2

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto/16 :goto_9

    :cond_e
    if-ne v1, v13, :cond_12

    add-int/lit8 v7, v2, 0x1

    iget v11, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    if-ne v7, v11, :cond_12

    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    invoke-direct {v2, v7, v8}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_5

    :cond_f
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    invoke-direct {v2, v7, v9}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_5

    :cond_10
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    if-eqz v12, :cond_11

    goto :goto_4

    :cond_11
    move v15, v10

    :goto_4
    invoke-direct {v2, v7, v15}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :goto_5
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    sub-int v2, p3, v2

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto/16 :goto_9

    :cond_12
    if-ne v1, v14, :cond_1a

    add-int/lit8 v1, v2, 0x1

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    if-ne v1, v7, :cond_1a

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_14

    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v8, :cond_13

    iput v8, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_13
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v6, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_6

    :cond_14
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v9, :cond_15

    iput v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_15
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v6, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_6

    :cond_16
    if-eqz v12, :cond_18

    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v15, :cond_17

    iput v15, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_17
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v6, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_6

    :cond_18
    iget v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-le v1, v10, :cond_19

    iput v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_19
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    invoke-direct {v2, v6, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :goto_6
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    add-int/lit8 v2, p3, -0x1

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto :goto_9

    :cond_1a
    add-int/lit8 v1, v2, 0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1b

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {v2, v6, v8}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_8

    :cond_1b
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1c

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {v2, v6, v9}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_8

    :cond_1c
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    if-eqz v12, :cond_1d

    goto :goto_7

    :cond_1d
    move v15, v10

    :goto_7
    invoke-direct {v2, v7, v15}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :goto_8
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    add-int/lit8 v2, p3, -0x1

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :goto_9
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->hour:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    const/16 v7, 0x17

    invoke-direct {v2, v5, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move/from16 v2, p4

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->min:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    const/16 v7, 0x3b

    invoke-direct {v2, v5, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move/from16 v2, p5

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->second:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {v2, v5, v7}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move/from16 v2, p6

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;

    invoke-direct {v2, v0, v3, v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;Ljava/util/List;Ljava/util/List;)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;

    invoke-direct {v2, v0, v3, v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;Ljava/util/List;Ljava/util/List;)V

    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    array-length v2, v1

    const/4 v3, 0x6

    if-ne v2, v3, :cond_24

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    aget-boolean v1, v1, v5

    const/16 v3, 0x8

    if-eqz v1, :cond_1e

    move v1, v5

    goto :goto_a

    :cond_1e
    move v1, v3

    :goto_a
    invoke-virtual {v2, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    aget-boolean v2, v2, v6

    if-eqz v2, :cond_1f

    move v2, v5

    goto :goto_b

    :cond_1f
    move v2, v3

    :goto_b
    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 v4, 0x2

    aget-boolean v2, v2, v4

    if-eqz v2, :cond_20

    move v2, v5

    goto :goto_c

    :cond_20
    move v2, v3

    :goto_c
    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 v4, 0x3

    aget-boolean v2, v2, v4

    if-eqz v2, :cond_21

    move v2, v5

    goto :goto_d

    :cond_21
    move v2, v3

    :goto_d
    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 v4, 0x4

    aget-boolean v2, v2, v4

    if-eqz v2, :cond_22

    move v2, v5

    goto :goto_e

    :cond_22
    move v2, v3

    :goto_e
    invoke-virtual {v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 v4, 0x5

    aget-boolean v2, v2, v4

    if-eqz v2, :cond_23

    goto :goto_f

    :cond_23
    move v5, v3

    :goto_f
    invoke-virtual {v1, v5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->zxw141()V

    return-void

    :cond_24
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "n05"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method private tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->mSelectChangeCallback:LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$5;

    invoke-direct {v0, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$5;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)V

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    :cond_1
    return-void
.end method

.method private uFPHX1(IIIZIII)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v0, LvUK9P3/v6Lhm3/qp12q6/R$id;->year:I

    invoke-virtual {p7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p7

    check-cast p7, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    invoke-static {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->hKFVP6(II)Ljava/util/ArrayList;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {p7, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    const-string v0, "n0e"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p7, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    iget-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    sub-int v1, p1, v1

    invoke-virtual {p7, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {p7, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$id;->month:I

    invoke-virtual {p7, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p7

    check-cast p7, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->fAw516(I)Ljava/util/ArrayList;

    move-result-object v2

    invoke-direct {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {p7, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p7, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->rCTdX7(I)I

    move-result p7

    const/4 v1, 0x1

    if-eqz p7, :cond_2

    sub-int/2addr p7, v1

    if-gt p2, p7, :cond_1

    if-eqz p4, :cond_2

    :cond_1
    iget-object p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    add-int/lit8 p7, p2, 0x1

    invoke-virtual {p4, p7}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    goto :goto_1

    :cond_2
    iget-object p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p4, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :goto_1
    iget-object p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget p7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {p4, p7}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget p7, LvUK9P3/v6Lhm3/qp12q6/R$id;->day:I

    invoke-virtual {p4, p7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p4

    check-cast p4, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->rCTdX7(I)I

    move-result p4

    if-nez p4, :cond_3

    iget-object p4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p7, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    invoke-static {p1, p2}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->pEtmH5(II)I

    move-result p1

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->eIhaX3(I)Ljava/util/ArrayList;

    move-result-object p1

    invoke-direct {p7, p1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {p4, p7}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    goto :goto_2

    :cond_3
    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p4, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->exBQp6(I)I

    move-result p1

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/nMfKs1;->eIhaX3(I)Ljava/util/ArrayList;

    move-result-object p1

    invoke-direct {p4, p1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/n4ez95;-><init>(Ljava/util/List;)V

    invoke-virtual {p2, p4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    :goto_2
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    sub-int/2addr p3, v1

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget p2, LvUK9P3/v6Lhm3/qp12q6/R$id;->hour:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    const/16 p3, 0x17

    const/4 p4, 0x0

    invoke-direct {p2, p4, p3}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget p2, LvUK9P3/v6Lhm3/qp12q6/R$id;->min:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    const/16 p3, 0x3b

    invoke-direct {p2, p4, p3}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p6}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    sget p2, LvUK9P3/v6Lhm3/qp12q6/R$id;->second:I

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {p2, p4, p3}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p6}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->gravity:I

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setGravity(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$1;

    invoke-direct {p2, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$1;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    new-instance p2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$2;

    invoke-direct {p2, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$2;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)V

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->tgwwf0(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    array-length p2, p1

    const/4 p3, 0x6

    if-ne p2, p3, :cond_a

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    aget-boolean p1, p1, p4

    const/16 p3, 0x8

    if-eqz p1, :cond_4

    move p1, p4

    goto :goto_3

    :cond_4
    move p1, p3

    :goto_3
    invoke-virtual {p2, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    aget-boolean p2, p2, v1

    if-eqz p2, :cond_5

    move p2, p4

    goto :goto_4

    :cond_5
    move p2, p3

    :goto_4
    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 p5, 0x2

    aget-boolean p2, p2, p5

    if-eqz p2, :cond_6

    move p2, p4

    goto :goto_5

    :cond_6
    move p2, p3

    :goto_5
    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 p5, 0x3

    aget-boolean p2, p2, p5

    if-eqz p2, :cond_7

    move p2, p4

    goto :goto_6

    :cond_7
    move p2, p3

    :goto_6
    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 p5, 0x4

    aget-boolean p2, p2, p5

    if-eqz p2, :cond_8

    move p2, p4

    goto :goto_7

    :cond_8
    move p2, p3

    :goto_7
    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->type:[Z

    const/4 p5, 0x5

    aget-boolean p2, p2, p5

    if-eqz p2, :cond_9

    goto :goto_8

    :cond_9
    move p4, p3

    :goto_8
    invoke-virtual {p1, p4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setVisibility(I)V

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->zxw141()V

    return-void

    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "n0m"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private zxw141()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->textSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextSize(F)V

    return-void
.end method


# virtual methods
.method public getEndYear()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    return v0
.end method

.method public getStartYear()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    return v0
.end method

.method public getTime()Ljava/lang/String;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarCalendar:Z

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->aImPk6()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->currentYear:I

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    const-string v3, "n09"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "n0r"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "n0X"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-ne v1, v2, :cond_3

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    add-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    iget v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    add-int/2addr v2, v6

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    iget v5, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    add-int/2addr v2, v5

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto/16 :goto_1

    :cond_2
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    iget v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    add-int/2addr v2, v6

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_3
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    iget v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel(Z)V

    return-void
.end method

.method public isLunarMode()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarCalendar:Z

    return v0
.end method

.method public setAlphaGradient(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAlphaGradient(Z)V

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCyclic(Z)V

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerColor(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    return-void
.end method

.method public setEndYear(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setItemsVisibleCount(I)V

    return-void
.end method

.method public setLabels(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarCalendar:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_year:I

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :goto_1
    if-eqz p2, :cond_3

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    sget v0, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_month:I

    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :goto_2
    if-eqz p3, :cond_4

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    goto :goto_3

    :cond_4
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    sget p3, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_day:I

    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :goto_3
    if-eqz p4, :cond_5

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    goto :goto_4

    :cond_5
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    sget p3, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_hours:I

    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :goto_4
    if-eqz p5, :cond_6

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    goto :goto_5

    :cond_6
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    sget p3, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_minutes:I

    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :goto_5
    if-eqz p6, :cond_7

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p6}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    goto :goto_6

    :cond_7
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iget-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->view:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    sget p3, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_seconds:I

    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLabel(Ljava/lang/String;)V

    :goto_6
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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLineSpacingMultiplier(F)V

    return-void
.end method

.method public setLunarMode(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarCalendar:Z

    return-void
.end method

.method public setPicker(III)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    invoke-virtual/range {v0 .. v6}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setPicker(IIIIII)V

    return-void
.end method

.method public setPicker(IIIIII)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarCalendar:Z

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    add-int/2addr p2, v0

    invoke-static {p1, p2, p3}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/bE3Vm1;->jq4zL2(III)[I

    move-result-object p1

    const/4 p2, 0x0

    aget v2, p1, p2

    aget p3, p1, v0

    add-int/lit8 v3, p3, -0x1

    const/4 p3, 0x2

    aget v4, p1, p3

    const/4 p3, 0x3

    aget p1, p1, p3

    if-ne p1, v0, :cond_1

    move v5, v0

    goto :goto_1

    :cond_1
    move v5, p2

    :goto_1
    move-object v1, p0

    move v6, p4

    move v7, p5

    move v8, p6

    invoke-direct/range {v1 .. v8}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->uFPHX1(IIIZIII)V

    goto :goto_2

    :cond_2
    invoke-direct/range {p0 .. p6}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->sgO3u0(IIIIII)V

    :goto_2
    return-void
.end method

.method public setSelectChangeCallback(LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->mSelectChangeCallback:LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    return-void
.end method

.method public setStartYear(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorCenter(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextColorOut(I)V

    return-void
.end method

.method public setTextXOffset(IIIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_year:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_month:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_day:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_hours:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_minutes:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->wv_seconds:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p6}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTextXOffset(I)V

    return-void
.end method

.method public y49f28(Ljava/util/Calendar;Ljava/util/Calendar;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x5

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-nez p1, :cond_3

    if-eqz p2, :cond_3

    invoke-virtual {p2, v2}, Ljava/util/Calendar;->get(I)I

    move-result p1

    invoke-virtual {p2, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {p2, v0}, Ljava/util/Calendar;->get(I)I

    move-result p2

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    if-le p1, v0, :cond_1

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    goto/16 :goto_1

    :cond_1
    if-ne p1, v0, :cond_7

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    if-le v1, v0, :cond_2

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    goto/16 :goto_1

    :cond_2
    if-ne v1, v0, :cond_7

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    if-le p2, v0, :cond_7

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    goto :goto_1

    :cond_3
    if-eqz p1, :cond_6

    if-nez p2, :cond_6

    invoke-virtual {p1, v2}, Ljava/util/Calendar;->get(I)I

    move-result p2

    invoke-virtual {p1, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {p1, v0}, Ljava/util/Calendar;->get(I)I

    move-result p1

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    if-ge p2, v0, :cond_4

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    goto :goto_1

    :cond_4
    if-ne p2, v0, :cond_7

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    if-ge v1, v0, :cond_5

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    goto :goto_1

    :cond_5
    if-ne v1, v0, :cond_7

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    if-ge p1, v0, :cond_7

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    goto :goto_1

    :cond_6
    if-eqz p1, :cond_7

    if-eqz p2, :cond_7

    invoke-virtual {p1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v3

    iput v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startYear:I

    invoke-virtual {p2, v2}, Ljava/util/Calendar;->get(I)I

    move-result v3

    iput v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endYear:I

    invoke-virtual {p1, v1}, Ljava/util/Calendar;->get(I)I

    move-result v3

    add-int/2addr v3, v2

    iput v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startMonth:I

    invoke-virtual {p2, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/2addr v1, v2

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endMonth:I

    invoke-virtual {p1, v0}, Ljava/util/Calendar;->get(I)I

    move-result p1

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->startDay:I

    invoke-virtual {p2, v0}, Ljava/util/Calendar;->get(I)I

    move-result p1

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->endDay:I

    :cond_7
    :goto_1
    return-void
.end method
