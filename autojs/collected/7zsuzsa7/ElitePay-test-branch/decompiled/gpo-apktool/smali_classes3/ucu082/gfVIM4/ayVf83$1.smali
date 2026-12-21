.class Lucu082/gfVIM4/ayVf83$1;
.super Landroid/os/AsyncTask;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/gfVIM4/ayVf83;->register(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Landroid/content/Context;",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method


# virtual methods
.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, [Landroid/content/Context;

    invoke-virtual {p0, p1}, Lucu082/gfVIM4/ayVf83$1;->doInBackground([Landroid/content/Context;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method

.method protected varargs doInBackground([Landroid/content/Context;)Ljava/lang/Void;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    aget-object p1, p1, v0

    const-string v0, "DnrH"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/SensorManager;

    invoke-static {p1}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$qXJzv2(Landroid/hardware/SensorManager;)V

    invoke-static {}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$j1ecz7()Landroid/hardware/SensorManager;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object p1

    invoke-static {p1}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$qvWmN9(Landroid/hardware/Sensor;)V

    invoke-static {}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$tm5Yw4()Landroid/hardware/Sensor;

    move-result-object p1

    if-eqz p1, :cond_1

    new-instance p1, Lucu082/gfVIM4/ayVf83$1$1;

    invoke-direct {p1, p0}, Lucu082/gfVIM4/ayVf83$1$1;-><init>(Lucu082/gfVIM4/ayVf83$1;)V

    invoke-static {p1}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$msMfd2(Landroid/hardware/SensorEventListener;)V

    invoke-static {}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$j1ecz7()Landroid/hardware/SensorManager;

    move-result-object p1

    invoke-static {}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$aGevZ5()Landroid/hardware/SensorEventListener;

    move-result-object v1

    invoke-static {}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$tm5Yw4()Landroid/hardware/Sensor;

    move-result-object v2

    const/4 v3, 0x3

    invoke-virtual {p1, v1, v2, v3}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    invoke-static {}, Lucu082/gfVIM4/ayVf83;->-$$iiRPU3$ifQYc5()Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    :try_start_0
    sput-boolean v0, Lucu082/gfVIM4/ayVf83;->isRegistered:Z

    monitor-exit p1

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method
