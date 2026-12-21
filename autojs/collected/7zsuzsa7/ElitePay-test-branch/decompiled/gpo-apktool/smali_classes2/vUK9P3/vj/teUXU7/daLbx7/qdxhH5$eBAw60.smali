.class LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "eBAw60"
.end annotation


# instance fields
.field public event:Landroid/view/MotionEvent;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;


# direct methods
.method private constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->this$0:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;-><init>(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->this$0:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->this$0:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->this$0:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->event:Landroid/view/MotionEvent;

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    float-to-int v2, v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->event:Landroid/view/MotionEvent;

    invoke-virtual {v3}, Landroid/view/MotionEvent;->getRawY()F

    move-result v3

    float-to-int v3, v3

    invoke-static {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->access$200(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;Landroid/view/View;II)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5$eBAw60;->this$0:LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/qdxhH5;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    :cond_2
    :goto_1
    return-void
.end method
