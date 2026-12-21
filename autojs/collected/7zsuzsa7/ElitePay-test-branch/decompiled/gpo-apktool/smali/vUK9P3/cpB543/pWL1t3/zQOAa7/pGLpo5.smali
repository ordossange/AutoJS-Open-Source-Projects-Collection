.class public LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;
.super Ljava/lang/Object;


# static fields
.field private static DIFF:J = 0xbb8L

.field private static final MIN_CLICK_DELAY_TIME:I = 0xbb8

.field private static lastButtonId:Ljava/lang/String;

.field private static lastClickTime:J

.field private static lastClickTimeT:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "nyL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastButtonId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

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

.method public static h4JBJ1()Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x1

    sget-wide v1, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->DIFF:J

    invoke-static {v0, v1, v2}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1(IJ)Z

    move-result v0

    return v0
.end method

.method public static h4JBJ1(I)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    sget-wide v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->DIFF:J

    invoke-static {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1(Ljava/lang/String;J)Z

    move-result p0

    return p0
.end method

.method public static h4JBJ1(IJ)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1(Ljava/lang/String;J)Z

    move-result p0

    return p0
.end method

.method public static h4JBJ1(Landroid/view/View;J)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1(Ljava/lang/String;J)Z

    move-result p0

    return p0
.end method

.method public static h4JBJ1(Ljava/lang/String;)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-wide v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->DIFF:J

    invoke-static {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1(Ljava/lang/String;J)Z

    move-result p0

    return p0
.end method

.method public static h4JBJ1(Ljava/lang/String;J)Z
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sget-wide v2, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastClickTime:J

    sub-long v2, v0, v2

    sget-object v4, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastButtonId:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    sget-wide v4, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastClickTime:J

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-lez v4, :cond_1

    cmp-long p1, v2, p1

    if-gez p1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    sput-wide v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastClickTime:J

    sput-object p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastButtonId:Ljava/lang/String;

    const/4 p0, 0x0

    return p0
.end method

.method public static kaAiQ7()Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sget-wide v2, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastClickTimeT:J

    sub-long v2, v0, v2

    const-wide/16 v4, 0xbb8

    cmp-long v2, v2, v4

    if-ltz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    sput-wide v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->lastClickTimeT:J

    return v2
.end method
