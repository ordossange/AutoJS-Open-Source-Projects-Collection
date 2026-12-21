.class LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->y8C7l1(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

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
    if-nez p1, :cond_4

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-boolean p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->updataDialog:LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;

    const/4 v0, 0x0

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->dialog:Landroid/app/Dialog;

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Z)V

    return-void

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->dialog:Landroid/app/Dialog;

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->dialog:Landroid/app/Dialog;

    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Z)V

    :cond_2
    return-void

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->updataDialog:LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;

    if-eqz p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->updataDialog:LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/gRKF69;->isShowing()Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Z)V

    :cond_4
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
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget v1, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselCurrentPosition:I

    iput v1, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselPreviousPosition:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$7;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iput p1, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselCurrentPosition:I

    return-void
.end method
