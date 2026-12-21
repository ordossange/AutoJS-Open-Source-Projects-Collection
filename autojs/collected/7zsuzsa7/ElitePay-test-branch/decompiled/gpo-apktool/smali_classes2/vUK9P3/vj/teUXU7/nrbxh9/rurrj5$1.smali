.class LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;

.field final synthetic val$item:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;->val$item:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;)LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;->val$item:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getQuestionNumber()J

    move-result-wide p4

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    iget-object p4, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;->val$item:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;

    invoke-virtual {p4}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getMultipleChoices()Ljava/util/List;

    move-result-object p4

    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;

    invoke-virtual {p3}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;->getChoice()J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-interface {p1, p2, p3}, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;->updateAnswer(Ljava/lang/Long;Ljava/lang/Long;)V

    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
