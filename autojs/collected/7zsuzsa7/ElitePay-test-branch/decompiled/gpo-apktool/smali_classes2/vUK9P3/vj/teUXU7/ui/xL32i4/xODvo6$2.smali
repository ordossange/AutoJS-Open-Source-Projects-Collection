.class LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;
.super Ljava/lang/Object;

# interfaces
.implements Les/voghdev/pdfviewpager/library/asset/CopyAsset$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->copyAssetsOnSDCard()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;->val$context:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public failure(Ljava/lang/Exception;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;->val$context:Landroid/content/Context;

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public success(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6$2;->val$context:Landroid/content/Context;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;Landroid/content/Context;)V

    return-void
.end method
