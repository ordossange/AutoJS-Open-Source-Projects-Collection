.class public LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;
.super Ljava/lang/Object;


# instance fields
.field private mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;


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


# virtual methods
.method public eVsxl4()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->dismiss()V

    :cond_1
    return-void
.end method

.method public lM64q9(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;

    invoke-direct {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;-><init>(Landroid/content/Context;)V

    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$style;->ProgressDialogStyle:I

    invoke-virtual {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->setTheme(I)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->build()LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    :cond_1
    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->isShowing()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->show()V

    :cond_2
    return-void
.end method

.method public lM64q9(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;

    invoke-direct {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;-><init>(Landroid/content/Context;)V

    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$style;->ProgressDialogStyle:I

    invoke-virtual {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->setTheme(I)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;

    move-result-object p1

    invoke-virtual {p1, p2}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->setMessage(Ljava/lang/String;)LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9$cEE2p5;->build()LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    :cond_1
    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->isShowing()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/gyogf7;->mProgressDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/ieuHR3/ne3Qz9;->show()V

    :cond_2
    return-void
.end method
