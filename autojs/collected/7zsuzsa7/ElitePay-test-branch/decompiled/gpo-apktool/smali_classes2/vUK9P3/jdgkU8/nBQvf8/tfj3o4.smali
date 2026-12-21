.class LvUK9P3/jdgkU8/nBQvf8/tfj3o4;
.super Landroid/widget/BaseAdapter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;
    }
.end annotation


# instance fields
.field private _activatedMonth:I

.field private _colors:Ljava/util/HashMap;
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

.field private _maxMonth:I

.field private _minMonth:I

.field private final mOnDayClickListener:LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;

.field private mOnDaySelectedListener:LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    new-instance v0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;

    invoke-direct {v0, p0}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;-><init>(LvUK9P3/jdgkU8/nBQvf8/tfj3o4;)V

    iput-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->mOnDayClickListener:LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;

    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_context:Landroid/content/Context;

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->setRange()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/jdgkU8/nBQvf8/tfj3o4;)LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->mOnDaySelectedListener:LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;

    return-object p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_1

    check-cast p2, LvUK9P3/jdgkU8/nBQvf8/invf67;

    goto :goto_1

    :cond_1
    new-instance p2, LvUK9P3/jdgkU8/nBQvf8/invf67;

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_context:Landroid/content/Context;

    invoke-direct {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;-><init>(Landroid/content/Context;)V

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_colors:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setColors(Ljava/util/HashMap;)V

    new-instance p1, Landroid/widget/AbsListView$LayoutParams;

    const/4 p3, -0x1

    invoke-direct {p1, p3, p3}, Landroid/widget/AbsListView$LayoutParams;-><init>(II)V

    invoke-virtual {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x1

    invoke-virtual {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setClickable(Z)V

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->mOnDayClickListener:LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;

    invoke-virtual {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setOnMonthClickListener(LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;)V

    :goto_1
    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_context:Landroid/content/Context;

    sget p3, LvUK9P3/cpB543/d5rQB1/cKKzh4/R$drawable;->month_ripplr:I

    invoke-virtual {p1, p3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_activatedMonth:I

    iget p3, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_minMonth:I

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_maxMonth:I

    invoke-virtual {p2, p1, p3, v0}, LvUK9P3/jdgkU8/nBQvf8/invf67;->setMonthParams(III)V

    invoke-virtual {p2}, LvUK9P3/jdgkU8/nBQvf8/invf67;->reuse()V

    invoke-virtual {p2}, LvUK9P3/jdgkU8/nBQvf8/invf67;->invalidate()V

    return-object p2
.end method

.method isCalendarInRange(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_minMonth:I

    if-lt p1, v0, :cond_1

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_maxMonth:I

    if-gt p1, v0, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method setColors(Ljava/util/HashMap;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_colors:Ljava/util/HashMap;

    return-void
.end method

.method public setOnDaySelectedListener(LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->mOnDaySelectedListener:LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;

    return-void
.end method

.method public setRange()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_minMonth:I

    const/16 v0, 0xb

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_maxMonth:I

    const/4 v0, 0x7

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_activatedMonth:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->notifyDataSetInvalidated()V

    return-void
.end method

.method public setSelectedMonth(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDt9"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDtr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_activatedMonth:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->notifyDataSetChanged()V

    return-void
.end method

.method tPu8w0(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0xb

    if-gt p1, v0, :cond_1

    if-ltz p1, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_maxMonth:I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DDt6"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method vlzbx4(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    const/16 v0, 0xb

    if-gt p1, v0, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_activatedMonth:I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DDtA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method xH8gA7(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    const/16 v0, 0xb

    if-gt p1, v0, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->_minMonth:I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DDt5"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
