.class public LvUK9P3/pSurk4/fT7l43/x44aa6;
.super Ljava/lang/Object;


# instance fields
.field private dialog_view_bg:Landroid/widget/RelativeLayout;

.field private dialog_window_background:Landroid/widget/RelativeLayout;

.field private imageStatus:Landroid/widget/ImageView;

.field private mContext:Landroid/content/Context;

.field private mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

.field private mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

.field private mHandler:Landroid/os/Handler;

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
    new-instance v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;

    invoke-direct {v0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;-><init>()V

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->build()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/x44aa6;-><init>(Landroid/content/Context;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iput-object p2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mHandler:Landroid/os/Handler;

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/x44aa6;->lV1wY7()V

    return-void
.end method

.method private ilIvy9()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;

    invoke-direct {v0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;-><init>()V

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->build()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    :cond_1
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
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/x44aa6;->ilIvy9()V

    :try_start_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v1, LvUK9P3/pSurk4/fT7l43/R$layout;->mn_status_dialog_layout:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    new-instance v1, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    sget v3, LvUK9P3/pSurk4/fT7l43/R$style;->MNCustomDialog:I

    invoke-direct {v1, v2, v3}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;-><init>(Landroid/content/Context;I)V

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v1, v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setContentView(Landroid/view/View;)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget-boolean v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->windowFullscreen:Z

    invoke-virtual {v1, v2}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->initStatusBar(Z)V

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->dialog_window_background:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->dialog_window_background:Landroid/widget/RelativeLayout;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->dialog_view_bg:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->imageStatus:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    iput-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->imageStatus:Landroid/widget/ImageView;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->tvShow:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->tvShow:Landroid/widget/TextView;

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/x44aa6;->pFpp51()V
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
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->dialog_window_background:Landroid/widget/RelativeLayout;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundWindowColor:I

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->tvShow:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textColor:I

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->tvShow:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textSize:F

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundViewColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeWidth:F

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeColor:I

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cornerRadius:F

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->dialog_view_bg:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->dialog_view_bg:Landroid/widget/RelativeLayout;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingLeft:I

    int-to-float v2, v2

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v3, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v3, v3, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingTop:I

    int-to-float v3, v3

    invoke-static {v2, v3}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v2

    iget-object v3, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v4, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v4, v4, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingRight:I

    int-to-float v4, v4

    invoke-static {v3, v4}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v5, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v5, v5, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingBottom:I

    int-to-float v5, v5

    invoke-static {v4, v5}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/RelativeLayout;->setPadding(IIII)V

    :try_start_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    if-eqz v0, :cond_1

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->animationID:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->animationID:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgWidth:I

    if-lez v0, :cond_2

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgHeight:I

    if-lez v0, :cond_2

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->imageStatus:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgWidth:I

    int-to-float v2, v2

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgHeight:I

    int-to-float v2, v2

    invoke-static {v1, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->imageStatus:Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    return-void
.end method


# virtual methods
.method public dismiss()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mHandler:Landroid/os/Handler;

    if-eqz v1, :cond_1

    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mHandler:Landroid/os/Handler;

    :cond_1
    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->dismiss()V

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    :cond_2
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    if-eqz v0, :cond_3

    iget-object v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget-object v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

    invoke-interface {v0}, LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;->onDismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    return-void
.end method

.method public show(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide/16 v0, 0x7d0

    invoke-virtual {p0, p1, p2, v0, v1}, LvUK9P3/pSurk4/fT7l43/x44aa6;->show(Ljava/lang/String;Landroid/graphics/drawable/Drawable;J)V

    return-void
.end method

.method public show(Ljava/lang/String;Landroid/graphics/drawable/Drawable;J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->dismiss()V

    :cond_2
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->imageStatus:Landroid/widget/ImageView;

    invoke-virtual {v0, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p2, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->tvShow:Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->show()V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/x44aa6;->mHandler:Landroid/os/Handler;

    new-instance p2, LvUK9P3/pSurk4/fT7l43/x44aa6$1;

    invoke-direct {p2, p0}, LvUK9P3/pSurk4/fT7l43/x44aa6$1;-><init>(LvUK9P3/pSurk4/fT7l43/x44aa6;)V

    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_1
    return-void
.end method
