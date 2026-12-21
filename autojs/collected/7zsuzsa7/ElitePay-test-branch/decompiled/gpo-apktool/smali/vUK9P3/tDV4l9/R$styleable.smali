.class public final LvUK9P3/tDV4l9/R$styleable;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "orZul3"
.end annotation


# static fields
.field public static final CameraKitView:[I

.field public static final CameraKitView_android_adjustViewBounds:I = 0x0

.field public static final CameraKitView_camera_aspectRatio:I = 0x1

.field public static final CameraKitView_camera_facing:I = 0x2

.field public static final CameraKitView_camera_flash:I = 0x3

.field public static final CameraKitView_camera_focus:I = 0x4

.field public static final CameraKitView_camera_imageJpegQuality:I = 0x5

.field public static final CameraKitView_camera_imageMegaPixels:I = 0x6

.field public static final CameraKitView_camera_permissions:I = 0x7

.field public static final CameraKitView_camera_zoomFactor:I = 0x8


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x9

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LvUK9P3/tDV4l9/R$styleable;->CameraKitView:[I

    return-void

    nop

    :array_0
    .array-data 4
        0x101011e
        0x7f03008f
        0x7f030090
        0x7f030091
        0x7f030092
        0x7f030093
        0x7f030094
        0x7f030095
        0x7f030096
    .end array-data
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
