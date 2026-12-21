.class LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/tmvF38/c2d377;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/tmvF38/c2d377;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/tmvF38/c2d377;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->access$000(LvUK9P3/vj/teUXU7/tmvF38/c2d377;)LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->access$000(LvUK9P3/vj/teUXU7/tmvF38/c2d377;)LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;->onCancle()V

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/c2d377$1;->this$0:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->dismiss()V

    return-void
.end method
