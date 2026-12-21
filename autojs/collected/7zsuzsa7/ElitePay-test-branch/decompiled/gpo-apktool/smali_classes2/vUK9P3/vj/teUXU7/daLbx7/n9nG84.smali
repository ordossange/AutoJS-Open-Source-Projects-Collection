.class public LvUK9P3/vj/teUXU7/daLbx7/n9nG84;
.super Landroid/widget/RelativeLayout;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;
    }
.end annotation


# instance fields
.field private codes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private context:Landroid/content/Context;

.field private et_code:Landroid/widget/EditText;

.field private imm:Landroid/view/inputmethod/InputMethodManager;

.field private onInputListener:LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;

.field private pin1:Landroid/view/View;

.field private pin1_set:Landroid/view/View;

.field private pin2:Landroid/view/View;

.field private pin2_set:Landroid/view/View;

.field private pin3:Landroid/view/View;

.field private pin3_set:Landroid/view/View;

.field private pin4:Landroid/view/View;

.field private pin4_set:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->context:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->cpaDr6()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->context:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->cpaDr6()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Landroid/widget/EditText;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->et_code:Landroid/widget/EditText;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    return-object p0
.end method

.method static synthetic access$102(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;Ljava/util/List;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    return-object p1
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->hrnlH2()V

    return-void
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)Landroid/view/inputmethod/InputMethodManager;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->imm:Landroid/view/inputmethod/InputMethodManager;

    return-object p0
.end method

.method private cpaDr6()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->context:Landroid/content/Context;

    const-string v1, "DDLO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->imm:Landroid/view/inputmethod/InputMethodManager;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->context:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c017d

    invoke-virtual {v0, v1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->dzBDh8(Landroid/view/View;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->initEvent()V

    return-void
.end method

.method private dzBDh8(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0903c8

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin1:Landroid/view/View;

    const v0, 0x7f0903ca

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin2:Landroid/view/View;

    const v0, 0x7f0903cc

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin3:Landroid/view/View;

    const v0, 0x7f0903ce

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4:Landroid/view/View;

    const v0, 0x7f0903c9

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin1_set:Landroid/view/View;

    const v0, 0x7f0903cb

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin2_set:Landroid/view/View;

    const v0, 0x7f0903cd

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin3_set:Landroid/view/View;

    const v0, 0x7f0903cf

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4_set:Landroid/view/View;

    const v0, 0x7f09013c

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/EditText;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->et_code:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->requestFocus()Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->et_code:Landroid/widget/EditText;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setLongClickable(Z)V

    return-void
.end method

.method private g5M0K6()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->onInputListener:LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->onInputListener:LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->getPin()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;->onSucess(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->onInputListener:LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;->onInput()V

    :goto_1
    return-void
.end method

.method private hrnlH2()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/16 v1, 0x8

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin1_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin2_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin3_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-lt v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin1_set:Landroid/view/View;

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin2_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin3_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x2

    if-lt v0, v2, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin2_set:Landroid/view/View;

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin3_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x3

    if-lt v0, v2, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin3_set:Landroid/view/View;

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4_set:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x4

    if-lt v0, v1, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->pin4_set:Landroid/view/View;

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_5
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->g5M0K6()V

    return-void
.end method

.method private initEvent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->et_code:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$1;-><init>(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->et_code:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$2;-><init>(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    return-void
.end method


# virtual methods
.method public cleanPin()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->hrnlH2()V

    return-void
.end method

.method public getPin()Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->codes:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public setOnInputListener(LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->onInputListener:LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;

    return-void
.end method

.method public showSoftInput()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->imm:Landroid/view/inputmethod/InputMethodManager;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->et_code:Landroid/widget/EditText;

    if-eqz v0, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$3;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84$3;-><init>(LvUK9P3/vj/teUXU7/daLbx7/n9nG84;)V

    const-wide/16 v2, 0xc8

    invoke-virtual {v0, v1, v2, v3}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return-void
.end method
