.class LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1$1;
.super Landroid/webkit/WebChromeClient;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1;->g7B159()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1;

    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/webkit/WebView;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/webkit/WebChromeClient;->onProgressChanged(Landroid/webkit/WebView;I)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/xBgLq1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/zkIsL2;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/zkIsL2;->progressBar:Landroid/widget/ProgressBar;

    invoke-virtual {p1}, Landroid/webkit/WebView;->getProgress()I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    return-void
.end method
