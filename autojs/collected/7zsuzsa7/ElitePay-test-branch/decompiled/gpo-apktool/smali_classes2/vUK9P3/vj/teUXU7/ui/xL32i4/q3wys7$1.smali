.class LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;
.super Ljava/lang/Object;

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;->ggD6V3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/Callback<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;",
            "Lretrofit2/Response<",
            "Lokhttp3/ResponseBody;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lokhttp3/ResponseBody;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;Lokhttp3/ResponseBody;)Z

    move-result p1

    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-static {p1, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;Landroid/content/Context;)V

    goto :goto_1

    :cond_1
    new-instance p1, Lcom/google/gson/Gson;

    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lokhttp3/ResponseBody;

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const-class v0, LvUK9P3/vj/teUXU7/uGmoy8/v8nzi4;

    invoke-virtual {p1, p2, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/v8nzi4;

    const-string p2, "DDeTk"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/v8nzi4;->getCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeAllActivity()V

    new-instance p1, Landroid/content/Intent;

    const-string p2, "DDeTg"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 p2, 0x10000000

    invoke-virtual {p1, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const-string p2, "DDeTd"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-virtual {p2, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_2
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/v8nzi4;->getMsg()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p2, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;->sF5qg6(Ljava/lang/String;Z)V

    :cond_3
    :goto_1
    return-void
.end method
