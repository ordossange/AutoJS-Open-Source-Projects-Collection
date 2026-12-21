.class Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/bbvhp7/ptVfJ6/eFVkT6;->jqLBX9(Lucu082/bbvhp7/ptVfJ6/dyx6d4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$contextSetCallback:Lucu082/bbvhp7/ptVfJ6/dyx6d4;


# direct methods
.method constructor <init>(Lucu082/bbvhp7/ptVfJ6/dyx6d4;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;->val$contextSetCallback:Lucu082/bbvhp7/ptVfJ6/dyx6d4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;->val$contextSetCallback:Lucu082/bbvhp7/ptVfJ6/dyx6d4;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->-$$iiRPU3$aWQWH7()Ljava/util/concurrent/locks/ReentrantLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->-$$iiRPU3$vvVCb3()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->-$$iiRPU3$aWQWH7()Ljava/util/concurrent/locks/ReentrantLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    iget-object v0, p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;->val$contextSetCallback:Lucu082/bbvhp7/ptVfJ6/dyx6d4;

    invoke-interface {v0}, Lucu082/bbvhp7/ptVfJ6/dyx6d4;->onContextSet()V

    return-void

    :cond_2
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->-$$iiRPU3$h1FcY8()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lucu082/bbvhp7/ptVfJ6/eFVkT6$1;->val$contextSetCallback:Lucu082/bbvhp7/ptVfJ6/dyx6d4;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->-$$iiRPU3$aWQWH7()Ljava/util/concurrent/locks/ReentrantLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void
.end method
