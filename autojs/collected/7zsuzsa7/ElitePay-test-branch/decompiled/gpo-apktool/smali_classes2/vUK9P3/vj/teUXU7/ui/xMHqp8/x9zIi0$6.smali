.class LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/zOFa35/vx6kA6/bbaDz2;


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

.field final synthetic val$items:Ljava/util/List;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;Ljava/util/List;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->val$items:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public setImageForPosition(ILandroid/widget/ImageView;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/fragment/app/FragmentActivity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v1

    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    const/16 v2, 0x7d0

    const/4 v3, 0x0

    const/4 v4, -0x1

    const/high16 v5, 0x41000000    # 8.0f

    const/high16 v6, 0x41c80000    # 25.0f

    if-le v0, v2, :cond_1

    const/high16 v0, 0x43340000    # 180.0f

    mul-float/2addr v0, v1

    float-to-int v0, v0

    mul-float/2addr v6, v1

    float-to-int v2, v6

    mul-float/2addr v1, v5

    float-to-int v1, v1

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v5, v4, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v2, v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselView:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-virtual {v0, v5}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_1
    const/high16 v0, 0x43160000    # 150.0f

    mul-float/2addr v0, v1

    float-to-int v0, v0

    mul-float/2addr v6, v1

    float-to-int v2, v6

    mul-float/2addr v1, v5

    float-to-int v1, v1

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v5, v4, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v2, v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->carouselView:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-virtual {v0, v5}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0;->mContext:Landroid/content/Context;

    invoke-static {v0}, Lcom/bumptech/glide/Glide;->with(Landroid/content/Context;)Lcom/bumptech/glide/RequestManager;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;->val$items:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getDashboardImageFile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/bumptech/glide/RequestManager;->load(Ljava/lang/String;)Lcom/bumptech/glide/RequestBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Lcom/bumptech/glide/RequestBuilder;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/ViewTarget;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;

    invoke-direct {v0, p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/x9zIi0$6;I)V

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
