.class public final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;
.super Ljava/lang/Object;
.source "InactivityTimer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;,
        LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;
    }
.end annotation


# static fields
.field private static final INACTIVITY_DELAY_MS:J = 0x493e0L

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private inactivityTask:Landroid/os/AsyncTask;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/AsyncTask<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final powerStatusReceiver:Landroid/content/BroadcastReceiver;

.field private registered:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDxo"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 46
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->activity:Landroid/app/Activity;

    .line 48
    new-instance p1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$1;)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->powerStatusReceiver:Landroid/content/BroadcastReceiver;

    const/4 p1, 0x0

    .line 49
    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->registered:Z

    .line 50
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->onActivity()V

    return-void
.end method

.method static synthetic access$200(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 35
    :goto_0
    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->cancel()V

    return-void
.end method

.method static synthetic access$300()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 35
    :goto_0
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$400(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)Landroid/app/Activity;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 35
    :goto_0
    iget-object p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method private declared-synchronized cancel()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 83
    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->inactivityTask:Landroid/os/AsyncTask;

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    .line 85
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    const/4 v0, 0x0

    .line 86
    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->inactivityTask:Landroid/os/AsyncTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    :cond_1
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
.method public declared-synchronized onActivity()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 56
    :try_start_0
    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->cancel()V

    .line 57
    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$1;)V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->inactivityTask:Landroid/os/AsyncTask;

    const/4 v1, 0x0

    .line 58
    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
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

.method public declared-synchronized onPause()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 62
    :try_start_0
    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->cancel()V

    .line 63
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->registered:Z

    if-eqz v0, :cond_1

    .line 64
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->activity:Landroid/app/Activity;

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->powerStatusReceiver:Landroid/content/BroadcastReceiver;

    invoke-static {v0, v1}, Lucu082/mj6HR6/nrIo57;->unregisterReceiver(Ljava/lang/Object;Landroid/content/BroadcastReceiver;)V

    const/4 v0, 0x0

    .line 65
    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->registered:Z

    goto :goto_1

    .line 67
    :cond_1
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->TAG:Ljava/lang/String;

    const-string v1, "PowerStatusReceiver was never registered?"

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    :goto_1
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

.method public declared-synchronized onResume()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 72
    :try_start_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->registered:Z

    if-eqz v0, :cond_1

    .line 73
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->TAG:Ljava/lang/String;

    const-string v1, "PowerStatusReceiver was already registered?"

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 75
    :cond_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->activity:Landroid/app/Activity;

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->powerStatusReceiver:Landroid/content/BroadcastReceiver;

    new-instance v2, Landroid/content/IntentFilter;

    const-string v3, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v2}, Lucu082/mj6HR6/nrIo57;->registerReceiver(Ljava/lang/Object;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    const/4 v0, 0x1

    .line 77
    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->registered:Z

    .line 79
    :goto_1
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->onActivity()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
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

.method public shutdown()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 91
    :goto_0
    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->cancel()V

    return-void
.end method
