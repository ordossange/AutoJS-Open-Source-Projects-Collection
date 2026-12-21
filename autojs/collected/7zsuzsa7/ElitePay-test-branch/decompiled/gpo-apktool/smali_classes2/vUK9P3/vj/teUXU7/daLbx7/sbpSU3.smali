.class public LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;
.super Landroid/view/View;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;,
        LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;
    }
.end annotation


# static fields
.field private static final STATE_SWITCH_OFF:I = 0x1

.field private static final STATE_SWITCH_OFF2:I = 0x2

.field private static final STATE_SWITCH_ON:I = 0x4

.field private static final STATE_SWITCH_ON2:I = 0x3


# instance fields
.field protected animationSpeed:F

.field private bAnim:F

.field private bLeft:F

.field private bOff2LeftX:F

.field private bOffLeftX:F

.field private bOffset:F

.field private bOn2LeftX:F

.field private bOnLeftX:F

.field private final bPath:Landroid/graphics/Path;

.field private bRadius:F

.field private final bRectF:Landroid/graphics/RectF;

.field private bRight:F

.field private bStrokeWidth:F

.field private bWidth:F

.field protected colorOff:I

.field protected colorOffDark:I

.field protected colorPrimary:I

.field protected colorPrimaryDark:I

.field protected colorShadow:I

.field protected hasShadow:Z

.field private final interpolator:Landroid/view/animation/AccelerateInterpolator;

.field private isCanVisibleDrawing:Z

.field protected isOpened:Z

.field private lastState:I

.field private listener:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;

.field private mOnClickListener:Landroid/view/View$OnClickListener;

.field private final paint:Landroid/graphics/Paint;

.field protected ratioAspect:F

.field private sAnim:F

.field private sCenterX:F

.field private sCenterY:F

.field private final sPath:Landroid/graphics/Path;

.field private sRight:F

.field private sScale:F

.field private shadowGradient:Landroid/graphics/RadialGradient;

.field private shadowReservedHeight:F

