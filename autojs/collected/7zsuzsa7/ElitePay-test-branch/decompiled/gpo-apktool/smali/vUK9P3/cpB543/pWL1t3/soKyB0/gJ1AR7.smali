.class public LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;
.super Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/soKyB0/oIP7r9;


# instance fields
.field private mHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;-><init>()V

    return-void
.end method


# virtual methods
.method public findViewById(I)Landroid/view/View;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(I)TT;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->mHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v0
.end method

.method public getSwipeBackLayout()LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->mHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->getSwipeBackLayout()LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    move-result-object v0

    return-object v0
.end method

.method protected isSwipeBack()Z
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

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    new-instance p1, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;

    invoke-direct {p1, p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;-><init>(Landroid/app/Activity;)V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->mHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->setFull()Z

    move-result v0

    invoke-virtual {p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->onActivityCreate(Z)V

    return-void
.end method

.method protected onPostCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onPostCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->isSwipeBack()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->mHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->onPostCreate()V

    :cond_1
    return-void
.end method

.method public scrollToFinishActivity()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/hDp6U6;->jUlJC5(Landroid/app/Activity;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->getSwipeBackLayout()LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->scrollToFinishActivity()V

    return-void
.end method

.method public setFull()Z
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

.method public setSwipeBackEnable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/gJ1AR7;->getSwipeBackLayout()LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    move-result-object v0

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->setEnableGesture(Z)V

    return-void
.end method
