.class LvUK9P3/jdgkU8/nBQvf8/xseR50$2;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/jdgkU8/nBQvf8/xseR50;->setYear(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

.field final synthetic val$year:I


# direct methods
.method constructor <init>(LvUK9P3/jdgkU8/nBQvf8/xseR50;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iput p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;->val$year:I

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
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object v0, v0, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    iget v1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;->val$year:I

    invoke-virtual {v0, v1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->getPositionForYear(I)I

    move-result v0

    if-ltz v0, :cond_1

    iget-object v1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$2;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    invoke-virtual {v1, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setSelectionCentered(I)V

    :cond_1
    return-void
.end method
