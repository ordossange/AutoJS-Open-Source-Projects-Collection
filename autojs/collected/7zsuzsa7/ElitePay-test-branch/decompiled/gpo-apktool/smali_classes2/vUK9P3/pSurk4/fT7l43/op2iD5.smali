.class public LvUK9P3/pSurk4/fT7l43/op2iD5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;
    }
.end annotation


# static fields
.field public static final MProgressBarDialogStyle_Circle:I = 0x1

.field public static final MProgressBarDialogStyle_Horizontal:I


# instance fields
.field private circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

.field private dialog_view_bg:Landroid/widget/RelativeLayout;

.field private dialog_window_background:Landroid/widget/RelativeLayout;

.field private horizontalProgressBar:Landroid/widget/ProgressBar;

.field private mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

.field private mContext:Landroid/content/Context;

.field private mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

.field private mDuration:J

.field private tvShow:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    invoke-direct {v0, p1}, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/op2iD5;-><init>(Landroid/content/Context;LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x12c

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDuration:J

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iput-object p2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    if-nez p2, :cond_1

    new-instance p1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget-object p2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    invoke-direct {p1, p2}, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    :cond_1
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->lV1wY7()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/pSurk4/fT7l43/op2iD5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->jlsl17()V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/pSurk4/fT7l43/op2iD5;)Landroid/widget/ProgressBar;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    return-object p0
.end method

.method private ilIvy9()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1}, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    :cond_1
    return-void
.end method

.method private jlsl17()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_window_background:Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_view_bg:Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->tvShow:Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    return-void
.end method

