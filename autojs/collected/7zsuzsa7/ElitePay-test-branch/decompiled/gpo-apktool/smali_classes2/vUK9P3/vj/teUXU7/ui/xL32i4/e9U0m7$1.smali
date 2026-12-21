.class LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Ljp/wasabeef/recyclerview/animators/FadeInDownAnimator;

    invoke-direct {v0}, Ljp/wasabeef/recyclerview/animators/FadeInDownAnimator;-><init>()V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gAKP19;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;

    move-result-object p1

    const-wide/16 v0, 0x1f4

    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;->setAddDuration(J)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)Ljava/util/List;

    move-result-object p1

    const-string v0, "DDeDu"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9U0m7;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;->notifyItemInserted(I)V

    return-void
.end method
