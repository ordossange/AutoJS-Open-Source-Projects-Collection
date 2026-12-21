.class LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;
.super LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "tPd4z4"
.end annotation


# instance fields
.field private mIsScrollOverValid:Z

.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;


# direct methods
.method private constructor <init>(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;-><init>(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)V

    return-void
.end method


# virtual methods
.method public clampViewPositionHorizontal(Landroid/view/View;II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p3

    and-int/lit8 p3, p3, 0x1

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result v0

    goto :goto_1

    :cond_1
    iget-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p3

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    neg-int p1, p1

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result v0

    :cond_2
    :goto_1
    return v0
.end method

.method public clampViewPositionVertical(Landroid/view/View;II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p3

    and-int/lit8 p3, p3, 0x8

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    neg-int p1, p1

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result v0

    :cond_1
    return v0
.end method

.method public getViewHorizontalDragRange(Landroid/view/View;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    return p1
.end method

.method public getViewVerticalDragRange(Landroid/view/View;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p1

    and-int/lit8 p1, p1, 0x8

    return p1
.end method

.method public onViewDragStateChanged(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewDragStateChanged(I)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result v2

    invoke-interface {v1, p1, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;->onScrollStateChange(IF)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method public onViewPositionChanged(Landroid/view/View;IIII)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super/range {p0 .. p5}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewPositionChanged(Landroid/view/View;IIII)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p1

    const/4 p4, 0x1

    and-int/2addr p1, p4

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    int-to-float p5, p2

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$600(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$700(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    add-int/2addr v0, v1

    int-to-float v0, v0

    div-float/2addr p5, v0

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    invoke-static {p1, p5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$502(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;F)F

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p1

    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    int-to-float p5, p2

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$600(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$800(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    add-int/2addr v0, v1

    int-to-float v0, v0

    div-float/2addr p5, v0

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    invoke-static {p1, p5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$502(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;F)F

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p1

    and-int/lit8 p1, p1, 0x8

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    int-to-float p5, p3

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$600(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$900(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v1

    add-int/2addr v0, v1

    int-to-float v0, v0

    div-float/2addr p5, v0

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    invoke-static {p1, p5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$502(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;F)F

    :cond_3
    :goto_1
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1002(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1, p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1102(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->invalidate()V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p1

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p2

    cmpg-float p1, p1, p2

    if-gez p1, :cond_4

    iget-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->mIsScrollOverValid:Z

    if-nez p1, :cond_4

    iput-boolean p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->mIsScrollOverValid:Z

    :cond_4
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_5

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;

    iget-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p3

    invoke-virtual {p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->getViewDragState()I

    move-result p3

    iget-object p5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p5

    invoke-interface {p2, p3, p5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;->onScrollStateChange(IF)V

    goto :goto_2

    :cond_5
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_6

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->getViewDragState()I

    move-result p1

    if-ne p1, p4, :cond_6

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p1

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p2

    cmpl-float p1, p1, p2

    if-ltz p1, :cond_6

    iget-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->mIsScrollOverValid:Z

    if-eqz p1, :cond_6

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->mIsScrollOverValid:Z

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;

    invoke-interface {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;->onScrollOverThreshold()V

    goto :goto_3

    :cond_6
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p1

    const/high16 p2, 0x3f800000    # 1.0f

    cmpl-float p1, p1, p2

    if-ltz p1, :cond_8

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_8

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_8

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;

    instance-of p3, p2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$uVXTH1;

    if-eqz p3, :cond_7

    check-cast p2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$uVXTH1;

    invoke-interface {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$uVXTH1;->onContentViewSwipedBack()V

    goto :goto_4

    :cond_8
    return-void
.end method

.method public onViewReleased(Landroid/view/View;FF)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v1

    and-int/lit8 v1, v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    cmpl-float p1, p2, v2

    if-gtz p1, :cond_2

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p1

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_1

    goto :goto_1

    :cond_1
    move v0, v3

    goto :goto_2

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$700(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result p1

    add-int/2addr v0, p1

    add-int/lit8 v0, v0, 0xa

    :goto_2
    move p1, v3

    move v3, v0

    goto/16 :goto_5

    :cond_3
    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v1

    and-int/lit8 v1, v1, 0x2

    if-eqz v1, :cond_6

    cmpg-float p1, p2, v2

    if-ltz p1, :cond_5

    cmpl-float p1, p2, v2

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p1

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_4

    goto :goto_3

    :cond_4
    move p1, v3

    goto :goto_4

    :cond_5
    :goto_3
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$700(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result p1

    add-int/2addr v0, p1

    add-int/lit8 v0, v0, 0xa

    neg-int p1, v0

    :goto_4
    move v4, v3

    move v3, p1

    move p1, v4

    goto :goto_5

    :cond_6
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p2

    and-int/lit8 p2, p2, 0x8

    if-eqz p2, :cond_8

    cmpg-float p2, p3, v2

    if-ltz p2, :cond_7

    cmpl-float p2, p3, v2

    if-nez p2, :cond_8

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p2

    iget-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$1200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F

    move-result p3

    cmpl-float p2, p2, p3

    if-lez p2, :cond_8

    :cond_7
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$900(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result p2

    add-int/2addr p1, p2

    add-int/lit8 p1, p1, 0xa

    neg-int p1, p1

    goto :goto_5

    :cond_8
    move p1, v3

    :goto_5
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p2

    invoke-virtual {p2, v3, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->settleCapturedViewAt(II)Z

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->invalidate()V

    return-void
.end method

.method public tryCaptureView(Landroid/view/View;I)Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v0

    invoke-virtual {p1, v0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isEdgeTouched(II)Z

    move-result p1

    const/16 v0, 0x8

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz p1, :cond_5

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object v3

    invoke-virtual {v3, v2, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isEdgeTouched(II)Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$302(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I

    goto :goto_1

    :cond_1
    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object v3

    invoke-virtual {v3, v1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isEdgeTouched(II)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$302(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I

    goto :goto_1

    :cond_2
    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object v3

    invoke-virtual {v3, v0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isEdgeTouched(II)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$302(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I

    :cond_3
    :goto_1
    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_4

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v5

    invoke-interface {v4, v5}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;->onEdgeTouch(I)V

    goto :goto_2

    :cond_4
    iput-boolean v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->mIsScrollOverValid:Z

    :cond_5
    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v3

    if-eq v3, v2, :cond_9

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v3

    if-ne v3, v1, :cond_6

    goto :goto_3

    :cond_6
    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result v1

    if-ne v1, v0, :cond_7

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object v0

    invoke-virtual {v0, v2, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkTouchSlop(II)Z

    move-result p2

    goto :goto_4

    :cond_7
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I

    move-result p2

    const/16 v0, 0xb

    if-ne p2, v0, :cond_8

    goto :goto_5

    :cond_8
    const/4 v2, 0x0

    goto :goto_5

    :cond_9
    :goto_3
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object v0

    invoke-virtual {v0, v1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkTouchSlop(II)Z

    move-result p2

    :goto_4
    xor-int/2addr v2, p2

    :goto_5
    and-int/2addr p1, v2

    return p1
.end method
