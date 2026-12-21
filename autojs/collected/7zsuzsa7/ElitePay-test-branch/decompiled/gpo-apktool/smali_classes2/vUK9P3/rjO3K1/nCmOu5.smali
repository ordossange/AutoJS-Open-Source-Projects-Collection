.class public abstract LvUK9P3/rjO3K1/nCmOu5;
.super Ljava/lang/Object;


# instance fields
.field private final source:LvUK9P3/rjO3K1/lOBlb2;


# direct methods
.method protected constructor <init>(LvUK9P3/rjO3K1/lOBlb2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/nCmOu5;->source:LvUK9P3/rjO3K1/lOBlb2;

    return-void
.end method


# virtual methods
.method public abstract createBinarizer(LvUK9P3/rjO3K1/lOBlb2;)LvUK9P3/rjO3K1/nCmOu5;
.end method

.method public abstract getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation
.end method

.method public abstract getBlackRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation
.end method

.method public final getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nCmOu5;->source:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getHeight()I

    move-result v0

    return v0
.end method

.method public final getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nCmOu5;->source:LvUK9P3/rjO3K1/lOBlb2;

    return-object v0
.end method

.method public final getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nCmOu5;->source:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getWidth()I

    move-result v0

    return v0
.end method
