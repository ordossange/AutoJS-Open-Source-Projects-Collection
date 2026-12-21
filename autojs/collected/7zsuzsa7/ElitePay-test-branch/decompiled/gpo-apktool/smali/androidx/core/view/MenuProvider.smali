.class public interface abstract Landroidx/core/view/MenuProvider;
.super Ljava/lang/Object;
.source "MenuProvider.java"


# virtual methods
.method public abstract onCreateMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
.end method

.method public onMenuClosed(Landroid/view/Menu;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public abstract onMenuItemSelected(Landroid/view/MenuItem;)Z
.end method

.method public onPrepareMenu(Landroid/view/Menu;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
