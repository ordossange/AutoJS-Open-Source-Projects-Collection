.class Lucu082/yVE3a9/jcUT21$jAbjb7;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lucu082/yVE3a9/jcUT21;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "jAbjb7"
.end annotation


# static fields
.field private static final INSTANCE:Lucu082/yVE3a9/jcUT21;


# direct methods
.method static bridge synthetic -$$iiRPU3$zUJav9()Lucu082/yVE3a9/jcUT21;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/yVE3a9/jcUT21$jAbjb7;->INSTANCE:Lucu082/yVE3a9/jcUT21;

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Lucu082/yVE3a9/jcUT21;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lucu082/yVE3a9/jcUT21;-><init>(Lucu082/yVE3a9/dtIsY0;)V

    sput-object v0, Lucu082/yVE3a9/jcUT21$jAbjb7;->INSTANCE:Lucu082/yVE3a9/jcUT21;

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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
