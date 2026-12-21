.class Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;
.super Ljava/lang/Object;
.source "DownloadFileUrlConnectionImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifyFailureOnUiThread(Ljava/lang/Exception;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

.field final synthetic val$e:Ljava/lang/Exception;


# direct methods
.method constructor <init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;Ljava/lang/Exception;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 106
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iput-object p2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;->val$e:Ljava/lang/Exception;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 109
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iget-object v0, v0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;->val$e:Ljava/lang/Exception;

    invoke-interface {v0, v1}, Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;->onFailure(Ljava/lang/Exception;)V

    return-void
.end method
