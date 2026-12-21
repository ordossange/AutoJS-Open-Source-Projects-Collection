.class public final synthetic LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$$w5EQ72;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/activity/result/ActivityResultCallback;


# instance fields
.field public final synthetic f$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;


# direct methods
.method public synthetic constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$$w5EQ72;->f$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    return-void
.end method


# virtual methods
.method public final onActivityResult(Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$$w5EQ72;->f$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    check-cast p1, Landroidx/activity/result/ActivityResult;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->lambda$new$0$com-vj-gcashperaoutlet-ui-activity-CameraKitActivity(Landroidx/activity/result/ActivityResult;)V

    return-void
.end method
