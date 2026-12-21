.class public Les/voghdev/pdfviewpager/library/RemotePDFViewPager$NullListener;
.super Ljava/lang/Object;
.source "RemotePDFViewPager.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Les/voghdev/pdfviewpager/library/RemotePDFViewPager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "NullListener"
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/RemotePDFViewPager;


# direct methods
.method public constructor <init>(Les/voghdev/pdfviewpager/library/RemotePDFViewPager;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 83
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager$NullListener;->this$0:Les/voghdev/pdfviewpager/library/RemotePDFViewPager;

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
