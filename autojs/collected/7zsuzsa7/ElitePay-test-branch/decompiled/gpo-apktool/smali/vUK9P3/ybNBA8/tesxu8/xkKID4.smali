.class public final LvUK9P3/ybNBA8/tesxu8/xkKID4;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;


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
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    iput-object p1, p0, LvUK9P3/ybNBA8/tesxu8/xkKID4;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    return-void
.end method


# virtual methods
.method public final onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/ybNBA8/tesxu8/xkKID4;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {p1, p4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->scrollBy(F)V

    const/4 p1, 0x1

    return p1
.end method
