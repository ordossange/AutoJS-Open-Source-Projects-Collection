.class public Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;
.super Ljava/lang/Object;
.source "CopyAssetThreadImpl.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/asset/CopyAsset;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;
    }
.end annotation


# instance fields
.field context:Landroid/content/Context;

.field listener:Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;

.field uiThread:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 38
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance v0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;

    invoke-direct {v0, p0}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;-><init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;)V

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->listener:Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;

    .line 39
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->context:Landroid/content/Context;

    .line 40
    iput-object p2, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->uiThread:Landroid/os/Handler;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 30
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance v0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;

    invoke-direct {v0, p0}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;-><init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;)V

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->listener:Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;

    .line 31
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->context:Landroid/content/Context;

    .line 32
    iput-object p2, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->uiThread:Landroid/os/Handler;

    if-eqz p3, :cond_1

    .line 34
    iput-object p3, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->listener:Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;

    :cond_1
    return-void
.end method

.method static synthetic access$000(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 25
    :goto_0
    invoke-direct {p0, p1, p2}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->notifySuccess(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$100(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/io/IOException;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 25
    :goto_0
    invoke-direct {p0, p1}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->notifyError(Ljava/io/IOException;)V

    return-void
.end method

.method private notifyError(Ljava/io/IOException;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 72
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->uiThread:Landroid/os/Handler;

    if-nez v0, :cond_1

    return-void

    .line 76
    :cond_1
    new-instance v1, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$3;

    invoke-direct {v1, p0, p1}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$3;-><init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/io/IOException;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private notifySuccess(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 59
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->uiThread:Landroid/os/Handler;

    if-nez v0, :cond_1

    return-void

    .line 63
    :cond_1
    new-instance v1, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$2;

    invoke-direct {v1, p0, p1, p2}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$2;-><init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public copy(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 45
    :goto_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;

    invoke-direct {v1, p0, p1, p2}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;-><init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 55
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method
