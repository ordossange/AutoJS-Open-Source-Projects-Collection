.class public LvUK9P3/tRH2F4/cqs4C8/tuzfY6;
.super Landroid/widget/FrameLayout;

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/tRH2F4/cqs4C8/tuzfY6$ezEzv0;,
        LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;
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

.field private mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

.field private mCurrentTab:I

.field private mDividerColor:I

.field private mDividerPadding:F

.field private mDividerPaint:Landroid/graphics/Paint;

.field private mDividerWidth:F

.field private mFragmentChangeManager:LvUK9P3/tRH2F4/cqs4C8/zQOAa7/mDSxG2;

.field private mHeight:I

.field private mIconGravity:I

.field private mIconHeight:F

.field private mIconMargin:F

.field private mIconVisible:Z

.field private mIconWidth:F

.field private mIndicatorAnimDuration:J

.field private mIndicatorAnimEnable:Z

.field private mIndicatorBounceEnable:Z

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

.field private mInitSetMap:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mInterpolator:Landroid/view/animation/OvershootInterpolator;

.field private mIsFirstDraw:Z

.field private mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

.field private mLastTab:I

.field private mListener:LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

.field private mRectPaint:Landroid/graphics/Paint;

.field private mTabCount:I

.field private mTabEntitys:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;",
            ">;"
        }
    .end annotation
.end field

.field private mTabPadding:F

.field private mTabSpaceEqual:Z

.field private mTabWidth:F

.field private mTabsContainer:Landroid/widget/LinearLayout;

.field private mTextAllCaps:Z

.field private mTextBold:I

.field private mTextPaint:Landroid/graphics/Paint;

.field private mTextSelectColor:I

.field private mTextUnselectColor:I

.field private mTextsize:F

.field private mTrianglePaint:Landroid/graphics/Paint;

.field private mTrianglePath:Landroid/graphics/Path;

.field private mUnderlineColor:I

.field private mUnderlineGravity:I

.field private mUnderlineHeight:F

