.class LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$q2BgF9;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBack()Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;

    new-instance v1, Landroid/content/Intent;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;

    const-class v3, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lFRV12;->startActivity(Landroid/content/Intent;)V

    const/4 v0, 0x0

    return v0
.end method
