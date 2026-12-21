.class LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;I)I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDevU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDevf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9;->isCustom()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9;->getResLoadProviders()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    new-instance v1, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9$tLHcX1;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->setData(Ljava/util/List;Z)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/gudJi0;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/fAHcM0$iClAe9;->getResLoadProviders()Ljava/util/List;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->setData(Ljava/util/List;Z)V

    :goto_1
    return-void
.end method
