.class public LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# instance fields
.field private collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;",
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
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0900cb

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->isFavorite()Z

    move-result v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setFlag(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setMarchantName(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getImg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setMarchantImg(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getProductId()I

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, "Dni2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setServiceId(Ljava/lang/String;)V

    return-void
.end method
