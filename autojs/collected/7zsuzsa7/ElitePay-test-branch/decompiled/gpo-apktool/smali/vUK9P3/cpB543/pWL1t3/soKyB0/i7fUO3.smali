.class public LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;
.super Landroid/widget/FrameLayout;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;,
        LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;,
        LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$uVXTH1;
    }
.end annotation


# static fields
.field private static final DEFAULT_SCRIM_COLOR:I = -0x67000000

.field private static final DEFAULT_SCROLL_THRESHOLD:F = 0.3f

.field public static final EDGE_ALL:I = 0xb

.field public static final EDGE_BOTTOM:I = 0x8

.field private static final EDGE_FLAGS:[I

.field public static final EDGE_LEFT:I = 0x1

.field public static final EDGE_RIGHT:I = 0x2

.field private static final FULL_ALPHA:I = 0xff

.field private static final MIN_FLING_VELOCITY:I = 0x190

.field private static final OVERSCROLL_DISTANCE:I = 0xa

.field public static final STATE_DRAGGING:I = 0x1

.field public static final STATE_IDLE:I = 0x0

.field public static final STATE_SETTLING:I = 0x2


# instance fields
.field private isFull:Z

.field private mActivity:Landroid/app/Activity;

.field private mContentLeft:I

.field private mContentTop:I

.field private mContentView:Landroid/view/View;

.field private mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

.field private mEdgeFlag:I

.field private mEnable:Z

.field private mInLayout:Z

.field private mListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;",
            ">;"
        }
    .end annotation
.end field

.field private mScrimColor:I

.field private mScrimOpacity:F

.field private mScrollPercent:F

.field private mScrollThreshold:F

.field private mShadowBottom:Landroid/graphics/drawable/Drawable;

.field private mShadowLeft:Landroid/graphics/drawable/Drawable;

.field private mShadowRight:Landroid/graphics/drawable/Drawable;

.field private mTmpRect:Landroid/graphics/Rect;

