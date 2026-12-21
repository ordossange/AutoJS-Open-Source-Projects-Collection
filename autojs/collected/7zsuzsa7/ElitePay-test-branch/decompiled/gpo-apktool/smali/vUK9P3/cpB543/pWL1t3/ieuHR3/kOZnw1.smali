.class public LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
.super Landroid/app/Dialog;


# static fields
.field public static final ALERT:I = 0x2

.field public static final ALERT_COLOR:I = 0x6

.field public static final APPLICATION:I = 0xb

.field public static final APPLICATIONDUAL:I = 0xc

.field public static final FRONTLINER:I = 0x9

.field public static final INFO:I = 0x1

.field public static final INPUT:I = 0x4

.field public static final INPUT_ALERT:I = 0x5

.field public static final LOCK:I = 0xa

.field public static final LOGOUT:I = 0x7

.field public static final PER:I = 0x8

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

.field private onNegativeClickListener:Landroid/view/View$OnClickListener;

.field private style:I

.field private tip:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object v1

    const v2, 0x106000d

    invoke-virtual {v1, v2}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->sTnQU6()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;IILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    iput-object p5, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tip:Ljava/lang/String;

    iput-object p6, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    packed-switch p2, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    invoke-direct {p0, p4, p3}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->bltjS2(Ljava/lang/String;I)V

    goto :goto_1

    :pswitch_1
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cVnTI5()V

    goto :goto_1

    :pswitch_2
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->oVWyS7()V

    goto :goto_1

    :pswitch_3
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->d5meP4()V

    goto :goto_1

    :pswitch_4
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->xbew50()V

    goto :goto_1

    :pswitch_5
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDfyn1()V

    goto :goto_1

    :pswitch_6
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->eTHno8()V

    goto :goto_1

    :pswitch_7
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->iseUd5()V

    goto :goto_1

    :pswitch_8
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tUe1q5()V

    goto :goto_1

    :pswitch_9
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->pYVE35()V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    packed-switch p2, :pswitch_data_0

    :pswitch_0
    goto :goto_1

    :pswitch_1
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->edomW9()V

    goto :goto_1

    :pswitch_2
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cVnTI5()V

    goto :goto_1

    :pswitch_3
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->oVWyS7()V

    goto :goto_1

    :pswitch_4
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->d5meP4()V

    goto :goto_1

    :pswitch_5
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->xbew50()V

    goto :goto_1

    :pswitch_6
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDfyn1()V

    goto :goto_1

    :pswitch_7
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->eTHno8()V

    goto :goto_1

    :pswitch_8
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->iseUd5()V

    goto :goto_1

    :pswitch_9
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tUe1q5()V

    goto :goto_1

    :pswitch_a
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->pYVE35()V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public constructor <init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mTitle:Ljava/lang/String;

    iput-object p5, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    iput-object p6, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    if-eq p2, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tUe1q5()V

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tip:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p5, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    iput-object p6, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mNegButton:Ljava/lang/String;

    iput-object p7, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    const/16 p1, 0x8

    if-eq p2, p1, :cond_2

    const/16 p1, 0xb

    if-eq p2, p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->sydkD0()V

    goto :goto_1

    :cond_2
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cVnTI5()V

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tip:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p5, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    iput-object p6, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mNegButton:Ljava/lang/String;

    iput-object p7, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    iput-object p8, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onNegativeClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    const/16 p1, 0x8

    if-eq p2, p1, :cond_3

    const/16 p1, 0xb

    if-eq p2, p1, :cond_2

    const/16 p1, 0xc

    if-eq p2, p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->niUcy5()V

    goto :goto_1

    :cond_2
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->sydkD0()V

    goto :goto_1

    :cond_3
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cVnTI5()V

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

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x106000d

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->requestWindowFeature(I)Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCanceledOnTouchOutside(Z)V

    iput-object p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mTitle:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    iput-object p5, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mNegButton:Ljava/lang/String;

    iput-object p6, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    return-void
.end method

.method private bltjS2(Ljava/lang/String;I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_frontliner:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    const/4 v1, 0x1

    if-ne p2, v1, :cond_1

    const-string p2, "nzT"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget p2, LvUK9P3/cpB543/pWL1t3/R$drawable;->bg_dialog_confirm:I

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setBackgroundResource(I)V

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    if-ne p2, v1, :cond_2

    const-string p2, "nzY"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget p2, LvUK9P3/cpB543/pWL1t3/R$drawable;->bg_cor90_red:I

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setBackgroundResource(I)V

    :cond_2
    :goto_1
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget p2, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_content:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->tip:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private cVnTI5()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_per:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_content:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->title:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tip:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private d5meP4()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_alert:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_info:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confirmation:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private eTHno8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_toast:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_info:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private edomW9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_lock:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$tYqgC5;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private iseUd5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_alert:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_info:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confirmation:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private mDfyn1()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_input:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private niUcy5()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_logout:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mNegButton:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onNegativeClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_content:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_logout:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_content:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private pYVE35()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_progress:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_info:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private sTnQU6()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_contact_us:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->hotline:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v2, LvUK9P3/cpB543/pWL1t3/R$id;->mobileNum:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v3, LvUK9P3/cpB543/pWL1t3/R$id;->email:I

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    const-string v3, "nzt"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v3, "nzx"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v3, "nz2"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v3, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$w5EQ72;

    invoke-direct {v3, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$w5EQ72;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)V

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$iBdHN6;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$iBdHN6;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)V

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$nWgOj8;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1$$nWgOj8;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)V

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private sydkD0()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_alert_ecpay:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confim:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mNegButton:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_content:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->tv_tip:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->tip:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private tUe1q5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_info:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->confirmation:I

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_info:I

    invoke-virtual {p0, v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mPosButton:Ljava/lang/String;

    if-eqz v2, :cond_1

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->onClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

    return-void
.end method

.method private xbew50()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_alert:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v0, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private yRpLM3(Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->context:Landroid/content/Context;

    const-string v1, "nzI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    const-string v1, "nz0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    const-string p1, "nzL"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-static {p1, v0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;Z)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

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
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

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
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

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
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    return v0
.end method

.method synthetic lambda$initContactUsStyle$0$com-example-basemodule-dialog-BaseDialog(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p1, "nzE"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->yRpLM3(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$initContactUsStyle$1$com-example-basemodule-dialog-BaseDialog(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p1, "nzA"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->yRpLM3(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$initContactUsStyle$2$com-example-basemodule-dialog-BaseDialog(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p1, "nz6"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->yRpLM3(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$initLock$3$com-example-basemodule-dialog-BaseDialog(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    return-void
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

    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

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

.method public setCancelText(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    if-eqz v0, :cond_1

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-object p0
.end method

.method public setCancelable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->cancelable:Z

    return-void
.end method

.method public setConfirmText(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->mDialogContentView:Landroid/view/View;

    if-eqz v0, :cond_1

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->confirmation:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-object p0
.end method

.method public setDialogTitle(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-object p0
.end method

.method public setMsg(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->msg:Ljava/lang/String;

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

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelable(Z)V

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
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->style:I

    return-void
.end method
