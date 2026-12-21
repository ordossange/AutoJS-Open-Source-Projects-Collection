.class LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;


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


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/amSBI4;)LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    move-result-object v0

    invoke-virtual {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setCurrentTab(I)V

    return-void
.end method
