.class Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;
.super Ljava/lang/Object;
.source "MaskedEditText.java"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->cleanUp()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;


# direct methods
.method constructor <init>(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 143
    :goto_0
    iput-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;->this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFocusChange(Landroid/view/View;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 146
    :goto_0
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;->this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;

    invoke-static {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->access$000(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)Landroid/view/View$OnFocusChangeListener;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 147
    iget-object v0, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;->this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;

    invoke-static {v0}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->access$000(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)Landroid/view/View$OnFocusChangeListener;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Landroid/view/View$OnFocusChangeListener;->onFocusChange(Landroid/view/View;Z)V

    .line 150
    :cond_1
    iget-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;->this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;

    invoke-virtual {p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->hasFocus()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 151
    iget-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;->this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->access$102(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;Z)Z

    .line 152
    iget-object p1, p0, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0$2;->this$0:Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;

    invoke-static {p1}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->access$200(Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;)I

    move-result p2

    invoke-virtual {p1, p2}, Lbr/vUK9P3/s9buC4/jHA4n6/yWbTE0;->setSelection(I)V

    :cond_2
    return-void
.end method
