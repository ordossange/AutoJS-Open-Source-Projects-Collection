.class public final LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "cEE2p5"
.end annotation


# instance fields
.field private cancelTouchOutside:Z

.field context:Landroid/content/Context;

.field private mDialogView:Landroid/view/View;

.field private resStyle:I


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

    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->resStyle:I

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->context:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    sget v0, LvUK9P3/x7n5I1/bWqvP0/R$layout;->dialog_progress:I

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->mDialogView:Landroid/view/View;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->mDialogView:Landroid/view/View;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->cancelTouchOutside:Z

    return p0
.end method


# virtual methods
.method public build()LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->resStyle:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    iget v1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->resStyle:I

    const/4 v2, 0x0

    invoke-direct {v0, p0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;-><init>(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;ILvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$1;)V

    return-object v0

    :cond_1
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;-><init>(LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;)V

    return-object v0
.end method

.method public cancelTouchOutside(Z)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->cancelTouchOutside:Z

    return-object p0
.end method

.method public setMessage(Ljava/lang/String;)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->mDialogView:Landroid/view/View;

    sget v1, LvUK9P3/x7n5I1/bWqvP0/R$id;->tv_loadingmsg:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-object p0
.end method

.method public setTheme(I)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->resStyle:I

    return-object p0
.end method
