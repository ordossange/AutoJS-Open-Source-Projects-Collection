.class LvUK9P3/vj/teUXU7/daLbx7/n9nG84$3;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->showSoftInput()V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$3;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$3;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$300(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Landroid/view/inputmethod/InputMethodManager;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$3;->this$0:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->access$000(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Landroid/widget/EditText;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    return-void
.end method
