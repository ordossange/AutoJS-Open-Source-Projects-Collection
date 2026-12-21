.class public final LvUK9P3/rjO3K1/kyUdo5;
.super LvUK9P3/rjO3K1/iVsLL2;


# static fields
.field private static final INSTANCE:LvUK9P3/rjO3K1/kyUdo5;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/kyUdo5;

    invoke-direct {v0}, LvUK9P3/rjO3K1/kyUdo5;-><init>()V

    sput-object v0, LvUK9P3/rjO3K1/kyUdo5;->INSTANCE:LvUK9P3/rjO3K1/kyUdo5;

    sget-object v1, LvUK9P3/rjO3K1/kyUdo5;->NO_TRACE:[Ljava/lang/StackTraceElement;

    invoke-virtual {v0, v1}, LvUK9P3/rjO3K1/kyUdo5;->setStackTrace([Ljava/lang/StackTraceElement;)V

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

.method private constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/iVsLL2;-><init>(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, LvUK9P3/rjO3K1/kyUdo5;->isStackTrace:Z

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/rjO3K1/kyUdo5;

    invoke-direct {v0}, LvUK9P3/rjO3K1/kyUdo5;-><init>()V

    goto :goto_1

    :cond_1
    sget-object v0, LvUK9P3/rjO3K1/kyUdo5;->INSTANCE:LvUK9P3/rjO3K1/kyUdo5;

    :goto_1
    return-object v0
.end method

.method public static getFormatInstance(Ljava/lang/Throwable;)LvUK9P3/rjO3K1/kyUdo5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, LvUK9P3/rjO3K1/kyUdo5;->isStackTrace:Z

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/rjO3K1/kyUdo5;

    invoke-direct {v0, p0}, LvUK9P3/rjO3K1/kyUdo5;-><init>(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_1
    sget-object v0, LvUK9P3/rjO3K1/kyUdo5;->INSTANCE:LvUK9P3/rjO3K1/kyUdo5;

    :goto_1
    return-object v0
.end method
