.class public LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;
.super Landroid/view/ViewGroup$MarginLayoutParams;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "cQUAx8"
.end annotation


# instance fields
.field public backgroundColor:I

.field public spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;


# direct methods
.method public constructor <init>(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->SmartRefreshLayout_Layout:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->SmartRefreshLayout_Layout_layout_srlBackgroundColor:I

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->SmartRefreshLayout_Layout_layout_srlSpinnerStyle:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-static {}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->values()[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    move-result-object p2

    sget v0, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->SmartRefreshLayout_Layout_layout_srlSpinnerStyle:I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->ordinal()I

    move-result v1

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    aget-object p2, p2, v0

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$MarginLayoutParams;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->spinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-void
.end method
