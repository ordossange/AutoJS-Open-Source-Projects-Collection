.class public LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;
.super LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;


# instance fields
.field private endTime:Ljava/lang/String;

.field private startTime:Ljava/lang/String;

.field private transactionType:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->transactionType:Ljava/lang/String;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->startTime:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->endTime:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getEndTime()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->endTime:Ljava/lang/String;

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
    const/16 v0, 0x2727

    return v0
.end method

.method public getStartTime()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->startTime:Ljava/lang/String;

    return-object v0
.end method

.method public getTransactionType()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->transactionType:Ljava/lang/String;

    return-object v0
.end method

.method public setEndTime(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->endTime:Ljava/lang/String;

    return-void
.end method

.method public setStartTime(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->startTime:Ljava/lang/String;

    return-void
.end method

.method public setTransactionType(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->transactionType:Ljava/lang/String;

    return-void
.end method
