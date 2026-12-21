.class public LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5$a6Sm82;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1$m7Qvz0;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5$a6Sm82;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1$m7Qvz0;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;"
    }
.end annotation


# instance fields
.field private dspCreateRetailerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;

.field private etEmailAddress:Ljava/lang/String;

.field private firstName:Ljava/lang/String;

.field private frontOrBack:I

.field private gcashPhoneNum:Ljava/lang/String;

.field private getIdTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;

.field private id:Ljava/lang/String;

.field private idNum:Ljava/lang/String;

.field private idType:Ljava/lang/String;

.field private imgUrl1:Ljava/lang/String;

.field private imgUrl2:Ljava/lang/String;

.field private imgUrl3:Ljava/lang/String;

.field private lastName:Ljava/lang/String;

.field private midName:Ljava/lang/String;

.field private mobile:Ljava/lang/String;

.field private needKyc:Ljava/lang/String;

.field private owner:Ljava/lang/String;

.field private ownerMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private phoneKey1:Ljava/lang/String;

.field private phoneKey2:Ljava/lang/String;

.field private phoneKey3:Ljava/lang/String;

.field private picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

.field private updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

.field private updateRetailerDetailsToReApproveModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;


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

    const-string v0, "DDe74"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    return-void
.end method

.method private c66XJ5()V
    .locals 20

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v8, "DDe8E"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v2, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    invoke-virtual {v7}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;->getDspAgent()LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$qxRk01;

    move-result-object v7

    const-string v8, "DDe8A"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v7, :cond_1

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v9, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;->getDspAgent()LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$qxRk01;

    move-result-object v9

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$qxRk01;->getAgentID()I

    move-result v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v9, "DDe86"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v3, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v9, "DDe85"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v7, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v4, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v9, "DDe89"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v7, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v9, "DDe8r"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v5, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v10, "DDe8X"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-interface {v7, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v5, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v11, "DDe8H"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v11, "DDe8K"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v5, v11, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v12, "DDe8J"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-interface {v7, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v12, "DDe84"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-interface {v5, v12, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v13, "DDe8w"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-interface {v7, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v13, "DDe81"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-interface {v5, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v14, "DDe8R"

    invoke-static/range {v14 .. v14}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v7, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v14, "DDe8W"

    invoke-static/range {v14 .. v14}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v5, v14, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v15, "DDe8U"

    invoke-static/range {v15 .. v15}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-interface {v7, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v15, "DDe8f"

    invoke-static/range {v15 .. v15}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-interface {v5, v15, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    move-object/from16 v16, v8

    const-string v8, "DDe8G"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v5, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    move-object/from16 v17, v4

    const-string v4, "DDe8Z"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v5, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    move-object/from16 v18, v3

    const-string v3, "DDe8z"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v7, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v5, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "DDe8h"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v19, v5

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    invoke-interface {v6, v9, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->etEmailAddress:Ljava/lang/String;

    invoke-interface {v6, v10, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->firstName:Ljava/lang/String;

    invoke-interface {v6, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    invoke-interface {v6, v11, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->gcashPhoneNum:Ljava/lang/String;

    invoke-interface {v6, v12, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idNum:Ljava/lang/String;

    invoke-interface {v6, v13, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idType:Ljava/lang/String;

    invoke-interface {v6, v14, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v5, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v5, v5, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLandlineNum:Landroid/widget/EditText;

    invoke-virtual {v5}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v6, v15, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->lastName:Ljava/lang/String;

    invoke-interface {v6, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->midName:Ljava/lang/String;

    invoke-interface {v6, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DDe8p"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mobile:Ljava/lang/String;

    invoke-interface {v6, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DDe8y"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->owner:Ljava/lang/String;

    invoke-interface {v6, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DDe8l"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDe8q"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v3, v18

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDe8V"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v3, v17

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDe8v"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v3, v19

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDe8M"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "DDe8k"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->needKyc:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "DDe8g"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v2, :cond_4

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    const-string v4, "DDe8d"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v4

    const-string v5, "DDe8a"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDe8S"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    move-object/from16 v2, v16

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const-string v2, "DDe8u"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    new-instance v2, Landroid/content/Intent;

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/zBxOk3;

    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v3, "DDe8c"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->id:Ljava/lang/String;

    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v3, "DDe8O"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDe8o"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v3, "DDe8i"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    check-cast v1, Ljava/io/Serializable;

    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_4
    move-object/from16 v2, v16

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateRetailerDetailsToReApproveModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;->getRetailerID()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->updateRetailerDetailsToReApprove(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method private f6i562()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->hGZ0k1(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0, p0, p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->nhFsY4(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->TAG:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->show(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private fzU2s1(LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;->getAuthorizeRepresentative()LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;

    move-result-object p1

    if-eqz p1, :cond_9

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->inputFirstName:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getFirstName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMiddleName:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getMiddleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLastName:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getLastName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMobileNumber:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getMobileNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLandlineNum:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getLandlineNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etGcashPhoneNum:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getGcashAccountNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etEmailAddress:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getEmailAddress()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idType:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getIdType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idNum:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getIdNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etOwner:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getRelationshipToOwner()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getFrontIdImageURL()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getFrontIdImageURL()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    :cond_1
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getBackIdImageURL()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getBackIdImageURL()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    :cond_2
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getAuthorizationLetterURL()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getAuthorizationLetterURL()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    :cond_3
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getShowFrontIdImageURL()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getShowFrontIdImageURL()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    :cond_4
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getShowBackIdImageURL()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getShowBackIdImageURL()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    :cond_5
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getShowAuthorizationLetterURL()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9$x1gud2;->getShowAuthorizationLetterURL()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    :cond_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    const v0, 0x7f070207

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-nez p1, :cond_7

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdFrontPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlReuploadFrontPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivFrontPic:Landroid/widget/ImageView;

    invoke-static {p0, p1, v3, v0}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_7
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_8

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdBackPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlReuploadBackPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivBackPic:Landroid/widget/ImageView;

    invoke-static {p0, p1, v3, v0}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_8
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_9

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddAuthorizationPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlAddAuthorizationLetter:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivAuthorizationPic:Landroid/widget/ImageView;

    invoke-static {p0, p1, v1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_9
    return-void
.end method

.method private getState()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->inputFirstName:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7w"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMiddleName:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe71"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLastName:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7R"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMobileNumber:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7W"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLandlineNum:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7U"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etGcashPhoneNum:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7f"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etEmailAddress:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7G"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idType:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7Z"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idNum:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7z"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etOwner:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v1

    const-string v2, "DDe7h"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe7p"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe7y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe7l"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe7q"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe7V"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe7v"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const v1, 0x7f070207

    const/4 v2, 0x0

    const/16 v3, 0x8

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdFrontPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlReuploadFrontPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivFrontPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdBackPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlReuploadBackPic:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivBackPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v4, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddAuthorizationPic:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlAddAuthorizationLetter:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivAuthorizationPic:Landroid/widget/ImageView;

    invoke-static {p0, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_3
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe7M"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7k"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    const-string v1, "DDe7g"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->needKyc:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe7d"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->id:Ljava/lang/String;

    return-void
.end method

.method private initModel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->dspCreateRetailerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getIdTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateRetailerDetailsToReApproveModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;

    return-void
.end method

.method private initProgress()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const-string v1, "DDe7a"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgressText(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const/16 v1, 0x5a

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgress(I)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->dspCreateRetailerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;->setCreateRetailerListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1$m7Qvz0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getIdTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;->setGetIdTypeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5$a6Sm82;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->setPicturerUpLoadListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateRetailerDetailsToReApproveModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->setUpdateRetailerDetailsToReApproveListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdFrontPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llReuploadFrontPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdBackPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$tYqgC5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llReuploadBackPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$pIt3w2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$pIt3w2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddAuthorizationPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$ju9SJ6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$ju9SJ6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llReuploadAuthorizationPic:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$tJrIS4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$tJrIS4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->next:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$vuFSu9;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$vuFSu9;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivIdType:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$tqA3z4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$tqA3z4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivHistory:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$aYqmP0;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1$$aYqmP0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private next()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->inputFirstName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->firstName:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMiddleName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->midName:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLastName:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->lastName:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMobileNumber:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mobile:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etGcashPhoneNum:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->gcashPhoneNum:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etEmailAddress:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->etEmailAddress:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etOwner:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->owner:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idType:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idType:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idNum:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idNum:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->firstName:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    const v0, 0x7f1102e8

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->midName:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    const v0, 0x7f1102ec

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->lastName:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    const v0, 0x7f1102eb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_4

    const v0, 0x7f1102ed

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->gcashPhoneNum:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5

    const v0, 0x7f1102e9

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_5
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->etEmailAddress:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_6

    const v0, 0x7f1102e7

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_6
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->etEmailAddress:Ljava/lang/String;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zQlss3(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_7

    const-string v0, "DDe7S"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_7
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->owner:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_8

    const v0, 0x7f1102ee

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_8
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idType:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_9

    const v0, 0x7f110300

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_9
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idNum:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_a

    const v0, 0x7f1102ea

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_a
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_b

    const v0, 0x7f1102d7

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_b
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_c

    const v0, 0x7f1102d6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_c
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_d

    const v0, 0x7f1102d5

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_d
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    if-eqz v0, :cond_e

    const-string v1, "DDe7u"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->owner:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7c"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7O"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->etEmailAddress:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7o"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->firstName:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7i"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7C"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->gcashPhoneNum:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe73"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idNum:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7Q"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->idType:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLandlineNum:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe7F"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7P"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->lastName:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7B"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->midName:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7j"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mobile:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    const-string v1, "DDe7b"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    if-nez v0, :cond_f

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->dspCreateRetailerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ayGtP1;->createRetailerNotOwner(Ljava/util/Map;)V

    goto :goto_1

    :cond_f
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->c66XJ5()V

    :goto_1
    return-void
.end method

.method private p0VEd2()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    if-eqz v0, :cond_1

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->fzU2s1(LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getState()V

    :goto_1
    return-void
.end method

.method private saveState()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->inputFirstName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe7N"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMiddleName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8s"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLastName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8n"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etMobileNumber:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8D"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etLandlineNum:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe87"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etGcashPhoneNum:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe88"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etEmailAddress:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8e"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idType:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8m"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idNum:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8I"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->etOwner:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe80"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe8L"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe8t"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe8x"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe82"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe8T"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDe8Y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private vFyEo7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public createRetailerpSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe8C"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "DDe83"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe8Q"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDe8F"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v0, :cond_2

    new-instance v0, Landroid/content/Intent;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    const-class v5, LvUK9P3/vj/teUXU7/ui/xL32i4/iaFuZ0;

    invoke-direct {v0, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    if-eqz v4, :cond_1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getDuplicateRetailerID()I

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getDuplicateUserProfileID()I

    move-result p1

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->ownerMap:Ljava/util/Map;

    check-cast p1, Ljava/io/Serializable;

    const-string v1, "DDe8P"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_2
    const-string v0, "DDe8B"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/aJH2F5;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDe8j"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_3
    new-instance v0, Landroid/content/Intent;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    const-class v5, LvUK9P3/vj/teUXU7/ui/xL32i4/mQURu8;

    invoke-direct {v0, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getUserProfileID()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v2, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xSvXK0;->getRetailerID()I

    move-result p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->startActivity(Landroid/content/Intent;)V

    :goto_1
    return-void
.end method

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

.method public getIdTypeSuccrss(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    const-string p1, "DDe8b"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;-><init>()V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setArguments(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const-string v1, "DDe8N"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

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
    const v0, 0x7f0c003a

    return v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->finish()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$3$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$4$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$5$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$6$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$7$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->next()V

    return-void
.end method

.method synthetic lambda$initListener$8$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getIdTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nnUwt5;->getIDTypes()V

    return-void
.end method

.method synthetic lambda$initListener$9$com-vj-gcashperaoutlet-ui-activity-DspApplicationWithAgaintActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->vFyEo7()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->p0VEd2()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->initProgress()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->lNRRb5()V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->saveState()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const p1, 0x7f11018a

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method

.method public varargs onEasyPermissionGranted(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->f6i562()V

    return-void
.end method

.method public onEvent(LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result v0

    const/16 v1, 0x2717

    if-eq v0, v1, :cond_2

    const/16 v1, 0x2731

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->idType:Landroid/widget/EditText;

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getImg()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->ndIJB2(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->picturerUpLoad(Ljava/lang/String;)V

    return-void

    :cond_3
    const p1, 0x7f1102dd

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    :goto_1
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

.method protected onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStart()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    :cond_1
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

.method public picturerUpLoadFail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f110305

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public picturerUpLoadSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->frontOrBack:I

    const v1, 0x7f070207

    const/4 v2, 0x0

    const/16 v3, 0x8

    if-nez v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey1:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdFrontPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlReuploadFrontPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl1:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivFrontPic:Landroid/widget/ImageView;

    invoke-static {p1, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    goto :goto_1

    :cond_1
    const/4 v4, 0x1

    if-ne v0, v4, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey2:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddIdBackPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlReuploadBackPic:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl2:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivBackPic:Landroid/widget/ImageView;

    invoke-static {p1, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    goto :goto_1

    :cond_2
    const/4 v4, 0x2

    if-ne v0, v4, :cond_3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->phoneKey3:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->llAddAuthorizationPic:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->rlAddAuthorizationLetter:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->imgUrl3:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/dsg5D3;->ivAuthorizationPic:Landroid/widget/ImageView;

    invoke-static {p1, v0, v2, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_3
    :goto_1
    return-void
.end method

.method public updateRetailerDetailsToReApproveSuccrss(LvUK9P3/vj/teUXU7/uGmoy8/ohW3Y7;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/i9yBs4;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g9I2R1;->startActivity(Landroid/content/Intent;)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/kBeCI3;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/kBeCI3;-><init>()V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method
