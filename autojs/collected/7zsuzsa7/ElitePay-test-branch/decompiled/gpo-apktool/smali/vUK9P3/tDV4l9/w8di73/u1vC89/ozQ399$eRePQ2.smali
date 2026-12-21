.class final LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tDV4l9/w8di73/fjBtI0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "eRePQ2"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0008\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR \u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R \u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u000c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R \u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u000c8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0014\u001a\u0004\u0008\u0018\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;",
        "LvUK9P3/tDV4l9/w8di73/fjBtI0;",
        "Landroid/hardware/camera2/CameraCharacteristics;",
        "cameraCharacteristics",
        "LvUK9P3/tDV4l9/dYbz07/thAGC1;",
        "cameraFacing",
        "<init>",
        "(Landroid/hardware/camera2/CameraCharacteristics;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V",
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
.method public constructor <init>(Landroid/hardware/camera2/CameraCharacteristics;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nTr"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nTX"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/mU1Nx6;->getSensorOrientation(Landroid/hardware/camera2/CameraCharacteristics;)I

    move-result p2

    iput p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->sensorOrientation:I

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/mU1Nx6;->getPreviewSizes(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p2

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->previewSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/mU1Nx6;->zQ8qI9(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    move-result-object p2

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->photoSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/mU1Nx6;->yZYKQ7(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->flashes:[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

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
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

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
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->previewSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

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
    iget v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->sensorOrientation:I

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
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->flashes:[LvUK9P3/tDV4l9/dYbz07/tK9bD1;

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
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;->photoSizes:[LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object v0
.end method
