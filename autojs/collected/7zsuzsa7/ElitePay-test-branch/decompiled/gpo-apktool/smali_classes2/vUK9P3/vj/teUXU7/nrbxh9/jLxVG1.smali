.class public LvUK9P3/vj/teUXU7/nrbxh9/jLxVG1;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/util/List;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;",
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

    const-string p1, "Dniu"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/jLxVG1;->type:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/jLxVG1;->context:Landroid/content/Context;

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
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/jLxVG1;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_3

    const v0, 0x7f090661

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getTransactionType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Dnic"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getMoney()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f09006c

    invoke-virtual {v0, v2, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    move-result-object v0

    const v1, 0x7f0900e9

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCreateTimeUs()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const v1, 0x7f09036e

    if-eqz v0, :cond_2

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->isDap()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerPlaintextMobile()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerMobile()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    goto :goto_1

    :cond_2
    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    :cond_3
    :goto_1
    return-void
.end method
