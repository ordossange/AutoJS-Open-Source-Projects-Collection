.class public final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;
.super Landroid/os/Handler;
.source "CaptureActivityHandler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

.field private final cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

.field private final decodeThread:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

.field private state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDxn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 50
    :goto_0
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 51
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    .line 52
    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

    new-instance v1, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/dkhtZ8;

    .line 53
    invoke-virtual {p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getViewfinderView()LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    move-result-object v2

    invoke-direct {v1, v2}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/dkhtZ8;-><init>(LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;)V

    invoke-direct {v0, p1, v1}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Lcom/google/zxing/ResultPointCallback;)V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->decodeThread:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

    .line 54
    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->start()V

    .line 55
    sget-object p1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;->SUCCESS:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    .line 58
    iput-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    .line 59
    invoke-virtual {p2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->startPreview()V

    .line 60
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->restartPreviewAndDecode()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 65
    :goto_0
    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_4

    const/4 v1, 0x3

    if-eq v0, v1, :cond_3

    const/4 v1, 0x6

    if-eq v0, v1, :cond_2

    const/4 v1, 0x7

    if-eq v0, v1, :cond_1

    goto :goto_1

    .line 85
    :cond_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Landroid/content/Intent;

    const/4 v1, -0x1

    invoke-virtual {v0, v1, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->setResult(ILandroid/content/Intent;)V

    .line 86
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-virtual {p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->finish()V

    goto :goto_1

    .line 68
    :cond_2
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->restartPreviewAndDecode()V

    goto :goto_1

    .line 72
    :cond_3
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;->SUCCESS:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    .line 73
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/google/zxing/Result;

    invoke-virtual {v0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handleDecode(Lcom/google/zxing/Result;)V

    goto :goto_1

    .line 79
    :cond_4
    sget-object p1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;->PREVIEW:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    .line 80
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->decodeThread:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->getHandler()Landroid/os/Handler;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestPreviewFrame(Landroid/os/Handler;I)V

    :goto_1
    return-void
.end method

.method public quitSynchronously()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 94
    :goto_0
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;->DONE:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    .line 95
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->stopPreview()V

    .line 96
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->decodeThread:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->getHandler()Landroid/os/Handler;

    move-result-object v0

    const/4 v1, 0x5

    invoke-static {v0, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;I)Landroid/os/Message;

    move-result-object v0

    .line 97
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 101
    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->decodeThread:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

    const-wide/16 v1, 0x1f4

    invoke-virtual {v0, v1, v2}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x3

    .line 107
    invoke-virtual {p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->removeMessages(I)V

    const/4 v0, 0x2

    .line 108
    invoke-virtual {p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->removeMessages(I)V

    return-void
.end method

.method public restartPreviewAndDecode()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 112
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;->SUCCESS:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    if-ne v0, v1, :cond_1

    .line 113
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;->PREVIEW:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->state:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5$jpMvr1;

    .line 114
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->decodeThread:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;

    invoke-virtual {v1}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->getHandler()Landroid/os/Handler;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestPreviewFrame(Landroid/os/Handler;I)V

    .line 116
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->drawViewfinder()V

    :cond_1
    return-void
.end method
