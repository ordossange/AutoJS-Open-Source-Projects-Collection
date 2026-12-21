.class public final LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/pSurk4/fT7l43/op2iD5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "cEE2p5"
.end annotation


# instance fields
.field animationID:I

.field backgroundViewColor:I

.field backgroundWindowColor:I

.field circleProgressBarBackgroundWidth:I

.field circleProgressBarWidth:I

.field cornerRadius:F

.field horizontalProgressBarHeight:I

.field private mContext:Landroid/content/Context;

.field progressColor:I

.field progressCornerRadius:F

.field progressbarBackgroundColor:I

.field strokeColor:I

.field strokeWidth:F

.field style:I

.field textColor:I

.field windowFullscreen:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->mContext:Landroid/content/Context;

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->backgroundWindowColor:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v1, LvUK9P3/pSurk4/fT7l43/R$color;->mn_colorDialogViewBg:I

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->backgroundViewColor:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v1, LvUK9P3/pSurk4/fT7l43/R$color;->mn_colorDialogTrans:I

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->strokeColor:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v1, LvUK9P3/pSurk4/fT7l43/R$color;->mn_colorDialogTextColor:I

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->textColor:I

    const/high16 p1, 0x40c00000    # 6.0f

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->cornerRadius:F

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->strokeWidth:F

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v1, LvUK9P3/pSurk4/fT7l43/R$color;->mn_colorDialogProgressBarBgColor:I

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressbarBackgroundColor:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v1, LvUK9P3/pSurk4/fT7l43/R$color;->mn_colorDialogProgressBarProgressColor:I

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressColor:I

    const/high16 p1, 0x40000000    # 2.0f

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressCornerRadius:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->style:I

    const/4 p1, 0x3

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->circleProgressBarWidth:I

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->circleProgressBarBackgroundWidth:I

    const/4 p1, 0x4

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->horizontalProgressBarHeight:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->animationID:I

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->windowFullscreen:Z

    return-void
.end method


# virtual methods
.method public build()LvUK9P3/pSurk4/fT7l43/op2iD5;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/pSurk4/fT7l43/op2iD5;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1, p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;-><init>(Landroid/content/Context;LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;)V

    return-object v0
.end method

.method public isWindowFullscreen(Z)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->windowFullscreen:Z

    return-object p0
.end method

.method public setAnimationID(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->animationID:I

    return-object p0
.end method

.method public setBackgroundViewColor(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->backgroundViewColor:I

    return-object p0
.end method

.method public setBackgroundWindowColor(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->backgroundWindowColor:I

    return-object p0
.end method

.method public setCircleProgressBarBackgroundWidth(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->circleProgressBarBackgroundWidth:I

    return-object p0
.end method

.method public setCircleProgressBarWidth(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->circleProgressBarWidth:I

    return-object p0
.end method

.method public setCornerRadius(F)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->cornerRadius:F

    return-object p0
.end method

.method public setHorizontalProgressBarHeight(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->horizontalProgressBarHeight:I

    return-object p0
.end method

.method public setProgressColor(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressColor:I

    return-object p0
.end method

.method public setProgressCornerRadius(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-float p1, p1

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressCornerRadius:F

    return-object p0
.end method

.method public setProgressbarBackgroundColor(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressbarBackgroundColor:I

    return-object p0
.end method

.method public setStrokeColor(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->strokeColor:I

    return-object p0
.end method

.method public setStrokeWidth(F)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->strokeWidth:F

    return-object p0
.end method

.method public setStyle(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->style:I

    return-object p0
.end method

.method public setTextColor(I)LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->textColor:I

    return-object p0
.end method
