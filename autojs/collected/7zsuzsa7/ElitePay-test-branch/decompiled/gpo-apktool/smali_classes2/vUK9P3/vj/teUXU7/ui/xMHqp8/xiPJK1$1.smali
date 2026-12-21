.class LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1$1;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/ehi0B9/m64sh1;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xiPJK1;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
