.class public LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;",
        ">;"
    }
.end annotation


# instance fields
.field private applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

.field private flag:Ljava/lang/String;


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

.method private apply()V
    .locals 15

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getResRequirementDatas()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_12

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getResRequirementDatas()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_12

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->llAddress:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getUnitStreetNumber()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getStreetName()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getProvince()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getTownCity()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getBarangay()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v7}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getZipCode()I

    move-result v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "DDeMc"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object v8, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v8}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getGpscoordinate()Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getResRequirementDatas()Ljava/util/List;

    move-result-object v9

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    const/16 v11, 0x8

    if-nez v10, :cond_1

    iget-object v10, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v10, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v10, v10, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvLot:Landroid/widget/TextView;

    invoke-virtual {v10, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlLot:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_1
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvStreet:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlStreet:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_2
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvProvince:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlProvince:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_3
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvCity:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_4

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlCity:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_4
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvBarangay:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_5

    :cond_5
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlBarangay:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_5
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvZipCode:Landroid/widget/TextView;

    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_6

    :cond_6
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlZipCode:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_6
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvStoreCoordinates:Landroid/widget/TextView;

    invoke-virtual {v0, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_7

    :cond_7
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlStoreCoordinates:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_7
    if-eqz v9, :cond_12

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_12

    move v10, v1

    move-object v0, v7

    move-object v2, v0

    move-object v3, v2

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    move-object v8, v6

    :goto_8
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v12

    if-ge v10, v12, :cond_d

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDeMO"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getValidityDate()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v7}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v7

    move-object v14, v7

    move-object v7, v5

    move-object v5, v14

    :cond_8
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDeMo"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getValidityDate()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v6}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v6

    :cond_9
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDeMi"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getTin()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getTaxType()Ljava/lang/String;

    move-result-object v3

    :cond_a
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDeMC"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_b

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v8}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v8

    :cond_b
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getBusinessRequirementName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDeM3"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_c

    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$eL8NN0;->getAttachmentPhoto()Ljava/lang/String;

    move-result-object v4

    :cond_c
    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_8

    :cond_d
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_e

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v9, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v9, v9, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvBarangayDate:Landroid/widget/TextView;

    invoke-virtual {v9, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_9

    :cond_e
    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v7, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v7, v7, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlBarangayDate:Landroid/widget/RelativeLayout;

    invoke-virtual {v7, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_f

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v7, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v7, v7, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvBusinessDate:Landroid/widget/TextView;

    invoke-virtual {v7, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_a

    :cond_f
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlBusinessDate:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_a
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_10

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvTinNum:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_b

    :cond_10
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlTinNum:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_b
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_11

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvTaxType:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_c

    :cond_11
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlTaxType:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v11}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_c
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->llPhotoApply:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivStoreImgApply:Landroid/widget/ImageView;

    const v2, 0x7f070207

    invoke-static {v0, v4, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivBarangay:Landroid/widget/ImageView;

    invoke-static {v0, v5, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivBusinessPermit:Landroid/widget/ImageView;

    invoke-static {v0, v6, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivDti:Landroid/widget/ImageView;

    invoke-static {v0, v8, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v0

    if-eqz v0, :cond_12

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;->getSelfieImage()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivSelfre:Landroid/widget/ImageView;

    invoke-static {v0, v1, v3, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_12
    return-void
.end method

.method private iUsqZ4()V
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v0

    const v1, 0x7f070207

    if-eqz v0, :cond_b

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->llAuthorized:Landroid/widget/LinearLayout;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getFirstName()Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v3

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getMiddleName()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v4

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getLastName()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getMobileNumber()Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v6}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v6

    invoke-virtual {v6}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getLandlineNumber()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v7}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v7

    invoke-virtual {v7}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getGcashAccountNumber()Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v8}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v8

    invoke-virtual {v8}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getEmailAddress()Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v9

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getIdType()Ljava/lang/String;

    move-result-object v9

    iget-object v10, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v10}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v10

    invoke-virtual {v10}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getIdNumber()Ljava/lang/String;

    move-result-object v10

    iget-object v11, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v11}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v11

    invoke-virtual {v11}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getRelationshipToOwner()Ljava/lang/String;

    move-result-object v11

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v12

    const/16 v13, 0x8

    if-nez v12, :cond_1

    iget-object v12, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v12, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v12, v12, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvFirstNameAuthorized:Landroid/widget/TextView;

    invoke-virtual {v12, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlFirstNameAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvMidNameAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlMidNameAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_2
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvLastNameAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlLastNameAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_3
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvMobileNumAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_4

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlMobileNumAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_4
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvLandlineNumAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_5

    :cond_5
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlLandlineNumAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_5
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvGcashNumAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_6

    :cond_6
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlGcashNumAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_6
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvEmailAddressAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_7

    :cond_7
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlEmailAddressAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_7
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvIdTypeAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_8

    :cond_8
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlIdTypeAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_8
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_9

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvIdNumAuthorized:Landroid/widget/TextView;

    invoke-virtual {v0, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_9

    :cond_9
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlIdNumAuthorized:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_9
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_a

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvRelationship:Landroid/widget/TextView;

    invoke-virtual {v0, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_a

    :cond_a
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlRelationship:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v13}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_a
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->llAuthorizedKyc:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;->getIdentificationFrontImage()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivFrontPicOwner:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;->getIdentificationFrontBack()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivBackPicOwner:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getFrontIdImageURL()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivFrontPicAuthorized:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getBackIdImageURL()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivBackPicAuthorized:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAuthRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$sO2YL9;->getAuthorizationLetterURL()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivAuthorizedLetter:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    goto :goto_b

    :cond_b
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v0

    if-eqz v0, :cond_c

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;->getIdentificationFrontImage()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivFrontPicOwner:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerImagesDetail()LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6$qJ1xX1;->getIdentificationFrontBack()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivBackPicOwner:Landroid/widget/ImageView;

    invoke-static {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_c
    :goto_b
    return-void
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeMQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    const-string v1, "DDeMF"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->flag:Ljava/lang/String;

    return-void
.end method

.method private next()V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getStatusName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeMP"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->flag:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "DDeMB"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeMj"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDeMb"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDeMN"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDeks"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDekn"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "DDekD"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v1, :cond_3

    const-string v1, "DDek7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "DDek8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    const-class v7, LvUK9P3/vj/teUXU7/ui/xL32i4/dTPoB8;

    invoke-direct {v0, v1, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getTdStatus()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v6, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getEcPayStatus()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v5, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    if-eqz v1, :cond_5

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getRetailerID()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto/16 :goto_2

    :cond_2
    :goto_1
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/zBxOk3;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getRetailerID()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeke"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getUserProfileId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDekm"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_2

    :cond_3
    const-string v1, "DDekI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->flag:Ljava/lang/String;

    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getTdStatus()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v6, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getEcPayStatus()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v5, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    const-class v5, LvUK9P3/vj/teUXU7/ui/xL32i4/dTPoB8;

    invoke-direct {v0, v1, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDek0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    if-eqz v1, :cond_5

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getRetailerID()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    :cond_5
    :goto_2
    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private owner()V
    .locals 19

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDate:Landroid/widget/TextView;

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getHistoryCreatedDate()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getStatusName()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAgentName()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAgentID()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "DDekL"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getStoreName()Ljava/lang/String;

    move-result-object v4

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getBusinessType()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v6}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerFirstName()Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v7}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerMiddleName()Ljava/lang/String;

    move-result-object v7

    iget-object v8, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v8}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getOwnerLastName()Ljava/lang/String;

    move-result-object v8

    iget-object v9, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getMobileNumber()Ljava/lang/String;

    move-result-object v9

    iget-object v10, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v10}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getLandlineNumber()Ljava/lang/String;

    move-result-object v10

    iget-object v11, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v11}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getGcashAccountNumber()Ljava/lang/String;

    move-result-object v11

    iget-object v12, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getEmailAddress()Ljava/lang/String;

    move-result-object v12

    iget-object v13, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v13}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getIdtype()Ljava/lang/String;

    move-result-object v13

    iget-object v14, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v14}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getIdnumber()Ljava/lang/String;

    move-result-object v14

    iget-object v15, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mContext:Landroid/content/Context;

    move-object/from16 v16, v14

    iget-object v14, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v14}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getAgentPhoto()Ljava/lang/String;

    move-result-object v14

    move-object/from16 v17, v13

    iget-object v13, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v13, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v13, v13, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->ivPhoto:Landroid/widget/ImageView;

    move-object/from16 v18, v12

    const v12, 0x7f070206

    invoke-static {v15, v14, v13, v12}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_3

    iget-object v12, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v12, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v12, v12, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    invoke-virtual {v12, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v12, "DDekt"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvReasonTitle:Landroid/widget/TextView;

    const/4 v12, 0x0

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvReason:Landroid/widget/TextView;

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvReason:Landroid/widget/TextView;

    iget-object v12, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v12}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getReason()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    const v12, 0x7f0700b8

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    invoke-virtual/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v13, 0x7f050077

    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getColor(I)I

    move-result v12

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_1

    :cond_1
    const-string v12, "DDekx"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    const v12, 0x7f0700d4

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    invoke-virtual/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v13, 0x7f05002a

    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getColor(I)I

    move-result v12

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_1

    :cond_2
    const-string v12, "DDek2"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    const v12, 0x7f0700aa

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvDeactivate:Landroid/widget/TextView;

    invoke-virtual/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v13, 0x7f05007a

    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getColor(I)I

    move-result v12

    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_3
    :goto_1
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvName:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvId:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v12, "DDekT"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-direct {v2, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    const/16 v2, 0x8

    if-nez v1, :cond_6

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvStoreName:Landroid/widget/TextView;

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_6
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlStoreName:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_2
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_7

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvBusinessType:Landroid/widget/TextView;

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_7
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlBusinessType:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_3
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvOwnerFirstName:Landroid/widget/TextView;

    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_4

    :cond_8
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlOwnerFirstName:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_4
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvOwnerMidName:Landroid/widget/TextView;

    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_5

    :cond_9
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlOwnerMidName:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_5
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_a

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvOwnerLastName:Landroid/widget/TextView;

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_6

    :cond_a
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlOwnerLastName:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_6
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_b

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvMobileNum:Landroid/widget/TextView;

    invoke-virtual {v1, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_7

    :cond_b
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlMobileNum:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_7
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_c

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvLandlineNum:Landroid/widget/TextView;

    invoke-virtual {v1, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_8

    :cond_c
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlLandlineNum:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_8
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_d

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvGcashNum:Landroid/widget/TextView;

    invoke-virtual {v1, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_9

    :cond_d
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlGcashNum:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_9
    invoke-static/range {v18 .. v18}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_e

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvEmailAddress:Landroid/widget/TextView;

    move-object/from16 v3, v18

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_a

    :cond_e
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlEmailAddress:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_a
    invoke-static/range {v17 .. v17}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_f

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvIdType:Landroid/widget/TextView;

    move-object/from16 v3, v17

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_b

    :cond_f
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlIdType:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_b
    invoke-static/range {v16 .. v16}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_10

    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->tvIdNum:Landroid/widget/TextView;

    move-object/from16 v2, v16

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_c

    :cond_10
    iget-object v1, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->rlIdNum:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_c
    return-void
.end method

.method private v8GIl3()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;->getStatusName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->applyHistory:LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;

    if-eqz v1, :cond_7

    const-string v1, "DDekY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->flag:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "DDekE"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDekA"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDek6"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDek5"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v1, :cond_3

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->next:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_2
    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->next:Landroid/widget/TextView;

    const-string v1, "DDek9"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_3
    const-string v1, "DDekr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->flag:Ljava/lang/String;

    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->next:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3

    :cond_5
    :goto_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->next:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_6
    :goto_3
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->owner()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->iUsqZ4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->apply()V

    :cond_7
    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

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
    const v0, 0x7f0c002e

    return v0
.end method

.method synthetic lambda$onCreate$0$com-vj-gcashperaoutlet-ui-activity-ApplyHistoryDetailActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->finish()V

    return-void
.end method

.method synthetic lambda$onCreate$1$com-vj-gcashperaoutlet-ui-activity-ApplyHistoryDetailActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->next()V

    return-void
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->back:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17$$w5EQ72;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->v8GIl3()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/stbKE0;->next:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17$$iBdHN6;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;)V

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
