.class public LvUK9P3/vj/teUXU7/jb6uj2/aq3d41;
.super LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;


# instance fields
.field private content:Ljava/lang/String;

.field private pos:I


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;-><init>()V

    iput p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/aq3d41;->pos:I

    iput-object p2, p0, LvUK9P3/vj/teUXU7/jb6uj2/aq3d41;->content:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getContent()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/aq3d41;->content:Ljava/lang/String;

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
    const/16 v0, 0x2714

    return v0
.end method

.method public getPos()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/aq3d41;->pos:I

    return v0
.end method
