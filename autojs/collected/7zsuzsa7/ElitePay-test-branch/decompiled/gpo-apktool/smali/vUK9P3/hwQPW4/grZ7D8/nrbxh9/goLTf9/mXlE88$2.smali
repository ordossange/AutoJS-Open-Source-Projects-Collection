.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->addOnLongClickListener(I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;


# direct methods
.method constructor <init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getOnItemChildLongClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getOnItemChildLongClickListener()LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-static {v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88$2;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    invoke-static {v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)I

    move-result v2

    invoke-interface {v0, v1, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$rFSq98;->onItemChildLongClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method
