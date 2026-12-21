.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;
    }
.end annotation


# static fields
.field public static TAG:Ljava/lang/String;


# instance fields
.field protected baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

.field private mGestureDetector:Landroidx/core/view/GestureDetectorCompat;

.field private mIsPrepressed:Z

.field private mIsShowPress:Z

.field private mPressedView:Landroid/view/View;

.field private recyclerView:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "nKn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsPrepressed:Z

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsShowPress:Z

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mPressedView:Landroid/view/View;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsPrepressed:Z

    return p0
.end method

.method static synthetic access$002(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsPrepressed:Z

    return p1
.end method

.method static synthetic access$100(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mPressedView:Landroid/view/View;

    return-object p0
.end method

.method static synthetic access$102(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/View;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mPressedView:Landroid/view/View;

    return-object p1
.end method

.method static synthetic access$202(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsShowPress:Z

    return p1
.end method

.method static synthetic access$300(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->pfm5f9(I)Z

    move-result p0

    return p0
.end method

.method static synthetic access$400(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroid/view/MotionEvent;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->kviwa4(Landroid/view/MotionEvent;Landroid/view/View;)V

    return-void
.end method

.method private iuL5H7(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x555

    if-eq p1, v0, :cond_2

    const/16 v0, 0x111

    if-eq p1, v0, :cond_2

    const/16 v0, 0x333

    if-eq p1, v0, :cond_2

    const/16 v0, 0x222

    if-ne p1, v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, 0x1

    :goto_2
    return p1
.end method

.method private kviwa4(Landroid/view/MotionEvent;Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-virtual {p2}, Landroid/view/View;->getY()F

    move-result p2

    sub-float/2addr p1, p2

    invoke-virtual {v0, v1, p1}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    :cond_1
    return-void
.end method

.method private pfm5f9(I)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object v0

    check-cast v0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    goto :goto_1

    :cond_1
    return v1

    :cond_2
    :goto_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    invoke-virtual {v0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->getItemViewType(I)I

    move-result p1

    const/16 v0, 0x555

    if-eq p1, v0, :cond_3

    const/16 v0, 0x111

    if-eq p1, v0, :cond_3

    const/16 v0, 0x333

    if-eq p1, v0, :cond_3

    const/16 v0, 0x222

    if-ne p1, v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    return v1
.end method


# virtual methods
.method public inRangeOfView(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    new-array v0, v0, [I

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v2, v0, v1

    const/4 v3, 0x1

    aget v0, v0, v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v4

    int-to-float v5, v2

    cmpg-float v4, v4, v5

    if-ltz v4, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v4

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v5

    add-int/2addr v2, v5

    int-to-float v2, v2

    cmpl-float v2, v4, v2

    if-gtz v2, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v2

    int-to-float v4, v0

    cmpg-float v2, v2, v4

    if-ltz v2, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    add-int/2addr v0, p1

    int-to-float p1, v0

    cmpl-float p1, p2, p1

    if-lez p1, :cond_2

    goto :goto_1

    :cond_2
    return v3

    :cond_3
    :goto_1
    return v1
.end method

.method public onInterceptTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v0, :cond_1

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    new-instance p1, Landroidx/core/view/GestureDetectorCompat;

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-direct {v1, p0, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-direct {p1, v0, v1}, Landroidx/core/view/GestureDetectorCompat;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mGestureDetector:Landroidx/core/view/GestureDetectorCompat;

    goto :goto_1

    :cond_1
    if-eq v0, p1, :cond_2

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->baseQuickAdapter:LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;

    new-instance p1, Landroidx/core/view/GestureDetectorCompat;

    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;

    iget-object v2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-direct {v1, p0, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82$x7H612;-><init>(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-direct {p1, v0, v1}, Landroidx/core/view/GestureDetectorCompat;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mGestureDetector:Landroidx/core/view/GestureDetectorCompat;

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mGestureDetector:Landroidx/core/view/GestureDetectorCompat;

    invoke-virtual {p1, p2}, Landroidx/core/view/GestureDetectorCompat;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_5

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_5

    iget-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsShowPress:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mPressedView:Landroid/view/View;

    if-eqz p1, :cond_4

    iget-object p2, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;

    move-result-object p1

    check-cast p1, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getItemViewType()I

    move-result p1

    invoke-direct {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->iuL5H7(I)Z

    move-result p1

    if-nez p1, :cond_4

    :cond_3
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mPressedView:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setPressed(Z)V

    :cond_4
    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsShowPress:Z

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mIsPrepressed:Z

    :cond_5
    return v0
.end method

.method public abstract onItemChildClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
.end method

.method public abstract onItemChildLongClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
.end method

.method public abstract onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
.end method

.method public abstract onItemLongClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
.end method

.method public onRequestDisallowInterceptTouchEvent(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/tesxu8/gJgf82;->mGestureDetector:Landroidx/core/view/GestureDetectorCompat;

    invoke-virtual {p1, p2}, Landroidx/core/view/GestureDetectorCompat;->onTouchEvent(Landroid/view/MotionEvent;)Z

    return-void
.end method
