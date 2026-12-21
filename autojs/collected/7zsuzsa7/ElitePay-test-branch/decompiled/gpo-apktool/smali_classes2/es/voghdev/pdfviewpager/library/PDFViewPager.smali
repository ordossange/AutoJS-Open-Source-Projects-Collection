.class public Les/voghdev/pdfviewpager/library/PDFViewPager;
.super Landroidx/viewpager/widget/ViewPager;
.source "PDFViewPager.java"


# instance fields
.field protected context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 36
    :goto_0
    invoke-direct {p0, p1, p2}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 37
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/PDFViewPager;->context:Landroid/content/Context;

    .line 38
    invoke-virtual {p0, p2}, Les/voghdev/pdfviewpager/library/PDFViewPager;->init(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 30
    :goto_0
    invoke-direct {p0, p1}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;)V

    .line 31
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/PDFViewPager;->context:Landroid/content/Context;

    .line 32
    invoke-virtual {p0, p2}, Les/voghdev/pdfviewpager/library/PDFViewPager;->init(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected init(Landroid/util/AttributeSet;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 46
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/PDFViewPager;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 47
    sget p1, Les/voghdev/pdfviewpager/library/R$drawable;->flaticon_pdf_dummy:I

    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/PDFViewPager;->setBackgroundResource(I)V

    return-void

    :cond_1
    if-eqz p1, :cond_3

    .line 54
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/PDFViewPager;->context:Landroid/content/Context;

    sget-object v1, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 55
    sget v0, Les/voghdev/pdfviewpager/library/R$styleable;->PDFViewPager_assetFileName:I

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 57
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_2

    .line 58
    iget-object v1, p0, Les/voghdev/pdfviewpager/library/PDFViewPager;->context:Landroid/content/Context;

    invoke-virtual {p0, v1, v0}, Les/voghdev/pdfviewpager/library/PDFViewPager;->initAdapter(Landroid/content/Context;Ljava/lang/String;)V

    .line 61
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_3
    return-void
.end method

.method protected init(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 42
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/PDFViewPager;->context:Landroid/content/Context;

    invoke-virtual {p0, v0, p1}, Les/voghdev/pdfviewpager/library/PDFViewPager;->initAdapter(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method protected initAdapter(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 66
    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    invoke-direct {v0, p1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;-><init>(Landroid/content/Context;)V

    .line 67
    invoke-virtual {v0, p2}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setPdfPath(Ljava/lang/String;)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object p1

    .line 68
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/PDFViewPager;->getOffscreenPageLimit()I

    move-result p2

    invoke-virtual {p1, p2}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->setOffScreenSize(I)Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;

    move-result-object p1

    .line 69
    invoke-virtual {p1}, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$Builder;->create()Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    move-result-object p1

    .line 66
    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/PDFViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 79
    :goto_0
    :try_start_0
    invoke-super {p0, p1}, Landroidx/viewpager/widget/ViewPager;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception p1

    .line 81
    invoke-virtual {p1}, Ljava/lang/IllegalArgumentException;->printStackTrace()V

    const/4 p1, 0x0

    return p1
.end method
