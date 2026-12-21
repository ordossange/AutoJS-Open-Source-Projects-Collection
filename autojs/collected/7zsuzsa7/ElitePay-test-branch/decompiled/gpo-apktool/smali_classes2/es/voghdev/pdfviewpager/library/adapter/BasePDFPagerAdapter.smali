.class public Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;
.super Landroidx/viewpager/widget/PagerAdapter;
.source "BasePDFPagerAdapter.java"


# static fields
.field protected static final DEFAULT_OFFSCREENSIZE:I = 0x1

.field protected static final DEFAULT_QUALITY:F = 2.0f

.field protected static final FIRST_PAGE:I


# instance fields
.field bitmapContainer:Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;

.field context:Landroid/content/Context;

.field inflater:Landroid/view/LayoutInflater;

.field protected offScreenSize:I

.field pdfPath:Ljava/lang/String;

.field protected renderQuality:F

.field renderer:Landroid/graphics/pdf/PdfRenderer;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 51
    :goto_0
    invoke-direct {p0}, Landroidx/viewpager/widget/PagerAdapter;-><init>()V

    .line 52
    iput-object p2, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->pdfPath:Ljava/lang/String;

    .line 53
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->context:Landroid/content/Context;

    const/high16 p1, 0x40000000    # 2.0f

    .line 54
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderQuality:F

    const/4 p1, 0x1

    .line 55
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->offScreenSize:I

    .line 57
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 63
    :goto_0
    invoke-direct {p0}, Landroidx/viewpager/widget/PagerAdapter;-><init>()V

    .line 64
    iput-object p2, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->pdfPath:Ljava/lang/String;

    .line 65
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->context:Landroid/content/Context;

    const/high16 p1, 0x40000000    # 2.0f

    .line 66
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderQuality:F

    .line 67
    iput p3, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->offScreenSize:I

    .line 69
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->init()V

    return-void
.end method

.method private extractPdfParamsFromFirstPage(Landroid/graphics/pdf/PdfRenderer;F)Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    .line 86
    invoke-virtual {p0, p1, v0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->getPDFPage(Landroid/graphics/pdf/PdfRenderer;I)Landroid/graphics/pdf/PdfRenderer$Page;

    move-result-object p1

    .line 87
    new-instance v0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;

    invoke-direct {v0}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;-><init>()V

    .line 89
    invoke-virtual {v0, p2}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->setRenderQuality(F)V

    .line 90
    iget v1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->offScreenSize:I

    invoke-virtual {v0, v1}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->setOffScreenSize(I)V

    .line 91
    invoke-virtual {p1}, Landroid/graphics/pdf/PdfRenderer$Page;->getWidth()I

    move-result v1

    int-to-float v1, v1

    mul-float/2addr v1, p2

    float-to-int v1, v1

    invoke-virtual {v0, v1}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->setWidth(I)V

    .line 92
    invoke-virtual {p1}, Landroid/graphics/pdf/PdfRenderer$Page;->getHeight()I

    move-result v1

    int-to-float v1, v1

    mul-float/2addr v1, p2

    float-to-int p2, v1

    invoke-virtual {v0, p2}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->setHeight(I)V

    .line 94
    invoke-virtual {p1}, Landroid/graphics/pdf/PdfRenderer$Page;->close()V

    return-object v0
.end method

.method private isAnAsset(Ljava/lang/String;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 121
    :goto_0
    const-string v0, "/"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method


# virtual methods
.method public close()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 159
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->releaseAllBitmaps()V

    .line 160
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    if-eqz v0, :cond_1

    .line 161
    invoke-virtual {v0}, Landroid/graphics/pdf/PdfRenderer;->close()V

    :cond_1
    return-void
.end method

.method public destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public getCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 174
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/graphics/pdf/PdfRenderer;->getPageCount()I

    move-result v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method protected getPDFPage(Landroid/graphics/pdf/PdfRenderer;I)Landroid/graphics/pdf/PdfRenderer$Page;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 148
    :goto_0
    invoke-virtual {p1, p2}, Landroid/graphics/pdf/PdfRenderer;->openPage(I)Landroid/graphics/pdf/PdfRenderer$Page;

    move-result-object p1

    return-object p1
.end method

.method protected getSeekableFileDescriptor(Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 102
    :goto_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 104
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v1

    const/high16 v2, 0x10000000

    if-eqz v1, :cond_1

    .line 105
    invoke-static {v0, v2}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    move-result-object p1

    return-object p1

    .line 109
    :cond_1
    invoke-direct {p0, p1}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->isAnAsset(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 110
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 111
    invoke-static {v0, v2}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    move-result-object p1

    goto :goto_1

    .line 113
    :cond_2
    const-string v0, "file://%s"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    .line 114
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {p1}, Ljava/net/URI;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v1, "rw"

    invoke-virtual {v0, p1, v1}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method protected init()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 75
    :goto_0
    :try_start_0
    new-instance v0, Landroid/graphics/pdf/PdfRenderer;

    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->pdfPath:Ljava/lang/String;

    invoke-virtual {p0, v1}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->getSeekableFileDescriptor(Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/graphics/pdf/PdfRenderer;-><init>(Landroid/os/ParcelFileDescriptor;)V

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    .line 76
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->context:Landroid/content/Context;

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->inflater:Landroid/view/LayoutInflater;

    .line 77
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    iget v1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderQuality:F

    invoke-direct {p0, v0, v1}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->extractPdfParamsFromFirstPage(Landroid/graphics/pdf/PdfRenderer;F)Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;

    move-result-object v0

    .line 78
    new-instance v1, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;

    invoke-direct {v1, v0}, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;-><init>(Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;)V

    iput-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->bitmapContainer:Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 80
    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    return-void
.end method

.method public instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 127
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->inflater:Landroid/view/LayoutInflater;

    sget v1, Les/voghdev/pdfviewpager/library/R$layout;->view_pdf_page:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 128
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->imageView:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    .line 130
    iget-object v3, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    if-eqz v3, :cond_2

    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->getCount()I

    move-result v3

    if-ge v3, p2, :cond_1

    goto :goto_1

    .line 134
    :cond_1
    iget-object v3, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->renderer:Landroid/graphics/pdf/PdfRenderer;

    invoke-virtual {p0, v3, p2}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->getPDFPage(Landroid/graphics/pdf/PdfRenderer;I)Landroid/graphics/pdf/PdfRenderer$Page;

    move-result-object v3

    .line 136
    iget-object v4, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->bitmapContainer:Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;

    invoke-interface {v4, p2}, Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;->get(I)Landroid/graphics/Bitmap;

    move-result-object p2

    const/4 v4, 0x1

    const/4 v5, 0x0

    .line 137
    invoke-virtual {v3, p2, v5, v5, v4}, Landroid/graphics/pdf/PdfRenderer$Page;->render(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Matrix;I)V

    .line 138
    invoke-virtual {v3}, Landroid/graphics/pdf/PdfRenderer$Page;->close()V

    .line 140
    invoke-virtual {v1, p2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 141
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, v0, v2}, Landroidx/viewpager/widget/ViewPager;->addView(Landroid/view/View;I)V

    :cond_2
    :goto_1
    return-object v0
.end method

.method public isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 179
    :goto_0
    check-cast p2, Landroid/view/View;

    if-ne p1, p2, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method protected releaseAllBitmaps()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 166
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->bitmapContainer:Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;

    if-eqz v0, :cond_1

    .line 167
    invoke-interface {v0}, Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;->clear()V

    :cond_1
    return-void
.end method
