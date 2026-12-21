.class public Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$NullListener;
.super Ljava/lang/Object;
.source "DownloadFileUrlConnectionImpl.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "NullListener"
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;


# direct methods
.method protected constructor <init>(Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 127
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl$NullListener;->this$0:Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onProgressUpdate(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onSuccess(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
