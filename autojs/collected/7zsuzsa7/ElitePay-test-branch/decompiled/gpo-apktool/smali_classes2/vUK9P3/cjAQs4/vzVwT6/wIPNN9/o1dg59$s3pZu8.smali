.class final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;
.super Landroid/content/BroadcastReceiver;
.source "InactivityTimer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "s3pZu8"
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;


# direct methods
.method private constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 98
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 98
    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)V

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

    .line 101
    :goto_0
    const-string p1, "DDxW"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 103
    const-string p1, "DDxU"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, -0x1

    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    if-gtz p1, :cond_1

    .line 106
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-virtual {p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->onActivity()V

    goto :goto_1

    .line 108
    :cond_1
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$s3pZu8;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-static {p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->access$200(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)V

    :cond_2
    :goto_1
    return-void
.end method
