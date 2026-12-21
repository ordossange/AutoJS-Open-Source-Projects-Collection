.class LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public toggleToOff(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->toggleSwitch(Z)V

    return-void
.end method

.method public toggleToOn(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->toggleSwitch(Z)V

    return-void
.end method
