.class public LvUK9P3/vj/teUXU7/jb6uj2/sJW915;
.super LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;


# instance fields
.field private refreshHomePageName:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;-><init>()V

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/sJW915;->refreshHomePageName:Z

    return-void
.end method


# virtual methods
.method public getEventType()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x271e

    return v0
.end method

.method public isRefreshHomePageName()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/sJW915;->refreshHomePageName:Z

    return v0
.end method

.method public setRefreshHomePageName(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/sJW915;->refreshHomePageName:Z

    return-void
.end method
