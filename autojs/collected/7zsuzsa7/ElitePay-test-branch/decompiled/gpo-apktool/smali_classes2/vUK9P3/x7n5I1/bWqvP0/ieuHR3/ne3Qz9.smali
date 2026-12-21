.class public LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;
.super Landroid/app/Dialog;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;
    }
.end annotation


# instance fields
.field private animationDrawable:Landroid/graphics/drawable/AnimationDrawable;

.field private cancelTouchOutside:Z

.field private mDialogView:Landroid/view/View;


# direct methods
.method public constructor <init>(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p1, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->context:Landroid/content/Context;

    invoke-direct {p0, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->access$000(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->mDialogView:Landroid/view/View;

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->access$100(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)Z

    move-result p1

    iput-boolean p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->cancelTouchOutside:Z

    return-void
.end method

.method private constructor <init>(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p1, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->context:Landroid/content/Context;

    invoke-direct {p0, v0, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->access$000(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)Landroid/view/View;

    move-result-object p2

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->mDialogView:Landroid/view/View;

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->access$100(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)Z

    move-result p1

    iput-boolean p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->cancelTouchOutside:Z

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;ILvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;-><init>(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;I)V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->mDialogView:Landroid/view/View;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->setContentView(Landroid/view/View;)V

    iget-boolean p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->cancelTouchOutside:Z

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->setCanceledOnTouchOutside(Z)V

    return-void
.end method

.method protected onStop()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/app/Dialog;->onStop()V

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->animationDrawable:Landroid/graphics/drawable/AnimationDrawable;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/graphics/drawable/AnimationDrawable;->stop()V

    :cond_1
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->mDialogView:Landroid/view/View;

    if-nez p1, :cond_1

    return-void

    :cond_1
    sget v0, LvUK9P3/x7n5I1/bWqvP0/R$id;->loadingImageView:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    check-cast p1, Landroid/graphics/drawable/AnimationDrawable;

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->animationDrawable:Landroid/graphics/drawable/AnimationDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/AnimationDrawable;->start()V

    return-void
.end method
