.class public LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;
.super LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;


# instance fields
.field private activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    return-void
.end method


# virtual methods
.method public getActiveLoan()LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    return-object v0
.end method

.method public getEventType()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x2728

    return v0
.end method

.method public setActiveLoan(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    return-void
.end method
