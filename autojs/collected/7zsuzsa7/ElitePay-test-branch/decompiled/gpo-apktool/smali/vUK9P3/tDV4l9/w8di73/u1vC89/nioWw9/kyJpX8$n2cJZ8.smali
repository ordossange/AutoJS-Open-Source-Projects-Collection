.class public final synthetic LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$n2cJZ8;
.super Ljava/lang/Object;


# annotations
.annotation runtime Lkotlin/Metadata;
    bv = {
        0x1,
        0x0,
        0x3
    }
    k = 0x3
    mv = {
        0x1,
        0x1,
        0xd
    }
.end annotation


# static fields
.field public static final synthetic $EnumSwitchMapping$0:[I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/tDV4l9/dYbz07/thAGC1;->values()[LvUK9P3/tDV4l9/dYbz07/thAGC1;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$n2cJZ8;->$EnumSwitchMapping$0:[I

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/thAGC1;->BACK:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/dYbz07/thAGC1;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/thAGC1;->FRONT:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/dYbz07/thAGC1;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1

    return-void
.end method
