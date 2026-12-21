.class public Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;
.super Ljava/lang/Object;
.source "PdfRendererParams.java"


# static fields
.field private static final DEFAULT_CONFIG:Landroid/graphics/Bitmap$Config;


# instance fields
.field config:Landroid/graphics/Bitmap$Config;

.field height:I

.field offScreenSize:I

.field renderQuality:F

.field width:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 21
    :goto_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    sput-object v0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->DEFAULT_CONFIG:Landroid/graphics/Bitmap$Config;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 20
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    sget-object v0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->DEFAULT_CONFIG:Landroid/graphics/Bitmap$Config;

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->config:Landroid/graphics/Bitmap$Config;

    return-void
.end method


# virtual methods
.method public getConfig()Landroid/graphics/Bitmap$Config;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 62
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->config:Landroid/graphics/Bitmap$Config;

    return-object v0
.end method

.method public getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 38
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->height:I

    return v0
.end method

.method public getOffScreenSize()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 54
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->offScreenSize:I

    return v0
.end method

.method public getRenderQuality()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 46
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->renderQuality:F

    return v0
.end method

.method public getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 30
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->width:I

    return v0
.end method

.method public setConfig(Landroid/graphics/Bitmap$Config;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 66
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->config:Landroid/graphics/Bitmap$Config;

    return-void
.end method

.method public setHeight(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 42
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->height:I

    return-void
.end method

.method public setOffScreenSize(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 58
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->offScreenSize:I

    return-void
.end method

.method public setRenderQuality(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 50
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->renderQuality:F

    return-void
.end method

.method public setWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 34
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfRendererParams;->width:I

    return-void
.end method
