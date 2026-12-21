.class public LvUK9P3/tRH2F4/cqs4C8/zQOAa7/kwlni0;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static setSize(LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    iput p1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    iput p1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public static show(LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;I)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {p0, v2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setVisibility(I)V

    const-string v3, "nMn"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-gtz p1, :cond_2

    invoke-virtual {p0, v2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setStrokeWidth(I)V

    invoke-virtual {p0, v3}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setText(Ljava/lang/CharSequence;)V

    iget p1, v1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v2, 0x40a00000    # 5.0f

    mul-float/2addr p1, v2

    float-to-int p1, p1

    iput p1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    iget p1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v2

    float-to-int p1, p1

    iput p1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_2

    :cond_2
    iget v4, v1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v5, 0x41900000    # 18.0f

    mul-float/2addr v4, v5

    float-to-int v4, v4

    iput v4, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    if-lez p1, :cond_3

    const/16 v4, 0xa

    if-ge p1, v4, :cond_3

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v1, v5

    float-to-int v1, v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    const/16 v4, 0x9

    const/4 v5, -0x2

    const/high16 v6, 0x40c00000    # 6.0f

    if-le p1, v4, :cond_4

    const/16 v4, 0x64

    if-ge p1, v4, :cond_4

    iput v5, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    iget v4, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v4, v6

    float-to-int v4, v4

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v1, v6

    float-to-int v1, v1

    invoke-virtual {p0, v4, v2, v1, v2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setPadding(IIII)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_4
    iput v5, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    iget p1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v6

    float-to-int p1, p1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v1, v6

    float-to-int v1, v1

    invoke-virtual {p0, p1, v2, v1, v2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setPadding(IIII)V

    const-string p1, "nMD"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :goto_2
    return-void
.end method
