.class public LvUK9P3/v6Lhm3/qp12q6/zQOAa7/hkX8j1;
.super Ljava/lang/Object;


# static fields
.field private static final INVALID:I = -0x1


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static lRxdl5(IZ)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x50

    if-eq p0, v0, :cond_1

    const/4 p0, -0x1

    return p0

    :cond_1
    if-eqz p1, :cond_2

    sget p0, LvUK9P3/v6Lhm3/qp12q6/R$anim;->pickerview_slide_in_bottom:I

    goto :goto_1

    :cond_2
    sget p0, LvUK9P3/v6Lhm3/qp12q6/R$anim;->pickerview_slide_out_bottom:I

    :goto_1
    return p0
.end method
