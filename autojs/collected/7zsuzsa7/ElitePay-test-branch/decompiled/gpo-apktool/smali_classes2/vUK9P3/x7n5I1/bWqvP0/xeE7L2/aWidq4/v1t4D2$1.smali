.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/reflect/ParameterizedType;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;->responseBodyConverter(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;

.field final synthetic val$type:Ljava/lang/reflect/Type;


# direct methods
.method constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;Ljava/lang/reflect/Type;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2$1;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2;

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2$1;->val$type:Ljava/lang/reflect/Type;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getActualTypeArguments()[Ljava/lang/reflect/Type;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/reflect/Type;

    const/4 v1, 0x0

    iget-object v2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/v1t4D2$1;->val$type:Ljava/lang/reflect/Type;

    aput-object v2, v0, v1

    return-object v0
.end method

.method public getOwnerType()Ljava/lang/reflect/Type;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getRawType()Ljava/lang/reflect/Type;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;

    return-object v0
.end method
