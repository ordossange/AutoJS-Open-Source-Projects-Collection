.class public LvUK9P3/tRH2F4/cqs4C8/qVP8S3;
.super Landroid/widget/HorizontalScrollView;

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/tRH2F4/cqs4C8/qVP8S3$fPsAX1;
    }
.end annotation


# static fields
.field private static final STYLE_BLOCK:I = 0x2

.field private static final STYLE_NORMAL:I = 0x0

.field private static final STYLE_TRIANGLE:I = 0x1

.field private static final TEXT_BOLD_BOTH:I = 0x2

.field private static final TEXT_BOLD_NONE:I = 0x0

.field private static final TEXT_BOLD_WHEN_SELECT:I = 0x1


# instance fields
.field private mContext:Landroid/content/Context;

.field private mCurrentPositionOffset:F

.field private mCurrentTab:I

.field private mDividerColor:I

.field private mDividerPadding:F

.field private mDividerPaint:Landroid/graphics/Paint;

.field private mDividerWidth:F

.field private mHeight:I

.field private mIndicatorColor:I

.field private mIndicatorCornerRadius:F

.field private mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

.field private mIndicatorGravity:I

.field private mIndicatorHeight:F

.field private mIndicatorMarginBottom:F

.field private mIndicatorMarginLeft:F

.field private mIndicatorMarginRight:F

.field private mIndicatorMarginTop:F

.field private mIndicatorRect:Landroid/graphics/Rect;

.field private mIndicatorStyle:I

.field private mIndicatorWidth:F

.field private mIndicatorWidthEqualTitle:Z

.field private mInitSetMap:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mLastScrollX:I

.field private mListener:LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

.field private mRectPaint:Landroid/graphics/Paint;

.field private mSnapOnTabClick:Z

.field private mTabCount:I

.field private mTabPadding:F

.field private mTabRect:Landroid/graphics/Rect;

.field private mTabSpaceEqual:Z

.field private mTabWidth:F

.field private mTabsContainer:Landroid/widget/LinearLayout;

.field private mTextAllCaps:Z

.field private mTextBold:I

.field private mTextPaint:Landroid/graphics/Paint;

.field private mTextSelectColor:I

.field private mTextUnselectColor:I

.field private mTextsize:F

.field private mTitles:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mTrianglePaint:Landroid/graphics/Paint;

.field private mTrianglePath:Landroid/graphics/Path;

.field private mUnderlineColor:I

.field private mUnderlineGravity:I

.field private mUnderlineHeight:F

.field private mViewPager:Landroidx/viewpager/widget/ViewPager;

