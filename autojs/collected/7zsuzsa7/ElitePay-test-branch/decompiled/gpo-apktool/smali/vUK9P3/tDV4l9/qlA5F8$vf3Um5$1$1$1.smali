.class final LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;
.super Lkotlin/jvm/internal/Lambda;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "[B",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "",
        "invoke",
        "([B)V",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, [B

    invoke-virtual {p0, p1}, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;->invoke([B)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke([B)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nLd"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-static {v0}, LvUK9P3/tDV4l9/qlA5F8;->uMgWR6$b8MGI3$p(LvUK9P3/tDV4l9/qlA5F8;)LvUK9P3/tDV4l9/w8di73/rCbuf4;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/tDV4l9/w8di73/rCbuf4;->getCameraHandler()LvUK9P3/tDV4l9/w8di73/eDbGV9;

    move-result-object v0

    new-instance v1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;

    invoke-direct {v1, p0, p1}, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;-><init>(LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;[B)V

    check-cast v1, Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/w8di73/eDbGV9;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
