.class public LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;
.super Ljava/lang/Object;


# static fields
.field private static instance:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;


# instance fields
.field private mArgs:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->mArgs:Ljava/util/HashMap;

    return-void
.end method

.method public static declared-synchronized vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    monitor-enter v0

    :try_start_0
    sget-object v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->instance:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;-><init>()V

    sput-object v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->instance:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    :cond_1
    sget-object v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->instance:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method


# virtual methods
.method public final clear()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->mArgs:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void
.end method

.method public final getString(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Ljava/lang/String;

    if-eqz v0, :cond_1

    check-cast p1, Ljava/lang/String;

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1
.end method

.method public final getValue(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->mArgs:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final put(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->mArgs:Ljava/util/HashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final remove(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->mArgs:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
