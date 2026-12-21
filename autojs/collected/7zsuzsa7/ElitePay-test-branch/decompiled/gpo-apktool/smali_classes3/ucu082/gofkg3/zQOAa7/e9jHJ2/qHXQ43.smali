.class public Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;
.super Ljava/lang/Object;


# static fields
.field private static final APOS_ESCAPE:[[Ljava/lang/String;

.field private static final APOS_UNESCAPE:[[Ljava/lang/String;

.field private static final BASIC_ESCAPE:[[Ljava/lang/String;

.field private static final BASIC_UNESCAPE:[[Ljava/lang/String;

.field private static final JAVA_CTRL_CHARS_ESCAPE:[[Ljava/lang/String;

.field private static final JAVA_CTRL_CHARS_UNESCAPE:[[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    new-array v1, v0, [[Ljava/lang/String;

    const/4 v2, 0x2

    new-array v3, v2, [Ljava/lang/String;

    const-string v4, "\""

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const-string v4, "&quot;"

    const/4 v6, 0x1

    aput-object v4, v3, v6

    aput-object v3, v1, v5

    new-array v3, v2, [Ljava/lang/String;

    const-string v4, "&"

    aput-object v4, v3, v5

    const-string v4, "&amp;"

    aput-object v4, v3, v6

    aput-object v3, v1, v6

    new-array v3, v2, [Ljava/lang/String;

    const-string v4, "<"

    aput-object v4, v3, v5

    const-string v4, "&lt;"

    aput-object v4, v3, v6

    aput-object v3, v1, v2

    new-array v3, v2, [Ljava/lang/String;

    const-string v4, ">"

    aput-object v4, v3, v5

    const-string v4, "&gt;"

    aput-object v4, v3, v6

    const/4 v4, 0x3

    aput-object v3, v1, v4

    sput-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->BASIC_ESCAPE:[[Ljava/lang/String;

    sget-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->BASIC_ESCAPE:[[Ljava/lang/String;

    invoke-static {v1}, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->invert([[Ljava/lang/String;)[[Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->BASIC_UNESCAPE:[[Ljava/lang/String;

    new-array v1, v6, [[Ljava/lang/String;

    new-array v3, v2, [Ljava/lang/String;

    const-string v7, "\'"

    aput-object v7, v3, v5

    const-string v7, "&apos;"

    aput-object v7, v3, v6

    aput-object v3, v1, v5

    sput-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->APOS_ESCAPE:[[Ljava/lang/String;

    sget-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->APOS_ESCAPE:[[Ljava/lang/String;

    invoke-static {v1}, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->invert([[Ljava/lang/String;)[[Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->APOS_UNESCAPE:[[Ljava/lang/String;

    const/4 v1, 0x5

    new-array v1, v1, [[Ljava/lang/String;

    new-array v3, v2, [Ljava/lang/String;

    const-string v7, "\u0008"

    aput-object v7, v3, v5

    const-string v7, "\\b"

    aput-object v7, v3, v6

    aput-object v3, v1, v5

    new-array v3, v2, [Ljava/lang/String;

    const-string v7, "\n"

    aput-object v7, v3, v5

    const-string v7, "\\n"

    aput-object v7, v3, v6

    aput-object v3, v1, v6

    new-array v3, v2, [Ljava/lang/String;

    const-string v7, "\t"

    aput-object v7, v3, v5

    const-string v7, "\\t"

    aput-object v7, v3, v6

    aput-object v3, v1, v2

    new-array v3, v2, [Ljava/lang/String;

    const-string v7, "\u000c"

    aput-object v7, v3, v5

    const-string v7, "\\f"

    aput-object v7, v3, v6

    aput-object v3, v1, v4

    new-array v2, v2, [Ljava/lang/String;

    const-string v3, "\r"

    aput-object v3, v2, v5

    const-string v3, "\\r"

    aput-object v3, v2, v6

    aput-object v2, v1, v0

    sput-object v1, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->JAVA_CTRL_CHARS_ESCAPE:[[Ljava/lang/String;

    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->JAVA_CTRL_CHARS_ESCAPE:[[Ljava/lang/String;

    invoke-static {v0}, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->invert([[Ljava/lang/String;)[[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->JAVA_CTRL_CHARS_UNESCAPE:[[Ljava/lang/String;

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

.method public static APOS_ESCAPE()[[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->APOS_ESCAPE:[[Ljava/lang/String;

    invoke-virtual {v0}, [[Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    return-object v0
.end method

.method public static APOS_UNESCAPE()[[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->APOS_UNESCAPE:[[Ljava/lang/String;

    invoke-virtual {v0}, [[Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    return-object v0
.end method

.method public static BASIC_ESCAPE()[[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->BASIC_ESCAPE:[[Ljava/lang/String;

    invoke-virtual {v0}, [[Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    return-object v0
.end method

.method public static BASIC_UNESCAPE()[[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->BASIC_UNESCAPE:[[Ljava/lang/String;

    invoke-virtual {v0}, [[Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    return-object v0
.end method

.method public static JAVA_CTRL_CHARS_ESCAPE()[[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->JAVA_CTRL_CHARS_ESCAPE:[[Ljava/lang/String;

    invoke-virtual {v0}, [[Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    return-object v0
.end method

.method public static JAVA_CTRL_CHARS_UNESCAPE()[[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qHXQ43;->JAVA_CTRL_CHARS_UNESCAPE:[[Ljava/lang/String;

    invoke-virtual {v0}, [[Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    return-object v0
.end method

.method public static invert([[Ljava/lang/String;)[[Ljava/lang/String;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    const/4 v1, 0x2

    new-array v2, v1, [I

    const/4 v3, 0x1

    aput v1, v2, v3

    const/4 v1, 0x0

    aput v0, v2, v1

    const-class v0, Ljava/lang/String;

    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[Ljava/lang/String;

    move v2, v1

    :goto_1
    array-length v4, p0

    if-ge v2, v4, :cond_1

    aget-object v4, v0, v2

    aget-object v5, p0, v2

    aget-object v5, v5, v3

    aput-object v5, v4, v1

    aget-object v4, v0, v2

    aget-object v5, p0, v2

    aget-object v5, v5, v1

    aput-object v5, v4, v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    return-object v0
.end method
