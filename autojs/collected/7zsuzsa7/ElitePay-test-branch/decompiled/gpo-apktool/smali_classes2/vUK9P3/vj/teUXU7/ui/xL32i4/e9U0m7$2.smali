.class LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$biv4H5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public deltePhone(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Ljp/wasabeef/recyclerview/animators/FadeInAnimator;

    invoke-direct {v1}, Ljp/wasabeef/recyclerview/animators/FadeInAnimator;-><init>()V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;

    move-result-object v0

    const-wide/16 v1, 0x1f4

    invoke-virtual {v0, v1, v2}, Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;->setRemoveDuration(J)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    move-result-object v0

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->notifyItemRemoved(I)V

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$2;)V

    const-wide/16 v1, 0x320

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
