.class public LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;
.super LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# static fields
.field private static final TAG_CANCEL:Ljava/lang/String;

.field private static final TAG_SUBMIT:Ljava/lang/String;


# instance fields
.field private wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "n0H"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->TAG_CANCEL:Ljava/lang/String;

    const-string v0, "n0K"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->TAG_SUBMIT:Ljava/lang/String;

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

    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->context:Landroid/content/Context;

    invoke-direct {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dzBDh8(Landroid/content/Context;)V

    return-void
.end method

.method private dEfsF5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option1:I

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option2:I

    iget-object v3, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v3, v3, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option3:I

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setCurrentItems(III)V

    :cond_1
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
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->setDialogOutSideCancelable()V

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->initViews()V

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->initAnim()V

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->initEvents()V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->customListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;

    if-nez v0, :cond_4

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->layoutRes:I

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    sget v0, LvUK9P3/v6Lhm3/qp12q6/R$id;->tvTitle:I

    invoke-virtual {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    sget v1, LvUK9P3/v6Lhm3/qp12q6/R$id;->rv_topbar:I

    invoke-virtual {p0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout;

    sget v2, LvUK9P3/v6Lhm3/qp12q6/R$id;->btnSubmit:I

    invoke-virtual {p0, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    sget v3, LvUK9P3/v6Lhm3/qp12q6/R$id;->btnCancel:I

    invoke-virtual {p0, v3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/Button;

    const-string v4, "n0J"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    const-string v4, "n04"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    invoke-virtual {v2, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {v3, p0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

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
    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v4, v4, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentConfirm:Ljava/lang/String;

    :goto_1
    invoke-virtual {v2, v4}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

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
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentCancel:Ljava/lang/String;

    :goto_2
    invoke-virtual {v3, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentTitle:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_3

    const-string p1, "n0w"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    :cond_3
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textContentTitle:Ljava/lang/String;

    :goto_3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorConfirm:I

    invoke-virtual {v2, p1}, Landroid/widget/Button;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCancel:I

    invoke-virtual {v3, p1}, Landroid/widget/Button;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorTitle:I

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorTitle:I

    invoke-virtual {v1, p1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeSubmitCancel:I

    int-to-float p1, p1

    invoke-virtual {v2, p1}, Landroid/widget/Button;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeSubmitCancel:I

    int-to-float p1, p1

    invoke-virtual {v3, p1}, Landroid/widget/Button;->setTextSize(F)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeTitle:I

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    goto :goto_4

    :cond_4
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->customListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->layoutRes:I

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->contentContainer:Landroid/view/ViewGroup;

    invoke-virtual {p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-interface {v0, p1}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/o3UMA0;->customLayout(Landroid/view/View;)V

    :goto_4
    sget p1, LvUK9P3/v6Lhm3/qp12q6/R$id;->optionspicker:I

    invoke-virtual {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->bgColorWheel:I

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    new-instance v0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isRestoreItem:Z

    invoke-direct {v0, p1, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;-><init>(Landroid/view/View;Z)V

    iput-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->optionsSelectChangeListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setOptionsSelectChangeListener(LvUK9P3/v6Lhm3/qp12q6/tesxu8/nT7tr5;)V

    :cond_5
    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textSizeContent:I

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setTextContentSize(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->itemsVisibleCount:I

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setItemsVisible(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isAlphaGradient:Z

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setAlphaGradient(Z)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label1:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label2:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->label3:Ljava/lang/String;

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setLabels(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_one:I

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_two:I

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->x_offset_three:I

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setTextXOffset(III)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic1:Z

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic2:Z

    iget-object v2, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v2, v2, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cyclic3:Z

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setCyclic(ZZZ)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->font:Landroid/graphics/Typeface;

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setTypeface(Landroid/graphics/Typeface;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean p1, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelable:Z

    invoke-virtual {p0, p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->setOutSideCancelable(Z)LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerColor:I

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setDividerColor(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->dividerType:LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setDividerType(LvUK9P3/ybNBA8/mUdVZ1/y7Pqs7$lABk78;)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->lineSpacingMultiplier:F

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setLineSpacingMultiplier(F)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorOut:I

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setTextColorOut(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->textColorCenter:I

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setTextColorCenter(I)V

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isCenterLabel:Z

    invoke-virtual {p1, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->isCenterLabel(Z)V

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
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-boolean v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->isDialog:Z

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

    const-string v1, "n01"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->returnData()V

    goto :goto_1

    :cond_1
    const-string v1, "n0R"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelListener:Landroid/view/View$OnClickListener;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->cancelListener:Landroid/view/View$OnClickListener;

    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    :cond_2
    :goto_1
    invoke-virtual {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dismiss()V

    return-void
.end method

.method public returnData()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v0, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->optionsSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/k6cma0;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    invoke-virtual {v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->getCurrentItems()[I

    move-result-object v0

    iget-object v1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iget-object v1, v1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->optionsSelectListener:LvUK9P3/v6Lhm3/qp12q6/tesxu8/k6cma0;

    const/4 v2, 0x0

    aget v2, v0, v2

    const/4 v3, 0x1

    aget v3, v0, v3

    const/4 v4, 0x2

    aget v0, v0, v4

    iget-object v4, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->clickView:Landroid/view/View;

    invoke-interface {v1, v2, v3, v0, v4}, LvUK9P3/v6Lhm3/qp12q6/tesxu8/k6cma0;->onOptionsSelect(IIILandroid/view/View;)V

    :cond_1
    return-void
.end method

.method public setNPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setLinkage(Z)V

    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    invoke-virtual {v0, p1, p2, p3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setNPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dEfsF5()V

    return-void
.end method

.method public setPicker(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->setPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public setPicker(Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->setPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public setPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "TT;>;>;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->wheelOptions:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;

    invoke-virtual {v0, p1, p2, p3}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/psDHs8;->setPicker(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dEfsF5()V

    return-void
.end method

.method public setSelectOptions(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option1:I

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dEfsF5()V

    return-void
.end method

.method public setSelectOptions(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option1:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option2:I

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dEfsF5()V

    return-void
.end method

.method public setSelectOptions(III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p1, v0, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option1:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p2, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option2:I

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->mPickerOptions:LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;

    iput p3, p1, LvUK9P3/v6Lhm3/qp12q6/hJpNA6/byRE23;->option3:I

    invoke-direct {p0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->dEfsF5()V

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

    invoke-virtual {p0, v0}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/w07Ht8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method
