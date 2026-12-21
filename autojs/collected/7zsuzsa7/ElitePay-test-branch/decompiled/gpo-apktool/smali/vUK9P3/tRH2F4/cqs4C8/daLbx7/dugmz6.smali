.class public LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;
.super Landroid/widget/TextView;


# instance fields
.field private backgroundColor:I

.field private context:Landroid/content/Context;

.field private cornerRadius:I

.field private gd_background:Landroid/graphics/drawable/GradientDrawable;

.field private isRadiusHalfHeight:Z

.field private isWidthHeightEqual:Z

.field private strokeColor:I

.field private strokeWidth:I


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

    invoke-direct {p0, p1, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {p3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->gd_background:Landroid/graphics/drawable/GradientDrawable;

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->context:Landroid/content/Context;

    invoke-direct {p0, p1, p2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView_mv_backgroundColor:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->backgroundColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView_mv_cornerRadius:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->cornerRadius:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView_mv_strokeWidth:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeWidth:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView_mv_strokeColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView_mv_isRadiusHalfHeight:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isRadiusHalfHeight:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->MsgView_mv_isWidthHeightEqual:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isWidthHeightEqual:Z

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private setDrawable(Landroid/graphics/drawable/GradientDrawable;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->cornerRadius:I

    int-to-float p2, p2

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget p2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeWidth:I

    invoke-virtual {p1, p2, p3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    return-void
.end method


# virtual methods
.method public getBackgroundColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->backgroundColor:I

    return v0
.end method

.method public getCornerRadius()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->cornerRadius:I

    return v0
.end method

.method public getStrokeColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeColor:I

    return v0
.end method

.method public getStrokeWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeWidth:I

    return v0
.end method

.method public isRadiusHalfHeight()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isRadiusHalfHeight:Z

    return v0
.end method

.method public isWidthHeightEqual()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isWidthHeightEqual:Z

    return v0
.end method

.method protected onLayout(ZIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super/range {p0 .. p5}, Landroid/widget/TextView;->onLayout(ZIIII)V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isRadiusHalfHeight()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getHeight()I

    move-result p1

    div-int/lit8 p1, p1, 0x2

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setCornerRadius(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    :goto_1
    return-void
.end method

.method protected onMeasure(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isWidthHeightEqual()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getWidth()I

    move-result v0

    if-lez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getHeight()I

    move-result v0

    if-lez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getWidth()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getHeight()I

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    const/high16 p2, 0x40000000    # 2.0f

    invoke-static {p1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-super {p0, p1, p1}, Landroid/widget/TextView;->onMeasure(II)V

    return-void

    :cond_1
    invoke-super {p0, p1, p2}, Landroid/widget/TextView;->onMeasure(II)V

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->backgroundColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    return-void
.end method

.method public setBgSelector()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->gd_background:Landroid/graphics/drawable/GradientDrawable;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->backgroundColor:I

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeColor:I

    invoke-direct {p0, v1, v2, v3}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setDrawable(Landroid/graphics/drawable/GradientDrawable;II)V

    const v1, -0x10100a7

    filled-new-array {v1}, [I

    move-result-object v1

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->gd_background:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setCornerRadius(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-float p1, p1

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->z8qBx0(F)I

    move-result p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->cornerRadius:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    return-void
.end method

.method public setIsRadiusHalfHeight(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isRadiusHalfHeight:Z

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    return-void
.end method

.method public setIsWidthHeightEqual(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->isWidthHeightEqual:Z

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    return-void
.end method

.method public setStrokeColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    return-void
.end method

.method public setStrokeWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-float p1, p1

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->z8qBx0(F)I

    move-result p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->strokeWidth:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setBgSelector()V

    return-void
.end method

.method protected z8qBx0(F)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method

.method protected z95Nf4(F)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    mul-float/2addr p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method
