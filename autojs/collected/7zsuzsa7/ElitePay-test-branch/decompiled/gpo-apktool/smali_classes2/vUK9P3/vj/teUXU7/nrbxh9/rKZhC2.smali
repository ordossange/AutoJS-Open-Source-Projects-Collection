.class public LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;
.super Landroid/widget/ArrayAdapter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/widget/ArrayAdapter<",
        "LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;",
        ">;"
    }
.end annotation


# instance fields
.field private final activity:Landroid/app/Activity;

.field private itemList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/content/Context;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0123

    invoke-direct {p0, p2, v0, p3}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->itemList:Ljava/util/List;

    return-void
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->itemList:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public getDropDownView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p2, :cond_1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x109000a

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    new-instance p3, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;

    const/4 v0, 0x0

    invoke-direct {p3, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$1;)V

    const v0, 0x1020014

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    invoke-static {p3, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$102(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;Landroid/widget/TextView;)Landroid/widget/TextView;

    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;

    :goto_1
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->getItem(I)LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;->getValue()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1101f2

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-static {p3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;)Landroid/widget/TextView;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {p3}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f050072

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_2

    :cond_2
    invoke-static {p3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;)Landroid/widget/TextView;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {p3}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f05008a

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setTextColor(I)V

    :goto_2
    return-object p2
.end method

.method public bridge synthetic getItem(I)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->getItem(I)LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;

    move-result-object p1

    return-object p1
.end method

.method public getItem(I)LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->itemList:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->itemList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->itemList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p2, :cond_1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0c0123

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    new-instance p3, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;

    const/4 v0, 0x0

    invoke-direct {p3, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$1;)V

    const v0, 0x7f0905db

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    invoke-static {p3, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$102(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;Landroid/widget/TextView;)Landroid/widget/TextView;

    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;

    :goto_1
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->getItem(I)LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;->getValue()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1101f2

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-static {p3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;)Landroid/widget/TextView;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {p3}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f050072

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_2

    :cond_2
    invoke-static {p3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2$zGnlZ0;)Landroid/widget/TextView;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->activity:Landroid/app/Activity;

    invoke-virtual {p3}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f05008b

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setTextColor(I)V

    :goto_2
    return-object p2
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$bH11J3;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->itemList:Ljava/util/List;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;->notifyDataSetChanged()V

    return-void
.end method
