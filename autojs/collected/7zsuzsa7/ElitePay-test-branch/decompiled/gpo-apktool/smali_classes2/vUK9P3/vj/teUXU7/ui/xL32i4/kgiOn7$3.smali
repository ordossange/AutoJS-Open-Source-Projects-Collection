.class LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    iget p1, p1, Landroid/os/Message;->what:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->access$202(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;Z)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->etSearch:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xf

    invoke-virtual {p1, v1, v0, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;->getFrontlinerList(Ljava/lang/String;II)V

    :cond_1
    return-void
.end method
