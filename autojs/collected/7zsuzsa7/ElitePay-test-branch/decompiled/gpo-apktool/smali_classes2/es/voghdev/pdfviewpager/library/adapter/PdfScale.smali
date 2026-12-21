.class public Les/voghdev/pdfviewpager/library/adapter/PdfScale;
.super Ljava/lang/Object;
.source "PdfScale.java"


# static fields
.field public static final DEFAULT_SCALE:F = 1.0f


# instance fields
.field centerX:F

.field centerY:F

.field scale:F


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 18
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->scale:F

    const/4 v0, 0x0

    .line 22
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->centerX:F

    .line 23
    iput v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->centerY:F

    return-void
.end method


# virtual methods
.method public getCenterX()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 34
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->centerX:F

    return v0
.end method

.method public getCenterY()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 42
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->centerY:F

    return v0
.end method

.method public getScale()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 26
    :goto_0
    iget v0, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->scale:F

    return v0
.end method

.method public setCenterX(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 38
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->centerX:F

    return-void
.end method

.method public setCenterY(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 46
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->centerY:F

    return-void
.end method

.method public setScale(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 30
    :goto_0
    iput p1, p0, Les/voghdev/pdfviewpager/library/adapter/PdfScale;->scale:F

    return-void
.end method
