.class public LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/n4ot53;",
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

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;->mContext:Landroid/content/Context;

    return-object p0
.end method


# virtual methods
.method protected disableTitleBar()Z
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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c018b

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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/n4ot53;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/n4ot53;->jni:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/n4ot53;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/n4ot53;->tvsiiii:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/aA2Yi1;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
