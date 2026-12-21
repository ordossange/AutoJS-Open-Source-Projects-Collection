.class LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$4;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$4;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$4;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->access$300(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)Landroid/os/Handler;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void
.end method
