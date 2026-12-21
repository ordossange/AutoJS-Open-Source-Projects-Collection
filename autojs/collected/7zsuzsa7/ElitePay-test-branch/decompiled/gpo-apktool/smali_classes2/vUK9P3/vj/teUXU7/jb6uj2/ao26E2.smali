.class public LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;
.super LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;


# instance fields
.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;->type:Ljava/lang/String;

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
    const/16 v0, 0x271f

    return v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;->type:Ljava/lang/String;

    return-object v0
.end method

.method public setType(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;->type:Ljava/lang/String;

    return-void
.end method
