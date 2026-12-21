.class LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;

    iget-object p2, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/yHuGx9;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/yHuGx9;->rbYes:Landroid/widget/RadioButton;

    const v0, 0x7f070219

    invoke-static {p1, v0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;ILandroid/widget/RadioButton;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;

    iget-object p2, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/yHuGx9;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/yHuGx9;->rbYes:Landroid/widget/RadioButton;

    const v0, 0x7f0701dd

    invoke-static {p1, v0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;ILandroid/widget/RadioButton;)V

    :goto_1
    return-void
.end method
