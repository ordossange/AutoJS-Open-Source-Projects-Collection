.class LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismissImmediately()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;


# direct methods
.method constructor <init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-static {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)Landroid/view/ViewGroup;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$102(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;Z)Z

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-static {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$202(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;Z)Z

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-static {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$3;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-interface {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;->onDismiss(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
