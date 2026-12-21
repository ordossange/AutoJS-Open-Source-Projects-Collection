.class public LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;
.super Ljava/lang/Object;


# instance fields
.field private creditsBalance:D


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


# virtual methods
.method public getCreditsBalance()D
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->creditsBalance:D

    return-wide v0
.end method

.method public setCreditsBalance(D)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->creditsBalance:D

    return-void
.end method
