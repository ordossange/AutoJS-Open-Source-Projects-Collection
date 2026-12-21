.class LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;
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
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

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
    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_yearView:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    invoke-virtual {p1}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->getVisibility()I

    move-result p1

    const/16 v0, 0x8

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_monthList:Landroid/widget/ListView;

    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_yearView:LvUK9P3/jdgkU8/nBQvf8/xseR50;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/jdgkU8/nBQvf8/xseR50;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_year:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget v0, v0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_headerFontColorSelected:I

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget-object p1, p1, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_month:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1$6;->this$0:LvUK9P3/jdgkU8/nBQvf8/rUKLO1;

    iget v0, v0, LvUK9P3/jdgkU8/nBQvf8/rUKLO1;->_headerFontColorNormal:I

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_1
    return-void
.end method
