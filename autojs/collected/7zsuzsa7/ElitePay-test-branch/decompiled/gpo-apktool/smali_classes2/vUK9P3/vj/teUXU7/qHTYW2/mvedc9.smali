.class public LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;
.super Ljava/lang/Object;


# static fields
.field private static mInstance:LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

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

.method public static getInstance()LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;->mInstance:LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;

    if-nez v0, :cond_2

    const-class v0, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;

    monitor-enter v0

    :try_start_0
    sget-object v1, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;->mInstance:LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;-><init>()V

    sput-object v1, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;->mInstance:LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;

    :cond_1
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    :goto_1
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;->mInstance:LvUK9P3/vj/teUXU7/qHTYW2/mvedc9;

    return-object v0
.end method
