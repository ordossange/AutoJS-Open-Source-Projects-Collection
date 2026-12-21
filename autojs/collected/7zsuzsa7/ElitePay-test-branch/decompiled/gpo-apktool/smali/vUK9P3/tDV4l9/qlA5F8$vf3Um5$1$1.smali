.class final LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/CoroutineScope;",
        "",
        "invoke",
        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# instance fields
.field label:I

.field private p$:Lkotlinx/coroutines/CoroutineScope;

.field final synthetic this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;Lkotlin/coroutines/Continuation;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nLnL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;

    iget-object v1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    invoke-direct {v0, v1, p2}, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;-><init>(LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;Lkotlin/coroutines/Continuation;)V

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    iput-object p1, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->p$:Lkotlinx/coroutines/CoroutineScope;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p1

    check-cast p1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;

    sget-object p2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p1, p2}, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    iget v0, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->label:I

    if-nez v0, :cond_2

    instance-of v0, p1, Lkotlin/Result$Failure;

    if-nez v0, :cond_1

    iget-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-static {p1}, LvUK9P3/tDV4l9/qlA5F8;->uMgWR6$b8MGI3$p(LvUK9P3/tDV4l9/qlA5F8;)LvUK9P3/tDV4l9/w8di73/rCbuf4;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v0}, LvUK9P3/tDV4l9/qlA5F8;->getFlash()LvUK9P3/tDV4l9/dYbz07/tK9bD1;

    move-result-object v0

    invoke-interface {p1, v0}, LvUK9P3/tDV4l9/w8di73/rCbuf4;->setFlash(LvUK9P3/tDV4l9/dYbz07/tK9bD1;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-static {p1}, LvUK9P3/tDV4l9/qlA5F8;->uMgWR6$b8MGI3$p(LvUK9P3/tDV4l9/qlA5F8;)LvUK9P3/tDV4l9/w8di73/rCbuf4;

    move-result-object p1

    new-instance v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;

    invoke-direct {v0, p0}, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;-><init>(LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;)V

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, v0}, LvUK9P3/tDV4l9/w8di73/rCbuf4;->capturePhoto(Lkotlin/jvm/functions/Function1;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1

    :cond_1
    check-cast p1, Lkotlin/Result$Failure;

    iget-object p1, p1, Lkotlin/Result$Failure;->exception:Ljava/lang/Throwable;

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "nLnt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
