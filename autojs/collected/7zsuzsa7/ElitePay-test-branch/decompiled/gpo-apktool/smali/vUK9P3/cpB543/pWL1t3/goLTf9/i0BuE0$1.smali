.class LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onResult(LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    iget-object v0, v0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "nGW"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v2, p1, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;->hasNotch:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-boolean v0, p1, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;->hasNotch:Z

    if-eqz v0, :cond_1

    iget-object p1, p1, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;->notchRects:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Rect;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    iget-object v1, v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "nGU"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_1
    return-void
.end method
