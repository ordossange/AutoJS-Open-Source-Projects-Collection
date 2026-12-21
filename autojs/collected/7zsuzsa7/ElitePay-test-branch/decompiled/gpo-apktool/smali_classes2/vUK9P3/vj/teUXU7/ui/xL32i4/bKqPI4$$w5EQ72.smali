.class public final synthetic LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$$w5EQ72;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

.field public final synthetic f$1:I


# direct methods
.method public synthetic constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$$w5EQ72;->f$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    iput p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$$w5EQ72;->f$1:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$$w5EQ72;->f$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4$$w5EQ72;->f$1:I

    invoke-virtual {v0, v1, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;->lambda$reactivateOrDeactivate$0$com-vj-gcashperaoutlet-ui-activity-FrontlinerDetailActivity(ILandroid/view/View;)V

    return-void
.end method
