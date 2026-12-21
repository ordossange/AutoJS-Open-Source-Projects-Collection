.class public final LvUK9P3/tDV4l9/R$attr;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "uRGfi3"
.end annotation


# static fields
.field public static final camera_aspectRatio:I = 0x7f03008f

.field public static final camera_facing:I = 0x7f030090

.field public static final camera_flash:I = 0x7f030091

.field public static final camera_focus:I = 0x7f030092

.field public static final camera_imageJpegQuality:I = 0x7f030093

.field public static final camera_imageMegaPixels:I = 0x7f030094

.field public static final camera_permissions:I = 0x7f030095

.field public static final camera_zoomFactor:I = 0x7f030096


# direct methods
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
