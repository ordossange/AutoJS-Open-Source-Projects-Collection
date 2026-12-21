.class public LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1$zYxX34;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1$zYxX34;"
    }
.end annotation


# instance fields
.field private addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

.field private fileName:Ljava/lang/String;

.field filePath:Ljava/lang/String;

.field private futureStudioIconFile:Ljava/io/File;

.field private final htmlFil:Ljava/lang/String;

.field private final htmlen:Ljava/lang/String;

.field private initSystemBrightness:I

.field private item:Ljava/lang/String;

.field private language:Ljava/lang/String;

.field private payType:I

.field pdfFolder:Ljava/io/File;

.field pdfViewPager:Les/voghdev/pdfviewpager/library/PDFViewPager;

.field final sampleAssets:[Ljava/lang/String;

.field private showGuide:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "DDeKq"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "DDeKV"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->sampleAssets:[Ljava/lang/String;

    const-string v0, "DDeKv"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->fileName:Ljava/lang/String;

    const-string v0, "DDeKM"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->htmlFil:Ljava/lang/String;

    const-string v0, "DDeKk"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->htmlen:Ljava/lang/String;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;Lokhttp3/ResponseBody;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->qkb438(Lokhttp3/ResponseBody;)Z

    move-result p0

    return p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->lIgr34(Landroid/content/Context;)V

    return-void
.end method

.method private cI9ST1(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;->tvTip:Landroid/widget/TextView;

    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private checkPermission()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->pwUE07(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0, p0, p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->s7Ks40(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->fALWw4()V

    :goto_1
    return-void
.end method

.method private fALWw4()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->ggD6V3()V

    return-void
.end method

.method private ggD6V3()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object v0

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getToken()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->goPayQrCode(Ljava/lang/String;)Lretrofit2/Call;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;)V

    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    return-void
.end method

.method private ib7l13(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeKg"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1, p2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_1
    new-instance p2, Ljava/io/File;

    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p2}, Ljava/io/File;->mkdir()Z

    :cond_2
    return-object p1
.end method

.method private initIntent()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeKd"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->item:Ljava/lang/String;

    const-string v1, "DDeKa"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->showGuide:Ljava/lang/String;

    const-string v1, "DDeKS"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->payType:I

    return-void
.end method

.method private lIgr34(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/PDFViewPager;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getPdfPathOnSDCard()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Les/voghdev/pdfviewpager/library/PDFViewPager;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->pdfViewPager:Les/voghdev/pdfviewpager/library/PDFViewPager;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;->content:Landroid/widget/LinearLayout;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->pdfViewPager:Les/voghdev/pdfviewpager/library/PDFViewPager;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-void
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;->setAddGlobeRewardsItemListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1$zYxX34;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sJitk4;->next:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private nF0Fd0()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/ContextWrapper;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    sget-object v1, Landroid/os/Environment;->DIRECTORY_DOCUMENTS:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/content/ContextWrapper;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private qkb438(Lokhttp3/ResponseBody;)Z
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Ljava/io/File;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->nF0Fd0()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->mkdir()Z

    :cond_1
    new-instance v2, Ljava/io/File;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->fileName:Ljava/lang/String;

    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    const/16 v1, 0x1000

    const/4 v3, 0x0

    :try_start_1
    new-array v1, v1, [B

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v4

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    new-instance v6, Ljava/io/FileOutputStream;

    invoke-direct {v6, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const-wide/16 v2, 0x0

    :goto_1
    :try_start_3
    invoke-virtual {p1, v1}, Ljava/io/InputStream;->read([B)I

    move-result v7

    const/4 v8, -0x1

    if-ne v7, v8, :cond_3

    invoke-virtual {v6}, Ljava/io/OutputStream;->flush()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz p1, :cond_2

    :try_start_4
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    :cond_2
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    const/4 p1, 0x1

    return p1

    :cond_3
    :try_start_5
    invoke-virtual {v6, v1, v0, v7}, Ljava/io/OutputStream;->write([BII)V

    int-to-long v7, v7

    add-long/2addr v2, v7

    const-string v7, "tag"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "file download: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, " of "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :catchall_1
    move-exception v1

    move-object v6, v3

    :goto_2
    move-object v3, p1

    goto :goto_3

    :catch_0
    move-object v6, v3

    :catch_1
    move-object v3, p1

    goto :goto_4

    :catchall_2
    move-exception v1

    move-object v6, v3

    :goto_3
    if-eqz v3, :cond_4

    :try_start_6
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    :cond_4
    if-eqz v6, :cond_5

    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V

    :cond_5
    throw v1

    :catch_2
    move-object v6, v3

    :goto_4
    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    :cond_6
    if-eqz v6, :cond_7

    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    :catch_3
    :cond_7
    return v0
.end method

.method private uICCy5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->screenBrightness:F

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method


# virtual methods
.method public addGlobeRewardsItemSuccessful()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeKu"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeKc"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method protected copyAssetsOnSDCard()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    new-instance v3, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;

    invoke-direct {v3, p0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;Landroid/content/Context;)V

    invoke-direct {v0, v1, v2, v3}, Les/voghdev/pdfviewpager/library/asset/CopyAssetThreadImpl;-><init>(Landroid/content/Context;Landroid/os/Handler;Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->sampleAssets:[Ljava/lang/String;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    new-instance v5, Ljava/io/File;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->pdfFolder:Ljava/io/File;

    invoke-direct {v5, v6, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v4, v5}, Les/voghdev/pdfviewpager/library/asset/CopyAsset;->copy(Ljava/lang/String;Ljava/lang/String;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c006f

    return v0
.end method

.method protected getPdfPathOnSDCard()Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/io/File;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->nF0Fd0()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->fileName:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-AssetOnSDActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->finish()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-AssetOnSDActivity(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->item:Ljava/lang/String;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->payType:I

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;->addGlobeRewardsItem(Ljava/lang/String;I)V

    return-void
.end method

.method synthetic lambda$onEasyPermissionDenied$2$com-vj-gcashperaoutlet-ui-activity-AssetOnSDActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->finish()V

    :goto_1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mContext:Landroid/content/Context;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string p1, "DDeKO"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->language:Ljava/lang/String;

    sget-object p1, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->FILIPINO:LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/qHTYW2/p9ZKP3;->getLanguage()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->language:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "DDeKo"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->cI9ST1(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const-string p1, "DDeKi"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->cI9ST1(Ljava/lang/String;)V

    :goto_1
    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/x8HPY0;->h73Zy9(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->initSystemBrightness:I

    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->filePath:Ljava/lang/String;

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->addGlobeRewardsItemModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ywe7T1;

    new-instance p1, Ljava/io/File;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->filePath:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->fileName:Ljava/lang/String;

    invoke-direct {p1, v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->futureStudioIconFile:Ljava/io/File;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->checkPermission()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->lNRRb5()V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->pdfViewPager:Les/voghdev/pdfviewpager/library/PDFViewPager;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Les/voghdev/pdfviewpager/library/PDFViewPager;->getAdapter()Landroidx/viewpager/widget/PagerAdapter;

    move-result-object v0

    check-cast v0, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;

    invoke-virtual {v0}, Les/voghdev/pdfviewpager/library/adapter/BasePDFPagerAdapter;->close()V

    :cond_1
    return-void
.end method

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    const p2, 0x7f11018a

    invoke-virtual {p0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getString(I)Ljava/lang/String;

    move-result-object p2

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$$nWgOj8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;)V

    const/16 v1, 0x8

    invoke-direct {p1, p0, v1, p2, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public varargs onEasyPermissionGranted(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->fALWw4()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method protected onResume()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->uICCy5()V

    return-void
.end method

.method protected onStop()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStop()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->initSystemBrightness:I

    int-to-float v1, v1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->screenBrightness:F

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
