.class LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;
.super Landroidx/viewpager/widget/PagerAdapter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/zOFa35/vx6kA6/qVqlx5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "dcky73"
.end annotation


# instance fields
.field private mContext:Landroid/content/Context;

.field final synthetic this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;


# direct methods
.method public constructor <init>(LvUK9P3/zOFa35/vx6kA6/qVqlx5;Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-direct {p0}, Landroidx/viewpager/widget/PagerAdapter;-><init>()V

    iput-object p2, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->mContext:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p3, Landroid/view/View;

    invoke-virtual {p1, p3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    return-void
.end method

.method public getCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-virtual {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->getPageCount()I

    move-result v0

    return v0
.end method

.method public instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$100(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v0, Landroid/widget/ImageView;

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object v1, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    iget-object v1, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v1}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$100(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    move-result-object v1

    invoke-interface {v1, p2, v0}, LvUK9P3/zOFa35/vx6kA6/bbaDz2;->setImageForPosition(ILandroid/widget/ImageView;)V

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$200(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/pUyff1;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/zOFa35/vx6kA6/qVqlx5$dcky73;->this$0:LvUK9P3/zOFa35/vx6kA6/qVqlx5;

    invoke-static {v0}, LvUK9P3/zOFa35/vx6kA6/qVqlx5;->access$200(LvUK9P3/zOFa35/vx6kA6/qVqlx5;)LvUK9P3/zOFa35/vx6kA6/pUyff1;

    move-result-object v0

    invoke-interface {v0, p2}, LvUK9P3/zOFa35/vx6kA6/pUyff1;->setViewForPosition(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :goto_1
    return-object v0

    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DnOn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    const-class p2, LvUK9P3/zOFa35/vx6kA6/bbaDz2;

    const-class p2, LvUK9P3/zOFa35/vx6kA6/pUyff1;

    const-string p2, "DnOD"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ne p1, p2, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method
