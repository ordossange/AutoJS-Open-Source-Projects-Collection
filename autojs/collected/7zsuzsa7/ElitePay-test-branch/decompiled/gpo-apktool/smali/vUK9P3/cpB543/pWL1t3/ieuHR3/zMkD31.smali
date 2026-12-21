.class public LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;
.super LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;


# instance fields
.field private cancel:Landroid/widget/Button;

.field private confirmation:Landroid/widget/Button;

.field private mContext:Landroid/content/Context;

.field private mDialogInfo:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/xwfT67;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mContext:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->dzBDh8()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mDialog:Landroid/app/Dialog;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->confirmation:I

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->confirmation:Landroid/widget/Button;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mDialog:Landroid/app/Dialog;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->cancel:I

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->cancel:Landroid/widget/Button;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mDialog:Landroid/app/Dialog;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->dialog_info:I

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mDialogInfo:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->cancel:Landroid/widget/Button;

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$1;

    invoke-direct {v1, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$1;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->confirmation:Landroid/widget/Button;

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;

    invoke-direct {v1, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$2;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method protected getDialogWidth()I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-double v0, v0

    const-wide v2, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v0, v2

    double-to-int v0, v0

    return v0
.end method

.method public getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/cpB543/pWL1t3/R$layout;->cup_dialog_alert:I

    return v0
.end method

.method public setSettingContent(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->mDialogInfo:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method
