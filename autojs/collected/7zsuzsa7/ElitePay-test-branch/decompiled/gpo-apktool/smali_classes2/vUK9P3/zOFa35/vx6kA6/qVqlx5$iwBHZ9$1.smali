.class LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;


# direct methods
.method constructor <init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;->this$1:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;->this$1:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    iget-object v0, v0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$500(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->getCurrentItem()I

    move-result v0

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iget-object v2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;->this$1:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    iget-object v2, v2, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-virtual {v2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getPageCount()I

    move-result v2

    rem-int/2addr v0, v2

    iget-object v2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;->this$1:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    iget-object v2, v2, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v2}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$500(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/xn6Lf2;

    move-result-object v2

    if-nez v0, :cond_2

    iget-object v3, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9$1;->this$1:LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;

    iget-object v3, v3, LvUK9P3/zOFa35/vx6kA6/qVqlx5$iwBHZ9;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v3}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$600(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_1
    invoke-virtual {v2, v0, v1}, LvUK9P3/zOFa35/vx6kA6/xn6Lf2;->setCurrentItem(IZ)V

    return-void
.end method
