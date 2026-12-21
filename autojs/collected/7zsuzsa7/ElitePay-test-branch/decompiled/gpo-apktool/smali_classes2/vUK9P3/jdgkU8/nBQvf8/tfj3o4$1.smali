.class LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/jdgkU8/nBQvf8/invf67$xhRuX0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/jdgkU8/nBQvf8/tfj3o4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;


# direct methods
.method constructor <init>(LvUK9P3/jdgkU8/nBQvf8/tfj3o4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onMonthClick(LvUK9P3/jdgkU8/nBQvf8/invf67;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "DDth"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDtp"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;

    invoke-virtual {p1, p2}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->isCalendarInRange(I)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "DDty"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;

    invoke-virtual {p1, p2}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->setSelectedMonth(I)V

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;

    invoke-static {p1}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->access$000(LvUK9P3/jdgkU8/nBQvf8/tfj3o4;)LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;

    invoke-static {p1}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4;->access$000(LvUK9P3/jdgkU8/nBQvf8/tfj3o4;)LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$1;->this$0:LvUK9P3/jdgkU8/nBQvf8/tfj3o4;

    invoke-interface {p1, v0, p2}, LvUK9P3/jdgkU8/nBQvf8/tfj3o4$de4eD4;->onDaySelected(LvUK9P3/jdgkU8/nBQvf8/tfj3o4;I)V

    :cond_1
    return-void
.end method
