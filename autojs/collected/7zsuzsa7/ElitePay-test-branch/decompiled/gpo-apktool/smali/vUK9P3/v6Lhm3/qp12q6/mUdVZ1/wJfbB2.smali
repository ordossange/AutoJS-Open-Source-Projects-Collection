.class public LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;
.super LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final TAG_CANCEL:Ljava/lang/String;

.field private static final TAG_SUBMIT:Ljava/lang/String;


# instance fields
.field private wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "n0W"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->TAG_CANCEL:Ljava/lang/String;

    const-string v0, "n0U"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->TAG_SUBMIT:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->context:Landroid/content/Context;

    invoke-direct {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->context:Landroid/content/Context;

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;)LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    return-object p0
.end method

.method private cpdha6()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-ltz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-lez v0, :cond_4

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    goto :goto_1

    :cond_3
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    if-eqz v0, :cond_4

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    :cond_4
    :goto_1
    return-void
.end method

.method private dzBDh8(Landroid/content/Context;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->setDialogOutSideCancelable()V

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->initViews()V

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->initAnim()V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->customListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;

    if-nez v0, :cond_4

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$layout;->pickerview_time:I

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    sget v0, LvUK9P3/v6Lhm3/qp12q6/R$id;->tvTitle:I

    invoke-virtual {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$id;->rv_topbar:I

    invoke-virtual {p0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->btnSubmit:I

    invoke-virtual {p0, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    sget v3, LvUK9P3/v6Lhm3/qp12q6/R$id;->btnCancel:I

    invoke-virtual {p0, v3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/Button;

    const-string v4, "n0f"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    const-string v4, "n0G"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    invoke-virtual {v2, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {v3, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v4, v4, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentConfirm:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    sget v5, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_submit:I

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_1
    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v4, v4, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentConfirm:Ljava/lang/String;

    :goto_1
    invoke-virtual {v2, v4}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v4, v4, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentCancel:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v4, LvUK9P3/v6Lhm3/qp12q6/R$string;->pickerview_cancel:I

    invoke-virtual {p1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_2
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentCancel:Ljava/lang/String;

    :goto_2
    invoke-virtual {v3, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentTitle:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_3

    const-string p1, "n0Z"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    :cond_3
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentTitle:Ljava/lang/String;

    :goto_3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorConfirm:I

    invoke-virtual {v2, p1}, Landroid/widget/Button;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCancel:I

    invoke-virtual {v3, p1}, Landroid/widget/Button;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorTitle:I

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorTitle:I

    invoke-virtual {v1, p1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeSubmitCancel:I

    int-to-float p1, p1

    invoke-virtual {v2, p1}, Landroid/widget/Button;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeSubmitCancel:I

    int-to-float p1, p1

    invoke-virtual {v3, p1}, Landroid/widget/Button;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeTitle:I

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    goto :goto_4

    :cond_4
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->customListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->layoutRes:I

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-interface {v0, p1}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;->customLayout(Landroid/view/View;)V

    :goto_4
    sget p1, LvUK9P3/v6Lhm3/qp12q6/R$id;->timepicker:I

    invoke-virtual {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorWheel:I

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->jfeGt2(Landroid/widget/LinearLayout;)V

    return-void
.end method

.method private jfeGt2(Landroid/widget/LinearLayout;)V
    .locals 17

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    new-instance v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->type:[Z

    iget-object v3, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v3, v3, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textGravity:I

    iget-object v4, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v4, v4, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeContent:I

    move-object/from16 v5, p1

    invoke-direct {v1, v5, v2, v3, v4}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;-><init>(Landroid/view/View;[ZII)V

    iput-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->timeSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/xIktI6;

    if-eqz v1, :cond_1

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    new-instance v2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2$1;

    invoke-direct {v2, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2$1;-><init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;)V

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setSelectChangeCallback(LvUK9P3/v6Lhm3/qp12q6/tesxu8/yoVhu3;)V

    :cond_1
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isLunarCalendar:Z

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setLunarMode(Z)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startYear:I

    if-eqz v1, :cond_2

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endYear:I

    if-eqz v1, :cond_2

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startYear:I

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endYear:I

    if-gt v1, v2, :cond_2

    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->setRange()V

    :cond_2
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    if-eqz v1, :cond_4

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    if-eqz v1, :cond_4

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    invoke-virtual {v1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v1

    iget-object v3, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v3, v3, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    invoke-virtual {v3}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v3

    cmp-long v1, v1, v3

    if-gtz v1, :cond_3

    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->y49f28()V

    goto :goto_1

    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "n0z"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    const/4 v2, 0x1

    if-eqz v1, :cond_6

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/16 v2, 0x76c

    if-lt v1, v2, :cond_5

    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->y49f28()V

    goto :goto_1

    :cond_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "n0h"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    if-eqz v1, :cond_8

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/16 v2, 0x834

    if-gt v1, v2, :cond_7

    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->y49f28()V

    goto :goto_1

    :cond_7
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "n0p"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_8
    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->y49f28()V

    :goto_1
    invoke-direct/range {p0 .. p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->setTime()V

    iget-object v3, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v4, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_year:Ljava/lang/String;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v5, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_month:Ljava/lang/String;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v6, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_day:Ljava/lang/String;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v7, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_hours:Ljava/lang/String;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v8, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_minutes:Ljava/lang/String;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v9, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_seconds:Ljava/lang/String;

    invoke-virtual/range {v3 .. v9}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setLabels(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v10, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v11, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_year:I

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v12, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_month:I

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v13, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_day:I

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v14, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_hours:I

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v15, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_minutes:I

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_seconds:I

    move/from16 v16, v1

    invoke-virtual/range {v10 .. v16}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setTextXOffset(IIIIII)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->itemsVisibleCount:I

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setItemsVisible(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isAlphaGradient:Z

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setAlphaGradient(Z)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelable:Z

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->setOutSideCancelable(Z)LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic:Z

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setCyclic(Z)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerColor:I

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setDividerColor(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->lineSpacingMultiplier:F

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setLineSpacingMultiplier(F)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorOut:I

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setTextColorOut(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCenter:I

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setTextColorCenter(I)V

    iget-object v1, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v2, v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isCenterLabel:Z

    invoke-virtual {v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isCenterLabel(Z)V

    return-void
.end method

.method private setRange()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startYear:I

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setStartYear(I)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endYear:I

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setEndYear(I)V

    return-void
.end method

.method private setTime()V
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    const/16 v2, 0xd

    const/16 v3, 0xc

    const/16 v4, 0xb

    const/4 v5, 0x5

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-nez v1, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-virtual {v0, v8, v9}, Ljava/util/Calendar;->setTimeInMillis(J)V

    invoke-virtual {v0, v7}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-virtual {v0, v6}, Ljava/util/Calendar;->get(I)I

    move-result v6

    invoke-virtual {v0, v5}, Ljava/util/Calendar;->get(I)I

    move-result v5

    invoke-virtual {v0, v4}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v0, v3}, Ljava/util/Calendar;->get(I)I

    move-result v3

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v0

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0, v7}, Ljava/util/Calendar;->get(I)I

    move-result v1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0, v6}, Ljava/util/Calendar;->get(I)I

    move-result v6

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0, v5}, Ljava/util/Calendar;->get(I)I

    move-result v5

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0, v4}, Ljava/util/Calendar;->get(I)I

    move-result v4

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0, v3}, Ljava/util/Calendar;->get(I)I

    move-result v3

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v0

    :goto_1
    move v13, v0

    move v8, v1

    move v12, v3

    move v11, v4

    move v10, v5

    move v9, v6

    iget-object v7, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-virtual/range {v7 .. v13}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setPicker(IIIIII)V

    return-void
.end method

.method private y49f28()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->y49f28(Ljava/util/Calendar;Ljava/util/Calendar;)V

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->cpdha6()V

    return-void
.end method


# virtual methods
.method public isDialog()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isDialog:Z

    return v0
.end method

.method public isLunarCalendar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-virtual {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->isLunarMode()Z

    move-result v0

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v1, "n0y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->returnData()V

    goto :goto_1

    :cond_1
    const-string v1, "n0l"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelListener:Landroid/view/View$OnClickListener;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelListener:Landroid/view/View$OnClickListener;

    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    :cond_2
    :goto_1
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->dismiss()V

    return-void
.end method

.method public returnData()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->timeSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;

    if-eqz v0, :cond_1

    :try_start_0
    sget-object v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->dateFormat:Ljava/text/DateFormat;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-virtual {v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->getTime()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->timeSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->clickView:Landroid/view/View;

    invoke-interface {v1, v0, v2}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;->onTimeSelect(Ljava/util/Date;Landroid/view/View;)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/text/ParseException;->printStackTrace()V

    :cond_1
    :goto_1
    return-void
.end method

.method public setDate(Ljava/util/Calendar;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->setTime()V

    return-void
.end method

.method public setLunarCalendar(Z)V
    .locals 17

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v1, p0

    :try_start_0
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    sget-object v2, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->dateFormat:Ljava/text/DateFormat;

    iget-object v3, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-virtual {v3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->getTime()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v4

    const/4 v2, 0x2

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v5

    const/4 v2, 0x5

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v6

    const/16 v2, 0xb

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v7

    const/16 v2, 0xc

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v8

    const/16 v2, 0xd

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    move-result v9

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    move/from16 v2, p1

    invoke-virtual {v0, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setLunarMode(Z)V

    iget-object v10, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v11, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_year:Ljava/lang/String;

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v12, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_month:Ljava/lang/String;

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v13, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_day:Ljava/lang/String;

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v14, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_hours:Ljava/lang/String;

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v15, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_minutes:Ljava/lang/String;

    iget-object v0, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_seconds:Ljava/lang/String;

    move-object/from16 v16, v0

    invoke-virtual/range {v10 .. v16}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setLabels(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v1, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->wheelTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;

    invoke-virtual/range {v3 .. v9}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/rR3809;->setPicker(IIIIII)V
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/text/ParseException;->printStackTrace()V

    :goto_1
    return-void
.end method

.method public setTitleText(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/v6Lhm3/qp12q6/R$id;->tvTitle:I

    invoke-virtual {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method
