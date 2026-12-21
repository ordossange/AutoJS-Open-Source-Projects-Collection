.class LvUK9P3/jdgkU8/nBQvf8/xseR50$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/jdgkU8/nBQvf8/xseR50;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;


# direct methods
.method constructor <init>(LvUK9P3/jdgkU8/nBQvf8/xseR50;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {p1, p3}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->getYearForPosition(I)I

    move-result p1

    iget-object p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p2, p2, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_adapter:LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;

    invoke-virtual {p2, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$q0f2m1;->setSelection(I)Z

    iget-object p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p2, p2, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_onYearSelectedListener:LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;

    if-eqz p2, :cond_1

    iget-object p2, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    iget-object p2, p2, LvUK9P3/jdgkU8/nBQvf8/xseR50;->_onYearSelectedListener:LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;

    iget-object p3, p0, LvUK9P3/jdgkU8/nBQvf8/xseR50$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    invoke-interface {p2, p3, p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50$h1tAl3;->onYearChanged(LvUK9P3/jdgkU8/nBQvf8/xseR50;I)V

    :cond_1
    return-void
.end method
