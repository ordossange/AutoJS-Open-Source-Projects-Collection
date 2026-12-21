.class public final LvUK9P3/tDV4l9/w8di73/eDbGV9;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/tDV4l9/w8di73/eDbGV9$zF51s4;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "LvUK9P3/tDV4l9/w8di73/eDbGV9;",
        "Landroid/os/Handler;",
        "Landroid/os/HandlerThread;",
        "thread",
        "<init>",
        "(Landroid/os/HandlerThread;)V",
        "zF51s4",
        "camerakit_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# static fields
.field public static final Companion:LvUK9P3/tDV4l9/w8di73/eDbGV9$zF51s4;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/tDV4l9/w8di73/eDbGV9$zF51s4;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LvUK9P3/tDV4l9/w8di73/eDbGV9$zF51s4;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LvUK9P3/tDV4l9/w8di73/eDbGV9;->Companion:LvUK9P3/tDV4l9/w8di73/eDbGV9$zF51s4;

    return-void
.end method

.method private constructor <init>(Landroid/os/HandlerThread;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sget-object v0, LvUK9P3/tDV4l9/w8di73/eDbGV9$1;->INSTANCE:LvUK9P3/tDV4l9/w8di73/eDbGV9$1;

    check-cast v0, Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-virtual {p1, v0}, Landroid/os/HandlerThread;->setUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/HandlerThread;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/tDV4l9/w8di73/eDbGV9;-><init>(Landroid/os/HandlerThread;)V

    return-void
.end method
