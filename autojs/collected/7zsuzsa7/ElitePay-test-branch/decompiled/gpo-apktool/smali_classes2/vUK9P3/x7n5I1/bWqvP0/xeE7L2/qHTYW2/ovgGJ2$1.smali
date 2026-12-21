.class synthetic LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->values()[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    :try_start_0
    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_TIMEOUT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->BAD_NETWORK:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->TOO_MANY_ATTEMPT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->FORBIDDEN_ACCESS:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->PARSE_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :try_start_6
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$1;->$SwitchMap$com$zhpan$idea$net$common$DefaultObserver$ExceptionReason:[I

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->UNKNOWN_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    return-void
.end method
