.class public Lucu082/gofkg3/zQOAa7/e9jHJ2/qyQOo8;
.super Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;


# instance fields
.field private final translators:[Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;


# direct methods
.method public varargs constructor <init>([Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;-><init>()V

    invoke-static {p1}, Lucu082/gofkg3/zQOAa7/e9jHJ2/y0mm24;->clone([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;

    iput-object p1, p0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qyQOo8;->translators:[Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;

    return-void
.end method


# virtual methods
.method public translate(Ljava/lang/CharSequence;ILjava/io/Writer;)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lucu082/gofkg3/zQOAa7/e9jHJ2/qyQOo8;->translators:[Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    invoke-virtual {v4, p1, p2, p3}, Lucu082/gofkg3/zQOAa7/e9jHJ2/yfcSx1;->translate(Ljava/lang/CharSequence;ILjava/io/Writer;)I

    move-result v4

    if-eqz v4, :cond_1

    return v4

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    return v2
.end method
