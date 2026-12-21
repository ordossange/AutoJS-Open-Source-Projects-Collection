.class public final LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;
.super Ljava/lang/Object;


# static fields
.field private static final TAG:Ljava/lang/String;

.field private static cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;


# instance fields
.field private autoFocusManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;

.field private camera:Landroid/hardware/Camera;

.field private final configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

.field private final context:Landroid/content/Context;

.field private framingRect:Landroid/graphics/Rect;

.field private framingRectInPreview:Landroid/graphics/Rect;

.field private initialized:Z

.field private final previewCallback:LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;

.field private previewing:Z

.field private requestedCameraId:I

.field private requestedFramingRectHeight:I

.field private requestedFramingRectWidth:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDT1"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedCameraId:I

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->context:Landroid/content/Context;

    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-direct {v0, p1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    new-instance p1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;

    invoke-direct {p1, v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;-><init>(LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewCallback:LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;

    return-void
.end method

.method public static get()LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    if-nez v0, :cond_1

    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-direct {v0, p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;-><init>(Landroid/content/Context;)V

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    :cond_1
    return-void
.end method


# virtual methods
.method public buildLuminanceSource([BII)Lcom/google/zxing/PlanarYUVLuminanceSource;
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->getFramingRectInPreview()Landroid/graphics/Rect;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    new-instance v9, Lcom/google/zxing/PlanarYUVLuminanceSource;

    const/4 v5, 0x0

    const/4 v8, 0x0

    const/4 v4, 0x0

    move-object v0, v9

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v6, p2

    move v7, p3

    invoke-direct/range {v0 .. v8}, Lcom/google/zxing/PlanarYUVLuminanceSource;-><init>([BIIIIIIZ)V

    return-object v9
.end method

.method public declared-synchronized closeDriver()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/hardware/Camera;->release()V

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRectInPreview:Landroid/graphics/Rect;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public declared-synchronized getFramingRect()Landroid/graphics/Rect;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDTR"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;

    if-nez v1, :cond_3

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    if-nez v1, :cond_1

    monitor-exit p0

    return-object v2

    :cond_1
    :try_start_1
    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->getScreenResolution()Landroid/graphics/Point;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_2

    monitor-exit p0

    return-object v2

    :cond_2
    :try_start_2
    iget v2, v1, Landroid/graphics/Point;->x:I

    int-to-double v2, v2

    const-wide v4, 0x3fe3333333333333L    # 0.6

    mul-double/2addr v2, v4

    double-to-int v2, v2

    iget v3, v1, Landroid/graphics/Point;->x:I

    sub-int/2addr v3, v2

    div-int/lit8 v3, v3, 0x2

    iget v1, v1, Landroid/graphics/Point;->y:I

    sub-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x5

    new-instance v4, Landroid/graphics/Rect;

    add-int v5, v3, v2

    add-int/2addr v2, v1

    invoke-direct {v4, v3, v1, v5, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v4, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;

    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public declared-synchronized getFramingRectInPreview()Landroid/graphics/Rect;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRectInPreview:Landroid/graphics/Rect;

    if-nez v0, :cond_4

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->getFramingRect()Landroid/graphics/Rect;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    monitor-exit p0

    return-object v1

    :cond_1
    :try_start_1
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2, v0}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->eYxzo5()Landroid/graphics/Point;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {v3}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->getScreenResolution()Landroid/graphics/Point;

    move-result-object v3

    if-eqz v0, :cond_3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    iget v1, v2, Landroid/graphics/Rect;->left:I

    iget v4, v0, Landroid/graphics/Point;->y:I

    mul-int/2addr v1, v4

    iget v4, v3, Landroid/graphics/Point;->x:I

    div-int/2addr v1, v4

    iput v1, v2, Landroid/graphics/Rect;->left:I

    iget v1, v2, Landroid/graphics/Rect;->right:I

    iget v4, v0, Landroid/graphics/Point;->y:I

    mul-int/2addr v1, v4

    iget v4, v3, Landroid/graphics/Point;->x:I

    div-int/2addr v1, v4

    iput v1, v2, Landroid/graphics/Rect;->right:I

    iget v1, v2, Landroid/graphics/Rect;->top:I

    iget v4, v0, Landroid/graphics/Point;->x:I

    mul-int/2addr v1, v4

    iget v4, v3, Landroid/graphics/Point;->y:I

    div-int/2addr v1, v4

    iput v1, v2, Landroid/graphics/Rect;->top:I

    iget v1, v2, Landroid/graphics/Rect;->bottom:I

    iget v0, v0, Landroid/graphics/Point;->x:I

    mul-int/2addr v1, v0

    iget v0, v3, Landroid/graphics/Point;->y:I

    div-int/2addr v1, v0

    iput v1, v2, Landroid/graphics/Rect;->bottom:I

    iput-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRectInPreview:Landroid/graphics/Rect;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :cond_3
    :goto_1
    monitor-exit p0

    return-object v1

    :cond_4
    :goto_2
    :try_start_2
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRectInPreview:Landroid/graphics/Rect;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public declared-synchronized isOpen()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public declared-synchronized openDriver(Landroid/view/SurfaceHolder;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDTW"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    if-nez v1, :cond_3

    iget v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedCameraId:I

    if-ltz v1, :cond_1

    invoke-static {v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/n34h20;->open(I)Landroid/hardware/Camera;

    move-result-object v1

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/n34h20;->open()Landroid/hardware/Camera;

    move-result-object v1

    :goto_1
    if-eqz v1, :cond_2

    iput-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    goto :goto_2

    :cond_2
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1

    :cond_3
    :goto_2
    invoke-virtual {v1, p1}, Landroid/hardware/Camera;->setPreviewDisplay(Landroid/view/SurfaceHolder;)V

    iget-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->initialized:Z

    if-nez p1, :cond_4

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->initialized:Z

    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {p1, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->initFromCameraParameters(Landroid/hardware/Camera;)V

    iget p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedFramingRectWidth:I

    if-lez p1, :cond_4

    iget v2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedFramingRectHeight:I

    if-lez v2, :cond_4

    invoke-virtual {p0, p1, v2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->setManualFramingRect(II)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedFramingRectWidth:I

    iput p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedFramingRectHeight:I

    :cond_4
    invoke-virtual {v1}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    move-result-object p1

    if-nez p1, :cond_5

    const/4 p1, 0x0

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Landroid/hardware/Camera$Parameters;->flatten()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    :try_start_1
    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {v2, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->setDesiredCameraParameters(Landroid/hardware/Camera;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :catch_0
    :try_start_2
    sget-object v2, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->TAG:Ljava/lang/String;

    const-string v3, "Camera rejected parameters. Setting only minimal safe-mode parameters"

    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz p1, :cond_6

    invoke-virtual {v1}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/hardware/Camera$Parameters;->unflatten(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v1, v0}, Landroid/hardware/Camera;->setParameters(Landroid/hardware/Camera$Parameters;)V

    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {p1, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->setDesiredCameraParameters(Landroid/hardware/Camera;)V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_4

    :catch_1
    :try_start_4
    sget-object p1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->TAG:Ljava/lang/String;

    const-string v0, "Camera rejected even safe-mode parameters! No configuration"

    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_6
    :goto_4
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public declared-synchronized requestPreviewFrame(Landroid/os/Handler;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewing:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewCallback:LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;

    invoke-virtual {v1, p1, p2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->setHandler(Landroid/os/Handler;I)V

    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewCallback:LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;

    invoke-virtual {v0, p1}, Landroid/hardware/Camera;->setOneShotPreviewCallback(Landroid/hardware/Camera$PreviewCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized setManualCameraId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iput p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedCameraId:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized setManualFramingRect(II)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDTU"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    monitor-enter p0

    :try_start_0
    iget-boolean v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->initialized:Z

    if-eqz v1, :cond_3

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->getScreenResolution()Landroid/graphics/Point;

    move-result-object v1

    iget v2, v1, Landroid/graphics/Point;->x:I

    if-le p1, v2, :cond_1

    iget p1, v1, Landroid/graphics/Point;->x:I

    :cond_1
    iget v2, v1, Landroid/graphics/Point;->y:I

    if-le p2, v2, :cond_2

    iget p2, v1, Landroid/graphics/Point;->y:I

    :cond_2
    iget v2, v1, Landroid/graphics/Point;->x:I

    sub-int/2addr v2, p1

    div-int/lit8 v2, v2, 0x2

    iget v1, v1, Landroid/graphics/Point;->y:I

    sub-int/2addr v1, p2

    div-int/lit8 v1, v1, 0x2

    new-instance v3, Landroid/graphics/Rect;

    add-int/2addr p1, v2

    add-int/2addr p2, v1

    invoke-direct {v3, v2, v1, p1, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v3, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;

    sget-object p1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->TAG:Ljava/lang/String;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRect:Landroid/graphics/Rect;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->framingRectInPreview:Landroid/graphics/Rect;

    goto :goto_1

    :cond_3
    iput p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedFramingRectWidth:I

    iput p2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->requestedFramingRectHeight:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized startPreview()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewing:Z

    if-nez v1, :cond_1

    invoke-virtual {v0}, Landroid/hardware/Camera;->startPreview()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewing:Z

    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    invoke-direct {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;-><init>(Landroid/hardware/Camera;)V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->autoFocusManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public declared-synchronized stopPreview()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->autoFocusManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->stop()V

    iput-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->autoFocusManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;

    :cond_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    if-eqz v0, :cond_2

    iget-boolean v2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewing:Z

    if-eqz v2, :cond_2

    invoke-virtual {v0}, Landroid/hardware/Camera;->stopPreview()V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewCallback:LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->setHandler(Landroid/os/Handler;I)V

    iput-boolean v2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->previewing:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public switchFlashLight(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    invoke-virtual {v0}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    move-result-object v0

    new-instance v1, Landroid/os/Message;

    invoke-direct {v1}, Landroid/os/Message;-><init>()V

    invoke-virtual {v0}, Landroid/hardware/Camera$Parameters;->getFlashMode()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDTf"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "DDTG"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/hardware/Camera$Parameters;->setFlashMode(Ljava/lang/String;)V

    const/16 v2, 0x9

    iput v2, v1, Landroid/os/Message;->what:I

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v3}, Landroid/hardware/Camera$Parameters;->setFlashMode(Ljava/lang/String;)V

    const/16 v2, 0x8

    iput v2, v1, Landroid/os/Message;->what:I

    :goto_1
    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->camera:Landroid/hardware/Camera;

    invoke-virtual {v2, v0}, Landroid/hardware/Camera;->setParameters(Landroid/hardware/Camera$Parameters;)V

    invoke-virtual {p1, v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;->sendMessage(Landroid/os/Message;)Z

    return-void
.end method
