.class final Lretrofit2/converter/scalars/ScalarResponseBodyConverters;
.super Ljava/lang/Object;
.source "ScalarResponseBodyConverters.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$ShortResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$LongResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$IntegerResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$FloatResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$DoubleResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$CharacterResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$ByteResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$BooleanResponseBodyConverter;,
        Lretrofit2/converter/scalars/ScalarResponseBodyConverters$StringResponseBodyConverter;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 23
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
