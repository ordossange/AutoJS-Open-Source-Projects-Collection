.class LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;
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
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iput-object p2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iput-object p3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemSelected(I)V
    .locals 18

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    add-int/lit8 v3, p1, 0x1

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$600(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v2

    if-ne v1, v2, :cond_4

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    add-int/2addr v3, v1

    add-int/lit8 v6, v3, -0x1

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v2

    if-ne v1, v2, :cond_1

    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v7

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v8

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_1
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    if-ne v1, v6, :cond_2

    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v7

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/16 v8, 0x1f

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_2
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    if-ne v1, v6, :cond_3

    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v8

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/4 v7, 0x1

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_3
    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/4 v7, 0x1

    const/16 v8, 0x1f

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_4
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v2

    if-ne v1, v2, :cond_6

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    add-int/2addr v3, v1

    add-int/lit8 v6, v3, -0x1

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$700(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    if-ne v6, v1, :cond_5

    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$900(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v7

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/16 v8, 0x1f

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto/16 :goto_1

    :cond_5
    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/4 v7, 0x1

    const/16 v8, 0x1f

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto :goto_1

    :cond_6
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$600(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v2

    if-ne v1, v2, :cond_8

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$800(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v1

    if-ne v3, v1, :cond_7

    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v5

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    add-int/lit8 v6, v1, 0x1

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v8

    iget-object v9, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/4 v7, 0x1

    invoke-static/range {v4 .. v10}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto :goto_1

    :cond_7
    iget-object v11, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v11}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v12

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getCurrentItem()I

    move-result v1

    add-int/lit8 v13, v1, 0x1

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/4 v14, 0x1

    const/16 v15, 0x1f

    move-object/from16 v16, v1

    move-object/from16 v17, v2

    invoke-static/range {v11 .. v17}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    goto :goto_1

    :cond_8
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$500(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)I

    move-result v2

    iget-object v6, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_big:Ljava/util/List;

    iget-object v7, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->val$list_little:Ljava/util/List;

    const/4 v4, 0x1

    const/16 v5, 0x1f

    invoke-static/range {v1 .. v7}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$1100(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;IIIILjava/util/List;Ljava/util/List;)V

    :goto_1
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;

    move-result-object v1

    invoke-interface {v1}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;->onTimeSelectChanged()V

    :cond_9
    return-void
.end method
