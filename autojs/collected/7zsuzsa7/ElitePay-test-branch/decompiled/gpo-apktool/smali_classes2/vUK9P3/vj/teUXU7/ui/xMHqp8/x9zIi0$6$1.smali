.class LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->setImageForPosition(ILandroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

.field final synthetic val$position:I


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;I)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iput p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->val$position:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-wide v2, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselStartTime:J

    sub-long v8, v0, v2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget v0, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselCurrentPosition:I

    iput v0, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselPreviousPosition:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    const/4 v0, 0x1

    iput-boolean v0, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselAdClicked:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;

    move-result-object v4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->this$1:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->val$items:Ljava/util/List;

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;->val$position:I

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    const-string v6, "DDmu"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "DDmc"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {v4 .. v9}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method
