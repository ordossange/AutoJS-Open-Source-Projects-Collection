.class LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->addTab(ILandroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;


# direct methods
.method constructor <init>(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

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
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->access$000(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)I

    move-result v0

    if-eq v0, p1, :cond_1

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-virtual {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->setCurrentTab(I)V

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->access$100(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->access$100(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;->onTabSelect(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->access$100(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$1;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-static {v0}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6;->access$100(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;

    move-result-object v0

    invoke-interface {v0, p1}, LvUK9P3/tRH2F4/cqs4C8/tesxu8/mTMJu0;->onTabReselect(I)V

    :cond_2
    :goto_1
    return-void
.end method
