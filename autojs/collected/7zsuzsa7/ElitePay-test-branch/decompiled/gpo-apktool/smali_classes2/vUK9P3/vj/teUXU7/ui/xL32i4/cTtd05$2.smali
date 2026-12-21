.class LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->onEvent(LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

.field final synthetic val$skipDialog:LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;->val$skipDialog:LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;->val$skipDialog:LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "DDevN"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method
