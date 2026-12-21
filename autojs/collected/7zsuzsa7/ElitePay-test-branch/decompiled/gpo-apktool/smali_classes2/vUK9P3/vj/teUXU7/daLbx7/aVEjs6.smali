.class public LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;
.super Landroid/widget/FrameLayout;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;
    }
.end annotation


# instance fields
.field private keyboardListener:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;

.field private pinList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method private dzBDh8(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0c019d

    invoke-virtual {p1, v0, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    const p1, 0x7f09038e

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f09038f

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090390

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090391

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090392

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090393

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090394

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090395

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090396

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f090397

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f0900f0

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public getPin()Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    :goto_1
    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    const-string v0, "DDLn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900f0

    if-eq p1, v0, :cond_2

    packed-switch p1, :pswitch_data_0

    const-string p1, "DDLD"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_0
    const-string p1, "DDL7"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_1
    const-string p1, "DDL8"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_2
    const-string p1, "DDLe"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_3
    const-string p1, "DDLm"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_4
    const-string p1, "DDLI"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_5
    const-string p1, "DDL0"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_6
    const-string p1, "DDLL"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_7
    const-string p1, "DDLt"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_8
    const-string p1, "DDLx"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :pswitch_9
    const-string p1, "DDL2"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x4

    if-ge v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->keyboardListener:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;->input(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->keyboardListener:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->getPin()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;->inputComlite(Ljava/lang/String;)V

    :cond_1
    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->keyboardListener:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->getPin()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->pinList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p1, v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;->delete(Ljava/lang/String;I)V

    :cond_3
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x7f09038e
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setKeyboardListener(LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->keyboardListener:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;

    return-void
.end method
