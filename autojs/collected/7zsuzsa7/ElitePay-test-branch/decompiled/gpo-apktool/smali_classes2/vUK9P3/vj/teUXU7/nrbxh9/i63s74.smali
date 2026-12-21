.class public LvUK9P3/vj/teUXU7/nrbxh9/i63s74;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method public constructor <init>(ILjava/util/List;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    iput-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;->context:Landroid/content/Context;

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
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090204

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;->context:Landroid/content/Context;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->getPhoto()Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f070206

    invoke-static {v1, v2, v0, v3}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    const v0, 0x7f09036e

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object v0

    const v1, 0x7f0903bf

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->getMobile()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->isNewRetailer()Z

    move-result p2

    const v0, 0x7f0905f9

    if-eqz p2, :cond_1

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    :goto_1
    return-void
.end method
