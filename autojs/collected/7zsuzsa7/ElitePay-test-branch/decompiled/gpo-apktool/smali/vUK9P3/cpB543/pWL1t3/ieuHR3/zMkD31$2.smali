.class LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    const-string v0, "nz9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->access$000(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const-string v2, "nzr"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0, v1}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->access$000(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)Landroid/content/Context;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    const/16 v1, 0x3ebd

    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->dismiss()V

    return-void
.end method
