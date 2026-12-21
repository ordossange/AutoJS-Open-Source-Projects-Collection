.class public LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;
.super Ljava/lang/Object;


# instance fields
.field protected animGravity:I

.field protected clickView:Landroid/view/View;

.field protected contentContainer:Landroid/view/ViewGroup;

.field private context:Landroid/content/Context;

.field private dialogView:Landroid/view/ViewGroup;

.field private dismissing:Z

.field private inAnim:Landroid/view/animation/Animation;

.field private isAnim:Z

.field private isShowing:Z

.field private mDialog:Landroid/app/Dialog;

.field protected mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

.field private final onCancelableTouchListener:Landroid/view/View$OnTouchListener;

.field private onDismissListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

.field private onKeyBackListener:Landroid/view/View$OnKeyListener;

.field private outAnim:Landroid/view/animation/Animation;

.field private rootView:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x50

    iput v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->animGravity:I

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isAnim:Z

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$4;

    invoke-direct {v0, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$4;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->onKeyBackListener:Landroid/view/View$OnKeyListener;

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$5;

    invoke-direct {v0, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$5;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->onCancelableTouchListener:Landroid/view/View$OnTouchListener;

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->context:Landroid/content/Context;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)Landroid/view/ViewGroup;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    return-object p0
.end method

.method static synthetic access$102(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isShowing:Z

    return p1
.end method

.method static synthetic access$202(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismissing:Z

    return p1
.end method

.method static synthetic access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->onDismissListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

    return-object p0
.end method

.method private dismissDialog()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    :cond_1
    return-void
.end method

.method private e7L8x0()Landroid/view/animation/Animation;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->animGravity:I

    const/4 v1, 0x1

    invoke-static {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/hkX8j1;->lRxdl5(IZ)I

    move-result v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->context:Landroid/content/Context;

    invoke-static {v1, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    return-object v0
.end method

.method private sExOy3()Landroid/view/animation/Animation;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->animGravity:I

    const/4 v1, 0x0

    invoke-static {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/zQOAa7/hkX8j1;->lRxdl5(IZ)I

    move-result v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->context:Landroid/content/Context;

    invoke-static {v1, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    return-object v0
.end method

.method private showDialog()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    :cond_1
    return-void
.end method

.method private t0Cqn6(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-boolean p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isAnim:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->inAnim:Landroid/view/animation/Animation;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->startAnimation(Landroid/view/animation/Animation;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public createDialog()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dialogView:Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    new-instance v0, Landroid/app/Dialog;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->context:Landroid/content/Context;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$style;->custom_dialog2:I

    invoke-direct {v0, v1, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelable:Z

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dialogView:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_1

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$style;->picker_view_scale_anim:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;

    invoke-direct {v1, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    :cond_2
    return-void
.end method

.method public dismiss()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isDialog()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismissDialog()V

    goto :goto_2

    :cond_1
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismissing:Z

    if-eqz v0, :cond_2

    return-void

    :cond_2
    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isAnim:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->outAnim:Landroid/view/animation/Animation;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$2;

    invoke-direct {v1, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$2;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V

    invoke-virtual {v0, v1}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->outAnim:Landroid/view/animation/Animation;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->startAnimation(Landroid/view/animation/Animation;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismissImmediately()V

    :goto_1
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismissing:Z

    :goto_2
    return-void
.end method

.method public dismissImmediately()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;

    invoke-direct {v1, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public findViewById(I)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public getDialog()Landroid/app/Dialog;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    return-object v0
.end method

.method public getDialogContainerLayout()Landroid/view/ViewGroup;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    return-object v0
.end method

.method protected initAnim()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->e7L8x0()Landroid/view/animation/Animation;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->inAnim:Landroid/view/animation/Animation;

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->sExOy3()Landroid/view/animation/Animation;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->outAnim:Landroid/view/animation/Animation;

    return-void
.end method

.method protected initEvents()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected initViews()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x2

    const/16 v2, 0x50

    const/4 v3, -0x1

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->context:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isDialog()Z

    move-result v2

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$layout;->layout_basepickerview:I

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dialogView:Landroid/view/ViewGroup;

    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->setBackgroundColor(I)V

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dialogView:Landroid/view/ViewGroup;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->content_container:I

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    const/16 v1, 0x1e

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->createDialog()V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dialogView:Landroid/view/ViewGroup;

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$1;

    invoke-direct {v1, p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$1;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_1

    :cond_1
    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    if-nez v2, :cond_2

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v5, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->context:Landroid/content/Context;

    check-cast v5, Landroid/app/Activity;

    invoke-virtual {v5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/view/ViewGroup;

    iput-object v5, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    :cond_2
    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$layout;->layout_basepickerview:I

    iget-object v5, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v5, v5, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    invoke-virtual {v1, v2, v5, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v2, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->outSideColor:I

    if-eq v1, v3, :cond_3

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->outSideColor:I

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setBackgroundColor(I)V

    :cond_3
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->content_container:I

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :goto_1
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->setKeyBackCancelable(Z)V

    return-void
.end method

.method public isDialog()Z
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

.method public isShowing()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isDialog()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_2

    iget-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isShowing:Z

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    return v1
.end method

.method public setDialogOutSideCancelable()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelable:Z

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    :cond_1
    return-void
.end method

.method public setKeyBackCancelable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isDialog()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dialogView:Landroid/view/ViewGroup;

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    :goto_1
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setFocusable(Z)V

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setFocusableInTouchMode(Z)V

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->onKeyBackListener:Landroid/view/View$OnKeyListener;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    :goto_2
    return-void
.end method

.method public setOnDismissListener(LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;)LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->onDismissListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

    return-object p0
.end method

.method protected setOutSideCancelable(Z)LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$id;->outmost_container:I

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->onCancelableTouchListener:Landroid/view/View$OnTouchListener;

    invoke-virtual {v0, p1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    :cond_2
    :goto_1
    return-object p0
.end method

.method public show()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isDialog()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->showDialog()V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_2

    return-void

    :cond_2
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isShowing:Z

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    invoke-direct {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->t0Cqn6(Landroid/view/View;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->rootView:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->requestFocus()Z

    :goto_1
    return-void
.end method

.method public show(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->clickView:Landroid/view/View;

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->show()V

    return-void
.end method

.method public show(Landroid/view/View;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->clickView:Landroid/view/View;

    iput-boolean p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isAnim:Z

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->show()V

    return-void
.end method

.method public show(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->show(Landroid/view/View;Z)V

    return-void
.end method
