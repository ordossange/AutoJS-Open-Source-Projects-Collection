.class public LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;
.super Landroidx/appcompat/app/AppCompatActivity;


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/uVtpm0;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/vRxXZ1;",
            ">;"
        }
    .end annotation
.end field

.field private rcv:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->list:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c0049

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->setContentView(I)V

    const p1, 0x7f090407

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->rcv:Landroidx/recyclerview/widget/RecyclerView;

    const/4 p1, 0x0

    :goto_1
    const/16 v0, 0x14

    if-ge p1, v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->list:Ljava/util/List;

    new-instance v1, LvUK9P3/vj/teUXU7/uGmoy8/vRxXZ1;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "DDI7"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, LvUK9P3/vj/teUXU7/uGmoy8/vRxXZ1;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_1
    new-instance p1, LvUK9P3/vj/teUXU7/nrbxh9/uVtpm0;

    const v0, 0x7f0c010f

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->list:Ljava/util/List;

    invoke-direct {p1, v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/uVtpm0;-><init>(ILjava/util/List;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/uVtpm0;

    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {p1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->rcv:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->rcv:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/uVtpm0;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;->rcv:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7$1;-><init>(LvUK9P3/vj/teUXU7/ui/ehi0B9/t4Zzp7;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addOnItemTouchListener(Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;)V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, Landroidx/appcompat/app/AppCompatActivity;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