.method private lV1wY7()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->ilIvy9()V

    :try_start_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v1, LvUK9P3/pSurk4/fT7l43/R$layout;->mn_progress_bar_dialog_layout:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    new-instance v1, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    sget v3, LvUK9P3/pSurk4/fT7l43/R$style;->MNCustomDialog:I

    invoke-direct {v1, v2, v3}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;-><init>(Landroid/content/Context;I)V

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v1, v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setContentView(Landroid/view/View;)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget-boolean v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->windowFullscreen:Z

    invoke-virtual {v1, v2}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->initStatusBar(Z)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    new-instance v2, LvUK9P3/pSurk4/fT7l43/op2iD5$1;

    invoke-direct {v2, p0}, LvUK9P3/pSurk4/fT7l43/op2iD5$1;-><init>(LvUK9P3/pSurk4/fT7l43/op2iD5;)V

    invoke-virtual {v1, v2}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->dialog_window_background:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_window_background:Landroid/widget/RelativeLayout;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->dialog_view_bg:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->tvShow:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->tvShow:Landroid/widget/TextView;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->horizontalProgressBar:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ProgressBar;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->circularProgressBar:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setSecondaryProgress(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setProgress(F)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->tvShow:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->pFpp51()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_1
    return-void
.end method

.method private pFpp51()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    if-eqz v0, :cond_1

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->animationID:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->animationID:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_window_background:Landroid/widget/RelativeLayout;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->backgroundWindowColor:I

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->tvShow:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->textColor:I

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_view_bg:Landroid/widget/RelativeLayout;

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->backgroundViewColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->strokeWidth:F

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->strokeColor:I

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->cornerRadius:F

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->dialog_view_bg:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressbarBackgroundColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressCornerRadius:F

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressbarBackgroundColor:I

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v3, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v3, v3, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressCornerRadius:F

    invoke-static {v2, v3}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    new-instance v2, Landroid/graphics/drawable/ClipDrawable;

    const/4 v3, 0x3

    const/4 v4, 0x1

    invoke-direct {v2, v1, v3, v4}, Landroid/graphics/drawable/ClipDrawable;-><init>(Landroid/graphics/drawable/Drawable;II)V

    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iget-object v5, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v5, v5, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressColor:I

    invoke-virtual {v1, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v5, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v6, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v6, v6, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressCornerRadius:F

    invoke-static {v5, v6}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v1, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    new-instance v5, Landroid/graphics/drawable/ClipDrawable;

    invoke-direct {v5, v1, v3, v4}, Landroid/graphics/drawable/ClipDrawable;-><init>(Landroid/graphics/drawable/Drawable;II)V

    new-array v1, v3, [Landroid/graphics/drawable/Drawable;

    const/4 v3, 0x0

    aput-object v0, v1, v3

    aput-object v2, v1, v4

    const/4 v0, 0x2

    aput-object v5, v1, v0

    new-instance v2, Landroid/graphics/drawable/LayerDrawable;

    invoke-direct {v2, v1}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    const/high16 v1, 0x1020000

    invoke-virtual {v2, v3, v1}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    const v1, 0x102000f

    invoke-virtual {v2, v4, v1}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    const v1, 0x102000d

    invoke-virtual {v2, v0, v1}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->horizontalProgressBarHeight:I

    int-to-float v2, v2

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressbarBackgroundColor:I

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setBackgroundColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->progressColor:I

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->circleProgressBarWidth:I

    int-to-float v2, v2

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setProgressBarWidth(F)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->circleProgressBarBackgroundWidth:I

    int-to-float v2, v2

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setBackgroundProgressBarWidth(F)V

    return-void
.end method


# virtual methods
.method public dismiss()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nae"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :try_start_0
    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->isShowing()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    :goto_1
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->jlsl17()V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :catch_0
    move-exception v1

    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    const-string v2, ">>>MProgress>>>"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :goto_2
    return-void

    :goto_3
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->jlsl17()V

    throw v0
.end method

.method public isShowing()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->isShowing()Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public lM64q9(IILjava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, p3, v0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->lM64q9(IILjava/lang/String;Z)V

    return-void
.end method

.method public lM64q9(IILjava/lang/String;Z)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->ilIvy9()V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;->style:I

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getVisibility()I

    move-result v0

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    :cond_2
    if-nez p4, :cond_3

    iget-object p4, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {p4, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setSecondaryProgress(I)V

    goto :goto_1

    :cond_3
    iget-object p4, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {p4}, Landroid/widget/ProgressBar;->getProgress()I

    move-result p4

    filled-new-array {p4, p1}, [I

    move-result-object p1

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance p4, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {p4}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    invoke-virtual {p1, p4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-wide v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDuration:J

    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance p4, LvUK9P3/pSurk4/fT7l43/op2iD5$2;

    invoke-direct {p4, p0}, LvUK9P3/pSurk4/fT7l43/op2iD5$2;-><init>(LvUK9P3/pSurk4/fT7l43/op2iD5;)V

    invoke-virtual {p1, p4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->horizontalProgressBar:Landroid/widget/ProgressBar;

    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getSecondaryProgress()I

    move-result p1

    filled-new-array {p1, p2}, [I

    move-result-object p1

    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance p2, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {p2}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-wide v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDuration:J

    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance p2, LvUK9P3/pSurk4/fT7l43/op2iD5$3;

    invoke-direct {p2, p0}, LvUK9P3/pSurk4/fT7l43/op2iD5$3;-><init>(LvUK9P3/pSurk4/fT7l43/op2iD5;)V

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    goto :goto_1

    :cond_4
    iget-object p2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    invoke-virtual {p2}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->getVisibility()I

    move-result p2

    if-ne p2, v2, :cond_5

    iget-object p2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    invoke-virtual {p2, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setVisibility(I)V

    :cond_5
    iget-object p2, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->circularProgressBar:LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;

    int-to-float p1, p1

    invoke-virtual {p2, p1, p4}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setProgress(FZ)V

    :goto_1
    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->tvShow:Landroid/widget/TextView;

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_2
    return-void
.end method

.method public lM64q9(ILjava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, p2, v1}, LvUK9P3/pSurk4/fT7l43/op2iD5;->lM64q9(IILjava/lang/String;Z)V

    return-void
.end method

.method public lM64q9(ILjava/lang/String;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0, p2, p3}, LvUK9P3/pSurk4/fT7l43/op2iD5;->lM64q9(IILjava/lang/String;Z)V

    return-void
.end method

.method public refreshBuilder(LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5;->mBuilder:LvUK9P3/pSurk4/fT7l43/op2iD5$cEE2p5;

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->pFpp51()V

    return-void
.end method
