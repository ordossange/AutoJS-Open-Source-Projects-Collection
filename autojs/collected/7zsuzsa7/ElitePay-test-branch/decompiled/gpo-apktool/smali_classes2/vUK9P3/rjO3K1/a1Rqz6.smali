.class public final LvUK9P3/rjO3K1/a1Rqz6;
.super LvUK9P3/rjO3K1/iVsLL2;


# static fields
.field private static final INSTANCE:LvUK9P3/rjO3K1/a1Rqz6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/a1Rqz6;

    invoke-direct {v0}, LvUK9P3/rjO3K1/a1Rqz6;-><init>()V

    sput-object v0, LvUK9P3/rjO3K1/a1Rqz6;->INSTANCE:LvUK9P3/rjO3K1/a1Rqz6;

    sget-object v1, LvUK9P3/rjO3K1/a1Rqz6;->NO_TRACE:[Ljava/lang/StackTraceElement;

    invoke-virtual {v0, v1}, LvUK9P3/rjO3K1/a1Rqz6;->setStackTrace([Ljava/lang/StackTraceElement;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/rjO3K1/iVsLL2;-><init>()V

    return-void
.end method

.method public static getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/a1Rqz6;->INSTANCE:LvUK9P3/rjO3K1/a1Rqz6;

    return-object v0
.end method
