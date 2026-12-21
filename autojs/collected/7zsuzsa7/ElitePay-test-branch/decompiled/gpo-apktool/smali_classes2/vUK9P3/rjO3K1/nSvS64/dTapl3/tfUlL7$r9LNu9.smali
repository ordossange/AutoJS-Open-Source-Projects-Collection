.class public final LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "r9LNu9"
.end annotation


# instance fields
.field private final ecBlocks:[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;

.field private final ecCodewordsPerBlock:I


# direct methods
.method varargs constructor <init>(I[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->ecCodewordsPerBlock:I

    iput-object p2, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->ecBlocks:[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;

    return-void
.end method


# virtual methods
.method public getECBlocks()[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->ecBlocks:[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;

    return-object v0
.end method

.method public getECCodewordsPerBlock()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->ecCodewordsPerBlock:I

    return v0
.end method

.method public getNumBlocks()I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->ecBlocks:[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-lt v2, v1, :cond_1

    return v3

    :cond_1
    aget-object v4, v0, v2

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->getCount()I

    move-result v4

    add-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public getTotalECCodewords()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->ecCodewordsPerBlock:I

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getNumBlocks()I

    move-result v1

    mul-int/2addr v0, v1

    return v0
.end method
