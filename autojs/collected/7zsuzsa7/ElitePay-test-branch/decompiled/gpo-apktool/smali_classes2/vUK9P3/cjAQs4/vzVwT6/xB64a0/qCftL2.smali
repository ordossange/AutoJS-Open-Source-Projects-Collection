.class final LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/hardware/Camera$PreviewCallback;


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

.field private previewHandler:Landroid/os/Handler;

.field private previewMessage:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDTZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method constructor <init>(LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    return-void
.end method


# virtual methods
.method public onPreviewFrame([BLandroid/hardware/Camera;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->configManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;

    invoke-virtual {p2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/b48gz4;->eYxzo5()Landroid/graphics/Point;

    move-result-object p2

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->previewHandler:Landroid/os/Handler;

    if-eqz p2, :cond_1

    if-eqz v0, :cond_1

    iget v1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->previewMessage:I

    iget v2, p2, Landroid/graphics/Point;->x:I

    iget p2, p2, Landroid/graphics/Point;->y:I

    invoke-virtual {v0, v1, v2, p2, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->previewHandler:Landroid/os/Handler;

    goto :goto_1

    :cond_1
    sget-object p1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->TAG:Ljava/lang/String;

    const-string p2, "DDTz"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    return-void
.end method

.method setHandler(Landroid/os/Handler;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->previewHandler:Landroid/os/Handler;

    iput p2, p0, LvUK9P3/cjAQs4/vzVwT6/xB64a0/qCftL2;->previewMessage:I

    return-void
.end method
