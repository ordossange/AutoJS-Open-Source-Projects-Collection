.class LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgOne:Landroid/widget/RadioGroup;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgTwo:Landroid/widget/RadioGroup;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgThree:Landroid/widget/RadioGroup;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/ui/xMHqp8/uBwgS1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/uvrKg9;->rgFour:Landroid/widget/RadioGroup;

    invoke-static {p1, v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->rIVks7(Ljava/lang/String;Landroid/widget/RadioGroup;Landroid/widget/RadioGroup;Landroid/widget/RadioGroup;Landroid/widget/RadioGroup;)V

    :cond_1
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
