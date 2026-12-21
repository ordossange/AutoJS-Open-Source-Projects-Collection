.class LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    iget-object v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->rlRoot:Landroid/widget/RelativeLayout;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->cBZrl1(Landroid/app/Activity;Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;

    const-string v0, "DDelF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method
