.class LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->yXeFE7()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

.field final synthetic val$exit:Z


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    iput-boolean p2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;->val$exit:Z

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->access$000(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->access$000(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;->onClickedGuideView()V

    :cond_1
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;->val$exit:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->hide()V

    :cond_2
    return-void
.end method
