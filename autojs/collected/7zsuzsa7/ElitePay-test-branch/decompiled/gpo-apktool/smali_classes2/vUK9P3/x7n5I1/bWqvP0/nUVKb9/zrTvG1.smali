.class public LvUK9P3/x7n5I1/bWqvP0/nUVKb9/zrTvG1;
.super Ljava/lang/Object;


# static fields
.field private static final BAD_GATEWAY:I = 0x1f6

.field private static final FORBIDDEN:I = 0x193

.field private static final GATEWAY_TIMEOUT:I = 0x1f8

.field private static final INTERNAL_SERVER_ERROR:I = 0x1f4

.field private static final NOT_FOUND:I = 0x194

.field private static final REQUEST_TIMEOUT:I = 0x198

.field private static final SERVICE_UNAVAILABLE:I = 0x1f7

.field private static final UNAUTHORIZED:I = 0x191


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

.method public static handleException(Ljava/lang/Throwable;)LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p0, Lretrofit2/HttpException;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Lretrofit2/HttpException;

    new-instance v1, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;

    const/16 v2, 0x3eb

    invoke-direct {v1, p0, v2}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;-><init>(Ljava/lang/Throwable;I)V

    invoke-virtual {v0}, Lretrofit2/HttpException;->code()I

    const-string p0, "DDrn"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->setDisplayMessage(Ljava/lang/String;)V

    return-object v1

    :cond_1
    instance-of v0, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;

    if-eqz v0, :cond_2

    check-cast p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;

    invoke-virtual {p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;->getCode()I

    move-result v1

    invoke-direct {v0, p0, v1}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;-><init>(Ljava/lang/Throwable;I)V

    invoke-virtual {p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;->getMsg()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->setDisplayMessage(Ljava/lang/String;)V

    return-object v0

    :cond_2
    instance-of v0, p0, Lcom/google/gson/JsonParseException;

    if-nez v0, :cond_5

    instance-of v0, p0, Lorg/json/JSONException;

    if-nez v0, :cond_5

    instance-of v0, p0, Ljava/text/ParseException;

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    instance-of v0, p0, Ljava/net/ConnectException;

    if-eqz v0, :cond_4

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;

    const/16 v1, 0x3ea

    invoke-direct {v0, p0, v1}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;-><init>(Ljava/lang/Throwable;I)V

    const-string p0, "DDrD"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->setDisplayMessage(Ljava/lang/String;)V

    return-object v0

    :cond_4
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;

    const/16 v1, 0x3e8

    invoke-direct {v0, p0, v1}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;-><init>(Ljava/lang/Throwable;I)V

    const-string p0, "DDr7"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->setDisplayMessage(Ljava/lang/String;)V

    return-object v0

    :cond_5
    :goto_1
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;

    const/16 v1, 0x3e9

    invoke-direct {v0, p0, v1}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;-><init>(Ljava/lang/Throwable;I)V

    const-string p0, "DDr8"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->setDisplayMessage(Ljava/lang/String;)V

    return-object v0
.end method
