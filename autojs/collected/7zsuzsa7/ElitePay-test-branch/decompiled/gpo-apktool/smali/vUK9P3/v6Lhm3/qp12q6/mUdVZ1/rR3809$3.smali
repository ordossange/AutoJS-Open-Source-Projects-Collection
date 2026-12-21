.class LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/ybNBA8/tesxu8/pfqPd3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->sgO3u0(IIIIII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

.field final synthetic val$list_big:Ljava/util/List;

.field final synthetic val$list_little:Ljava/util/List;


# direct methods
.method constructor <init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;Ljava/util/List;Ljava/util/List;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iput-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iput-object p3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemSelected(I)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    add-int v2, p1, v0

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$502(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;I)I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result p1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$600(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    const/4 v3, 0x1

    if-ne v0, v1, :cond_5

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v4

    iget-object v5, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v5}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    invoke-direct {v1, v4, v5}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    sub-int/2addr v0, v3

    if-le p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result p1

    sub-int/2addr p1, v3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    add-int v3, p1, v0

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result p1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    if-ne p1, v0, :cond_2

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v4

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result p1

    if-ne v3, p1, :cond_3

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v4

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result p1

    if-ne v3, p1, :cond_4

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_4
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_5
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    const/16 v1, 0xc

    if-ne v2, v0, :cond_8

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    new-instance v4, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget-object v5, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v5}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    invoke-direct {v4, v5, v1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v0, v4}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    sub-int/2addr v0, v3

    if-le p1, v0, :cond_6

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result p1

    sub-int/2addr p1, v3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_6
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    add-int v3, p1, v0

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result p1

    if-ne v3, p1, :cond_7

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v4

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_7
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_8
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$600(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v0

    if-ne v2, v0, :cond_b

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v4

    invoke-direct {v1, v3, v4}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {v0, v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    sub-int/2addr v0, v3

    if-le p1, v0, :cond_9

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result p1

    sub-int/2addr p1, v3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v0

    invoke-virtual {v0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setCurrentItem(I)V

    :cond_9
    add-int/2addr v3, p1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result p1

    if-ne v3, p1, :cond_a

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto :goto_1

    :cond_a
    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto :goto_1

    :cond_b
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object p1

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;

    invoke-direct {v0, v3, v1}, LvUK9P3/v6Lhm3/qp12q6/nrbxh9/snM7c2;-><init>(II)V

    invoke-virtual {p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result p1

    add-int/2addr v3, p1

    iget-object v6, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_big:Ljava/util/List;

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    :goto_1
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    move-result-object p1

    if-eqz p1, :cond_c

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;->onTimeSelectChanged()V

    :cond_c
    return-void
.end method
