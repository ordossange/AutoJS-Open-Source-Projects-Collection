.class public LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/jdgkU8/nBQvf8/oidMI9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "cEE2p5"
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private _activatedMonth:I

.field private _activatedYear:I

.field private _callBack:LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;

.field private _context:Landroid/content/Context;

.field private _maxMonth:I

.field private _maxYear:I

.field private _minMonth:I

.field private _minYear:I

.field private _onMonthChanged:LvUK9P3/jdgkU8/nBQvf8/oidMI9$dCq610;

.field private _onYearChanged:LvUK9P3/jdgkU8/nBQvf8/oidMI9$xQOeV4;

.field private monthOnly:Z

.field private monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

.field private title:Ljava/lang/String;

.field private yearOnly:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDtX"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    const/16 v0, 0xb

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    const/4 v1, 0x0

    iput-object v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->title:Ljava/lang/String;

    if-ltz p4, :cond_4

    if-gt p4, v0, :cond_4

    iput p4, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedMonth:I

    const/4 p4, 0x1

    if-lt p3, p4, :cond_3

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedYear:I

    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_context:Landroid/content/Context;

    iput-object p2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_callBack:LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;

    sget p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_minYear:I

    if-le p3, p1, :cond_1

    sget p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_minYear:I

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    goto :goto_1

    :cond_1
    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    sput p3, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_minYear:I

    :goto_1
    sget p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_maxYear:I

    if-le p3, p1, :cond_2

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    sput p3, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_maxYear:I

    goto :goto_2

    :cond_2
    sget p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_maxYear:I

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    :goto_2
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "DDtH"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "DDtK"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public build()LvUK9P3/jdgkU8/nBQvf8/oidMI9;
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    if-gt v0, v1, :cond_9

    iget v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    iget v3, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    if-gt v2, v3, :cond_8

    iget v4, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedMonth:I

    if-lt v4, v0, :cond_7

    if-gt v4, v1, :cond_7

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedYear:I

    if-lt v0, v2, :cond_6

    if-gt v0, v3, :cond_6

    new-instance v0, LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget-object v5, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_context:Landroid/content/Context;

    iget-object v6, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_callBack:LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;

    iget v7, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedYear:I

    iget v8, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedMonth:I

    const/4 v9, 0x0

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;-><init>(Landroid/content/Context;LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;IILvUK9P3/jdgkU8/nBQvf8/oidMI9$1;)V

    iput-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget-boolean v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthOnly:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-static {v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$100(LvUK9P3/jdgkU8/nBQvf8/oidMI9;)V

    iput v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    iput v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    iput v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedYear:I

    goto :goto_1

    :cond_1
    iget-boolean v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->yearOnly:Z

    if-eqz v1, :cond_2

    invoke-static {v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$200(LvUK9P3/jdgkU8/nBQvf8/oidMI9;)V

    iput v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    iput v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    iput v2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedMonth:I

    :cond_2
    :goto_1
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    invoke-static {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$300(LvUK9P3/jdgkU8/nBQvf8/oidMI9;I)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    invoke-static {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$400(LvUK9P3/jdgkU8/nBQvf8/oidMI9;I)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    invoke-static {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$500(LvUK9P3/jdgkU8/nBQvf8/oidMI9;I)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    invoke-static {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$600(LvUK9P3/jdgkU8/nBQvf8/oidMI9;I)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedMonth:I

    invoke-static {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$700(LvUK9P3/jdgkU8/nBQvf8/oidMI9;I)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedYear:I

    invoke-static {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$800(LvUK9P3/jdgkU8/nBQvf8/oidMI9;I)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_onMonthChanged:LvUK9P3/jdgkU8/nBQvf8/oidMI9$dCq610;

    if-eqz v0, :cond_3

    iget-object v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    invoke-static {v1, v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$900(LvUK9P3/jdgkU8/nBQvf8/oidMI9;LvUK9P3/jdgkU8/nBQvf8/oidMI9$dCq610;)V

    :cond_3
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_onYearChanged:LvUK9P3/jdgkU8/nBQvf8/oidMI9$xQOeV4;

    if-eqz v0, :cond_4

    iget-object v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    invoke-static {v1, v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$1000(LvUK9P3/jdgkU8/nBQvf8/oidMI9;LvUK9P3/jdgkU8/nBQvf8/oidMI9$xQOeV4;)V

    :cond_4
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->title:Ljava/lang/String;

    if-eqz v0, :cond_5

    iget-object v1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->access$1100(LvUK9P3/jdgkU8/nBQvf8/oidMI9;Ljava/lang/String;)V

    :cond_5
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthPickerDialog:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    return-object v0

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "DDtJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "DDt4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "DDtw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "DDt1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public dMSuW7(LvUK9P3/jdgkU8/nBQvf8/oidMI9$xQOeV4;)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_onYearChanged:LvUK9P3/jdgkU8/nBQvf8/oidMI9$xQOeV4;

    return-object p0
.end method

.method public iada07()LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthOnly:Z

    if-eqz v0, :cond_1

    sget-object v0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->TAG:Ljava/lang/String;

    const-string v1, "DDtz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthOnly:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->yearOnly:Z

    return-object p0
.end method

.method public lF8wH2(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    return-object p0
.end method

.method public setMonthAndYearRange(IIII)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_2

    const/16 v0, 0xb

    if-gt p1, v0, :cond_2

    if-ltz p2, :cond_2

    if-gt p2, v0, :cond_2

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    if-gt p3, p4, :cond_1

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    iput p4, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    return-object p0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "DDtW"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "DDtU"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setMonthRange(II)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    const/16 v0, 0xb

    if-gt p1, v0, :cond_1

    if-ltz p2, :cond_1

    if-gt p2, v0, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    return-object p0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "DDtf"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setTitle(Ljava/lang/String;)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->title:Ljava/lang/String;

    return-object p0
.end method

.method public setYearRange(II)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-gt p1, p2, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxYear:I

    return-object p0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "DDtG"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public tPu8w0(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_maxMonth:I

    return-object p0
.end method

.method public u96j91(LvUK9P3/jdgkU8/nBQvf8/oidMI9$dCq610;)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_onMonthChanged:LvUK9P3/jdgkU8/nBQvf8/oidMI9$dCq610;

    return-object p0
.end method

.method public vlzbx4(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedMonth:I

    return-object p0
.end method

.method public wtgUY3(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minYear:I

    return-object p0
.end method

.method public xH8gA7(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    const/16 v0, 0xb

    if-gt p1, v0, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_minMonth:I

    return-object p0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DDtR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public ywgJ52()LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->yearOnly:Z

    if-eqz v0, :cond_1

    sget-object v0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->TAG:Ljava/lang/String;

    const-string v1, "DDtZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->yearOnly:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->monthOnly:Z

    return-object p0
.end method

.method public z9HJt0(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->_activatedYear:I

    return-object p0
.end method
