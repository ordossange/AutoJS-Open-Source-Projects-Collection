.class LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2$1;
.super Landroid/os/Handler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;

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

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;->access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;I)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;)V

    :cond_1
    return-void
.end method
