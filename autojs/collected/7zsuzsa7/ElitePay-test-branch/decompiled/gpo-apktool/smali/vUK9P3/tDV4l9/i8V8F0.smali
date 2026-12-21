.class public LvUK9P3/tDV4l9/i8V8F0;
.super LvUK9P3/tDV4l9/sPMD51;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/tDV4l9/i8V8F0$hN6OG0;,
        LvUK9P3/tDV4l9/i8V8F0$gbg7L8;,
        LvUK9P3/tDV4l9/i8V8F0$esl5T9;,
        LvUK9P3/tDV4l9/i8V8F0$oYbfR0;,
        LvUK9P3/tDV4l9/i8V8F0$rmY0i8;,
        LvUK9P3/tDV4l9/i8V8F0$ieQya7;,
        LvUK9P3/tDV4l9/i8V8F0$rQBta5;,
        LvUK9P3/tDV4l9/i8V8F0$stci03;,
        LvUK9P3/tDV4l9/i8V8F0$h6IC99;,
        LvUK9P3/tDV4l9/i8V8F0$izgON0;,
        LvUK9P3/tDV4l9/i8V8F0$xdSGO1;,
        LvUK9P3/tDV4l9/i8V8F0$bnQGp5;
    }
.end annotation


# static fields
.field public static final PERMISSION_CAMERA:I = 0x1

.field public static final PERMISSION_LOCATION:I = 0x8

.field public static final PERMISSION_MICROPHONE:I = 0x2

.field private static final PERMISSION_REQUEST_CODE:I = 0x18323

.field public static final PERMISSION_STORAGE:I = 0x4

.field private static cameraFacing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

.field private static cameraFlash:LvUK9P3/tDV4l9/dYbz07/tK9bD1;


# instance fields
.field private mAdjustViewBounds:Z

.field private mAspectRatio:F

.field private mCameraListener:LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

.field private mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

.field private mErrorListener:LvUK9P3/tDV4l9/i8V8F0$izgON0;

.field private mFacing:I

.field private mFlash:I

.field private mFocus:I

.field private mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

.field private mImageJpegQuality:I

.field private mImageMegaPixels:F

.field private mPermissions:I

.field private mPermissionsListener:LvUK9P3/tDV4l9/i8V8F0$stci03;

.field private mPreviewEffect:I

.field private mPreviewListener:LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

.field private mSensorPreset:I

.field private mZoomFactor:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/tDV4l9/sPMD51;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/tDV4l9/i8V8F0;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    invoke-direct {p0, p1, p2}, LvUK9P3/tDV4l9/sPMD51;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    invoke-direct {p0, p1, p2}, LvUK9P3/tDV4l9/i8V8F0;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    invoke-direct {p0, p1, p2, p3}, LvUK9P3/tDV4l9/sPMD51;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-direct {p0, p1, p2}, LvUK9P3/tDV4l9/i8V8F0;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$bnQGp5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraListener:LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$xdSGO1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPreviewListener:LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    return-object p0
.end method

