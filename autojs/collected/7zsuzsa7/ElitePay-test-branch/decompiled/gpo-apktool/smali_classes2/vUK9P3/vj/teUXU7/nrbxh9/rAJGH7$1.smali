.class LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->onBindViewHolder(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

.field final synthetic val$holder:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->val$holder:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->val$holder:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->getAdapterPosition()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->val$holder:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->getAdapterPosition()I

    move-result v1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$100(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$1;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;->access$000(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$bcK9s1;->updatePhone(Ljava/util/List;)V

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
