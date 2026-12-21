.class public final LvUK9P3/v6Lhm3/qp12q6/R$styleable;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/v6Lhm3/qp12q6/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "orZul3"
.end annotation


# static fields
.field public static final pickerview:[I

.field public static final pickerview_wheelview_dividerColor:I = 0x0

.field public static final pickerview_wheelview_dividerWidth:I = 0x1

.field public static final pickerview_wheelview_gravity:I = 0x2

.field public static final pickerview_wheelview_lineSpacingMultiplier:I = 0x3

.field public static final pickerview_wheelview_textColorCenter:I = 0x4

.field public static final pickerview_wheelview_textColorOut:I = 0x5

.field public static final pickerview_wheelview_textSize:I = 0x6


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x7

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LvUK9P3/v6Lhm3/qp12q6/R$styleable;->pickerview:[I

    return-void

    :array_0
    .array-data 4
        0x7f030530
        0x7f030531
        0x7f030532
        0x7f030533
        0x7f030534
        0x7f030535
        0x7f030536
    .end array-data
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
