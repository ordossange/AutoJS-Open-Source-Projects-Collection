.class public LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
.super Landroid/widget/RelativeLayout;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;


# static fields
.field public static REFRESH_HEADER_FAILED:Ljava/lang/String;

.field public static REFRESH_HEADER_FINISH:Ljava/lang/String;

.field public static REFRESH_HEADER_LASTTIME:Ljava/lang/String;

.field public static REFRESH_HEADER_LOADING:Ljava/lang/String;

.field public static REFRESH_HEADER_PULLDOWN:Ljava/lang/String;

.field public static REFRESH_HEADER_REFRESHING:Ljava/lang/String;

.field public static REFRESH_HEADER_RELEASE:Ljava/lang/String;

.field public static REFRESH_HEADER_SECOND_FLOOR:Ljava/lang/String;


# instance fields
.field protected KEY_LAST_UPDATE_TIME:Ljava/lang/String;

.field protected mAccentColor:Ljava/lang/Integer;

.field protected mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

.field protected mArrowView:Landroid/widget/ImageView;

.field protected mBackgroundColor:I

.field protected mEnableLastTime:Z

.field protected mFinishDuration:I

.field protected mFormat:Ljava/text/DateFormat;

.field protected mLastTime:Ljava/util/Date;

.field protected mLastUpdateText:Landroid/widget/TextView;

.field protected mPaddingBottom:I

.field protected mPaddingTop:I

.field protected mPrimaryColor:Ljava/lang/Integer;

.field protected mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

.field protected mProgressView:Landroid/widget/ImageView;

.field protected mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

.field protected mShared:Landroid/content/SharedPreferences;

.field protected mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

