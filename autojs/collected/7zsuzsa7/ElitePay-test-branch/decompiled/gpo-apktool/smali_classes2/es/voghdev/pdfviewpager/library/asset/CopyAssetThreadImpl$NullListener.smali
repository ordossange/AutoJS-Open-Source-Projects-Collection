.class public Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;
.super Ljava/lang/Object;
.source "CopyAssetThreadImpl.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "NullListener"
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;


# direct methods
.method protected constructor <init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 84
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$NullListener;->this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public failure(Ljava/lang/Exception;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public success(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
