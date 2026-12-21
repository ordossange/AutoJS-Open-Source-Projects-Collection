.class public LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;
.super Ljava/lang/Object;


# static fields
.field private static final PICKER_VIEW_BG_COLOR_DEFAULT:I = -0x1

.field private static final PICKER_VIEW_BG_COLOR_TITLE:I = -0xa0a0b

.field private static final PICKER_VIEW_BTN_COLOR_NORMAL:I = -0xfa8201

.field private static final PICKER_VIEW_COLOR_TITLE:I = -0x1000000

.field public static final TYPE_PICKER_OPTIONS:I = 0x1

.field public static final TYPE_PICKER_TIME:I = 0x2


# instance fields
.field public bgColorTitle:I

.field public bgColorWheel:I

.field public cancelListener:Landroid/view/View$OnClickListener;

.field public cancelable:Z

.field public context:Landroid/content/Context;

.field public customListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;

.field public cyclic:Z

.field public cyclic1:Z

.field public cyclic2:Z

.field public cyclic3:Z

.field public date:Ljava/util/Calendar;

.field public decorView:Landroid/view/ViewGroup;

.field public dividerColor:I

.field public dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

.field public endDate:Ljava/util/Calendar;

.field public endYear:I

.field public font:Landroid/graphics/Typeface;

.field public isAlphaGradient:Z

.field public isCenterLabel:Z

.field public isDialog:Z

.field public isLunarCalendar:Z

.field public isRestoreItem:Z

.field public itemsVisibleCount:I

.field public label1:Ljava/lang/String;

.field public label2:Ljava/lang/String;

.field public label3:Ljava/lang/String;

.field public label_day:Ljava/lang/String;

.field public label_hours:Ljava/lang/String;

.field public label_minutes:Ljava/lang/String;

.field public label_month:Ljava/lang/String;

.field public label_seconds:Ljava/lang/String;

.field public label_year:Ljava/lang/String;

.field public layoutRes:I

.field public lineSpacingMultiplier:F

.field public option1:I

.field public option2:I

.field public option3:I

.field public optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

.field public optionsSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/k6cma0;

.field public outSideColor:I

.field public startDate:Ljava/util/Calendar;

.field public startYear:I

.field public textColorCancel:I

.field public textColorCenter:I

.field public textColorConfirm:I

.field public textColorOut:I

.field public textColorTitle:I

.field public textContentCancel:Ljava/lang/String;

.field public textContentConfirm:Ljava/lang/String;

.field public textContentTitle:Ljava/lang/String;

.field public textGravity:I

.field public textSizeContent:I

.field public textSizeSubmitCancel:I

.field public textSizeTitle:I

.field public timeSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/xIktI6;

.field public timeSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;

.field public type:[Z

.field public x_offset_day:I

.field public x_offset_hours:I

.field public x_offset_minutes:I

.field public x_offset_month:I

.field public x_offset_one:I

.field public x_offset_seconds:I

.field public x_offset_three:I

.field public x_offset_two:I

.field public x_offset_year:I


# direct methods
.method public constructor <init>(I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic1:Z

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic2:Z

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic3:Z

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isRestoreItem:Z

    const/4 v1, 0x6

    new-array v1, v1, [Z

    fill-array-data v1, :array_0

    iput-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->type:[Z

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic:Z

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isLunarCalendar:Z

    const/16 v1, 0x11

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textGravity:I

    const v2, -0xfa8201

    iput v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorConfirm:I

    iput v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCancel:I

    const/high16 v2, -0x1000000

    iput v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorTitle:I

    const/4 v2, -0x1

    iput v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorWheel:I

    const v3, -0xa0a0b

    iput v3, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorTitle:I

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeSubmitCancel:I

    const/16 v1, 0x12

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeTitle:I

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeContent:I

    const v1, -0x575758

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorOut:I

    const v1, -0xd5d5d6

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCenter:I

    const v1, -0x2a2a2b

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerColor:I

    iput v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->outSideColor:I

    const v1, 0x3fcccccd    # 1.6f

    iput v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->lineSpacingMultiplier:F

    const/4 v1, 0x1

    iput-boolean v1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelable:Z

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isCenterLabel:Z

    sget-object v2, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    iput-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->font:Landroid/graphics/Typeface;

    sget-object v2, LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;->FILL:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    iput-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    const/16 v2, 0x9

    iput v2, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->itemsVisibleCount:I

    iput-boolean v0, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isAlphaGradient:Z

    if-ne p1, v1, :cond_1

    sget p1, LvUK9P3/v6Lhm3/qp12q6/R$layout;->pickerview_options:I

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->layoutRes:I

    goto :goto_1

    :cond_1
    sget p1, LvUK9P3/v6Lhm3/qp12q6/R$layout;->pickerview_time:I

    iput p1, p0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->layoutRes:I

    :goto_1
    return-void

    nop

    :array_0
    .array-data 1
        0x1t
        0x1t
        0x1t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method
