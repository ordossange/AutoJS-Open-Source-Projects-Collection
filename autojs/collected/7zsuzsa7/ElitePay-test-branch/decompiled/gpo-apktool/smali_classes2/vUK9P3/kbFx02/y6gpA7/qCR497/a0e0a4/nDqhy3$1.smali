.class synthetic LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->values()[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    :try_start_0
    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->PullDownToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Refreshing:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshReleased:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToRefresh:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ReleaseToTwoLevel:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :try_start_6
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/nDqhy3$1;->$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState:[I

    sget-object v1, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->Loading:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-virtual {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    return-void
.end method
