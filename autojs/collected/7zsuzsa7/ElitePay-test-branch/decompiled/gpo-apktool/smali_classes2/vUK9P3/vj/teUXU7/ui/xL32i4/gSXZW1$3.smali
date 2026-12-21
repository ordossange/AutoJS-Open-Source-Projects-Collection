.class LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;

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
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1f

    if-lt p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;)Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/gSXZW1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/da1649;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/da1649;->llRoot:Landroid/widget/LinearLayout;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    :goto_1
    return-void
.end method
