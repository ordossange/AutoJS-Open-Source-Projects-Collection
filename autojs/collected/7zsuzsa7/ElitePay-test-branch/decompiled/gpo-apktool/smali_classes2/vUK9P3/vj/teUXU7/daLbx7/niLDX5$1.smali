.class LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->initEvent()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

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
    if-eqz p1, :cond_3

    invoke-interface {p1}, Landroid/text/Editable;->length()I

    move-result v0

    if-lez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$000(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)Landroid/widget/EditText;

    move-result-object v0

    const-string v1, "DDLk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x6

    if-ge v0, v2, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "DDLg"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v3, "DDLd"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lt v0, v2, :cond_1

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$102(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;Ljava/util/List;)Ljava/util/List;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-le p1, v2, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)Ljava/util/List;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->access$200(LvUK9P3/vj/teUXU7/daLbx7/niLDX5;)V

    :cond_3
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
