.class Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;
.super Ljava/lang/Object;
.source "DownloadFileUrlConnectionImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->download(Ljava/lang/String;Ljava/lang/String;)V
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

    .line 48
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iput-object p2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->val$destinationPath:Ljava/lang/String;

    iput-object p3, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->val$url:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 52
    :goto_0
    :try_start_0
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->val$destinationPath:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 53
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 55
    new-instance v0, Ljava/net/URL;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->val$url:Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 56
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    .line 57
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getContentLength()I

    move-result v2

    const/16 v3, 0x400

    .line 60
    new-array v3, v3, [B

    .line 62
    new-instance v4, Ljava/io/BufferedInputStream;

    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    const/4 v5, 0x0

    move v6, v5

    move v7, v6

    .line 64
    :cond_1
    :goto_1
    invoke-virtual {v4, v3}, Ljava/io/InputStream;->read([B)I

    move-result v8

    if-lez v8, :cond_2

    .line 65
    invoke-virtual {v1, v3, v5, v8}, Ljava/io/FileOutputStream;->write([BII)V

    add-int/2addr v6, v8

    add-int/2addr v7, v8

    .line 68
    iget-object v8, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iget-object v8, v8, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    if-eqz v8, :cond_1

    const v8, 0x25800

    if-le v7, v8, :cond_1

    .line 69
    iget-object v7, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    invoke-static {v7, v6, v2}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->access$000(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;II)V

    move v7, v5

    goto :goto_1

    .line 74
    :cond_2
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 75
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 80
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    invoke-virtual {v1, v0}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifyFailureOnUiThread(Ljava/lang/Exception;)V

    goto :goto_2

    :catch_1
    move-exception v0

    .line 78
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    invoke-virtual {v1, v0}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifyFailureOnUiThread(Ljava/lang/Exception;)V

    .line 83
    :goto_2
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->val$url:Ljava/lang/String;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$1;->val$destinationPath:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;->notifySuccessOnUiThread(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
