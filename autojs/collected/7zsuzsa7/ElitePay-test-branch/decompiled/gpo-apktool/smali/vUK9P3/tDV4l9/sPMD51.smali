.class public abstract LvUK9P3/tDV4l9/sPMD51;
.super Landroid/widget/FrameLayout;


# instance fields
.field private mGestureDetector:Landroid/view/GestureDetector;

.field private mGestureListener:Landroid/view/GestureDetector$SimpleOnGestureListener;

.field private mScaleGestureDetector:Landroid/view/ScaleGestureDetector;

.field private mScaleGestureListener:Landroid/view/ScaleGestureDetector$OnScaleGestureListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    new-instance p1, LvUK9P3/tDV4l9/sPMD51$1;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/sPMD51$1;-><init>(LvUK9P3/tDV4l9/sPMD51;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51;->mGestureListener:Landroid/view/GestureDetector$SimpleOnGestureListener;

    new-instance p1, LvUK9P3/tDV4l9/sPMD51$2;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/sPMD51$2;-><init>(LvUK9P3/tDV4l9/sPMD51;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51;->mScaleGestureListener:Landroid/view/ScaleGestureDetector$OnScaleGestureListener;

    invoke-direct {p0}, LvUK9P3/tDV4l9/sPMD51;->initialize()V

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
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p1, LvUK9P3/tDV4l9/sPMD51$1;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/sPMD51$1;-><init>(LvUK9P3/tDV4l9/sPMD51;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51;->mGestureListener:Landroid/view/GestureDetector$SimpleOnGestureListener;

    new-instance p1, LvUK9P3/tDV4l9/sPMD51$2;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/sPMD51$2;-><init>(LvUK9P3/tDV4l9/sPMD51;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51;->mScaleGestureListener:Landroid/view/ScaleGestureDetector$OnScaleGestureListener;

    invoke-direct {p0}, LvUK9P3/tDV4l9/sPMD51;->initialize()V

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
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, LvUK9P3/tDV4l9/sPMD51$1;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/sPMD51$1;-><init>(LvUK9P3/tDV4l9/sPMD51;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51;->mGestureListener:Landroid/view/GestureDetector$SimpleOnGestureListener;

    new-instance p1, LvUK9P3/tDV4l9/sPMD51$2;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/sPMD51$2;-><init>(LvUK9P3/tDV4l9/sPMD51;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51;->mScaleGestureListener:Landroid/view/ScaleGestureDetector$OnScaleGestureListener;

    invoke-direct {p0}, LvUK9P3/tDV4l9/sPMD51;->initialize()V

    return-void
.end method

.method private initialize()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/view/ScaleGestureDetector;

    invoke-virtual {p0}, LvUK9P3/tDV4l9/sPMD51;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/tDV4l9/sPMD51;->mScaleGestureListener:Landroid/view/ScaleGestureDetector$OnScaleGestureListener;

    invoke-direct {v0, v1, v2}, Landroid/view/ScaleGestureDetector;-><init>(Landroid/content/Context;Landroid/view/ScaleGestureDetector$OnScaleGestureListener;)V

    iput-object v0, p0, LvUK9P3/tDV4l9/sPMD51;->mScaleGestureDetector:Landroid/view/ScaleGestureDetector;

    new-instance v0, Landroid/view/GestureDetector;

    invoke-virtual {p0}, LvUK9P3/tDV4l9/sPMD51;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/tDV4l9/sPMD51;->mGestureListener:Landroid/view/GestureDetector$SimpleOnGestureListener;

    invoke-direct {v0, v1, v2}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v0, p0, LvUK9P3/tDV4l9/sPMD51;->mGestureDetector:Landroid/view/GestureDetector;

    return-void
.end method


# virtual methods
.method protected abstract onDoubleTap(FF)V
.end method

.method protected abstract onLongTap(FF)V
.end method

.method protected abstract onPinch(FFF)V
.end method

.method protected abstract onTap(FF)V
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/sPMD51;->mGestureDetector:Landroid/view/GestureDetector;

    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    iget-object v0, p0, LvUK9P3/tDV4l9/sPMD51;->mScaleGestureDetector:Landroid/view/ScaleGestureDetector;

    invoke-virtual {v0, p1}, Landroid/view/ScaleGestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public performDoubleTap(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2}, LvUK9P3/tDV4l9/sPMD51;->onDoubleTap(FF)V

    return-void
.end method

.method public performLongTap(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2}, LvUK9P3/tDV4l9/sPMD51;->onLongTap(FF)V

    return-void
.end method

.method public performPinch(FF)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-float v0, p1, p1

    mul-float v1, p2, p2

    add-float/2addr v0, v1

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-virtual {p0, v0, p1, p2}, LvUK9P3/tDV4l9/sPMD51;->onPinch(FFF)V

    return-void
.end method

.method public performTap(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1, p2}, LvUK9P3/tDV4l9/sPMD51;->onTap(FF)V

    return-void
.end method
