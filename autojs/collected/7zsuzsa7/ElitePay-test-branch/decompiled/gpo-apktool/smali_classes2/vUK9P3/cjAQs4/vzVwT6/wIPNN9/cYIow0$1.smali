.class LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;
.super Ljava/lang/Object;
.source "CaptureActivity.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->onResume()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;


# direct methods
.method constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 167
    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 170
    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    new-instance v1, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-virtual {v2}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getApplication()Landroid/app/Application;

    move-result-object v2

    invoke-direct {v1, v2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;-><init>(Landroid/content/Context;)V

    invoke-static {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$002(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;)LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    .line 171
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$100(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$000(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->setCameraManager(LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;)V

    .line 172
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$202(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;)LvUK9P3/cjAQs4/vzVwT6/wIPNN9/yoJEK5;

    .line 173
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$400(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Landroid/view/SurfaceView;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v1

    invoke-static {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$302(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;

    .line 174
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$500(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 175
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$300(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Landroid/view/SurfaceHolder;

    move-result-object v1

    invoke-static {v0, v1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$600(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Landroid/view/SurfaceHolder;)V

    goto :goto_1

    .line 177
    :cond_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$300(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)Landroid/view/SurfaceHolder;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-interface {v0, v1}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 179
    :goto_1
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0$1;->this$0:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-static {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->access$700(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;)LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/o1dg59;->onResume()V

    return-void
.end method
