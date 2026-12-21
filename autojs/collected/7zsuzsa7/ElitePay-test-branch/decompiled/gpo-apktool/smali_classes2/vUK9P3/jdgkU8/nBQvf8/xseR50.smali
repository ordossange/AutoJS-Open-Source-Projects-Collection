.class LvUK9P3/jdgkU8/nBQvf8/xseR50;
.super Landroid/widget/ListView;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;,
        LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;
    }
.end annotation


# instance fields
.field final _adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

.field final _childSize:I

.field _colors:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private _context:Landroid/content/Context;

.field _onYearSelectedListener:LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;

.field final _viewSize:I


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

    invoke-direct {p0, p1, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, LvUK9P3/cpB543/d5rQB1/cKKzh4/R$style;->AppTheme:I

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p1, 0x106000d

    invoke-super {p0, p1}, Landroid/widget/ListView;->setSelector(I)V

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
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_context:Landroid/content/Context;

    new-instance p2, Landroid/widget/AbsListView$LayoutParams;

    const/4 p3, -0x1

    const/4 v0, -0x2

    invoke-direct {p2, p3, v0}, Landroid/widget/AbsListView$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p2}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, LvUK9P3/cpB543/d5rQB1/cKKzh4/R$dimen;->datepicker_view_animator_height:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p2

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_viewSize:I

    sget p2, LvUK9P3/cpB543/d5rQB1/cKKzh4/R$dimen;->datepicker_year_label_height:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_childSize:I

    new-instance p1, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;

    invoke-direct {p1, p0}, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;-><init>(LvUK9P3/jdgkU8/nBQvf8/xseR50;)V

    invoke-virtual {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    new-instance p1, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p0, p2}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;-><init>(LvUK9P3/jdgkU8/nBQvf8/xseR50;Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method


# virtual methods
.method public getFirstPositionOffset()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_1

    return v0

    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v0

    return v0
.end method

.method protected lF8wH2(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {v0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->lF8wH2(I)V

    return-void
.end method

.method public setColors(Ljava/util/HashMap;)V
    .locals 1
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
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_colors:Ljava/util/HashMap;

    return-void
.end method

.method public setOnYearSelectedListener(LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_onYearSelectedListener:LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;

    return-void
.end method

.method public setRange(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {v0, p1, p2}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->setRange(II)V

    return-void
.end method

.method public setSelectionCentered(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_viewSize:I

    div-int/lit8 v0, v0, 0x2

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_childSize:I

    div-int/lit8 v1, v1, 0x2

    sub-int/2addr v0, v1

    invoke-virtual {p0, p1, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setSelectionFromTop(II)V

    return-void
.end method

.method public setYear(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {v0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->setSelection(I)Z

    new-instance v0, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;

    invoke-direct {v0, p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;-><init>(LvUK9P3/jdgkU8/nBQvf8/xseR50;I)V

    invoke-virtual {p0, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method protected wtgUY3(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {v0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->wtgUY3(I)V

    return-void
.end method

.method protected z9HJt0(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {v0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->z9HJt0(I)V

    return-void
.end method
