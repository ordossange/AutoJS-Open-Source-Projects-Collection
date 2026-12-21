.class LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;)Landroid/widget/ProgressBar;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;)Z

    move-result p1

    if-nez p1, :cond_1

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8$2;)V

    const-wide/16 v1, 0x1f4

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return-void
.end method
