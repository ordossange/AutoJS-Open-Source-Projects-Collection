.class LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->ij6Gy9()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "DDeGQ"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    const/4 p4, 0x2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p2

    sub-int/2addr p2, v1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    sub-int/2addr p2, v2

    if-le p2, p4, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, p3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    add-int/lit8 p1, p1, 0x3

    invoke-virtual {p2, v0, p1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p2, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    invoke-virtual {p2, v2}, Landroid/widget/EditText;->setSelection(I)V

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const-string v2, "DDeGF"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz p2, :cond_2

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p2, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p2, p4}, Landroid/widget/EditText;->setSelection(I)V

    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    if-le p2, v1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v1, p4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-interface {p1, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1, v1}, Landroid/widget/EditText;->setSelection(I)V

    :cond_3
    return-void
.end method
