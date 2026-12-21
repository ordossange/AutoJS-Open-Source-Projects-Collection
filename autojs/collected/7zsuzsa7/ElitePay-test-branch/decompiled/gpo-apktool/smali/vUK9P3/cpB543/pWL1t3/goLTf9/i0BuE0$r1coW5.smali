.class LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;
.super Landroid/content/BroadcastReceiver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "r1coW5"
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# direct methods
.method private constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    const-string p2, "nGr"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->access$100(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    :cond_1
    return-void
.end method
