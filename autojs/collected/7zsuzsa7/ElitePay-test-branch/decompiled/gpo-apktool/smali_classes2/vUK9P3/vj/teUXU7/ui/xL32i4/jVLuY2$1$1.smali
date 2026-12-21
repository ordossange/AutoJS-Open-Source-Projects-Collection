.class LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tDV4l9/i8V8F0$rQBta5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onImage(LvUK9P3/tDV4l9/i8V8F0;[B)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/io/File;

    sget-object v1, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    invoke-static {v1}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v2, "DDele"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)LvUK9P3/tDV4l9/i8V8F0;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/tDV4l9/i8V8F0;->getFacing()I

    move-result p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne p1, v1, :cond_1

    array-length p1, p2

    invoke-static {p2, v2, p1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->access$100(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_1

    :cond_1
    array-length p1, p2

    invoke-static {p2, v2, p1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    move-result-object p1

    :goto_1
    new-instance p2, Ljava/io/FileOutputStream;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p2, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v3, 0x64

    invoke-virtual {p1, v1, v3, p2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {p2}, Ljava/io/FileOutputStream;->flush()V

    invoke-virtual {p2}, Ljava/io/FileOutputStream;->close()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)LvUK9P3/tDV4l9/i8V8F0;

    move-result-object p1

    invoke-virtual {p1, v2}, LvUK9P3/tDV4l9/i8V8F0;->setFlash(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    const p2, 0x7f0700e5

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->previewImage(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1$1;->this$1:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->TAG:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDelm"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/io/IOException;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :goto_2
    return-void
.end method
