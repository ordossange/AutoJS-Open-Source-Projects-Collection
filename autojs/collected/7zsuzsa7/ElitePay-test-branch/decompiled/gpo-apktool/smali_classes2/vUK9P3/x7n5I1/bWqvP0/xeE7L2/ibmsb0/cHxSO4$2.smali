.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$2;
.super Ljava/lang/Object;

# interfaces
.implements Lio/reactivex/functions/Consumer;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->fz9vf7()Lio/reactivex/functions/Consumer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/functions/Consumer<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;


# direct methods
.method constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$2;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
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
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$2;->accept(Lokhttp3/ResponseBody;)V

    return-void
.end method

.method public accept(Lokhttp3/ResponseBody;)V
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
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$2;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;->onSuccess(Lokhttp3/ResponseBody;)V

    return-void
.end method
