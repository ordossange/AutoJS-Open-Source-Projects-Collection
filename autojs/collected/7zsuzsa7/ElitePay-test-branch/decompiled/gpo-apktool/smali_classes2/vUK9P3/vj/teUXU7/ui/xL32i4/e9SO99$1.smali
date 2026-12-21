.class LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->oWHN61(Ljava/util/Calendar;Landroid/widget/TextView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

.field final synthetic val$tv:Landroid/widget/TextView;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;Landroid/widget/TextView;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->val$tv:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDateSet(II)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->val$tv:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    add-int/lit8 v3, p1, 0x1

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->a01Xs8(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "DDe5"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {v0, v1, p1}, Ljava/util/Calendar;->set(II)V

    const/4 p1, 0x1

    invoke-virtual {v0, p1, p2}, Ljava/util/Calendar;->set(II)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->val$tv:Landroid/widget/TextView;

    invoke-virtual {p2}, Landroid/widget/TextView;->getId()I

    move-result p2

    const v1, 0x7f090598

    if-ne p2, v1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iput-object v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateFrom:Ljava/util/Calendar;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iget-object p2, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->tvCalendar4:Landroid/widget/EditText;

    invoke-static {p1, v0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;Ljava/util/Calendar;Landroid/widget/TextView;)V

    goto :goto_1

    :cond_1
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iput-object v0, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateTo:Ljava/util/Calendar;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateFrom:Ljava/util/Calendar;

    if-eqz p2, :cond_2

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iget-object v0, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateFrom:Ljava/util/Calendar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateTo:Ljava/util/Calendar;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->pttIJ9(Ljava/util/Calendar;Ljava/util/Calendar;)I

    move-result v0

    iput v0, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->applicablePeriod:I

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iget p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->applicablePeriod:I

    if-ge p2, p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    const-string p2, "DDe9"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;

    iget-object p2, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->tvCalendar5:Landroid/widget/EditText;

    const/4 v0, 0x0

    invoke-static {p1, v0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;Ljava/util/Calendar;Landroid/widget/TextView;)V

    :cond_2
    :goto_1
    return-void
.end method
