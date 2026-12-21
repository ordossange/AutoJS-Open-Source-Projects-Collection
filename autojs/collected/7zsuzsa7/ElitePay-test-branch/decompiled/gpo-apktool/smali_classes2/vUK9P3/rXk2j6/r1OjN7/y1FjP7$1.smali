.class LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;
.super Ljava/lang/Object;
.source "NotchScreenManager.java"

# interfaces
.implements LvUK9P3/rXk2j6/r1OjN7/scmFl8$vzJrc4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->getNotchInfo(Landroid/app/Activity;LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

.field final synthetic val$notchScreenCallback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;

.field final synthetic val$notchScreenInfo:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;


# direct methods
.method constructor <init>(LvUK9P3/rXk2j6/r1OjN7/y1FjP7;LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 36
    :goto_0
    iput-object p1, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->this$0:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    iput-object p2, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->val$notchScreenInfo:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;

    iput-object p3, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->val$notchScreenCallback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onResult(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/graphics/Rect;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    .line 39
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_1

    .line 40
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->val$notchScreenInfo:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;

    const/4 v1, 0x1

    iput-boolean v1, v0, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;->hasNotch:Z

    .line 41
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->val$notchScreenInfo:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;

    iput-object p1, v0, LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;->notchRects:Ljava/util/List;

    .line 43
    :cond_1
    iget-object p1, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->val$notchScreenCallback:LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;

    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/y1FjP7$1;->val$notchScreenInfo:LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;

    invoke-interface {p1, v0}, LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;->onResult(LvUK9P3/rXk2j6/r1OjN7/scmFl8$vHHVj5;)V

    return-void
.end method
