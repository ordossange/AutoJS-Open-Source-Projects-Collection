.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->tZwKM9(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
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
.method public onProgress(JJZ)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide/16 v0, 0x64

    mul-long/2addr v0, p1

    div-long/2addr v0, p3

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "nC7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nC8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->access$000()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->access$100()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->setBytesRead(J)V

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->access$100()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    move-result-object p1

    invoke-virtual {p1, p3, p4}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->setContentLength(J)V

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->access$100()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    move-result-object p1

    invoke-virtual {p1, p5}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->setDone(Z)V

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->access$000()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

    move-result-object p1

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->access$100()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;->sendMessage(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;)V

    return-void
.end method
