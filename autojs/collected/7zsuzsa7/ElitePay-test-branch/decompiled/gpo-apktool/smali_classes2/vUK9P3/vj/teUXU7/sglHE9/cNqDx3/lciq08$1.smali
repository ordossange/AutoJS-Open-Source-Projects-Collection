.class LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;
.super LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;->getInBoxList(Ljava/lang/String;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2<",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;-><init>()V

    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onError(Ljava/lang/Throwable;)V

    const-string p1, "DnNnY"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "DnNnE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$sfmdS7;

    move-result-object p1

    if-eqz p1, :cond_1

    const-string p1, "DnNnA"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$sfmdS7;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$sfmdS7;->getMessageFail()V

    :cond_1
    return-void
.end method

.method public onFinish()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onFinish()V

    const-string v0, "DnNn6"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DnNn5"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;->onSuccess(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86;)V

    return-void
.end method

.method public onSuccess(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DnNn9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DnNnr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$sfmdS7;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v0, "DnNnX"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$1;->this$0:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;->access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$sfmdS7;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lciq08$sfmdS7;->getMessageSuccessful(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86;)V

    :cond_1
    return-void
.end method
