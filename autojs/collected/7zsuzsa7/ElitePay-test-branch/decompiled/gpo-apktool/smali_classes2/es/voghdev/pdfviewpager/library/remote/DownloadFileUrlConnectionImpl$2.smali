.class Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;
.super Ljava/lang/Object;
.source "DownloadFileUrlConnectionImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifySuccessOnUiThread(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

.field final synthetic val$destinationPath:Ljava/lang/String;

.field final synthetic val$url:Ljava/lang/String;


# direct methods
.method constructor <init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 93
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iput-object p2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;->val$url:Ljava/lang/String;

    iput-object p3, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;->val$destinationPath:Ljava/lang/String;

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

    .line 96
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iget-object v0, v0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;->val$url:Ljava/lang/String;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;->val$destinationPath:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;->onSuccess(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
