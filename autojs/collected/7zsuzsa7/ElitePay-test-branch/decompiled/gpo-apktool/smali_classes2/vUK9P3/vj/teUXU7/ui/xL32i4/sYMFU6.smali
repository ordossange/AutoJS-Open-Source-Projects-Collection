.class public LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;
.implements Landroid/widget/RadioGroup$OnCheckedChangeListener;


# instance fields
.field private btnFlag:Z

.field private dateEnd:Ljava/util/Date;

.field private dateStart:Ljava/util/Date;

.field private endDate:Ljava/util/Calendar;

.field private endTime:Ljava/lang/String;

.field private isCheck:Z

.field private ivDatePickFrom:Landroid/widget/ImageView;

.field private ivDatePickTo:Landroid/widget/ImageView;

.field private pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

.field private rb_all:Landroid/widget/RadioButton;

.field private rb_ecbill:Landroid/widget/RadioButton;

.field private rb_eccash:Landroid/widget/RadioButton;

.field private rb_ecload:Landroid/widget/RadioButton;

.field private rb_gopay:Landroid/widget/RadioButton;

.field private rb_remit:Landroid/widget/RadioButton;

.field private rb_voucher:Landroid/widget/RadioButton;

.field private rg_one:Landroid/widget/RadioGroup;

.field private rg_three:Landroid/widget/RadioGroup;

.field private rg_two:Landroid/widget/RadioGroup;

.field private selectedDate:Ljava/util/Calendar;

.field private startDate:Ljava/util/Calendar;

.field private startTime:Ljava/lang/String;

.field private transactionType:Ljava/lang/String;

.field private tvEndTime:Landroid/widget/TextView;

.field private tvStartTime:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->isCheck:Z

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;Ljava/util/Date;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->setDate(Ljava/util/Date;)V

    return-void
.end method