.field protected mTitleText:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "Dnqn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_FAILED:Ljava/lang/String;

    const-string v0, "DnqD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_FINISH:Ljava/lang/String;

    const-string v0, "Dnq7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LASTTIME:Ljava/lang/String;

    const-string v0, "Dnq8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LOADING:Ljava/lang/String;

    const-string v0, "Dnqe"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_PULLDOWN:Ljava/lang/String;

    const-string v0, "Dnqm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_REFRESHING:Ljava/lang/String;

    const-string v0, "DnqI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_RELEASE:Ljava/lang/String;

    const-string v0, "Dnq0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_SECOND_FLOOR:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    const-string v0, "DnqL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LASTTIME:Ljava/lang/String;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFormat:Ljava/text/DateFormat;

    const/16 v0, 0x1f4

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    const/16 v0, 0x14

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const-string v0, "Dnqt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LASTTIME:Ljava/lang/String;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFormat:Ljava/text/DateFormat;

    const/16 v0, 0x1f4

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    const/16 v0, 0x14

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    invoke-direct {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-string p3, "Dnqx"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    sget-object p3, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    new-instance p3, Ljava/text/SimpleDateFormat;

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LASTTIME:Ljava/lang/String;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-direct {p3, v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFormat:Ljava/text/DateFormat;

    const/16 p3, 0x1f4

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    const/16 p3, 0x14

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    const/4 p3, 0x1

    iput-boolean p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    invoke-direct {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const-string p3, "Dnq2"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    sget-object p3, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    new-instance p3, Ljava/text/SimpleDateFormat;

    sget-object p4, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LASTTIME:Ljava/lang/String;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-direct {p3, p4, v0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFormat:Ljava/text/DateFormat;

    const/16 p3, 0x1f4

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    const/16 p3, 0x14

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    const/4 p3, 0x1

    iput-boolean p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    invoke-direct {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;

    invoke-direct {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;-><init>()V

    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const v2, 0x1020018

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setId(I)V

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object v5, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_PULLDOWN:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    const v5, -0x99999a

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    const v6, -0x838384

    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setTextColor(I)V

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v6, -0x2

    invoke-direct {v4, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    iget-object v7, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v1, v7, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v4, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    iget-object v7, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {v1, v7, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v7, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {v7, v6, v6}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v6, 0xd

    invoke-virtual {v7, v6}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {p0, v1, v7}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Landroid/widget/RelativeLayout$LayoutParams;

    const/high16 v6, 0x41a00000    # 20.0f

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v7

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v8

    invoke-direct {v1, v7, v8}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v7, 0xf

    invoke-virtual {v1, v7}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    const/4 v8, 0x0

    invoke-virtual {v1, v8, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    new-instance v9, Landroid/widget/ImageView;

    invoke-direct {v9, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v9, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p0, v9, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v9, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {v9, v1}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v9, v7}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v9, v8, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    new-instance v7, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v7}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {v2, v7}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p0, v2, v9}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->isInEditMode()Z

    move-result v2

    const/16 v7, 0x8

    if-eqz v2, :cond_1

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v2, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object v10, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_REFRESHING:Ljava/lang/String;

    invoke-virtual {v2, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v2, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_1
    sget-object v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader:[I

    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlTextTimeMarginTop:I

    const/4 v10, 0x0

    invoke-virtual {v0, v10}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v10

    invoke-virtual {p2, v2, v10}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v4, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsFooter_srlDrawableMarginRight:I

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v4

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v9, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    iget v2, v9, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableArrowSize:I

    iget v4, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableArrowSize:I

    iget v4, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableProgressSize:I

    iget v4, v9, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v2

    iput v2, v9, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableProgressSize:I

    iget v4, v9, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v2

    iput v2, v9, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v4, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v4, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v2, v9, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v1

    iput v1, v9, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableSize:I

    iget v2, v9, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getLayoutDimension(II)I

    move-result v1

    iput v1, v9, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlFinishDuration:I

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlEnableLastTime:I

    iget-boolean v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    invoke-static {}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->values()[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    move-result-object v1

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlClassicsSpinnerStyle:I

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    invoke-virtual {v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->ordinal()I

    move-result v4

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    aget-object v1, v1, v2

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    iget-boolean v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    if-eqz v2, :cond_2

    move v7, v8

    :cond_2
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setVisibility(I)V

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableArrow:I

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableArrow:I

    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_2

    :cond_3
    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;-><init>()V

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    filled-new-array {v5}, [I

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserColors([I)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    new-array v2, v3, [Ljava/lang/String;

    const-string v3, "DnqT"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v8

    invoke-virtual {v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserPaths([Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_2
    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableProgress:I

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    sget v2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlDrawableProgress:I

    invoke-virtual {p2, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_3

    :cond_4
    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    invoke-direct {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;-><init>()V

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    invoke-virtual {v1, v5}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->setColor(I)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_3
    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlTextSizeTitle:I

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    if-eqz v1, :cond_5

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget v3, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlTextSizeTitle:I

    invoke-static {v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result v2

    invoke-virtual {p2, v3, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v1, v8, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    goto :goto_4

    :cond_5
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    :goto_4
    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlTextSizeTime:I

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    const/high16 v2, 0x41400000    # 12.0f

    if-eqz v1, :cond_6

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    sget v3, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlTextSizeTime:I

    invoke-static {v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result v2

    invoke-virtual {p2, v3, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v1, v8, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    goto :goto_5

    :cond_6
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    :goto_5
    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlPrimaryColor:I

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_7

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlPrimaryColor:I

    invoke-virtual {p2, v1, v8}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    invoke-virtual {p0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    :cond_7
    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlAccentColor:I

    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_8

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->ClassicsHeader_srlAccentColor:I

    invoke-virtual {p2, v1, v8}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    invoke-virtual {p0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    :cond_8
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingTop()I

    move-result p2

    if-nez p2, :cond_a

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingBottom()I

    move-result p2

    if-nez p2, :cond_9

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingLeft()I

    move-result p2

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v1

    iput v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingRight()I

    move-result v2

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    invoke-virtual {p0, p2, v1, v2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPadding(IIII)V

    goto :goto_6

    :cond_9
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingLeft()I

    move-result p2

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingRight()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingBottom()I

    move-result v2

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    invoke-virtual {p0, p2, v0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPadding(IIII)V

    goto :goto_6

    :cond_a
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingBottom()I

    move-result p2

    if-nez p2, :cond_b

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingLeft()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingTop()I

    move-result v1

    iput v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingRight()I

    move-result v2

    invoke-virtual {v0, v6}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    invoke-virtual {p0, p2, v1, v2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPadding(IIII)V

    goto :goto_6

    :cond_b
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingTop()I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingBottom()I

    move-result p2

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    :goto_6
    :try_start_0
    instance-of p2, p1, Landroidx/fragment/app/FragmentActivity;

    if-eqz p2, :cond_c

    move-object p2, p1

    check-cast p2, Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {p2}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object p2

    if-eqz p2, :cond_c

    invoke-virtual {p2}, Landroidx/fragment/app/FragmentManager;->getFragments()Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_c

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_c

    new-instance p2, Ljava/util/Date;

    invoke-direct {p2}, Ljava/util/Date;-><init>()V

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setLastUpdateTime(Ljava/util/Date;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_c
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    const-string p2, "DnqY"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v8}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mShared:Landroid/content/SharedPreferences;

    new-instance p1, Ljava/util/Date;

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mShared:Landroid/content/SharedPreferences;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-interface {p2, v0, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    invoke-direct {p1, v0, v1}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setLastUpdateTime(Ljava/util/Date;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    return-object v0
.end method

.method public getLastUpdateText()Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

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
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->stop()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    instance-of v0, p1, Landroid/graphics/drawable/Animatable;

    if-eqz v0, :cond_2

    check-cast p1, Landroid/graphics/drawable/Animatable;

    invoke-interface {p1}, Landroid/graphics/drawable/Animatable;->stop()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 v0, 0x12c

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    :goto_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    if-eqz p2, :cond_3

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_FINISH:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastTime:Ljava/util/Date;

    if-eqz p1, :cond_4

    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setLastUpdateTime(Ljava/util/Date;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    goto :goto_2

    :cond_3
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_FAILED:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    :goto_2
    iget p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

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
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iget p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mBackgroundColor:I

    invoke-interface {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForHeader(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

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

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingLeft()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingRight()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPadding(IIII)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingLeft()I

    move-result v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingTop:I

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getPaddingRight()I

    move-result v2

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPaddingBottom:I

    invoke-virtual {p0, v0, v1, v2, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPadding(IIII)V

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
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->start()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    instance-of p2, p1, Landroid/graphics/drawable/Animatable;

    if-eqz p2, :cond_2

    check-cast p1, Landroid/graphics/drawable/Animatable;

    invoke-interface {p1}, Landroid/graphics/drawable/Animatable;->start()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const p2, 0x470ca000    # 36000.0f

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/32 p2, 0x186a0

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    :goto_1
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
    return-void
.end method

.method public onStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object p1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    invoke-virtual {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/4 p2, 0x0

    const/4 p3, 0x0

    const/16 v0, 0x8

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_2

    :pswitch_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    iget-boolean p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    if-eqz p2, :cond_1

    const/4 v0, 0x4

    :cond_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_LOADING:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :pswitch_1
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object p3, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_SECOND_FLOOR:Ljava/lang/String;

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    goto :goto_2

    :pswitch_2
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_RELEASE:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p2, 0x43340000    # 180.0f

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    goto :goto_2

    :pswitch_3
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_REFRESHING:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_2

    :pswitch_4
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    iget-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    if-eqz v1, :cond_2

    move v1, p3

    goto :goto_1

    :cond_2
    move v1, v0

    :goto_1
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    :pswitch_5
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->REFRESH_HEADER_PULLDOWN:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mAccentColor:Ljava/lang/Integer;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    if-eqz v0, :cond_1

    filled-new-array {p1}, [I

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserColors([I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;->setColor(I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    const v1, 0xffffff

    and-int/2addr p1, v1

    const/high16 v1, -0x34000000    # -3.3554432E7f

    or-int/2addr p1, v1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    return-object p0
.end method

.method public setAccentColorId(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    return-object p0
.end method

.method public setArrowBitmap(Landroid/graphics/Bitmap;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-object p0
.end method

.method public setArrowDrawable(Landroid/graphics/drawable/Drawable;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-object p0
.end method

.method public setArrowResource(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-object p0
.end method

.method public setDrawableArrowSize(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setDrawableArrowSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableArrowSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setDrawableMarginRight(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setDrawableMarginRightPx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableMarginRightPx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    iput p1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setDrawableProgressSize(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setDrawableProgressSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableProgressSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setDrawableSize(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setDrawableSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    move-result-object p1

    return-object p1
.end method

.method public setDrawableSizePx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mArrowView:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setEnableLastTime(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mEnableLastTime:Z

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    const/16 p1, 0x8

    :goto_1
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_2

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_2
    return-object p0
.end method

.method public setFinishDuration(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFinishDuration:I

    return-object p0
.end method

.method public setLastUpdateText(Ljava/lang/CharSequence;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastTime:Ljava/util/Date;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-object p0
.end method

.method public setLastUpdateTime(Ljava/util/Date;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastTime:Ljava/util/Date;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFormat:Ljava/text/DateFormat;

    invoke-virtual {v1, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mShared:Landroid/content/SharedPreferences;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mShared:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->KEY_LAST_UPDATE_TIME:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_1
    return-object p0
.end method

.method public setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPrimaryColor:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mBackgroundColor:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPrimaryColor:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-interface {p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForHeader(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setPrimaryColorId(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    return-object p0
.end method

.method public varargs setPrimaryColors([I)V
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p1

    if-lez v0, :cond_4

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Landroid/graphics/drawable/BitmapDrawable;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPrimaryColor:Ljava/lang/Integer;

    if-nez v0, :cond_1

    aget v0, p1, v2

    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setPrimaryColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mPrimaryColor:Ljava/lang/Integer;

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mAccentColor:Ljava/lang/Integer;

    if-nez v0, :cond_4

    array-length v0, p1

    const/4 v3, 0x1

    if-le v0, v3, :cond_2

    aget p1, p1, v3

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    goto :goto_1

    :cond_2
    aget p1, p1, v2

    const/4 v0, -0x1

    if-ne p1, v0, :cond_3

    const v0, -0x99999a

    :cond_3
    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setAccentColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    :goto_1
    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mAccentColor:Ljava/lang/Integer;

    :cond_4
    return-void
.end method

.method public setProgressBitmap(Landroid/graphics/Bitmap;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-object p0
.end method

.method public setProgressDrawable(Landroid/graphics/drawable/Drawable;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-object p0
.end method

.method public setProgressResource(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/zDOJN4;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mProgressView:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-object p0
.end method

.method public setSpinnerStyle(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object p0
.end method

.method public setTextSizeTime(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setTextSizeTime(IF)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {v0, p1, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setTextSizeTitle(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setTextSizeTitle(IF)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mTitleText:Landroid/widget/TextView;

    invoke-virtual {v0, p1, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
    return-object p0
.end method

.method public setTextTimeMarginTop(F)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->setTextTimeMarginTopPx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;

    move-result-object p1

    return-object p1
.end method

.method public setTextTimeMarginTopPx(I)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p0
.end method

.method public setTimeFormat(Ljava/text/DateFormat;)LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mFormat:Ljava/text/DateFormat;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastTime:Ljava/util/Date;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;->mLastUpdateText:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-object p0
.end method
