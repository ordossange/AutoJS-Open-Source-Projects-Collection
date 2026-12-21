.class LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;)LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;-><init>(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->finish()V

    return-void
.end method
