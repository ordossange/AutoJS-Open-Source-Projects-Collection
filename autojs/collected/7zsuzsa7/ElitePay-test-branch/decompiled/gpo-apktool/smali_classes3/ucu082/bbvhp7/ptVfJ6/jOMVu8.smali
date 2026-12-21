.class public Lucu082/bbvhp7/ptVfJ6/jOMVu8;
.super Ljava/lang/Object;


# static fields
.field private static final activitiesCountLock:Ljava/lang/Object;

.field private static currentActivitiesCount:I

.field private static shouldFinishActivities:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    sput-boolean v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->shouldFinishActivities:Z

    sput v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->currentActivitiesCount:I

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->activitiesCountLock:Ljava/lang/Object;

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

.method public static iA7Gh5()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->activitiesCountLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->currentActivitiesCount:I

    const/4 v2, 0x1

    if-gt v1, v2, :cond_1

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v1

    invoke-static {v1}, Landroid/os/Process;->killProcess(I)V

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method private static nu4vH4()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->get()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    const v2, 0x14008000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    return-void
.end method

.method public static onActivityCreate()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->activitiesCountLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->currentActivitiesCount:I

    add-int/lit8 v1, v1, 0x1

    sput v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->currentActivitiesCount:I

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static tQ5zH3(Landroid/app/Activity;Ljava/lang/Boolean;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->xvsnp9()V

    invoke-static {p0}, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->wS2jA6(Landroid/app/Activity;)V

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/xl0hF7;->lqUQa9()V

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->nu4vH4()V

    goto :goto_1

    :cond_1
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->iA7Gh5()V

    :goto_1
    return-void
.end method

.method public static uqYza5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->activitiesCountLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->currentActivitiesCount:I

    add-int/lit8 v1, v1, -0x1

    sput v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->currentActivitiesCount:I

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static vf0vm7(Landroid/app/Activity;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->activitiesCountLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->shouldFinishActivities:Z

    if-eqz v1, :cond_1

    invoke-static {p0}, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->wS2jA6(Landroid/app/Activity;)V

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->iA7Gh5()V

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method private static wS2jA6(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p0, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    :cond_1
    return-void
.end method

.method private static xvsnp9()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->activitiesCountLock:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    sput-boolean v1, Lucu082/bbvhp7/ptVfJ6/jOMVu8;->shouldFinishActivities:Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
