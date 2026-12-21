.class public Lucu082/gfVIM4/ayVf83;
.super Ljava/lang/Object;


# static fields
.field private static accelerometer:Landroid/hardware/Sensor;

.field public static deviceFaceDown:Z

.field private static final deviceFaceDownLock:Ljava/lang/Object;

.field public static isRegistered:Z

.field private static final isRegisteredLock:Ljava/lang/Object;

.field private static listener:Landroid/hardware/SensorEventListener;

.field private static sensorManager:Landroid/hardware/SensorManager;


# direct methods
.method static bridge synthetic -$$iiRPU3$aGevZ5()Landroid/hardware/SensorEventListener;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gfVIM4/ayVf83;->listener:Landroid/hardware/SensorEventListener;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$cE0RB6()Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gfVIM4/ayVf83;->deviceFaceDownLock:Ljava/lang/Object;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$ifQYc5()Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gfVIM4/ayVf83;->isRegisteredLock:Ljava/lang/Object;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$j1ecz7()Landroid/hardware/SensorManager;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gfVIM4/ayVf83;->sensorManager:Landroid/hardware/SensorManager;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$msMfd2(Landroid/hardware/SensorEventListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-object p0, Lucu082/gfVIM4/ayVf83;->listener:Landroid/hardware/SensorEventListener;

    return-void
.end method

.method static bridge synthetic -$$iiRPU3$qXJzv2(Landroid/hardware/SensorManager;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-object p0, Lucu082/gfVIM4/ayVf83;->sensorManager:Landroid/hardware/SensorManager;

    return-void
.end method

.method static bridge synthetic -$$iiRPU3$qvWmN9(Landroid/hardware/Sensor;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-object p0, Lucu082/gfVIM4/ayVf83;->accelerometer:Landroid/hardware/Sensor;

    return-void
.end method

.method static bridge synthetic -$$iiRPU3$tm5Yw4()Landroid/hardware/Sensor;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gfVIM4/ayVf83;->accelerometer:Landroid/hardware/Sensor;

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    sput-boolean v0, Lucu082/gfVIM4/ayVf83;->deviceFaceDown:Z

    sput-boolean v0, Lucu082/gfVIM4/ayVf83;->isRegistered:Z

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lucu082/gfVIM4/ayVf83;->deviceFaceDownLock:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lucu082/gfVIM4/ayVf83;->isRegisteredLock:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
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

.method public static ikQyd0()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gfVIM4/ayVf83;->isRegisteredLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, Lucu082/gfVIM4/ayVf83;->isRegistered:Z

    if-nez v1, :cond_1

    monitor-exit v0

    const/4 v0, 0x0

    return v0

    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    sget-object v1, Lucu082/gfVIM4/ayVf83;->deviceFaceDownLock:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    sget-boolean v0, Lucu082/gfVIM4/ayVf83;->deviceFaceDown:Z

    monitor-exit v1

    return v0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :catchall_1
    move-exception v1

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v1
.end method

.method public static register(Landroid/content/Context;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Lucu082/gfVIM4/ayVf83$1;

    invoke-direct {v0}, Lucu082/gfVIM4/ayVf83$1;-><init>()V

    const/4 v1, 0x1

    new-array v1, v1, [Landroid/content/Context;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    invoke-virtual {v0, v1}, Lucu082/gfVIM4/ayVf83$1;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void
.end method
