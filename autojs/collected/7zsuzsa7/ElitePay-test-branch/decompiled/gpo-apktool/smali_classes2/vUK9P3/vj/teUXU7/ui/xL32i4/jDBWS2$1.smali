.class LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->hIR1H9()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;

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
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_2

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;

    const-string v0, "DDeI9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;Ljava/lang/String;)Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/sFbEI4;->sukiPhoto:Landroid/widget/ImageView;

    const v0, 0x7f070206

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_1
    return-void
.end method
