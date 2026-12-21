.class LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0;->dzBDh8(Landroid/app/Dialog;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/w3G6X0;->dismiss()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/gct913;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/gct913;-><init>()V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method
