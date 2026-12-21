.class public LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;
.super Landroid/app/Dialog;


# static fields
.field public static final ALERT:I = 0x2

.field public static final ALERT_COLOR:I = 0x6

.field public static final INFO:I = 0x1

.field public static final INPUT:I = 0x4

.field public static final INPUT_ALERT:I = 0x5

.field public static final LOGOUT:I = 0x7

.field public static final PROGRESS:I = 0x0

.field public static final TOAST:I = 0x3


# instance fields
.field private cancelable:Z

.field private context:Landroid/content/Context;

.field private mDialogContentView:Landroid/view/View;

.field private mNegButton:Ljava/lang/String;

.field private mPosButton:Ljava/lang/String;

.field private mTitle:Ljava/lang/String;

.field private msg:Ljava/lang/String;

.field private onClickListener:Landroid/view/View$OnClickListener;

.field private style:I


# direct methods
.method public constructor <init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput p2, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->style:I

    iput-object p3, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->setCancelable(Z)V

    const/4 p1, 0x7

    if-eq p2, p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->oVWyS7()V

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->mTitle:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    iput-object p5, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->mNegButton:Ljava/lang/String;

    iput-object p6, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->setCancelable(Z)V

    return-void
.end method

.method private oVWyS7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/x7n5I1/bWqvP0/R$layout;->dialog_logout:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/x7n5I1/bWqvP0/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/x7n5I1/bWqvP0/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/x7n5I1/bWqvP0/R$id;->dialog_content:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method


# virtual methods
.method public getMsg()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    return-object v0
.end method

.method public getStyle()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->style:I

    return v0
.end method

.method public isCancelable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->cancelable:Z

    return v0
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    iget-boolean v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->cancelable:Z

    if-nez v0, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/app/Dialog;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setCancelable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->cancelable:Z

    return-void
.end method

.method public setDialogTitle(Ljava/lang/String;)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-object p0
.end method

.method public setMsg(Ljava/lang/String;)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    return-object p0
.end method

.method public setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->setCancelable(Z)V

    return-void
.end method

.method public setStyle(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;->style:I

    return-void
.end method