.field private mTrackingEdge:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x8

    const/16 v1, 0xb

    const/4 v2, 0x1

    const/4 v3, 0x2

    filled-new-array {v2, v3, v0, v1}, [I

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->EDGE_FLAGS:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const v0, 0x3e99999a    # 0.3f

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrollThreshold:F

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEnable:Z

    const/high16 v1, -0x67000000

    iput v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimColor:I

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTmpRect:Landroid/graphics/Rect;

    const/4 v1, 0x0

    if-eqz p4, :cond_1

    new-instance v2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;

    invoke-direct {v2, p0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;-><init>(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$1;)V

    invoke-static {p0, v2, p4}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->create(Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;Z)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p4

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    goto :goto_1

    :cond_1
    new-instance p4, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;

    invoke-direct {p4, p0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$tPd4z4;-><init>(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$1;)V

    invoke-static {p0, p4}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->create(Landroid/view/ViewGroup;LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55$havKA1;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    move-result-object p4

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    :goto_1
    sget-object p4, LvUK9P3/cpB543/pWL1t3/R$styleable;->SwipeBackLayout:[I

    sget v1, LvUK9P3/cpB543/pWL1t3/R$style;->SwipeBackLayout:I

    invoke-virtual {p1, p2, p4, p3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/cpB543/pWL1t3/R$styleable;->SwipeBackLayout_edge_size:I

    const/4 p3, -0x1

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    if-lez p2, :cond_2

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->setEdgeSize(I)V

    :cond_2
    sget-object p2, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->EDGE_FLAGS:[I

    sget p3, LvUK9P3/cpB543/pWL1t3/R$styleable;->SwipeBackLayout_edge_flag:I

    const/4 p4, 0x0

    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p3

    aget p2, p2, p3

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->setEdgeTrackingEnabled(I)V

    sget p2, LvUK9P3/cpB543/pWL1t3/R$styleable;->SwipeBackLayout_shadow_left:I

    sget p3, LvUK9P3/cpB543/pWL1t3/R$drawable;->bga_sbl_shadow:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p0, p2, v0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->setShadow(II)V

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 p2, 0x43c80000    # 400.0f

    mul-float/2addr p1, p2

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {p2, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setMinVelocity(F)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    const/high16 p3, 0x40000000    # 2.0f

    mul-float/2addr p1, p3

    invoke-virtual {p2, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setMaxVelocity(F)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/cpB543/pWL1t3/R$attr;->SwipeBackLayoutStyle:I

    invoke-direct {p0, p1, p2, v0, p3}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEdgeFlag:I

    return p0
.end method

.method static synthetic access$1002(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentLeft:I

    return p1
.end method

.method static synthetic access$1102(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentTop:I

    return p1
.end method

.method static synthetic access$1200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrollThreshold:F

    return p0
.end method

.method static synthetic access$200(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTrackingEdge:I

    return p0
.end method

.method static synthetic access$302(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTrackingEdge:I

    return p1
.end method

.method static synthetic access$400(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mListeners:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrollPercent:F

    return p0
.end method

.method static synthetic access$502(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;F)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrollPercent:F

    return p1
.end method

.method static synthetic access$600(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    return-object p0
.end method

.method static synthetic access$700(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method static synthetic access$800(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method static synthetic access$900(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;)Landroid/graphics/drawable/Drawable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    return-object p0
.end method

.method private drawShadow(Landroid/graphics/Canvas;Landroid/view/View;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTmpRect:Landroid/graphics/Rect;

    invoke-virtual {p2, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEdgeFlag:I

    and-int/lit8 p2, p2, 0x1

    const/high16 v1, 0x437f0000    # 255.0f

    if-eqz p2, :cond_1

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    iget v2, v0, Landroid/graphics/Rect;->left:I

    iget-object v3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v3

    sub-int/2addr v2, v3

    iget v3, v0, Landroid/graphics/Rect;->top:I

    iget v4, v0, Landroid/graphics/Rect;->left:I

    iget v5, v0, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {p2, v2, v3, v4, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimOpacity:F

    mul-float/2addr v2, v1

    float-to-int v2, v2

    invoke-virtual {p2, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_1
    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEdgeFlag:I

    and-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_2

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    iget v2, v0, Landroid/graphics/Rect;->right:I

    iget v3, v0, Landroid/graphics/Rect;->top:I

    iget v4, v0, Landroid/graphics/Rect;->right:I

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v5

    add-int/2addr v4, v5

    iget v5, v0, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {p2, v2, v3, v4, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimOpacity:F

    mul-float/2addr v2, v1

    float-to-int v2, v2

    invoke-virtual {p2, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_2
    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEdgeFlag:I

    and-int/lit8 p2, p2, 0x8

    if-eqz p2, :cond_3

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    iget v2, v0, Landroid/graphics/Rect;->left:I

    iget v3, v0, Landroid/graphics/Rect;->bottom:I

    iget v4, v0, Landroid/graphics/Rect;->right:I

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v5

    add-int/2addr v0, v5

    invoke-virtual {p2, v2, v3, v4, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimOpacity:F

    mul-float/2addr v0, v1

    float-to-int v0, v0

    invoke-virtual {p2, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_3
    return-void
.end method

.method private pIY6U0(Landroid/graphics/Canvas;Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimColor:I

    const/high16 v1, -0x1000000

    and-int/2addr v1, v0

    ushr-int/lit8 v1, v1, 0x18

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimOpacity:F

    mul-float/2addr v1, v2

    float-to-int v1, v1

    shl-int/lit8 v1, v1, 0x18

    const v2, 0xffffff

    and-int/2addr v0, v2

    or-int/2addr v0, v1

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTrackingEdge:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getHeight()I

    move-result v1

    invoke-virtual {p1, v3, v3, p2, v1}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    goto :goto_1

    :cond_1
    and-int/lit8 v2, v1, 0x2

    if-eqz v2, :cond_2

    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getRight()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getHeight()I

    move-result v2

    invoke-virtual {p1, p2, v3, v1, v2}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    goto :goto_1

    :cond_2
    and-int/lit8 v1, v1, 0x8

    if-eqz v1, :cond_3

    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    move-result v1

    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getRight()I

    move-result v2

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getHeight()I

    move-result v3

    invoke-virtual {p1, v1, p2, v2, v3}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    :cond_3
    :goto_1
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    return-void
.end method


# virtual methods
.method public addSwipeListener(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mListeners:Ljava/util/List;

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mListeners:Ljava/util/List;

    :cond_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mListeners:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public attachToActivity(Landroid/app/Activity;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    const v1, 0x1010054

    filled-new-array {v1}, [I

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setBackgroundResource(I)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    invoke-virtual {p0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->addView(Landroid/view/View;)V

    invoke-virtual {p0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->setContentView(Landroid/view/View;)V

    new-instance v1, LvUK9P3/cpB543/pWL1t3/soKyB0/vfUQH2;

    invoke-direct {v1, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/vfUQH2;-><init>(Landroid/app/Activity;)V

    invoke-virtual {p0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->addSwipeListener(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;)V

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method

.method public computeScroll()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrollPercent:F

    sub-float/2addr v0, v1

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimOpacity:F

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->continueSettling(Z)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Landroidx/core/view/ViewCompat;->postInvalidateOnAnimation(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method protected drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    if-ne p2, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    move-result p3

    iget p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimOpacity:F

    const/4 v1, 0x0

    cmpl-float p4, p4, v1

    if-lez p4, :cond_2

    if-eqz v0, :cond_2

    iget-object p4, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {p4}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->getViewDragState()I

    move-result p4

    if-eqz p4, :cond_2

    invoke-direct {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->drawShadow(Landroid/graphics/Canvas;Landroid/view/View;)V

    invoke-direct {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->pIY6U0(Landroid/graphics/Canvas;Landroid/view/View;)V

    :cond_2
    return p3
.end method

.method public getDragHelper()LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    return-object v0
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEnable:Z

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    :try_start_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->shouldInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    return v1
.end method

.method protected onLayout(ZIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mInLayout:Z

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    if-eqz p1, :cond_1

    iget p2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentLeft:I

    iget p3, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentTop:I

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p4

    add-int/2addr p4, p2

    iget p5, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentTop:I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    add-int/2addr p5, v0

    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/View;->layout(IIII)V

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mInLayout:Z

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEnable:Z

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->processTouchEvent(Landroid/view/MotionEvent;)V

    const/4 p1, 0x1

    return p1
.end method

.method public removeSwipeListener(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mListeners:Ljava/util/List;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public requestLayout()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mInLayout:Z

    if-nez v0, :cond_1

    invoke-super {p0}, Landroid/widget/FrameLayout;->requestLayout()V

    :cond_1
    return-void
.end method

.method public scrollToFinishActivity()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEdgeFlag:I

    and-int/lit8 v3, v2, 0x1

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v0, v0, 0xa

    const/4 v1, 0x1

    iput v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTrackingEdge:I

    :goto_1
    move v1, v4

    move v4, v0

    goto :goto_2

    :cond_1
    and-int/lit8 v3, v2, 0x2

    if-eqz v3, :cond_2

    neg-int v0, v0

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    sub-int/2addr v0, v1

    add-int/lit8 v0, v0, -0xa

    const/4 v1, 0x2

    iput v1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTrackingEdge:I

    goto :goto_1

    :cond_2
    const/16 v0, 0x8

    and-int/2addr v2, v0

    if-eqz v2, :cond_3

    neg-int v1, v1

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v2

    sub-int/2addr v1, v2

    add-int/lit8 v1, v1, -0xa

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mTrackingEdge:I

    goto :goto_2

    :cond_3
    move v1, v4

    :goto_2
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    invoke-virtual {v0, v2, v4, v1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->smoothSlideViewTo(Landroid/view/View;II)Z

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->invalidate()V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mContentView:Landroid/view/View;

    return-void
.end method

.method public setEdgeSize(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setEdgeSize(I)V

    return-void
.end method

.method public setEdgeTrackingEnabled(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEdgeFlag:I

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setEdgeTrackingEnabled(I)V

    return-void
.end method

.method public setEnableGesture(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mEnable:Z

    return-void
.end method

.method public setScrimColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrimColor:I

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->invalidate()V

    return-void
.end method

.method public setScrollThresHold(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p1, v0

    if-gez v0, :cond_1

    const/4 v0, 0x0

    cmpg-float v0, p1, v0

    if-lez v0, :cond_1

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mScrollThreshold:F

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "npt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setSensitivity(Landroid/content/Context;F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mDragHelper:LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;

    invoke-virtual {v0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/sNDy55;->setSensitivity(Landroid/content/Context;F)V

    return-void
.end method

.method public setShadow(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->setShadow(Landroid/graphics/drawable/Drawable;I)V

    return-void
.end method

.method public setShadow(Landroid/graphics/drawable/Drawable;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/lit8 v0, p2, 0x1

    if-eqz v0, :cond_1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowLeft:Landroid/graphics/drawable/Drawable;

    goto :goto_1

    :cond_1
    and-int/lit8 v0, p2, 0x2

    if-eqz v0, :cond_2

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowRight:Landroid/graphics/drawable/Drawable;

    goto :goto_1

    :cond_2
    and-int/lit8 p2, p2, 0x8

    if-eqz p2, :cond_3

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->mShadowBottom:Landroid/graphics/drawable/Drawable;

    :cond_3
    :goto_1
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->invalidate()V

    return-void
.end method

.method public setSwipeListener(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3;->addSwipeListener(LvUK9P3/cpB543/pWL1t3/soKyB0/i7fUO3$jir2Q2;)V

    return-void
.end method
