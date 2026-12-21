.class public LvUK9P3/igXxg0/pqvuU0/sm/saDho4;
.super Ljava/lang/Object;


# instance fields
.field public isPadding:Z

.field public mode:I

.field public sk:[J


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

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iput-boolean v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    const/16 v0, 0x20

    new-array v0, v0, [J

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    return-void
.end method
