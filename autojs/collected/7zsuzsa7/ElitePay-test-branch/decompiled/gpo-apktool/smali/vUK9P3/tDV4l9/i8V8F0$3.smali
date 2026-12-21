.class synthetic LvUK9P3/tDV4l9/i8V8F0$3;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/i8V8F0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$camerakit$CameraPreview$LifecycleState:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->values()[LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, LvUK9P3/tDV4l9/i8V8F0$3;->$SwitchMap$com$camerakit$CameraPreview$LifecycleState:[I

    :try_start_0
    sget-object v1, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->PAUSED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, LvUK9P3/tDV4l9/i8V8F0$3;->$SwitchMap$com$camerakit$CameraPreview$LifecycleState:[I

    sget-object v1, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->STARTED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, LvUK9P3/tDV4l9/i8V8F0$3;->$SwitchMap$com$camerakit$CameraPreview$LifecycleState:[I

    sget-object v1, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->RESUMED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method
