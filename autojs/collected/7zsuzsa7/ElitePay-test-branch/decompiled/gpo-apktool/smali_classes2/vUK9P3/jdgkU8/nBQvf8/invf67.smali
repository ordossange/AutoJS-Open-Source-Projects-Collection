.class LvUK9P3/jdgkU8/nBQvf8/invf67;
.super Landroid/widget/ListView;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;
    }
.end annotation


# static fields
.field private static final DAY_SEPARATOR_WIDTH:I = 0x1

.field private static final DEFAULT_HEIGHT:I = 0x64

.field private static final DEFAULT_NUM_DAYS:I = 0x4

.field private static final DEFAULT_NUM_ROWS:I = 0x3

.field private static final MAX_NUM_ROWS:I = 0x3


# instance fields
.field private _maxMonth:I

.field private _minMonth:I

.field private _monthBgSelectedColor:I

.field private _monthFontColorDisabled:I

.field private _monthFontColorNormal:I

.field private _monthFontColorSelected:I

.field private _monthHeaderSize:I

.field private _monthNames:[Ljava/lang/String;

.field private _monthNumberDisabledPaint:Landroid/graphics/Paint;

.field private _monthNumberPaint:Landroid/graphics/Paint;

.field private _monthNumberSelectedPaint:Landroid/graphics/Paint;

.field private _monthSelectedCircleSize:I

.field private _monthTextSize:I

.field private _numCells:I

.field private _numDays:I

.field private _numRows:I

.field private _onMonthClickListener:LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;

.field private _padding:I

.field private _rowHeight:I

.field private _rowHeightKey:I

.field private _selectedMonth:I

.field private _width:I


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

    invoke-direct {p0, p1, v0}, LvUK9P3/jdgkU8/nBQvf8/invf67;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, LvUK9P3/cpB543/d5rQB1/cKKzh4/R$style;->MonthPickerDialogStyle:I

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/jdgkU8/nBQvf8/invf67;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x4

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numDays:I

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numCells:I

    const/4 p2, 0x3

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numRows:I

    const/16 p3, 0x28

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_padding:I

    const/16 p3, 0x64

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeight:I

    const/4 p3, -0x1

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_selectedMonth:I

    new-instance p3, Ljava/text/DateFormatSymbols;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-direct {p3, v0}, Ljava/text/DateFormatSymbols;-><init>(Ljava/util/Locale;)V

    invoke-virtual {p3}, Ljava/text/DateFormatSymbols;->getShortMonths()[Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNames:[Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    const/4 p3, 0x2

    const/high16 v0, 0x41800000    # 16.0f

    invoke-static {p3, v0, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p3

    float-to-int p3, p3

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthTextSize:I

    const/4 p3, 0x1

    invoke-static {p3, v0, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthHeaderSize:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/invf67;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    const/high16 v2, 0x422c0000    # 43.0f

    if-ne v1, p3, :cond_1

    invoke-static {p3, v2, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthSelectedCircleSize:I

    goto :goto_1

    :cond_1
    invoke-static {p3, v2, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthSelectedCircleSize:I

    :goto_1
    const/high16 v1, 0x437a0000    # 250.0f

    invoke-static {p3, v1, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeightKey:I

    iget v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthHeaderSize:I

    sub-int/2addr v1, v2

    div-int/2addr v1, p2

    iput v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeight:I

    invoke-static {p3, v0, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    float-to-int p1, p1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_padding:I

    return-void
.end method

.method private dzBDh8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberSelectedPaint:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthBgSelectedColor:I

    if-eqz v0, :cond_1

    iget-object v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberSelectedPaint:Landroid/graphics/Paint;

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberSelectedPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberSelectedPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberSelectedPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorNormal:I

    if-eqz v0, :cond_2

    iget-object v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthTextSize:I

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorDisabled:I

    if-eqz v0, :cond_3

    iget-object v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    :cond_3
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthTextSize:I

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    return-void
.end method

.method private jpqgj1(Landroid/graphics/Canvas;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeight:I

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthTextSize:I

    add-int/2addr v0, v1

    div-int/lit8 v0, v0, 0x2

    add-int/lit8 v0, v0, -0x1

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthHeaderSize:I

    add-int/2addr v0, v1

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_width:I

    iget v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_padding:I

    mul-int/lit8 v2, v2, 0x2

    sub-int/2addr v1, v2

    iget v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numDays:I

    mul-int/lit8 v2, v2, 0x2

    div-int/2addr v1, v2

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_1
    iget-object v5, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNames:[Ljava/lang/String;

    array-length v5, v5

    if-ge v3, v5, :cond_6

    mul-int/lit8 v5, v4, 0x2

    add-int/lit8 v5, v5, 0x1

    mul-int/2addr v5, v1

    iget v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_padding:I

    add-int/2addr v5, v6

    iget v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_selectedMonth:I

    if-ne v6, v3, :cond_1

    int-to-float v6, v5

    iget v7, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthTextSize:I

    div-int/lit8 v7, v7, 0x3

    sub-int v7, v0, v7

    int-to-float v7, v7

    iget v8, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthSelectedCircleSize:I

    int-to-float v8, v8

    iget-object v9, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberSelectedPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v6, v7, v8, v9}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    iget v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorSelected:I

    if-eqz v6, :cond_2

    iget-object v7, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_2

    :cond_1
    iget v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorNormal:I

    if-eqz v6, :cond_2

    iget-object v7, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    invoke-virtual {v7, v6}, Landroid/graphics/Paint;->setColor(I)V

    :cond_2
    :goto_2
    iget v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_minMonth:I

    if-lt v3, v6, :cond_4

    iget v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_maxMonth:I

    if-le v3, v6, :cond_3

    goto :goto_3

    :cond_3
    iget-object v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberPaint:Landroid/graphics/Paint;

    goto :goto_4

    :cond_4
    :goto_3
    iget-object v6, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNumberDisabledPaint:Landroid/graphics/Paint;

    :goto_4
    iget-object v7, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthNames:[Ljava/lang/String;

    aget-object v7, v7, v3

    int-to-float v5, v5

    int-to-float v8, v0

    invoke-virtual {p1, v7, v5, v8, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    add-int/lit8 v4, v4, 0x1

    iget v5, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numDays:I

    if-ne v4, v5, :cond_5

    iget v4, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeight:I

    add-int/2addr v0, v4

    move v4, v2

    :cond_5
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_6
    return-void
.end method

.method private oWU1E1(FF)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_padding:I

    int-to-float v1, v0

    cmpg-float v2, p1, v1

    const/4 v3, -0x1

    if-ltz v2, :cond_3

    iget v2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_width:I

    sub-int v4, v2, v0

    int-to-float v4, v4

    cmpl-float v4, p1, v4

    if-lez v4, :cond_1

    goto :goto_1

    :cond_1
    iget v4, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthHeaderSize:I

    int-to-float v4, v4

    sub-float/2addr p2, v4

    float-to-int p2, p2

    iget v4, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeight:I

    div-int/2addr p2, v4

    sub-float/2addr p1, v1

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numDays:I

    int-to-float v4, v1

    mul-float/2addr p1, v4

    sub-int/2addr v2, v0

    sub-int/2addr v2, v0

    int-to-float v0, v2

    div-float/2addr p1, v0

    float-to-int p1, p1

    add-int/lit8 p1, p1, 0x1

    mul-int/2addr p2, v1

    add-int/2addr p1, p2

    if-ltz p1, :cond_3

    iget p2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numCells:I

    if-le p1, p2, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 p1, p1, -0x1

    return p1

    :cond_3
    :goto_1
    return v3
.end method

.method private onDayClick(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_onMonthClickListener:LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;->onMonthClick(LvUK9P3/jdgkU8/nBQvf8/invf67;I)V

    :cond_1
    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->jpqgj1(Landroid/graphics/Canvas;)V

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
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    iget p2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_rowHeight:I

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numRows:I

    mul-int/2addr p2, v0

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthHeaderSize:I

    mul-int/lit8 v0, v0, 0x2

    add-int/2addr p2, v0

    invoke-virtual {p0, p1, p2}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setMeasuredDimension(II)V

    return-void
.end method

.method protected onSizeChanged(IIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_width:I

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-direct {p0, v0, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->oWU1E1(FF)I

    move-result p1

    if-ltz p1, :cond_2

    invoke-direct {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->onDayClick(I)V

    :cond_2
    :goto_1
    return v1
.end method

.method public reuse()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x3

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numRows:I

    return-void
.end method

.method protected setColors(Ljava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDtl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthBgSelectedColor:I

    :cond_1
    const-string v0, "DDtq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorNormal:I

    :cond_2
    const-string v0, "DDtV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorSelected:I

    :cond_3
    const-string v0, "DDtv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_monthFontColorDisabled:I

    :cond_4
    invoke-direct {p0}, LvUK9P3/jdgkU8/nBQvf8/invf67;->dzBDh8()V

    return-void
.end method

.method setMonthParams(III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_selectedMonth:I

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_minMonth:I

    iput p3, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_maxMonth:I

    const/16 p1, 0xc

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_numCells:I

    return-void
.end method

.method public setOnMonthClickListener(LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/invf67;->_onMonthClickListener:LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;

    return-void
.end method
