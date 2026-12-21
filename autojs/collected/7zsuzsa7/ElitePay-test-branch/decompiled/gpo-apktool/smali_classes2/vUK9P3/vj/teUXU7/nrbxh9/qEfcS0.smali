.class public LvUK9P3/vj/teUXU7/nrbxh9/qEfcS0;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    return-void
.end method

.method public static mzfNk8(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object p0

    array-length v1, p0

    invoke-static {p0, v0, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method protected bridge synthetic convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/qEfcS0;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;->getImageIcons()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;->getImageIcons()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/nrbxh9/qEfcS0;->mzfNk8(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    const v1, 0x7f09023b

    invoke-virtual {p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    :cond_1
    const v0, 0x7f0905f6

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/qFQD36;->getDisplayName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    return-void
.end method
