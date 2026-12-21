.class public interface abstract Lasg_com/android/apksig/util/RunnablesExecutor;
.super Ljava/lang/Object;
.source "RunnablesExecutor.java"


# static fields
.field public static final MULTI_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

.field public static final SINGLE_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 27
    new-instance v0, Lasg_com/android/apksig/util/RunnablesExecutor$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Lasg_com/android/apksig/util/RunnablesExecutor$$ExternalSyntheticLambda0;-><init>()V

    sput-object v0, Lasg_com/android/apksig/util/RunnablesExecutor;->SINGLE_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    .line 29
    new-instance v0, Lasg_com/android/apksig/util/RunnablesExecutor$1;

    invoke-direct {v0}, Lasg_com/android/apksig/util/RunnablesExecutor$1;-><init>()V

    sput-object v0, Lasg_com/android/apksig/util/RunnablesExecutor;->MULTI_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    return-void
.end method


# virtual methods
.method public abstract execute(Lasg_com/android/apksig/util/RunnablesProvider;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "provider"
        }
    .end annotation
.end method
