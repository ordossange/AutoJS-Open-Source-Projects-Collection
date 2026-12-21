.class public final LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;
.super Lretrofit2/Converter$Factory;


# instance fields
.field private final gson:Lcom/google/gson/Gson;


# direct methods
.method private constructor <init>(Lcom/google/gson/Gson;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Lretrofit2/Converter$Factory;-><init>()V

    if-eqz p1, :cond_1

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;->gson:Lcom/google/gson/Gson;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "ni7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static create()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Lcom/google/gson/Gson;

    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;->create(Lcom/google/gson/Gson;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;

    move-result-object v0

    return-object v0
.end method

.method public static create(Lcom/google/gson/Gson;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;-><init>(Lcom/google/gson/Gson;)V

    return-object v0
.end method


# virtual methods
.method public requestBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Lretrofit2/Retrofit;",
            ")",
            "Lretrofit2/Converter<",
            "*",
            "Lokhttp3/RequestBody;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;->gson:Lcom/google/gson/Gson;

    invoke-static {p1}, Lcom/google/gson/reflect/TypeToken;->get(Ljava/lang/reflect/Type;)Lcom/google/gson/reflect/TypeToken;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/google/gson/Gson;->getAdapter(Lcom/google/gson/reflect/TypeToken;)Lcom/google/gson/TypeAdapter;

    move-result-object p1

    new-instance p2, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/yZR7r4;

    iget-object p3, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;->gson:Lcom/google/gson/Gson;

    invoke-direct {p2, p3, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/yZR7r4;-><init>(Lcom/google/gson/Gson;Lcom/google/gson/TypeAdapter;)V

    return-object p2
.end method

.method public responseBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Lretrofit2/Retrofit;",
            ")",
            "Lretrofit2/Converter<",
            "Lokhttp3/ResponseBody;",
            "*>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p2, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2$1;

    invoke-direct {p2, p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2$1;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;Ljava/lang/reflect/Type;)V

    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;->gson:Lcom/google/gson/Gson;

    invoke-static {p2}, Lcom/google/gson/reflect/TypeToken;->get(Ljava/lang/reflect/Type;)Lcom/google/gson/reflect/TypeToken;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/google/gson/Gson;->getAdapter(Lcom/google/gson/reflect/TypeToken;)Lcom/google/gson/TypeAdapter;

    move-result-object p1

    new-instance p2, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/oDx1U7;

    invoke-direct {p2, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/oDx1U7;-><init>(Lcom/google/gson/TypeAdapter;)V

    return-object p2
.end method
