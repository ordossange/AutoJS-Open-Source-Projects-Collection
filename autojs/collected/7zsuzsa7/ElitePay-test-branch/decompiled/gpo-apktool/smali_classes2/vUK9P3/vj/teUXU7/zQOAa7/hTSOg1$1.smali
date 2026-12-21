.class LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->cBZrl1(Landroid/app/Activity;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$h:I

.field final synthetic val$ll:Landroid/view/View;

.field final synthetic val$width:I


# direct methods
.method constructor <init>(Landroid/view/View;IILandroid/app/Activity;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$ll:Landroid/view/View;

    iput p2, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$width:I

    iput p3, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$h:I

    iput-object p4, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$activity:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$ll:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getDrawingCache()Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_1

    iget v0, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$width:I

    iget v1, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$h:I

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    new-instance v1, Landroid/graphics/Canvas;

    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$ll:Landroid/view/View;

    iget v3, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$width:I

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v3

    iget v5, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$h:I

    invoke-static {v5, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v4

    invoke-virtual {v2, v3, v4}, Landroid/view/View;->measure(II)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$ll:Landroid/view/View;

    iget v3, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$width:I

    iget v4, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$h:I

    const/4 v5, 0x0

    invoke-virtual {v2, v5, v5, v3, v4}, Landroid/view/View;->layout(IIII)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$ll:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DD0Dv"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$activity:Landroid/app/Activity;

    invoke-static {v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hgtUA2(Landroid/graphics/Bitmap;Ljava/lang/String;Landroid/app/Activity;)Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1$1;->val$ll:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->destroyDrawingCache()V

    return-void
.end method
