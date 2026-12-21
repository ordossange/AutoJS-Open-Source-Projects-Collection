.class LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;
.super Ljava/util/TimerTask;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/zOFa35/vx6kA6/qVqlx5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "iwBHZ9"
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;


# direct methods
.method private constructor <init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V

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
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$500(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    move-result-object v0

    new-instance v1, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;

    invoke-direct {v1, p0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;-><init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;)V

    invoke-virtual {v0, v1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
