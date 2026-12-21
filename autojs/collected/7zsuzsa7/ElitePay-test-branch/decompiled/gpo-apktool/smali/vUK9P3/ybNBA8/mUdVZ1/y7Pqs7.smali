.class public LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;
.super Landroid/view/View;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;,
        LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;
    }
.end annotation


# static fields
.field private static final SCALE_CONTENT:F = 0.8f

.field private static final TIME_NUM:[Ljava/lang/String;

.field private static final VELOCITY_FLING:I = 0x5


# instance fields
.field private CENTER_CONTENT_OFFSET:F

.field private adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

.field private centerY:F

.field private context:Landroid/content/Context;

.field private dividerColor:I

.field private dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

.field private dividerWidth:I

.field private drawCenterContentStart:I

.field private drawOutContentStart:I

.field private firstLineY:F

.field private gestureDetector:Landroid/view/GestureDetector;

.field private handler:Landroid/os/Handler;

.field private initPosition:I

.field private isAlphaGradient:Z

.field private isCenterLabel:Z

.field private isLoop:Z

.field private isOptions:Z

.field private itemHeight:F

.field private itemsVisible:I

.field private label:Ljava/lang/String;

.field private lineSpacingMultiplier:F

.field private mExecutor:Ljava/util/concurrent/ScheduledExecutorService;

.field private mFuture:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field

.field private mGravity:I

.field private mOffset:I

.field private maxTextHeight:I

.field private maxTextWidth:I

.field private measuredHeight:I

.field private measuredWidth:I

.field private onItemSelectedListener:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

.field private paintCenterText:Landroid/graphics/Paint;

.field private paintIndicator:Landroid/graphics/Paint;

.field private paintOuterText:Landroid/graphics/Paint;

.field private preCurrentIndex:I

.field private previousY:F

.field private radius:I

.field private secondLineY:F

.field private selectedItem:I

.field private startTime:J

.field private textColorCenter:I

.field private textColorOut:I

.field private textSize:I

.field private textXOffset:I

.field private totalScrollY:F

.field private typeface:Landroid/graphics/Typeface;

.field private widthMeasureSpec:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0xa

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "nU2"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "nUT"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "nUY"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "nUE"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "nUA"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "nU6"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "nU5"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "nU9"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "nUr"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "nUX"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    sput-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->TIME_NUM:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isOptions:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel:Z

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    sget-object v1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    iput-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->typeface:Landroid/graphics/Typeface;

    const v1, 0x3fcccccd    # 1.6f

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    const/16 v1, 0xb

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemsVisible:I

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mOffset:I

    const/4 v1, 0x0

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->previousY:F

    const-wide/16 v1, 0x0

    iput-wide v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->startTime:J

    const/16 v1, 0x11

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mGravity:I

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    iput-boolean v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isAlphaGradient:Z

    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, LvUK9P3/ybNBA8/mUdVZ1/R$dimen;->pickerview_textsize:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    const/high16 v3, 0x3f800000    # 1.0f

    cmpg-float v4, v2, v3

    if-gez v4, :cond_1

    const v2, 0x4019999a    # 2.4f

    iput v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    goto :goto_1

    :cond_1
    cmpg-float v3, v3, v2

    const/high16 v4, 0x40000000    # 2.0f

    if-gtz v3, :cond_2

    cmpg-float v3, v2, v4

    if-gez v3, :cond_2

    const/high16 v2, 0x40800000    # 4.0f

    iput v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    goto :goto_1

    :cond_2
    cmpg-float v3, v4, v2

    const/high16 v4, 0x40400000    # 3.0f

    if-gtz v3, :cond_3

    cmpg-float v3, v2, v4

    if-gez v3, :cond_3

    const/high16 v2, 0x40c00000    # 6.0f

    iput v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    goto :goto_1

    :cond_3
    cmpl-float v3, v2, v4

    if-ltz v3, :cond_4

    const/high16 v3, 0x40200000    # 2.5f

    mul-float/2addr v2, v3

    iput v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    :cond_4
    :goto_1
    if-eqz p2, :cond_5

    sget-object v2, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview:[I

    invoke-virtual {p1, p2, v2, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_gravity:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mGravity:I

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_textColorOut:I

    const v1, -0x575758

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textColorOut:I

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_textColorCenter:I

    const v1, -0xd5d5d6

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textColorCenter:I

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_dividerColor:I

    const v1, -0x2a2a2b

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerColor:I

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_dividerWidth:I

    const/4 v1, 0x2

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerWidth:I

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_textSize:I

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    sget v0, LvUK9P3/ybNBA8/mUdVZ1/R$styleable;->pickerview_wheelview_lineSpacingMultiplier:I

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    :cond_5
    invoke-direct {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->jNBLY6()V

    invoke-direct {p0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->tgJq12(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)LvUK9P3/ybNBA8/tesxu8/pfqPd3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->onItemSelectedListener:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    return-object p0
.end method

.method private c8gcR6(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iget-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, p1, v3, v2, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mGravity:I

    const/4 v1, 0x3

    if-eq p1, v1, :cond_5

    const/4 v1, 0x5

    if-eq p1, v1, :cond_4

    const/16 v1, 0x11

    if-eq p1, v1, :cond_1

    goto :goto_2

    :cond_1
    iget-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isOptions:Z

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    if-eqz p1, :cond_3

    const-string v1, "nUJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel:Z

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    sub-int/2addr p1, v0

    int-to-double v0, p1

    const-wide/high16 v2, 0x3fd0000000000000L    # 0.25

    mul-double/2addr v0, v2

    double-to-int p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    goto :goto_2

    :cond_3
    :goto_1
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    sub-int/2addr p1, v0

    int-to-double v0, p1

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    mul-double/2addr v0, v2

    double-to-int p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    goto :goto_2

    :cond_4
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    sub-int/2addr p1, v0

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    float-to-int v0, v0

    sub-int/2addr p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    goto :goto_2

    :cond_5
    iput v3, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    :goto_2
    return-void
.end method

.method private cgAB22(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iget-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, p1, v3, v2, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mGravity:I

    const/4 v1, 0x3

    if-eq p1, v1, :cond_5

    const/4 v1, 0x5

    if-eq p1, v1, :cond_4

    const/16 v1, 0x11

    if-eq p1, v1, :cond_1

    goto :goto_2

    :cond_1
    iget-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isOptions:Z

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    if-eqz p1, :cond_3

    const-string v1, "nU4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel:Z

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    sub-int/2addr p1, v0

    int-to-double v0, p1

    const-wide/high16 v2, 0x3fd0000000000000L    # 0.25

    mul-double/2addr v0, v2

    double-to-int p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    goto :goto_2

    :cond_3
    :goto_1
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    sub-int/2addr p1, v0

    int-to-double v0, p1

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    mul-double/2addr v0, v2

    double-to-int p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    goto :goto_2

    :cond_4
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    sub-int/2addr p1, v0

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    float-to-int v0, v0

    sub-int/2addr p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    goto :goto_2

    :cond_5
    iput v3, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    :goto_2
    return-void
.end method

.method private egX283()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textColorOut:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->typeface:Landroid/graphics/Typeface;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textColorCenter:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    const v2, 0x3f8ccccd    # 1.1f

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextScaleX(F)V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->typeface:Landroid/graphics/Typeface;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerColor:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    const/4 v0, 0x0

    invoke-virtual {p0, v1, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setLayerType(ILandroid/graphics/Paint;)V

    return-void
.end method

.method private getContentText(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p1, :cond_1

    const-string p1, "nUH"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    instance-of v0, p1, LvUK9P3/ybNBA8/rfmLI9/mNUec0;

    if-eqz v0, :cond_2

    check-cast p1, LvUK9P3/ybNBA8/rfmLI9/mNUec0;

    invoke-interface {p1}, LvUK9P3/ybNBA8/rfmLI9/mNUec0;->getPickerViewText()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_3

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-direct {p0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->kmkLe8(I)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private hHnZz9()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-direct {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->wHbe37()V

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemsVisible:I

    add-int/lit8 v1, v1, -0x1

    int-to-float v1, v1

    mul-float/2addr v0, v1

    float-to-int v0, v0

    mul-int/lit8 v1, v0, 0x2

    int-to-double v1, v1

    const-wide v3, 0x400921fb54442d18L    # Math.PI

    div-double/2addr v1, v3

    double-to-int v1, v1

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredHeight:I

    int-to-double v0, v0

    div-double/2addr v0, v3

    double-to-int v0, v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->radius:I

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->widthMeasureSpec:I

    invoke-static {v0}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredHeight:I

    int-to-float v1, v0

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    sub-float/2addr v1, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v1, v3

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->firstLineY:F

    int-to-float v0, v0

    add-float/2addr v0, v2

    div-float/2addr v0, v3

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->secondLineY:F

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v1, v1

    sub-float/2addr v2, v1

    div-float/2addr v2, v3

    sub-float/2addr v0, v2

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    sub-float/2addr v0, v1

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->centerY:F

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_3

    iget-boolean v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    div-int/lit8 v0, v0, 0x2

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    :cond_3
    :goto_1
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    return-void
.end method

.method private jNBLY6()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    const/high16 v1, 0x3f800000    # 1.0f

    cmpg-float v2, v0, v1

    if-gez v2, :cond_1

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    goto :goto_1

    :cond_1
    const/high16 v1, 0x40800000    # 4.0f

    cmpl-float v0, v0, v1

    if-lez v0, :cond_2

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    :cond_2
    :goto_1
    return-void
.end method

.method private kmkLe8(I)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_1

    const/16 v0, 0xa

    if-ge p1, v0, :cond_1

    sget-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->TIME_NUM:[Ljava/lang/String;

    aget-object p1, v0, p1

    goto :goto_1

    :cond_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method private tgJq12(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->context:Landroid/content/Context;

    new-instance v0, LvUK9P3/ybNBA8/fGRBV0/nB92k1;

    invoke-direct {v0, p0}, LvUK9P3/ybNBA8/fGRBV0/nB92k1;-><init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    iput-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->handler:Landroid/os/Handler;

    new-instance v0, Landroid/view/GestureDetector;

    new-instance v1, LvUK9P3/ybNBA8/tesxu8/xkKID4;

    invoke-direct {v1, p0}, LvUK9P3/ybNBA8/tesxu8/xkKID4;-><init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    invoke-direct {v0, p1, v1}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->gestureDetector:Landroid/view/GestureDetector;

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->setIsLongpressEnabled(Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    const/4 p1, -0x1

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    invoke-direct {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->egX283()V

    return-void
.end method

.method private vsk7g2(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-gez p1, :cond_1

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    add-int/2addr p1, v0

    invoke-direct {p0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->vsk7g2(I)I

    move-result p1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-le p1, v0, :cond_2

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    sub-int/2addr p1, v0

    invoke-direct {p0, p1}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->vsk7g2(I)I

    move-result p1

    :cond_2
    :goto_1
    return p1
.end method

.method private wHbe37()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    iget-object v3, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v3}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v3

    if-ge v2, v3, :cond_2

    iget-object v3, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v3, v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItem(I)Ljava/lang/Object;

    move-result-object v3

    invoke-direct {p0, v3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getContentText(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    invoke-virtual {v4, v3, v1, v5, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v3

    iget v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextWidth:I

    if-le v3, v4, :cond_1

    iput v3, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextWidth:I

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    const-string v3, "nUK"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    invoke-virtual {v2, v3, v1, v4, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    add-int/2addr v0, v4

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    int-to-float v0, v0

    mul-float/2addr v1, v0

    iput v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    return-void
.end method

.method private wY5jV8(Ljava/lang/String;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iget-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, p1, v3, v2, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v1

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    :goto_1
    iget v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    if-le v1, v4, :cond_1

    add-int/lit8 v2, v2, -0x1

    iget-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    int-to-float v4, v2

    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {v1, p1, v3, v4, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    int-to-float v0, v2

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    return-void
.end method

.method private y3SGv2(FF)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textXOffset:I

    const/4 v1, -0x1

    const/4 v2, 0x1

    if-lez v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    if-gez v0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    iget-object v3, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    const/4 v4, 0x0

    cmpl-float v4, p2, v4

    if-lez v4, :cond_3

    goto :goto_2

    :cond_3
    move v1, v2

    :goto_2
    mul-int/2addr v0, v1

    int-to-float v0, v0

    const/high16 v1, 0x3f000000    # 0.5f

    mul-float/2addr v0, v1

    mul-float/2addr v0, p1

    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setTextSkewX(F)V

    iget-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isAlphaGradient:Z

    if-eqz p1, :cond_4

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p1

    const/high16 p2, 0x42b40000    # 90.0f

    sub-float p1, p2, p1

    div-float/2addr p1, p2

    const/high16 p2, 0x437f0000    # 255.0f

    mul-float/2addr p1, p2

    float-to-int p1, p1

    goto :goto_3

    :cond_4
    const/16 p1, 0xff

    :goto_3
    iget-object p2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    return-void
.end method


# virtual methods
.method public cancelFuture()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mFuture:Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/concurrent/ScheduledFuture;->isCancelled()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mFuture:Ljava/util/concurrent/ScheduledFuture;

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mFuture:Ljava/util/concurrent/ScheduledFuture;

    :cond_1
    return-void
.end method

.method public final getAdapter()LvUK9P3/ybNBA8/nrbxh9/r5A1b2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    return-object v0
.end method

.method public final getCurrentItem()I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    iget-boolean v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    if-eqz v2, :cond_3

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->selectedItem:I

    if-ltz v2, :cond_2

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    if-lt v2, v0, :cond_3

    :cond_2
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->selectedItem:I

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0

    :cond_3
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->selectedItem:I

    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    return v0
.end method

.method public getHandler()Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->handler:Landroid/os/Handler;

    return-object v0
.end method

.method public getInitPosition()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    return v0
.end method

.method public getItemHeight()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    return v0
.end method

.method public getItemsCount()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public getTextWidth(Landroid/graphics/Paint;Ljava/lang/String;)I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    new-array v2, v1, [F

    invoke-virtual {p1, p2, v2}, Landroid/graphics/Paint;->getTextWidths(Ljava/lang/String;[F)I

    move p1, v0

    :goto_1
    if-ge v0, v1, :cond_1

    aget p2, v2, v0

    float-to-double v3, p2

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-int p2, v3

    add-int/2addr p1, p2

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    move v0, p1

    :cond_2
    return v0
.end method

.method public getTotalScrollY()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    return v0
.end method

.method public isCenterLabel(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel:Z

    return-void
.end method

.method public isLoop()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    return v0
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 17

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    move-object/from16 v7, p1

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    if-nez v1, :cond_1

    return-void

    :cond_1
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    const/4 v8, 0x0

    invoke-static {v8, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    iput v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    div-float/2addr v2, v3

    float-to-int v2, v2

    :try_start_0
    iget-object v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v3}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v3

    rem-int/2addr v2, v3

    add-int/2addr v1, v2

    iput v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I
    :try_end_0
    .catch Ljava/lang/ArithmeticException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const-string v1, "nUw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "nU1"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    iget-boolean v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    if-nez v1, :cond_3

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    if-gez v1, :cond_2

    iput v8, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    :cond_2
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-le v1, v2, :cond_5

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    goto :goto_2

    :cond_3
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    if-gez v1, :cond_4

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v1}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v1

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    add-int/2addr v1, v2

    iput v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    :cond_4
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-le v1, v2, :cond_5

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    sub-int/2addr v1, v2

    iput v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    :cond_5
    :goto_2
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    rem-float v9, v1, v2

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    sget-object v2, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;->WRAP:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    const/high16 v3, 0x41200000    # 10.0f

    const/4 v10, 0x0

    if-ne v1, v2, :cond_8

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_6

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextWidth:I

    sub-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    goto :goto_3

    :cond_6
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextWidth:I

    sub-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x4

    :goto_3
    add-int/lit8 v1, v1, -0xc

    int-to-float v1, v1

    cmpg-float v2, v1, v10

    if-gtz v2, :cond_7

    move v11, v3

    goto :goto_4

    :cond_7
    move v11, v1

    :goto_4
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v1, v1

    sub-float v12, v1, v11

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->firstLineY:F

    iget-object v6, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    move v2, v11

    move v3, v5

    move v4, v12

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->secondLineY:F

    iget-object v6, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    move v3, v5

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    goto/16 :goto_7

    :cond_8
    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    sget-object v2, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;->CIRCLE:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    if-ne v1, v2, :cond_b

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerWidth:I

    int-to-float v2, v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    const/high16 v2, 0x41400000    # 12.0f

    const/high16 v4, 0x40000000    # 2.0f

    if-eqz v1, :cond_9

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextWidth:I

    sub-int/2addr v1, v5

    int-to-float v1, v1

    div-float/2addr v1, v4

    goto :goto_5

    :cond_9
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextWidth:I

    sub-int/2addr v1, v5

    int-to-float v1, v1

    const/high16 v5, 0x40800000    # 4.0f

    div-float/2addr v1, v5

    :goto_5
    sub-float/2addr v1, v2

    cmpg-float v2, v1, v10

    if-gtz v2, :cond_a

    goto :goto_6

    :cond_a
    move v3, v1

    :goto_6
    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v1, v1

    sub-float/2addr v1, v3

    sub-float/2addr v1, v3

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    move-result v1

    const v2, 0x3fe66666    # 1.8f

    div-float/2addr v1, v2

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v2, v2

    div-float/2addr v2, v4

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredHeight:I

    int-to-float v3, v3

    div-float/2addr v3, v4

    iget-object v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v3, v1, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    goto :goto_7

    :cond_b
    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->firstLineY:F

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v4, v1

    iget-object v6, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object/from16 v1, p1

    move v3, v5

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->secondLineY:F

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v4, v1

    iget-object v6, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    move v3, v5

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :goto_7
    iget-object v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_c

    iget-boolean v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel:Z

    if-eqz v1, :cond_c

    iget v1, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget-object v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getTextWidth(Landroid/graphics/Paint;Ljava/lang/String;)I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    int-to-float v1, v1

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    sub-float/2addr v1, v3

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->centerY:F

    iget-object v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v1, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    :cond_c
    move v1, v8

    :goto_8
    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemsVisible:I

    if-ge v1, v2, :cond_16

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    div-int/lit8 v2, v2, 0x2

    sub-int/2addr v2, v1

    sub-int/2addr v3, v2

    iget-boolean v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    if-eqz v2, :cond_d

    invoke-direct {v0, v3}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->vsk7g2(I)I

    move-result v2

    iget-object v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v3, v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItem(I)Ljava/lang/Object;

    move-result-object v2

    goto :goto_9

    :cond_d
    const-string v2, "nUR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-gez v3, :cond_e

    goto :goto_9

    :cond_e
    iget-object v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v4}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    if-le v3, v4, :cond_f

    goto :goto_9

    :cond_f
    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2, v3}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItem(I)Ljava/lang/Object;

    move-result-object v2

    :goto_9
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    int-to-float v4, v1

    mul-float/2addr v3, v4

    sub-float/2addr v3, v9

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->radius:I

    int-to-float v4, v4

    div-float/2addr v3, v4

    float-to-double v3, v3

    const-wide v5, 0x400921fb54442d18L    # Math.PI

    div-double v5, v3, v5

    const-wide v11, 0x4066800000000000L    # 180.0

    mul-double/2addr v5, v11

    const-wide v11, 0x4056800000000000L    # 90.0

    sub-double/2addr v11, v5

    double-to-float v5, v11

    const/high16 v6, 0x42b40000    # 90.0f

    cmpl-float v11, v5, v6

    if-gtz v11, :cond_15

    const/high16 v11, -0x3d4c0000    # -90.0f

    cmpg-float v11, v5, v11

    if-gez v11, :cond_10

    goto/16 :goto_d

    :cond_10
    iget-boolean v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isCenterLabel:Z

    if-nez v11, :cond_11

    iget-object v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_11

    invoke-direct {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getContentText(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_11

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-direct {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getContentText(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_a

    :cond_11
    invoke-direct {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->getContentText(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    :goto_a
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v11

    div-float/2addr v11, v6

    float-to-double v11, v11

    const-wide v13, 0x400199999999999aL    # 2.2

    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v11

    double-to-float v6, v11

    invoke-direct {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->wY5jV8(Ljava/lang/String;)V

    invoke-direct {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->c8gcR6(Ljava/lang/String;)V

    invoke-direct {v0, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->cgAB22(Ljava/lang/String;)V

    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->radius:I

    int-to-double v11, v11

    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    move-result-wide v13

    iget v15, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->radius:I

    move/from16 v16, v9

    int-to-double v8, v15

    mul-double/2addr v13, v8

    sub-double/2addr v11, v13

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    iget v13, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-double v13, v13

    mul-double/2addr v8, v13

    const-wide/high16 v13, 0x4000000000000000L    # 2.0

    div-double/2addr v8, v13

    sub-double/2addr v11, v8

    double-to-float v8, v11

    invoke-virtual {v7, v10, v8}, Landroid/graphics/Canvas;->translate(FF)V

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->firstLineY:F

    cmpg-float v11, v8, v9

    const v12, 0x3f4ccccd    # 0.8f

    const/high16 v13, 0x3f800000    # 1.0f

    if-gtz v11, :cond_12

    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v11, v11

    add-float/2addr v11, v8

    cmpl-float v11, v11, v9

    if-ltz v11, :cond_12

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v9, v9

    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->firstLineY:F

    sub-float/2addr v11, v8

    invoke-virtual {v7, v10, v10, v9, v11}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v14

    double-to-float v9, v14

    mul-float/2addr v9, v12

    invoke-virtual {v7, v13, v9}, Landroid/graphics/Canvas;->scale(FF)V

    invoke-direct {v0, v6, v5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->y3SGv2(FF)V

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    int-to-float v5, v5

    iget v6, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v6, v6

    iget-object v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v5, v6, v9}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->firstLineY:F

    sub-float/2addr v5, v8

    iget v6, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v6, v6

    iget v8, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    float-to-int v8, v8

    int-to-float v8, v8

    invoke-virtual {v7, v10, v5, v6, v8}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    mul-float/2addr v3, v13

    invoke-virtual {v7, v13, v3}, Landroid/graphics/Canvas;->scale(FF)V

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    int-to-float v3, v3

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v4, v4

    iget v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    sub-float/2addr v4, v5

    iget-object v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    :goto_b
    const/4 v11, 0x0

    goto/16 :goto_c

    :cond_12
    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->secondLineY:F

    cmpg-float v14, v8, v11

    if-gtz v14, :cond_13

    iget v14, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v14, v14

    add-float/2addr v14, v8

    cmpl-float v14, v14, v11

    if-ltz v14, :cond_13

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v9, v9

    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->secondLineY:F

    sub-float/2addr v11, v8

    invoke-virtual {v7, v10, v10, v9, v11}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v14

    double-to-float v9, v14

    mul-float/2addr v9, v13

    invoke-virtual {v7, v13, v9}, Landroid/graphics/Canvas;->scale(FF)V

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    int-to-float v9, v9

    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v11, v11

    iget v14, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    sub-float/2addr v11, v14

    iget-object v14, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v9, v11, v14}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->secondLineY:F

    sub-float/2addr v9, v8

    iget v8, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    int-to-float v8, v8

    iget v11, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    float-to-int v11, v11

    int-to-float v11, v11

    invoke-virtual {v7, v10, v9, v8, v11}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    mul-float/2addr v3, v12

    invoke-virtual {v7, v13, v3}, Landroid/graphics/Canvas;->scale(FF)V

    invoke-direct {v0, v6, v5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->y3SGv2(FF)V

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    int-to-float v3, v3

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v4, v4

    iget-object v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_b

    :cond_13
    cmpl-float v9, v8, v9

    if-ltz v9, :cond_14

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v14, v9

    add-float/2addr v14, v8

    cmpg-float v8, v14, v11

    if-gtz v8, :cond_14

    int-to-float v3, v9

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->CENTER_CONTENT_OFFSET:F

    sub-float/2addr v3, v4

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawCenterContentStart:I

    int-to-float v4, v4

    iget-object v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v4, v3, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->preCurrentIndex:I

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemsVisible:I

    div-int/lit8 v3, v3, 0x2

    sub-int/2addr v3, v1

    sub-int/2addr v2, v3

    iput v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->selectedItem:I

    goto/16 :goto_b

    :cond_14
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget v8, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget v9, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    float-to-int v9, v9

    const/4 v11, 0x0

    invoke-virtual {v7, v11, v11, v8, v9}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    mul-float/2addr v3, v12

    invoke-virtual {v7, v13, v3}, Landroid/graphics/Canvas;->scale(FF)V

    invoke-direct {v0, v6, v5}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->y3SGv2(FF)V

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->drawOutContentStart:I

    int-to-float v3, v3

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textXOffset:I

    int-to-float v4, v4

    mul-float/2addr v4, v6

    add-float/2addr v3, v4

    iget v4, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->maxTextHeight:I

    int-to-float v4, v4

    iget-object v5, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {v7, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    :goto_c
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    iget-object v2, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget v3, v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    int-to-float v3, v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    goto :goto_e

    :cond_15
    :goto_d
    move v11, v8

    move/from16 v16, v9

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    :goto_e
    add-int/lit8 v1, v1, 0x1

    move v8, v11

    move/from16 v9, v16

    goto/16 :goto_8

    :cond_16
    return-void
.end method

.method public final onItemSelected()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->onItemSelectedListener:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$1;

    invoke-direct {v0, p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$1;-><init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;)V

    const-wide/16 v1, 0xc8

    invoke-virtual {p0, v0, v1, v2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return-void
.end method

.method protected onMeasure(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->widthMeasureSpec:I

    invoke-direct {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->hHnZz9()V

    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredWidth:I

    iget p2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->measuredHeight:I

    invoke-virtual {p0, p1, p2}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->setMeasuredDimension(II)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->gestureDetector:Landroid/view/GestureDetector;

    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    neg-int v1, v1

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    mul-float/2addr v1, v2

    iget-object v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-interface {v2}, LvUK9P3/ybNBA8/nrbxh9/r5A1b2;->getItemsCount()I

    move-result v2

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    iget v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    sub-int/2addr v2, v4

    int-to-float v2, v2

    iget v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    mul-float/2addr v2, v4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v4

    if-eqz v4, :cond_5

    const/4 v5, 0x2

    if-eq v4, v5, :cond_2

    if-nez v0, :cond_6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->radius:I

    int-to-float v2, v1

    sub-float/2addr v2, v0

    int-to-float v0, v1

    div-float/2addr v2, v0

    float-to-double v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->acos(D)D

    move-result-wide v0

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->radius:I

    int-to-double v6, v2

    mul-double/2addr v0, v6

    iget v2, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    const/high16 v4, 0x40000000    # 2.0f

    div-float v4, v2, v4

    float-to-double v6, v4

    add-double/2addr v0, v6

    float-to-double v6, v2

    div-double/2addr v0, v6

    double-to-int v0, v0

    iget v1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    rem-float/2addr v1, v2

    add-float/2addr v1, v2

    rem-float/2addr v1, v2

    iget v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemsVisible:I

    div-int/2addr v4, v5

    sub-int/2addr v0, v4

    int-to-float v0, v0

    mul-float/2addr v0, v2

    sub-float/2addr v0, v1

    float-to-int v0, v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mOffset:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->startTime:J

    sub-long/2addr v0, v4

    const-wide/16 v4, 0x78

    cmp-long v0, v0, v4

    if-lez v0, :cond_1

    sget-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;->DAGGLE:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;

    invoke-virtual {p0, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->smoothScroll(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;)V

    goto :goto_1

    :cond_1
    sget-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;->CLICK:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;

    invoke-virtual {p0, v0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->smoothScroll(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;)V

    goto :goto_1

    :cond_2
    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->previousY:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v4

    sub-float/2addr v0, v4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v4

    iput v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->previousY:F

    iget v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    add-float/2addr v4, v0

    iput v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    iget-boolean v5, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

    if-nez v5, :cond_6

    iget v5, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    const/high16 v6, 0x3e800000    # 0.25f

    mul-float v7, v5, v6

    sub-float v7, v4, v7

    cmpg-float v1, v7, v1

    const/4 v7, 0x0

    if-gez v1, :cond_3

    cmpg-float v1, v0, v7

    if-ltz v1, :cond_4

    :cond_3
    mul-float/2addr v5, v6

    add-float/2addr v5, v4

    cmpl-float v1, v5, v2

    if-lez v1, :cond_6

    cmpl-float v1, v0, v7

    if-lez v1, :cond_6

    :cond_4
    sub-float/2addr v4, v0

    iput v4, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    goto :goto_2

    :cond_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->startTime:J

    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->cancelFuture()V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    iput v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->previousY:F

    :cond_6
    :goto_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->invalidate()V

    :cond_7
    :goto_2
    return v3
.end method

.method public final scrollBy(F)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->cancelFuture()V

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, LvUK9P3/ybNBA8/fGRBV0/nZ6G38;

    invoke-direct {v1, p0, p1}, LvUK9P3/ybNBA8/fGRBV0/nZ6G38;-><init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;F)V

    const-wide/16 v4, 0x5

    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x0

    invoke-interface/range {v0 .. v6}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleWithFixedDelay(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mFuture:Ljava/util/concurrent/ScheduledFuture;

    return-void
.end method

.method public final setAdapter(LvUK9P3/ybNBA8/nrbxh9/r5A1b2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->adapter:LvUK9P3/ybNBA8/nrbxh9/r5A1b2;

    invoke-direct {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->hHnZz9()V

    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->invalidate()V

    return-void
.end method

.method public setAlphaGradient(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isAlphaGradient:Z

    return-void
.end method

.method public final setCurrentItem(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->selectedItem:I

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->initPosition:I

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->invalidate()V

    return-void
.end method

.method public final setCyclic(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isLoop:Z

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
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerColor:I

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    return-void
.end method

.method public setDividerWidth(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->dividerWidth:I

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintIndicator:Landroid/graphics/Paint;

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void
.end method

.method public setGravity(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mGravity:I

    return-void
.end method

.method public setIsOptions(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->isOptions:Z

    return-void
.end method

.method public setItemsVisibleCount(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    rem-int/lit8 v0, p1, 0x2

    if-nez v0, :cond_1

    add-int/lit8 p1, p1, 0x1

    :cond_1
    add-int/lit8 p1, p1, 0x2

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemsVisible:I

    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->label:Ljava/lang/String;

    return-void
.end method

.method public setLineSpacingMultiplier(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-eqz v0, :cond_1

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->lineSpacingMultiplier:F

    invoke-direct {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->jNBLY6()V

    :cond_1
    return-void
.end method

.method public final setOnItemSelectedListener(LvUK9P3/ybNBA8/tesxu8/pfqPd3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->onItemSelectedListener:LvUK9P3/ybNBA8/tesxu8/pfqPd3;

    return-void
.end method

.method public setTextColorCenter(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textColorCenter:I

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public setTextColorOut(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textColorOut:I

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public final setTextSize(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-lez v0, :cond_1

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, p1

    float-to-int p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textSize:I

    int-to-float v0, v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    :cond_1
    return-void
.end method

.method public setTextXOffset(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->textXOffset:I

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextScaleX(F)V

    :cond_1
    return-void
.end method

.method public setTotalScrollY(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    return-void
.end method

.method public final setTypeface(Landroid/graphics/Typeface;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->typeface:Landroid/graphics/Typeface;

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintOuterText:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->paintCenterText:Landroid/graphics/Paint;

    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->typeface:Landroid/graphics/Typeface;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    return-void
.end method

.method public smoothScroll(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->cancelFuture()V

    sget-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;->FLING:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;

    if-eq p1, v0, :cond_1

    sget-object v0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;->DAGGLE:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$s9LJo7;

    if-ne p1, v0, :cond_3

    :cond_1
    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->totalScrollY:F

    iget v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->itemHeight:F

    rem-float/2addr p1, v0

    add-float/2addr p1, v0

    rem-float/2addr p1, v0

    float-to-int p1, p1

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mOffset:I

    int-to-float v1, p1

    const/high16 v2, 0x40000000    # 2.0f

    div-float v2, v0, v2

    cmpl-float v1, v1, v2

    if-lez v1, :cond_2

    int-to-float p1, p1

    sub-float/2addr v0, p1

    float-to-int p1, v0

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mOffset:I

    goto :goto_1

    :cond_2
    neg-int p1, p1

    iput p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mOffset:I

    :cond_3
    :goto_1
    iget-object v0, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, LvUK9P3/ybNBA8/fGRBV0/o4Am16;

    iget p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mOffset:I

    invoke-direct {v1, p0, p1}, LvUK9P3/ybNBA8/fGRBV0/o4Am16;-><init>(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;I)V

    const-wide/16 v4, 0xa

    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x0

    invoke-interface/range {v0 .. v6}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleWithFixedDelay(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7;->mFuture:Ljava/util/concurrent/ScheduledFuture;

    return-void
.end method
