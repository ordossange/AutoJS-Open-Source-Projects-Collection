.class public LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "mipTO2"
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;


# direct methods
.method public constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public animSpinner(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(I)Landroid/animation/ValueAnimator;

    return-object p0
.end method

.method public finishTwoLevel()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevelFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-interface {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    const/4 v1, 0x0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    invoke-virtual {p0, v1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->moveSpinner(IZ)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(I)Landroid/animation/ValueAnimator;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFloorDuration:I

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    :cond_2
    :goto_1
    return-object p0
.end method

.method public getRefreshContent()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mRefreshContent:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;

    return-object v0
.end method

.method public getRefreshLayout()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    return-object v0
.end method

.method public moveSpinner(IZ)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->moveSpinner(IZ)V

    return-object p0
.end method

.method public requestDefaultHeaderTranslationContent(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mManualHeaderTranslationContent:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mManualHeaderTranslationContent:Z

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableHeaderTranslationContent:Z

    :cond_1
    return-object p0
.end method

.method public requestDrawBackgroundForFooter(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mPaint:Landroid/graphics/Paint;

    if-nez v0, :cond_1

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mPaint:Landroid/graphics/Paint;

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterBackgroundColor:I

    return-object p0
.end method

.method public requestDrawBackgroundForHeader(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mPaint:Landroid/graphics/Paint;

    if-nez v0, :cond_1

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mPaint:Landroid/graphics/Paint;

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderBackgroundColor:I

    return-object p0
.end method

.method public requestFloorDuration(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFloorDuration:I

    return-object p0
.end method

.method public requestNeedTouchEventWhenLoading(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterNeedTouchEventWhenLoading:Z

    return-object p0
.end method

.method public requestNeedTouchEventWhenRefreshing(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-boolean p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderNeedTouchEventWhenRefreshing:Z

    return-object p0
.end method

.method public requestRemeasureHeightForFooter()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeightStatus:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;->notified:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeightStatus:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;->unNotify()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    move-result-object v1

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeightStatus:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    :cond_1
    return-object p0
.end method

.method public requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeightStatus:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    iget-boolean v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;->notified:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeightStatus:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;->unNotify()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    move-result-object v1

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mHeaderHeightStatus:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/qID660;

    :cond_1
    return-object p0
.end method

.method public setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$15;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_1

    :pswitch_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevelFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->TwoLevelReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_3
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Loading:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne p1, v0, :cond_d

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_4
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    if-ne p1, v0, :cond_d

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_5
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setStateLoading()V

    goto/16 :goto_1

    :pswitch_6
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setStateRefreshing()V

    goto/16 :goto_1

    :pswitch_7
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableLoadMore()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->LoadReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_8
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableRefresh()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_9
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableRefresh()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToTwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToTwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_a
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableLoadMore()Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_5

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    if-nez p1, :cond_5

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterNoMoreData:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-nez p1, :cond_5

    :cond_4
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :cond_5
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_b
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_6

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableRefresh()Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :cond_6
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_c
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableLoadMore()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_8

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterNoMoreData:Z

    if-eqz p1, :cond_7

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-nez p1, :cond_8

    :cond_7
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->resetStatus()V

    goto/16 :goto_1

    :cond_8
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto/16 :goto_1

    :pswitch_d
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_9

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableRefresh()Z

    move-result p1

    if-eqz p1, :cond_9

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->resetStatus()V

    goto :goto_1

    :cond_9
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownCanceled:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_1

    :pswitch_e
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableLoadMore()Z

    move-result p1

    if-eqz p1, :cond_b

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_b

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->finishing:Z

    if-nez p1, :cond_b

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterNoMoreData:Z

    if-eqz p1, :cond_a

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mEnableFooterFollowWhenLoadFinished:Z

    if-nez p1, :cond_b

    :cond_a
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_1

    :cond_b
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullUpToLoad:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_1

    :pswitch_f
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mState:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    iget-boolean p1, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->opening:Z

    if-nez p1, :cond_c

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->isEnableRefresh()Z

    move-result p1

    if-eqz p1, :cond_c

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_1

    :cond_c
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setViceState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    goto :goto_1

    :pswitch_10
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->resetStatus()V

    :cond_d
    :goto_1
    const/4 p1, 0x0

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public startTwoLevel(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_2

    new-instance p1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2$1;

    invoke-direct {p1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->getMeasuredHeight()I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->animSpinner(I)Landroid/animation/ValueAnimator;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    if-ne v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFloorDuration:I

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->animSpinner(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    move-result-object p1

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$mipTO2;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->notifyStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V

    :cond_3
    :goto_1
    return-object p0
.end method
