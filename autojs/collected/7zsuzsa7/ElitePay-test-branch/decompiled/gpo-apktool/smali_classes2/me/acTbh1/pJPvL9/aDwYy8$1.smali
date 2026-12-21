.class synthetic Lme/acTbh1/pJPvL9/aDwYy8$1;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lme/acTbh1/pJPvL9/aDwYy8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$me$jessyan$autosize$unit$Subunits:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->values()[Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Lme/acTbh1/pJPvL9/aDwYy8$1;->$SwitchMap$me$jessyan$autosize$unit$Subunits:[I

    :try_start_0
    sget-object v1, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->PT:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, Lme/acTbh1/pJPvL9/aDwYy8$1;->$SwitchMap$me$jessyan$autosize$unit$Subunits:[I

    sget-object v1, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->MM:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, Lme/acTbh1/pJPvL9/aDwYy8$1;->$SwitchMap$me$jessyan$autosize$unit$Subunits:[I

    sget-object v1, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->NONE:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v0, Lme/acTbh1/pJPvL9/aDwYy8$1;->$SwitchMap$me$jessyan$autosize$unit$Subunits:[I

    sget-object v1, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->IN:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    invoke-virtual {v1}, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    return-void
.end method
