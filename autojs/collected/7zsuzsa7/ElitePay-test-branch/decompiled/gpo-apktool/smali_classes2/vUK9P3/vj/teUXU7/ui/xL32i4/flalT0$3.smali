.class LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    iget-object v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->regularFragment:LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/betn39;->getAmount()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$202(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;Ljava/lang/String;)Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;

    const-string v0, "DDeR3"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/flalT0;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
.end method
