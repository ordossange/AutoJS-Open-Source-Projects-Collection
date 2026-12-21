.class public Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;
.super Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;
.source "PDFPagerAdapter.java"

# interfaces
.implements Luk/co/senab/photoview/PhotoViewAttacher$OnMatrixChangedListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_SCALE:F = 1.0f


# instance fields
.field attachers:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/ref/WeakReference<",
            "Luk/co/senab/photoview/PhotoViewAttacher;",
            ">;>;"
        }
    .end annotation
.end field

.field pageClickListener:Landroid/view/View$OnClickListener;

.field scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 44
    :goto_0
    invoke-direct {p0, p1, p2}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 40
    new-instance p1, Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    invoke-direct {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;-><init>()V

    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    .line 41
    new-instance p1, Les/voghdev/pdfviewpager/library/util/EmptyClickListener;

    invoke-direct {p1}, Les/voghdev/pdfviewpager/library/util/EmptyClickListener;-><init>()V

    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->pageClickListener:Landroid/view/View$OnClickListener;

    .line 45
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->attachers:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 85
    :goto_0
    invoke-super {p0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->close()V

    .line 86
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->attachers:Landroid/util/SparseArray;

    if-eqz v0, :cond_1

    .line 87
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    const/4 v0, 0x0

    .line 88
    iput-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->attachers:Landroid/util/SparseArray;

    :cond_1
    return-void
.end method

.method public instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 51
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->inflater:Landroid/view/LayoutInflater;

    sget v1, Les/voghdev/pdfviewpager/library/R$layout;->view_pdf_page:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 52
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->imageView:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    .line 54
    iget-object v3, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    if-eqz v3, :cond_2

    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->getCount()I

    move-result v3

    if-ge v3, p2, :cond_1

    goto :goto_1

    .line 58
    :cond_1
    iget-object v3, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    invoke-virtual {p0, v3, p2}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->getPDFPage(Landroid/graphics/pdf/PdfRenderer;I)Landroid/graphics/pdf/PdfRenderer$Page;

    move-result-object v3

    .line 60
    iget-object v4, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->bitmapContainer:Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;

    invoke-interface {v4, p2}, Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;->get(I)Landroid/graphics/Bitmap;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x1

    .line 61
    invoke-virtual {v3, v4, v5, v5, v6}, Landroid/graphics/pdf/PdfRenderer$Page;->render(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Matrix;I)V

    .line 62
    invoke-virtual {v3}, Landroid/graphics/pdf/PdfRenderer$Page;->close()V

    .line 64
    new-instance v3, Luk/co/senab/photoview/PhotoViewAttacher;

    invoke-direct {v3, v1}, Luk/co/senab/photoview/PhotoViewAttacher;-><init>(Landroid/widget/ImageView;)V

    .line 65
    iget-object v5, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    invoke-virtual {v5}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getScale()F

    move-result v5

    iget-object v7, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    invoke-virtual {v7}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getCenterX()F

    move-result v7

    iget-object v8, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    invoke-virtual {v8}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getCenterY()F

    move-result v8

    invoke-virtual {v3, v5, v7, v8, v6}, Luk/co/senab/photoview/PhotoViewAttacher;->setScale(FFFZ)V

    .line 66
    invoke-virtual {v3, p0}, Luk/co/senab/photoview/PhotoViewAttacher;->setOnMatrixChangeListener(Luk/co/senab/photoview/PhotoViewAttacher$OnMatrixChangedListener;)V

    .line 68
    iget-object v5, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->attachers:Landroid/util/SparseArray;

    new-instance v6, Ljava/lang/ref/WeakReference;

    invoke-direct {v6, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v5, p2, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 70
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 71
    new-instance p2, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$1;

    invoke-direct {p2, p0}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$1;-><init>(Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;)V

    invoke-virtual {v3, p2}, Luk/co/senab/photoview/PhotoViewAttacher;->setOnPhotoTapListener(Luk/co/senab/photoview/PhotoViewAttacher$OnPhotoTapListener;)V

    .line 77
    invoke-virtual {v3}, Luk/co/senab/photoview/PhotoViewAttacher;->update()V

    .line 78
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, v0, v2}, Landroidx/viewpager/widget/ViewPager;->addView(Landroid/view/View;I)V

    :cond_2
    :goto_1
    return-object v0
.end method

.method public onMatrixChanged(Landroid/graphics/RectF;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 94
    :goto_0
    iget-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->scale:Les/voghdev/pdfviewpager/library/adapter/PdfScale;

    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->getScale()F

    return-void
.end method
