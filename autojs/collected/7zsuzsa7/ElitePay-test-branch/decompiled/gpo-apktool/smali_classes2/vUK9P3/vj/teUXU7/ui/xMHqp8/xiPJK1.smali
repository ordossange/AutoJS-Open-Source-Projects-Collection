.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/y3GkA4;",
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
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;-><init>()V

    return-void
.end method


# virtual methods
.method protected addStatusBar()Z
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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00ec

    return v0
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/y3GkA4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/y3GkA4;->test:Landroid/widget/Button;

    new-instance p2, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1$1;

    invoke-direct {p2, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
