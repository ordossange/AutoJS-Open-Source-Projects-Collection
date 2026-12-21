.class LvUK9P3/tDV4l9/sPMD51$1;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/sPMD51;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/tDV4l9/sPMD51;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/sPMD51;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    return-void
.end method


# virtual methods
.method public onDoubleTap(Landroid/view/MotionEvent;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    iget-object v2, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {v2}, LvUK9P3/tDV4l9/sPMD51;->getWidth()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    iget-object v3, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {v3}, LvUK9P3/tDV4l9/sPMD51;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v2, v3

    invoke-virtual {v0, v1, v2}, LvUK9P3/tDV4l9/sPMD51;->performDoubleTap(FF)V

    invoke-super {p0, p1}, Landroid/view/GestureDetector$SimpleOnGestureListener;->onDoubleTap(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    iget-object v2, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {v2}, LvUK9P3/tDV4l9/sPMD51;->getWidth()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iget-object v2, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {v2}, LvUK9P3/tDV4l9/sPMD51;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr p1, v2

    invoke-virtual {v0, v1, p1}, LvUK9P3/tDV4l9/sPMD51;->performLongTap(FF)V

    return-void
.end method

.method public onSingleTapConfirmed(Landroid/view/MotionEvent;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    iget-object v2, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {v2}, LvUK9P3/tDV4l9/sPMD51;->getWidth()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    iget-object v3, p0, LvUK9P3/tDV4l9/sPMD51$1;->this$0:LvUK9P3/tDV4l9/sPMD51;

    invoke-virtual {v3}, LvUK9P3/tDV4l9/sPMD51;->getHeight()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v2, v3

    invoke-virtual {v0, v1, v2}, LvUK9P3/tDV4l9/sPMD51;->performTap(FF)V

    invoke-super {p0, p1}, Landroid/view/GestureDetector$SimpleOnGestureListener;->onSingleTapConfirmed(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method
