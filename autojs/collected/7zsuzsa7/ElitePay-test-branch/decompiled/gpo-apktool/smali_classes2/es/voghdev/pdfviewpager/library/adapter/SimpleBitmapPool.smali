.class public Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;
.super Ljava/lang/Object;
.source "SimpleBitmapPool.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/adapter/BitmapContainer;


# instance fields
.field bitmaps:[Landroid/graphics/Bitmap;

.field private config:Landroid/graphics/Bitmap$Config;

.field private height:I

.field private poolSize:I

.field private width:I


# direct methods
.method public constructor <init>(Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 34
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->getOffScreenSize()I

    move-result v0

    invoke-direct {p0, v0}, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->getPoolSize(I)I

    move-result v0

    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->poolSize:I

    .line 36
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->getWidth()I

    move-result v0

    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->width:I

    .line 37
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->getHeight()I

    move-result v0

    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->height:I

    .line 38
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object p1

    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->config:Landroid/graphics/Bitmap$Config;

    .line 39
    iget p1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->poolSize:I

    new-array p1, p1, [Landroid/graphics/Bitmap;

    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    return-void
.end method

.method private getPoolSize(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-int/lit8 p1, p1, 0x2

    add-int/lit8 p1, p1, 0x1

    return p1
.end method


# virtual methods
.method public clear()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 70
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->recycleAll()V

    return-void
.end method

.method protected createBitmapAtIndex(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 83
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->width:I

    iget v1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->height:I

    iget-object v2, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->config:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 84
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    aput-object v0, v1, p1

    return-void
.end method

.method public get(I)Landroid/graphics/Bitmap;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 59
    :goto_0
    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->getBitmap(I)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method public getBitmap(I)Landroid/graphics/Bitmap;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 47
    :goto_0
    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->getIndexFromPosition(I)I

    move-result p1

    .line 48
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    aget-object v0, v0, p1

    if-nez v0, :cond_1

    .line 49
    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->createBitmapAtIndex(I)V

    .line 52
    :cond_1
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    aget-object v0, v0, p1

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 54
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    aget-object p1, v0, p1

    return-object p1
.end method

.method protected getIndexFromPosition(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 88
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->poolSize:I

    rem-int/2addr p1, v0

    return p1
.end method

.method protected recycleAll()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    .line 74
    :goto_1
    iget v1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->poolSize:I

    if-ge v0, v1, :cond_2

    .line 75
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    aget-object v1, v1, v0

    if-eqz v1, :cond_1

    .line 76
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 77
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    const/4 v2, 0x0

    aput-object v2, v1, v0

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    return-void
.end method

.method public remove(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 64
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    aget-object v0, v0, p1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 65
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/SimpleBitmapPool;->bitmaps:[Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    aput-object v1, v0, p1

    return-void
.end method
