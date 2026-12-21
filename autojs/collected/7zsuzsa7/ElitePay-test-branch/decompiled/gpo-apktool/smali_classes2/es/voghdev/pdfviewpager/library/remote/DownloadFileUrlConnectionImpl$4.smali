.class Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;
.super Ljava/lang/Object;
.source "DownloadFileUrlConnectionImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifyProgressOnUiThread(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

.field final synthetic val$downloadedSize:I

.field final synthetic val$totalSize:I


# direct methods
.method constructor <init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 119
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iput p2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;->val$downloadedSize:I

    iput p3, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;->val$totalSize:I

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

    .line 122
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iget-object v0, v0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    iget v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;->val$downloadedSize:I

    iget v2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;->val$totalSize:I

    invoke-interface {v0, v1, v2}, Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;->onProgressUpdate(II)V

    return-void
.end method
