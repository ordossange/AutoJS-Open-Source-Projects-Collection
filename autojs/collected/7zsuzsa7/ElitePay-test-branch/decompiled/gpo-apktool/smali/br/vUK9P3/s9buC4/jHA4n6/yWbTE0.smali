.class public Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;
.super Landroidx/appcompat/widget/AppCompatEditText;
.source "MaskedEditText.java"

# interfaces
.implements Landroid/text/TextWatcher;


# static fields
.field public static final SPACE:Ljava/lang/String;


# instance fields
.field private allowedChars:Ljava/lang/String;

.field private charRepresentation:C

.field private deniedChars:Ljava/lang/String;

.field private editingAfter:Z

.field private editingBefore:Z

.field private editingOnChanged:Z

.field private focusChangeListener:Landroid/view/View$OnFocusChangeListener;

.field private ignore:Z

.field private initialized:Z

.field private keepHint:Z

.field private lastValidMaskPosition:I

.field private mask:Ljava/lang/String;

.field private maskToRaw:[I

.field protected maxRawLength:I

.field private rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

.field private rawToMask:[I

.field private selection:I

.field private selectionChanged:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "nnt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->SPACE:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 45
    :goto_0
    invoke-direct {p0, p1}, Landroidx/appcompat/widget/AppCompatEditText;-><init>(Landroid/content/Context;)V

    .line 46
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 50
    :goto_0
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/widget/AppCompatEditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 51
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->init()V

    .line 53
    sget-object v0, Lbr/vUK9P3/s9buC4/jHA4n6/R$styleable;->MaskedEditText:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 54
    sget p2, Lbr/vUK9P3/s9buC4/jHA4n6/R$styleable;->MaskedEditText_mask:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    .line 56
    sget p2, Lbr/vUK9P3/s9buC4/jHA4n6/R$styleable;->MaskedEditText_allowed_chars:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->allowedChars:Ljava/lang/String;

    .line 57
    sget p2, Lbr/vUK9P3/s9buC4/jHA4n6/R$styleable;->MaskedEditText_denied_chars:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->deniedChars:Ljava/lang/String;

    .line 59
    sget p2, Lbr/vUK9P3/s9buC4/jHA4n6/R$styleable;->MaskedEditText_char_representation:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    if-nez p2, :cond_1

    const/16 p2, 0x23

    .line 62
    iput-char p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->charRepresentation:C

    goto :goto_1

    .line 64
    :cond_1
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result p2

    iput-char p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->charRepresentation:C

    .line 67
    :goto_1
    sget p2, Lbr/vUK9P3/s9buC4/jHA4n6/R$styleable;->MaskedEditText_keep_hint:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->keepHint:Z

    .line 69
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->cleanUp()V

    .line 72
    new-instance p2, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$1;

    invoke-direct {p2, p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$1;-><init>(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)V

    invoke-virtual {p0, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 84
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 170
    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/appcompat/widget/AppCompatEditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 171
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->init()V

    return-void
.end method

.method static synthetic access$000(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)Landroid/view/View$OnFocusChangeListener;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 21
    :goto_0
    iget-object p0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->focusChangeListener:Landroid/view/View$OnFocusChangeListener;

    return-object p0
.end method

.method static synthetic access$102(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 21
    :goto_0
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selectionChanged:Z

    return p1
.end method

.method static synthetic access$200(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 21
    :goto_0
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->qZCdl2()I

    move-result p0

    return p0
.end method

.method private ae1aS7()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 166
    :goto_0
    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getHint()Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method private cleanUp()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    .line 120
    iput-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->initialized:Z

    .line 122
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->eqsyw7()V

    .line 124
    new-instance v1, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-direct {v1}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;-><init>()V

    iput-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    .line 125
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    aget v1, v1, v0

    iput v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selection:I

    const/4 v1, 0x1

    .line 127
    iput-boolean v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    .line 128
    iput-boolean v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingOnChanged:Z

    .line 129
    iput-boolean v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingAfter:Z

    .line 130
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ae1aS7()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v2}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v2

    if-nez v2, :cond_1

    .line 131
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ihMk95()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {p0, v2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    .line 133
    :cond_1
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->d8ESp4()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setText(Ljava/lang/CharSequence;)V

    .line 135
    :goto_1
    iput-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    .line 136
    iput-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingOnChanged:Z

    .line 137
    iput-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingAfter:Z

    .line 139
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    iget-object v2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    sub-int/2addr v2, v1

    invoke-direct {p0, v2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->oz3XH8(I)I

    move-result v2

    aget v0, v0, v2

    add-int/2addr v0, v1

    iput v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maxRawLength:I

    .line 140
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->w0NAx6()I

    move-result v0

    iput v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->lastValidMaskPosition:I

    .line 141
    iput-boolean v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->initialized:Z

    .line 143
    new-instance v0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;

    invoke-direct {v0, p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;-><init>(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)V

    invoke-super {p0, v0}, Landroidx/appcompat/widget/AppCompatEditText;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    return-void
.end method

.method private clear(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 454
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->deniedChars:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 455
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    array-length v2, v0

    move v3, v1

    :goto_1
    if-ge v3, v2, :cond_1

    aget-char v4, v0, v3

    .line 456
    invoke-static {v4}, Ljava/lang/Character;->toString(C)Ljava/lang/String;

    move-result-object v4

    const-string v5, "nnx"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .line 460
    :cond_1
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->allowedChars:Ljava/lang/String;

    if-eqz v0, :cond_4

    .line 461
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 463
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    array-length v2, p1

    :goto_2
    if-ge v1, v2, :cond_3

    aget-char v3, p1, v1

    .line 464
    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->allowedChars:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 465
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 469
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_4
    return-object p1
.end method

.method private d8ESp4()Ljava/lang/String;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 391
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v0

    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    array-length v2, v1

    if-ge v0, v2, :cond_1

    .line 392
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v0

    aget v0, v1, v0

    goto :goto_1

    .line 394
    :cond_1
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    .line 396
    :goto_1
    new-array v1, v0, [C

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v0, :cond_3

    .line 398
    iget-object v3, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v3, v3, v2

    const/4 v4, -0x1

    if-ne v3, v4, :cond_2

    .line 400
    iget-object v3, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    aput-char v3, v1, v2

    goto :goto_3

    .line 402
    :cond_2
    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v4, v3}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->charAt(I)C

    move-result v3

    aput-char v3, v1, v2

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    .line 405
    :cond_3
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    return-object v0
.end method

.method private eOzCI3(II)Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 432
    :goto_0
    new-instance v0, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;

    invoke-direct {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;-><init>()V

    move v1, p1

    :goto_1
    if-gt v1, p2, :cond_3

    .line 433
    iget-object v2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_3

    .line 434
    iget-object v2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v2, v2, v1

    const/4 v3, -0x1

    if-eq v2, v3, :cond_2

    .line 435
    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->getStart()I

    move-result v2

    if-ne v2, v3, :cond_1

    .line 436
    iget-object v2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v2, v2, v1

    invoke-virtual {v0, v2}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->setStart(I)V

    .line 438
    :cond_1
    iget-object v2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v2, v2, v1

    invoke-virtual {v0, v2}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->setEnd(I)V

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 441
    :cond_3
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-ne p2, v1, :cond_4

    .line 442
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v1}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v1

    invoke-virtual {v0, v1}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->setEnd(I)V

    .line 444
    :cond_4
    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->getStart()I

    move-result v1

    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->getEnd()I

    move-result v2

    if-ne v1, v2, :cond_5

    if-ge p1, p2, :cond_5

    .line 445
    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->getStart()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->oz3XH8(I)I

    move-result p1

    .line 446
    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->getStart()I

    move-result p2

    if-ge p1, p2, :cond_5

    .line 447
    invoke-virtual {v0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->setStart(I)V

    :cond_5
    return-object v0
.end method

.method private ecegQ8(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_1

    .line 263
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v0, v0, p1

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_1
    return p1
.end method

.method private eqsyw7()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 205
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    new-array v0, v0, [I

    .line 206
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    new-array v1, v1, [I

    iput-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    .line 210
    const-string v1, "nnT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_1
    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v3, v5, :cond_3

    .line 211
    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    move-result v5

    .line 212
    iget-char v6, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->charRepresentation:C

    if-ne v5, v6, :cond_1

    .line 213
    aput v3, v0, v4

    .line 214
    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    add-int/lit8 v6, v4, 0x1

    aput v4, v5, v3

    move v4, v6

    goto :goto_2

    .line 217
    :cond_1
    invoke-static {v5}, Ljava/lang/Character;->toString(C)Ljava/lang/String;

    move-result-object v5

    .line 218
    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_2

    .line 219
    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 221
    :cond_2
    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    const/4 v6, -0x1

    aput v6, v5, v3

    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    const/16 v3, 0x20

    .line 224
    invoke-virtual {v1, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    if-gez v3, :cond_4

    .line 225
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "nnY"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 228
    :cond_4
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 230
    new-array v1, v4, [I

    iput-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    :goto_3
    if-ge v2, v4, :cond_5

    .line 232
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    aget v3, v0, v2

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_5
    return-void
.end method

.method private ihMk95()Ljava/lang/CharSequence;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 409
    :goto_0
    new-instance v0, Landroid/text/SpannableStringBuilder;

    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 411
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    const/4 v2, 0x0

    aget v1, v1, v2

    move v3, v2

    .line 412
    :goto_1
    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v3, v4, :cond_6

    .line 413
    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v4, v4, v3

    const/4 v5, -0x1

    if-eq v4, v5, :cond_2

    .line 415
    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v5}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v5

    if-ge v4, v5, :cond_1

    .line 416
    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v5, v4}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->charAt(I)C

    move-result v4

    invoke-virtual {v0, v4}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_2

    .line 418
    :cond_1
    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getHint()Ljava/lang/CharSequence;

    move-result-object v4

    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v5, v5, v3

    invoke-interface {v4, v5}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    invoke-virtual {v0, v4}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_2

    .line 421
    :cond_2
    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-virtual {v0, v4}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 423
    :goto_2
    iget-boolean v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->keepHint:Z

    if-eqz v4, :cond_3

    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v4}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v4

    iget-object v5, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    array-length v6, v5

    if-ge v4, v6, :cond_3

    iget-object v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v4}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v4

    aget v4, v5, v4

    if-ge v3, v4, :cond_4

    :cond_3
    iget-boolean v4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->keepHint:Z

    if-nez v4, :cond_5

    if-lt v3, v1, :cond_5

    .line 425
    :cond_4
    new-instance v4, Landroid/text/style/ForegroundColorSpan;

    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getCurrentHintTextColor()I

    move-result v5

    invoke-direct {v4, v5}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    add-int/lit8 v5, v3, 0x1

    invoke-virtual {v0, v4, v3, v5, v2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    :cond_5
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_6
    return-object v0
.end method

.method private init()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 237
    :goto_0
    invoke-virtual {p0, p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->addTextChangedListener(Landroid/text/TextWatcher;)V

    return-void
.end method

.method private oz3XH8(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_1
    :goto_0
    if-ltz p1, :cond_2

    .line 372
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v0, v0, p1

    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    add-int/lit8 p1, p1, -0x1

    if-gez p1, :cond_1

    const/4 p1, 0x0

    .line 375
    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->r7CnY6(I)I

    move-result p1

    :cond_2
    return p1
.end method

.method private pwXpu0(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 356
    :goto_0
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->qZCdl2()I

    move-result v0

    if-le p1, v0, :cond_1

    .line 357
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->qZCdl2()I

    move-result p1

    return p1

    .line 359
    :cond_1
    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->r7CnY6(I)I

    move-result p1

    return p1
.end method

.method private qZCdl2()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 382
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v0

    iget v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maxRawLength:I

    if-ne v0, v1, :cond_1

    .line 383
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v1}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    aget v0, v0, v1

    add-int/lit8 v0, v0, 0x1

    return v0

    .line 385
    :cond_1
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v1}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v1

    aget v0, v0, v1

    invoke-direct {p0, v0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->r7CnY6(I)I

    move-result v0

    return v0
.end method

.method private r7CnY6(I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 364
    :goto_0
    iget v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->lastValidMaskPosition:I

    if-ge p1, v0, :cond_1

    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v1, v1, p1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    if-le p1, v0, :cond_2

    add-int/lit8 v0, v0, 0x1

    return v0

    :cond_2
    return p1
.end method

.method private w0NAx6()I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 159
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    array-length v0, v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_2

    .line 160
    iget-object v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    aget v1, v1, v0

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    return v0

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    .line 162
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "nn2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 294
    :goto_0
    iget-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingAfter:Z

    if-nez p1, :cond_3

    iget-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    if-eqz p1, :cond_3

    iget-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingOnChanged:Z

    if-eqz p1, :cond_3

    const/4 p1, 0x1

    .line 295
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingAfter:Z

    .line 296
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ae1aS7()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->keepHint:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {p1}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result p1

    if-nez p1, :cond_2

    .line 297
    :cond_1
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ihMk95()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    .line 299
    :cond_2
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->d8ESp4()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    const/4 p1, 0x0

    .line 302
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selectionChanged:Z

    .line 303
    iget v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selection:I

    invoke-virtual {p0, v0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setSelection(I)V

    .line 305
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    .line 306
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingOnChanged:Z

    .line 307
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingAfter:Z

    .line 308
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ignore:Z

    :cond_3
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 243
    :goto_0
    iget-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    if-nez p1, :cond_4

    const/4 p1, 0x1

    .line 244
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    .line 245
    iget v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->lastValidMaskPosition:I

    if-le p2, v0, :cond_1

    .line 246
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ignore:Z

    :cond_1
    if-nez p4, :cond_2

    .line 250
    invoke-direct {p0, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ecegQ8(I)I

    move-result p1

    goto :goto_1

    :cond_2
    move p1, p2

    :goto_1
    add-int p4, p2, p3

    .line 252
    invoke-direct {p0, p1, p4}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->eOzCI3(II)Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;

    move-result-object p1

    .line 253
    invoke-virtual {p1}, Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;->getStart()I

    move-result p4

    const/4 v0, -0x1

    if-eq p4, v0, :cond_3

    .line 254
    iget-object p4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {p4, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->subtractFromString(Lbr/vUK9P3/s9buC4/jHA4n6/qVuTc6;)V

    :cond_3
    if-lez p3, :cond_4

    .line 257
    invoke-direct {p0, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->oz3XH8(I)I

    move-result p1

    iput p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selection:I

    :cond_4
    return-void
.end method

.method public getCharRepresentation()C
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 193
    :goto_0
    iget-char v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->charRepresentation:C

    return v0
.end method

.method public getMask()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 180
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    return-object v0
.end method

.method public getRawText()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 184
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->getText()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public isKeepHint()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 313
    :goto_0
    iget-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->keepHint:Z

    return v0
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 98
    :goto_0
    check-cast p1, Landroid/os/Bundle;

    .line 99
    const-string v0, "nnE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroidx/appcompat/widget/AppCompatEditText;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 100
    const-string v0, "nnA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 102
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "nn6"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "nn5"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    invoke-virtual {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 89
    :goto_0
    invoke-super {p0}, Landroidx/appcompat/widget/AppCompatEditText;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    .line 90
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 91
    const-string v2, "nn9"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 92
    const-string v0, "nnr"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getRawText()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method protected onSelectionChanged(II)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 326
    :goto_0
    iget-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->initialized:Z

    if-eqz v0, :cond_6

    .line 327
    iget-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selectionChanged:Z

    const/4 v1, 0x1

    if-nez v0, :cond_5

    .line 328
    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->pwXpu0(I)I

    move-result p1

    .line 329
    invoke-direct {p0, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->pwXpu0(I)I

    move-result p2

    .line 332
    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v0}, Landroid/text/Editable;->length()I

    move-result v0

    if-le p1, v0, :cond_1

    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-interface {p1}, Landroid/text/Editable;->length()I

    move-result p1

    :cond_1
    const/4 v0, 0x0

    if-gez p1, :cond_2

    move p1, v0

    .line 336
    :cond_2
    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-interface {v2}, Landroid/text/Editable;->length()I

    move-result v2

    if-le p2, v2, :cond_3

    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getText()Landroid/text/Editable;

    move-result-object p2

    invoke-interface {p2}, Landroid/text/Editable;->length()I

    move-result p2

    :cond_3
    if-gez p2, :cond_4

    move p2, v0

    .line 339
    :cond_4
    invoke-virtual {p0, p1, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setSelection(II)V

    .line 340
    iput-boolean v1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selectionChanged:Z

    goto :goto_1

    .line 343
    :cond_5
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-virtual {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->length()I

    move-result v0

    sub-int/2addr v0, v1

    if-le p1, v0, :cond_6

    .line 344
    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->pwXpu0(I)I

    move-result v0

    .line 345
    invoke-direct {p0, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->pwXpu0(I)I

    move-result v1

    if-ltz v0, :cond_6

    .line 346
    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-interface {v2}, Landroid/text/Editable;->length()I

    move-result v2

    if-ge v1, v2, :cond_6

    .line 347
    invoke-virtual {p0, v0, v1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setSelection(II)V

    .line 352
    :cond_6
    :goto_1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/widget/AppCompatEditText;->onSelectionChanged(II)V

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 271
    :goto_0
    iget-boolean p3, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingOnChanged:Z

    if-nez p3, :cond_3

    iget-boolean p3, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingBefore:Z

    if-eqz p3, :cond_3

    const/4 p3, 0x1

    .line 272
    iput-boolean p3, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->editingOnChanged:Z

    .line 273
    iget-boolean v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->ignore:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    if-lez p4, :cond_3

    .line 277
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maskToRaw:[I

    invoke-direct {p0, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->r7CnY6(I)I

    move-result v1

    aget v0, v0, v1

    add-int/2addr p4, p2

    .line 278
    invoke-interface {p1, p2, p4}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    .line 279
    iget-object p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawText:Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;

    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->clear(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget p4, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->maxRawLength:I

    invoke-virtual {p2, p1, v0, p4}, Lbr/vUK9P3/s9buC4/jHA4n6/kfG7f9;->addToString(Ljava/lang/String;II)I

    move-result p1

    .line 280
    iget-boolean p2, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->initialized:Z

    if-eqz p2, :cond_3

    add-int/2addr v0, p1

    .line 282
    iget-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->rawToMask:[I

    array-length p2, p1

    if-ge v0, p2, :cond_2

    .line 283
    aget p1, p1, v0

    goto :goto_1

    .line 285
    :cond_2
    iget p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->lastValidMaskPosition:I

    add-int/2addr p1, p3

    .line 286
    :goto_1
    invoke-direct {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->r7CnY6(I)I

    move-result p1

    iput p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->selection:I

    :cond_3
    return-void
.end method

.method public setCharRepresentation(C)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 188
    :goto_0
    iput-char p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->charRepresentation:C

    .line 189
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->cleanUp()V

    return-void
.end method

.method public setKeepHint(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 317
    :goto_0
    iput-boolean p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->keepHint:Z

    .line 318
    invoke-virtual {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->getRawText()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setMask(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 175
    :goto_0
    iput-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->mask:Ljava/lang/String;

    .line 176
    invoke-direct {p0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->cleanUp()V

    return-void
.end method

.method public setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 116
    :goto_0
    iput-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->focusChangeListener:Landroid/view/View$OnFocusChangeListener;

    return-void
.end method

.method public setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 109
    :goto_0
    invoke-super {p0, p1, p2}, Landroidx/appcompat/widget/AppCompatEditText;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    return-void
.end method
