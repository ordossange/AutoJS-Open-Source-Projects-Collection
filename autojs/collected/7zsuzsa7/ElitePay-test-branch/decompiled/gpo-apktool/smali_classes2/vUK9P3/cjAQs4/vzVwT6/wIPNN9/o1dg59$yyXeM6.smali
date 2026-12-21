.class final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;
.super Landroid/os/AsyncTask;
.source "InactivityTimer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "yyXeM6"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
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

    .line 118
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 118
    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)V

    return-void
.end method


# virtual methods
.method protected varargs doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide/32 v0, 0x493e0

    .line 123
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 124
    invoke-static {}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->access$300()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Finishing activity due to inactivity"

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59$yyXeM6;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    invoke-static {p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->access$400(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 p1, 0x0

    return-object p1
.end method
