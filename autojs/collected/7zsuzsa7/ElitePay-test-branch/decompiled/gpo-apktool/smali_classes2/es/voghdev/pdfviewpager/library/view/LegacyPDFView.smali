.class public Les/voghdev/pdfviewpager/library/view/LegacyPDFView;
.super Landroid/widget/LinearLayout;
.source "LegacyPDFView.java"

# interfaces
.implements Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;


# instance fields
.field button:Landroid/widget/Button;

.field downloadFile:Les/voghdev/pdfviewpager/library/remote/DownloadFile;

.field progressBar:Landroid/widget/ProgressBar;

.field textView:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 39
    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 40
    invoke-direct {p0, p1}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->init(Landroid/util/AttributeSet;)V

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
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 51
    invoke-direct {p0, p2}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->init(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 55
    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 56
    invoke-direct {p0, p2}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->init(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Les/voghdev/pdfviewpager/library/remote/DownloadFile;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 44
    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 45
    iput-object p2, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->downloadFile:Les/voghdev/pdfviewpager/library/remote/DownloadFile;

    const/4 p1, 0x0

    .line 46
    invoke-direct {p0, p1}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->init(Landroid/util/AttributeSet;)V

    return-void
.end method

.method private init(Landroid/util/AttributeSet;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 60
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getLayoutId()I

    move-result v1

    invoke-static {v0, v1, p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    .line 62
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->legacy_pdf_textView:I

    invoke-virtual {p0, v0, v1}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->viewFound(Landroid/view/View;I)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 63
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->legacy_pdf_textView:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->textView:Landroid/widget/TextView;

    .line 65
    :cond_1
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->legacy_pdf_button:I

    invoke-virtual {p0, v0, v1}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->viewFound(Landroid/view/View;I)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 66
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->legacy_pdf_button:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    iput-object v1, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->button:Landroid/widget/Button;

    .line 68
    :cond_2
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->legacy_pdf_progressBar:I

    invoke-virtual {p0, v0, v1}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->viewFound(Landroid/view/View;I)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 69
    sget v1, Les/voghdev/pdfviewpager/library/R$id;->legacy_pdf_progressBar:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ProgressBar;

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->progressBar:Landroid/widget/ProgressBar;

    .line 72
    :cond_3
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->downloadFile:Les/voghdev/pdfviewpager/library/remote/DownloadFile;

    if-nez v0, :cond_4

    .line 73
    new-instance v0, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;

    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    invoke-direct {v0, v1, v2, p0}, Les/voghdev/pdfviewpager/library/remote/DownloadFileUrlConnectionImpl;-><init>(Landroid/content/Context;Landroid/os/Handler;Les/voghdev/pdfviewpager/library/remote/DownloadFile$Listener;)V

    iput-object v0, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->downloadFile:Les/voghdev/pdfviewpager/library/remote/DownloadFile;

    :cond_4
    if-eqz p1, :cond_5

    .line 79
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Les/voghdev/pdfviewpager/library/R$styleable;->LegacyPDFView:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 81
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_5
    return-void
.end method


# virtual methods
.method protected getButton()Landroid/widget/Button;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 127
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->button:Landroid/widget/Button;

    return-object v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 115
    :goto_0
    sget v0, Les/voghdev/pdfviewpager/library/R$layout;->view_legacy_pdf:I

    return v0
.end method

.method public getMax()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 94
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getProgressBar()Landroid/widget/ProgressBar;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getMax()I

    move-result v0

    return v0
.end method

.method protected getProgressBar()Landroid/widget/ProgressBar;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 123
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->progressBar:Landroid/widget/ProgressBar;

    return-object v0
.end method

.method protected getTextView()Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 119
    :goto_0
    iget-object v0, p0, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->textView:Landroid/widget/TextView;

    return-object v0
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onProgressUpdate(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 144
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getMax()I

    move-result v0

    if-eq v0, p2, :cond_1

    .line 145
    invoke-virtual {p0, p2}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->setMax(I)V

    .line 148
    :cond_1
    invoke-virtual {p0, p1}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->setProgress(I)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public setMax(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 98
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getProgressBar()Landroid/widget/ProgressBar;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setMax(I)V

    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 90
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getButton()Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public setProgress(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 102
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getProgressBar()Landroid/widget/ProgressBar;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    return-void
.end method

.method public setText(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 110
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getTextView()Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    return-void
.end method

.method public setText(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 106
    :goto_0
    invoke-virtual {p0}, Les/voghdev/pdfviewpager/library/view/LegacyPDFView;->getTextView()Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method protected viewFound(Landroid/view/View;I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 86
    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method
