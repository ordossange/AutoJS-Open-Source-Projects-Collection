.class LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;
.super Landroidx/fragment/app/FragmentPagerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "w6nQU5"
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;Landroidx/fragment/app/FragmentManager;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    invoke-direct {p0, p2}, Landroidx/fragment/app/FragmentPagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;)V

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public getItem(I)Landroidx/fragment/app/Fragment;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/Fragment;

    return-object p1
.end method

.method public getPageTitle(I)Ljava/lang/CharSequence;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$w6nQU5;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)[Ljava/lang/String;

    move-result-object v0

    aget-object p1, v0, p1

    return-object p1
.end method
