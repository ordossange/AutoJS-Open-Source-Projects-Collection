.class LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->initEvent()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$100(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    const/16 p1, 0x43

    if-ne p2, p1, :cond_1

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$100(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$100(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Ljava/util/List;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$100(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    const/4 p3, 0x1

    sub-int/2addr p2, p3

    invoke-interface {p1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$200(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)V

    return p3

    :cond_1
    const/4 p1, 0x0

    return p1
.end method
