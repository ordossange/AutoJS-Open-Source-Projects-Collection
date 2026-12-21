.class public abstract LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;
.super Ljava/lang/Object;

# interfaces
.implements Lio/reactivex/Observer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lio/reactivex/Observer<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private mDialog:LvUK9P3/x7n5I1/bWqvP0/ieuHR3/kOZnw1;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "non"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/lGjyC5;->e(Ljava/lang/String;Ljava/lang/String;)V

    instance-of v0, p1, Lretrofit2/HttpException;

    if-eqz v0, :cond_3

    check-cast p1, Lretrofit2/HttpException;

    invoke-virtual {p1}, Lretrofit2/HttpException;->code()I

    move-result v0

    const/16 v1, 0x1ad

    if-ne v0, v1, :cond_1

    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->TOO_MANY_ATTEMPT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p1}, Lretrofit2/HttpException;->message()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_1
    invoke-virtual {p1}, Lretrofit2/HttpException;->code()I

    move-result v0

    const/16 v1, 0x193

    if-ne v0, v1, :cond_2

    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->FORBIDDEN_ACCESS:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p1}, Lretrofit2/HttpException;->message()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_2
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->BAD_NETWORK:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p1}, Lretrofit2/HttpException;->message()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_3
    instance-of v0, p1, Ljava/net/ConnectException;

    const/4 v1, 0x0

    if-nez v0, :cond_c

    instance-of v0, p1, Ljava/net/UnknownHostException;

    if-eqz v0, :cond_4

    goto/16 :goto_2

    :cond_4
    instance-of v0, p1, Ljava/io/InterruptedIOException;

    if-eqz v0, :cond_5

    sget-object p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_TIMEOUT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p0, p1, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_5
    instance-of v0, p1, Lcom/google/gson/JsonParseException;

    if-nez v0, :cond_b

    instance-of v0, p1, Lorg/json/JSONException;

    if-nez v0, :cond_b

    instance-of v0, p1, Ljava/text/ParseException;

    if-eqz v0, :cond_6

    goto :goto_1

    :cond_6
    instance-of v0, p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    if-eqz v0, :cond_9

    move-object v0, p1

    check-cast v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getCode()Ljava/lang/String;

    move-result-object v1

    const-string v2, "noD"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    return-void

    :cond_7
    const-string v1, "no7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;->getCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeAllActivity()V

    new-instance p1, Landroid/content/Intent;

    const-string v0, "no8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v0, 0x10000000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const-string v0, "noe"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/hDp6U6;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onFail(Ljava/lang/String;)V

    goto :goto_3

    :cond_9
    instance-of v0, p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/gLHR44;

    if-eqz v0, :cond_a

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onFail(Ljava/lang/String;)V

    goto :goto_3

    :cond_a
    sget-object p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->UNKNOWN_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p0, p1, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    goto :goto_3

    :cond_b
    :goto_1
    sget-object p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->PARSE_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p0, p1, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    goto :goto_3

    :cond_c
    :goto_2
    sget-object p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {p0, p1, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V

    :goto_3
    invoke-virtual {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onFinish()V

    return-void
.end method

.method public onException(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$string;->parse_error:I

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(I)V

    goto :goto_1

    :pswitch_1
    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$string;->forbidden_access:I

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(I)V

    :try_start_0
    new-instance p1, Landroid/content/Intent;

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/hDp6U6;->getContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "vUK9P3.vj.teUXU7.ui.xL32i4.WelcomeActivity"

    invoke-static {v0}, Lucu082/hLCCf3/fsTFw1;->uHXDQ6(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p2, "isForbiddenAccess"

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const p2, 0x10008000

    invoke-virtual {p1, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/hDp6U6;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :pswitch_2
    invoke-static {p2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :pswitch_3
    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$string;->bad_network:I

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(I)V

    goto :goto_1

    :pswitch_4
    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$string;->connect_timeout:I

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(I)V

    goto :goto_1

    :pswitch_5
    sget p1, LvUK9P3/x7n5I1/bWqvP0/R$string;->connect_error:I

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(I)V

    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onFail(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nom"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "noI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public onFinish()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;->onFinish()V

    return-void

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public onSubscribe(Lio/reactivex/disposables/Disposable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public abstract onSuccess(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
