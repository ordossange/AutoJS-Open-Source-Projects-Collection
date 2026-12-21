.class public LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# instance fields
.field private data:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;",
            ">;"
        }
    .end annotation
.end field

.field private listView:Z

.field private showCuttom:Z


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->data:Ljava/util/List;

    return-void
.end method


# virtual methods
.method protected bridge synthetic convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->getAmount()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "Dnik"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const v2, 0x7f090571

    invoke-virtual {p1, v2, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    const v0, 0x7f0905f6

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v0, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->showCuttom:Z

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getAdapterPosition()I

    move-result v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->data:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    const v4, 0x7f0905ad

    if-ne v0, v3, :cond_1

    invoke-virtual {p1, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object v0

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    const-string v0, "Dnig"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v4, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p1, v2, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    :goto_1
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->listView:Z

    const v1, 0x7f0700c1

    const v2, 0x7f070299

    const v3, 0x7f09042f

    if-eqz v0, :cond_4

    const v0, 0x7f0905b3

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->getSkuDescription()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v0, v4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->isCheck()Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_2

    :cond_3
    invoke-virtual {p1, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_2

    :cond_4
    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;->isCheck()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-virtual {p1, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_2

    :cond_5
    invoke-virtual {p1, v3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    :goto_2
    return-void
.end method

.method public isList(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->listView:Z

    return-void
.end method

.method public isShowCutom(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/jJCQI7;->showCuttom:Z

    return-void
.end method
