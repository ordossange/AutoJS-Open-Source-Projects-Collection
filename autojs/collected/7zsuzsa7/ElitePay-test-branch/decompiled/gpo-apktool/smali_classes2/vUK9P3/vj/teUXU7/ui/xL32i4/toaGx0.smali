.class public LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;


# instance fields
.field private etUrl:Landroid/widget/EditText;

.field private mHandler:Landroid/os/Handler;

.field private mRunnable:Ljava/lang/Runnable;

.field watcher:Landroid/text/TextWatcher;

.field private webview:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;-><init>()V

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->watcher:Landroid/text/TextWatcher;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->mHandler:Landroid/os/Handler;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0$$w5EQ72;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->mRunnable:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;)Ljava/lang/Runnable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->mRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;)Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->mHandler:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->loadData()V

    return-void
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->title:Landroid/widget/TextView;

    const-string v1, "DDeyI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->btnNext:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    const v0, 0x7f0900fc

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/webkit/WebView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->webview:Landroid/webkit/WebView;

    const v0, 0x7f09015f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->etUrl:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->webview:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->webview:Landroid/webkit/WebView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->etUrl:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->webview:Landroid/webkit/WebView;

    new-instance v1, Landroid/webkit/WebViewClient;

    invoke-direct {v1}, Landroid/webkit/WebViewClient;-><init>()V

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    return-void
.end method

.method private loadData()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->webview:Landroid/webkit/WebView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->etUrl:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method synthetic lambda$new$0$com-vj-gcashperaoutlet-ui-activity-DevWebviewActivity()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->mHandler:Landroid/os/Handler;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/toaGx0;->dzBDh8()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c005b

    return v0
.end method
