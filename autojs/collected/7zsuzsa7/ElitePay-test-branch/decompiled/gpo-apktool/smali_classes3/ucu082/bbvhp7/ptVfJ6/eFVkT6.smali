.class public Lucu082/bbvhp7/ptVfJ6/eFVkT6;
.super Ljava/lang/Object;


# static fields
.field private static final contextLock:Ljava/util/concurrent/locks/ReentrantLock;

.field private static final contextSetCallbackList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lucu082/bbvhp7/ptVfJ6/dyx6d4;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile sContext:Landroid/content/Context;


# direct methods
.method static bridge synthetic -$$iiRPU3$aWQWH7()Ljava/util/concurrent/locks/ReentrantLock;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextLock:Ljava/util/concurrent/locks/ReentrantLock;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$h1FcY8()Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextSetCallbackList:Ljava/util/List;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$vvVCb3()Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->sContext:Landroid/content/Context;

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
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextSetCallbackList:Ljava/util/List;

    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    sput-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextLock:Ljava/util/concurrent/locks/ReentrantLock;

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

.method private static bUMoy0()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextSetCallbackList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lucu082/bbvhp7/ptVfJ6/dyx6d4;

    invoke-interface {v1}, Lucu082/bbvhp7/ptVfJ6/dyx6d4;->onContextSet()V

    goto :goto_1

    :cond_1
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextSetCallbackList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public static get()Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->sContext:Landroid/content/Context;

    return-object v0
.end method

.method public static jqLBX9(Lucu082/bbvhp7/ptVfJ6/dyx6d4;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;

    invoke-direct {v1, p0}, Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;-><init>(Lucu082/bbvhp7/ptVfJ6/dyx6d4;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static set(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextLock:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    sget-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->sContext:Landroid/content/Context;

    if-eqz v0, :cond_1

    sget-object p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextLock:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void

    :cond_1
    if-nez p0, :cond_2

    sget-object p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextLock:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void

    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_3

    sput-object p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->sContext:Landroid/content/Context;

    goto :goto_1

    :cond_3
    sput-object v0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->sContext:Landroid/content/Context;

    :goto_1
    sget-object p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->contextLock:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->bUMoy0()V

    return-void
.end method
