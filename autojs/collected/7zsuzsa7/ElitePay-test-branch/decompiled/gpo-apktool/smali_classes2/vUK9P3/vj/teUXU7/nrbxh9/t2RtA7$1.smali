.class LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$dvjL90;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;

.field final synthetic val$i:I


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;I)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;

    iput p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;->val$i:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;)LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$zdETH1;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;)LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$zdETH1;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7;)Ljava/util/List;

    move-result-object v0

    iget v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$1;->val$i:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/t2RtA7$zdETH1;->selectPhone(Ljava/lang/String;)V

    :cond_1
    return-void
.end method
