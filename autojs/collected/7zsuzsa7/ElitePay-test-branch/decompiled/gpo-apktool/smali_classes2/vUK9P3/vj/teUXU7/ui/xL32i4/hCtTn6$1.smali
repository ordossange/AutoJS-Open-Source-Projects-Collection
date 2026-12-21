.class LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;)Landroid/content/Context;

    move-result-object v1

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
