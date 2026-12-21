.class LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->iLKWp9()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

.field final synthetic val$vp_3:Landroidx/viewpager/widget/ViewPager;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;Landroidx/viewpager/widget/ViewPager;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$1;->val$vp_3:Landroidx/viewpager/widget/ViewPager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTabReselect(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onTabSelect(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$1;->val$vp_3:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    return-void
.end method
