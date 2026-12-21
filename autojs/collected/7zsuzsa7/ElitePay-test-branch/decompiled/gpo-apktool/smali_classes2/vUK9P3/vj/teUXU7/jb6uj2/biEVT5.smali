.class public LvUK9P3/vj/teUXU7/jb6uj2/biEVT5;
.super LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;


# instance fields
.field private amount:F


# direct methods
.method public constructor <init>(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;-><init>()V

    iput p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/biEVT5;->amount:F

    return-void
.end method


# virtual methods
.method public getAmount()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/biEVT5;->amount:F

    return v0
.end method

.method public getEventType()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x271b

    return v0
.end method

.method public vWi0g9(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-float p1, p1

    iput p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/biEVT5;->amount:F

    return-void
.end method
