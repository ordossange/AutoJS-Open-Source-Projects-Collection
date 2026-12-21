.class LvUK9P3/jdgkU8/nBQvf8/rUKLO1$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/jdgkU8/nBQvf8/rUKLO1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;


# direct methods
.method constructor <init>(LvUK9P3/jdgkU8/nBQvf8/rUKLO1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_onDateSet:LvUK9P3/jdgkU8/nBQvf8/rUKLO1$akagr2;

    invoke-interface {p1}, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$akagr2;->onDateSet()V

    return-void
.end method
