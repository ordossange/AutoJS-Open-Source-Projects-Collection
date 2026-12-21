.class LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8$2;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    iget p1, p1, Landroid/os/Message;->what:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hy4ng8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hy4ng8;->etPrn:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-interface {p1}, Landroid/text/Editable;->length()I

    move-result p1

    const/16 v0, 0xe

    if-eq p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;

    const-string v0, "DDe9P"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/bQOgB8;)V

    :cond_2
    :goto_1
    return-void
.end method
