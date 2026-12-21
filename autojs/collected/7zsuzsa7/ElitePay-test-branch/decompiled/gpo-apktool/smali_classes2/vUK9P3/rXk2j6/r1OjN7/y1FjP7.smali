.class public LvUK9P3/rXk2j6/r1OjN7/y1FjP7;
.super Ljava/lang/Object;
.source "NotchScreenManager.java"


# static fields
.field private static final instance:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;


# instance fields
.field private final notchScreen:LvUK9P3/rXk2j6/r1OjN7/scmFl8;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 17
    :goto_0
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;-><init>()V

    sput-object v0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->instance:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 20
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    invoke-direct {p0}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->flSWr9()LvUK9P3/rXk2j6/r1OjN7/scmFl8;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->notchScreen:LvUK9P3/rXk2j6/r1OjN7/scmFl8;

    return-void
.end method

.method private flSWr9()LvUK9P3/rXk2j6/r1OjN7/scmFl8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 53
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_1

    .line 54
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2;-><init>()V

    goto :goto_1

    .line 56
    :cond_1
    invoke-static {}, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72;->hSvaz0()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 57
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/zrsGK8;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/zrsGK8;-><init>()V

    goto :goto_1

    .line 58
    :cond_2
    invoke-static {}, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72;->cWqUj0()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 59
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/qCLqT8;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/qCLqT8;-><init>()V

    goto :goto_1

    .line 60
    :cond_3
    invoke-static {}, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72;->qgDCw4()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 61
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/zrsGK8;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/zrsGK8;-><init>()V

    goto :goto_1

    .line 62
    :cond_4
    invoke-static {}, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72;->sSC8v1()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 63
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/sGzDP9;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/sGzDP9;-><init>()V

    goto :goto_1

    :cond_5
    const/4 v0, 0x0

    :goto_1
    return-object v0
.end method

.method public static getInstance()LvUK9P3/rXk2j6/r1OjN7/y1FjP7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 25
    :goto_0
    sget-object v0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->instance:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    return-object v0
.end method


# virtual methods
.method public getNotchInfo(Landroid/app/Activity;LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 34
    :goto_0
    new-instance v0, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;

    invoke-direct {v0}, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;-><init>()V

    .line 35
    iget-object v1, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->notchScreen:LvUK9P3/rXk2j6/r1OjN7/scmFl8;

    if-eqz v1, :cond_1

    invoke-interface {v1, p1}, LvUK9P3/rXk2j6/r1OjN7/scmFl8;->hasNotch(Landroid/app/Activity;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 36
    iget-object v1, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->notchScreen:LvUK9P3/rXk2j6/r1OjN7/scmFl8;

    new-instance v2, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;

    invoke-direct {v2, p0, v0, p2}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;-><init>(LvUK9P3/rXk2j6/r1OjN7/y1FjP7;LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;)V

    invoke-interface {v1, p1, v2}, LvUK9P3/rXk2j6/r1OjN7/scmFl8;->getNotchRect(Landroid/app/Activity;LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;)V

    goto :goto_1

    .line 47
    :cond_1
    invoke-interface {p2, v0}, LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;->onResult(LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;)V

    :goto_1
    return-void
.end method

.method public setDisplayInNotch(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 29
    :goto_0
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->notchScreen:LvUK9P3/rXk2j6/r1OjN7/scmFl8;

    if-eqz v0, :cond_1

    .line 30
    invoke-interface {v0, p1}, LvUK9P3/rXk2j6/r1OjN7/scmFl8;->setDisplayInNotch(Landroid/app/Activity;)V

    :cond_1
    return-void
.end method
