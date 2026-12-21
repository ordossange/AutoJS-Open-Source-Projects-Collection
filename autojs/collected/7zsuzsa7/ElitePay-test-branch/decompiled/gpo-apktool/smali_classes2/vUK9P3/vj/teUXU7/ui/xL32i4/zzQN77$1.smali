.class LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    if-lez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;->enableValidateButton()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zzQN77;->disableValidateButton()V

    :goto_1
    return-void
.end method
