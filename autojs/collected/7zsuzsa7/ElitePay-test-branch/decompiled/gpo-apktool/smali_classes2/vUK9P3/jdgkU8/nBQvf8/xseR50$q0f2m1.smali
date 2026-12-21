.class LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;
.super Landroid/widget/BaseAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/jdgkU8/nBQvf8/xseR50;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "q0f2m1"
.end annotation


# instance fields
.field private final ITEM_LAYOUT:I

.field private __activatedYear:I

.field private __count:I

.field private final __inflater:Landroid/view/LayoutInflater;

.field private __maxYear:I

.field private __minYear:I

.field final synthetic this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;


# direct methods
.method public constructor <init>(LvUK9P3/jdgkU8/nBQvf8/xseR50;Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    sget p1, LvUK9P3/cpB543/d5rQB1/cKKzh4/R$layout;->year_label_text_view:I

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->ITEM_LAYOUT:I

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__inflater:Landroid/view/LayoutInflater;

    return-void
.end method


# virtual methods
.method public areAllItemsEnabled()Z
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

.method public getCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__count:I

    return v0
.end method

.method public getItem(I)Ljava/lang/Integer;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->getYearForPosition(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getItem(I)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->getItem(I)Ljava/lang/Integer;

    move-result-object p1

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
    invoke-virtual {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->getYearForPosition(I)I

    move-result p1

    int-to-long v0, p1

    return-wide v0
.end method

.method public getItemViewType(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public getPositionForYear(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    sub-int/2addr p1, v0

    return p1
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p2, :cond_1

    move v2, v0

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    if-eqz v2, :cond_2

    iget-object p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__inflater:Landroid/view/LayoutInflater;

    iget v3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->ITEM_LAYOUT:I

    invoke-virtual {p2, v3, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    goto :goto_2

    :cond_2
    check-cast p2, Landroid/widget/TextView;

    :goto_2
    invoke-virtual {p0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->getYearForPosition(I)I

    move-result p1

    iget p3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__activatedYear:I

    if-ne p3, p1, :cond_3

    goto :goto_3

    :cond_3
    move v0, v1

    :goto_3
    if-nez v2, :cond_4

    invoke-virtual {p2}, Landroid/widget/TextView;->getTag()Ljava/lang/Object;

    move-result-object p3

    if-nez p3, :cond_4

    invoke-virtual {p2}, Landroid/widget/TextView;->getTag()Ljava/lang/Object;

    move-result-object p3

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_8

    :cond_4
    if-eqz v0, :cond_6

    iget-object p3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p3, p3, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_colors:Ljava/util/HashMap;

    const-string v1, "DDtn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_5

    iget-object p3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p3, p3, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_colors:Ljava/util/HashMap;

    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_5
    const/high16 p3, 0x41c80000    # 25.0f

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextSize(F)V

    goto :goto_4

    :cond_6
    iget-object p3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p3, p3, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_colors:Ljava/util/HashMap;

    const-string v1, "DDtD"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_7

    iget-object p3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p3, p3, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_colors:Ljava/util/HashMap;

    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_7
    const/high16 p3, 0x41a00000    # 20.0f

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextSize(F)V

    :goto_4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTag(Ljava/lang/Object;)V

    :cond_8
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-object p2
.end method

.method public getViewTypeCount()I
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

.method public getYearForPosition(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    add-int/2addr v0, p1

    return v0
.end method

.method public hasStableIds()Z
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

.method public isEmpty()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public isEnabled(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method protected lF8wH2(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__maxYear:I

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    sub-int/2addr p1, v0

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__count:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->notifyDataSetInvalidated()V

    return-void
.end method

.method public setRange(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sub-int v0, p2, p1

    add-int/lit8 v0, v0, 0x1

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    if-ne v1, p1, :cond_1

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__maxYear:I

    if-ne v1, p2, :cond_1

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__count:I

    if-eq v1, v0, :cond_2

    :cond_1
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__maxYear:I

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__count:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->notifyDataSetInvalidated()V

    :cond_2
    return-void
.end method

.method public setSelection(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__activatedYear:I

    if-eq v0, p1, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__activatedYear:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->notifyDataSetChanged()V

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method protected wtgUY3(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__maxYear:I

    sub-int/2addr v0, p1

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__count:I

    invoke-virtual {p0}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->notifyDataSetInvalidated()V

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
    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__minYear:I

    if-lt p1, v0, :cond_1

    iget v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__maxYear:I

    if-gt p1, v0, :cond_1

    iput p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->__activatedYear:I

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    invoke-virtual {v0, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setYear(I)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "DDt7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