.method private bjtds4()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->selectedDate:Ljava/util/Calendar;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->startDate:Ljava/util/Calendar;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->endDate:Ljava/util/Calendar;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->startDate:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->selectedDate:Ljava/util/Calendar;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    sub-int/2addr v1, v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/util/Calendar;->set(III)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->endDate:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->selectedDate:Ljava/util/Calendar;

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/2addr v1, v2

    const/16 v2, 0xb

    const/16 v3, 0x1f

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Calendar;->set(III)V

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;)V

    invoke-direct {v0, p0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;-><init>(Landroid/content/Context;LvUK9P3/v6Lhm3/qp12q6/tesxu8/voJaK3;)V

    const-string v1, "DDeGy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setCancelText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    const-string v1, "DDeGl"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setSubmitText(Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v2

    const-string v7, "DDeGq"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "DDeGV"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v3, "DDeGv"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDeGM"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDeGk"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDeGg"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {v2 .. v8}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setLabel(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->selectedDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setDate(Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050031

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setTextColorCenter(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f05008b

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->setTextColorOut(I)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->startDate:Ljava/util/Calendar;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->endDate:Ljava/util/Calendar;

    invoke-virtual {v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->y49f28(Ljava/util/Calendar;Ljava/util/Calendar;)LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/v6Lhm3/qp12q6/qkC052/x8dK62;->build()LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    return-void
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->title:Landroid/widget/TextView;

    const-string v1, "DDeGd"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->btnNext:Landroid/widget/TextView;

    const-string v1, "DDeGa"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f0901ee

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->ivDatePickFrom:Landroid/widget/ImageView;

    const v0, 0x7f0901ef

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->ivDatePickTo:Landroid/widget/ImageView;

    const v0, 0x7f09063b

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->tvStartTime:Landroid/widget/TextView;

    const v0, 0x7f0905bf

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->tvEndTime:Landroid/widget/TextView;

    const v0, 0x7f09041b

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_one:Landroid/widget/RadioGroup;

    const v0, 0x7f09041d

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_two:Landroid/widget/RadioGroup;

    const v0, 0x7f09041c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_three:Landroid/widget/RadioGroup;

    const v0, 0x7f0903f3

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_all:Landroid/widget/RadioButton;

    const v0, 0x7f0903f7

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_ecload:Landroid/widget/RadioButton;

    const v0, 0x7f0903f5

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_ecbill:Landroid/widget/RadioButton;

    const v0, 0x7f0903f6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_eccash:Landroid/widget/RadioButton;

    const v0, 0x7f0903fb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_gopay:Landroid/widget/RadioButton;

    const v0, 0x7f090402

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_remit:Landroid/widget/RadioButton;

    const v0, 0x7f090405

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioButton;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_voucher:Landroid/widget/RadioButton;

    return-void
.end method

.method private gVx5r4(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->btnFlag:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->pvTime:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/wJfbB2;->show()V

    return-void
.end method

.method private jKQ8Q4()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->tvEndTime:Landroid/widget/TextView;

    const-string v1, "DDeGp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->tvStartTime:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateStart:Ljava/util/Date;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateEnd:Ljava/util/Date;

    return-void
.end method

.method private lNRRb5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->ivDatePickFrom:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->ivDatePickTo:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_all:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_ecload:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_ecbill:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_eccash:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_gopay:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_remit:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_voucher:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_all:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_ecload:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_ecbill:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_eccash:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_gopay:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_remit:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rb_voucher:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_one:Landroid/widget/RadioGroup;

    invoke-virtual {v0, p0}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_two:Landroid/widget/RadioGroup;

    invoke-virtual {v0, p0}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_three:Landroid/widget/RadioGroup;

    invoke-virtual {v0, p0}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    return-void
.end method

.method private s5tCe7()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateEnd:Ljava/util/Date;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateStart:Ljava/util/Date;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateEnd:Ljava/util/Date;

    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-lez v0, :cond_1

    const v0, 0x7f110304

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->sF5qg6(Ljava/lang/String;Z)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->jKQ8Q4()V

    :cond_1
    return-void
.end method

.method private setDate(Ljava/util/Date;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->btnFlag:Z

    const-string v1, "DDeGS"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateStart:Ljava/util/Date;

    invoke-static {p1, v1}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->getTime(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->startTime:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->tvStartTime:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dateEnd:Ljava/util/Date;

    invoke-static {p1, v1}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->getTime(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->endTime:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->tvEndTime:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->s5tCe7()V

    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->isCheck:Z

    if-nez v0, :cond_1

    const v0, 0x7f1102fc

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->startTime:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->endTime:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->startTime:Ljava/lang/String;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->endTime:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v4}, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->finish()V

    return-void

    :cond_3
    :goto_1
    const v0, 0x7f1102fb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->getId()I

    move-result p1

    const/4 v0, -0x1

    sparse-switch p1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_one:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_two:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :sswitch_1
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_one:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_three:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :sswitch_2
    if-eqz p2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_two:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->rg_three:Landroid/widget/RadioGroup;

    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    :cond_1
    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f0903f3 -> :sswitch_2
        0x7f0903f5 -> :sswitch_2
        0x7f0903f6 -> :sswitch_1
        0x7f0903f7 -> :sswitch_2
        0x7f0903fb -> :sswitch_1
        0x7f090402 -> :sswitch_1
        0x7f090405 -> :sswitch_0
    .end sparse-switch
.end method

.method public onCheckedChanged(Landroid/widget/RadioGroup;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->isCheck:Z

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onClick(Landroid/view/View;)V

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    sparse-switch p1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string p1, "DDeGu"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_1
    const-string p1, "DDeGc"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_2
    const-string p1, "DDeGO"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_3
    const-string p1, "DDeGo"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_4
    const-string p1, "DDeGi"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_5
    const-string p1, "DDeGC"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_6
    const-string p1, "DDeG3"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->transactionType:Ljava/lang/String;

    goto :goto_1

    :sswitch_7
    const/4 p1, 0x0

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->gVx5r4(Z)V

    goto :goto_1

    :sswitch_8
    const/4 p1, 0x1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->gVx5r4(Z)V

    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f0901ee -> :sswitch_8
        0x7f0901ef -> :sswitch_7
        0x7f0903f3 -> :sswitch_6
        0x7f0903f5 -> :sswitch_5
        0x7f0903f6 -> :sswitch_4
        0x7f0903f7 -> :sswitch_3
        0x7f0903fb -> :sswitch_2
        0x7f090402 -> :sswitch_1
        0x7f090405 -> :sswitch_0
    .end sparse-switch
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->lNRRb5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;->bjtds4()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00ab

    return v0
.end method
