.class public LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;
.super Landroidx/appcompat/app/AppCompatActivity;


# instance fields
.field private imageView:Landroid/widget/ImageView;

.field private img:Ljava/io/File;

.field private tag:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;)Ljava/io/File;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->img:Ljava/io/File;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->aqOXd3(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->t0Vf85(Ljava/lang/String;)V

    return-void
.end method

.method private aqOXd3(Ljava/lang/String;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    return-void

    :cond_2
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p1

    if-eqz p1, :cond_5

    array-length v1, p1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_5

    aget-object v3, p1, v2

    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->deleteFile(Ljava/lang/String;)Z

    :cond_3
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    return-void
.end method

.method private ePFmA3()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x1706

    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeYj"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->tag:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeYb"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->img:Ljava/io/File;

    return-void
.end method

.method private t0Vf85(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f1102dd

    :try_start_0
    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v1

    new-instance v2, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->tag:Ljava/lang/String;

    invoke-direct {v2, p1, p1, v3}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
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

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 9

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->ePFmA3()V

    const p1, 0x7f0c0073

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->setContentView(I)V

    new-instance p1, Landroidx/constraintlayout/widget/ConstraintSet;

    invoke-direct {p1}, Landroidx/constraintlayout/widget/ConstraintSet;-><init>()V

    const v6, 0x7f0903d5

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroidx/constraintlayout/widget/ConstraintSet;->clone(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    const v0, 0x7f0901a9

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->imageView:Landroid/widget/ImageView;

    const v0, 0x7f0900a0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Landroid/widget/ImageView;

    const v0, 0x7f09009e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Landroid/widget/ImageView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->img:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->imageView:Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    if-le v1, v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->imageView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v0

    const/4 v1, -0x2

    invoke-virtual {p1, v0, v1}, Landroidx/constraintlayout/widget/ConstraintSet;->constrainHeight(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->imageView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v2, 0x4

    const/4 v3, 0x0

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    invoke-virtual {p0, v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroidx/constraintlayout/widget/ConstraintSet;->applyTo(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    :cond_1
    new-instance p1, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$1;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;)V

    invoke-virtual {v7, p1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;)V

    invoke-virtual {v8, p1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onResume()V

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
