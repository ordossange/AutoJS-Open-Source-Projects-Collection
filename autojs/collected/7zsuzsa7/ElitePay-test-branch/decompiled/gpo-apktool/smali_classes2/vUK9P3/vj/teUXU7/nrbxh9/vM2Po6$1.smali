.class LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$dvjL90;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

.field final synthetic val$i:I


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;I)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    iput p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->val$i:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;)LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$biv4H5;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    iget v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->val$i:I

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->access$102(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;I)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;)LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$biv4H5;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;)I

    move-result v0

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$biv4H5;->deltePhone(I)V

    :cond_1
    return-void
.end method
