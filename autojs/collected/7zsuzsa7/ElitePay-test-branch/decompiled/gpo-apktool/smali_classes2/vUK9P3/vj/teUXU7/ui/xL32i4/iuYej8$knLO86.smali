.class LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;
.super Landroid/webkit/WebViewClient;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "knLO86"
.end annotation


# instance fields
.field count:I

.field lastUrl:Ljava/lang/String;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;


# direct methods
.method private constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->lastUrl:Ljava/lang/String;

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->count:I

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;)V

    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    :try_start_0
    new-instance p1, Ljava/net/URL;

    invoke-direct {p1, p2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const-string v0, "api/v1/Dragonpay/FinalTransaction"

    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/pGuht4;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "amount"

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->amount:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "dragonpay_bank"

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "dragonpay_reference"

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->dragonpayReference:LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "dragonpay_postback_url"

    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    invoke-virtual {p2, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/net/MalformedURLException;->printStackTrace()V

    :cond_1
    return-void
.end method

.method public onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p3}, Landroid/net/http/SslError;->getPrimaryError()I

    move-result p1

    if-eqz p1, :cond_4

    const/4 p3, 0x1

    if-eq p1, p3, :cond_3

    const/4 p3, 0x2

    if-eq p1, p3, :cond_2

    const/4 p3, 0x3

    if-eq p1, p3, :cond_1

    const-string p1, "DDeJH"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_1
    const-string p1, "DDeJK"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_2
    const-string p1, "DDeJJ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_3
    const-string p1, "DDeJ4"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_4
    const-string p1, "DDeJw"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    const-string p3, "DDeJ1"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p3, Landroidx/appcompat/app/AlertDialog$Builder;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;)Landroid/content/Context;

    move-result-object v0

    invoke-direct {p3, v0}, Landroidx/appcompat/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v0, "DDeJR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroidx/appcompat/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder;

    invoke-virtual {p3, p1}, Landroidx/appcompat/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder;

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86$1;

    invoke-direct {p1, p0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;Landroid/webkit/SslErrorHandler;)V

    const-string v0, "DDeJW"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0, p1}, Landroidx/appcompat/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder;

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86$2;

    invoke-direct {p1, p0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;Landroid/webkit/SslErrorHandler;)V

    const-string p2, "DDeJU"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2, p1}, Landroidx/appcompat/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder;

    invoke-virtual {p3}, Landroidx/appcompat/app/AlertDialog$Builder;->create()Landroidx/appcompat/app/AlertDialog;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/appcompat/app/AlertDialog;->show()V

    return-void
.end method

.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/zDDvo1;->webPortal:Landroid/webkit/WebView;

    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8$knLO86;->lastUrl:Ljava/lang/String;

    const/4 p1, 0x1

    return p1
.end method
