.class public LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;
    }
.end annotation


# static fields
.field private static final BASE_SETTLE_DURATION:I = 0x100

.field public static final DIRECTION_ALL:I = 0x3

.field public static final DIRECTION_HORIZONTAL:I = 0x1

.field public static final DIRECTION_VERTICAL:I = 0x2

.field public static final EDGE_ALL:I = 0xf

.field public static final EDGE_BOTTOM:I = 0x8

.field public static final EDGE_LEFT:I = 0x1

.field public static final EDGE_RIGHT:I = 0x2

.field public static final EDGE_SIZE:I = 0x14

.field public static final EDGE_TOP:I = 0x4

.field public static final INVALID_POINTER:I = -0x1

.field private static final MAX_SETTLE_DURATION:I = 0x258

.field public static final STATE_DRAGGING:I = 0x1

.field public static final STATE_IDLE:I = 0x0

.field public static final STATE_SETTLING:I = 0x2

.field private static final TAG:Ljava/lang/String;

.field private static final sInterpolator:Landroid/view/animation/Interpolator;


# instance fields
.field private isFull:Z

.field private mActivePointerId:I

.field private final mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

.field private mCapturedView:Landroid/view/View;

.field private mDragState:I

.field private mEdgeDragsInProgress:[I

.field private mEdgeDragsLocked:[I

.field private mEdgeSize:I

.field private mInitialEdgeTouched:[I

.field private mInitialMotionX:[F

.field private mInitialMotionY:[F

.field private mLastMotionX:[F

.field private mLastMotionY:[F

.field private mMaxVelocity:F

.field private mMinVelocity:F

.field private final mParentView:Landroid/view/ViewGroup;

.field private mPointersDown:I

.field private mReleaseInProgress:Z

.field private mScroller:Landroidx/core/widget/ScrollerCompat;

.field private final mSetIdleRunnable:Ljava/lang/Runnable;

.field private mTouchSlop:I

.field private mTrackingEdges:I

.field private mVelocityTracker:Landroid/view/VelocityTracker;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "npn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$1;

    invoke-direct {v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$1;-><init>()V

    sput-object v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->sInterpolator:Landroid/view/animation/Interpolator;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    new-instance v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;-><init>(LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mSetIdleRunnable:Ljava/lang/Runnable;

    if-eqz p2, :cond_2

    if-eqz p3, :cond_1

    iput-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x41a00000    # 20.0f

    mul-float/2addr p3, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p3, v0

    float-to-int p3, p3

    iput p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p3

    iput p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    move-result p3

    int-to-float p3, p3

    iput p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    move-result p2

    int-to-float p2, p2

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    sget-object p2, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->sInterpolator:Landroid/view/animation/Interpolator;

    invoke-static {p1, p2}, Landroidx/core/widget/ScrollerCompat;->create(Landroid/content/Context;Landroid/view/animation/Interpolator;)Landroidx/core/widget/ScrollerCompat;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "npD"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "np7"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    new-instance v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;-><init>(LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mSetIdleRunnable:Ljava/lang/Runnable;

    iput-boolean p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isFull:Z

    if-eqz p2, :cond_2

    if-eqz p3, :cond_1

    iput-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    iput-object p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 p4, 0x41a00000    # 20.0f

    mul-float/2addr p3, p4

    const/high16 p4, 0x3f000000    # 0.5f

    add-float/2addr p3, p4

    float-to-int p3, p3

    iput p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p3

    iput p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    move-result p3

    int-to-float p3, p3

    iput p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    move-result p2

    int-to-float p2, p2

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    sget-object p2, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->sInterpolator:Landroid/view/animation/Interpolator;

    invoke-static {p1, p2}, Landroidx/core/widget/ScrollerCompat;->create(Landroid/content/Context;Landroid/view/animation/Interpolator;)Landroidx/core/widget/ScrollerCompat;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "np8"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "npe"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private checkNewEdgeDrag(FFII)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    aget v0, v0, p3

    and-int/2addr v0, p4

    const/4 v1, 0x0

    if-ne v0, p4, :cond_3

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTrackingEdges:I

    and-int/2addr v0, p4

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsLocked:[I

    aget v0, v0, p3

    and-int/2addr v0, p4

    if-eq v0, p4, :cond_3

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    aget v0, v0, p3

    and-int/2addr v0, p4

    if-eq v0, p4, :cond_3

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float v2, v0

    cmpg-float v2, p1, v2

    if-gtz v2, :cond_1

    int-to-float v0, v0

    cmpg-float v0, p2, v0

    if-gtz v0, :cond_1

    goto :goto_1

    :cond_1
    const/high16 v0, 0x3f000000    # 0.5f

    mul-float/2addr p2, v0

    cmpg-float p2, p1, p2

    if-gez p2, :cond_2

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {p2, p4}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onEdgeLock(I)Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsLocked:[I

    aget p2, p1, p3

    or-int/2addr p2, p4

    aput p2, p1, p3

    return v1

    :cond_2
    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    aget p2, p2, p3

    and-int/2addr p2, p4

    if-nez p2, :cond_3

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_3

    const/4 v1, 0x1

    :cond_3
    :goto_1
    return v1
.end method

.method private checkTouchSlop(Landroid/view/View;FF)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return v0

    :cond_1
    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->getViewHorizontalDragRange(Landroid/view/View;)I

    move-result v1

    const/4 v2, 0x1

    if-lez v1, :cond_2

    move v1, v2

    goto :goto_1

    :cond_2
    move v1, v0

    :goto_1
    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v3, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->getViewVerticalDragRange(Landroid/view/View;)I

    move-result p1

    if-lez p1, :cond_3

    move p1, v2

    goto :goto_2

    :cond_3
    move p1, v0

    :goto_2
    if-eqz v1, :cond_5

    if-eqz p1, :cond_5

    mul-float/2addr p2, p2

    mul-float/2addr p3, p3

    add-float/2addr p2, p3

    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    mul-int/2addr p1, p1

    int-to-float p1, p1

    cmpl-float p1, p2, p1

    if-lez p1, :cond_4

    move v0, v2

    :cond_4
    return v0

    :cond_5
    if-eqz v1, :cond_7

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_6

    move v0, v2

    :cond_6
    return v0

    :cond_7
    if-eqz p1, :cond_8

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_8

    move v0, v2

    :cond_8
    return v0
.end method

.method private clampMag(FFF)F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpg-float p2, v0, p2

    const/4 v1, 0x0

    if-gez p2, :cond_1

    return v1

    :cond_1
    cmpl-float p2, v0, p3

    if-lez p2, :cond_3

    cmpl-float p1, p1, v1

    if-lez p1, :cond_2

    goto :goto_1

    :cond_2
    neg-float p3, p3

    :goto_1
    return p3

    :cond_3
    return p1
.end method

.method private clampMag(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result v0

    if-ge v0, p2, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    if-le v0, p3, :cond_3

    if-lez p1, :cond_2

    goto :goto_1

    :cond_2
    neg-int p3, p3

    :goto_1
    return p3

    :cond_3
    return p1
.end method

.method private clearMotionHistory()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsLocked:[I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iput v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mPointersDown:I

    return-void
.end method

.method private clearMotionHistory(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v1, 0x0

    aput v1, v0, p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    aput v1, v0, p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    aput v1, v0, p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    aput v1, v0, p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    const/4 v1, 0x0

    aput v1, v0, p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    aput v1, v0, p1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsLocked:[I

    aput v1, v0, p1

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mPointersDown:I

    const/4 v1, 0x1

    shl-int p1, v1, p1

    not-int p1, p1

    and-int/2addr p1, v0

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mPointersDown:I

    return-void
.end method

.method private computeAxisDuration(III)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getWidth()I

    move-result v0

    div-int/lit8 v1, v0, 0x2

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result v2

    int-to-float v2, v2

    int-to-float v0, v0

    div-float/2addr v2, v0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    int-to-float v1, v1

    invoke-direct {p0, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->distanceInfluenceForSnapDuration(F)F

    move-result v2

    mul-float/2addr v2, v1

    add-float/2addr v1, v2

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    if-lez p2, :cond_2

    int-to-float p1, p2

    div-float/2addr v1, p1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    const/high16 p2, 0x447a0000    # 1000.0f

    mul-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    mul-int/lit8 p1, p1, 0x4

    goto :goto_1

    :cond_2
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    int-to-float p1, p1

    int-to-float p2, p3

    div-float/2addr p1, p2

    add-float/2addr p1, v0

    const/high16 p2, 0x43800000    # 256.0f

    mul-float/2addr p1, p2

    float-to-int p1, p1

    :goto_1
    const/16 p2, 0x258

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    return p1
.end method

.method private computeSettleDuration(Landroid/view/View;IIII)I
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    float-to-int v0, v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    float-to-int v1, v1

    invoke-direct {p0, p4, v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clampMag(III)I

    move-result p4

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    float-to-int v0, v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    float-to-int v1, v1

    invoke-direct {p0, p5, v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clampMag(III)I

    move-result p5

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result v0

    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    move-result v1

    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    move-result v2

    invoke-static {p5}, Ljava/lang/Math;->abs(I)I

    move-result v3

    add-int v4, v2, v3

    add-int v5, v0, v1

    if-eqz p4, :cond_1

    int-to-float v0, v2

    int-to-float v2, v4

    goto :goto_1

    :cond_1
    int-to-float v0, v0

    int-to-float v2, v5

    :goto_1
    div-float/2addr v0, v2

    if-eqz p5, :cond_2

    int-to-float v1, v3

    int-to-float v2, v4

    goto :goto_2

    :cond_2
    int-to-float v1, v1

    int-to-float v2, v5

    :goto_2
    div-float/2addr v1, v2

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v2, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->getViewHorizontalDragRange(Landroid/view/View;)I

    move-result v2

    invoke-direct {p0, p2, p4, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->computeAxisDuration(III)I

    move-result p2

    iget-object p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {p4, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->getViewVerticalDragRange(Landroid/view/View;)I

    move-result p1

    invoke-direct {p0, p3, p5, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->computeAxisDuration(III)I

    move-result p1

    int-to-float p2, p2

    mul-float/2addr p2, v0

    int-to-float p1, p1

    mul-float/2addr p1, v1

    add-float/2addr p2, p1

    float-to-int p1, p2

    return p1
.end method

.method public static create(Landroid/view/ViewGroup;FLvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->create(Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p0

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float p2, p2

    const/high16 v0, 0x3f800000    # 1.0f

    div-float/2addr v0, p1

    mul-float/2addr p2, v0

    float-to-int p1, p2

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    return-object p0
.end method

.method public static create(Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;)V

    return-object v0
.end method

.method public static create(Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;Z)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;Z)V

    return-object v0
.end method

.method private dispatchViewReleased(FF)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mReleaseInProgress:Z

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v1, v2, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewReleased(Landroid/view/View;FF)V

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mReleaseInProgress:Z

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne p2, v0, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    :cond_1
    return-void
.end method

.method private distanceInfluenceForSnapDuration(F)F
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x3f000000    # 0.5f

    sub-float/2addr p1, v0

    float-to-double v0, p1

    const-wide v2, 0x3fde28c7460698c7L    # 0.4712389167638204

    mul-double/2addr v0, v2

    double-to-float p1, v0

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float p1, v0

    return p1
.end method

.method private dragTo(IIII)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    if-eqz p3, :cond_1

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v2, v3, p1, p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->clampViewPositionHorizontal(Landroid/view/View;II)I

    move-result p1

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    sub-int v3, p1, v0

    invoke-virtual {v2, v3}, Landroid/view/View;->offsetLeftAndRight(I)V

    :cond_1
    move v6, p1

    if-eqz p4, :cond_2

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {p1, v2, p2, p4}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->clampViewPositionVertical(Landroid/view/View;II)I

    move-result p2

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    sub-int v2, p2, v1

    invoke-virtual {p1, v2}, Landroid/view/View;->offsetTopAndBottom(I)V

    :cond_2
    move v7, p2

    if-nez p3, :cond_3

    if-eqz p4, :cond_4

    :cond_3
    sub-int v8, v6, v0

    sub-int v9, v7, v1

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual/range {v4 .. v9}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewPositionChanged(Landroid/view/View;IIII)V

    :cond_4
    return-void
.end method

.method private ensureMotionHistorySizeForId(I)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    if-eqz v0, :cond_1

    array-length v1, v0

    if-gt v1, p1, :cond_3

    :cond_1
    add-int/lit8 p1, p1, 0x1

    new-array v1, p1, [F

    new-array v2, p1, [F

    new-array v3, p1, [F

    new-array v4, p1, [F

    new-array v5, p1, [I

    new-array v6, p1, [I

    new-array p1, p1, [I

    if-eqz v0, :cond_2

    array-length v7, v0

    const/4 v8, 0x0

    invoke-static {v0, v8, v1, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    array-length v7, v0

    invoke-static {v0, v8, v2, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    array-length v7, v0

    invoke-static {v0, v8, v3, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    array-length v7, v0

    invoke-static {v0, v8, v4, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    array-length v7, v0

    invoke-static {v0, v8, v5, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    array-length v7, v0

    invoke-static {v0, v8, v6, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsLocked:[I

    array-length v7, v0

    invoke-static {v0, v8, p1, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_2
    iput-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    iput-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    iput-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    iput-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    iput-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    iput-object v6, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsLocked:[I

    :cond_3
    return-void
.end method

.method private forceSettleCapturedViewAt(IIII)Z
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v2

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v3

    sub-int/2addr p1, v2

    sub-int/2addr p2, v3

    if-nez p1, :cond_1

    if-nez p2, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {p1}, Landroidx/core/widget/ScrollerCompat;->abortAnimation()V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    return p1

    :cond_1
    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    move-object v4, p0

    move v6, p1

    move v7, p2

    move v8, p3

    move v9, p4

    invoke-direct/range {v4 .. v9}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->computeSettleDuration(Landroid/view/View;IIII)I

    move-result v6

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    move v4, p1

    move v5, p2

    invoke-virtual/range {v1 .. v6}, Landroidx/core/widget/ScrollerCompat;->startScroll(IIIII)V

    const/4 p1, 0x2

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    const/4 p1, 0x1

    return p1
.end method

.method private releaseViewForPointerUp()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    const/16 v1, 0x3e8

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    invoke-virtual {v0, v1, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {v0, v1}, Landroidx/core/view/VelocityTrackerCompat;->getXVelocity(Landroid/view/VelocityTracker;I)F

    move-result v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    invoke-direct {p0, v0, v1, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clampMag(FFF)F

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {v1, v2}, Landroidx/core/view/VelocityTrackerCompat;->getYVelocity(Landroid/view/VelocityTracker;I)F

    move-result v1

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    iget v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    invoke-direct {p0, v1, v2, v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clampMag(FFF)F

    move-result v1

    invoke-direct {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->dispatchViewReleased(FF)V

    return-void
.end method

.method private reportNewEdgeDrags(FFI)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-direct {p0, p1, p2, p3, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkNewEdgeDrag(FFII)Z

    move-result v0

    const/4 v1, 0x4

    invoke-direct {p0, p2, p1, p3, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkNewEdgeDrag(FFII)Z

    move-result v1

    if-eqz v1, :cond_1

    or-int/lit8 v0, v0, 0x4

    :cond_1
    const/4 v1, 0x2

    invoke-direct {p0, p1, p2, p3, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkNewEdgeDrag(FFII)Z

    move-result v1

    if-eqz v1, :cond_2

    or-int/lit8 v0, v0, 0x2

    :cond_2
    const/16 v1, 0x8

    invoke-direct {p0, p2, p1, p3, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkNewEdgeDrag(FFII)Z

    move-result p1

    if-eqz p1, :cond_3

    or-int/lit8 v0, v0, 0x8

    :cond_3
    if-eqz v0, :cond_4

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeDragsInProgress:[I

    aget p2, p1, p3

    or-int/2addr p2, v0

    aput p2, p1, p3

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {p1, v0, p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onEdgeDragStarted(II)V

    :cond_4
    return-void
.end method

.method private saveInitialMotion(FFI)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->ensureMotionHistorySizeForId(I)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    aput p1, v1, p3

    aput p1, v0, p3

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    aput p2, v1, p3

    aput p2, v0, p3

    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isFull:Z

    if-eqz v0, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tVUys7()I

    move-result p2

    aput p2, p1, p3

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    float-to-int p1, p1

    float-to-int p2, p2

    invoke-direct {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tVUys7(II)I

    move-result p1

    aput p1, v0, p3

    :goto_1
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mPointersDown:I

    const/4 p2, 0x1

    shl-int/2addr p2, p3

    or-int/2addr p1, p2

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mPointersDown:I

    return-void
.end method

.method private saveLastMotion(Landroid/view/MotionEvent;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getPointerCount(Landroid/view/MotionEvent;)I

    move-result v0

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_1

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v2

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v3

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result v4

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    aput v3, v5, v2

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    aput v4, v3, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method private tVUys7(II)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLeft()I

    move-result v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    add-int/2addr v0, v1

    if-ge p1, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getTop()I

    move-result v1

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    add-int/2addr v1, v2

    if-ge p2, v1, :cond_2

    const/4 v0, 0x4

    :cond_2
    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getRight()I

    move-result v1

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    sub-int/2addr v1, v2

    if-le p1, v1, :cond_3

    const/4 v0, 0x2

    :cond_3
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getBottom()I

    move-result p1

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    sub-int/2addr p1, v1

    if-le p2, p1, :cond_4

    const/16 v0, 0x8

    :cond_4
    return v0
.end method


# virtual methods
.method public abort()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->cancel()V

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v0}, Landroidx/core/widget/ScrollerCompat;->getCurrX()I

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v1}, Landroidx/core/widget/ScrollerCompat;->getCurrY()I

    move-result v1

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v2}, Landroidx/core/widget/ScrollerCompat;->abortAnimation()V

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v2}, Landroidx/core/widget/ScrollerCompat;->getCurrX()I

    move-result v5

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v2}, Landroidx/core/widget/ScrollerCompat;->getCurrY()I

    move-result v6

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    sub-int v7, v5, v0

    sub-int v8, v6, v1

    invoke-virtual/range {v3 .. v8}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewPositionChanged(Landroid/view/View;IIII)V

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    return-void
.end method

.method protected canScroll(Landroid/view/View;ZIIII)Z
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object v0, p1

    instance-of v1, v0, Landroid/view/ViewGroup;

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    move-result v4

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v5

    sub-int/2addr v5, v2

    :goto_1
    if-ltz v5, :cond_2

    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v7

    add-int v6, p5, v3

    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    move-result v8

    if-lt v6, v8, :cond_1

    invoke-virtual {v7}, Landroid/view/View;->getRight()I

    move-result v8

    if-ge v6, v8, :cond_1

    add-int v8, p6, v4

    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    move-result v9

    if-lt v8, v9, :cond_1

    invoke-virtual {v7}, Landroid/view/View;->getBottom()I

    move-result v9

    if-ge v8, v9, :cond_1

    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    move-result v9

    sub-int v11, v6, v9

    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    move-result v6

    sub-int v12, v8, v6

    const/4 v8, 0x1

    move-object v6, p0

    move/from16 v9, p3

    move/from16 v10, p4

    invoke-virtual/range {v6 .. v12}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->canScroll(Landroid/view/View;ZIIII)Z

    move-result v6

    if-eqz v6, :cond_1

    return v2

    :cond_1
    add-int/lit8 v5, v5, -0x1

    goto :goto_1

    :cond_2
    if-eqz p2, :cond_3

    move/from16 v1, p3

    neg-int v1, v1

    invoke-static {p1, v1}, Landroidx/core/view/ViewCompat;->canScrollHorizontally(Landroid/view/View;I)Z

    move-result v1

    if-nez v1, :cond_4

    move/from16 v1, p4

    neg-int v1, v1

    invoke-static {p1, v1}, Landroidx/core/view/ViewCompat;->canScrollVertically(Landroid/view/View;I)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :cond_4
    :goto_2
    return v2
.end method

.method public cancel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clearMotionHistory()V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    :cond_1
    return-void
.end method

.method public captureChildView(Landroid/view/View;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    if-ne v0, v1, :cond_1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewCaptured(Landroid/view/View;I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "npm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, "npI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public checkTouchSlop(I)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, v0, :cond_2

    invoke-virtual {p0, p1, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkTouchSlop(II)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    return v1
.end method

.method public checkTouchSlop(II)Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isPointerDown(I)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    and-int/lit8 v0, p1, 0x1

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    move v0, v2

    goto :goto_1

    :cond_2
    move v0, v1

    :goto_1
    const/4 v3, 0x2

    and-int/2addr p1, v3

    if-ne p1, v3, :cond_3

    move p1, v2

    goto :goto_2

    :cond_3
    move p1, v1

    :goto_2
    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    aget v3, v3, p2

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    aget v4, v4, p2

    sub-float/2addr v3, v4

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    aget v4, v4, p2

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    aget p2, v5, p2

    sub-float/2addr v4, p2

    if-eqz v0, :cond_5

    if-eqz p1, :cond_5

    mul-float/2addr v3, v3

    mul-float/2addr v4, v4

    add-float/2addr v3, v4

    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    mul-int/2addr p1, p1

    int-to-float p1, p1

    cmpl-float p1, v3, p1

    if-lez p1, :cond_4

    move v1, v2

    :cond_4
    return v1

    :cond_5
    if-eqz v0, :cond_7

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_6

    move v1, v2

    :cond_6
    return v1

    :cond_7
    if-eqz p1, :cond_8

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_8

    move v1, v2

    :cond_8
    return v1
.end method

.method public continueSettling(Z)Z
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-ne v0, v2, :cond_7

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v0}, Landroidx/core/widget/ScrollerCompat;->computeScrollOffset()Z

    move-result v0

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v3}, Landroidx/core/widget/ScrollerCompat;->getCurrX()I

    move-result v3

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v4}, Landroidx/core/widget/ScrollerCompat;->getCurrY()I

    move-result v10

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    move-result v4

    sub-int v8, v3, v4

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    move-result v4

    sub-int v9, v10, v4

    if-eqz v8, :cond_1

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v4, v8}, Landroid/view/View;->offsetLeftAndRight(I)V

    :cond_1
    if-eqz v9, :cond_2

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v4, v9}, Landroid/view/View;->offsetTopAndBottom(I)V

    :cond_2
    if-nez v8, :cond_3

    if-eqz v9, :cond_4

    :cond_3
    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    move v6, v3

    move v7, v10

    invoke-virtual/range {v4 .. v9}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewPositionChanged(Landroid/view/View;IIII)V

    :cond_4
    if-eqz v0, :cond_5

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v4}, Landroidx/core/widget/ScrollerCompat;->getFinalX()I

    move-result v4

    if-ne v3, v4, :cond_5

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v3}, Landroidx/core/widget/ScrollerCompat;->getFinalY()I

    move-result v3

    if-ne v10, v3, :cond_5

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v0}, Landroidx/core/widget/ScrollerCompat;->abortAnimation()V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    invoke-virtual {v0}, Landroidx/core/widget/ScrollerCompat;->isFinished()Z

    move-result v0

    :cond_5
    if-nez v0, :cond_7

    if-eqz p1, :cond_6

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mSetIdleRunnable:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    :cond_6
    invoke-virtual {p0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    :cond_7
    :goto_1
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne p1, v2, :cond_8

    const/4 v1, 0x1

    :cond_8
    return v1
.end method

.method public findTopChildUnder(II)Landroid/view/View;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_2

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mParentView:Landroid/view/ViewGroup;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v2, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->getOrderedChildIndex(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v2

    if-lt p1, v2, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    move-result v2

    if-ge p1, v2, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v2

    if-lt p2, v2, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v2

    if-ge p2, v2, :cond_1

    return-object v1

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public flingCapturedView(IIII)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mReleaseInProgress:Z

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mScroller:Landroidx/core/widget/ScrollerCompat;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v2

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v3

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    iget v4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {v0, v4}, Landroidx/core/view/VelocityTrackerCompat;->getXVelocity(Landroid/view/VelocityTracker;I)F

    move-result v0

    float-to-int v4, v0

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    iget v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {v0, v5}, Landroidx/core/view/VelocityTrackerCompat;->getYVelocity(Landroid/view/VelocityTracker;I)F

    move-result v0

    float-to-int v5, v0

    move v6, p1

    move v7, p3

    move v8, p2

    move v9, p4

    invoke-virtual/range {v1 .. v9}, Landroidx/core/widget/ScrollerCompat;->fling(IIIIIIII)V

    const/4 p1, 0x2

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "np0"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public getActivePointerId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    return v0
.end method

.method public getCapturedView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    return-object v0
.end method

.method public getEdgeSize()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    return v0
.end method

.method public getMinVelocity()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    return v0
.end method

.method public getTouchSlop()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    return v0
.end method

.method public getViewDragState()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    return v0
.end method

.method public isCapturedViewUnder(II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {p0, v0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isViewUnder(Landroid/view/View;II)Z

    move-result p1

    return p1
.end method

.method public isEdgeTouched(I)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, v0, :cond_2

    invoke-virtual {p0, p1, v2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isEdgeTouched(II)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    return v1
.end method

.method public isEdgeTouched(II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isPointerDown(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    aget p2, v0, p2

    and-int/2addr p1, p2

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public isPointerDown(I)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mPointersDown:I

    const/4 v1, 0x1

    shl-int p1, v1, p1

    and-int/2addr p1, v0

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    return v1
.end method

.method public isViewUnder(Landroid/view/View;II)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return v0

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v1

    if-lt p2, v1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v1

    if-ge p2, v1, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p2

    if-lt p3, p2, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result p1

    if-ge p3, p1, :cond_2

    const/4 v0, 0x1

    :cond_2
    return v0
.end method

.method public processTouchEvent(Landroid/view/MotionEvent;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getActionMasked(Landroid/view/MotionEvent;)I

    move-result v0

    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getActionIndex(Landroid/view/MotionEvent;)I

    move-result v1

    if-nez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->cancel()V

    :cond_1
    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    if-nez v2, :cond_2

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v2

    iput-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    :cond_2
    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    invoke-virtual {v2, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    const/4 v2, 0x0

    if-eqz v0, :cond_13

    const/4 v3, 0x1

    if-eq v0, v3, :cond_11

    const/4 v4, 0x2

    if-eq v0, v4, :cond_c

    const/4 v4, 0x3

    if-eq v0, v4, :cond_a

    const/4 v4, 0x5

    if-eq v0, v4, :cond_8

    const/4 v4, 0x6

    if-eq v0, v4, :cond_3

    goto/16 :goto_6

    :cond_3
    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne v1, v3, :cond_7

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    if-ne v0, v1, :cond_7

    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getPointerCount(Landroid/view/MotionEvent;)I

    move-result v1

    :goto_1
    const/4 v3, -0x1

    if-ge v2, v1, :cond_6

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v4

    iget v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    if-ne v4, v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v5

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result v6

    float-to-int v5, v5

    float-to-int v6, v6

    invoke-virtual {p0, v5, v6}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object v5

    iget-object v6, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    if-ne v5, v6, :cond_5

    invoke-virtual {p0, v6, v4}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    move-result v4

    if-eqz v4, :cond_5

    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    goto :goto_3

    :cond_5
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_6
    move p1, v3

    :goto_3
    if-ne p1, v3, :cond_7

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->releaseViewForPointerUp()V

    :cond_7
    invoke-direct {p0, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clearMotionHistory(I)V

    goto/16 :goto_6

    :cond_8
    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v0

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v2

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result p1

    invoke-direct {p0, v2, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveInitialMotion(FFI)V

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-nez v1, :cond_9

    float-to-int v1, v2

    float-to-int p1, p1

    invoke-virtual {p0, v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    aget p1, p1, v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTrackingEdges:I

    and-int v2, p1, v1

    if-eqz v2, :cond_14

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    and-int/2addr p1, v1

    invoke-virtual {v2, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onEdgeTouched(II)V

    goto/16 :goto_6

    :cond_9
    float-to-int v1, v2

    float-to-int p1, p1

    invoke-virtual {p0, v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->isCapturedViewUnder(II)Z

    move-result p1

    if-eqz p1, :cond_14

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    goto/16 :goto_6

    :cond_a
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne p1, v3, :cond_b

    const/4 p1, 0x0

    invoke-direct {p0, p1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->dispatchViewReleased(FF)V

    :cond_b
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->cancel()V

    goto/16 :goto_6

    :cond_c
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne v0, v3, :cond_d

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->findPointerIndex(Landroid/view/MotionEvent;I)I

    move-result v0

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v1

    invoke-static {p1, v0}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result v0

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionX:[F

    iget v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    aget v2, v2, v3

    sub-float/2addr v1, v2

    float-to-int v1, v1

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mLastMotionY:[F

    aget v2, v2, v3

    sub-float/2addr v0, v2

    float-to-int v0, v0

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    move-result v2

    add-int/2addr v2, v1

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    move-result v3

    add-int/2addr v3, v0

    invoke-direct {p0, v2, v3, v1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->dragTo(IIII)V

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveLastMotion(Landroid/view/MotionEvent;)V

    goto/16 :goto_6

    :cond_d
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getPointerCount(Landroid/view/MotionEvent;)I

    move-result v0

    :goto_4
    if-ge v2, v0, :cond_10

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v1

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v4

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result v5

    iget-object v6, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    aget v6, v6, v1

    sub-float v6, v4, v6

    iget-object v7, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    aget v7, v7, v1

    sub-float v7, v5, v7

    invoke-direct {p0, v6, v7, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->reportNewEdgeDrags(FFI)V

    iget v8, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne v8, v3, :cond_e

    goto :goto_5

    :cond_e
    float-to-int v4, v4

    float-to-int v5, v5

    invoke-virtual {p0, v4, v5}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object v4

    invoke-direct {p0, v4, v6, v7}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkTouchSlop(Landroid/view/View;FF)Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-virtual {p0, v4, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    move-result v1

    if-eqz v1, :cond_f

    goto :goto_5

    :cond_f
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_10
    :goto_5
    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveLastMotion(Landroid/view/MotionEvent;)V

    goto :goto_6

    :cond_11
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne p1, v3, :cond_12

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->releaseViewForPointerUp()V

    :cond_12
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->cancel()V

    goto :goto_6

    :cond_13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result p1

    float-to-int v2, v0

    float-to-int v3, v1

    invoke-virtual {p0, v2, v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object v2

    invoke-direct {p0, v0, v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveInitialMotion(FFI)V

    invoke-virtual {p0, v2, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    aget v0, v0, p1

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTrackingEdges:I

    and-int v2, v0, v1

    if-eqz v2, :cond_14

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    and-int/2addr v0, v1

    invoke-virtual {v2, v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onEdgeTouched(II)V

    :cond_14
    :goto_6
    return-void
.end method

.method setDragState(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-eq v0, p1, :cond_1

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onViewDragStateChanged(I)V

    if-nez p1, :cond_1

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    :cond_1
    return-void
.end method

.method public setEdgeSize(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mEdgeSize:I

    return-void
.end method

.method public setEdgeTrackingEnabled(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTrackingEdges:I

    return-void
.end method

.method public setMaxVelocity(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMaxVelocity:F

    return-void
.end method

.method public setMinVelocity(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mMinVelocity:F

    return-void
.end method

.method public setSensitivity(Landroid/content/Context;F)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    const/4 v1, 0x0

    invoke-static {v1, p2}, Ljava/lang/Math;->max(FF)F

    move-result p2

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    int-to-float p1, p1

    div-float/2addr v0, p2

    mul-float/2addr p1, v0

    float-to-int p1, p1

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTouchSlop:I

    return-void
.end method

.method public settleCapturedViewAt(II)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mReleaseInProgress:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {v0, v1}, Landroidx/core/view/VelocityTrackerCompat;->getXVelocity(Landroid/view/VelocityTracker;I)F

    move-result v0

    float-to-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-static {v1, v2}, Landroidx/core/view/VelocityTrackerCompat;->getYVelocity(Landroid/view/VelocityTracker;I)F

    move-result v1

    float-to-int v1, v1

    invoke-direct {p0, p1, p2, v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->forceSettleCapturedViewAt(IIII)Z

    move-result p1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "npL"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public shouldInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getActionMasked(Landroid/view/MotionEvent;)I

    move-result v0

    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getActionIndex(Landroid/view/MotionEvent;)I

    move-result v1

    if-nez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->cancel()V

    :cond_1
    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    if-nez v2, :cond_2

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v2

    iput-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    :cond_2
    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mVelocityTracker:Landroid/view/VelocityTracker;

    invoke-virtual {v2, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v0, :cond_b

    if-eq v0, v4, :cond_a

    if-eq v0, v3, :cond_6

    const/4 v5, 0x3

    if-eq v0, v5, :cond_a

    const/4 v5, 0x5

    if-eq v0, v5, :cond_4

    const/4 v3, 0x6

    if-eq v0, v3, :cond_3

    goto/16 :goto_3

    :cond_3
    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result p1

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->clearMotionHistory(I)V

    goto/16 :goto_3

    :cond_4
    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v0

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v5

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result p1

    invoke-direct {p0, v5, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveInitialMotion(FFI)V

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-nez v1, :cond_5

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    aget p1, p1, v0

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTrackingEdges:I

    and-int v3, p1, v1

    if-eqz v3, :cond_d

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    and-int/2addr p1, v1

    invoke-virtual {v3, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onEdgeTouched(II)V

    goto/16 :goto_3

    :cond_5
    if-ne v1, v3, :cond_d

    float-to-int v1, v5

    float-to-int p1, p1

    invoke-virtual {p0, v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    if-ne p1, v1, :cond_d

    invoke-virtual {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    goto/16 :goto_3

    :cond_6
    invoke-static {p1}, Landroidx/core/view/MotionEventCompat;->getPointerCount(Landroid/view/MotionEvent;)I

    move-result v0

    move v1, v2

    :goto_1
    if-ge v1, v0, :cond_9

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result v3

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getX(Landroid/view/MotionEvent;I)F

    move-result v5

    invoke-static {p1, v1}, Landroidx/core/view/MotionEventCompat;->getY(Landroid/view/MotionEvent;I)F

    move-result v6

    iget-object v7, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionX:[F

    aget v7, v7, v3

    sub-float v7, v5, v7

    iget-object v8, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialMotionY:[F

    aget v8, v8, v3

    sub-float v8, v6, v8

    invoke-direct {p0, v7, v8, v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->reportNewEdgeDrags(FFI)V

    iget v9, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne v9, v4, :cond_7

    goto :goto_2

    :cond_7
    float-to-int v5, v5

    float-to-int v6, v6

    invoke-virtual {p0, v5, v6}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object v5

    if-eqz v5, :cond_8

    invoke-direct {p0, v5, v7, v8}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->checkTouchSlop(Landroid/view/View;FF)Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-virtual {p0, v5, v3}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    move-result v3

    if-eqz v3, :cond_8

    goto :goto_2

    :cond_8
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_9
    :goto_2
    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveLastMotion(Landroid/view/MotionEvent;)V

    goto :goto_3

    :cond_a
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->cancel()V

    goto :goto_3

    :cond_b
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-static {p1, v2}, Landroidx/core/view/MotionEventCompat;->getPointerId(Landroid/view/MotionEvent;I)I

    move-result p1

    invoke-direct {p0, v0, v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->saveInitialMotion(FFI)V

    float-to-int v0, v0

    float-to-int v1, v1

    invoke-virtual {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->findTopChildUnder(II)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    if-ne v0, v1, :cond_c

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne v1, v3, :cond_c

    invoke-virtual {p0, v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->tryCaptureViewForDrag(Landroid/view/View;I)Z

    :cond_c
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mInitialEdgeTouched:[I

    aget v0, v0, p1

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mTrackingEdges:I

    and-int v3, v0, v1

    if-eqz v3, :cond_d

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    and-int/2addr v0, v1

    invoke-virtual {v3, v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->onEdgeTouched(II)V

    :cond_d
    :goto_3
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mDragState:I

    if-ne p1, v4, :cond_e

    move v2, v4

    :cond_e
    return v2
.end method

.method public smoothSlideViewTo(Landroid/view/View;II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    const/4 p1, -0x1

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    const/4 p1, 0x0

    invoke-direct {p0, p2, p3, p1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->forceSettleCapturedViewAt(IIII)Z

    move-result p1

    return p1
.end method

.method public tVUys7()I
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

.method tryCaptureViewForDrag(Landroid/view/View;I)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCapturedView:Landroid/view/View;

    const/4 v1, 0x1

    if-ne p1, v0, :cond_1

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    if-ne v0, p2, :cond_1

    return v1

    :cond_1
    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mCallback:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;

    invoke-virtual {v0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;->tryCaptureView(Landroid/view/View;I)Z

    move-result v0

    if-eqz v0, :cond_2

    iput p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->mActivePointerId:I

    invoke-virtual {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->captureChildView(Landroid/view/View;I)V

    return v1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method