.field private margin:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabRect:Landroid/graphics/Rect;

    new-instance p3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {p3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    new-instance p3, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mRectPaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Path;

    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    const/4 p3, 0x0

    iput p3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    new-instance v1, Landroid/util/SparseArray;

    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    iput-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mInitSetMap:Landroid/util/SparseArray;

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->setFillViewport(Z)V

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->setWillNotDraw(Z)V

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->setClipChildren(Z)V

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->setClipToPadding(Z)V

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mContext:Landroid/content/Context;

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->addView(Landroid/view/View;)V

    invoke-direct {p0, p1, p2}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const-string v0, "nVe"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nVm"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nVI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    const-string v1, "nV0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    const v0, 0x10100f5

    filled-new-array {v0}, [I

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, -0x2

    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mHeight:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :goto_1
    return-void
.end method

.method static synthetic access$000(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Landroid/widget/LinearLayout;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Landroidx/viewpager/widget/ViewPager;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mSnapOnTabClick:Z

    return p0
.end method

.method static synthetic access$300(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mListener:LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    return-object p0
.end method

.method private addTab(ILjava/lang/String;Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_1

    if-eqz p2, :cond_1

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    new-instance p2, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;

    invoke-direct {p2, p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$1;-><init>(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;)V

    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabSpaceEqual:Z

    const/4 v0, -0x1

    if-eqz p2, :cond_2

    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {p2, v1, v0, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    goto :goto_1

    :cond_2
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {p2, v1, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    :goto_1
    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_3

    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    float-to-int v1, v1

    invoke-direct {p2, v1, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    :cond_3
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p3, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private bFn2n0()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-ge v1, v2, :cond_5

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    sget v3, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_4

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    if-ne v1, v3, :cond_1

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextSelectColor:I

    goto :goto_2

    :cond_1
    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextUnselectColor:I

    :goto_2
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    invoke-virtual {v2, v0, v3}, Landroid/widget/TextView;->setTextSize(IF)V

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabPadding:F

    float-to-int v4, v3

    float-to-int v3, v3

    invoke-virtual {v2, v4, v0, v3, v0}, Landroid/widget/TextView;->setPadding(IIII)V

    iget-boolean v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextAllCaps:Z

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextBold:I

    const/4 v4, 0x2

    if-ne v3, v4, :cond_3

    invoke-virtual {v2}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/text/TextPaint;->setFakeBoldText(Z)V

    goto :goto_3

    :cond_3
    if-nez v3, :cond_4

    invoke-virtual {v2}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/text/TextPaint;->setFakeBoldText(Z)V

    :cond_4
    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_5
    return-void
.end method

.method private bdLmy9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-gtz v0, :cond_1

    return-void

    :cond_1
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentPositionOffset:F

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    mul-float/2addr v0, v1

    float-to-int v0, v0

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v1

    add-int/2addr v1, v0

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    if-gtz v2, :cond_2

    if-lez v0, :cond_3

    :cond_2
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->getWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v0, v2

    sub-int/2addr v1, v0

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->gvsk83()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabRect:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->right:I

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v0, v2

    div-int/lit8 v0, v0, 0x2

    add-int/2addr v1, v0

    :cond_3
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mLastScrollX:I

    if-eq v1, v0, :cond_4

    iput v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mLastScrollX:I

    const/4 v0, 0x0

    invoke-virtual {p0, v1, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->scrollTo(II)V

    :cond_4
    return-void
.end method

.method private gvsk83()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v2

    int-to-float v2, v2

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const/high16 v4, 0x40000000    # 2.0f

    if-nez v3, :cond_1

    iget-boolean v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidthEqualTitle:Z

    if-eqz v3, :cond_1

    sget v3, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    iget v6, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v3

    sub-float v5, v2, v1

    sub-float/2addr v5, v3

    div-float/2addr v5, v4

    iput v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->margin:F

    :cond_1
    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    add-int/lit8 v5, v5, -0x1

    if-ge v3, v5, :cond_2

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {v5, v3}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    move-result v6

    int-to-float v6, v6

    iget v7, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentPositionOffset:F

    sub-float v8, v5, v1

    mul-float/2addr v8, v7

    add-float/2addr v1, v8

    sub-float v8, v6, v2

    mul-float/2addr v7, v8

    add-float/2addr v2, v7

    iget v7, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    if-nez v7, :cond_2

    iget-boolean v7, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidthEqualTitle:Z

    if-eqz v7, :cond_2

    sget v7, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {v3, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    iget-object v7, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    iget v8, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v7, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v3

    sub-float/2addr v6, v5

    sub-float/2addr v6, v3

    div-float/2addr v6, v4

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->margin:F

    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentPositionOffset:F

    sub-float/2addr v6, v3

    mul-float/2addr v5, v6

    add-float/2addr v3, v5

    iput v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->margin:F

    :cond_2
    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int v5, v1

    iput v5, v3, Landroid/graphics/Rect;->left:I

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int v6, v2

    iput v6, v3, Landroid/graphics/Rect;->right:I

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    if-nez v3, :cond_3

    iget-boolean v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidthEqualTitle:Z

    if-eqz v3, :cond_3

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v7, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->margin:F

    add-float/2addr v1, v7

    const/high16 v7, 0x3f800000    # 1.0f

    sub-float/2addr v1, v7

    float-to-int v1, v1

    iput v1, v3, Landroid/graphics/Rect;->left:I

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->margin:F

    sub-float/2addr v2, v3

    sub-float/2addr v2, v7

    float-to-int v2, v2

    iput v2, v1, Landroid/graphics/Rect;->right:I

    :cond_3
    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabRect:Landroid/graphics/Rect;

    iput v5, v1, Landroid/graphics/Rect;->left:I

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabRect:Landroid/graphics/Rect;

    iput v6, v1, Landroid/graphics/Rect;->right:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidth:F

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-gez v1, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidth:F

    sub-float/2addr v2, v3

    div-float/2addr v2, v4

    add-float/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    add-int/lit8 v3, v3, -0x1

    if-ge v2, v3, :cond_5

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentPositionOffset:F

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    add-int/2addr v0, v2

    int-to-float v0, v0

    mul-float/2addr v3, v0

    add-float/2addr v1, v3

    :cond_5
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int v1, v1

    iput v1, v0, Landroid/graphics/Rect;->left:I

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v1, v0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidth:F

    add-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, v0, Landroid/graphics/Rect;->right:I

    :goto_1
    return-void
.end method

.method private obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_style:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_color:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const-string v2, "nVL"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    const-string v1, "nVt"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_height:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const/4 v4, 0x1

    if-ne v1, v4, :cond_2

    const/high16 v1, 0x40800000    # 4.0f

    goto :goto_3

    :cond_2
    if-ne v1, v3, :cond_3

    const/4 v1, -0x1

    goto :goto_2

    :cond_3
    move v1, v3

    :goto_2
    int-to-float v1, v1

    :goto_3
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_width:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const/high16 v5, -0x40800000    # -1.0f

    if-ne v1, v4, :cond_4

    const/high16 v1, 0x41200000    # 10.0f

    goto :goto_4

    :cond_4
    move v1, v5

    :goto_4
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_corner_radius:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const/4 v4, 0x0

    if-ne v1, v3, :cond_5

    move v1, v5

    goto :goto_5

    :cond_5
    move v1, v4

    :goto_5
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_margin_left:I

    invoke-virtual {p0, v4}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginLeft:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_margin_top:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const/high16 v6, 0x40e00000    # 7.0f

    if-ne v1, v3, :cond_6

    move v1, v6

    goto :goto_6

    :cond_6
    move v1, v4

    :goto_6
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_margin_right:I

    invoke-virtual {p0, v4}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginRight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_margin_bottom:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    if-ne v1, v3, :cond_7

    goto :goto_7

    :cond_7
    move v6, v4

    :goto_7
    invoke-virtual {p0, v6}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginBottom:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_gravity:I

    const/16 v1, 0x50

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorGravity:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_indicator_width_equal_title:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidthEqualTitle:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_underline_color:I

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_underline_height:I

    invoke-virtual {p0, v4}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineHeight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_underline_gravity:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineGravity:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_divider_color:I

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_divider_width:I

    invoke-virtual {p0, v4}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_divider_padding:I

    const/high16 v1, 0x41400000    # 12.0f

    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPadding:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_textsize:I

    const/high16 v1, 0x41600000    # 14.0f

    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z95Nf4(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_textSelectColor:I

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextSelectColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_textUnselectColor:I

    const-string v1, "nVx"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextUnselectColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_textBold:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextBold:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_textAllCaps:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextAllCaps:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_tab_space_equal:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabSpaceEqual:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_tab_width:I

    invoke-virtual {p0, v5}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->SlidingTabLayout_tl_tab_padding:I

    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabSpaceEqual:Z

    if-nez v0, :cond_9

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    cmpl-float v0, v0, v4

    if-lez v0, :cond_8

    goto :goto_8

    :cond_8
    const/high16 v0, 0x41a00000    # 20.0f

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v0

    goto :goto_9

    :cond_9
    :goto_8
    invoke-virtual {p0, v4}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result v0

    :goto_9
    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabPadding:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private wH9Aa8(I)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-ge v1, v2, :cond_4

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    const/4 v3, 0x1

    if-ne v1, p1, :cond_1

    move v4, v3

    goto :goto_2

    :cond_1
    move v4, v0

    :goto_2
    sget v5, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_3

    if-eqz v4, :cond_2

    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextSelectColor:I

    goto :goto_3

    :cond_2
    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextUnselectColor:I

    :goto_3
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(I)V

    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextBold:I

    if-ne v5, v3, :cond_3

    invoke-virtual {v2}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/text/TextPaint;->setFakeBoldText(Z)V

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    return-void
.end method


# virtual methods
.method public addNewTab(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mContext:Landroid/content/Context;

    sget v1, LvUK9P3/tRH2F4/cqs4C8/R$layout;->layout_tab:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTitles:Ljava/util/ArrayList;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTitles:Ljava/util/ArrayList;

    if-nez p1, :cond_2

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object p1

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    invoke-virtual {p1, v1}, Landroidx/viewpager/widget/PagerAdapter;->getPageTitle(I)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_1

    :cond_2
    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/CharSequence;

    :goto_1
    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, v1, p1, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->addTab(ILjava/lang/String;Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTitles:Ljava/util/ArrayList;

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result p1

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    :goto_2
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public getCurrentTab()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    return v0
.end method

.method public getDividerColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerColor:I

    return v0
.end method

.method public getDividerPadding()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPadding:F

    return v0
.end method

.method public getDividerWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerWidth:F

    return v0
.end method

.method public getIndicatorColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorColor:I

    return v0
.end method

.method public getIndicatorCornerRadius()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    return v0
.end method

.method public getIndicatorHeight()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    return v0
.end method

.method public getIndicatorMarginBottom()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginBottom:F

    return v0
.end method

.method public getIndicatorMarginLeft()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginLeft:F

    return v0
.end method

.method public getIndicatorMarginRight()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginRight:F

    return v0
.end method

.method public getIndicatorMarginTop()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    return v0
.end method

.method public getIndicatorStyle()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    return v0
.end method

.method public getIndicatorWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidth:F

    return v0
.end method

.method public getMsgView(I)LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->rtv_msg_tip:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    return-object p1
.end method

.method public getTabCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    return v0
.end method

.method public getTabPadding()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabPadding:F

    return v0
.end method

.method public getTabWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    return v0
.end method

.method public getTextBold()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextBold:I

    return v0
.end method

.method public getTextSelectColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextSelectColor:I

    return v0
.end method

.method public getTextUnselectColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextUnselectColor:I

    return v0
.end method

.method public getTextsize()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    return v0
.end method

.method public getTitleView(I)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    return-object p1
.end method

.method public getUnderlineColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineColor:I

    return v0
.end method

.method public getUnderlineHeight()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineHeight:F

    return v0
.end method

.method public hideMsg(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->rtv_msg_tip:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    if-eqz p1, :cond_2

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setVisibility(I)V

    :cond_2
    return-void
.end method

.method public isTabSpaceEqual()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabSpaceEqual:Z

    return v0
.end method

.method public isTextAllCaps()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextAllCaps:Z

    return v0
.end method

.method public notifyDataSetChanged()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTitles:Ljava/util/ArrayList;

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v0

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_1
    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    const/4 v0, 0x0

    :goto_2
    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-ge v0, v1, :cond_3

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$layout;->layout_tab:I

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTitles:Ljava/util/ArrayList;

    if-nez v2, :cond_2

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v2}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/viewpager/widget/PagerAdapter;->getPageTitle(I)Ljava/lang/CharSequence;

    move-result-object v2

    goto :goto_3

    :cond_2
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    :goto_3
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v0, v2, v1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->addTab(ILjava/lang/String;Landroid/view/View;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_3
    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_b

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-gtz v0, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->getHeight()I

    move-result v6

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->getPaddingLeft()I

    move-result v7

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerWidth:F

    const/4 v8, 0x0

    cmpl-float v1, v0, v8

    const/4 v9, 0x1

    if-lez v1, :cond_2

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPaint:Landroid/graphics/Paint;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v0, 0x0

    move v10, v0

    :goto_1
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    sub-int/2addr v0, v9

    if-ge v10, v0, :cond_2

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v10}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v1

    add-int/2addr v1, v7

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPadding:F

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v0

    add-int/2addr v0, v7

    int-to-float v3, v0

    int-to-float v0, v6

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPadding:F

    sub-float v4, v0, v4

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPaint:Landroid/graphics/Paint;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_2
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineHeight:F

    cmpl-float v0, v0, v8

    const/16 v10, 0x50

    if-lez v0, :cond_4

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mRectPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineGravity:I

    if-ne v0, v10, :cond_3

    int-to-float v1, v7

    int-to-float v4, v6

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineHeight:F

    sub-float v2, v4, v0

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getWidth()I

    move-result v0

    add-int/2addr v0, v7

    int-to-float v3, v0

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mRectPaint:Landroid/graphics/Paint;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    goto :goto_2

    :cond_3
    int-to-float v1, v7

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getWidth()I

    move-result v0

    add-int/2addr v0, v7

    int-to-float v3, v0

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineHeight:F

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mRectPaint:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_4
    :goto_2
    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->gvsk83()V

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    const/4 v1, 0x2

    if-ne v0, v9, :cond_5

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    cmpl-float v0, v0, v8

    if-lez v0, :cond_b

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePaint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorColor:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v2, v7

    int-to-float v2, v2

    int-to-float v3, v6

    invoke-virtual {v0, v2, v3}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    div-int/2addr v2, v1

    add-int/2addr v2, v7

    iget-object v4, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->right:I

    div-int/2addr v4, v1

    add-int/2addr v2, v4

    int-to-float v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    sub-float v2, v3, v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v1, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v1

    int-to-float v1, v7

    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePath:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTrianglePaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto/16 :goto_4

    :cond_5
    if-ne v0, v1, :cond_9

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    cmpg-float v0, v0, v8

    if-gez v0, :cond_6

    int-to-float v0, v6

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    sub-float/2addr v0, v1

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginBottom:F

    sub-float/2addr v0, v1

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    :cond_6
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    cmpl-float v1, v0, v8

    if-lez v1, :cond_b

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    cmpg-float v2, v1, v8

    const/high16 v3, 0x40000000    # 2.0f

    if-ltz v2, :cond_7

    div-float v2, v0, v3

    cmpl-float v1, v1, v2

    if-lez v1, :cond_8

    :cond_7
    div-float/2addr v0, v3

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    :cond_8
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginLeft:F

    float-to-int v1, v1

    add-int/2addr v1, v7

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    float-to-int v2, v2

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v3

    int-to-float v3, v7

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginRight:F

    sub-float/2addr v3, v4

    float-to-int v3, v3

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    add-float/2addr v4, v5

    float-to-int v4, v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setBounds(IIII)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_4

    :cond_9
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    cmpl-float v0, v0, v8

    if-lez v0, :cond_b

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorGravity:I

    if-ne v0, v10, :cond_a

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginLeft:F

    float-to-int v1, v1

    add-int/2addr v1, v7

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    float-to-int v2, v2

    sub-int v2, v6, v2

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginBottom:F

    float-to-int v3, v3

    sub-int/2addr v2, v3

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginRight:F

    float-to-int v3, v3

    sub-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginBottom:F

    float-to-int v3, v3

    sub-int/2addr v6, v3

    invoke-virtual {v0, v1, v2, v7, v6}, Landroid/graphics/drawable/GradientDrawable;->setBounds(IIII)V

    goto :goto_3

    :cond_a
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginLeft:F

    float-to-int v1, v1

    add-int/2addr v1, v7

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    float-to-int v2, v2

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginRight:F

    float-to-int v3, v3

    sub-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    float-to-int v3, v3

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    float-to-int v4, v4

    add-int/2addr v3, v4

    invoke-virtual {v0, v1, v2, v7, v3}, Landroid/graphics/drawable/GradientDrawable;->setBounds(IIII)V

    :goto_3
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->draw(Landroid/graphics/Canvas;)V

    :cond_b
    :goto_4
    return-void
.end method

.method public onPageScrollStateChanged(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentPositionOffset:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bdLmy9()V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->wH9Aa8(I)V

    return-void
.end method

.method protected onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p1, Landroid/os/Bundle;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/os/Bundle;

    const-string v0, "nV2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    const-string v0, "nVT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    if-lez v0, :cond_1

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    invoke-direct {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->wH9Aa8(I)V

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bdLmy9()V

    :cond_1
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void
.end method

.method protected onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "nVY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-super {p0}, Landroid/widget/HorizontalScrollView;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v1, "nVE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    return-object v0
.end method

.method public setCurrentTab(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    return-void
.end method

.method public setCurrentTab(IZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mCurrentTab:I

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0, p1, p2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(IZ)V

    return-void
.end method

.method public setDividerColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setDividerPadding(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerPadding:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setDividerWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mDividerWidth:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorCornerRadius(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorCornerRadius:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorGravity(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorGravity:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorHeight(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorHeight:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorMargin(FFFF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginLeft:F

    invoke-virtual {p0, p2}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginTop:F

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginRight:F

    invoke-virtual {p0, p4}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorMarginBottom:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorStyle(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorStyle:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidth:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setIndicatorWidthEqualTitle(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mIndicatorWidthEqualTitle:Z

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setMsgMargin(IFF)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->rtv_msg_tip:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    if-eqz v0, :cond_4

    sget v1, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result p1

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->descent()F

    move-result v1

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v2}, Landroid/graphics/Paint;->ascent()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-virtual {v0}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    const/4 v4, 0x0

    cmpl-float v4, v3, v4

    if-ltz v4, :cond_2

    const/high16 v4, 0x40000000    # 2.0f

    div-float/2addr v3, v4

    div-float/2addr p1, v4

    goto :goto_1

    :cond_2
    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabPadding:F

    :goto_1
    add-float/2addr v3, p1

    invoke-virtual {p0, p2}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    add-float/2addr v3, p1

    float-to-int p1, v3

    iput p1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mHeight:I

    if-lez p1, :cond_3

    int-to-float p1, p1

    sub-float/2addr p1, v1

    float-to-int p1, p1

    div-int/lit8 p1, p1, 0x2

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p2

    sub-int/2addr p1, p2

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    :goto_2
    iput p1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    invoke-virtual {v0, v2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_4
    return-void
.end method

.method public setOnTabSelectListener(LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mListener:LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    return-void
.end method

.method public setSnapOnTabClick(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mSnapOnTabClick:Z

    return-void
.end method

.method public setTabPadding(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabPadding:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTabSpaceEqual(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabSpaceEqual:Z

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTabWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabWidth:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTextAllCaps(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextAllCaps:Z

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTextBold(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextBold:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTextSelectColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextSelectColor:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTextUnselectColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextUnselectColor:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setTextsize(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z95Nf4(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTextsize:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->bFn2n0()V

    return-void
.end method

.method public setUnderlineColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setUnderlineGravity(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineGravity:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setUnderlineHeight(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mUnderlineHeight:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->invalidate()V

    return-void
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    if-eqz v0, :cond_1

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->removeOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->notifyDataSetChanged()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "nVA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;[Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    if-eqz v0, :cond_3

    if-eqz p2, :cond_2

    array-length v0, p2

    if-eqz v0, :cond_2

    array-length v0, p2

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/viewpager/widget/PagerAdapter;->getCount()I

    move-result v1

    if-ne v0, v1, :cond_1

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTitles:Ljava/util/ArrayList;

    invoke-static {p1, p2}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->removeOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->notifyDataSetChanged()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "nV6"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "nV5"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "nV9"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;[Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/viewpager/widget/ViewPager;",
            "[",
            "Ljava/lang/String;",
            "Landroidx/fragment/app/FragmentActivity;",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_2

    if-eqz p2, :cond_1

    array-length v0, p2

    if-eqz v0, :cond_1

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    new-instance v0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$fPsAX1;

    invoke-virtual {p3}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object p3

    invoke-direct {v0, p0, p3, p4, p2}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3$fPsAX1;-><init>(LvUK9P3/tRH2F4/cqs4C8/qVP8S3;Landroidx/fragment/app/FragmentManager;Ljava/util/ArrayList;[Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->removeOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mViewPager:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->notifyDataSetChanged()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "nVr"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "nVX"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public showDot(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->showMsg(II)V

    return-void
.end method

.method public showMsg(II)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabCount:I

    const/4 v1, 0x1

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$id;->rtv_msg_tip:I

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    if-eqz v0, :cond_3

    invoke-static {v0, p2}, LvUK9P3/tRH2F4/cqs4C8/zQOAa7/kwlni0;->show(LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;I)V

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mInitSetMap:Landroid/util/SparseArray;

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_2

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mInitSetMap:Landroid/util/SparseArray;

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_2

    return-void

    :cond_2
    const/high16 p2, 0x40800000    # 4.0f

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->setMsgMargin(IFF)V

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mInitSetMap:Landroid/util/SparseArray;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_3
    return-void
.end method

.method protected z8qBx0(F)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method

.method protected z95Nf4(F)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/qVP8S3;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    mul-float/2addr p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method
