.class public Les/voghdev/pdfviewpager/library/RemotePDFViewPager;
.super Landroidx/viewpager/widget/ViewPager;
.source "RemotePDFViewPager.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Les/voghdev/pdfviewpager/library/RemotePDFViewPager$NullListener;
    }
.end annotation


# instance fields
.field protected context:Landroid/content/Context;

.field protected listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 42
    :goto_0
    invoke-direct {p0, p1, p2}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 43
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->context:Landroid/content/Context;

    .line 44
    invoke-direct {p0, p2}, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->init(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 35
    :goto_0
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;)V

    .line 36
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->context:Landroid/content/Context;

    .line 37
    iput-object p3, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    .line 38
    invoke-direct {p0, p2}, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->init(Ljava/lang/String;)V

    return-void
.end method

.method private init(Landroid/util/AttributeSet;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_2

    .line 57
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->context:Landroid/content/Context;

    sget-object v1, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 58
    sget v0, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager_pdfUrl:I

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 60
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    .line 61
    invoke-direct {p0, v0}, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->init(Ljava/lang/String;)V

    .line 64
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_2
    return-void
.end method

.method private init(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 48
    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->context:Landroid/content/Context;

    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    invoke-direct {v0, v1, v2, p0}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;-><init>(Landroid/content/Context;Landroid/os/Handler;Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;)V

    .line 49
    new-instance v1, Ljava/io/File;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->context:Landroid/content/Context;

    .line 50
    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    invoke-static {p1}, Les/voghdev/pdfviewpager/library/util/FileUtil;->extractFileNameFromURL(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    .line 49
    invoke-interface {v0, p1, v1}, Les/voghdev/pdfviewpager/library/remote/DownloadFile;->download(Ljava/lang/String;Ljava/lang/String;)V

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

    .line 75
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    invoke-interface {v0, p1}, Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;->onFailure(Ljava/lang/Exception;)V

    return-void
.end method

.method public onProgressUpdate(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 80
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    invoke-interface {v0, p1, p2}, Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;->onProgressUpdate(II)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 70
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/RemotePDFViewPager;->listener:Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;

    invoke-interface {v0, p1, p2}, Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;->onSuccess(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
