.class public final LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "gRIvL7"
.end annotation


# instance fields
.field private final count:I

.field private final dataCodewords:I


# direct methods
.method constructor <init>(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->count:I

    iput p2, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->dataCodewords:I

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->count:I

    return v0
.end method

.method public getDataCodewords()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->dataCodewords:I

    return v0
.end method