.method private obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/tDV4l9/R$styleable;->CameraKitView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_android_adjustViewBounds:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mAdjustViewBounds:Z

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_aspectRatio:I

    const/high16 v1, -0x40800000    # -1.0f

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mAspectRatio:F

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_facing:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mFacing:I

    sget-object p2, LvUK9P3/tDV4l9/i8V8F0;->cameraFacing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/thAGC1;->FRONT:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    const/4 v2, 0x1

    if-ne p2, v1, :cond_1

    iput v2, p0, LvUK9P3/tDV4l9/i8V8F0;->mFacing:I

    :cond_1
    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_flash:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mFlash:I

    sget-object p2, LvUK9P3/tDV4l9/i8V8F0;->cameraFlash:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    sget-object v0, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->ON:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    if-ne p2, v0, :cond_2

    iput v2, p0, LvUK9P3/tDV4l9/i8V8F0;->mFlash:I

    :cond_2
    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_focus:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mFocus:I

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_zoomFactor:I

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mZoomFactor:F

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_permissions:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_imageMegaPixels:I

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mImageMegaPixels:F

    sget p2, LvUK9P3/tDV4l9/R$styleable;->CameraKitView_camera_imageJpegQuality:I

    const/16 v0, 0x64

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mImageJpegQuality:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p1, LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, LvUK9P3/tDV4l9/qlA5F8;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {p0, p1}, LvUK9P3/tDV4l9/i8V8F0;->addView(Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    new-instance p2, LvUK9P3/tDV4l9/i8V8F0$1;

    invoke-direct {p2, p0}, LvUK9P3/tDV4l9/i8V8F0$1;-><init>(LvUK9P3/tDV4l9/i8V8F0;)V

    invoke-virtual {p1, p2}, LvUK9P3/tDV4l9/qlA5F8;->setListener(LvUK9P3/tDV4l9/qlA5F8$sHXGh2;)V

    return-void
.end method

.method private ujrai3()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    or-int/lit8 v2, v1, 0x1

    const/4 v3, -0x1

    if-ne v2, v1, :cond_1

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "nLR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v1

    if-ne v1, v3, :cond_1

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    or-int/lit8 v2, v1, 0x2

    if-ne v2, v1, :cond_2

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "nLW"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v1

    if-ne v1, v3, :cond_2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    or-int/lit8 v2, v1, 0x4

    if-ne v2, v1, :cond_3

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "nLU"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v1

    if-ne v1, v3, :cond_3

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    or-int/lit8 v2, v1, 0x8

    if-ne v2, v1, :cond_4

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "nLf"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v1

    if-ne v1, v3, :cond_4

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    return-object v0
.end method


# virtual methods
.method public captureFrame(LvUK9P3/tDV4l9/i8V8F0$rmY0i8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public captureImage(LvUK9P3/tDV4l9/i8V8F0$rQBta5;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    new-instance v1, LvUK9P3/tDV4l9/i8V8F0$2;

    invoke-direct {v1, p0, p1}, LvUK9P3/tDV4l9/i8V8F0$2;-><init>(LvUK9P3/tDV4l9/i8V8F0;LvUK9P3/tDV4l9/i8V8F0$rQBta5;)V

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/qlA5F8;->capturePhoto(LvUK9P3/tDV4l9/qlA5F8$yaFw94;)V

    return-void
.end method

.method public captureVideo(LvUK9P3/tDV4l9/i8V8F0$ieQya7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public getAdjustViewBounds()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mAdjustViewBounds:Z

    return v0
.end method

.method public getAspectRatio()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mAspectRatio:F

    return v0
.end method

.method public getCameraListener()LvUK9P3/tDV4l9/i8V8F0$bnQGp5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraListener:LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

    return-object v0
.end method

.method public getErrorListener()LvUK9P3/tDV4l9/i8V8F0$izgON0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mErrorListener:LvUK9P3/tDV4l9/i8V8F0$izgON0;

    return-object v0
.end method

.method public getFacing()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mFacing:I

    return v0
.end method

.method public getFlash()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mFlash:I

    return v0
.end method

.method public getFocus()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mFocus:I

    return v0
.end method

.method public getGestureListener()LvUK9P3/tDV4l9/i8V8F0$h6IC99;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

    return-object v0
.end method

.method public getImageMegaPixels()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mImageMegaPixels:F

    return v0
.end method

.method public getPermissions()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    return v0
.end method

.method public getPhotoResolution()LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->getPhotoSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->getPhotoSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object v0

    return-object v0
.end method

.method public getPreviewEffect()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPreviewEffect:I

    return v0
.end method

.method public getPreviewListener()LvUK9P3/tDV4l9/i8V8F0$xdSGO1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPreviewListener:LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    return-object v0
.end method

.method public getPreviewResolution()LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->getPreviewSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->getPreviewSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object v0

    return-object v0
.end method

.method public getSensorPreset()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mSensorPreset:I

    return v0
.end method

.method public getZoomFactor()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mZoomFactor:F

    return v0
.end method

.method protected onDoubleTap(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0, p1, p2}, LvUK9P3/tDV4l9/i8V8F0$h6IC99;->onDoubleTap(LvUK9P3/tDV4l9/i8V8F0;FF)V

    :cond_1
    return-void
.end method

.method protected onLongTap(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0, p1, p2}, LvUK9P3/tDV4l9/i8V8F0$h6IC99;->onLongTap(LvUK9P3/tDV4l9/i8V8F0;FF)V

    :cond_1
    return-void
.end method

.method protected onMeasure(II)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mAdjustViewBounds:Z

    if-eqz v0, :cond_6

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    const/4 v2, -0x2

    if-ne v1, v2, :cond_2

    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-eq v1, v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;

    const-string p2, "nLG"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_1
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    const/4 v3, 0x0

    const/high16 v4, 0x40000000    # 2.0f

    if-ne v1, v2, :cond_4

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mAspectRatio:F

    cmpl-float v2, v1, v3

    if-lez v2, :cond_3

    int-to-float p1, v0

    mul-float/2addr p1, v1

    float-to-int p1, p1

    invoke-static {p1, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    goto :goto_2

    :cond_3
    iget-object v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, LvUK9P3/tDV4l9/qlA5F8;->getSurfaceSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v1

    if-lez v1, :cond_6

    iget-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/qlA5F8;->getSurfaceSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p1

    int-to-float v0, v0

    invoke-virtual {p1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getHeight()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-virtual {p1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getWidth()I

    move-result p1

    int-to-float p1, p1

    mul-float/2addr v0, p1

    float-to-int p1, v0

    invoke-static {p1, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    goto :goto_2

    :cond_4
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-ne v0, v2, :cond_6

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    iget v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mAspectRatio:F

    cmpl-float v2, v1, v3

    if-lez v2, :cond_5

    int-to-float p2, v0

    mul-float/2addr p2, v1

    float-to-int p2, p2

    invoke-static {p2, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    goto :goto_2

    :cond_5
    iget-object v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, LvUK9P3/tDV4l9/qlA5F8;->getSurfaceSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->area()I

    move-result v1

    if-lez v1, :cond_6

    iget-object p2, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {p2}, LvUK9P3/tDV4l9/qlA5F8;->getSurfaceSize()LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p2

    int-to-float v0, v0

    invoke-virtual {p2}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getWidth()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-virtual {p2}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;->getHeight()I

    move-result p2

    int-to-float p2, p2

    mul-float/2addr v0, p2

    float-to-int p2, v0

    invoke-static {p2, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    :cond_6
    :goto_2
    invoke-super {p0, p1, p2}, LvUK9P3/tDV4l9/sPMD51;->onMeasure(II)V

    return-void
.end method

.method public onPause()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->pause()V

    return-void
.end method

.method protected onPinch(FFF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0, p1, p2, p3}, LvUK9P3/tDV4l9/i8V8F0$h6IC99;->onPinch(LvUK9P3/tDV4l9/i8V8F0;FFF)V

    :cond_1
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x18323

    if-ne p1, v0, :cond_5

    const/4 p1, 0x0

    move v0, p1

    :goto_1
    array-length v1, p2

    if-ge v0, v1, :cond_4

    aget-object v1, p2, v0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v3, -0x1

    sparse-switch v2, :sswitch_data_0

    goto :goto_2

    :sswitch_0
    const-string v2, "nLZ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    const/4 v3, 0x2

    goto :goto_2

    :sswitch_1
    const-string v2, "nLz"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v3, 0x1

    goto :goto_2

    :sswitch_2
    const-string v2, "nLh"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    move v3, p1

    :goto_2
    packed-switch v3, :pswitch_data_0

    :pswitch_0
    aget v1, p3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->onStart()V

    :cond_5
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x1b9efa65 -> :sswitch_2
        0x516a29a7 -> :sswitch_1
        0x6d24f988 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public onResume()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->resume()V

    return-void
.end method

.method public onStart()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-direct {p0}, LvUK9P3/tDV4l9/i8V8F0;->ujrai3()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_8

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    :goto_1
    instance-of v3, v1, Landroid/content/ContextWrapper;

    if-eqz v3, :cond_3

    instance-of v3, v1, Landroid/app/Activity;

    if-eqz v3, :cond_2

    move-object v2, v1

    check-cast v2, Landroid/app/Activity;

    :cond_2
    check-cast v1, Landroid/content/ContextWrapper;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    goto :goto_1

    :cond_3
    if-eqz v2, :cond_7

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v4}, Landroid/app/Activity;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_6

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {v1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    const v1, 0x18323

    invoke-virtual {v2, v0, v1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    :cond_6
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_7

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissionsListener:LvUK9P3/tDV4l9/i8V8F0$stci03;

    if-eqz v0, :cond_7

    invoke-interface {v0}, LvUK9P3/tDV4l9/i8V8F0$stci03;->onPermissionsFailure()V

    :cond_7
    return-void

    :cond_8
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissionsListener:LvUK9P3/tDV4l9/i8V8F0$stci03;

    if-eqz v0, :cond_9

    invoke-interface {v0}, LvUK9P3/tDV4l9/i8V8F0$stci03;->onPermissionsSuccess()V

    :cond_9
    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mFlash:I

    invoke-virtual {p0, v0}, LvUK9P3/tDV4l9/i8V8F0;->setFlash(I)V

    iget v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mImageMegaPixels:F

    invoke-virtual {p0, v0}, LvUK9P3/tDV4l9/i8V8F0;->setImageMegaPixels(F)V

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getFacing()I

    move-result v0

    if-nez v0, :cond_a

    sget-object v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;->BACK:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    goto :goto_3

    :cond_a
    sget-object v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;->FRONT:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    :goto_3
    sput-object v0, LvUK9P3/tDV4l9/i8V8F0;->cameraFacing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    iget-object v1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v1, v0}, LvUK9P3/tDV4l9/qlA5F8;->start(LvUK9P3/tDV4l9/dYbz07/thAGC1;)V

    return-void
.end method

.method public onStop()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->stop()V

    return-void
.end method

.method protected onTap(FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0, p1, p2}, LvUK9P3/tDV4l9/i8V8F0$h6IC99;->onTap(LvUK9P3/tDV4l9/i8V8F0;FF)V

    :cond_1
    return-void
.end method

.method public removeCameraListener()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraListener:LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

    return-void
.end method

.method public removeErrorListener()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mErrorListener:LvUK9P3/tDV4l9/i8V8F0$izgON0;

    return-void
.end method

.method public removePreviewListener()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mPreviewListener:LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    return-void
.end method

.method public requestPermissions(Landroid/app/Activity;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/tDV4l9/i8V8F0;->ujrai3()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    new-array v1, v1, [Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    const v1, 0x18323

    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    :cond_1
    return-void
.end method

.method public setAdjustViewBounds(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mAdjustViewBounds:Z

    return-void
.end method

.method public setAspectRatio(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mAspectRatio:F

    return-void
.end method

.method public setCameraListener(LvUK9P3/tDV4l9/i8V8F0$bnQGp5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraListener:LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

    return-void
.end method

.method public setErrorListener(LvUK9P3/tDV4l9/i8V8F0$izgON0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mErrorListener:LvUK9P3/tDV4l9/i8V8F0$izgON0;

    return-void
.end method

.method public setFacing(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mFacing:I

    sget-object p1, LvUK9P3/tDV4l9/i8V8F0$3;->$SwitchMap$com$camerakit$CameraPreview$LifecycleState:[I

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->getLifecycleState()LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->ordinal()I

    move-result v0

    aget p1, p1, v0

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->onStop()V

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->onStart()V

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->onResume()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->onStop()V

    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->onStart()V

    :goto_1
    return-void
.end method

.method public setFlash(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mFlash:I

    if-eqz p1, :cond_4

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    :try_start_0
    new-instance p1, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;

    const-string v0, "FLASH_TORCH is not supported in this version of CameraKit."

    invoke-direct {p1, v0}, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;

    const-string v0, "FLASH_AUTO is not supported in this version of CameraKit."

    invoke-direct {p1, v0}, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    sget-object p1, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->ON:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    sput-object p1, LvUK9P3/tDV4l9/i8V8F0;->cameraFlash:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    goto :goto_1

    :cond_4
    sget-object p1, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->OFF:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    sput-object p1, LvUK9P3/tDV4l9/i8V8F0;->cameraFlash:LvUK9P3/tDV4l9/dYbz07/tK9bD1;
    :try_end_0
    .catch LvUK9P3/tDV4l9/i8V8F0$hN6OG0; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    iget-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    sget-object v0, LvUK9P3/tDV4l9/i8V8F0;->cameraFlash:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    invoke-virtual {p1, v0}, LvUK9P3/tDV4l9/qlA5F8;->setFlash(LvUK9P3/tDV4l9/dYbz07/tK9bD1;)V

    return-void

    :catch_0
    move-exception p1

    const-string v0, "nLp"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/tDV4l9/i8V8F0$hN6OG0;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public setFocus(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mFocus:I

    return-void
.end method

.method public setFrameCallback(LvUK9P3/tDV4l9/i8V8F0$rmY0i8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public setGestureListener(LvUK9P3/tDV4l9/i8V8F0$h6IC99;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mGestureListener:LvUK9P3/tDV4l9/i8V8F0$h6IC99;

    return-void
.end method

.method public setImageMegaPixels(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mImageMegaPixels:F

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0;->mCameraPreview:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0, p1}, LvUK9P3/tDV4l9/qlA5F8;->setImageMegaPixels(F)V

    return-void
.end method

.method public setPermissions(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissions:I

    return-void
.end method

.method public setPermissionsListener(LvUK9P3/tDV4l9/i8V8F0$stci03;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPermissionsListener:LvUK9P3/tDV4l9/i8V8F0$stci03;

    return-void
.end method

.method public setPreviewEffect(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPreviewEffect:I

    return-void
.end method

.method public setPreviewListener(LvUK9P3/tDV4l9/i8V8F0$xdSGO1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mPreviewListener:LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    return-void
.end method

.method public setSensorPreset(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mSensorPreset:I

    return-void
.end method

.method public setZoomFactor(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tDV4l9/i8V8F0;->mZoomFactor:F

    return-void
.end method

.method public startVideo()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public stopVideo()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public toggleFacing()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tDV4l9/i8V8F0;->getFacing()I

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LvUK9P3/tDV4l9/i8V8F0;->setFacing(I)V

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/tDV4l9/i8V8F0;->setFacing(I)V

    :goto_1
    return-void
.end method
