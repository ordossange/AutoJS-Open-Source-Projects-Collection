.class LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$2;
.super Ljava/lang/Object;
.source "CaptureActivity.java"

# interfaces
.implements LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;


# direct methods
.method constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 263
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$2;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onImageDecodeFailed()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 272
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$2;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    const-string v1, "DDxO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public onImageDecodeSuccess(Lcom/google/zxing/Result;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 266
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$2;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-virtual {v0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handleDecode(Lcom/google/zxing/Result;)V

    return-void
.end method
