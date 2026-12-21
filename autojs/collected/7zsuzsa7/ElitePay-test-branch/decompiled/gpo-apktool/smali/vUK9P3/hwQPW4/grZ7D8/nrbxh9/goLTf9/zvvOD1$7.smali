.class LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$7;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->hX6h53(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# direct methods
.method constructor <init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$7;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$7;->this$0:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-static {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$lZ46U4;->onLoadMoreRequested()V

    return-void
.end method
