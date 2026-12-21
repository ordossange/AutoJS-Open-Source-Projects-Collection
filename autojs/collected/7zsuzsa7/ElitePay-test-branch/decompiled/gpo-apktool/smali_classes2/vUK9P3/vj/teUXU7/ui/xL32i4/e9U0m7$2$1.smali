.class LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->deltePhone(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->notifyItemRangeRemoved(II)V

    return-void
.end method