.field private mValueAnimator:Landroid/animation/ValueAnimator;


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

    invoke-direct {p0, p1, v0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    new-instance p3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {p3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    new-instance p3, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mRectPaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Path;

    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    iput-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    const/4 p3, 0x0

    iput p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    new-instance v1, Landroid/view/animation/OvershootInterpolator;

    const/high16 v2, 0x3fc00000    # 1.5f

    invoke-direct {v1, v2}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    iput-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mInterpolator:Landroid/view/animation/OvershootInterpolator;

    iput-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIsFirstDraw:Z

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextPaint:Landroid/graphics/Paint;

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mInitSetMap:Landroid/util/SparseArray;

    new-instance v0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-direct {v0, p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;-><init>(LvUK9P3/tRH2F4/cqs4C8/tuzfY6;)V

    iput-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    new-instance v0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-direct {v0, p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;-><init>(LvUK9P3/tRH2F4/cqs4C8/tuzfY6;)V

    iput-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->setWillNotDraw(Z)V

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->setClipChildren(Z)V

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->setClipToPadding(Z)V

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->addView(Landroid/view/View;)V

    invoke-direct {p0, p1, p2}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const-string v0, "nVZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nVz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nVh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    const-string v1, "nVp"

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

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mHeight:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :goto_1
    new-instance p1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$ezEzv0;

    invoke-direct {p1, p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$ezEzv0;-><init>(LvUK9P3/tRH2F4/cqs4C8/tuzfY6;)V

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget-object p3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    filled-new-array {p2, p3}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mValueAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {p1, p0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/tRH2F4/cqs4C8/tuzfY6;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    return p0
.end method

.method static synthetic access$100(LvUK9P3/tRH2F4/cqs4C8/tuzfY6;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mListener:LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    return-object p0
.end method

.method private addTab(ILandroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;

    invoke-interface {v1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->iv_tab_icon:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;

    invoke-interface {v1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabUnselectedIcon()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    new-instance v0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$1;

    invoke-direct {v0, p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$1;-><init>(LvUK9P3/tRH2F4/cqs4C8/tuzfY6;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabSpaceEqual:Z

    const/4 v1, -0x1

    if-eqz v0, :cond_1

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v2, v1, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v0, v2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    :goto_1
    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabWidth:F

    const/4 v3, 0x0

    cmpl-float v2, v2, v3

    if-lez v2, :cond_2

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabWidth:F

    float-to-int v2, v2

    invoke-direct {v0, v2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    :cond_2
    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v1, p2, p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private bFn2n0()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-ge v1, v2, :cond_c

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabPadding:F

    float-to-int v4, v3

    float-to-int v3, v3

    invoke-virtual {v2, v4, v0, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    sget v3, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    if-ne v1, v4, :cond_1

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextSelectColor:I

    goto :goto_2

    :cond_1
    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextUnselectColor:I

    :goto_2
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextColor(I)V

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextsize:F

    invoke-virtual {v3, v0, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    iget-boolean v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextAllCaps:Z

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextBold:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_3

    invoke-virtual {v3}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Landroid/text/TextPaint;->setFakeBoldText(Z)V

    goto :goto_3

    :cond_3
    if-nez v4, :cond_4

    invoke-virtual {v3}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroid/text/TextPaint;->setFakeBoldText(Z)V

    :cond_4
    :goto_3
    sget v3, LvUK9P3/tRH2F4/cqs4C8/R$id;->iv_tab_icon:I

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    iget-boolean v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconVisible:Z

    if-eqz v3, :cond_b

    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    if-ne v1, v4, :cond_5

    invoke-interface {v3}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabSelectedIcon()I

    move-result v3

    goto :goto_4

    :cond_5
    invoke-interface {v3}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabUnselectedIcon()I

    move-result v3

    :goto_4
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconWidth:F

    const/4 v5, 0x0

    cmpg-float v6, v4, v5

    const/4 v7, -0x2

    if-gtz v6, :cond_6

    move v4, v7

    goto :goto_5

    :cond_6
    float-to-int v4, v4

    :goto_5
    iget v6, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconHeight:F

    cmpg-float v5, v6, v5

    if-gtz v5, :cond_7

    goto :goto_6

    :cond_7
    float-to-int v7, v6

    :goto_6
    invoke-direct {v3, v4, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    const/4 v5, 0x3

    if-ne v4, v5, :cond_8

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    float-to-int v4, v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    goto :goto_7

    :cond_8
    const/4 v5, 0x5

    if-ne v4, v5, :cond_9

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    float-to-int v4, v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    goto :goto_7

    :cond_9
    const/16 v5, 0x50

    if-ne v4, v5, :cond_a

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    float-to-int v4, v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    goto :goto_7

    :cond_a
    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    float-to-int v4, v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    :goto_7
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_8

    :cond_b
    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_8
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_1

    :cond_c
    return-void
.end method

.method private gvsk83()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v2

    int-to-float v2, v2

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int v1, v1

    iput v1, v3, Landroid/graphics/Rect;->left:I

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int v2, v2

    iput v2, v1, Landroid/graphics/Rect;->right:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-gez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    sub-float/2addr v0, v2

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v0, v2

    add-float/2addr v1, v0

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int v1, v1

    iput v1, v0, Landroid/graphics/Rect;->left:I

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v1, v0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    add-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, v0, Landroid/graphics/Rect;->right:I

    :goto_1
    return-void
.end method

.method private obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_style:I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_color:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    const-string v2, "nVy"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    const-string v1, "nVl"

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

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_height:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    const/4 v4, -0x1

    const/4 v5, 0x1

    if-ne v1, v5, :cond_2

    const/high16 v1, 0x40800000    # 4.0f

    goto :goto_3

    :cond_2
    if-ne v1, v3, :cond_3

    move v1, v4

    goto :goto_2

    :cond_3
    move v1, v3

    :goto_2
    int-to-float v1, v1

    :goto_3
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_width:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    const/high16 v6, 0x41200000    # 10.0f

    const/high16 v7, -0x40800000    # -1.0f

    if-ne v1, v5, :cond_4

    move v1, v6

    goto :goto_4

    :cond_4
    move v1, v7

    :goto_4
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_corner_radius:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    const/4 v8, 0x0

    if-ne v1, v3, :cond_5

    move v1, v7

    goto :goto_5

    :cond_5
    move v1, v8

    :goto_5
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_margin_left:I

    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginLeft:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_margin_top:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    const/high16 v9, 0x40e00000    # 7.0f

    if-ne v1, v3, :cond_6

    move v1, v9

    goto :goto_6

    :cond_6
    move v1, v8

    :goto_6
    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_margin_right:I

    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginRight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_margin_bottom:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    if-ne v1, v3, :cond_7

    goto :goto_7

    :cond_7
    move v9, v8

    :goto_7
    invoke-virtual {p0, v9}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginBottom:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_anim_enable:I

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimEnable:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_bounce_enable:I

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorBounceEnable:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_anim_duration:I

    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    int-to-long v3, p2

    iput-wide v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimDuration:J

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_indicator_gravity:I

    const/16 v1, 0x50

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorGravity:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_underline_color:I

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_underline_height:I

    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineHeight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_underline_gravity:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineGravity:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_divider_color:I

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_divider_width:I

    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_divider_padding:I

    const/high16 v1, 0x41400000    # 12.0f

    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPadding:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_textsize:I

    const/high16 v1, 0x41500000    # 13.0f

    invoke-virtual {p0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z95Nf4(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextsize:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_textSelectColor:I

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextSelectColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_textUnselectColor:I

    const-string v1, "nVq"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextUnselectColor:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_textBold:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextBold:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_textAllCaps:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextAllCaps:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_iconVisible:I

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconVisible:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_iconGravity:I

    const/16 v0, 0x30

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_iconWidth:I

    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_iconHeight:I

    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconHeight:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_iconMargin:I

    const/high16 v0, 0x40200000    # 2.5f

    invoke-virtual {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_tab_space_equal:I

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabSpaceEqual:Z

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_tab_width:I

    invoke-virtual {p0, v7}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabWidth:F

    sget p2, LvUK9P3/tRH2F4/cqs4C8/R$styleable;->CommonTabLayout_tl_tab_padding:I

    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabSpaceEqual:Z

    if-nez v0, :cond_9

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabWidth:F

    cmpl-float v0, v0, v8

    if-lez v0, :cond_8

    goto :goto_8

    :cond_8
    invoke-virtual {p0, v6}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v0

    goto :goto_9

    :cond_9
    :goto_8
    invoke-virtual {p0, v8}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result v0

    :goto_9
    int-to-float v0, v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabPadding:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private wH9Aa8(I)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-ge v1, v2, :cond_5

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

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

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    if-eqz v4, :cond_2

    iget v6, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextSelectColor:I

    goto :goto_3

    :cond_2
    iget v6, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextUnselectColor:I

    :goto_3
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTextColor(I)V

    sget v6, LvUK9P3/tRH2F4/cqs4C8/R$id;->iv_tab_icon:I

    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    iget-object v6, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;

    if-eqz v4, :cond_3

    invoke-interface {v6}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabSelectedIcon()I

    move-result v6

    goto :goto_4

    :cond_3
    invoke-interface {v6}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabUnselectedIcon()I

    move-result v6

    :goto_4
    invoke-virtual {v2, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextBold:I

    if-ne v2, v3, :cond_4

    invoke-virtual {v5}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/text/TextPaint;->setFakeBoldText(Z)V

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_5
    return-void
.end method

.method private x7wVf7()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v2

    int-to-float v2, v2

    iput v2, v1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->left:F

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v0

    int-to-float v0, v0

    iput v0, v1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->right:F

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastTab:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v2

    int-to-float v2, v2

    iput v2, v1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->left:F

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v0

    int-to-float v0, v0

    iput v0, v1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->right:F

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget v0, v0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->left:F

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget v1, v1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->left:F

    cmpl-float v0, v0, v1

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget v0, v0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->right:F

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget v1, v1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->right:F

    cmpl-float v0, v0, v1

    if-nez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

    goto :goto_2

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mValueAnimator:Landroid/animation/ValueAnimator;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentP:LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setObjectValues([Ljava/lang/Object;)V

    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorBounceEnable:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mValueAnimator:Landroid/animation/ValueAnimator;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mInterpolator:Landroid/view/animation/OvershootInterpolator;

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    :cond_2
    iget-wide v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimDuration:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-gez v0, :cond_4

    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorBounceEnable:Z

    if-eqz v0, :cond_3

    const-wide/16 v0, 0x1f4

    goto :goto_1

    :cond_3
    const-wide/16 v0, 0xfa

    :goto_1
    iput-wide v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimDuration:J

    :cond_4
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mValueAnimator:Landroid/animation/ValueAnimator;

    iget-wide v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimDuration:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mValueAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    :goto_2
    return-void
.end method


# virtual methods
.method public getCurrentTab()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerColor:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPadding:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerWidth:F

    return v0
.end method

.method public getIconGravity()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    return v0
.end method

.method public getIconHeight()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconHeight:F

    return v0
.end method

.method public getIconMargin()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    return v0
.end method

.method public getIconView(I)Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    sget v0, LvUK9P3/tRH2F4/cqs4C8/R$id;->iv_tab_icon:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    return-object p1
.end method

.method public getIconWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconWidth:F

    return v0
.end method

.method public getIndicatorAnimDuration()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimDuration:J

    return-wide v0
.end method

.method public getIndicatorColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorColor:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginBottom:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginLeft:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginRight:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabPadding:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabWidth:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextBold:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextSelectColor:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextUnselectColor:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextsize:F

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
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineColor:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineHeight:F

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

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

.method public isIconVisible()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconVisible:Z

    return v0
.end method

.method public isIndicatorAnimEnable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimEnable:Z

    return v0
.end method

.method public isIndicatorBounceEnable()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorBounceEnable:Z

    return v0
.end method

.method public isTabSpaceEqual()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabSpaceEqual:Z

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
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextAllCaps:Z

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
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    const/4 v0, 0x0

    :goto_1
    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-ge v0, v1, :cond_4

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    const/4 v2, 0x3

    const/4 v3, 0x0

    if-ne v1, v2, :cond_1

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$layout;->layout_tab_left:I

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    goto :goto_2

    :cond_1
    const/4 v2, 0x5

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$layout;->layout_tab_right:I

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    goto :goto_2

    :cond_2
    const/16 v2, 0x50

    if-ne v1, v2, :cond_3

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$layout;->layout_tab_bottom:I

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    goto :goto_2

    :cond_3
    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$layout;->layout_tab_top:I

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    invoke-direct {p0, v0, v1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->addTab(ILandroid/view/View;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_4
    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

    return-void
.end method

.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, p1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->left:F

    float-to-int v2, v2

    iput v2, v1, Landroid/graphics/Rect;->left:I

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, p1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->right:F

    float-to-int v2, v2

    iput v2, v1, Landroid/graphics/Rect;->right:I

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-gez v1, :cond_1

    goto :goto_1

    :cond_1
    iget p1, p1, LvUK9P3/tRH2F4/cqs4C8/tuzfY6$kQiPk4;->left:F

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    sub-float/2addr v0, v1

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    add-float/2addr p1, v0

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    float-to-int p1, p1

    iput p1, v0, Landroid/graphics/Rect;->left:I

    iget-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v0, p1, Landroid/graphics/Rect;->left:I

    int-to-float v0, v0

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    add-float/2addr v0, v1

    float-to-int v0, v0

    iput v0, p1, Landroid/graphics/Rect;->right:I

    :goto_1
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_d

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-gtz v0, :cond_1

    goto/16 :goto_5

    :cond_1
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->getHeight()I

    move-result v6

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->getPaddingLeft()I

    move-result v7

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerWidth:F

    const/4 v8, 0x0

    cmpl-float v1, v0, v8

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-lez v1, :cond_2

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPaint:Landroid/graphics/Paint;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    move v11, v9

    :goto_1
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    sub-int/2addr v0, v10

    if-ge v11, v0, :cond_2

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v11}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v1

    add-int/2addr v1, v7

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPadding:F

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v0

    add-int/2addr v0, v7

    int-to-float v3, v0

    int-to-float v0, v6

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPadding:F

    sub-float v4, v0, v4

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPaint:Landroid/graphics/Paint;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_1

    :cond_2
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineHeight:F

    cmpl-float v0, v0, v8

    const/16 v11, 0x50

    if-lez v0, :cond_4

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mRectPaint:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineGravity:I

    if-ne v0, v11, :cond_3

    int-to-float v1, v7

    int-to-float v4, v6

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineHeight:F

    sub-float v2, v4, v0

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getWidth()I

    move-result v0

    add-int/2addr v0, v7

    int-to-float v3, v0

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mRectPaint:Landroid/graphics/Paint;

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    goto :goto_2

    :cond_3
    int-to-float v1, v7

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getWidth()I

    move-result v0

    add-int/2addr v0, v7

    int-to-float v3, v0

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineHeight:F

    iget-object v5, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mRectPaint:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_4
    :goto_2
    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimEnable:Z

    if-eqz v0, :cond_5

    iget-boolean v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIsFirstDraw:Z

    if-eqz v0, :cond_6

    iput-boolean v9, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIsFirstDraw:Z

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->gvsk83()V

    goto :goto_3

    :cond_5
    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->gvsk83()V

    :cond_6
    :goto_3
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    const/4 v1, 0x2

    if-ne v0, v10, :cond_7

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    cmpl-float v0, v0, v8

    if-lez v0, :cond_d

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePaint:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorColor:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v2, v7

    int-to-float v2, v2

    int-to-float v3, v6

    invoke-virtual {v0, v2, v3}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    div-int/2addr v2, v1

    add-int/2addr v2, v7

    iget-object v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->right:I

    div-int/2addr v4, v1

    add-int/2addr v2, v4

    int-to-float v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    sub-float v2, v3, v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v1, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v1

    int-to-float v1, v7

    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePath:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTrianglePaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto/16 :goto_5

    :cond_7
    if-ne v0, v1, :cond_b

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    cmpg-float v0, v0, v8

    if-gez v0, :cond_8

    int-to-float v0, v6

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    sub-float/2addr v0, v1

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginBottom:F

    sub-float/2addr v0, v1

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    :cond_8
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    cmpl-float v1, v0, v8

    if-lez v1, :cond_d

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

    cmpg-float v2, v1, v8

    const/high16 v3, 0x40000000    # 2.0f

    if-ltz v2, :cond_9

    div-float v2, v0, v3

    cmpl-float v1, v1, v2

    if-lez v1, :cond_a

    :cond_9
    div-float/2addr v0, v3

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

    :cond_a
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginLeft:F

    float-to-int v1, v1

    add-int/2addr v1, v7

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    float-to-int v2, v2

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v3

    int-to-float v3, v7

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginRight:F

    sub-float/2addr v3, v4

    float-to-int v3, v3

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    add-float/2addr v4, v5

    float-to-int v4, v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setBounds(IIII)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_5

    :cond_b
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    cmpl-float v0, v0, v8

    if-lez v0, :cond_d

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorColor:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorGravity:I

    if-ne v0, v11, :cond_c

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginLeft:F

    float-to-int v1, v1

    add-int/2addr v1, v7

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    float-to-int v2, v2

    sub-int v2, v6, v2

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginBottom:F

    float-to-int v3, v3

    sub-int/2addr v2, v3

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginRight:F

    float-to-int v3, v3

    sub-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginBottom:F

    float-to-int v3, v3

    sub-int/2addr v6, v3

    invoke-virtual {v0, v1, v2, v7, v6}, Landroid/graphics/drawable/GradientDrawable;->setBounds(IIII)V

    goto :goto_4

    :cond_c
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginLeft:F

    float-to-int v1, v1

    add-int/2addr v1, v7

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v2

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    float-to-int v2, v2

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorRect:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->right:I

    add-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginRight:F

    float-to-int v3, v3

    sub-int/2addr v7, v3

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    float-to-int v3, v3

    iget v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    float-to-int v4, v4

    add-int/2addr v3, v4

    invoke-virtual {v0, v1, v2, v7, v3}, Landroid/graphics/drawable/GradientDrawable;->setBounds(IIII)V

    :goto_4
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    iget v1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorDrawable:Landroid/graphics/drawable/GradientDrawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->draw(Landroid/graphics/Canvas;)V

    :cond_d
    :goto_5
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

    const-string v0, "nVV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    const-string v0, "nVv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    if-lez v0, :cond_1

    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    invoke-direct {p0, v0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->wH9Aa8(I)V

    :cond_1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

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

    const-string v1, "nVM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-super {p0}, Landroid/widget/FrameLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v1, "nVk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    iput v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mLastTab:I

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mCurrentTab:I

    invoke-direct {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->wH9Aa8(I)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mFragmentChangeManager:LvUK9P3/tRH2F4/cqs4C8/zQOAa7/mDSxG2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/zQOAa7/mDSxG2;->setFragments(I)V

    :cond_1
    iget-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimEnable:Z

    if-eqz p1, :cond_2

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->x7wVf7()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

    :goto_1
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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerPadding:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mDividerWidth:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

    return-void
.end method

.method public setIconGravity(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->notifyDataSetChanged()V

    return-void
.end method

.method public setIconHeight(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconHeight:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

    return-void
.end method

.method public setIconMargin(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

    return-void
.end method

.method public setIconVisible(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconVisible:Z

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

    return-void
.end method

.method public setIconWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconWidth:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

    return-void
.end method

.method public setIndicatorAnimDuration(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimDuration:J

    return-void
.end method

.method public setIndicatorAnimEnable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorAnimEnable:Z

    return-void
.end method

.method public setIndicatorBounceEnable(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorBounceEnable:Z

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorCornerRadius:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorGravity:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorHeight:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginLeft:F

    invoke-virtual {p0, p2}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginTop:F

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginRight:F

    invoke-virtual {p0, p4}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorMarginBottom:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorStyle:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIndicatorWidth:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

    return-void
.end method

.method public setMsgMargin(IFF)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    sget v1, LvUK9P3/tRH2F4/cqs4C8/R$id;->rtv_msg_tip:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    if-eqz v1, :cond_8

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$id;->tv_tab_title:I

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextPaint:Landroid/graphics/Paint;

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextsize:F

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->descent()F

    move-result v0

    iget-object v2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextPaint:Landroid/graphics/Paint;

    invoke-virtual {v2}, Landroid/graphics/Paint;->ascent()F

    move-result v2

    sub-float/2addr v0, v2

    invoke-virtual {v1}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconHeight:F

    iget-boolean v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconVisible:Z

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    cmpg-float v4, v3, v5

    if-gtz v4, :cond_2

    iget-object v3, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;

    invoke-interface {p1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;->getTabSelectedIcon()I

    move-result p1

    invoke-virtual {v3, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result p1

    int-to-float v3, p1

    :cond_2
    iget v5, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconMargin:F

    :cond_3
    iget p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    const/16 v4, 0x30

    if-eq p1, v4, :cond_6

    const/16 v4, 0x50

    if-ne p1, v4, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p0, p2}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    iput p1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mHeight:I

    if-lez p1, :cond_5

    int-to-float p1, p1

    invoke-static {v0, v3}, Ljava/lang/Math;->max(FF)F

    move-result p2

    sub-float/2addr p1, p2

    float-to-int p1, p1

    div-int/lit8 p1, p1, 0x2

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p2

    sub-int/2addr p1, p2

    goto :goto_1

    :cond_5
    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    :goto_1
    iput p1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    goto :goto_4

    :cond_6
    :goto_2
    invoke-virtual {p0, p2}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    iput p1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mHeight:I

    if-lez p1, :cond_7

    int-to-float p1, p1

    sub-float/2addr p1, v0

    sub-float/2addr p1, v3

    sub-float/2addr p1, v5

    float-to-int p1, p1

    div-int/lit8 p1, p1, 0x2

    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p2

    sub-int/2addr p1, p2

    goto :goto_3

    :cond_7
    invoke-virtual {p0, p3}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    :goto_3
    iput p1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    :goto_4
    invoke-virtual {v1, v2}, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_8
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
    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mListener:LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    return-void
.end method

.method public setTabData(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabEntitys:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->notifyDataSetChanged()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "nVg"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setTabData(Ljava/util/ArrayList;Landroidx/fragment/app/FragmentActivity;ILjava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LvUK9P3/tRH2F4/cqs4C8/tesxu8/lE0ST8;",
            ">;",
            "Landroidx/fragment/app/FragmentActivity;",
            "I",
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
    new-instance v0, LvUK9P3/tRH2F4/cqs4C8/zQOAa7/mDSxG2;

    invoke-virtual {p2}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object p2

    invoke-direct {v0, p2, p3, p4}, LvUK9P3/tRH2F4/cqs4C8/zQOAa7/mDSxG2;-><init>(Landroidx/fragment/app/FragmentManager;ILjava/util/ArrayList;)V

    iput-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mFragmentChangeManager:LvUK9P3/tRH2F4/cqs4C8/zQOAa7/mDSxG2;

    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->setTabData(Ljava/util/ArrayList;)V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabPadding:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabSpaceEqual:Z

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabWidth:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    iput-boolean p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextAllCaps:Z

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextBold:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextSelectColor:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextUnselectColor:I

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z95Nf4(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTextsize:F

    invoke-direct {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->bFn2n0()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineColor:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineGravity:I

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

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
    invoke-virtual {p0, p1}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mUnderlineHeight:F

    invoke-virtual {p0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->invalidate()V

    return-void
.end method

.method public showDot(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->showMsg(II)V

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
    iget v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabCount:I

    const/4 v1, 0x1

    if-lt p1, v0, :cond_1

    add-int/lit8 p1, v0, -0x1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mTabsContainer:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    sget v2, LvUK9P3/tRH2F4/cqs4C8/R$id;->rtv_msg_tip:I

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;

    if-eqz v0, :cond_6

    invoke-static {v0, p2}, LvUK9P3/tRH2F4/cqs4C8/zQOAa7/kwlni0;->show(LvUK9P3/tRH2F4/cqs4C8/daLbx7/dugmz6;I)V

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mInitSetMap:Landroid/util/SparseArray;

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_2

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mInitSetMap:Landroid/util/SparseArray;

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_2

    return-void

    :cond_2
    iget-boolean p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconVisible:Z

    if-nez p2, :cond_3

    const/high16 p2, 0x40000000    # 2.0f

    invoke-virtual {p0, p1, p2, p2}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->setMsgMargin(IFF)V

    goto :goto_3

    :cond_3
    iget p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mIconGravity:I

    const/4 v0, 0x3

    const/4 v2, 0x0

    if-eq p2, v0, :cond_5

    const/4 v0, 0x5

    if-ne p2, v0, :cond_4

    goto :goto_1

    :cond_4
    move p2, v2

    goto :goto_2

    :cond_5
    :goto_1
    const/high16 p2, 0x40800000    # 4.0f

    :goto_2
    invoke-virtual {p0, p1, v2, p2}, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->setMsgMargin(IFF)V

    :goto_3
    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mInitSetMap:Landroid/util/SparseArray;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_6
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
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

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
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/tuzfY6;->mContext:Landroid/content/Context;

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
