.class Lucu082/bbvhp7/ptVfJ6/yUUEw2$5;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/bbvhp7/ptVfJ6/yUUEw2;->voZX48(Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$exitToast:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;


# direct methods
.method constructor <init>(Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;)V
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
    iput-object p1, p0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$5;->val$exitToast:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;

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
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/eFVkT6;->get()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$5;->val$exitToast:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;

    iget-boolean v1, v1, Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;->i1j2k3l4m5n6o7p8q9r0:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v0, v1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->-$$iiRPU3$fIilX3(Landroid/content/Context;Ljava/lang/Boolean;)V

    return-void
.end method
