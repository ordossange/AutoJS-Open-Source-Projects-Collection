.class public LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1<",
        "LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;",
        ">;"
    }
.end annotation


# instance fields
.field private final activity:Landroid/app/Activity;

.field adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;

.field private final mContext:Landroid/content/Context;

.field mapAnswer:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private questionnaireListener:LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/content/Context;ILjava/util/List;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroid/content/Context;",
            "I",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p3, p4}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;-><init>(ILjava/util/List;)V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->mContext:Landroid/content/Context;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->activity:Landroid/app/Activity;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->mapAnswer:Ljava/util/Map;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;)LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->questionnaireListener:LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;

    return-object p0
.end method


# virtual methods
.method protected bridge synthetic convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;)V

    return-void
.end method

.method protected convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f09061f

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getQuestion()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getQuestionNumber()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "DniO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f0905fb

    invoke-virtual {p1, v1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setText(ILjava/lang/CharSequence;)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->activity:Landroid/app/Activity;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->mContext:Landroid/content/Context;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getMultipleChoices()Ljava/util/List;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;-><init>(Landroid/app/Activity;Landroid/content/Context;Ljava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;

    const v0, 0x7f0904c9

    invoke-virtual {p1, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->getView(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Spinner;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKZhC2;

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->mapAnswer:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getQuestionNumber()J

    move-result-wide v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-nez v2, :cond_1

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Math;->toIntExact(J)I

    move-result v1

    const/4 v2, 0x1

    invoke-virtual {p1, v1, v2}, Landroid/widget/Spinner;->setSelection(IZ)V

    goto :goto_1

    :cond_2
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;

    invoke-direct {v0, p0, p2}, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$1;-><init>(LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;)V

    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    return-void
.end method

.method public setResetPinListener(LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rurrj5;->questionnaireListener:LvUK9P3/vj/teUXU7/nrbxh9/rurrj5$xxoSt1;

    return-void
.end method
