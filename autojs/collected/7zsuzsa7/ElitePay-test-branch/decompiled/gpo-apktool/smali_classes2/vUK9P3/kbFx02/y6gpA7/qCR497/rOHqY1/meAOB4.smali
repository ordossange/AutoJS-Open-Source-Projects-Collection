.class public LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
.super Landroid/widget/RelativeLayout;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;


# static fields
.field public static REFRESH_FOOTER_ALLLOADED:Ljava/lang/String;

.field public static REFRESH_FOOTER_FAILED:Ljava/lang/String;

.field public static REFRESH_FOOTER_FINISH:Ljava/lang/String;

.field public static REFRESH_FOOTER_LOADING:Ljava/lang/String;

.field public static REFRESH_FOOTER_PULLUP:Ljava/lang/String;

.field public static REFRESH_FOOTER_REFRESHING:Ljava/lang/String;

.field public static REFRESH_FOOTER_RELEASE:Ljava/lang/String;


# instance fields
.field protected mAccentColor:Ljava/lang/Integer;

.field protected mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

.field protected mArrowView:Landroid/widget/ImageView;

.field protected mBackgroundColor:I

.field protected mFinishDuration:I

.field protected mNoMoreData:Z

.field protected mPaddingBottom:I

.field protected mPaddingTop:I

.field protected mPrimaryColor:Ljava/lang/Integer;

.field protected mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

.field protected mProgressView:Landroid/widget/ImageView;

.field protected mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

.field protected mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

