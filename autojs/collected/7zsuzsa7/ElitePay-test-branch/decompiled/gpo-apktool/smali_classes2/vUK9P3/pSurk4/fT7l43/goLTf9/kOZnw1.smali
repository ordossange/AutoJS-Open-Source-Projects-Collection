.class public LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;
.super Landroid/app/Dialog;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->init()V

    return-void
.end method

.method private init()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setCancelable(Z)V

    invoke-virtual {p0, v0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setCanceledOnTouchOutside(Z)V

    return-void
.end method


# virtual methods
.method public initStatusBar(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x1706

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_1
    return-void
.end method

.method protected onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/app/Dialog;->onStart()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->setDialogWidthHeight()V

    return-void
.end method

.method public setDialogWidthHeight()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->iahCJ9(Landroid/content/Context;)I

    move-result v1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->getScreenHeight(Landroid/content/Context;)I

    move-result v1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    const/16 v1, 0x11

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/goLTf9/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public show()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/app/Dialog;->show()V

    return-void
.end method
