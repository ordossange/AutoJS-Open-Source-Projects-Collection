.class public LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;
.super Ljava/lang/Object;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mSwipeBackLayout:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public findViewById(I)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mSwipeBackLayout:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getSwipeBackLayout()LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mSwipeBackLayout:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    return-object v0
.end method

.method public onActivityCreate()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v2, LvUK9P3/cpB543/pWL1t3/R$layout;->swipeback_layout:I

    invoke-virtual {v0, v2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mSwipeBackLayout:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    return-void
.end method

.method public onActivityCreate(Z)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    new-instance v0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-direct {v0, v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;-><init>(Landroid/content/Context;Z)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mSwipeBackLayout:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    return-void
.end method

.method public onPostCreate()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mSwipeBackLayout:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/vr9Dv9;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->attachToActivity(Landroid/app/Activity;)V

    return-void
.end method
