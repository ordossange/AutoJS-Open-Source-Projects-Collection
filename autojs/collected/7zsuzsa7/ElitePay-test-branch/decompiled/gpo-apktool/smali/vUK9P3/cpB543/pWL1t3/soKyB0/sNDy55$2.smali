.class LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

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
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$2;->this$0:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setDragState(I)V

    return-void
.end method
