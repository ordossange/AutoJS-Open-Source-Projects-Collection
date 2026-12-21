.class public LvUK9P3/zOFa35/vx6kA6/xn6Lf2;
.super Landroidx/viewpager/widget/ViewPager;


# instance fields
.field private imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

.field private mScroller:LvUK9P3/zOFa35/vx6kA6/wCS8R7;

.field private newX:F

.field private oldX:F

.field private sens:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->oldX:F

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->newX:F

    const/high16 p1, 0x40a00000    # 5.0f

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->sens:F

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->mScroller:LvUK9P3/zOFa35/vx6kA6/wCS8R7;

    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->qtB0r7()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->oldX:F

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->newX:F

    const/high16 p1, 0x40a00000    # 5.0f

    iput p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->sens:F

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->mScroller:LvUK9P3/zOFa35/vx6kA6/wCS8R7;

    invoke-direct {p0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->qtB0r7()V

    return-void
.end method

.method private qtB0r7()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    const-class v0, Landroidx/viewpager/widget/ViewPager;

    const-string v1, "mScroller"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const-string v3, "sInterpolator"

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    new-instance v2, LvUK9P3/zOFa35/vx6kA6/wCS8R7;

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->getContext()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/animation/Interpolator;

    invoke-direct {v2, v3, v0}, LvUK9P3/zOFa35/vx6kA6/wCS8R7;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    iput-object v2, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->mScroller:LvUK9P3/zOFa35/vx6kA6/wCS8R7;

    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method


# virtual methods
.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->newX:F

    iget v2, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->oldX:F

    sub-float/2addr v2, v0

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v0

    iget v2, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->sens:F

    cmpg-float v0, v0, v2

    if-gez v0, :cond_3

    iget-object p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->getCurrentItem()I

    move-result v0

    invoke-interface {p1, v0}, LvUK9P3/zOFa35/vx6kA6/giFTz6;->onClick(I)V

    :cond_2
    return v1

    :cond_3
    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->oldX:F

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->newX:F

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->oldX:F

    :goto_1
    invoke-super {p0, p1}, Landroidx/viewpager/widget/ViewPager;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setImageClickListener(LvUK9P3/zOFa35/vx6kA6/giFTz6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->imageClickListener:LvUK9P3/zOFa35/vx6kA6/giFTz6;

    return-void
.end method

.method public setTransitionVelocity(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->mScroller:LvUK9P3/zOFa35/vx6kA6/wCS8R7;

    invoke-virtual {v0, p1}, LvUK9P3/zOFa35/vx6kA6/wCS8R7;->setmScrollDuration(I)V

    return-void
.end method
