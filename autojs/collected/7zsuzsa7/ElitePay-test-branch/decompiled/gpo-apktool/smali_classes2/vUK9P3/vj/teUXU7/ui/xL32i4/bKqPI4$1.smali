.class LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;->hIR1H9()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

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
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_2

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nwFrL6;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nwFrL6;->deleteFrontLinerDetail(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_1
    return-void
.end method
