.class LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;
.super Ljava/lang/Object;
.source "AndroidPNotchScreen.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2;->getNotchRect(Landroid/app/Activity;LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2;

.field final synthetic val$callback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;

.field final synthetic val$contentView:Landroid/view/View;


# direct methods
.method constructor <init>(LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2;Landroid/view/View;LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 43
    :goto_0
    iput-object p1, p0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;->this$0:LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2;

    iput-object p2, p0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;->val$contentView:Landroid/view/View;

    iput-object p3, p0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;->val$callback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 46
    :goto_0
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;->val$contentView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 48
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 50
    invoke-virtual {v0}, Landroid/view/DisplayCutout;->getBoundingRects()Ljava/util/List;

    move-result-object v0

    .line 51
    iget-object v1, p0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;->val$callback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;

    invoke-interface {v1, v0}, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;->onResult(Ljava/util/List;)V

    return-void

    .line 55
    :cond_1
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/ftCxH0/fHALm2$1;->val$callback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;->onResult(Ljava/util/List;)V

    return-void
.end method
