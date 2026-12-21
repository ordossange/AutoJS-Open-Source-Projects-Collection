.class public final LvUK9P3/ybNBA8/fGRBV0/nB92k1;
.super Landroid/os/Handler;


# static fields
.field public static final WHAT_INVALIDATE_LOOP_VIEW:I = 0x3e8

.field public static final WHAT_ITEM_SELECTED:I = 0xbb8

.field public static final WHAT_SMOOTH_SCROLL:I = 0x7d0


# instance fields
.field private final wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;


# direct methods
.method public constructor <init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, LvUK9P3/ybNBA8/fGRBV0/nB92k1;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p1, p1, Landroid/os/Message;->what:I

    const/16 v0, 0x3e8

    if-eq p1, v0, :cond_3

    const/16 v0, 0x7d0

    if-eq p1, v0, :cond_2

    const/16 v0, 0xbb8

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/ybNBA8/fGRBV0/nB92k1;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->onItemSelected()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/ybNBA8/fGRBV0/nB92k1;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    sget-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;->FLING:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->smoothScroll(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/ybNBA8/fGRBV0/nB92k1;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->invalidate()V

    :goto_1
    return-void
.end method
