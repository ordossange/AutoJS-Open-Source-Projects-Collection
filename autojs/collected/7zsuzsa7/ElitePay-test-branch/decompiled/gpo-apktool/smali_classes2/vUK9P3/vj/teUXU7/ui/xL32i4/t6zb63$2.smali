.class LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)Landroid/os/Handler;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)Ljava/lang/Runnable;

    move-result-object v0

    const-wide/16 v1, 0x320

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)Landroid/os/Handler;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)Ljava/lang/Runnable;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void
.end method
