.class final LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tDV4l9/w8di73/fjBtI0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "eRePQ2"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00078\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR \u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R \u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R \u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0017\u001a\u0004\u0008\u001b\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006!"
    }
    d2 = {
        "LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;",
        "LvUK9P3/tDV4l9/w8di73/fjBtI0;",
        "Landroid/hardware/Camera$CameraInfo;",
        "cameraInfo",
        "Landroid/hardware/Camera$Parameters;",
        "Landroid/hardware/Camera;",
        "cameraParameters",
        "LvUK9P3/tDV4l9/dYbz07/thAGC1;",
        "cameraFacing",
        "<init>",
        "(Landroid/hardware/Camera$CameraInfo;Landroid/hardware/Camera$Parameters;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V",
        "facing",
        "LvUK9P3/tDV4l9/dYbz07/thAGC1;",
        "getFacing",
        "()LvUK9P3/tDV4l9/dYbz07/thAGC1;",
        "",
        "LvUK9P3/tDV4l9/dYbz07/tK9bD1;",
        "flashes",
        "[LvUK9P3/tDV4l9/dYbz07/tK9bD1;",
        "yZYKQ7",
        "()[LvUK9P3/tDV4l9/dYbz07/tK9bD1;",
        "LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "photoSizes",
        "[LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "zQ8qI9",
        "()[LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "previewSizes",
        "getPreviewSizes",
        "",
        "sensorOrientation",
        "I",
        "getSensorOrientation",
        "()I",
        "camerakit_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# instance fields
.field private final facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

.field private final flashes:[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

.field private final photoSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

.field private final previewSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

.field private final sensorOrientation:I


# direct methods
.method public constructor <init>(Landroid/hardware/Camera$CameraInfo;Landroid/hardware/Camera$Parameters;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nx7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nx8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nxe"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    iget p1, p1, Landroid/hardware/Camera$CameraInfo;->orientation:I

    iput p1, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->sensorOrientation:I

    invoke-static {p2}, LvUK9P3/tDV4l9/w8di73/phbBZ2/nioWw9/naccy0;->getPreviewSizes(Landroid/hardware/Camera$Parameters;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->previewSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-static {p2}, LvUK9P3/tDV4l9/w8di73/phbBZ2/nioWw9/naccy0;->zQ8qI9(Landroid/hardware/Camera$Parameters;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->photoSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-static {p2}, LvUK9P3/tDV4l9/w8di73/phbBZ2/nioWw9/naccy0;->yZYKQ7(Landroid/hardware/Camera$Parameters;)[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->flashes:[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    return-void
.end method


# virtual methods
.method public getFacing()LvUK9P3/tDV4l9/dYbz07/thAGC1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    return-object v0
.end method

.method public getPreviewSizes()[LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->previewSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object v0
.end method

.method public getSensorOrientation()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->sensorOrientation:I

    return v0
.end method

.method public yZYKQ7()[LvUK9P3/tDV4l9/dYbz07/tK9bD1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->flashes:[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    return-object v0
.end method

.method public zQ8qI9()[LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$eRePQ2;->photoSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object v0
.end method
