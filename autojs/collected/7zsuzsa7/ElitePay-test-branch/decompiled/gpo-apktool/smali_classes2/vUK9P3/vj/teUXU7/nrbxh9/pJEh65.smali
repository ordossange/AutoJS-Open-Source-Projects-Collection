.class public LvUK9P3/vj/teUXU7/nrbxh9/pJEh65;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p2, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/pJEh65;->context:Landroid/content/Context;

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
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/pJEh65;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0901d3

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getBankName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getBankCode()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Dnid"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f09057e

    invoke-virtual {p1, v2, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    const v1, 0x7f0905b3

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getRemarks()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    const v1, 0x7f09057b

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getAvailability()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/pJEh65;->mContext:Landroid/content/Context;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getLogo()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2, v0}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    return-void
.end method
