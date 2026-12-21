.class public LvUK9P3/pSurk4/fT7l43/etffN9;
.super Ljava/lang/Object;


# static fields
.field private static UIHandler:Landroid/os/Handler;

.field private static currentToast:Landroid/widget/Toast;

.field private static mAppContext:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->UIHandler:Landroid/os/Handler;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a28FR3()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/widget/Toast;->cancel()V

    const/4 v0, 0x0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    :cond_1
    return-void
.end method

.method private static aFDk61(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;
    .locals 12

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/etffN9;->a28FR3()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    sget-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    if-nez v0, :cond_1

    new-instance v0, Landroid/widget/Toast;

    invoke-direct {v0, p1}, Landroid/widget/Toast;-><init>(Landroid/content/Context;)V

    sput-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    :cond_1
    const-string v0, "naD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    sget v1, LvUK9P3/pSurk4/fT7l43/R$layout;->mn_toast_layout:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    sget v1, LvUK9P3/pSurk4/fT7l43/R$id;->tvShowToast:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    sget v2, LvUK9P3/pSurk4/fT7l43/R$id;->ivLeftShow:I

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    sget v3, LvUK9P3/pSurk4/fT7l43/R$id;->toastBackgroundView:I

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    sget-object v4, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    invoke-virtual {v4, v0}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    if-nez p0, :cond_2

    new-instance p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$cEE2p5;

    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$cEE2p5;-><init>()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$cEE2p5;->build()LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;

    move-result-object p0

    :cond_2
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastGravity:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;

    iget v4, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastTextColor:I

    iget v5, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastTextSize:F

    iget v6, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundColor:I

    iget v7, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundCornerRadius:F

    iget-object v8, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastIcon:Landroid/graphics/drawable/Drawable;

    iget v9, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundStrokeColor:I

    iget v10, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundStrokeWidth:F

    const/4 v11, 0x0

    if-nez v8, :cond_3

    const/16 v8, 0x8

    invoke-virtual {v2, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_1

    :cond_3
    invoke-virtual {v2, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    invoke-virtual {v2, v8}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_1
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v4, 0x2

    invoke-virtual {v1, v4, v5}, Landroid/widget/TextView;->setTextSize(IF)V

    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance p2, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {p2}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    invoke-static {p1, v7}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p2, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    invoke-virtual {p2, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    invoke-static {p1, v10}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {p2, v1, v9}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    invoke-virtual {v3, p2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingLeft:I

    int-to-float p2, p2

    invoke-static {p1, p2}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result p2

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingTop:I

    int-to-float v1, v1

    invoke-static {p1, v1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v1

    iget v4, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingRight:I

    int-to-float v4, v4

    invoke-static {p1, v4}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v4

    iget v5, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingBottom:I

    int-to-float v5, v5

    invoke-static {p1, v5}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v3, p2, v1, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    sget-object p2, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;->CENTRE:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;

    if-ne v0, p2, :cond_4

    sget-object p2, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    const/16 v0, 0x11

    invoke-virtual {p2, v0, v11, v11}, Landroid/widget/Toast;->setGravity(III)V

    goto :goto_2

    :cond_4
    sget-object p2, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    const/high16 v0, 0x42a00000    # 80.0f

    invoke-static {p1, v0}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v0

    const/16 v1, 0x50

    invoke-virtual {p2, v1, v11, v0}, Landroid/widget/Toast;->setGravity(III)V

    :goto_2
    iget p2, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->imgWidth:I

    if-lez p2, :cond_5

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->imgHeight:I

    if-lez p2, :cond_5

    invoke-virtual {v2}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->imgWidth:I

    int-to-float v0, v0

    invoke-static {p1, v0}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result v0

    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    iget p0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->imgHeight:I

    int-to-float p0, p0

    invoke-static {p1, p0}, LvUK9P3/pSurk4/fT7l43/zQOAa7/vQaLX2;->z8qBx0(Landroid/content/Context;F)I

    move-result p0

    iput p0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_5
    sget-object p0, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    invoke-virtual {p0, p3}, Landroid/widget/Toast;->setDuration(I)V

    sget-object p0, LvUK9P3/pSurk4/fT7l43/etffN9;->currentToast:Landroid/widget/Toast;

    return-object p0
.end method

.method static synthetic access$000()Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    return-object v0
.end method

.method static synthetic access$100(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0, p1, p2, p3}, LvUK9P3/pSurk4/fT7l43/etffN9;->aFDk61(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    return-object p0
.end method

.method public static fsNix9(Landroid/content/Context;Ljava/lang/CharSequence;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {v0, p0, p1, v1}, LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V

    return-void
.end method

.method public static fsNix9(Landroid/content/Context;Ljava/lang/CharSequence;LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-static {p2, p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V

    return-void
.end method

.method public static fsNix9(Ljava/lang/CharSequence;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v2, v0, p0, v1}, LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V

    return-void
.end method

.method public static init(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sput-object p0, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    return-void
.end method

.method public static o0Tlh0(Landroid/content/Context;Ljava/lang/CharSequence;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {v0, p0, p1, v1}, LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V

    return-void
.end method

.method public static o0Tlh0(Landroid/content/Context;Ljava/lang/CharSequence;LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p2, p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V

    return-void
.end method

.method public static o0Tlh0(Ljava/lang/CharSequence;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v2, v0, p0, v1}, LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V

    return-void
.end method

.method private static show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    :try_start_0
    sget-object v0, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    if-nez v0, :cond_3

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    sput-object p1, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    goto :goto_1

    :cond_2
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/etffN9;->yRST45()Landroid/app/Application;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Application;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    sput-object p1, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    :cond_3
    :goto_1
    sget-object p1, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    if-nez p1, :cond_4

    return-void

    :cond_4
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    if-ne p1, v0, :cond_5

    sget-object p1, LvUK9P3/pSurk4/fT7l43/etffN9;->mAppContext:Landroid/content/Context;

    invoke-static {p0, p1, p2, p3}, LvUK9P3/pSurk4/fT7l43/etffN9;->aFDk61(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    goto :goto_2

    :cond_5
    sget-object p1, LvUK9P3/pSurk4/fT7l43/etffN9;->UIHandler:Landroid/os/Handler;

    new-instance v0, LvUK9P3/pSurk4/fT7l43/etffN9$1;

    invoke-direct {v0, p0, p2, p3}, LvUK9P3/pSurk4/fT7l43/etffN9$1;-><init>(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Ljava/lang/CharSequence;I)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Exception;->printStackTrace()V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "na7"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "na8"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_2
    return-void
.end method

.method private static yRST45()Landroid/app/Application;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nan"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :try_start_0
    const-string v1, "android.app.ActivityThread"

    invoke-static {v1}, Lucu082/hLCCf3/fsTFw1;->uHXDQ6(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "currentActivityThread"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    invoke-static {v1, v2, v4}, Lucu082/y1W6L6/hAAsG3;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v4, v3, [Ljava/lang/Object;

    const/4 v5, 0x0

    invoke-virtual {v2, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "getApplication"

    new-array v5, v3, [Ljava/lang/Class;

    invoke-static {v1, v4, v5}, Lucu082/y1W6L6/hAAsG3;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1

    check-cast v1, Landroid/app/Application;

    return-object v1

    :cond_1
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/ClassNotFoundException;->printStackTrace()V

    goto :goto_1

    :catch_1
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/reflect/InvocationTargetException;->printStackTrace()V

    goto :goto_1

    :catch_2
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/IllegalAccessException;->printStackTrace()V

    goto :goto_1

    :catch_3
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/NoSuchMethodException;->printStackTrace()V

    :goto_1
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
