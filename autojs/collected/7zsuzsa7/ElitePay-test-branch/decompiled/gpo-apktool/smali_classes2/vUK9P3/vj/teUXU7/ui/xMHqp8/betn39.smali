.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/widget/CompoundButton$OnCheckedChangeListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;"
    }
.end annotation


# instance fields
.field private amount:Ljava/lang/String;

.field private final mTextWatcher:Landroid/text/TextWatcher;

.field private maxAmount:D

.field private searchCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;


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

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39$2;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mTextWatcher:Landroid/text/TextWatcher;

    return-void
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->searchCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;->setSearchCreditListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb15:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb20:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb25:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb30:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb50:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb75:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb100:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb150:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb300:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb350:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb500:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb15:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb20:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb25:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb30:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb50:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb75:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb100:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb150:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb300:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb350:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rb500:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->inputAmount:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mTextWatcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->custom:Landroid/widget/RadioButton;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;)V

    invoke-virtual {v0, v1}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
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

.method public getAmount()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00fb

    return v0
.end method

.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->getId()I

    move-result p1

    const/4 v0, -0x1

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    goto/16 :goto_1

    :pswitch_1
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :pswitch_2
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgFour:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :pswitch_3
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgFour:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :pswitch_4
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->rgFour:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    :cond_1
    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x7f0903e6
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_4
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    goto :goto_1

    :pswitch_1
    const-string p1, "DDmDY"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_2
    const-string p1, "DDmDE"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_3
    const-string p1, "DDmDA"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_4
    const-string p1, "DDmD6"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_5
    const-string p1, "DDmD5"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_6
    const-string p1, "DDmD9"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_7
    const-string p1, "DDmDr"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_8
    const-string p1, "DDmDX"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_9
    const-string p1, "DDmDH"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_a
    const-string p1, "DDmDK"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_b
    const-string p1, "DDmDJ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->maxAmount:D

    cmpg-double p1, v0, v2

    if-gtz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->amount:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    goto :goto_2

    :cond_1
    const-string p1, "DDmD4"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->sF5qg6(Ljava/lang/String;)V

    :cond_2
    :goto_2
    return-void

    :pswitch_data_0
    .packed-switch 0x7f0903e6
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mContext:Landroid/content/Context;

    check-cast p2, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p1, p2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->searchCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;->iKNuM4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->lNRRb5()V

    return-void
.end method

.method public searchCreditSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->getCreditsBalance()D

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->maxAmount:D

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->tvMaxAmount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDmDw"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->maxAmount:D

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x1

    new-array v0, v0, [Landroid/text/InputFilter;

    new-instance v1, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->getCreditsBalance()D

    move-result-wide v2

    double-to-float p1, v2

    invoke-virtual {v1, p1}, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;->setMAX_VALUE(F)LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/byUMN2;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setFilters([Landroid/text/InputFilter;)V

    return-void
.end method

.method public searchCreditfail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
