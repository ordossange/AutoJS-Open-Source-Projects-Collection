.class public LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/xxUSK0;


# instance fields
.field protected mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

.field protected mContentView:Landroid/view/View;

.field protected mEnableLoadMore:Z

.field protected mEnableRefresh:Z

.field protected mFixedFooter:Landroid/view/View;

.field protected mFixedHeader:Landroid/view/View;

.field protected mFooterHeight:I

.field protected mHeaderHeight:I

.field protected mMotionEvent:Landroid/view/MotionEvent;

.field protected mRealContentView:Landroid/view/View;

.field protected mScrollableView:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mHeaderHeight:I

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mFooterHeight:I

    iput-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mEnableRefresh:Z

    iput-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mEnableLoadMore:Z

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    invoke-direct {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mRealContentView:Landroid/view/View;

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    return-void
.end method

.method public static aL84p5(Landroid/view/View;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p0, Landroid/widget/AbsListView;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroid/widget/ScrollView;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroidx/core/view/ScrollingView;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroidx/core/view/NestedScrollingChild;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroidx/core/view/NestedScrollingParent;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroid/webkit/WebView;

    if-nez v0, :cond_2

    instance-of p0, p0, Landroidx/viewpager/widget/ViewPager;

    if-eqz p0, :cond_1

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p0, 0x1

    :goto_2
    return p0
.end method

.method protected static mq5QV7(Landroid/view/View;)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    :cond_1
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    const/4 v2, 0x0

    invoke-static {v2, v2, v1}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v1

    iget v3, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-lez v3, :cond_2

    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v0, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    goto :goto_1

    :cond_2
    invoke-static {v2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    :goto_1
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->measure(II)V

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p0

    return p0
.end method

.method protected static scrollListBy(Landroid/widget/AbsListView;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, Landroid/widget/AbsListView;->scrollListBy(I)V

    return-void
.end method


# virtual methods
.method public b0hnV8()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mEnableRefresh:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->b0hnV8(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method protected findScrollableView(Landroid/view/View;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->isInEditMode()Z

    move-result v1

    :goto_1
    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    if-eqz v2, :cond_1

    instance-of v3, v2, Landroidx/core/view/NestedScrollingParent;

    if-eqz v3, :cond_3

    instance-of v3, v2, Landroidx/core/view/NestedScrollingChild;

    if-nez v3, :cond_3

    :cond_1
    if-nez v2, :cond_2

    const/4 v2, 0x1

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    invoke-virtual {p0, p1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->findScrollableViewInternal(Landroid/view/View;Z)Landroid/view/View;

    move-result-object p1

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    if-ne p1, v2, :cond_4

    :cond_3
    return-void

    :cond_4
    if-nez v1, :cond_6

    if-nez v0, :cond_5

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$1;

    invoke-direct {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;)V

    :cond_5
    invoke-static {p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3;->tOOG84(Landroid/view/View;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;)V

    :cond_6
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    goto :goto_1
.end method

.method protected findScrollableViewByEvent(Landroid/view/View;Landroid/view/MotionEvent;Landroid/view/View;)Landroid/view/View;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_3

    if-eqz p2, :cond_3

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    :goto_1
    if-lez v0, :cond_3

    add-int/lit8 v2, v0, -0x1

    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    invoke-static {p1, v2, v3, v4, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/g0cq95;->qDUAX9(Landroid/view/ViewGroup;Landroid/view/View;FFLandroid/graphics/PointF;)Z

    move-result v3

    if-eqz v3, :cond_2

    instance-of p1, v2, Landroidx/viewpager/widget/ViewPager;

    if-nez p1, :cond_1

    invoke-static {v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->aL84p5(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_1

    return-object v2

    :cond_1
    invoke-static {p2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    iget p2, v1, Landroid/graphics/PointF;->x:F

    iget v0, v1, Landroid/graphics/PointF;->y:F

    invoke-virtual {p1, p2, v0}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    invoke-virtual {p0, v2, p1, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->findScrollableViewByEvent(Landroid/view/View;Landroid/view/MotionEvent;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_2
    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_3
    return-object p3
.end method

.method protected findScrollableViewInternal(Landroid/view/View;Z)Landroid/view/View;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(Ljava/util/Collection;)V

    const/4 v1, 0x0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Queue;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_4

    if-nez v1, :cond_4

    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_1

    if-nez p2, :cond_2

    if-eq v2, p1, :cond_3

    :cond_2
    invoke-static {v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->aL84p5(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_3

    move-object v1, v2

    goto :goto_1

    :cond_3
    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_1

    check-cast v2, Landroid/view/ViewGroup;

    const/4 v3, 0x0

    :goto_2
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_4
    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    move-object p1, v1

    :goto_3
    return-object p1
.end method

.method public fling(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    instance-of v1, v0, Landroid/widget/ScrollView;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/widget/ScrollView;

    invoke-virtual {v0, p1}, Landroid/widget/ScrollView;->fling(I)V

    goto :goto_1

    :cond_1
    instance-of v1, v0, Landroid/widget/AbsListView;

    if-eqz v1, :cond_2

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    check-cast v0, Landroid/widget/AbsListView;

    invoke-virtual {v0, p1}, Landroid/widget/AbsListView;->fling(I)V

    goto :goto_1

    :cond_2
    instance-of v1, v0, Landroid/webkit/WebView;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    check-cast v0, Landroid/webkit/WebView;

    invoke-virtual {v0, v2, p1}, Landroid/webkit/WebView;->flingScroll(II)V

    goto :goto_1

    :cond_3
    instance-of v1, v0, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v1, :cond_4

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->fling(II)Z

    goto :goto_1

    :cond_4
    instance-of v1, v0, Landroidx/core/widget/NestedScrollView;

    if-eqz v1, :cond_5

    check-cast v0, Landroidx/core/widget/NestedScrollView;

    invoke-virtual {v0, p1}, Landroidx/core/widget/NestedScrollView;->fling(I)V

    :cond_5
    :goto_1
    return-void
.end method

.method public g1SXb2()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mEnableLoadMore:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->g1SXb2(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public getLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public getMeasuredHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    return v0
.end method

.method public getMeasuredWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    return v0
.end method

.method public getScrollableView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    return-object v0
.end method

.method public layout(IIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public measure(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0, p1, p2}, Landroid/view/View;->measure(II)V

    return-void
.end method

.method public moveSpinner(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mRealContentView:Landroid/view/View;

    int-to-float v1, p1

    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mFixedHeader:Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mFixedFooter:Landroid/view/View;

    if-eqz v0, :cond_2

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationY(F)V

    :cond_2
    return-void
.end method

.method public onActionDown(Landroid/view/MotionEvent;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mMotionEvent:Landroid/view/MotionEvent;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v0

    neg-int v0, v0

    int-to-float v0, v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    neg-int v1, v1

    int-to-float v1, v1

    invoke-virtual {p1, v0, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    if-eq p1, v0, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mMotionEvent:Landroid/view/MotionEvent;

    invoke-virtual {p0, v0, v1, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->findScrollableViewByEvent(Landroid/view/View;Landroid/view/MotionEvent;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    if-ne p1, v0, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->setActionEvent(Landroid/view/MotionEvent;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mMotionEvent:Landroid/view/MotionEvent;

    invoke-virtual {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->setActionEvent(Landroid/view/MotionEvent;)V

    :goto_1
    return-void
.end method

.method public onActionUpOrCancel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mMotionEvent:Landroid/view/MotionEvent;

    return-void
.end method

.method public onInitialHeaderAndFooter(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mHeaderHeight:I

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mFooterHeight:I

    return-void
.end method

.method public scrollContentWhenFinished(I)Landroid/animation/ValueAnimator$AnimatorUpdateListener;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    if-eqz v0, :cond_3

    if-eqz p1, :cond_3

    if-gez p1, :cond_1

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/g0cq95;->iTzUj4(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    if-lez p1, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mScrollableView:Landroid/view/View;

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/g0cq95;->qGJ3u7(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$2;

    invoke-direct {v0, p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$2;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;I)V

    return-object v0

    :cond_3
    const/4 p1, 0x0

    return-object p1
.end method

.method public setEnableLoadMoreWhenContentNotFull(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->setEnableLoadMoreWhenContentNotFull(Z)V

    return-void
.end method

.method public setScrollBoundaryDecider(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    if-eqz v0, :cond_1

    check-cast p1, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mBoundaryAdapter:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/jTfC22;->setScrollBoundaryDecider(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/rDkYS9;)V

    :goto_1
    return-void
.end method

.method public setUpComponent(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;Landroid/view/View;Landroid/view/View;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {p0, v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->findScrollableView(Landroid/view/View;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;)V

    if-nez p2, :cond_1

    if-eqz p3, :cond_3

    :cond_1
    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mFixedHeader:Landroid/view/View;

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mFixedFooter:Landroid/view/View;

    new-instance v0, Landroid/widget/FrameLayout;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->getRefreshLayout()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    move-result-object v1

    invoke-interface {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;->getLayout()Landroid/view/ViewGroup;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    const/4 v3, -0x1

    invoke-virtual {v0, v2, v3, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;II)V

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->getRefreshLayout()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;->getLayout()Landroid/view/ViewGroup;

    move-result-object p1

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    const/4 p1, 0x1

    if-eqz p2, :cond_2

    invoke-virtual {p2, p1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2, p2}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v2, p2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    invoke-static {p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mq5QV7(Landroid/view/View;)I

    move-result v4

    iput v4, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    new-instance v4, Landroidx/legacy/widget/Space;

    iget-object v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-direct {v4, v5}, Landroidx/legacy/widget/Space;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v4, v3, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v0, p2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    :cond_2
    if-eqz p3, :cond_3

    invoke-virtual {p3, p1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Landroid/view/ViewGroup;

    invoke-virtual {p2, p3}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v1

    invoke-virtual {p2, p3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v2, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-static {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mq5QV7(Landroid/view/View;)I

    move-result v3

    iput v3, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    new-instance v3, Landroidx/legacy/widget/Space;

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mContentView:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v3, v4}, Landroidx/legacy/widget/Space;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2, v3, v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    const/16 p1, 0x50

    iput p1, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    invoke-virtual {v0, p3, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    return-void
.end method
