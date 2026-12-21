.class Lucu082/mj6HR6/wWWnb5$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lucu082/mj6HR6/wWWnb5;->yyjT04(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$intent:Landroid/content/Intent;


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/content/Intent;)V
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
    iput-object p1, p0, Lucu082/mj6HR6/wWWnb5$1;->val$context:Landroid/content/Context;

    iput-object p2, p0, Lucu082/mj6HR6/wWWnb5$1;->val$intent:Landroid/content/Intent;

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
    nop

    iget-object v0, p0, Lucu082/mj6HR6/wWWnb5$1;->val$context:Landroid/content/Context;

    iget-object v1, p0, Lucu082/mj6HR6/wWWnb5$1;->val$intent:Landroid/content/Intent;

    const-string v2, "Dn9n"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0, v1}, Lucu082/mj6HR6/wWWnb5;->yyjT04(Ljava/lang/String;Landroid/content/Context;Landroid/content/Intent;)V

    nop

    iget-object v0, p0, Lucu082/mj6HR6/wWWnb5$1;->val$context:Landroid/content/Context;

    iget-object v1, p0, Lucu082/mj6HR6/wWWnb5$1;->val$intent:Landroid/content/Intent;

    const-string v2, "Dn9D"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0, v1}, Lucu082/mj6HR6/wWWnb5;->yyjT04(Ljava/lang/String;Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method
