.class public final LvUK9P3/ybNBA8/fGRBV0/o4Am16;
.super Ljava/util/TimerTask;


# instance fields
.field private offset:I

.field private realOffset:I

.field private realTotalOffset:I

.field private final wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;


# direct methods
.method public constructor <init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    iput-object p1, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    iput p2, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->offset:I

    const p1, 0x7fffffff

    iput p1, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realTotalOffset:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realTotalOffset:I

    const v1, 0x7fffffff

    if-ne v0, v1, :cond_1

    iget v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->offset:I

    iput v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realTotalOffset:I

    :cond_1
    iget v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realTotalOffset:I

    int-to-float v1, v0

    const v2, 0x3dcccccd    # 0.1f

    mul-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    const/4 v2, 0x1

    if-nez v1, :cond_3

    if-gez v0, :cond_2

    const/4 v1, -0x1

    iput v1, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    goto :goto_1

    :cond_2
    iput v2, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    :cond_3
    :goto_1
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    const/16 v1, 0xbb8

    if-gt v0, v2, :cond_4

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->cancelFuture()V

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getHandler()Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    goto :goto_2

    :cond_4
    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getTotalScrollY()F

    move-result v3

    iget v4, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    int-to-float v4, v4

    add-float/2addr v3, v4

    invoke-virtual {v0, v3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTotalScrollY(F)V

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop()Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getItemHeight()F

    move-result v0

    iget-object v3, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getInitPosition()I

    move-result v3

    neg-int v3, v3

    int-to-float v3, v3

    mul-float/2addr v3, v0

    iget-object v4, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getItemsCount()I

    move-result v4

    sub-int/2addr v4, v2

    iget-object v2, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getInitPosition()I

    move-result v2

    sub-int/2addr v4, v2

    int-to-float v2, v4

    mul-float/2addr v2, v0

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getTotalScrollY()F

    move-result v0

    cmpg-float v0, v0, v3

    if-lez v0, :cond_5

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getTotalScrollY()F

    move-result v0

    cmpl-float v0, v0, v2

    if-ltz v0, :cond_6

    :cond_5
    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getTotalScrollY()F

    move-result v2

    iget v3, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    int-to-float v3, v3

    sub-float/2addr v2, v3

    invoke-virtual {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setTotalScrollY(F)V

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->cancelFuture()V

    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getHandler()Landroid/os/Handler;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void

    :cond_6
    iget-object v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->wheelView:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getHandler()Landroid/os/Handler;

    move-result-object v0

    const/16 v1, 0x3e8

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    iget v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realTotalOffset:I

    iget v1, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realOffset:I

    sub-int/2addr v0, v1

    iput v0, p0, LvUK9P3/ybNBA8/fGRBV0/o4Am16;->realTotalOffset:I

    :goto_2
    return-void
.end method
