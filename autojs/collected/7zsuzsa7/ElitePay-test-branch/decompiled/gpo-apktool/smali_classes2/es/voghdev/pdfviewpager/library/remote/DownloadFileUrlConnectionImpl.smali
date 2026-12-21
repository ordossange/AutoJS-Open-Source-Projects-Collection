.class public Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;
.super Ljava/lang/Object;
.source "DownloadFileUrlConnectionImpl.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/remote/DownloadFile;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$NullListener;
    }
.end annotation


# static fields
.field private static final BUFFER_LEN:I = 0x400

.field private static final KILOBYTE:I = 0x400

.field private static final NOTIFY_PERIOD:I = 0x25800


# instance fields
.field context:Landroid/content/Context;

.field listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

.field uiThread:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 40
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 38
    new-instance v0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$NullListener;

    invoke-direct {v0, p0}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$NullListener;-><init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;)V

    .line 41
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->context:Landroid/content/Context;

    .line 42
    iput-object p2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->uiThread:Landroid/os/Handler;

    .line 43
    iput-object p3, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    return-void
.end method

.method static synthetic access$000(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 30
    :goto_0
    invoke-direct {p0, p1, p2}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifyProgressOnUiThread(II)V

    return-void
.end method

.method private notifyProgressOnUiThread(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 115
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->uiThread:Landroid/os/Handler;

    if-nez v0, :cond_1

    return-void

    .line 119
    :cond_1
    new-instance v1, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;

    invoke-direct {v1, p0, p1, p2}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$4;-><init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;II)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public download(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 48
    :goto_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;

    invoke-direct {v1, p0, p2, p1}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;-><init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 85
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method protected notifyFailureOnUiThread(Ljava/lang/Exception;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 102
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->uiThread:Landroid/os/Handler;

    if-nez v0, :cond_1

    return-void

    .line 106
    :cond_1
    new-instance v1, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;

    invoke-direct {v1, p0, p1}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$3;-><init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;Ljava/lang/Exception;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method protected notifySuccessOnUiThread(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 89
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->uiThread:Landroid/os/Handler;

    if-nez v0, :cond_1

    return-void

    .line 93
    :cond_1
    new-instance v1, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;

    invoke-direct {v1, p0, p1, p2}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$2;-><init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
