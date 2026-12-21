.class public abstract LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;
.super Ljava/lang/Object;


# instance fields
.field protected mContext:Landroid/content/Context;

.field protected mDialog:Landroid/app/Dialog;

.field private mMargin:I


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

    const/16 v0, 0xfa

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mMargin:I

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mContext:Landroid/content/Context;

    new-instance v0, Landroid/app/Dialog;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$style;->DailyDiscountTypeDialogStyle:I

    invoke-direct {v0, p1, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mDialog:Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->isTouchCancle()Z

    move-result p1

    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mDialog:Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->getLayoutId()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setContentView(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mDialog:Landroid/app/Dialog;

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->getGravity()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/Window;->setGravity(I)V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mContext:Landroid/content/Context;

    const/high16 v1, 0x437a0000    # 250.0f

    invoke-static {v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->thEMs2(Landroid/content/Context;F)I

    move-result v0

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mMargin:I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->getDialogWidth()I

    move-result v1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    invoke-virtual {p1, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public static thEMs2(Landroid/content/Context;F)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p0, p1

    float-to-double p0, p0

    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    add-double/2addr p0, v0

    double-to-int p0, p0

    return p0
.end method


# virtual methods
.method public dismiss()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method

.method protected getDialogWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mMargin:I

    return v0
.end method

.method public getGravity()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public abstract getLayoutId()I
.end method

.method public isTouchCancle()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public show()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;->mDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method
