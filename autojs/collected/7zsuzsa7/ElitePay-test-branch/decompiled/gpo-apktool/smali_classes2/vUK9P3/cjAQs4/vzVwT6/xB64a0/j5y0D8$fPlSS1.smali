.class final LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;
.super Landroid/os/AsyncTask;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "fPlSS1"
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
.field final synthetic this$0:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;


# direct methods
.method private constructor <init>(LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;->this$0:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;-><init>(LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;)V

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
    const-wide/16 v0, 0x3e8

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8$fPlSS1;->this$0:LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;

    invoke-virtual {p1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/j5y0D8;->start()V

    const/4 p1, 0x0

    return-object p1
.end method
