.class LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3$2;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/q73Ag3;)Landroid/os/Handler;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void
.end method
