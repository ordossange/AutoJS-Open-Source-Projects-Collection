.class LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;)Landroid/content/Context;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeHT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeHY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kLdE21;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
