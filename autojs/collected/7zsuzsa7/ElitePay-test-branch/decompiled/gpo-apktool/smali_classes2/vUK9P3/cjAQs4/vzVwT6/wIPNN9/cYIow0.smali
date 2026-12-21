.class public LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "CaptureActivity.java"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private backIv:Landroid/widget/ImageView;

.field private beepManager:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;

.field private cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

.field private config:LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;

.field private handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

.field private hasSurface:Z

.field private inactivityTimer:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

.field private previewView:Landroid/view/SurfaceView;

.field private surfaceHolder:Landroid/view/SurfaceHolder;

.field private viewStub:Landroid/view/ViewStub;

.field private viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDxv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iget-object p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    return-object p0
.end method

.method static synthetic access$002(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;)LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    return-object p1
.end method

.method static synthetic access$100(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iget-object p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    return-object p0
.end method

.method static synthetic access$202(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;)LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    return-object p1
.end method

.method static synthetic access$300(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Landroid/view/SurfaceHolder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iget-object p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->surfaceHolder:Landroid/view/SurfaceHolder;

    return-object p0
.end method

.method static synthetic access$302(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->surfaceHolder:Landroid/view/SurfaceHolder;

    return-object p1
.end method

.method static synthetic access$400(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Landroid/view/SurfaceView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iget-object p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->previewView:Landroid/view/SurfaceView;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iget-boolean p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->hasSurface:Z

    return p0
.end method

.method static synthetic access$600(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Landroid/view/SurfaceHolder;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->initCamera(Landroid/view/SurfaceHolder;)V

    return-void
.end method

.method static synthetic access$700(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :goto_0
    iget-object p0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->inactivityTimer:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    return-object p0
.end method

.method private dzBDh8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0903d6

    .line 108
    invoke-virtual {p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/SurfaceView;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->previewView:Landroid/view/SurfaceView;

    .line 109
    invoke-virtual {v0, p0}, Landroid/view/SurfaceView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f09067b

    .line 113
    invoke-virtual {p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    const v0, 0x7f090080

    .line 114
    invoke-virtual {p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->backIv:Landroid/widget/ImageView;

    .line 115
    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public static iBV059(Landroid/content/pm/PackageManager;)Z
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_2

    .line 126
    invoke-virtual {p0}, Landroid/content/pm/PackageManager;->getSystemAvailableFeatures()[Landroid/content/pm/FeatureInfo;

    move-result-object p0

    if-eqz p0, :cond_2

    .line 128
    array-length v1, p0

    move v2, v0

    :goto_1
    if-ge v2, v1, :cond_2

    aget-object v3, p0, v2

    if-eqz v3, :cond_1

    .line 129
    const-string v4, "DDxg"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v3, v3, Landroid/content/pm/FeatureInfo;->name:Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    return v0
.end method

.method private iJn7O4(Landroid/view/View;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_1

    const/4 p2, 0x0

    .line 157
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_1
    const/16 p2, 0x8

    .line 159
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method private initCamera(Landroid/view/SurfaceHolder;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_3

    .line 188
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    .line 192
    :cond_1
    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-virtual {v0, p1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->openDriver(Landroid/view/SurfaceHolder;)V

    .line 193
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    if-nez p1, :cond_2

    .line 194
    new-instance p1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-direct {p1, p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    .line 199
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->TAG:Ljava/lang/String;

    const-string v1, "DDxM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1

    :catch_1
    move-exception p1

    .line 197
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->TAG:Ljava/lang/String;

    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_2
    :goto_1
    return-void

    .line 186
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "DDxk"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public drawViewfinder()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 68
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->drawViewfinder()V

    return-void
.end method

.method public getCameraManager()LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 64
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    return-object v0
.end method

.method public getHandler()Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 60
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    return-object v0
.end method

.method public getViewfinderView()LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 56
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    return-object v0
.end method

.method public handleDecode(Lcom/google/zxing/Result;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 143
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->inactivityTimer:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->onActivity()V

    .line 145
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->beepManager:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->playBeepSoundAndVibrate()V

    .line 147
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    .line 148
    const-string v1, "DDxd"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/google/zxing/Result;->getText()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/4 p1, -0x1

    .line 149
    invoke-virtual {p0, p1, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->setResult(ILandroid/content/Intent;)V

    .line 150
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->finish()V

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 258
    :goto_0
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/AppCompatActivity;->onActivityResult(IILandroid/content/Intent;)V

    const/16 v0, 0xa

    if-ne p1, v0, :cond_1

    const/4 p1, -0x1

    if-ne p2, p1, :cond_1

    .line 261
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    invoke-static {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/pNDzw8;->lk4dv1(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p1

    .line 263
    new-instance p2, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;

    new-instance p3, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$2;

    invoke-direct {p3, p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$2;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)V

    invoke-direct {p2, p1, p3}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;-><init>(Ljava/lang/String;LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;)V

    .line 274
    invoke-virtual {p2}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->run()V

    :cond_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 249
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f090080

    if-ne p1, v0, :cond_1

    .line 251
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->finish()V

    :cond_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 77
    :goto_0
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c0050

    .line 78
    invoke-virtual {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->setContentView(I)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 79
    invoke-static {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->bZWZm8(Landroid/app/Activity;ZZ)V

    .line 80
    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    .line 81
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/16 v1, 0x80

    .line 82
    invoke-virtual {p1, v1}, Landroid/view/Window;->addFlags(I)V

    .line 85
    :try_start_0
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    const-string v1, "zxingConfig"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->config:LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    .line 88
    const-string v1, "DDxa"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    :goto_1
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->config:LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;

    if-nez p1, :cond_1

    .line 92
    new-instance p1, LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;

    invoke-direct {p1}, LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->config:LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;

    .line 96
    :cond_1
    invoke-direct {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->dzBDh8()V

    .line 98
    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->hasSurface:Z

    .line 100
    new-instance p1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-direct {p1, p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;-><init>(Landroid/app/Activity;)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->inactivityTimer:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    .line 101
    new-instance p1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;

    invoke-direct {p1, p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;-><init>(Landroid/app/Activity;)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->beepManager:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;

    .line 102
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->config:LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/uGmoy8/iLSOY3;->isShake()Z

    move-result v0

    invoke-virtual {p1, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->setVibrate(Z)V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 224
    :goto_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    return-void
.end method

.method protected onPause()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 206
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    if-eqz v0, :cond_1

    .line 207
    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->quitSynchronously()V

    const/4 v0, 0x0

    .line 208
    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->handler:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    .line 210
    :cond_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->inactivityTimer:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->onPause()V

    .line 211
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->beepManager:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->close()V

    .line 212
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->closeDriver()V

    .line 214
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->hasSurface:Z

    if-nez v0, :cond_2

    .line 216
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->surfaceHolder:Landroid/view/SurfaceHolder;

    invoke-interface {v0, p0}, Landroid/view/SurfaceHolder;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 218
    :cond_2
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onPause()V

    return-void
.end method

.method protected onResume()V
    .locals 4

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 166
    :goto_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onResume()V

    .line 167
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;

    invoke-direct {v1, p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)V

    const-wide/16 v2, 0xa

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 229
    :goto_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->hasSurface:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    .line 230
    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->hasSurface:Z

    .line 231
    invoke-direct {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->initCamera(Landroid/view/SurfaceHolder;)V

    :cond_1
    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    .line 238
    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->hasSurface:Z

    return-void
.end method
