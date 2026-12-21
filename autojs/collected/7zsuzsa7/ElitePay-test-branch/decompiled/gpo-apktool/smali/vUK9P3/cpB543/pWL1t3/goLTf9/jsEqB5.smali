.class public LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;
    }
.end annotation


# instance fields
.field private mHandler:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Looper;LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;->mHandler:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;->mHandler:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;->mHandler:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;->handleMsg(Landroid/os/Message;)V

    :cond_1
    return-void
.end method
