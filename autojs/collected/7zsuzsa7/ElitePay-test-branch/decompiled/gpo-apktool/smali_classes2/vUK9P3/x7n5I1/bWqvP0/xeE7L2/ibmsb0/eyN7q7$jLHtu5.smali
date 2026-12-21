.class public LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xc
    name = "jLHtu5"
.end annotation


# instance fields
.field private mProgressHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;


# direct methods
.method public constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;Landroid/os/Looper;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;->mProgressHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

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
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;->mProgressHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

    invoke-virtual {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;->handleMessage(Landroid/os/Message;)V

    return-void
.end method
