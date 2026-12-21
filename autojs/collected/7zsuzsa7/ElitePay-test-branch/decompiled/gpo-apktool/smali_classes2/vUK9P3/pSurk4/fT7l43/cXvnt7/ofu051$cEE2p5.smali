.class public LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "cEE2p5"
.end annotation


# instance fields
.field private mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;-><init>(LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$1;)V

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    return-void
.end method


# virtual methods
.method public build()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    return-object v0
.end method

.method public isCancelable(Z)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput-boolean p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cancelable:Z

    return-object p0
.end method

.method public isCanceledOnTouchOutside(Z)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput-boolean p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->canceledOnTouchOutside:Z

    return-object p0
.end method

.method public isWindowFullscreen(Z)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput-boolean p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->windowFullscreen:Z

    return-object p0
.end method

.method public setAnimationID(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->animationID:I

    return-object p0
.end method

.method public setBackgroundViewColor(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundViewColor:I

    return-object p0
.end method

.method public setBackgroundWindowColor(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundWindowColor:I

    return-object p0
.end method

.method public setCornerRadius(F)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cornerRadius:F

    return-object p0
.end method

.method public setImgWidthAndHeight(II)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgWidth:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p2, p1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgHeight:I

    return-object p0
.end method

.method public setMinWidthAndHeight(II)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minWidth:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p2, p1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minHeight:I

    return-object p0
.end method

.method public setOnDialogDismissListener(LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput-object p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

    return-object p0
.end method

.method public setPadding(IIII)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingLeft:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p2, p1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingTop:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p3, p1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingRight:I

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p4, p1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingBottom:I

    return-object p0
.end method

.method public setProgressColor(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressColor:I

    return-object p0
.end method

.method public setProgressRimColor(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressRimColor:I

    return-object p0
.end method

.method public setProgressRimWidth(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressRimWidth:I

    return-object p0
.end method

.method public setProgressSize(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    int-to-float p1, p1

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressSize:F

    return-object p0
.end method

.method public setProgressWidth(F)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressWidth:F

    return-object p0
.end method

.method public setStrokeColor(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeColor:I

    return-object p0
.end method

.method public setStrokeWidth(F)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeWidth:F

    return-object p0
.end method

.method public setTextColor(I)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textColor:I

    return-object p0
.end method

.method public setTextSize(F)LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iput p1, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textSize:F

    return-object p0
.end method