.field protected mTitleText:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "Dnyn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_ALLLOADED:Ljava/lang/String;

    const-string v0, "DnyD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_FAILED:Ljava/lang/String;

    const-string v0, "Dny7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_FINISH:Ljava/lang/String;

    const-string v0, "Dny8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_LOADING:Ljava/lang/String;

    const-string v0, "Dnye"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_PULLUP:Ljava/lang/String;

    const-string v0, "Dnym"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_REFRESHING:Ljava/lang/String;

    const-string v0, "DnyI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_RELEASE:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    const/16 v0, 0x1f4

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    const/16 v0, 0x14

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    const/4 v1, 0x0

    invoke-direct {p0, p1, v1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    const/16 v0, 0x1f4

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    const/16 v0, 0x14

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    const/16 v0, 0x1f4

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    const/16 v0, 0x14

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    invoke-direct {p0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;

    invoke-direct {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;-><init>()V

    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    const v1, 0x1020018

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setId(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    const v2, -0x99999a

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object v3, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_PULLUP:Ljava/lang/String;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v0, v3, v3}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0xd

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {p0, v3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    const/high16 v3, 0x41a00000    # 20.0f

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v4

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v5

    invoke-direct {v0, v4, v5}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v4, 0xf

    invoke-virtual {v0, v4}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    const/4 v5, 0x0

    invoke-virtual {v0, v5, v1}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    new-instance v6, Landroid/widget/ImageView;

    invoke-direct {v6, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v6, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p0, v6, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v6, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {v6, v0}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v6, v4}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v6, v5, v1}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    new-instance v1, Landroid/widget/ImageView;

    invoke-direct {v1, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    new-instance v4, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v4}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {v1, v4}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p0, v1, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->isInEditMode()Z

    move-result v1

    const/16 v4, 0x8

    if-nez v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_1
    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlDrawableMarginRight:I

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v1

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, v6, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    iget p2, v6, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    iput p2, v0, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableArrowSize:I

    iget v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableArrowSize:I

    iget v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableProgressSize:I

    iget v1, v6, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v6, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableProgressSize:I

    iget v1, v6, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v6, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v0, v6, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v6, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v0, v6, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result p2

    iput p2, v6, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlFinishDuration:I

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    invoke-static {}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->values()[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    move-result-object p2

    sget v0, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlClassicsSpinnerStyle:I

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->ordinal()I

    move-result v1

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    aget-object p2, p2, v0

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlDrawableArrow:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    sget v0, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlDrawableArrow:I

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_2

    :cond_2
    new-instance p2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;-><init>()V

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    filled-new-array {v2}, [I

    move-result-object v0

    invoke-virtual {p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserColors([I)V

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "Dny0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v5

    invoke-virtual {p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserPaths([Ljava/lang/String;)V

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_2
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlDrawableProgress:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    sget v0, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlDrawableProgress:I

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_3

    :cond_3
    new-instance p2, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    invoke-direct {p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;-><init>()V

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    invoke-virtual {p2, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->setColor(I)V

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_3
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlTextSizeTitle:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    const/high16 v0, 0x41800000    # 16.0f

    if-eqz p2, :cond_4

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlTextSizeTitle:I

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result v0

    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p2, v5, v0}, Landroid/widget/TextView;->setTextSize(IF)V

    goto :goto_4

    :cond_4
    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setTextSize(F)V

    :goto_4
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlPrimaryColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_5

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlPrimaryColor:I

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    :cond_5
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlAccentColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_6

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlAccentColor:I

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    :cond_6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingTop()I

    move-result p1

    if-nez p1, :cond_8

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingBottom()I

    move-result p1

    if-nez p1, :cond_7

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingLeft()I

    move-result p1

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingRight()I

    move-result v0

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result p3

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    invoke-virtual {p0, p1, p2, v0, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPadding(IIII)V

    goto :goto_5

    :cond_7
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingLeft()I

    move-result p1

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingRight()I

    move-result p3

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingBottom()I

    move-result v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    invoke-virtual {p0, p1, p2, p3, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPadding(IIII)V

    goto :goto_5

    :cond_8
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingBottom()I

    move-result p1

    if-nez p1, :cond_9

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingLeft()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingTop()I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingRight()I

    move-result v0

    invoke-virtual {p3, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result p3

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    invoke-virtual {p0, p1, p2, v0, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPadding(IIII)V

    goto :goto_5

    :cond_9
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingTop()I

    move-result p1

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingBottom()I

    move-result p1

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    :goto_5
    return-void
.end method


# virtual methods
.method public getArrowView()Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    return-object v0
.end method

.method public getProgressView()Landroid/widget/ImageView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    return-object v0
.end method

.method public getSpinnerStyle()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object v0
.end method

.method public getTitleText()Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-object p0
.end method

.method public isSupportHorizontalDrag()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->stop()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 v0, 0x12c

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    :goto_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    if-eqz p2, :cond_2

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_FINISH:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_FAILED:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_2
    iget p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    return p1

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public onHorizontalDrag(FII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iget p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mBackgroundColor:I

    invoke-interface {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForFooter(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    return-void
.end method

.method protected onMeasure(II)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingLeft()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingRight()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPadding(IIII)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingLeft()I

    move-result v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getPaddingRight()I

    move-result v2

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPaddingBottom:I

    invoke-virtual {p0, v0, v1, v2, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPadding(IIII)V

    :goto_1
    invoke-super {p0, p1, p2}, Landroid/widget/RelativeLayout;->onMeasure(II)V

    return-void
.end method

.method public onPulling(FIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onReleased(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onReleasing(FIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->start()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    instance-of p2, p1, Landroid/graphics/drawable/Animatable;

    if-eqz p2, :cond_2

    check-cast p1, Landroid/graphics/drawable/Animatable;

    invoke-interface {p1}, Landroid/graphics/drawable/Animatable;->start()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const p2, 0x470ca000    # 36000.0f

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/32 p2, 0x186a0

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    :cond_3
    :goto_1
    return-void
.end method

.method public onStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    if-nez p1, :cond_1

    sget-object p1, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    invoke-virtual {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/16 p2, 0x8

    packed-switch p1, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object p3, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_REFRESHING:Ljava/lang/String;

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_1

    :pswitch_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_RELEASE:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    goto :goto_1

    :pswitch_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_LOADING:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :pswitch_3
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    :pswitch_4
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_PULLUP:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p2, 0x43340000    # 180.0f

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    :cond_1
    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mAccentColor:Ljava/lang/Integer;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->setColor(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    if-eqz v0, :cond_2

    filled-new-array {p1}, [I

    move-result-object p1

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserColors([I)V

    :cond_2
    return-object p0
.end method

.method public setAccentColorId(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    return-object p0
.end method

.method public setArrowBitmap(Landroid/graphics/Bitmap;)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-object p0
.end method

.method public setArrowDrawable(Landroid/graphics/drawable/Drawable;)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-object p0
.end method

.method public setArrowResource(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-object p0
.end method

.method public setDrawableArrowSize(F)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setDrawableArrowSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableArrowSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setDrawableMarginRight(F)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setDrawableMarginRightPx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableMarginRightPx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    iput p1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setDrawableProgressSize(F)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setDrawableProgressSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableProgressSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setDrawableSize(F)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setDrawableSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setFinishDuration(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mFinishDuration:I

    return-object p0
.end method

.method public setNoMoreData(Z)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    if-eq v0, p1, :cond_3

    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mNoMoreData:Z

    const/16 v0, 0x8

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_ALLLOADED:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_PULLUP:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mArrowView:Landroid/widget/ImageView;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->stop()V

    goto :goto_2

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 v1, 0x12c

    invoke-virtual {p1, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    :goto_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    :cond_3
    const/4 p1, 0x1

    return p1
.end method

.method public setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPrimaryColor:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mBackgroundColor:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mPrimaryColor:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForFooter(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setPrimaryColorId(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    return-object p0
.end method

.method public varargs setPrimaryColors([I)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->FixedBehind:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    if-ne v0, v1, :cond_4

    array-length v0, p1

    if-lez v0, :cond_4

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Landroid/graphics/drawable/BitmapDrawable;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    aget v0, p1, v1

    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    :cond_1
    array-length v0, p1

    const/4 v2, 0x1

    if-le v0, v2, :cond_2

    aget p1, p1, v2

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    goto :goto_1

    :cond_2
    aget p1, p1, v1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_3

    const v0, -0x99999a

    :cond_3
    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    :cond_4
    :goto_1
    return-void
.end method

.method public setProgressBitmap(Landroid/graphics/Bitmap;)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-object p0
.end method

.method public setProgressDrawable(Landroid/graphics/drawable/Drawable;)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-object p0
.end method

.method public setProgressResource(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-object p0
.end method

.method public setSpinnerStyle(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object p0
.end method

.method public setTextSizeTitle(F)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForFooter()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setTextSizeTitle(IF)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v0, p1, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForFooter()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method
