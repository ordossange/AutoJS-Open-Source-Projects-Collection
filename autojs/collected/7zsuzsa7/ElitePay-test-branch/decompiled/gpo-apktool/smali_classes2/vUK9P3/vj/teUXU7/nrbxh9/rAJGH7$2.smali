.class LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

.field final synthetic val$position:I


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;I)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    iput p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->val$position:I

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;

    move-result-object p1

    iget v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->val$position:I

    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;

    move-result-object v0

    iget v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$2;->val$position:I

    invoke-interface {p1, v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;->removePhone(Ljava/util/List;I)V

    :cond_1
    return-void
.end method
