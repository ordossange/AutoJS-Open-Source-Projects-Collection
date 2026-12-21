.class LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$dvjL90;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;

.field final synthetic val$i:I


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;I)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;

    iput p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;->val$i:I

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;)LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$h6Xwi8;

    move-result-object p1

    if-eqz p1, :cond_1

    iget p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;->val$i:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3;)LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$h6Xwi8;

    move-result-object p1

    iget v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$1;->val$i:I

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/ilCuX3$h6Xwi8;->onItemClick(I)V

    :cond_1
    return-void
.end method
