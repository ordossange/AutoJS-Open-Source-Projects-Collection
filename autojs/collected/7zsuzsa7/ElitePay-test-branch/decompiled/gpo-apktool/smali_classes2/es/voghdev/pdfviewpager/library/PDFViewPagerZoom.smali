.class public Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;
.super Les/voghdev/pdfviewpager/library/PDFViewPager;
.source "PDFViewPagerZoom.java"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 32
    :goto_0
    invoke-direct {p0, p1, p2}, Les/voghdev/pdfviewpager/library/PDFViewPager;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 28
    :goto_0
    invoke-direct {p0, p1, p2}, Les/voghdev/pdfviewpager/library/PDFViewPager;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected init(Landroid/util/AttributeSet;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 44
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 45
    sget p1, Les/voghdev/pdfviewpager/library/R$drawable;->flaticon_pdf_dummy:I

    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->setBackgroundResource(I)V

    return-void

    :cond_1
    if-eqz p1, :cond_3

    .line 52
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->context:Landroid/content/Context;

    sget-object v1, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 53
    sget v0, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager_assetFileName:I

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 54
    sget v1, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager_scale:I

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    if-eqz v0, :cond_2

    .line 56
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_2

    .line 57
    new-instance v2, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    iget-object v3, p0, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->context:Landroid/content/Context;

    invoke-direct {v2, v3}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;-><init>(Landroid/content/Context;)V

    .line 58
    invoke-virtual {v2, v0}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setPdfPath(Ljava/lang/String;)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object v0

    .line 59
    invoke-virtual {v0, v1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setScale(F)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object v0

    .line 60
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->getOffscreenPageLimit()I

    move-result v1

    invoke-virtual {v0, v1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setOffScreenSize(I)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object v0

    .line 61
    invoke-virtual {v0}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->create()Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    move-result-object v0

    .line 57
    invoke-virtual {p0, v0}, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 64
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_3
    return-void
.end method

.method protected initAdapter(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 36
    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    invoke-direct {v0, p1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;-><init>(Landroid/content/Context;)V

    .line 37
    invoke-virtual {v0, p2}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setPdfPath(Ljava/lang/String;)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object p1

    .line 38
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->getOffscreenPageLimit()I

    move-result p2

    invoke-virtual {p1, p2}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setOffScreenSize(I)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object p1

    .line 39
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->create()Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    move-result-object p1

    .line 36
    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/PDFViewPagerZoom;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 74
    :goto_0
    :try_start_0
    invoke-super {p0, p1}, Les/voghdev/pdfviewpager/library/PDFViewPager;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception p1

    .line 76
    invoke-virtual {p1}, Ljava/lang/IllegalArgumentException;->printStackTrace()V

    const/4 p1, 0x0

    return p1
.end method
