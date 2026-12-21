.class public abstract LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field protected btnNext:Landroid/widget/TextView;

.field public keyFrom:Ljava/lang/String;

.field public serviceType:Ljava/lang/String;

.field protected title:Landroid/widget/TextView;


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


# virtual methods
.method public btnBottomOnclick()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public disableNextButton()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f0700cc

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnNext:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setClickable(Z)V

    return-void
.end method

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

.method public enableNextButton()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f0700c9

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnNext:Landroid/widget/TextView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setClickable(Z)V

    return-void
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0045

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_2

    const v0, 0x7f09009d

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->finish()V

    :goto_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->btnNext:Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnNext:Landroid/widget/TextView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->title:Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->title:Landroid/widget/TextView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->back:Landroid/widget/ImageView;

    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->btnNext:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->setContentId()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    const-string v0, "DDerS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->keyFrom:Ljava/lang/String;

    const-string v0, "DDeru"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "DDerc"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->serviceType:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->title:Landroid/widget/TextView;

    const v0, 0x7f110066

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    const-string p1, "DDerO"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->keyFrom:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "DDero"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->serviceType:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->title:Landroid/widget/TextView;

    const v0, 0x7f1101d6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    const-string p1, "DDeri"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->keyFrom:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    const-string p1, "DDerC"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->serviceType:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->title:Landroid/widget/TextView;

    const v0, 0x7f110181

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    const-string p1, "DDer3"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->keyFrom:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "DDerQ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->serviceType:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->title:Landroid/widget/TextView;

    const v0, 0x7f1100b6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    return-void
.end method

.method public setBtnNextTitle(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method protected abstract setContentId()I
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->title:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
