.class public LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/ybNBA8/nrbxh9/r5A1b2;


# instance fields
.field private maxValue:I

.field private minValue:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->minValue:I

    iput p2, p0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->maxValue:I

    return-void
.end method


# virtual methods
.method public getItem(I)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->getItemsCount()I

    move-result v0

    if-ge p1, v0, :cond_1

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->minValue:I

    add-int/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public getItemsCount()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->maxValue:I

    iget v1, p0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->minValue:I

    sub-int/2addr v0, v1

    add-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;->minValue:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    sub-int/2addr p1, v0

    return p1

    :catch_0
    const/4 p1, -0x1

    return p1
.end method
