.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/widget/CompoundButton$OnCheckedChangeListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;"
    }
.end annotation


# instance fields
.field private amount:Ljava/lang/String;

.field private clickPos:I

.field isList:Z

.field private final mTextWatcher:Landroid/text/TextWatcher;

.field private maxAmount:D

.field private providersList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;",
            ">;"
        }
    .end annotation
.end field

.field private showCustom:Z

.field private skuAdapter:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

.field private skuAdapterList:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;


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

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mTextWatcher:Landroid/text/TextWatcher;

    return-void
.end method

.method private dDbC23(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_2

    if-ne v1, p2, :cond_1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->setCheck(Z)V

    goto :goto_2

    :cond_1
    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-virtual {v2, v0}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->setCheck(Z)V

    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyDataSetChanged()V

    return-void
.end method

.method private ddly53()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "DDmDC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->isList:Z

    const-string v1, "DDmD3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    return-void
.end method

.method private eENyU0()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->tvMaxAmount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDmDi"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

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

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    double-to-float v2, v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;->setMAX_VALUE(F)LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setFilters([Landroid/text/InputFilter;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapter:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapterList:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb15:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb20:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb25:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb30:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb50:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb75:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb100:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb150:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb300:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb350:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb500:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb15:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb20:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb25:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb30:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb50:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb75:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb100:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb150:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb300:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb350:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb500:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mTextWatcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->custom:Landroid/widget/RadioButton;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;)V

    invoke-virtual {v0, v1}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private levez2(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->tvMaxAmount:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rlCustomAmout:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->tvMaxAmount:Landroid/widget/TextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rlCustomAmout:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method private nSMXH2()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    const v1, 0x7f0c0124

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapter:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    const v1, 0x7f0c0125

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapterList:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->isList:Z

    if-eqz v0, :cond_1

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->skuRecyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->skuRecyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapterList:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$1;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x3

    invoke-direct {v0, p0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;Landroid/content/Context;I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->skuRecyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->skuRecyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapter:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    :goto_1
    return-void
.end method

.method private vWi0g9(IZ)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->getAmount()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v0, "DDmDQ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "DDmDF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v0, "DDmDP"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDmDB"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    cmpg-double p1, v0, v2

    if-gtz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/EditText;->setSelection(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->errorTip:Landroid/widget/TextView;

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_1

    :cond_1
    if-eqz p2, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->errorTip:Landroid/widget/TextView;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_1

    :cond_2
    const-string p1, "DDmDj"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->sF5qg6(Ljava/lang/String;)V

    :cond_3
    :goto_1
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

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
    const v0, 0x7f0c00ff

    return v0
.end method

.method public itemCode()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->showCustom:Z

    if-eqz v0, :cond_2

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->clickPos:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ne v0, v1, :cond_1

    const-string v0, "DDmDb"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->clickPos:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->getItemCode()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->clickPos:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->getItemCode()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-fragment-SkuFragment(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgOne:Landroid/widget/RadioGroup;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb350:Landroid/widget/RadioButton;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/RadioButton;->setChecked(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rb500:Landroid/widget/RadioButton;

    invoke-virtual {p1, v0}, Landroid/widget/RadioButton;->setChecked(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mContext:Landroid/content/Context;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->showSoftInput(Landroid/widget/EditText;Landroid/content/Context;)V

    return-void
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

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :pswitch_2
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgFour:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :pswitch_3
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgThree:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgFour:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :pswitch_4
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgTwo:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgFour:Landroid/widget/RadioGroup;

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
    const-string p1, "DDmDN"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_2
    const-string p1, "DDm7s"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_3
    const-string p1, "DDm7n"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_4
    const-string p1, "DDm7D"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_5
    const-string p1, "DDm77"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_6
    const-string p1, "DDm78"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_7
    const-string p1, "DDm7e"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_8
    const-string p1, "DDm7m"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_9
    const-string p1, "DDm7I"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_a
    const-string p1, "DDm70"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    goto :goto_1

    :pswitch_b
    const-string p1, "DDm7L"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    cmpg-double p1, v0, v2

    if-gtz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->amount:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    goto :goto_2

    :cond_1
    const-string p1, "DDm7t"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->sF5qg6(Ljava/lang/String;)V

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

.method public onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->clickPos:I

    invoke-direct {p0, p1, p3}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->dDbC23(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;I)V

    iget-boolean p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->showCustom:Z

    const/4 v0, 0x1

    if-eqz p2, :cond_2

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemCount()I

    move-result p1

    sub-int/2addr p1, v0

    if-ne p3, p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mContext:Landroid/content/Context;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->showSoftInput(Landroid/widget/EditText;Landroid/content/Context;)V

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    invoke-direct {p0, p3, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->vWi0g9(IZ)V

    goto :goto_1

    :cond_2
    invoke-direct {p0, p3, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->vWi0g9(IZ)V

    :goto_1
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->ddly53()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->eENyU0()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->nSMXH2()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->lNRRb5()V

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

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDm7x"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDm72"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->tvMaxAmount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDm7T"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->maxAmount:D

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

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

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

.method public setData(Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;",
            ">;Z)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->showCustom:Z

    invoke-direct {p0, p2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->levez2(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->setInit()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapter:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {v0, p2}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->isShowCutom(Z)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapterList:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->isDisplaySKUDescription()Z

    move-result p1

    invoke-virtual {p2, p1}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->isList(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapterList:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->notifyDataSetChanged()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->skuAdapter:LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->notifyDataSetChanged()V

    return-void
.end method

.method public setInit()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->errorTip:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    const-string v1, "DDm7Y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->providersList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->setCheck(Z)V

    goto :goto_1

    :cond_1
    return-void
.end method
