.class final LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/hardware/Camera$AutoFocusCallback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;
    }
.end annotation


# static fields
.field private static final AUTO_FOCUS_INTERVAL_MS:J = 0x3e8L

.field private static final FOCUS_MODES_CALLING_AF:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final camera:Landroid/hardware/Camera;

.field private focusing:Z

.field private outstandingTask:Landroid/os/AsyncTask;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/AsyncTask<",
            "***>;"
        }
    .end annotation
.end field

.field private stopped:Z

.field private final useAutoFocus:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDTJ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->FOCUS_MODES_CALLING_AF:Ljava/util/Collection;

    const-string v1, "DDT4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    const-string v1, "DDTw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method constructor <init>(Landroid/hardware/Camera;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->camera:Landroid/hardware/Camera;

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->useAutoFocus:Z

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->start()V

    return-void
.end method

.method private declared-synchronized autoFocusAgainLater()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->stopped:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->outstandingTask:Landroid/os/AsyncTask;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;-><init>(LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    :try_start_1
    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->outstandingTask:Landroid/os/AsyncTask;
    :try_end_1
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_2
    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->TAG:Ljava/lang/String;

    const-string v2, "Could not request auto focus"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    :goto_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method private declared-synchronized cancelOutstandingTask()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->outstandingTask:Landroid/os/AsyncTask;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/os/AsyncTask;->getStatus()Landroid/os/AsyncTask$Status;

    move-result-object v0

    sget-object v1, Landroid/os/AsyncTask$Status;->FINISHED:Landroid/os/AsyncTask$Status;

    if-eq v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->outstandingTask:Landroid/os/AsyncTask;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->outstandingTask:Landroid/os/AsyncTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method


# virtual methods
.method public declared-synchronized onAutoFocus(ZLandroid/hardware/Camera;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    const/4 p1, 0x0

    :try_start_0
    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->focusing:Z

    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->autoFocusAgainLater()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method declared-synchronized start()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->useAutoFocus:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->outstandingTask:Landroid/os/AsyncTask;

    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->stopped:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->focusing:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    :try_start_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->camera:Landroid/hardware/Camera;

    invoke-virtual {v0, p0}, Landroid/hardware/Camera;->autoFocus(Landroid/hardware/Camera$AutoFocusCallback;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->focusing:Z
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_2
    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->TAG:Ljava/lang/String;

    const-string v2, "Unexpected exception while focusing"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->autoFocusAgainLater()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    :goto_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method declared-synchronized stop()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->stopped:Z

    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->useAutoFocus:Z

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->cancelOutstandingTask()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->camera:Landroid/hardware/Camera;

    invoke-virtual {v0}, Landroid/hardware/Camera;->cancelAutoFocus()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_2
    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->TAG:Ljava/lang/String;

    const-string v2, "Unexpected exception while cancelling focusing"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    :goto_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method
