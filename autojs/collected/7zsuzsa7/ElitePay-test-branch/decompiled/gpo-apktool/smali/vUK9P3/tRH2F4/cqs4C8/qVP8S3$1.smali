.class LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->addTab(ILjava/lang/String;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;


# direct methods
.method constructor <init>(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$000(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Landroid/widget/LinearLayout;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->indexOfChild(Landroid/view/View;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_3

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$100(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Landroidx/viewpager/widget/ViewPager;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    move-result v0

    if-eq v0, p1, :cond_2

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$200(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$100(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Landroidx/viewpager/widget/ViewPager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(IZ)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$100(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Landroidx/viewpager/widget/ViewPager;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    :goto_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$300(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$300(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;->onTabSelect(I)V

    goto :goto_2

    :cond_2
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$300(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/qVP8S3;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->access$300(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;->onTabReselect(I)V

    :cond_3
    :goto_2
    return-void
.end method
