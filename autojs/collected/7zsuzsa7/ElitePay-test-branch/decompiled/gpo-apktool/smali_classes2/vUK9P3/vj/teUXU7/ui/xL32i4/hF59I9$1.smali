.class LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;
.super Ljava/lang/Object;

# interfaces
.implements Lio/reactivex/functions/Consumer;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/functions/Consumer<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Long;)V
    .locals 4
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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pg8HH2;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-static {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-static {v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pg8HH2;->reqValidateBarcode(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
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
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9$1;->accept(Ljava/lang/Long;)V

    return-void
.end method
