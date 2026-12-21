.class LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTabReselected(Lcom/google/android/material/tabs/TabLayout$Tab;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v1

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->ivMore:Landroid/widget/ImageView;

    const v1, 0x7f0701b3

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tvMore:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f05008b

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v0

    const v1, 0x7f05003a

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    const/4 v2, 0x0

    iput-boolean v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object v0

    const v2, 0x7f070191

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_1
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object v0

    const v2, 0x7f0701fe

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_2
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result p1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object p1

    const v0, 0x7f070198

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_3
    return-void
.end method

.method public onTabSelected(Lcom/google/android/material/tabs/TabLayout$Tab;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->ivMore:Landroid/widget/ImageView;

    const v1, 0x7f0701b3

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wpq555;->tvMore:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f05008b

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v1

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;I)V

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v0

    const v1, 0x7f05003a

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    const/4 v2, 0x0

    iput-boolean v2, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object v0

    const v2, 0x7f070191

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_1
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object v0

    const v2, 0x7f0701fe

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_2
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result p1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object p1

    const v0, 0x7f070198

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_3
    return-void
.end method

.method public onTabUnselected(Lcom/google/android/material/tabs/TabLayout$Tab;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v0

    const v1, 0x7f05008b

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object v0

    const v2, 0x7f070193

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_1
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object v0

    const v2, 0x7f0701ff

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_2
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->getPosition()I

    move-result p1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/TextView;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;)Landroid/widget/ImageView;

    move-result-object p1

    const v0, 0x7f070199

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_3
    return-void
.end method
