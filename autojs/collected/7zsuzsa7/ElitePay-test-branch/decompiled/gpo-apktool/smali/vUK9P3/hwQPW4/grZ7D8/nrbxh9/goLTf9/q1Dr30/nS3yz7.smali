.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final DEFAULT_VIEW_TYPE:I = -0xff


# instance fields
.field private autoMode:Z

.field private layouts:Landroid/util/SparseIntArray;

.field private selfMode:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/util/SparseIntArray;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->layouts:Landroid/util/SparseIntArray;

    return-void
.end method

.method private qvXrf6(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p1, :cond_1

    return-void

    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "n4n"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private rmXv47(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->layouts:Landroid/util/SparseIntArray;

    if-nez v0, :cond_1

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->layouts:Landroid/util/SparseIntArray;

    :cond_1
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->layouts:Landroid/util/SparseIntArray;

    invoke-virtual {v0, p1, p2}, Landroid/util/SparseIntArray;->put(II)V

    return-void
.end method


# virtual methods
.method public final getDefItemViewType(Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;I)I"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p0, p1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->getItemType(Ljava/lang/Object;)I

    move-result p1

    goto :goto_1

    :cond_1
    const/16 p1, -0xff

    :goto_1
    return p1
.end method

.method protected abstract getItemType(Ljava/lang/Object;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation
.end method

.method public final getLayoutId(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->layouts:Landroid/util/SparseIntArray;

    const/16 v1, -0x194

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseIntArray;->get(II)I

    move-result p1

    return p1
.end method

.method public registerItemType(II)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->selfMode:Z

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->autoMode:Z

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->qvXrf6(Z)V

    invoke-direct {p0, p1, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->rmXv47(II)V

    return-object p0
.end method

.method public varargs registerItemTypeAutoIncrease([I)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->autoMode:Z

    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->selfMode:Z

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->qvXrf6(Z)V

    const/4 v0, 0x0

    :goto_1
    array-length v1, p1

    if-ge v0, v1, :cond_1

    aget v1, p1, v0

    invoke-direct {p0, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/q1Dr30/nS3yz7;->rmXv47(II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-object p0
.end method
