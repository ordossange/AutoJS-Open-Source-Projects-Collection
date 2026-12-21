.class public Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
.super Ljava/lang/Object;
.source "PDFPagerAdapter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field centerX:F

.field centerY:F

.field context:Landroid/content/Context;

.field offScreenSize:I

.field pageClickListener:Landroid/view/View$OnClickListener;

.field pdfPath:Ljava/lang/String;

.field renderQuality:F

.field scale:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 109
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 102
    const-string v0, ""

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->pdfPath:Ljava/lang/String;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 103
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->scale:F

    const/4 v0, 0x0

    .line 104
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerX:F

    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerY:F

    const/4 v0, 0x1

    .line 105
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->offScreenSize:I

    const/high16 v0, 0x40000000    # 2.0f

    .line 106
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->renderQuality:F

    .line 107
    new-instance v0, Les/voghdev/pdfviewpager/library/util/EmptyClickListener;

    invoke-direct {v0}, Les/voghdev/pdfviewpager/library/util/EmptyClickListener;-><init>()V

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->pageClickListener:Landroid/view/View$OnClickListener;

    .line 110
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public create()Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 158
    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->context:Landroid/content/Context;

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->pdfPath:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 159
    iget-object v1, v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    iget v2, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->scale:F

    invoke-virtual {v1, v2}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->setScale(F)V

    .line 160
    iget-object v1, v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    iget v2, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerX:F

    invoke-virtual {v1, v2}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->setCenterX(F)V

    .line 161
    iget-object v1, v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    iget v2, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerY:F

    invoke-virtual {v1, v2}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->setCenterY(F)V

    .line 162
    iget v1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->offScreenSize:I

    iput v1, v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->offScreenSize:I

    .line 163
    iget v1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->renderQuality:F

    iput v1, v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->renderQuality:F

    .line 164
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->pageClickListener:Landroid/view/View$OnClickListener;

    iput-object v1, v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->pageClickListener:Landroid/view/View$OnClickListener;

    return-object v0
.end method

.method public setCenterX(F)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 126
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerX:F

    return-object p0
.end method

.method public setCenterY(F)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 131
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerY:F

    return-object p0
.end method

.method public setOffScreenSize(I)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 141
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->offScreenSize:I

    return-object p0
.end method

.method public setOnPageClickListener(Landroid/view/View$OnClickListener;)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    .line 152
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->pageClickListener:Landroid/view/View$OnClickListener;

    :cond_1
    return-object p0
.end method

.method public setPdfPath(Ljava/lang/String;)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 146
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->pdfPath:Ljava/lang/String;

    return-object p0
.end method

.method public setRenderQuality(F)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 136
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->renderQuality:F

    return-object p0
.end method

.method public setScale(F)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 114
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->scale:F

    return-object p0
.end method

.method public setScale(Les/voghdev/pdfviewpager/library/adapter/PdfScale;)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 119
    :goto_0
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getScale()F

    move-result v0

    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->scale:F

    .line 120
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getCenterX()F

    move-result v0

    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerX:F

    .line 121
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getCenterY()F

    move-result p1

    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->centerY:F

    return-object p0
.end method
