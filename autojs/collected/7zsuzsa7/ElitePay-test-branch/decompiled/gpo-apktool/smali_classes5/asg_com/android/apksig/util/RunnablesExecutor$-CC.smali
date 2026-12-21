.class public final synthetic Lasg_com/android/apksig/util/RunnablesExecutor$-CC;
.super Ljava/lang/Object;
.source "RunnablesExecutor.java"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lasg_com/android/apksig/util/RunnablesExecutor;->SINGLE_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    return-void
.end method

.method public static synthetic lambda$static$0(Lasg_com/android/apksig/util/RunnablesProvider;)V
    .locals 0

    .line 27
    invoke-interface {p0}, Lasg_com/android/apksig/util/RunnablesProvider;->createRunnable()Ljava/lang/Runnable;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void
.end method
