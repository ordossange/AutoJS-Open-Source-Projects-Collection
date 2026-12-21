.class LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    iget-object v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/xoBFS2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/xoBFS2;->etPhone:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;Ljava/lang/String;)Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/16 v0, 0xb

    if-ne p1, v0, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeKG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/bMA5k6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/xoBFS2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/xoBFS2;->errorTip:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_1
    return-void
.end method
