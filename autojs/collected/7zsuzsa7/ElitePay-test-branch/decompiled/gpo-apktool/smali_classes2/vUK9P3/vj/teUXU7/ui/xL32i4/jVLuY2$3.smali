.class LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)LvUK9P3/tDV4l9/i8V8F0;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/tDV4l9/i8V8F0;->getFlash()I

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)LvUK9P3/tDV4l9/i8V8F0;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LvUK9P3/tDV4l9/i8V8F0;->setFlash(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    const v0, 0x7f0700e6

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;)LvUK9P3/tDV4l9/i8V8F0;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LvUK9P3/tDV4l9/i8V8F0;->setFlash(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;->btnFlash:Landroid/widget/ImageView;

    const v0, 0x7f0700e5

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :goto_1
    return-void
.end method
