.class Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;
.super Ljava/lang/Object;
.source "CopyAssetThreadImpl.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->copy(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

.field final synthetic val$assetName:Ljava/lang/String;

.field final synthetic val$destinationPath:Ljava/lang/String;


# direct methods
.method constructor <init>(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 45
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

    iput-object p2, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->val$assetName:Ljava/lang/String;

    iput-object p3, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->val$destinationPath:Ljava/lang/String;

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

    .line 49
    :goto_0
    :try_start_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

    iget-object v0, v0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->context:Landroid/content/Context;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->val$assetName:Ljava/lang/String;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->val$destinationPath:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Les/voghdev/pdfviewpager/library/util/FileUtil;->copyAsset(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 50
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->val$assetName:Ljava/lang/String;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->val$destinationPath:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->access$000(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 52
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl$1;->this$0:Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

    invoke-static {v1, v0}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;->access$100(Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;Ljava/io/IOException;)V

    :goto_1
    return-void
.end method
