.class public LvUK9P3/vj/teUXU7/tmvF38/c2d377;
.super Landroid/app/DialogFragment;

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;
    }
.end annotation


# static fields
.field private static mDialog:LvUK9P3/vj/teUXU7/tmvF38/c2d377;


# instance fields
.field private actionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

.field private cancel:Landroid/widget/TextView;

.field private login:Landroid/widget/TextView;

.field private tip:Landroid/widget/TextView;

.field private verificationDialogStyleBean:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/tmvF38/c2d377;)LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->actionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    return-object p0
.end method

.method public static newInstance()LvUK9P3/vj/teUXU7/tmvF38/c2d377;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->mDialog:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    if-nez v0, :cond_2

    const-class v0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    monitor-enter v0

    :try_start_0
    sget-object v1, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->mDialog:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;-><init>()V

    sput-object v1, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->mDialog:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    :cond_1
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    :goto_1
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->mDialog:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    return-object v0
.end method


# virtual methods
.method public cI9ST1(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->tip:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->getActivity()Landroid/app/Activity;

    move-result-object v0

    const v1, 0x7f120113

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v1, 0x7f0c00c4

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setContentView(I)V

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    new-instance v2, Landroid/util/DisplayMetrics;

    invoke-direct {v2}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v3, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    iput v0, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v2, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    const v0, 0x7f090322

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->login:Landroid/widget/TextView;

    const v0, 0x7f090528

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->tip:Landroid/widget/TextView;

    const v0, 0x7f0900a9

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->cancel:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;-><init>(LvUK9P3/vj/teUXU7/tmvF38/c2d377;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p1, p0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    return-object p1
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->actionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;->onDismiss()V

    :cond_1
    return-void
.end method

.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public setActionListener(LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;)LvUK9P3/vj/teUXU7/tmvF38/c2d377;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->actionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    sget-object p1, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->mDialog:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    return-object p1
.end method

.method public showLoginBtn()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->login:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method
