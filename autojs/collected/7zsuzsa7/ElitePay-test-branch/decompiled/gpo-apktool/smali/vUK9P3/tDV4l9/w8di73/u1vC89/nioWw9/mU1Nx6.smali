.class public final LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/mU1Nx6;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCameraCharacteristics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraCharacteristics.kt\ncom/camerakit/api/camera2/ext/CameraCharacteristicsKt\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,51:1\n25#2,2:52\n25#2,2:54\n25#2,2:62\n25#2,2:64\n25#2,2:72\n8686#3:56\n9003#3,3:57\n8686#3:66\n9003#3,3:67\n37#4,2:60\n37#4,2:70\n*E\n*S KotlinDebug\n*F\n+ 1 CameraCharacteristics.kt\ncom/camerakit/api/camera2/ext/CameraCharacteristicsKt\n*L\n18#1,2:52\n21#1,2:54\n31#1,2:62\n34#1,2:64\n47#1,2:72\n24#1:56\n24#1,3:57\n37#1:66\n37#1,3:67\n25#1,2:60\n38#1,2:70\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0019\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroid/hardware/camera2/CameraCharacteristics;",
        "",
        "LvUK9P3/tDV4l9/dYbz07/tK9bD1;",
        "yZYKQ7",
        "(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/tK9bD1;",
        "LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "zQ8qI9",
        "(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;",
        "getPreviewSizes",
        "",
        "getSensorOrientation",
        "(Landroid/hardware/camera2/CameraCharacteristics;)I",
        "camerakit_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# direct methods
.method public static final getPreviewSizes(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nYm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Landroid/hardware/camera2/CameraCharacteristics;->SCALER_STREAM_CONFIGURATION_MAP:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {p0, v0}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/hardware/camera2/params/StreamConfigurationMap;

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    const-class v1, Landroid/view/SurfaceHolder;

    invoke-virtual {p0, v1}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputSizes(Ljava/lang/Class;)[Landroid/util/Size;

    move-result-object p0

    if-eqz p0, :cond_3

    new-instance v1, Ljava/util/ArrayList;

    array-length v2, p0

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v1, Ljava/util/Collection;

    array-length v2, p0

    move v3, v0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, p0, v3

    new-instance v5, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    const-string v6, "nYI"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkExpressionValueIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Landroid/util/Size;->getWidth()I

    move-result v6

    invoke-virtual {v4}, Landroid/util/Size;->getHeight()I

    move-result v4

    invoke-direct {v5, v6, v4}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;-><init>(II)V

    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    check-cast v1, Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-interface {v1, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_2

    check-cast p0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object p0

    :cond_2
    new-instance p0, Lkotlin/TypeCastException;

    const-string v0, "nY0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lkotlin/TypeCastException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object p0

    :cond_4
    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object p0
.end method

.method public static final getSensorOrientation(Landroid/hardware/camera2/CameraCharacteristics;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nYL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Landroid/hardware/camera2/CameraCharacteristics;->SENSOR_ORIENTATION:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {p0, v0}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    :goto_1
    return p0
.end method

.method public static final yZYKQ7(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/tK9bD1;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nYn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_AVAILABLE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {p0, v0}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    const-string v0, "nYD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkExpressionValueIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    const/4 p0, 0x4

    new-array p0, p0, [LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->OFF:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    aput-object v1, p0, v0

    const/4 v0, 0x1

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->ON:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    aput-object v1, p0, v0

    const/4 v0, 0x2

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->AUTO:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    aput-object v1, p0, v0

    const/4 v0, 0x3

    sget-object v1, LvUK9P3/tDV4l9/dYbz07/tK9bD1;->TORCH:LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    aput-object v1, p0, v0

    return-object p0

    :cond_1
    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    return-object p0
.end method

.method public static final zQ8qI9(Landroid/hardware/camera2/CameraCharacteristics;)[LvUK9P3/tDV4l9/dYbz07/ukEOb0;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nY7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Landroid/hardware/camera2/CameraCharacteristics;->SCALER_STREAM_CONFIGURATION_MAP:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {p0, v0}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/hardware/camera2/params/StreamConfigurationMap;

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    const/16 v1, 0x100

    invoke-virtual {p0, v1}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputSizes(I)[Landroid/util/Size;

    move-result-object p0

    if-eqz p0, :cond_3

    new-instance v1, Ljava/util/ArrayList;

    array-length v2, p0

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v1, Ljava/util/Collection;

    array-length v2, p0

    move v3, v0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, p0, v3

    new-instance v5, LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    const-string v6, "nY8"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkExpressionValueIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Landroid/util/Size;->getWidth()I

    move-result v6

    invoke-virtual {v4}, Landroid/util/Size;->getHeight()I

    move-result v4

    invoke-direct {v5, v6, v4}, LvUK9P3/tDV4l9/dYbz07/ukEOb0;-><init>(II)V

    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    check-cast v1, Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    invoke-interface {v1, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_2

    check-cast p0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object p0

    :cond_2
    new-instance p0, Lkotlin/TypeCastException;

    const-string v0, "nYe"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lkotlin/TypeCastException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object p0

    :cond_4
    new-array p0, v0, [LvUK9P3/tDV4l9/dYbz07/ukEOb0;

    return-object p0
.end method
