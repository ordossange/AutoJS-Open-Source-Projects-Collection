.class public LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/uGmoy8/zL7w08;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "dQup10"
.end annotation


# instance fields
.field private answer:Ljava/lang/String;

.field private isCorrect:Z

.field private question:Ljava/lang/String;

.field private questionNumber:J


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getAnswer()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->answer:Ljava/lang/String;

    return-object v0
.end method

.method public getQuestion()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->question:Ljava/lang/String;

    return-object v0
.end method

.method public getQuestionNumber()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->questionNumber:J

    return-wide v0
.end method

.method public isCorrect()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->isCorrect:Z

    return v0
.end method

.method public setAnswer(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->answer:Ljava/lang/String;

    return-void
.end method

.method public setCorrect(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->isCorrect:Z

    return-void
.end method

.method public setQuestion(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->question:Ljava/lang/String;

    return-void
.end method

.method public setQuestionNumber(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/zL7w08$dQup10;->questionNumber:J

    return-void
.end method
