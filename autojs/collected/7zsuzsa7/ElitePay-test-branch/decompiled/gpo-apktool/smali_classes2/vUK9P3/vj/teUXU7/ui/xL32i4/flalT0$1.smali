.class LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/atYZf7$uW3oE0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onKeyboardStateChanged(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x3

    if-eq p1, v0, :cond_2

    const/4 v0, -0x2

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Landroid/widget/TextView;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Landroid/widget/TextView;

    move-result-object p1

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_1
    return-void
.end method
