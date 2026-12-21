.class enum LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7$8;
.super LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4000
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;-><init>(Ljava/lang/String;ILvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;)V

    return-void
.end method


# virtual methods
.method isMasked(II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    add-int v0, p1, p2

    mul-int/2addr p1, p2

    rem-int/lit8 p1, p1, 0x3

    add-int/2addr v0, p1

    const/4 p1, 0x1

    and-int/lit8 p2, v0, 0x1

    if-nez p2, :cond_1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method
