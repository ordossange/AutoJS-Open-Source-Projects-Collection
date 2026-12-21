.class public Lucu082/bbvhp7/ptVfJ6/lsIhb2;
.super Ljava/lang/Object;


# static fields
.field private static onCreateHookCalled:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    sput-boolean v0, Lucu082/bbvhp7/ptVfJ6/lsIhb2;->onCreateHookCalled:Z

    return-void
.end method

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

.method public static opRe27(Landroid/content/ContentProvider;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, Lucu082/bbvhp7/ptVfJ6/lsIhb2;->onCreateHookCalled:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x1

    sput-boolean v0, Lucu082/bbvhp7/ptVfJ6/lsIhb2;->onCreateHookCalled:Z

    invoke-virtual {p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Lucu082/bbvhp7/ptVfJ6/u0FRK9;->oRmIx5(Landroid/content/Context;)V

    return-void
.end method
