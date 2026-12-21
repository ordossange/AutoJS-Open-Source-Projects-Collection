.class public LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method private dispatchTouchEvent_impl(Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->dispatchTouchEvent_impl(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00b5

    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lme/acTbh1/pJPvL9/yGavH8;->setBaseOnWidth(Z)Lme/acTbh1/pJPvL9/yGavH8;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;->tv1:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$1;-><init>(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;->tv2:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$2;-><init>(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;->tv3:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$3;-><init>(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/tJPAY1;->tv4:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1$4;-><init>(LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
