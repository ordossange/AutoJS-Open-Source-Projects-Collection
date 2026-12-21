.class Lucu082/bbvhp7/ptVfJ6/yUUEw2$4;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/bbvhp7/ptVfJ6/yUUEw2;->mIoUo2(Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$message:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;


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
    iput-object p1, p0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$4;->val$message:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->-$$iiRPU3$gK2GX7()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$4;->val$message:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;

    iget-boolean v0, v0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;->y1z2a3b4c5d6e7f8g9h0:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$4;->val$message:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;

    invoke-static {v0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->-$$iiRPU3$hcrfL5(Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;)V

    goto :goto_1

    :cond_2
    :try_start_0
    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->-$$iiRPU3$w0QET2()Ljava/util/Stack;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Stack;->size()I

    move-result v0

    const-string v1, "set_toast_stack_capacity"

    const/16 v2, 0x14

    invoke-static {v1, v2}, Lucu082/bbvhp7/zQOAa7/o30I09;->getInt(Ljava/lang/String;I)I

    move-result v1

    if-gt v0, v1, :cond_3

    iget-object v0, p0, Lucu082/bbvhp7/ptVfJ6/yUUEw2$4;->val$message:Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;

    invoke-static {v0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->-$$iiRPU3$khnxc1(Lucu082/bbvhp7/ptVfJ6/yUUEw2$p6EmZ4;)Landroid/widget/Toast;

    move-result-object v0

    invoke-static {}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->-$$iiRPU3$w0QET2()Ljava/util/Stack;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    goto :goto_1

    :catch_0
    move-exception v0

    :goto_1
    return-void
.end method