.field private state:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    const/high16 v1, 0x40000000    # 2.0f

    invoke-direct {v0, v1}, Landroid/view/animation/AccelerateInterpolator;-><init>(F)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->interpolator:Landroid/view/animation/AccelerateInterpolator;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    const v0, 0x3f2e147b    # 0.68f

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->ratioAspect:F

    const v1, 0x3dcccccd    # 0.1f

    iput v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->animationSpeed:F

    const/4 v1, 0x0

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isCanVisibleDrawing:Z

    new-instance v2, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$1;

    invoke-direct {v2, p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$1;-><init>(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;)V

    iput-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->listener:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {p0, v3, v2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setLayerType(ILandroid/graphics/Paint;)V

    sget-object v2, LvUK9P3/vj/teUXU7/R$styleable;->SwitchView:[I

    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 v2, 0x4

    const v4, -0xb4289d

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    iput v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimary:I

    const/4 v5, 0x5

    const v6, -0xc539ae

    invoke-virtual {p2, v5, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    iput v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimaryDark:I

    const/4 v5, 0x2

    const v7, -0x1c1c1d

    invoke-virtual {p2, v5, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    iput v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOff:I

    const/4 v5, 0x3

    const v7, -0x404041

    invoke-virtual {p2, v5, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    iput v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOffDark:I

    const/4 v5, 0x7

    const v7, -0xcccccd

    invoke-virtual {p2, v5, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    iput v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorShadow:I

    const/4 v5, 0x6

    invoke-virtual {p2, v5, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->ratioAspect:F

    invoke-virtual {p2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->hasShadow:Z

    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    move v2, v3

    :goto_1
    iput v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    iput v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->lastState:I

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimary:I

    if-ne p2, v4, :cond_3

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimaryDark:I

    if-ne p2, v6, :cond_3

    :try_start_0
    new-instance p2, Landroid/util/TypedValue;

    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    const v1, 0x1010433

    invoke-virtual {v0, v1, p2, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, p2, Landroid/util/TypedValue;->data:I

    if-lez v0, :cond_2

    iget p2, p2, Landroid/util/TypedValue;->data:I

    iput p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimary:I

    :cond_2
    new-instance p2, Landroid/util/TypedValue;

    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    const v0, 0x1010434

    invoke-virtual {p1, v0, p2, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget p1, p2, Landroid/util/TypedValue;->data:I

    if-lez p1, :cond_3

    iget p1, p2, Landroid/util/TypedValue;->data:I

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimaryDark:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    return-void
.end method

.method private bQnBA5(F)F
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->lastState:I

    sub-int v1, v0, v1

    const/4 v2, -0x3

    if-eq v1, v2, :cond_c

    const/4 v2, -0x2

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq v1, v2, :cond_9

    const/4 v2, -0x1

    const/4 v5, 0x3

    if-eq v1, v2, :cond_7

    const/4 v2, 0x4

    if-eq v1, v4, :cond_5

    if-eq v1, v3, :cond_3

    if-eq v1, v5, :cond_2

    if-ne v0, v4, :cond_1

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    goto :goto_3

    :cond_1
    if-ne v0, v2, :cond_b

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    goto :goto_3

    :cond_2
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    :goto_1
    sub-float v1, v0, v1

    mul-float/2addr v1, p1

    sub-float p1, v0, v1

    goto :goto_3

    :cond_3
    if-ne v0, v2, :cond_4

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    goto :goto_1

    :cond_4
    if-ne v0, v5, :cond_b

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOn2LeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    goto :goto_1

    :cond_5
    if-ne v0, v3, :cond_6

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    goto :goto_3

    :cond_6
    if-ne v0, v2, :cond_b

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOn2LeftX:F

    goto :goto_1

    :cond_7
    if-ne v0, v5, :cond_8

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOn2LeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    goto :goto_2

    :cond_8
    if-ne v0, v4, :cond_b

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    goto :goto_3

    :cond_9
    if-ne v0, v4, :cond_a

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOn2LeftX:F

    goto :goto_2

    :cond_a
    if-ne v0, v3, :cond_b

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOff2LeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    goto :goto_2

    :cond_b
    const/4 p1, 0x0

    goto :goto_3

    :cond_c
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    :goto_2
    sub-float/2addr v1, v0

    mul-float/2addr v1, p1

    add-float p1, v0, v1

    :goto_3
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    sub-float/2addr p1, v0

    return p1
.end method

.method private n278k7(F)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bLeft:F

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    add-float/2addr v1, v2

    iput v1, v0, Landroid/graphics/RectF;->left:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRight:F

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    div-float/2addr v2, v3

    sub-float/2addr v1, v2

    iput v1, v0, Landroid/graphics/RectF;->right:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    const/high16 v2, 0x42b40000    # 90.0f

    const/high16 v4, 0x43340000    # 180.0f

    invoke-virtual {v0, v1, v2, v4}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bLeft:F

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffset:F

    mul-float/2addr v2, p1

    add-float/2addr v1, v2

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    div-float/2addr v2, v3

    add-float/2addr v1, v2

    iput v1, v0, Landroid/graphics/RectF;->left:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRight:F

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffset:F

    mul-float/2addr p1, v2

    add-float/2addr v1, p1

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    div-float/2addr p1, v3

    sub-float/2addr v1, p1

    iput v1, v0, Landroid/graphics/RectF;->right:F

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    const/high16 v1, 0x43870000    # 270.0f

    invoke-virtual {p1, v0, v1, v4}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    return-void
.end method

.method private refreshState(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    const/4 v1, 0x1

    if-nez v0, :cond_1

    const/4 v2, 0x4

    if-ne p1, v2, :cond_1

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    goto :goto_1

    :cond_1
    if-eqz v0, :cond_2

    if-ne p1, v1, :cond_2

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    :cond_2
    :goto_1
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->lastState:I

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->postInvalidate()V

    return-void
.end method


# virtual methods
.method public isOpened()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    return v0
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isCanVisibleDrawing:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    const/4 v2, 0x4

    const/4 v3, 0x3

    if-eq v0, v2, :cond_3

    if-ne v0, v3, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :cond_3
    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    if-eqz v1, :cond_4

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimary:I

    goto :goto_2

    :cond_4
    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOff:I

    :goto_2
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sAnim:F

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->animationSpeed:F

    sub-float v4, v0, v2

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    if-lez v4, :cond_5

    sub-float/2addr v0, v2

    goto :goto_3

    :cond_5
    move v0, v5

    :goto_3
    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sAnim:F

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    sub-float v6, v4, v2

    cmpl-float v6, v6, v5

    if-lez v6, :cond_6

    sub-float/2addr v4, v2

    goto :goto_4

    :cond_6
    move v4, v5

    :goto_4
    iput v4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->interpolator:Landroid/view/animation/AccelerateInterpolator;

    invoke-virtual {v2, v0}, Landroid/view/animation/AccelerateInterpolator;->getInterpolation(F)F

    move-result v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->interpolator:Landroid/view/animation/AccelerateInterpolator;

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    invoke-virtual {v2, v4}, Landroid/view/animation/AccelerateInterpolator;->getInterpolation(F)F

    move-result v2

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sScale:F

    const/high16 v6, 0x3f800000    # 1.0f

    if-eqz v1, :cond_7

    move v7, v0

    goto :goto_5

    :cond_7
    sub-float v7, v6, v0

    :goto_5
    mul-float/2addr v4, v7

    iget v7, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sRight:F

    iget v8, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sCenterX:F

    sub-float/2addr v7, v8

    iget v8, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRadius:F

    sub-float/2addr v7, v8

    if-eqz v1, :cond_8

    sub-float v0, v6, v0

    :cond_8
    mul-float/2addr v7, v0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sCenterX:F

    add-float/2addr v0, v7

    iget v7, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sCenterY:F

    invoke-virtual {p1, v4, v4, v0, v7}, Landroid/graphics/Canvas;->scale(FFFF)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    const/4 v4, -0x1

    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    iget-object v7, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-direct {p0, v2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bQnBA5(F)F

    move-result v0

    iget v7, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->shadowReservedHeight:F

    invoke-virtual {p1, v0, v7}, Landroid/graphics/Canvas;->translate(FF)V

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    if-eq v0, v3, :cond_9

    const/4 v3, 0x2

    if-ne v0, v3, :cond_a

    :cond_9
    sub-float v2, v6, v2

    :cond_a
    invoke-direct {p0, v2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->n278k7(F)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->hasShadow:Z

    if-eqz v0, :cond_b

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->shadowGradient:Landroid/graphics/RadialGradient;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_b
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->shadowReservedHeight:F

    neg-float v0, v0

    invoke-virtual {p1, v5, v0}, Landroid/graphics/Canvas;->translate(FF)V

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bWidth:F

    const/high16 v2, 0x40000000    # 2.0f

    div-float v3, v0, v2

    div-float/2addr v0, v2

    const v2, 0x3f7ae148    # 0.98f

    invoke-virtual {p1, v2, v2, v3, v0}, Landroid/graphics/Canvas;->scale(FFFF)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float/2addr v2, v3

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    if-eqz v1, :cond_c

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimaryDark:I

    goto :goto_6

    :cond_c
    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOffDark:I

    :goto_6
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bPath:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->reset()V

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sAnim:F

    cmpl-float p1, p1, v5

    if-gtz p1, :cond_d

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    cmpl-float p1, p1, v5

    if-lez p1, :cond_e

    :cond_d
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->invalidate()V

    :cond_e
    return-void
.end method

.method protected onMeasure(II)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p1

    const/high16 v1, -0x80000000

    const/high16 v2, 0x40000000    # 2.0f

    if-ne p1, v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v4, 0x42600000    # 56.0f

    mul-float/2addr v3, v4

    const/high16 v4, 0x3f000000    # 0.5f

    add-float/2addr v3, v4

    float-to-int v3, v3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingLeft()I

    move-result v4

    add-int/2addr v3, v4

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingRight()I

    move-result v4

    add-int/2addr v3, v4

    if-ne p1, v1, :cond_2

    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    goto :goto_1

    :cond_2
    move v0, v3

    :goto_1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p2

    if-ne p2, v2, :cond_3

    goto :goto_2

    :cond_3
    int-to-float v2, v0

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->ratioAspect:F

    mul-float/2addr v2, v3

    float-to-int v2, v2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingTop()I

    move-result v3

    add-int/2addr v2, v3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingBottom()I

    move-result v3

    add-int/2addr v2, v3

    if-ne p2, v1, :cond_4

    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_2

    :cond_4
    move p1, v2

    :goto_2
    invoke-virtual {p0, v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setMeasuredDimension(II)V

    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;->access$000(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;)Z

    move-result p1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x4

    goto :goto_1

    :cond_1
    const/4 p1, 0x1

    :goto_1
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->invalidate()V

    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;

    invoke-direct {v1, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;-><init>(Landroid/os/Parcelable;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isOpened:Z

    invoke-static {v1, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;->access$002(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$m6qjx1;Z)Z

    return-object v1
.end method

.method protected onSizeChanged(IIII)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingLeft()I

    move-result p3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingRight()I

    move-result p4

    add-int/2addr p3, p4

    if-le p1, p3, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingTop()I

    move-result p3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingBottom()I

    move-result p4

    add-int/2addr p3, p4

    if-le p2, p3, :cond_1

    const/4 p3, 0x1

    goto :goto_1

    :cond_1
    const/4 p3, 0x0

    :goto_1
    iput-boolean p3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->isCanVisibleDrawing:Z

    if-eqz p3, :cond_3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingLeft()I

    move-result p3

    sub-int p3, p1, p3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingRight()I

    move-result p4

    sub-int/2addr p3, p4

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingTop()I

    move-result p4

    sub-int/2addr p2, p4

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingBottom()I

    move-result p4

    sub-int/2addr p2, p4

    int-to-float p3, p3

    iget p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->ratioAspect:F

    mul-float v0, p3, p4

    int-to-float p2, p2

    cmpg-float v0, v0, p2

    if-gez v0, :cond_2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingLeft()I

    move-result p4

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingRight()I

    move-result v0

    sub-int/2addr p1, v0

    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->ratioAspect:F

    mul-float/2addr p3, v0

    sub-float/2addr p2, p3

    float-to-int p2, p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingTop()I

    move-result p3

    div-int/lit8 p2, p2, 0x2

    add-int/2addr p3, p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getHeight()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingBottom()I

    move-result v1

    sub-int/2addr v0, v1

    sub-int/2addr v0, p2

    goto :goto_2

    :cond_2
    div-float/2addr p2, p4

    sub-float/2addr p3, p2

    float-to-int p1, p3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingLeft()I

    move-result p2

    div-int/lit8 p1, p1, 0x2

    add-int p4, p2, p1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getWidth()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingRight()I

    move-result p3

    sub-int/2addr p2, p3

    sub-int p1, p2, p1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingTop()I

    move-result p3

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getHeight()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->getPaddingBottom()I

    move-result v0

    sub-int v0, p2, v0

    :goto_2
    sub-int p2, v0, p3

    int-to-float p2, p2

    const v1, 0x3d8f5c29    # 0.07f

    mul-float/2addr p2, v1

    float-to-int p2, p2

    int-to-float p2, p2

    iput p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->shadowReservedHeight:F

    int-to-float p4, p4

    int-to-float p3, p3

    add-float/2addr p3, p2

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sRight:F

    int-to-float v0, v0

    sub-float/2addr v0, p2

    sub-float p2, v0, p3

    add-float v1, p1, p4

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v1, v2

    iput v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sCenterX:F

    add-float v1, v0, p3

    div-float v5, v1, v2

    iput v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sCenterY:F

    iput p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bLeft:F

    iput p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bWidth:F

    add-float v1, p4, p2

    iput v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRight:F

    div-float v1, p2, v2

    const v3, 0x3f733333    # 0.95f

    mul-float/2addr v3, v1

    iput v3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRadius:F

    const v4, 0x3e4ccccd    # 0.2f

    mul-float/2addr v4, v3

    iput v4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffset:F

    sub-float/2addr v1, v3

    mul-float/2addr v1, v2

    iput v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    sub-float/2addr p1, p2

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOnLeftX:F

    sub-float/2addr p1, v4

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOn2LeftX:F

    iput p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOffLeftX:F

    add-float/2addr v4, p4

    iput v4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bOff2LeftX:F

    const/high16 p1, 0x3f800000    # 1.0f

    div-float/2addr v1, p2

    sub-float/2addr p1, v1

    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sScale:F

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput p3, p1, Landroid/graphics/RectF;->top:F

    iput v0, p1, Landroid/graphics/RectF;->bottom:F

    iput p4, p1, Landroid/graphics/RectF;->left:F

    add-float/2addr p4, p2

    iput p4, p1, Landroid/graphics/RectF;->right:F

    iget-object p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    const/high16 v1, 0x42b40000    # 90.0f

    const/high16 v3, 0x43340000    # 180.0f

    invoke-virtual {p4, p1, v1, v3}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    iget p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sRight:F

    sub-float/2addr p4, p2

    iput p4, p1, Landroid/graphics/RectF;->left:F

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sRight:F

    iput p2, p1, Landroid/graphics/RectF;->right:F

    iget-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    const/high16 p4, 0x43870000    # 270.0f

    invoke-virtual {p2, p1, p4, v3}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sPath:Landroid/graphics/Path;

    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bLeft:F

    iput p2, p1, Landroid/graphics/RectF;->left:F

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRight:F

    iput p2, p1, Landroid/graphics/RectF;->right:F

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    div-float/2addr p2, v2

    add-float/2addr p3, p2

    iput p3, p1, Landroid/graphics/RectF;->top:F

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRectF:Landroid/graphics/RectF;

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bStrokeWidth:F

    div-float/2addr p2, v2

    sub-float/2addr v0, p2

    iput v0, p1, Landroid/graphics/RectF;->bottom:F

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRight:F

    iget p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bLeft:F

    add-float/2addr p1, p2

    div-float v4, p1, v2

    iget p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorShadow:I

    shr-int/lit8 p2, p1, 0x10

    and-int/lit16 p2, p2, 0xff

    shr-int/lit8 p3, p1, 0x8

    and-int/lit16 p3, p3, 0xff

    and-int/lit16 p1, p1, 0xff

    new-instance p4, Landroid/graphics/RadialGradient;

    iget v6, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bRadius:F

    const/16 v0, 0xc8

    invoke-static {v0, p2, p3, p1}, Landroid/graphics/Color;->argb(IIII)I

    move-result v7

    const/16 v0, 0x19

    invoke-static {v0, p2, p3, p1}, Landroid/graphics/Color;->argb(IIII)I

    move-result v8

    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v3, p4

    invoke-direct/range {v3 .. v9}, Landroid/graphics/RadialGradient;-><init>(FFFIILandroid/graphics/Shader$TileMode;)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->shadowGradient:Landroid/graphics/RadialGradient;

    :cond_3
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-eq v0, v2, :cond_1

    if-ne v0, v1, :cond_6

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sAnim:F

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    mul-float/2addr v0, v3

    const/4 v3, 0x0

    cmpl-float v0, v0, v3

    if-nez v0, :cond_6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-eqz v0, :cond_5

    if-eq v0, v1, :cond_2

    goto :goto_2

    :cond_2
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->lastState:I

    const/high16 v3, 0x3f800000    # 1.0f

    iput v3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    if-ne v0, v1, :cond_3

    const/4 v0, 0x2

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->refreshState(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->listener:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;

    invoke-interface {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;->toggleToOn(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;)V

    goto :goto_1

    :cond_3
    if-ne v0, v2, :cond_4

    const/4 v0, 0x3

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->refreshState(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->listener:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;

    invoke-interface {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;->toggleToOff(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;)V

    :cond_4
    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->mOnClickListener:Landroid/view/View$OnClickListener;

    if-eqz v0, :cond_6

    invoke-interface {v0, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    goto :goto_2

    :cond_5
    return v1

    :cond_6
    :goto_2
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setColor(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOff:I

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOffDark:I

    invoke-virtual {p0, p1, p2, v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setColor(IIII)V

    return-void
.end method

.method public setColor(IIII)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorShadow:I

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setColor(IIIII)V

    return-void
.end method

.method public setColor(IIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimary:I

    iput p2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorPrimaryDark:I

    iput p3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOff:I

    iput p4, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorOffDark:I

    iput p5, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->colorShadow:I

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->invalidate()V

    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->mOnClickListener:Landroid/view/View$OnClickListener;

    return-void
.end method

.method public setOnStateChangedListener(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->listener:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DDLc"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setOpened(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    const/4 p1, 0x4

    goto :goto_1

    :cond_1
    const/4 p1, 0x1

    :goto_1
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    if-ne p1, v0, :cond_2

    return-void

    :cond_2
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->refreshState(I)V

    return-void
.end method

.method public setShadow(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->hasShadow:Z

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->invalidate()V

    return-void
.end method

.method public toggleSwitch(Z)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    move p1, v0

    goto :goto_1

    :cond_1
    move p1, v1

    :goto_1
    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->state:I

    if-ne p1, v2, :cond_2

    return-void

    :cond_2
    const/high16 v3, 0x3f800000    # 1.0f

    if-ne p1, v0, :cond_3

    if-eq v2, v1, :cond_4

    const/4 v4, 0x2

    if-eq v2, v4, :cond_4

    :cond_3
    if-ne p1, v1, :cond_5

    if-eq v2, v0, :cond_4

    const/4 v0, 0x3

    if-ne v2, v0, :cond_5

    :cond_4
    iput v3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->sAnim:F

    :cond_5
    iput v3, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->bAnim:F

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->refreshState(I)V

    return-void
.end method
