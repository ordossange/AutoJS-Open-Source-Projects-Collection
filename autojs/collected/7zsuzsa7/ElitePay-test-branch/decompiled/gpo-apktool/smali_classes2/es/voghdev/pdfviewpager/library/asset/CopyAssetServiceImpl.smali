.class public Les/voghdev/pdfviewpager/library/asset/CopyAssetServiceImpl;
.super Ljava/lang/Object;
.source "CopyAssetServiceImpl.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/asset/CopyAsset;


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 25
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetServiceImpl;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public copy(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 31
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetServiceImpl;->context:Landroid/content/Context;

    invoke-static {v0, p1, p2}, Les/voghdev/pdfviewpager/library/service/CopyAssetService;->startCopyAction(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
