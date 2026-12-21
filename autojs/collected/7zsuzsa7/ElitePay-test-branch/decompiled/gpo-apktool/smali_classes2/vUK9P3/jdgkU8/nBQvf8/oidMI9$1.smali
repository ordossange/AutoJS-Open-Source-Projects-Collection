.class LvUK9P3/jdgkU8/nBQvf8/oidMI9$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/jdgkU8/nBQvf8/rUKLO1$akagr2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/jdgkU8/nBQvf8/oidMI9;-><init>(Landroid/content/Context;ILvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/jdgkU8/nBQvf8/oidMI9;


# direct methods
.method constructor <init>(LvUK9P3/jdgkU8/nBQvf8/oidMI9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDateSet()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    invoke-virtual {v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->tryNotifyDateSet()V

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    invoke-virtual {v0}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->dismiss()V

    return-void
.end method
