.class public LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/hardware/SensorEventListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;",
        ">;",
        "Landroid/hardware/SensorEventListener;"
    }
.end annotation


# instance fields
.field btnCapture:Landroid/widget/ImageView;

.field btnFlash:Landroid/widget/ImageView;

.field btnSwitchCamera:Landroid/widget/ImageView;

.field private cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

.field private constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

.field ratio:F

.field private rotationSensor:Landroid/hardware/Sensor;

.field private sensorManager:Landroid/hardware/SensorManager;

.field startActivityForResult:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field private tag:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    new-instance v0, Landroidx/activity/result/contract/ActivityResultContracts$StartActivityForResult;

    invoke-direct {v0}, Landroidx/activity/result/contract/ActivityResultContracts$StartActivityForResult;-><init>()V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->startActivityForResult:Landroidx/activity/result/ActivityResultLauncher;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)LvUK9P3/tDV4l9/i8V8F0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    return-object p0
.end method

.method static synthetic access$100(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->lAh7C3(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method private dKxpP1()V
    .locals 15

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/4 v2, 0x6

    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/4 v3, 0x4

    invoke-virtual {v0, v1, v3}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/4 v4, 0x7

    invoke-virtual {v0, v1, v4}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/4 v5, 0x3

    invoke-virtual {v0, v1, v5}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v3}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v4}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v5}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v5}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v1

    invoke-virtual {v0, v1, v3}, Landroidx/constraintlayout/widget/ConstraintSet;->clear(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v1

    const/4 v2, -0x2

    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/widget/ConstraintSet;->constrainWidth(II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/widget/ConstraintSet;->constrainHeight(II)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v4

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    invoke-virtual/range {v3 .. v8}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v10

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v12

    const/4 v13, 0x2

    const/4 v14, 0x5

    const/4 v11, 0x1

    invoke-virtual/range {v9 .. v14}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/i8V8F0;->getId()I

    move-result v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getId()I

    move-result v3

    const/4 v4, 0x1

    const/16 v5, 0xa

    const/4 v2, 0x2

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v7

    const/16 v0, 0x1e

    invoke-static {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->dpToPx(ILandroid/content/Context;)I

    move-result v11

    const/4 v8, 0x2

    const/4 v9, 0x0

    const/4 v10, 0x2

    invoke-virtual/range {v6 .. v11}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v2, 0x3

    const/4 v3, 0x0

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v7

    const/4 v10, 0x4

    const/4 v11, 0x0

    const/4 v8, 0x4

    invoke-virtual/range {v6 .. v11}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getId()I

    move-result v3

    const/4 v2, 0x4

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v7

    const/4 v10, 0x3

    const/4 v8, 0x3

    invoke-virtual/range {v6 .. v11}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getId()I

    move-result v3

    const/4 v4, 0x7

    const/4 v2, 0x7

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v9

    const/4 v10, 0x6

    const/4 v8, 0x6

    invoke-virtual/range {v6 .. v11}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getId()I

    move-result v1

    const/16 v6, 0x14

    invoke-static {v6, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->dpToPx(ILandroid/content/Context;)I

    move-result v5

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getId()I

    move-result v8

    const/4 v11, 0x4

    invoke-static {v6, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->dpToPx(ILandroid/content/Context;)I

    move-result v12

    const/4 v9, 0x4

    const/4 v10, 0x0

    invoke-virtual/range {v7 .. v12}, Landroidx/constraintlayout/widget/ConstraintSet;->connect(IIIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;->cameraLayout:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v0, v1}, Landroidx/constraintlayout/widget/ConstraintSet;->applyTo(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    return-void
.end method

.method public static dpToPx(ILandroid/content/Context;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    int-to-float p0, p0

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private ePFmA3()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x1706

    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void
.end method

.method private initIntent()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe6c"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->tag:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe6O"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getFloatExtra(Ljava/lang/String;F)F

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->ratio:F

    return-void
.end method

.method private static lAh7C3(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    new-instance v6, Landroid/graphics/Matrix;

    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    const/high16 v0, -0x40800000    # -1.0f

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v6, v0, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c004f

    return v0
.end method

.method synthetic lambda$new$0$com-vj-gcashperaoutlet-ui-activity-CameraKitActivity(Landroidx/activity/result/ActivityResult;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroidx/activity/result/ActivityResult;->getResultCode()I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->finish()V

    :cond_1
    return-void
.end method

.method public onAccuracyChanged(Landroid/hardware/Sensor;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->ePFmA3()V

    new-instance p1, Landroidx/constraintlayout/widget/ConstraintSet;

    invoke-direct {p1}, Landroidx/constraintlayout/widget/ConstraintSet;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    const-string p1, "DDe6o"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/SensorManager;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->sensorManager:Landroid/hardware/SensorManager;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->rotationSensor:Landroid/hardware/Sensor;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->constraintSet:Landroidx/constraintlayout/widget/ConstraintSet;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;->cameraLayout:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroidx/constraintlayout/widget/ConstraintSet;->clone(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;->camera:LvUK9P3/tDV4l9/i8V8F0;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;->btnFlash:Landroid/widget/ImageView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;->btnCapture:Landroid/widget/ImageView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/szOi23;->btnSwitchCamera:Landroid/widget/ImageView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnCapture:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnSwitchCamera:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method protected onPause()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/i8V8F0;->onPause()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->sensorManager:Landroid/hardware/SensorManager;

    invoke-virtual {v0, p0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    return-void
.end method

.method protected onResume()V
    .locals 3

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/i8V8F0;->onResume()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->sensorManager:Landroid/hardware/SensorManager;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->rotationSensor:Landroid/hardware/Sensor;

    const/4 v2, 0x3

    invoke-virtual {v0, p0, v1, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    return-void
.end method

.method public onSensorChanged(Landroid/hardware/SensorEvent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    invoke-virtual {p1}, Landroid/hardware/Sensor;->getType()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->getWindowManager()Landroid/view/WindowManager;

    move-result-object p1

    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Display;->getRotation()I

    move-result p1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->dKxpP1()V

    :cond_2
    :goto_1
    return-void
.end method

.method protected onStart()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStart()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->ratio:F

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/i8V8F0;->setAspectRatio(F)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/i8V8F0;->onStart()V

    return-void
.end method

.method protected onStop()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->cameraKitView:LvUK9P3/tDV4l9/i8V8F0;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/i8V8F0;->onStop()V

    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStop()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method previewImage(Ljava/io/File;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDe6i"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p1, "DDe6C"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->tag:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->startActivityForResult:Landroidx/activity/result/ActivityResultLauncher;

    invoke-virtual {p1, v0}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    return-void
.end method
