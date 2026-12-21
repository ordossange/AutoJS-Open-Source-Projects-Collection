.class LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->createDialog()V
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
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-static {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->access$300(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$6;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-interface {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/el9Se0;->onDismiss(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
