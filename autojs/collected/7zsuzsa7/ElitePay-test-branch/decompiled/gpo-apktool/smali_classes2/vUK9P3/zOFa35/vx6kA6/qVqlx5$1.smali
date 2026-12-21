.class LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/zOFa35/vx6kA6/qVqlx5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;


# direct methods
.method constructor <init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$300(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    const/4 v0, 0x2

    if-ne p1, v0, :cond_2

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$400(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->pauseCarousel()V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->playCarousel()V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$300(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)I

    :goto_1
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$1;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0, p1}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$302(LvUK9P3/zOFa35/vx6kA6/qVqlx5;I)I

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
