.class LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;
.super Landroid/webkit/WebChromeClient;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/webkit/WebView;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cSskQ7;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cSskQ7;->progressBar:Landroid/widget/ProgressBar;

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    const/16 p1, 0x64

    if-ne p2, p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cSskQ7;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cSskQ7;->progressBar:Landroid/widget/ProgressBar;

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    iget-boolean p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;->loggedStartTime:Z

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;->startTime:J

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    const/4 p2, 0x1

    iput-boolean p2, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;->loggedStartTime:Z

    :cond_1
    return-void
.end method
