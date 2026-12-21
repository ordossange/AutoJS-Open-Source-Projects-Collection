.class LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;)Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->setResult(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;)Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vlOo69;->finish()V

    return-void
.end method
