.class public LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
.super Ljava/lang/Object;


# instance fields
.field private mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;


# direct methods
.method public constructor <init>(Landroid/content/Context;LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;-><init>(I)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->context:Landroid/content/Context;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->timeSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;

    return-void
.end method


# virtual methods
.method public addOnCancelClickListener(Landroid/view/View$OnClickListener;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelListener:Landroid/view/View$OnClickListener;

    return-object p0
.end method

.method public build()LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    invoke-direct {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;-><init>(LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;)V

    return-object v0
.end method

.method public isAlphaGradient(Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-boolean p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isAlphaGradient:Z

    return-object p0
.end method

.method public isCenterLabel(Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-boolean p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isCenterLabel:Z

    return-object p0
.end method

.method public isCyclic(Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-boolean p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic:Z

    return-object p0
.end method

.method public isDialog(Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-boolean p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isDialog:Z

    return-object p0
.end method

.method public setBackgroundId(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->outSideColor:I

    return-object p0
.end method

.method public setBgColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorWheel:I

    return-object p0
.end method

.method public setCancelColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCancel:I

    return-object p0
.end method

.method public setCancelText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentCancel:Ljava/lang/String;

    return-object p0
.end method

.method public setDate(Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->date:Ljava/util/Calendar;

    return-object p0
.end method

.method public setDecorView(Landroid/view/ViewGroup;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->decorView:Landroid/view/ViewGroup;

    return-object p0
.end method

.method public setDividerColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerColor:I

    return-object p0
.end method

.method public setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    return-object p0
.end method

.method public setGravity(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textGravity:I

    return-object p0
.end method

.method public setItemVisibleCount(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->itemsVisibleCount:I

    return-object p0
.end method

.method public setLabel(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_year:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_month:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p3, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_day:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p4, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_hours:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p5, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_minutes:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p6, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label_seconds:Ljava/lang/String;

    return-object p0
.end method

.method public setLayoutRes(ILvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->layoutRes:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->customListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;

    return-object p0
.end method

.method public setLineSpacingMultiplier(F)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->lineSpacingMultiplier:F

    return-object p0
.end method

.method public setLunarCalendar(Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-boolean p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isLunarCalendar:Z

    return-object p0
.end method

.method public setOutSideCancelable(Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-boolean p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelable:Z

    return-object p0
.end method

.method public setOutSideColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->outSideColor:I

    return-object p0
.end method

.method public setSubCalSize(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeSubmitCancel:I

    return-object p0
.end method

.method public setSubmitColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorConfirm:I

    return-object p0
.end method

.method public setSubmitText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentConfirm:Ljava/lang/String;

    return-object p0
.end method

.method public setTextColorCenter(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCenter:I

    return-object p0
.end method

.method public setTextColorOut(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorOut:I

    return-object p0
.end method

.method public setTextXOffset(IIIIII)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_year:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_month:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p3, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_day:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p4, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_hours:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p5, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_minutes:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p6, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_seconds:I

    return-object p0
.end method

.method public setTimeSelectChangeListener(LvUK9P3/v6Lhm3/qp12q6/tesxu8/xIktI6;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->timeSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/xIktI6;

    return-object p0
.end method

.method public setTitleBgColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorTitle:I

    return-object p0
.end method

.method public setTitleColor(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorTitle:I

    return-object p0
.end method

.method public setTitleSize(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeTitle:I

    return-object p0
.end method

.method public setTitleText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentTitle:Ljava/lang/String;

    return-object p0
.end method

.method public setType([Z)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->type:[Z

    return-object p0
.end method

.method public y49f28(Ljava/util/Calendar;Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->startDate:Ljava/util/Calendar;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput-object p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->endDate:Ljava/util/Calendar;

    return-object p0
.end method

.method public zxw141(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeContent:I

    return-object p0
.end method
