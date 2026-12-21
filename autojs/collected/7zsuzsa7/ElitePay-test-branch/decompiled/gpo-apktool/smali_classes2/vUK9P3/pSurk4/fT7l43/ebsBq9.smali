.class public LvUK9P3/pSurk4/fT7l43/ebsBq9;
.super Ljava/lang/Object;


# static fields
.field private static dialog_view_bg:Landroid/widget/RelativeLayout;

.field private static dialog_window_background:Landroid/widget/RelativeLayout;

.field private static mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

.field private static mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

.field private static progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

.field private static tv_show:Landroid/widget/TextView;


# direct methods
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

.method static synthetic access$000()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    return-object v0
.end method

.method static synthetic access$100()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->jlsl17()V

    return-void
.end method

.method public static eVsxl4()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nam"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :try_start_0
    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->isShowing()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    if-eqz v1, :cond_1

    iget-object v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

    if-eqz v1, :cond_1

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget-object v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

    invoke-interface {v1}, LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;->onDismiss()V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    const/4 v2, 0x0

    iput-object v2, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

    :cond_1
    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    :goto_1
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->jlsl17()V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :catch_0
    move-exception v1

    :try_start_1
    const-string v2, ">>>MProgressDialog>>>"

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
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->jlsl17()V

    throw v0
.end method

.method private static ilIvy9()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;

    invoke-direct {v0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;-><init>()V

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->build()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    move-result-object v0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    :cond_1
    return-void
.end method

.method public static isShowing()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->isShowing()Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method private static jlsl17()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_window_background:Landroid/widget/RelativeLayout;

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    return-void
.end method

.method public static lM64q9(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, v0, v0}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->lM64q9(Landroid/content/Context;Ljava/lang/CharSequence;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V

    return-void
.end method

.method public static lM64q9(Landroid/content/Context;Ljava/lang/CharSequence;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->lM64q9(Landroid/content/Context;Ljava/lang/CharSequence;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V

    return-void
.end method

.method public static lM64q9(Landroid/content/Context;Ljava/lang/CharSequence;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->eVsxl4()V

    if-nez p2, :cond_1

    :try_start_0
    new-instance p2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;

    invoke-direct {p2}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;-><init>()V

    invoke-virtual {p2}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;->build()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    move-result-object p2

    :cond_1
    sput-object p2, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    invoke-static {p0}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->lV1wY7(Landroid/content/Context;)V

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    if-eqz p0, :cond_3

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    if-eqz p0, :cond_3

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_2

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    const/16 p1, 0x8

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_1

    :cond_2
    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    const/4 p2, 0x0

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setVisibility(I)V

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "naL"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "nat"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    :goto_2
    return-void
.end method

.method public static lM64q9(Landroid/content/Context;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, v0, p1}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->lM64q9(Landroid/content/Context;Ljava/lang/CharSequence;LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;)V

    return-void
.end method

.method private static lV1wY7(Landroid/content/Context;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->ilIvy9()V

    :try_start_0
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v1, LvUK9P3/pSurk4/fT7l43/R$layout;->mn_progress_dialog_layout:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    new-instance v1, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    sget v2, LvUK9P3/pSurk4/fT7l43/R$style;->MNCustomDialog:I

    invoke-direct {v1, p0, v2}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;-><init>(Landroid/content/Context;I)V

    sput-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v1, v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setContentView(Landroid/view/View;)V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    sget-object v2, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget-boolean v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->windowFullscreen:Z

    invoke-virtual {v1, v2}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->initStatusBar(Z)V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    new-instance v2, LvUK9P3/pSurk4/fT7l43/ebsBq9$1;

    invoke-direct {v2}, LvUK9P3/pSurk4/fT7l43/ebsBq9$1;-><init>()V

    invoke-virtual {v1, v2}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->dialog_window_background:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    sput-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_window_background:Landroid/widget/RelativeLayout;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->dialog_view_bg:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    sput-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->progress_wheel:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sput-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->tv_show:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    sput-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->spin()V

    invoke-static {p0}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->pFpp51(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Exception;->printStackTrace()V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "naI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "na0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    return-void
.end method

.method private static pFpp51(Landroid/content/Context;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    if-eqz v0, :cond_1

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->animationID:I

    if-eqz v0, :cond_1

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->animationID:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V

    :cond_1
    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget-boolean v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->canceledOnTouchOutside:Z

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setCanceledOnTouchOutside(Z)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialog:LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget-boolean v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cancelable:Z

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setCancelable(Z)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_window_background:Landroid/widget/RelativeLayout;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundWindowColor:I

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundViewColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeWidth:F

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    sget-object v2, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeColor:I

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cornerRadius:F

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_view_bg:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingLeft:I

    int-to-float v1, v1

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    sget-object v2, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v2, v2, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingTop:I

    int-to-float v2, v2

    invoke-static {p0, v2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v2

    sget-object v3, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v3, v3, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingRight:I

    int-to-float v3, v3

    invoke-static {p0, v3}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v3

    sget-object v4, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v4, v4, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingBottom:I

    int-to-float v4, v4

    invoke-static {p0, v4}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/RelativeLayout;->setPadding(IIII)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minWidth:I

    if-lez v0, :cond_2

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minHeight:I

    if-lez v0, :cond_2

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minWidth:I

    int-to-float v1, v1

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setMinimumWidth(I)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_view_bg:Landroid/widget/RelativeLayout;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minHeight:I

    int-to-float v1, v1

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setMinimumHeight(I)V

    :cond_2
    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressColor:I

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->setBarColor(I)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressWidth:F

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->setBarWidth(I)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressRimColor:I

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->setRimColor(I)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressRimWidth:I

    invoke-virtual {v0, v1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->setRimWidth(I)V

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    invoke-virtual {v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressSize:F

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    sget-object v1, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v1, v1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressSize:F

    invoke-static {p0, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result p0

    iput p0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->progress_wheel:LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;

    invoke-virtual {p0, v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/gE1Ud1;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textColor:I

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTextColor(I)V

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->tv_show:Landroid/widget/TextView;

    sget-object v0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->mDialogConfig:LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    iget v0, v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textSize:F

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTextSize(F)V

    sget-object p0, LvUK9P3/pSurk4/fT7l43/ebsBq9;->dialog_window_background:Landroid/widget/RelativeLayout;

    new-instance v0, LvUK9P3/pSurk4/fT7l43/ebsBq9$2;

    invoke-direct {v0}, LvUK9P3/pSurk4/fT7l43/ebsBq9$2;-><init>()V

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
