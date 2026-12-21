.class public LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
.super Landroid/widget/FrameLayout;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;,
        LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;,
        LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;,
        LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$hDJOB6;
    }
.end annotation


# instance fields
.field mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

.field private mOnBackButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;

.field private mOnOtherButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$hDJOB6;

.field private mOnRightButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    sget p1, LvUK9P3/cpB543/pWL1t3/R$id;->id_title_bar:I

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->setId(I)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->isInEditMode()Z

    move-result p2

    if-eqz p2, :cond_1

    sget p2, LvUK9P3/cpB543/pWL1t3/R$layout;->titlebar_databinding:I

    invoke-virtual {p1, p2, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    return-void

    :cond_1
    sget p2, LvUK9P3/cpB543/pWL1t3/R$layout;->titlebar_databinding:I

    const/4 p3, 0x1

    invoke-static {p1, p2, p0, p3}, Landroidx/databinding/DataBindingUtil;->inflate(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;Z)Landroidx/databinding/ViewDataBinding;

    move-result-object p1

    check-cast p1, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    new-instance p2, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;

    invoke-direct {p2, p0}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$1;-><init>(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)V

    invoke-virtual {p1, p2}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->setTitleBarListener(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mOnBackButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mOnRightButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;

    return-object p0
.end method


# virtual methods
.method public getBackButton()Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->back:Landroid/widget/ImageView;

    return-object v0
.end method

.method public getBackgroundColor()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->rlBar:Landroid/widget/RelativeLayout;

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result v0

    return v0

    :cond_1
    const/4 v0, -0x1

    return v0
.end method

.method public getRightTitleTextView()Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvRight:Landroid/widget/TextView;

    return-object v0
.end method

.method public getTitleTextView()Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvTitle:Landroid/widget/TextView;

    return-object v0
.end method

.method public setBackPic(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->rlBar:Landroid/widget/RelativeLayout;

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v1, p1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setBackgroundResource(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->rlBar:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p1}, Landroid/widget/RelativeLayout;->setBackgroundResource(I)V

    return-void
.end method

.method public setOnBackListener(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mOnBackButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;

    return-object p0
.end method

.method public setOnRightButtonListener(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mOnRightButtonListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$d2pJA3;

    return-object p0
.end method

.method public setRight(Ljava/lang/CharSequence;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->setRight(Ljava/lang/CharSequence;)V

    return-object p0
.end method

.method public setRightColor(I)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvRight:Landroid/widget/TextView;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/yfdfn3;->getColor(I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    return-object p0
.end method

.method public setTitle(Landroid/view/View;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->titleFlContent:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->titleFlContent:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    return-object p0
.end method

.method public setTitle(Ljava/lang/CharSequence;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->setTitle(Ljava/lang/CharSequence;)V

    return-object p0
.end method

.method public setTitleBackground(I)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->rlBar:Landroid/widget/RelativeLayout;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/yfdfn3;->getColor(I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    return-object p0
.end method

.method public setTitleBold()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvTitle:Landroid/widget/TextView;

    const-string v1, "nl7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/yfdfn3;->y5yUr0(Landroid/widget/TextView;Ljava/lang/String;)V

    return-void
.end method

.method public setTitleColor(I)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvTitle:Landroid/widget/TextView;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/yfdfn3;->getColor(I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    return-object p0
.end method

.method public setViewLineVisible(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->viewTitlebar:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public setVisibility(III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object p1, p1, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvTitle:Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->mBinding:LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    iget-object p1, p1, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvRight:Landroid/widget/TextView;

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method
